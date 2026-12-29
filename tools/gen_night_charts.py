#!/usr/bin/env python3
"""生成三颗星球的「夜面发光贴图」(*_night.png)，供 Unbound 球面 Globe 在背光面叠加。

机制（见 Unbound SpaceSky$Globe.bake）：
- 白昼面用 space/<id>.png；背光面若存在 <id>_night.png 且该像素 alpha!=0，
  则取夜面图颜色 ×<倍率> 显示（GlobeNightMixin 按星球注入：寒涡 0.38 / 灼焰 0.78 / 萨莱娅 0.47）。
  alpha=0 的像素不发光，仍走正常随光照变暗的白昼贴图。
- 因此夜面图必须是 RGBA：透明底 + 少量发光点缀，RGB 直接存目标显示色
  （倍率由 mixin 注入，贴图不再做 0.62 预补偿——否则低倍率下会发白丢色相）。

三颗星球：
- cryora_night：少量蓝色发光冰晶点缀（寒涡星），球面上均匀撒布的小冰晶簇。
- kausia_night：熔岩纹理——在白昼图的圆形岩浆池/岩浆河位置放发光橙红，
  使熔岩夜晚亮度不变（熔岩自身发光），其余透明。
- saleia_night：荧光水源发光纹理——在海陆图的海域位置放青绿荧光斑，
  对应游戏内 glow_water 水源（#5AE6C8/#96FFEB）。

用法: python3 gen_night_charts.py <输出目录>
"""
import math
import os
import sys

import numpy as np
from PIL import Image

W = H = 128
yy, xx = np.mgrid[0:H, 0:W]


def hexrgba(h):
    h = h.lstrip('#')
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


def comp_rgb(hexcolor):
    """直接返回目标显示色——背光倍率由 GlobeNightMixin 按星球注入，贴图不做预补偿。"""
    return hexrgba(hexcolor)


# ---------------- 球面坐标（各向同性撒点，避开极点过度聚集） ----------------
_LON = (xx / W) * 2 * np.pi
_LAT = (0.5 - yy / H) * np.pi
_SX = np.cos(_LAT) * np.cos(_LON)
_SY = np.cos(_LAT) * np.sin(_LON)
_SZ = np.sin(_LAT)


def blank():
    a = np.zeros((H, W, 4), dtype=np.uint8)
    return a


def paint_glow(a, mask, rgb, alpha=255):
    """在 mask 处写入预补偿后的发光色（RGB 已含补偿则直接给 rgb）。"""
    a[mask, 0:3] = np.array(rgb, dtype=np.uint8)
    a[mask, 3] = alpha


def disk_mask(cx, cy, r):
    return (xx - cx) ** 2 + (yy - cy) ** 2 <= r * r


# ---------------- 寒涡：蓝色发光冰晶点缀 ----------------
def gen_cryora_night():
    a = blank()
    rng = np.random.default_rng(1207)
    # 目标显示色：冰晶亮蓝 #8FD4FF / #BEE6FF / #D2F0FF（预补偿后更亮）
    cols = [comp_rgb('#8FD4FF'), comp_rgb('#BEE6FF'), comp_rgb('#7FB8E8')]
    # 在球面上按面积均匀撒布 ~26 个冰晶簇（用球面点拒绝采样，避免极点堆积）
    placed = 0
    tries = 0
    while placed < 26 and tries < 4000:
        tries += 1
        # 球面均匀点
        z = rng.uniform(-0.86, 0.86)      # 避开极点
        phi = rng.uniform(0, 2 * math.pi)
        rxy = math.sqrt(1 - z * z)
        sx, sy, sz = rxy * math.cos(phi), rxy * math.sin(phi), z
        # 反投影到等距柱状像素
        lon = math.atan2(sy, sx)
        lat = math.asin(sz)
        cx = int((lon / (2 * math.pi) + 0.5) * W) % W
        cy = int((0.5 - lat / math.pi) * H)
        # 与已放置点保持间距（用近似球面距离：经纬度差）
        # 简单 2D 间距（注意经度环绕）
        rad = int(rng.integers(2, 4))
        # 画一个六角冰晶：中心 + 六方向短刺
        col = cols[placed % len(cols)]
        m = disk_mask(cx, cy, rad)
        # 经度环绕处理
        for dx in (-W, 0, W):
            mx = disk_mask(cx + dx, cy, rad)
            paint_glow(a, mx, col, 255)
        # 十字/星芒刺
        for ddx, ddy in [(1, 0), (-1, 0), (0, 1), (0, -1)]:
            ex, ey = cx + ddx * (rad + 2), cy + ddy * (rad + 2)
            for dx in (-W, 0, W):
                paint_glow(a, disk_mask(ex + dx, ey, 1), col, 220)
        # 中心高光点
        for dx in (-W, 0, W):
            paint_glow(a, disk_mask(cx + dx, cy, 1), comp_rgb('#EAF6FF'), 255)
        placed += 1
    return a


# ---------------- 灼焰：熔岩夜面发光（亮度不变） ----------------
def gen_kausia_night(day_path):
    a = blank()
    day = np.array(Image.open(day_path).convert('RGB')).astype(int)
    r, g, b = day[:, :, 0], day[:, :, 1], day[:, :, 2]
    # 熔岩/岩浆：白昼图里亮黄/亮橙（#E8B84A/#E8621C/#F07A1E/#FFD54A）
    # 判据：红高(>200) 且 绿中高(>70) 且 蓝低(<110)
    lava = (r > 200) & (g > 70) & (b < 115) & (r - b > 110)
    # 目标显示亮度≈白昼熔岩本身（自发光，夜面不减暗）
    # 熔岩核心亮黄 #FFD54A，边缘亮橙 #F07A1E —— 用白昼色本身做显示色并预补偿
    disp = comp_rgb('#FFC23C')
    paint_glow(a, lava, disp, 255)
    # 核心更亮（白昼图里最亮的黄 #FFD54A 区）→ 显示近白黄
    core = (r > 245) & (g > 195) & (b > 55) & (b < 120)
    paint_glow(a, core, comp_rgb('#FFE27A'), 255)
    return a


# ---------------- 萨莱娅：荧光水源发光纹理 ----------------
def gen_saleia_night(day_path):
    a = blank()
    day = np.array(Image.open(day_path).convert('RGB')).astype(int)
    r, g, b = day[:, :, 0], day[:, :, 1], day[:, :, 2]
    # 海域：蓝明显大于红绿（#2C6AA6/#3E7CB4/#BCD6E4 极冠排除）
    sea = (b > r + 25) & (b > g + 5) & (b > 90) & (yy > 12) & (yy < 116)
    # 荧光水源色（glow_water）：#5AE6C8 / #96FFEB，预补偿
    fluor = comp_rgb('#5AE6C8')
    fluor_hi = comp_rgb('#96FFEB')
    # 在海域内用另一路球面噪声挑出斑块（荧光水点缀，不铺满整片海）
    import hashlib
    seed = int.from_bytes(hashlib.md5(b'saleia-fluor').digest()[:4], 'little')
    rng = np.random.default_rng(seed)
    field = np.zeros((H, W), dtype=float)
    # 简单多频正弦噪声（经度用 lon 保证无缝）
    for k in (5, 9, 15):
        ph = rng.uniform(0, 2 * math.pi)
        field += np.sin(_LON * k + ph) * np.cos(_LAT * (k + 2) + ph * 0.7) * (1.0 / k)
    patches = sea & (field > 0.18)
    paint_glow(a, patches, fluor, 230)
    cores = patches & (field > 0.42)
    paint_glow(a, cores, fluor_hi, 255)
    return a


def main():
    out = sys.argv[1] if len(sys.argv) > 1 else 'night_out'
    os.makedirs(out, exist_ok=True)
    base = os.path.dirname(os.path.abspath(__file__))
    tex = os.path.join(os.path.dirname(base), 'src', 'main', 'resources',
                       'assets', 'etbw4_core', 'textures', 'space')

    results = {
        'cryora': gen_cryora_night(),
        'kausia': gen_kausia_night(os.path.join(tex, 'kausia.png')),
        'saleia': gen_saleia_night(os.path.join(tex, 'saleia.png')),
    }
    for name, arr in results.items():
        Image.fromarray(arr, 'RGBA').save(os.path.join(out, name + '_night.png'))
        nz = int((arr[:, :, 3] > 0).sum())
        print(f'{name}_night.png: {nz} 发光像素 / {H*W}')


if __name__ == '__main__':
    main()

#!/usr/bin/env python3
"""重绘 etbw4 深空球面 chart（space/*.png）：地貌全部用球面噪声纹理绘制，
只在地形本色之间分层；装饰元素（灼焰圆形岩浆、毒蚀浅绿点缀）保留固定样式。

约束（延续 gen_celestial_cartoon.py §165）：
- 128x128 等距柱状展开，经度无缝，无透明，无预设明暗
- 有限调色板卡通风格，颜色符合各星球设定

关键：噪声在球面 3D 上采样（各向同性、经度天然无缝），避免等距柱状
2D 噪声在球面上被拉成竖条纹。地貌占比用分位数阈值精确控制。

用法: python3 gen_planet_noise.py <输出目录>
"""
import math
import os
import sys

import numpy as np
from PIL import Image

W = H = 128
yy, xx = np.mgrid[0:H, 0:W]


def hexrgb(h):
    h = h.lstrip('#')
    return np.array([int(h[i:i + 2], 16) for i in (0, 2, 4)], dtype=np.float64)


# ---------- 球面 3D value noise / fBm（各向同性 + 经度无缝） ----------

_LON = (xx / W) * 2 * np.pi
_LAT = (0.5 - yy / H) * np.pi
_SX = np.cos(_LAT) * np.cos(_LON)
_SY = np.cos(_LAT) * np.sin(_LON)
_SZ = np.sin(_LAT)


def smooth(t):
    return t * t * (3 - 2 * t)


def value_noise3(freq, rng):
    g = rng.random((freq, freq, freq))
    px = _SX * freq
    py = _SY * freq
    pz = _SZ * freq
    ix = np.floor(px).astype(int) % freq
    iy = np.floor(py).astype(int) % freq
    iz = np.floor(pz).astype(int) % freq
    fx = smooth(px - np.floor(px))
    fy = smooth(py - np.floor(py))
    fz = smooth(pz - np.floor(pz))
    x1 = (ix + 1) % freq
    y1 = (iy + 1) % freq
    z1 = (iz + 1) % freq
    c000 = g[ix, iy, iz]
    c100 = g[x1, iy, iz]
    c010 = g[ix, y1, iz]
    c110 = g[x1, y1, iz]
    c001 = g[ix, iy, z1]
    c101 = g[x1, iy, z1]
    c011 = g[ix, y1, z1]
    c111 = g[x1, y1, z1]
    x00 = c000 * (1 - fx) + c100 * fx
    x10 = c010 * (1 - fx) + c110 * fx
    x01 = c001 * (1 - fx) + c101 * fx
    x11 = c011 * (1 - fx) + c111 * fx
    y0 = x00 * (1 - fy) + x10 * fy
    y1v = x01 * (1 - fy) + x11 * fy
    return y0 * (1 - fz) + y1v * fz


def fbm(rng, freqs=(3, 6, 12, 24), gains=(0.52, 0.27, 0.13, 0.08)):
    out = np.zeros((H, W), dtype=np.float64)
    total = 0.0
    for f, g in zip(freqs, gains):
        out += g * value_noise3(f, rng)
        total += g
    return out / total


def quantile_stops(field, fractions, colors):
    """按目标占比分配颜色档（fractions 之和≈1）。返回 paint_threshold 用 stops。"""
    cuts = np.quantile(field, np.cumsum(fractions)[:-1])
    return [(float(cuts[i]), colors[i]) for i in range(len(cuts))] + [(1.01, colors[-1])]


def paint_threshold(field, stops):
    out = np.zeros((H, W, 3), dtype=np.float64)
    cur = np.zeros((H, W), dtype=bool)
    lo = None
    for hi, col in stops:
        band = field < hi
        if lo is not None:
            band = band & ~cur
        out[band] = hexrgb(col)
        cur = cur | band
        lo = hi
    out[~cur] = hexrgb(stops[-1][1])
    return out


def wrap_dx(x, cx):
    d = np.abs(x - cx)
    return np.minimum(d, W - d)


def draw_blob(a, cx, cy, rx, ry, color, angle=0.0):
    dx = wrap_dx(xx, cx)
    dy = yy - cy
    ca, sa = math.cos(angle), math.sin(angle)
    u = dx * ca - dy * sa
    v = dx * sa + dy * ca
    mask = (u * u) / (rx * rx) + (v * v) / (ry * ry) <= 1.0
    a[mask] = hexrgb(color)


def draw_arc(a, x0, y0, x1, y1, color, width=3, bend=0.28):
    dx, dy = x1 - x0, y1 - y0
    chord = math.hypot(dx, dy)
    if chord < 1:
        return
    mx, my = (x0 + x1) / 2, (y0 + y1) / 2
    nx, ny = -dy / chord, dx / chord
    off = bend * chord
    cxp, cyp = mx + nx * off, my + ny * off
    steps = int(chord) * 2 + 1
    col = hexrgb(color)
    half = width // 2
    for i in range(steps + 1):
        t = i / steps
        u = 1 - t
        x = round(u * u * x0 + 2 * u * t * cxp + t * t * x1)
        y = round(u * u * y0 + 2 * u * t * cyp + t * t * y1)
        for wy in range(y - half, y + half + 1):
            for wx in range(x - half, x + half + 1):
                if 0 <= wy < H:
                    a[wy, wx % W] = col


def draw_tree(a, cx, cy, scale=1):
    """灰烬森林黑色枯树点缀：暗色树干 + 分叉。"""
    col = hexrgb('#24120E')
    h = 3 * scale
    for k in range(h):
        y = cy - k
        if 0 <= y < H:
            a[y, cx % W] = col
    for (dx, dy) in [(-1, -1), (1, -2), (-1, -3)]:
        y = cy + dy
        if 0 <= y < H:
            a[y, (cx + dx * scale) % W] = col


def draw_volcano(a, cx, cy, r=2):
    """小火山点缀：暗褐锥体 + 橙红火山口。"""
    for k in range(r, 0, -1):
        y = cy + (r - k)
        if 0 <= y < H:
            for x in range(cx - k, cx + k + 1):
                a[y, x % W] = hexrgb('#6E3221')
    a[cy, cx % W] = hexrgb('#F07A1E')
    if 0 <= cy - 1 < H:
        a[cy - 1, cx % W] = hexrgb('#FFD54A')


# ---------- 四颗星球 ----------

def gen_kausia():
    """灼焰星：焦褐底噪声地貌 + 浅黄烈焰平原 + 橙色灰烬森林；
    保留圆形岩浆池/岩浆河装饰；灰烬森林点缀黑树 + 小火山。"""
    base = fbm(np.random.default_rng(291))
    # 目标占比：深焦土22 / 焦褐30 / 亮焦褐20 / 烈焰平原16 / 烈焰亮7 / 灰烬森林5
    stops = quantile_stops(base,
                           [0.22, 0.30, 0.20, 0.16, 0.07],
                           ['#5E2418', '#7A3B28', '#8F4A30',
                            '#E8B84A', '#FFD54A', '#C8451C'])
    a = paint_threshold(base, stops)
    # 灰烬森林区域（最高档）点缀黑树 + 小火山
    forest = base >= stops[-2][0]
    idx = np.argwhere(forest)
    if len(idx):
        rng2 = np.random.default_rng(292)
        picks = idx[rng2.choice(len(idx), size=min(30, len(idx)), replace=False)]
        for y, x in picks:
            if rng2.random() < 0.5:
                draw_tree(a, int(x), int(y), scale=1)
            else:
                draw_volcano(a, int(x), int(y), r=2)
    # 圆形岩浆池（固定装饰，保留原样）
    pools = [(22, 34, 17), (78, 44, 20), (52, 96, 15), (110, 100, 13)]
    for cx, cy, r in pools:
        draw_blob(a, cx, cy, r, r, '#5E2418')
        draw_blob(a, cx, cy, r - 3, r - 3, '#C8451C')
        draw_blob(a, cx, cy, r - 7, r - 7, '#F07A1E')
        draw_blob(a, cx, cy, max(2, r - 12), max(2, r - 12), '#FFD54A')
    for (x0, y0, _), (x1, y1, _) in zip(pools, pools[1:]):
        draw_arc(a, x0, y0, x1, y1, '#E8621C', width=3, bend=0.3)
    draw_arc(a, pools[0][0], pools[0][1], pools[2][0], pools[2][1],
             '#E8621C', width=3, bend=-0.26)
    return a


def gen_brotia():
    """毒蚀星：紫色植被为主（噪声分层），加少量附图黄褐岩石点缀，
    浅绿腐蚀斑保留固定点缀样式。"""
    base = fbm(np.random.default_rng(371))
    # 紫色植被本色分层为主（合计 90%）
    stops = quantile_stops(base, [0.22, 0.26, 0.22, 0.20],
                           ['#3D1F5C', '#512A72', '#5B2F7D', '#7A4A9C', '#9B62BE'])
    a = paint_threshold(base, stops)
    # 少量附图黄褐岩石点缀（不规则斑块，球面噪声二次阈值）
    rock = fbm(np.random.default_rng(372), freqs=(5, 10, 20, 40))
    rm = rock > np.quantile(rock, 0.90)          # 约 10% 岩石点缀
    a[rm] = hexrgb('#7A5E38')
    rm2 = rm & (rock > np.quantile(rock, 0.95))
    a[rm2] = hexrgb('#96774A')
    # 浅绿腐蚀斑（固定点缀，保留）
    rng2 = np.random.default_rng(374)
    dots = [(30, 48), (78, 76), (108, 42), (18, 100), (64, 18), (96, 112), (44, 66), (120, 84)]
    for cx, cy in dots:
        r = int(rng2.integers(2, 5))
        draw_blob(a, cx, cy, r, r, '#9FC23C')
        draw_blob(a, cx, cy, max(1, r - 2), max(1, r - 2), '#D6E05A')
    return a


def gen_saleia():
    """萨莱娅：蓝海 + 绿色不规则大陆（球面噪声）+ 黄褐高地 + 白极冠。"""
    base = fbm(np.random.default_rng(231))
    stops = quantile_stops(base, [0.34, 0.16, 0.24, 0.14, 0.08],
                           ['#2C6AA6', '#3E7CB4', '#6FAE72', '#79B57D',
                            '#B7AE5E', '#CFC47A'])
    a = paint_threshold(base, stops)
    a[:9, :] = hexrgb('#EAF2F6')
    a[-9:, :] = hexrgb('#EAF2F6')
    a[9:12, :] = hexrgb('#BCD6E4')
    a[-12:-9, :] = hexrgb('#BCD6E4')
    return a


def gen_cryora():
    """寒涡星：浅冰蓝底噪声 + 白色/灰白冰斑不规则 + 两极白冠。"""
    base = fbm(np.random.default_rng(131))
    stops = quantile_stops(base, [0.18, 0.28, 0.26, 0.18, 0.07],
                           ['#B9CDDD', '#CFE2EF', '#DFEEF7', '#EAF4FA',
                            '#F4F9FC', '#F7FBFE'])
    a = paint_threshold(base, stops)
    a[:15, :] = hexrgb('#F4F9FC')
    a[-15:, :] = hexrgb('#F4F9FC')
    a[15:21, :] = hexrgb('#DFEEF7')
    a[-21:-15, :] = hexrgb('#DFEEF7')
    return a


def gen_melabyss():
    """蜜渊星球面图：橙色=焦糖之海（海洋，面积最大）；浅黄=香草森林（陆地）。
    陆地另按草莓山脉（粉红）/巧克力峡谷（棕）/蓝莓萤火森林（蓝紫）噪声分群系色。
    保留原本那层横向波浪糖霜云层贴图 + 圆糖粒装饰。"""
    # 一级球面噪声：海陆分布。橙色焦糖海占 62%（最大），陆地 38%
    sea = fbm(np.random.default_rng(171))
    sea_thresh = np.quantile(sea, 0.62)
    # 焦糖之海（橙色系，4 阶深浅，海洋）
    sea_stops = quantile_stops(sea, [0.18, 0.34, 0.34],
                               ['#A8703A', '#C8894B', '#D9A566', '#E8B986'])
    a = paint_threshold(sea, sea_stops)
    # 陆地：二级球面噪声分 4 个群系色（浅黄香草 / 粉红草莓 / 棕巧克力 / 蓝紫蓝莓萤火）
    land_mask = sea >= sea_thresh
    land_field = fbm(np.random.default_rng(175), freqs=(4, 8, 16, 32))
    land_stops = quantile_stops(land_field, [0.20, 0.30, 0.30],
                                ['#F2E2A4', '#E88BA8', '#6B4423', '#6B5B95'])
    land_img = paint_threshold(land_field, land_stops)
    a[land_mask] = land_img[land_mask]
    # 横向波浪糖霜云层贴图（保留原样：4 条带 sin 起伏，经度无缝）
    for cy, col, half in [(18, '#F7E3D1', 4), (50, '#E8A9B8', 5),
                          (82, '#F5D06A', 4), (112, '#F7E3D1', 4)]:
        for x in range(W):
            ph = 2 * math.pi * x / W
            yc = cy + int(3 * math.sin(ph * 2) + 2 * math.sin(ph * 3 + 1))
            for w in range(-half, half + 1):
                y = yc + w
                if 0 <= y < H:
                    a[y, x] = hexrgb(col)
    # 圆糖粒点缀（保留装饰）
    rng = np.random.default_rng(174)
    for _ in range(20):
        cx, cy = int(rng.integers(0, W)), int(rng.integers(6, H - 6))
        r = int(rng.integers(2, 4))
        draw_blob(a, cx, cy, r, r, '#FFF2E0')
        draw_blob(a, cx, cy, max(1, r - 1), max(1, r - 1), '#F0A0B4')
    return a


GENS = {'brotia': gen_brotia, 'saleia': gen_saleia,
        'cryora': gen_cryora, 'kausia': gen_kausia, 'melabyss': gen_melabyss}


def main():
    out = sys.argv[1] if len(sys.argv) > 1 else '/tmp/planet_noise'
    os.makedirs(out, exist_ok=True)
    for name, fn in GENS.items():
        arr = fn()
        arr[:, -1] = arr[:, 0]   # 经度接缝焊接
        Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8), 'RGB').save(
            os.path.join(out, name + '.png'))
        seam = np.abs(arr[:, 0] - arr[:, -1]).max()
        ncol = len(np.unique(arr.reshape(-1, 3), axis=0))
        print(f'{name:8s} saved seam={seam:.0f} colors={ncol}')


if __name__ == '__main__':
    main()

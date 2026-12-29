#!/usr/bin/env python3
"""生成 etbw4 深空球面 chart 的简约卡通风格版本（unbound 同款）。

保留各星球既有配色与识别特征；输出 128x128 等距柱状展开图，
经度方向无缝、无透明、无预设明暗（球面采样时动态着色）。

用法: python3 gen_celestial_cartoon.py <输出目录>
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


def blank(color):
    a = np.zeros((H, W, 3), dtype=np.float64)
    a[:] = hexrgb(color)
    return a


def wrap_dx(x, cx):
    """经度环绕距离，保证 x=0 与 x=W 连续。"""
    d = np.abs(x - cx)
    return np.minimum(d, W - d)


def draw_blob(a, cx, cy, rx, ry, color, angle=0.0):
    """在环绕经度上画一个圆润色斑（清晰边界）。"""
    dx = wrap_dx(xx, cx)
    dy = yy - cy
    ca, sa = math.cos(angle), math.sin(angle)
    u = dx * ca - dy * sa
    v = dx * sa + dy * ca
    mask = (u * u) / (rx * rx) + (v * v) / (ry * ry) <= 1.0
    a[mask] = hexrgb(color)


def draw_arc(a, x0, y0, x1, y1, color, width=3, bend=0.28):
    """经度无缝的弧线（岩浆河用）：二次贝塞尔，控制点在中点法向偏移 bend×弦长，
    让河流绕一道弧而非直线。width 为线宽像素。"""
    dx, dy = x1 - x0, y1 - y0
    chord = math.hypot(dx, dy)
    if chord < 1:
        return
    # 中点 + 法向偏移得到控制点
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


def gen_haumea():
    """浅蓝白冰球 + 纬向层理带（保留原横向条纹样貌）。"""
    a = blank('#dbe9f3')
    bands = [(10, '#c5dbea', 6), (26, '#eaf3f9', 8), (44, '#cedfec', 7),
             (62, '#f2f7fb', 9), (80, '#c5dbea', 7), (98, '#e6f0f7', 8),
             (114, '#cedfec', 6)]
    for ypos, col, half in bands:
        a[np.abs(yy - ypos) <= half] = hexrgb(col)
    rng = np.random.default_rng(11)
    for _ in range(7):
        draw_blob(a, int(rng.integers(0, W)), int(rng.integers(8, H - 8)),
                  int(rng.integers(5, 11)), int(rng.integers(3, 6)), '#f7fbfe')
    return a


def gen_melabyss():
    """蜜渊星：糖果星球 —— 焦糖海 + 奶油色带状糖霜 + 圆糖粒斑（甜品质感）。
    设定：焦糖海、糖浆黏稠空气、《糖果之旅》支线。纹理刻意做成糖果条纹/糖豆，
    与萨莱娅的类地大陆、灼焰的火山池、毒蚀的毒海都不同。"""
    a = blank('#c8894b')                      # 焦糖底色
    # 焦糖海：奶油/蜜糖色的圆润大斑（糖浆海，非规则分布）
    seas = [('#f0c98a', 20, 30, 22, 26), ('#d9a566', 60, 62, 26, 22),
            ('#f5d9a8', 100, 38, 20, 24), ('#c67f43', 34, 98, 24, 18),
            ('#e8b577', 88, 104, 22, 18)]
    for col, cx, cy, rx, ry in seas:
        draw_blob(a, cx, cy, rx, ry, col)
    # 糖霜条纹：几条贯穿的圆润糖浆带（粉/白/焦糖，宽且有起伏，经度无缝）
    rng = np.random.default_rng(17)
    for cy, col, half in [(18, '#f7e3d1', 4), (50, '#e8a9b8', 5),
                          (82, '#f5d06a', 4), (112, '#f7e3d1', 4)]:
        for x in range(W):
            ph = 2 * math.pi * x / W
            yy = cy + int(3 * math.sin(ph * 2) + 2 * math.sin(ph * 3 + 1))
            for w in range(-half, half + 1):
                y = yy + w
                if 0 <= y < H:
                    a[y, x] = hexrgb(col)
    # 圆糖粒：散布的小圆形糖果（粉/白/黄，清晰圆点）
    for _ in range(22):
        cx, cy = int(rng.integers(0, W)), int(rng.integers(6, H - 6))
        r = int(rng.integers(2, 4))
        draw_blob(a, cx, cy, r, r, '#fff2e0')
        draw_blob(a, cx, cy, r - 1, r - 1, '#f0a0b4')
    return a


def gen_orsonlis():
    """奥森利斯星：灰岩人造卫星 → 科幻金属电路板（稀疏直角走线 + 焊盘/过孔
    + 芯片块 + 青色节点）。保留灰色金属质感与青色识别色，去掉原密集规则网格。"""
    a = blank('#6b6f76')
    # 深浅金属板（有限调色板、圆润大色块，替代原网格底色）
    panels = [('#7a8089', 18, 34, 26, 30), ('#5e636a', 64, 40, 30, 26),
              ('#7a8089', 101, 78, 28, 30), ('#5e636a', 34, 100, 24, 20)]
    for col, cx, cy, rx, ry in panels:
        draw_blob(a, cx, cy, rx, ry, col)

    TRACE = '#a9b2bd'   # 银灰走线
    PAD = '#6fc3d0'     # 青色焊盘/节点（原识别色）
    GOLD = '#d2ad63'    # 金色过孔
    CHIP = '#3f444b'    # 深色芯片块

    def hseg(y, x0, x1, col, w=2):
        for x in range(min(x0, x1), max(x0, x1) + 1):
            a[y:y + w, x % W] = hexrgb(col)

    def vseg(x, y0, y1, col, w=2):
        for y in range(min(y0, y1), max(y0, y1) + 1):
            if 0 <= y < H:
                a[y:y + w, x % W] = hexrgb(col)

    # 稀疏 L/Z 形电路走线（横→竖→横，绝无规则网格）
    routes = [(8, 20, 8, 46, 30, 46), (52, 24, 52, 12, 84, 12),
              (96, 60, 96, 104, 118, 104), (20, 70, 20, 92, 60, 92),
              (70, 34, 70, 70, 40, 70), (110, 26, 110, 84, 96, 84)]
    for x0, y0, x1, y1, x2, y2 in routes:
        hseg(y0, x0, x1, TRACE)
        vseg(x1, y0, y1, TRACE)
        hseg(y1, x1, x2, TRACE)

    # 焊盘（青色方点）+ 金色过孔
    pads = [(8, 20, PAD), (30, 46, PAD), (52, 24, GOLD), (84, 12, PAD),
            (96, 60, GOLD), (118, 104, PAD), (20, 70, PAD), (60, 92, GOLD),
            (70, 34, PAD), (40, 70, GOLD), (110, 26, PAD), (96, 84, PAD)]
    for x, y, col in pads:
        a[y:y + 3, x % W] = hexrgb(col)
        a[y:y + 3, (x + 1) % W] = hexrgb(col)

    # 芯片块（深色矩形 + 两侧青色针脚）
    for cx, cy, cw, ch in [(40, 84, 12, 8), (86, 46, 10, 7), (100, 20, 8, 6)]:
        a[cy:cy + ch, cx % W:(cx + cw) % W if (cx + cw) < W else W] = hexrgb(CHIP)
        for px in range(cx + 1, cx + cw - 1, 3):
            a[cy - 2:cy, px % W] = hexrgb(PAD)
            a[cy + ch:cy + ch + 2, px % W] = hexrgb(PAD)
    return a


def gen_quaoar():
    """棕岩 + 暗陨石坑（保留原暗斑样貌）。"""
    a = blank('#836854')
    rng = np.random.default_rng(47)
    for _ in range(12):
        cx, cy = int(rng.integers(0, W)), int(rng.integers(0, H))
        rx, ry = int(rng.integers(5, 11)), int(rng.integers(4, 8))
        draw_blob(a, cx, cy, rx + 2, ry + 2, '#9c8070')
        draw_blob(a, cx, cy, rx, ry, '#5c463b')
    return a


def gen_saleia():
    """萨莱娅星：终局类地行星 —— 蓝海 + 不规则大陆（碎块海岸线）+ 白色极冠。
    设定：3.18 atm 浓密大气、奇异生态、橙恒星当空。纹理做成有海岸线碎块的
    大陆群 + 岛屿 + 白色极冠，与蜜渊的糖果条纹、灼焰火山池、毒蚀毒海都不同。"""
    a = blank('#2c6aa6')
    # 白色极冠（上下极，非橙边——终局冰盖感）
    a[:9, :] = hexrgb('#eaf2f6')
    a[-9:, :] = hexrgb('#eaf2f6')
    a[9:12, :] = hexrgb('#bcd6e4')
    a[-12:-9, :] = hexrgb('#bcd6e4')
    rng = np.random.default_rng(23)
    # 大陆板块：主陆块 + 周边碎块拼出不规则海岸线
    continents = [('#6fae72', 20, 46, 20, 16), ('#79b57d', 62, 74, 22, 18),
                  ('#b7ae5e', 94, 36, 16, 13), ('#6fae72', 112, 94, 18, 15)]
    for col, cx, cy, rx, ry in continents:
        draw_blob(a, cx, cy, rx, ry, col)
        # 海岸线碎块：主块边缘撒同色小半岛/岛
        for _ in range(6):
            ox = cx + int(rng.integers(-rx - 4, rx + 5))
            oy = cy + int(rng.integers(-ry - 3, ry + 4))
            draw_blob(a, ox, oy, int(rng.integers(3, 7)), int(rng.integers(2, 5)), col)
    # 内陆湖/高地（浅色点缀）
    for cx, cy in [(28, 48), (70, 78), (98, 38)]:
        draw_blob(a, cx, cy, 5, 4, '#cfc47a')
    # 零散岛屿
    for _ in range(12):
        px, py = int(rng.integers(0, W)), int(rng.integers(14, H - 14))
        draw_blob(a, px, py, 3, 2, '#7fbc86')
    return a


def gen_cryora():
    """寒涡星：浅冰蓝冰巨星 + 白色极冠 + 灰白冰斑（保留原雪球样貌）。"""
    a = blank('#cfe2ef')
    # 两极白冠
    a[:16, :] = hexrgb('#f4f9fc')
    a[-16:, :] = hexrgb('#f4f9fc')
    a[16:22, :] = hexrgb('#dfeef7')
    a[-22:-16, :] = hexrgb('#dfeef7')
    # 灰白冰斑（大块圆润）
    blobs = [('#b9cddd', 20, 44, 18, 14), ('#eaf4fa', 56, 62, 22, 16),
             ('#dbe9f3', 96, 40, 16, 18), ('#b9cddd', 112, 88, 18, 14),
             ('#f7fbfe', 40, 96, 14, 12), ('#cfe2ef', 78, 104, 16, 10)]
    for col, cx, cy, rx, ry in blobs:
        draw_blob(a, cx, cy, rx, ry, col)
    return a


def gen_kausia():
    """灼焰星：焦黑火山壳 + 圆形大片岩浆池 + 细岩浆河连接（呼应维度地形）。
    设定：260℃、火山群、直径最大 80 格的圆形岩浆湖、湖间 ≥80 格间隔、
    细岩浆河（≤6 格宽）连接两湖。球面图上等比例抽象：暗褐焦土 + 数个
    同心圆岩浆池（外暗红壳→亮橙→黄白心）+ 池间细橙河。"""
    a = blank('#7a3b28')                      # 焦黑火山岩壳
    # 火山灰/裂壳斑（暗褐）
    rng = np.random.default_rng(29)
    for _ in range(10):
        cx, cy = int(rng.integers(0, W)), int(rng.integers(0, H))
        draw_blob(a, cx, cy, int(rng.integers(8, 16)), int(rng.integers(6, 12)),
                  '#8f4a30')
    # 圆形岩浆池（同心圆：外暗红壳 → 亮橙 → 黄白心）
    pools = [(22, 34, 17), (78, 44, 20), (52, 96, 15), (110, 100, 13)]
    for cx, cy, r in pools:
        draw_blob(a, cx, cy, r, r, '#5e2418')          # 外圈暗红岩壳
        draw_blob(a, cx, cy, r - 3, r - 3, '#c8451c')  # 岩浆外缘
        draw_blob(a, cx, cy, r - 7, r - 7, '#f07a1e')  # 亮橙岩浆
        draw_blob(a, cx, cy, max(2, r - 12), max(2, r - 12), '#ffd54a')  # 黄白池心
    # 细岩浆河：弧线连接相邻岩浆池，宽度 3px（球面抽象，对应维度 ≤6 格）
    for (x0, y0, _), (x1, y1, _) in zip(pools, pools[1:]):
        draw_arc(a, x0, y0, x1, y1, '#e8621c', width=3, bend=0.3)
    draw_arc(a, pools[0][0], pools[0][1], pools[2][0], pools[2][1],
             '#e8621c', width=3, bend=-0.26)
    return a


def gen_brotia():
    """毒蚀星：紫色剧毒海 —— 深紫天幕 + 大块剧毒海 + 黄绿腐蚀斑/毒涡。
    设定：紫毒天幕、腐蚀炼狱、近日点 80℃。纹理做成大片荧光紫毒海 +
    边缘黄绿腐蚀气泡 + 毒涡旋，与灼焰圆形池、蜜渊糖条纹、萨莱娅大陆都不同。"""
    a = blank('#7a4a9c')                      # 紫色天幕底
    # 剧毒海：大片深紫/黑紫圆润海域（占主体，荧光感）
    seas = [('#4a2668', 24, 40, 26, 30), ('#5b2f7d', 72, 72, 30, 26),
            ('#3d1f5c', 110, 36, 24, 28), ('#512a72', 44, 106, 28, 20)]
    for col, cx, cy, rx, ry in seas:
        draw_blob(a, cx, cy, rx, ry, col)
    rng = np.random.default_rng(37)
    # 毒涡：荧光品红/亮紫同心环（腐蚀旋涡）
    for cx, cy, r in [(30, 48, 12), (78, 76, 14), (108, 42, 10)]:
        draw_blob(a, cx, cy, r, r, '#a24fc4')
        draw_blob(a, cx, cy, r - 3, r - 3, '#5b2f7d')
        draw_blob(a, cx, cy, r - 6, r - 6, '#c063d8')
    # 黄绿腐蚀斑/毒气泡（醒目剧毒色）
    for _ in range(24):
        cx, cy = int(rng.integers(0, W)), int(rng.integers(4, H - 4))
        r = int(rng.integers(2, 5))
        draw_blob(a, cx, cy, r, r, '#9fc23c')
        draw_blob(a, cx, cy, max(1, r - 2), max(1, r - 2), '#d6e05a')
    return a


GENS = {'haumea': gen_haumea, 'melabyss': gen_melabyss, 'orsonlis': gen_orsonlis,
        'quaoar': gen_quaoar, 'saleia': gen_saleia,
        'cryora': gen_cryora, 'kausia': gen_kausia, 'brotia': gen_brotia}


def main():
    out = sys.argv[1] if len(sys.argv) > 1 else '/tmp/celestial_cartoon'
    os.makedirs(out, exist_ok=True)
    for name, fn in GENS.items():
        arr = fn()
        # 经度接缝焊接：x=0 与 x=W-1 在球面上相邻，强制同色保证绝对无缝
        arr[:, -1] = arr[:, 0]
        Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8), 'RGB').save(
            os.path.join(out, name + '.png'))
        seam = np.abs(arr[:, 0] - arr[:, -1]).max()
        print(f'{name:10s} saved  seam-diff(max)={seam:.0f}')


if __name__ == '__main__':
    main()

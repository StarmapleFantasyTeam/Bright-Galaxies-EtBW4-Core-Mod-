#!/usr/bin/env python3
"""生成霜主星（Glacia）贴图：冰蓝条纹气态巨行星。

风格对齐既有星球贴图（64x64 圆形图标 / 64x16 横条 planet_bar）：
扁平像素风、16 级色阶、白色撒点。
"""
import math
import random
from PIL import Image

RNG = random.Random(20260513)

OUT_DIR = "src/main/resources/assets/etbw4_core/textures"

# 冰蓝气态巨行星色板（由深至浅）
DEEP = (64, 110, 165)      # 深钢蓝
MID = (110, 165, 210)      # 冰蓝
PALE = (168, 208, 235)     # 苍白蓝
LIGHT = (208, 232, 246)    # 淡冰白
RIM = (52, 92, 142)        # 边缘暗色
STORM = (86, 132, 188)     # 风暴
STORM_CORE = (140, 185, 222)


def band_color(t: float) -> tuple:
    """条纹相位 t（0..1 周期）→ 颜色。"""
    t = t % 1.0
    if t < 0.18:
        return DEEP
    if t < 0.34:
        return MID
    if t < 0.52:
        return PALE
    if t < 0.68:
        return LIGHT
    if t < 0.86:
        return PALE
    return MID


def gen_planet() -> Image.Image:
    im = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    px = im.load()
    cx = cy = 31.5
    r = 29.0

    # 风暴椭圆参数
    sx, sy, srx, sry = 44.0, 21.0, 7.0, 3.6

    for y in range(64):
        for x in range(64):
            dx, dy = x - cx, y - cy
            d = math.hypot(dx, dy)
            if d > r:
                continue
            # 条纹：随 y 平移，随 x 轻微扭曲，制造流体感
            warp = math.sin(x * 0.28 + y * 0.05) * 1.6 + math.sin(x * 0.11) * 2.2
            phase = (y + warp) * 0.085 + math.sin(y * 0.31) * 0.05
            color = band_color(phase)

            # 风暴椭圆
            if ((x - sx) / srx) ** 2 + ((y - sy) / sry) ** 2 <= 1.0:
                ed = math.hypot((x - sx) / srx, (y - sy) / sry)
                color = STORM_CORE if ed < 0.45 else STORM

            # 球体明暗：左上受光
            shade = 1.0 - 0.22 * max(0.0, (dx + dy) / (2 * r))
            color = tuple(min(255, int(c * shade)) for c in color)

            # 边缘压暗
            if d > r - 2.0:
                color = tuple(min(c, int(c * 0.82)) for c in color)

            px[x, y] = (*color, 255)

    # 白色撒点（云气微粒）
    for _ in range(26):
        a = RNG.uniform(0, 2 * math.pi)
        rr = RNG.uniform(0, r * 0.88)
        x = int(cx + rr * math.cos(a))
        y = int(cy + rr * math.sin(a))
        if 0 <= x < 64 and 0 <= y < 64 and px[x, y][3] == 255:
            c = px[x, y]
            px[x, y] = (min(255, c[0] + 40), min(255, c[1] + 40), min(255, c[2] + 40), 255)
    return im


def gen_bar() -> Image.Image:
    im = Image.new("RGBA", (64, 16), (0, 0, 0, 0))
    px = im.load()
    for x in range(64):
        for y in range(16):
            warp = math.sin(y * 1.2 + x * 0.16) * 1.1
            color = band_color((y + warp) * 0.16 + math.sin(x * 0.2) * 0.03)
            px[x, y] = (*color, 255)
    for _ in range(20):
        x, y = RNG.randrange(64), RNG.randrange(16)
        c = px[x, y]
        px[x, y] = (min(255, c[0] + 40), min(255, c[1] + 40), min(255, c[2] + 40), 255)
    return im


if __name__ == "__main__":
    import os
    os.makedirs(f"{OUT_DIR}/planet", exist_ok=True)
    os.makedirs(f"{OUT_DIR}/planet_bar", exist_ok=True)
    gen_planet().save(f"{OUT_DIR}/planet/glacia.png")
    gen_bar().save(f"{OUT_DIR}/planet_bar/glacia.png")
    print("written: planet/glacia.png (64x64), planet_bar/glacia.png (64x16)")

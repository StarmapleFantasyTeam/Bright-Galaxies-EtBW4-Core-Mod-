#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""EtBW4 自定义天空配置预览（demo11 / build 14011）。

与 Etbw4SkyProfile.java + CelestialBody.java + Etbw4SkyRenderer.drawBodies()
保持同一套数学：
  - 轨道：direction() 的罗德里格旋转大圆模型（逐行对应）
  - 尺寸：四边形半宽 = tan(名义视直径/2)·R；贴图圆盘 = 填充率 k × 四边形半宽，
    故「观感视直径」= 2·atan(k·tan(名义/2))；五颗主恒星按用户给定比例
    相对地球太阳（原版 17.0°，贴图填满四边形 k=1.0）反算名义值
  - 绘制：直接粘贴游戏内贴图（star_gas / star_orange / star_yellow /
    star_red_dwarf / moon_orsonlis / planet_saleia），glow 体附加混合光晕，
    alpha 稀释（寒涡星 0.74 = 26% 被 18 倍大气压挡住）
"""
import math
import os
from PIL import Image, ImageDraw, ImageFont, ImageChops

HERE = os.path.dirname(os.path.abspath(__file__))
SKY = os.path.join(HERE, "..", "src/main/resources/assets/etbw4_core/textures/sky")
OUT = os.path.join(HERE, "..", "sky_preview.png")
FONT_B = "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc"
FONT_R = "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc"

SUN_EARTH_BASELINE_DEG = 17.0          # 原版太阳四边形口径 = 观感口径（贴图填满四边形）

# 贴图有效圆盘填充率（PIL 实测 alpha>=128 半径 / 半宽）
DISC_FILL = {
    "star_gas": 0.453, "star_orange": 0.453, "star_yellow": 0.438,
    "star_red_dwarf": 0.609, "star_white": 0.406,
    "moon_orsonlis": 1.000, "planet_saleia": 0.656,
}


def apparent_size(tex, earth_ratio):
    """与 Java apparentSize() 一致：由观感比例反算名义视直径。"""
    vis = SUN_EARTH_BASELINE_DEG * earth_ratio
    return 2.0 * math.degrees(math.atan(math.tan(math.radians(vis / 2.0)) / DISC_FILL[tex]))


def visible_deg(tex, nominal):
    """与渲染层一致：观感视直径 = 2*atan(k*tan(名义/2))。"""
    return 2.0 * math.degrees(math.atan(DISC_FILL[tex] * math.tan(math.radians(nominal / 2.0))))


def body(tex, nominal, az, el, period, phase, tint, glow, alpha):
    return dict(tex=tex, nominal=nominal, az=az, el=el, period=period,
                phase=phase, tint=tint, glow=glow, alpha=alpha)


# 每维度：(名称, 昼顶, 昼地平, 夜顶, 夜地平, [天体])
DIMS = [
    ("寒涡星 Cryora", 0x405678, 0x68809C, 0x060A16, 0x101828, [
        body("star_gas", apparent_size("star_gas", 0.90), 160, 48, 24000, 0.00, 0xFFF0F8FF, True, 0.74)]),
    ("灼焰星 Kausia", 0x8C461A, 0xFF8A3C, 0x0E0502, 0x1C0A04, [
        body("star_yellow", apparent_size("star_yellow", 1.238), 168, 66, 24000, 0.00, 0xFFFFB27A, True, 1.0)]),
    ("毒蚀星 Brotia", 0x5E7424, 0xA8C046, 0x080C04, 0x141C08, [
        body("star_yellow", apparent_size("star_yellow", 1.181), 194, 60, 24000, 0.00, 0xFFD8E878, True, 1.0)]),
    ("蜜渊星 Melabyss", 0xE87AA6, 0xFFB4C8, 0x140812, 0x241020, [
        body("star_yellow", apparent_size("star_yellow", 1.00), 164, 64, 24000, 0.00, 0xFFFFD9C8, True, 1.0)]),
    ("萨莱娅星 Saleia", 0x1C2666, 0x465CA8, 0x05081C, 0x0C1430, [
        body("star_orange", apparent_size("star_orange", 1.04), 192, 70, 24000, 0.00, 0xFFFFF4E8, True, 1.0),
        body("moon_orsonlis", 11.5, 118, 41, 24000 * 1.34, 0.18, 0xFFD8E0EC, False, 1.0)]),
    ("比邻星 b Proxima B", 0x5C3C34, 0x8A5C48, 0x080403, 0x140A08, [
        body("star_red_dwarf", 27.0, 205, 58, 24000, 0.05, 0xFFFFC8A0, True, 1.0),
        body("star_yellow", 4.2, 292, 33, 24000 * 240, 0.42, 0xFFFFF6D8, True, 1.0),
        body("star_yellow", 3.4, 299, 27, 24000 * 240, 0.42, 0xFFFFE8B8, True, 1.0)]),
    ("奥森利斯 Orsonlis", 0x2C3A54, 0x586E92, 0x04060C, 0x0A101C, [
        body("star_yellow", apparent_size("star_yellow", 1.04), 165, 55, 24000, 0.00, 0xFFE6EEF8, True, 1.0),
        body("planet_saleia", 2.6, 96, 24, 24000 * 1.34, 0.18, 0xFFFFFFFF, False, 1.0)]),
]

BODY_NAMES = {
    ("寒涡星 Cryora", 0): "母行星·霜主星（气态巨行星）α=0.74",
    ("灼焰星 Kausia", 0): "主恒星 Luminae",
    ("毒蚀星 Brotia", 0): "主恒星 Luminae",
    ("蜜渊星 Melabyss", 0): "主恒星 Luminae",
    ("萨莱娅星 Saleia", 0): "橙阳（图1）",
    ("萨莱娅星 Saleia", 1): "奥森利斯 ×1.34 周期",
    ("比邻星 b Proxima B", 0): "红矮星比邻星",
    ("比邻星 b Proxima B", 1): "南门二 A",
    ("比邻星 b Proxima B", 2): "南门二 B",
    ("奥森利斯 Orsonlis", 0): "主恒星 Luminae",
    ("奥森利斯 Orsonlis", 1): "萨莱娅星回望",
}


def direction(day_ticks, period, phase, az_deg, el_deg):
    """与 Java CelestialBody.direction() 完全一致"""
    t = math.fmod(day_ticks / period + phase, 1.0)
    if t < 0:
        t += 1.0
    ang = math.radians((t - 0.25) * 360.0)
    az, e = math.radians(az_deg), math.radians(el_deg)
    ca, sa, ce, se = math.cos(ang), math.sin(ang), math.cos(e), math.sin(e)
    qx, qy, qz = math.sin(az) * ce, se, math.cos(az) * ce
    wx, wz = math.cos(az), -math.sin(az)
    return (qx * ca + wx * sa, qy * ca, qz * ca + wz * sa)


def lerp(a, b, f):
    return tuple(int(round(a[i] + (b[i] - a[i]) * f)) for i in range(3))


def hx(c):
    return ((c >> 16) & 255, (c >> 8) & 255, c & 255)


def az_el_to_xy(az, el, box):
    x0, y0, x1, y1 = box
    w, h = x1 - x0, y1 - y0
    cx = x0 + (az % 360.0) / 360.0 * w
    horizon_y = y0 + h * 0.60
    r = h * 0.46
    return cx, horizon_y - math.sin(math.radians(el)) * r, r


_TEX_CACHE = {}


def load_tex(name):
    if name not in _TEX_CACHE:
        _TEX_CACHE[name] = Image.open(os.path.join(SKY, name + ".png")).convert("RGBA")
    return _TEX_CACHE[name]


def tinted(tex, tint, alpha):
    """按游戏逻辑乘以 tint 并缩放 alpha（RenderSystem.setShaderColor）。"""
    tr, tg, tb = ((tint >> 16) & 255) / 255.0, ((tint >> 8) & 255) / 255.0, (tint & 255) / 255.0
    out = tex.copy()
    r, g, b, a = out.split()
    r = r.point(lambda v: int(v * tr))
    g = g.point(lambda v: int(v * tg))
    b = b.point(lambda v: int(v * tb))
    a = a.point(lambda v: int(v * alpha))
    return Image.merge("RGBA", (r, g, b, a))


def draw_panel(dr, box, dim, day_ticks, sub):
    name, dtop, dhor, ntop, nhor, bodies = dim
    x0, y0, x1, y1 = box
    horizon_y = y0 + int((y1 - y0) * 0.58)
    for yy in range(y0, y1):
        if yy < horizon_y:
            f = (yy - y0) / max(1, horizon_y - y0)
            c = lerp(hx(dhor), hx(dtop), max(0.0, min(1.0, f)))
        else:
            g = (yy - horizon_y) / max(1, y1 - horizon_y)
            c = lerp(hx(dhor), hx(nhor), max(0.0, min(1.0, g * 1.7)))
        dr.line([(x0, yy), (x1, yy)], fill=c)
    dr.line([(x0, horizon_y), (x1, horizon_y)], fill=(255, 255, 255, 80), width=1)
    for az, tag in ((0, "南"), (90, "东"), (180, "北"), (270, "西")):
        cx, _, _ = az_el_to_xy(az, 0, box)
        dr.text((cx - 7, horizon_y + 3), tag, fill=(225, 230, 245, 210))
    # 周日轨迹
    for b in bodies:
        pts = []
        for i in range(161):
            d = direction(day_ticks + b["period"] * i / 160.0, b["period"], b["phase"], b["az"], b["el"])
            az = math.degrees(math.atan2(d[0], d[2])) % 360.0
            el = math.degrees(math.asin(max(-1.0, min(1.0, d[1]))))
            cx, cy, _ = az_el_to_xy(az, el, box)
            pts.append((cx, cy))
        dr.line(pts, fill=(255, 255, 255, 55), width=1)
    # 天体（先光晕后贴图，与渲染层的附加混合一致）
    label_boxes = []
    for idx, b in enumerate(bodies):
        d = direction(day_ticks, b["period"], b["phase"], b["az"], b["el"])
        az = math.degrees(math.atan2(d[0], d[2])) % 360.0
        el = math.degrees(math.asin(max(-1.0, min(1.0, d[1]))))
        cx, cy, r = az_el_to_xy(az, el, box)
        if el <= -1.0:
            continue
        # 地平线附近淡入（与 drawBodies 的 clamp((el+1)/3) 一致）
        fade = max(0.0, min(1.0, (el + 1.0) / 3.0))
        half = math.tan(math.radians(b["nominal"] / 2.0)) * r   # 四边形半宽（px）
        tex = load_tex(b["tex"])
        side = max(4, int(round(half * 2.0)))
        scaled = tex.resize((side, side), Image.LANCZOS)
        col = hx(b["tint"])
        if b["glow"]:
            glow = Image.new("RGBA", (side * 3, side * 3), (0, 0, 0, 0))
            gd = ImageDraw.Draw(glow)
            m = side * 1.5
            for k in range(int(m), 0, -1):
                t = k / m
                gd.ellipse([m - k, m - k, m + k, m + k], fill=(*col, int(70 * (1 - t) ** 2 * fade)))
            base.paste(glow, (int(cx - m), int(cy - m)), glow)
        layer = tinted(scaled, b["tint"], b["alpha"] * fade)
        base.paste(layer, (int(cx - half), int(cy - half)), layer)
        label = BODY_NAMES.get((name, idx), b["tex"])
        label += f"  观感 {visible_deg(b['tex'], b['nominal']):.1f}°"
        tw = dr.textlength(label)
        # 标签优先置于圆盘上方；越界或与既有标签重叠时改到下方并逐级下移
        for ly in (cy - half - 13, cy + half + 5, cy - half - 13 + 18, cy + half + 23):
            if ly < y0 + 2 or ly + 13 > y1 - 2:
                continue
            tx = min(max(cx - tw / 2, x0 + 2), x1 - tw - 2)
            rect = (tx, ly, tx + tw, ly + 14)
            if not any(rect[0] < o[2] and rect[2] > o[0] and rect[1] < o[3] and rect[3] > o[1]
                       for o in label_boxes):
                label_boxes.append(rect)
                dr.text((tx, ly), label, fill=(255, 255, 255, 240))
                break
    dr.text((x0 + 4, y0 - 16), sub, fill=(150, 200, 255, 255))


def main():
    global base
    fb = ImageFont.truetype(FONT_B, 22)
    fr = ImageFont.truetype(FONT_R, 15)

    COLS, ROWS = 4, 2
    CW, CH = 560, 700
    W = COLS * CW + 40
    H = ROWS * CH + 130
    base = Image.new("RGBA", (W, H), (8, 10, 18, 255))
    dr = ImageDraw.Draw(base)
    dr.text((22, 18), "EtBW4 · 群星征途 — 自定义维度天空配置预览（demo11 · build 14011）",
            font=fb, fill=(255, 255, 255, 255))
    dr.text((22, 52), "全天域图：横轴=方位角（南·东·北·西），纵轴=高度角；白线=天体周日轨迹，"
                      "标注为观感视直径。每格左=正午（dayTime 6000），右=子夜（dayTime 18000）。",
            font=fr, fill=(170, 190, 220, 255))
    dr.text((22, 74), "主恒星观感 = 地球看太阳 × 用户比例（原版 17.0°，贴图填满四边形）；"
                      "自制贴图圆盘仅填充四边形 44%~61%，名义视直径已按填充率反算。",
            font=fr, fill=(170, 190, 220, 255))

    for i, dim in enumerate(DIMS):
        col, row = i % COLS, i // COLS
        ox = 20 + col * CW
        oy = 106 + row * CH
        dr.text((ox, oy), dim[0], font=fb, fill=(140, 210, 255, 255))
        pw, ph = 258, 540
        for j, (lbl, ticks) in enumerate((("正午 6000", 6000), ("子夜 18000", 18000))):
            bx0 = ox + j * (pw + 16)
            box = (bx0, oy + 34, bx0 + pw, oy + 34 + ph)
            dr.rectangle([box[0], box[1], box[2], box[3]], outline=(70, 90, 130, 160))
            draw_panel(dr, box, dim, ticks, lbl)

    base.convert("RGB").save(OUT, "PNG")
    print("saved", OUT, os.path.getsize(OUT), "bytes")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
# 生成 etbw4 新方块资源（模型/方块状态/物品模型/掉落表）并同步多语言键。
import json, os, shutil

ROOT = "/root/.codebuddy/artifact/2f8a7d30-9c21-4f0b-1d52-9117ff25e000/mod/etbw4"
AST = os.path.join(ROOT, "src/main/resources/assets/etbw4_core")
DATA = os.path.join(ROOT, "src/main/resources/data/etbw4")
NS = "etbw4_core"

# (id, type, texture)  type: cube_all | grass
BLOCKS = [
    ("ceres_surface_rock", "cube_all", "ceres_surface_rock"),
    ("ceres_deepground_rock", "cube_all", "ceres_deepground_rock"),
    ("kausia_stone", "cube_all", "kausia_stone"),
    ("kausia_flame_plain_rock", "cube_all", "kausia_flame_plain_rock"),
    ("kausia_deepground_rock", "cube_all", "kausia_deepground_rock"),
    ("pluto_brown_rock", "cube_all", "pluto_brown_rock"),
    ("pluto_icy_rock", "cube_all", "pluto_icy_rock"),
    ("pluto_red_rock", "cube_all", "pluto_red_rock"),
    ("brotia_grass", "grass", None),
]

# 需删除的旧方块资源（改名取代）
OLD_IDS = ["ceres_rock", "kausia_rock", "pluto_rock"]

def write_json(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)
        f.write("\n")

def gen_block(bid, btype, tex):
    rid = f"{NS}:block/{bid}"
    # blockstate
    write_json(os.path.join(AST, "blockstates", f"{bid}.json"),
               {"variants": {"": {"model": rid}}})
    # block model
    if btype == "cube_all":
        write_json(os.path.join(AST, "models/block", f"{bid}.json"),
                   {"parent": "minecraft:block/cube_all",
                    "textures": {"all": rid}})
    else:  # grass: top=grass_top, side/bottom=rock
        write_json(os.path.join(AST, "models/block", f"{bid}.json"),
                   {"parent": "minecraft:block/cube_bottom_top",
                    "textures": {"top": f"{NS}:block/brotia_grass_top",
                                 "bottom": f"{NS}:block/brotia_rock",
                                 "side": f"{NS}:block/brotia_rock"}})
    # item model
    write_json(os.path.join(AST, "models/item", f"{bid}.json"),
               {"parent": rid})
    # loot table
    write_json(os.path.join(DATA, "loot_table/blocks", f"{bid}.json"),
               {"type": "minecraft:block",
                "pools": [{"rolls": 1, "bonus_rolls": 0,
                           "entries": [{"type": "minecraft:item", "name": f"{NS}:{bid}"}],
                           "conditions": [{"condition": "minecraft:survives_explosion"}]}]})

for b in BLOCKS:
    gen_block(*b)
print("generated", len(BLOCKS), "blocks")

# 删除旧方块资源
for old in OLD_IDS:
    for p in [
        os.path.join(AST, "blockstates", f"{old}.json"),
        os.path.join(AST, "models/block", f"{old}.json"),
        os.path.join(AST, "models/item", f"{old}.json"),
        os.path.join(DATA, "loot_table/blocks", f"{old}.json"),
        os.path.join(AST, "textures/block", f"{old}.png"),
    ]:
        if os.path.exists(p):
            os.remove(p)
            print("removed", p)

# ---------- 多语言 ----------
NAMES = {
    "ceres_surface_rock":   {"en_us":"Ceres Surface Rock","zh_cn":"谷神星表岩","zh_tw":"穀神星表巖","ja_jp":"ケレス表岩","ko_kr":"케레스 표면암","lzh":"穀神星表巖"},
    "ceres_deepground_rock":{"en_us":"Ceres Deep Rock","zh_cn":"谷神星深岩","zh_tw":"穀神星深巖","ja_jp":"ケレス深層岩","ko_kr":"케레스 심층암","lzh":"穀神星深巖"},
    "kausia_stone":         {"en_us":"Kausia Stone","zh_cn":"灼焰星石","zh_tw":"灼焰星石","ja_jp":"灼熱星の石","ko_kr":"카우시아 화강암","lzh":"灼焰星石"},
    "kausia_flame_plain_rock":{"en_us":"Kausia Scorched Rock","zh_cn":"灼焰星熔原岩","zh_tw":"灼焰星熔原巖","ja_jp":"灼熱星の焼原岩","ko_kr":"카우시아 용암원암","lzh":"灼焰星熔原巖"},
    "kausia_deepground_rock":{"en_us":"Kausia Deep Rock","zh_cn":"灼焰星深岩","zh_tw":"灼焰星深巖","ja_jp":"灼熱星の深層岩","ko_kr":"카우시아 심층암","lzh":"灼星深巖"},
    "pluto_brown_rock":     {"en_us":"Pluto Brown Rock","zh_cn":"冥王星褐岩","zh_tw":"冥王星褐巖","ja_jp":"冥王星の褐岩","ko_kr":"명왕성 갈색암","lzh":"冥王星褐巖"},
    "pluto_icy_rock":       {"en_us":"Pluto Ice Rock","zh_cn":"冥王星冰岩","zh_tw":"冥王星冰巖","ja_jp":"冥王星の氷岩","ko_kr":"명왕성 빙암","lzh":"冥王星冰巖"},
    "pluto_red_rock":       {"en_us":"Pluto Red Rock","zh_cn":"冥王星赤岩","zh_tw":"冥王星赤巖","ja_jp":"冥王星の赤岩","ko_kr":"명왕성 적색암","lzh":"冥王星赤巖"},
    "brotia_grass":         {"en_us":"Brotia Grass","zh_cn":"毒蚀星草甸","zh_tw":"毒蝕星草甸","ja_jp":"毒蝕星の草地","ko_kr":"브로티아 초원","lzh":"毒蝕星草甸"},
}
LANGS = ["en_us","zh_cn","zh_tw","ja_jp","ko_kr","lzh","el_gr","th_th","ms_my","nl_nl","bo"]
OLD_KEY_MAP = {  # 旧键 -> 新键（改名）
    "block.etbw4_core.ceres_rock":"block.etbw4_core.ceres_surface_rock",
    "block.etbw4_core.kausia_rock":"block.etbw4_core.kausia_stone",
    "block.etbw4_core.pluto_rock":"block.etbw4_core.pluto_brown_rock",
}

for lang in LANGS:
    fp = os.path.join(AST, "lang", f"{lang}.json")
    if not os.path.exists(fp):
        print("skip missing lang", lang); continue
    with open(fp, encoding="utf-8") as f:
        d = json.load(f)
    # 改名键
    for old, new in OLD_KEY_MAP.items():
        if old in d:
            val = d.pop(old)
            if new not in d:
                d[new] = val
    # 新增键
    for bid, nm in NAMES.items():
        key = f"block.etbw4_core.{bid}"
        d[key] = nm.get(lang, nm["en_us"])
    with open(fp, "w", encoding="utf-8") as f:
        json.dump(d, f, ensure_ascii=False, indent=2)
        f.write("\n")
    print("updated lang", lang)
print("DONE")

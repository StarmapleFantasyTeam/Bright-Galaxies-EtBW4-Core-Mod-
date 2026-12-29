#!/usr/bin/env python3
"""萨莱娅星生态 V2.5 资源生成（core 14097）。

产出：
1) 6 群系地表方块（top 贴图 + blockstate/model/loot）+ noise_settings surface_rule 按群系分支；
2) 光屑堆方块（silver_glitter，3 层叠加）资源；
3) 银木蝶 geckolib 占位资源（geo 复制 shadow_troll、animation、银色贴图）；
4) 语言键（zh_cn / en_us）。

生物模型为临时占位（shadow_troll），正式蝶形模型后续替换。
"""
import json
import os
import shutil
from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(ROOT, 'src/main/resources')
DATA = os.path.join(RES, 'data/etbw4')
ASSETS = os.path.join(RES, 'assets/etbw4_core')
MODID = 'etbw4_core'
NS = 'etbw4'

# 群系地表：bid / 地表方块 id / top 基色 / 副色（斑点）
GROUND = [
    ('saleia_azure',   'saleia_azure_ground',   (54, 74, 132),  (96, 138, 214)),  # 蓝影山：蓝影岩
    ('saleia_amber',   'saleia_amber_ground',   (198, 150, 62), (232, 190, 96)),  # 金琥珀平原：琥珀草皮
    ('saleia_silver',  'saleia_silver_ground',  (186, 196, 208),(224, 232, 244)), # 银树森林：银砂地
    ('saleia_verdant', 'saleia_verdant_ground', (58, 108, 74),  (86, 148, 96)),   # 繁花密林：青绿草皮
    ('saleia_firefly', 'saleia_firefly_ground', (92, 122, 68),  (176, 214, 96)),  # 萤火花海：荧光草地
    ('saleia_glass',   'saleia_glass_ground',   (108, 156, 178),(158, 206, 224)), # 琉璃蘑菇林：琉璃地
]

def jdump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)
        f.write('\n')

def noise_tex(base, speck, size=16, seed=0):
    """简单确定性斑驳贴图：底色 + 伪随机斑点（不用全局 random 保证可复现）。"""
    im = Image.new('RGB', (size, size))
    px = im.load()
    for y in range(size):
        for x in range(size):
            h = (x * 73856093 ^ y * 19349663 ^ seed * 83492791) & 0xFFFFFFFF
            r = h % 100
            if r < 18:
                px[x, y] = speck
            elif r < 30:
                px[x, y] = tuple(min(255, int(c * 0.82)) for c in base)
            elif r < 38:
                px[x, y] = tuple(min(255, int(c * 1.12)) for c in base)
            else:
                px[x, y] = base
    return im

def block_resources(block_id, base, speck, seed):
    """为地表方块生成贴图 + blockstate + cube model + loot。"""
    texdir = os.path.join(ASSETS, 'textures/block')
    os.makedirs(texdir, exist_ok=True)
    # 顶/侧/底三张：顶最亮，侧略暗，底更暗
    noise_tex(base, speck, 16, seed).save(os.path.join(texdir, block_id + '.png'))
    noise_tex(tuple(int(c*0.8) for c in base), speck, 16, seed+1).save(
        os.path.join(texdir, block_id + '_side.png'))
    noise_tex(tuple(int(c*0.6) for c in base), speck, 16, seed+2).save(
        os.path.join(texdir, block_id + '_bottom.png'))
    # blockstate
    jdump(os.path.join(ASSETS, 'blockstates', block_id + '.json'),
          {'variants': {'': {'model': f'{MODID}:block/{block_id}'}}})
    # model（cube：top/side/bottom）
    jdump(os.path.join(ASSETS, 'models/block', block_id + '.json'), {
        'parent': 'minecraft:block/cube',
        'textures': {
            'particle': f'{MODID}:block/{block_id}',
            'down': f'{MODID}:block/{block_id}_bottom',
            'up': f'{MODID}:block/{block_id}',
            'north': f'{MODID}:block/{block_id}_side',
            'south': f'{MODID}:block/{block_id}_side',
            'east': f'{MODID}:block/{block_id}_side',
            'west': f'{MODID}:block/{block_id}_side',
        }})
    # item model
    jdump(os.path.join(ASSETS, 'models/item', block_id + '.json'),
          {'parent': f'{MODID}:block/{block_id}'})
    # loot：方块命名空间是 etbw4_core，必须在 data/etbw4_core 下才被 MC 查到；
    # 同时写 data/etbw4 保持与既有资源惯例一致。
    loot = {
        'type': 'minecraft:block',
        'pools': [{'rolls': 1, 'bonus_rolls': 0,
                   'entries': [{'type': 'minecraft:item', 'name': f'{MODID}:{block_id}'}],
                   'conditions': [{'condition': 'minecraft:survives_explosion'}]}]}
    jdump(os.path.join(RES, 'data/etbw4_core/loot_table/blocks', block_id + '.json'), loot)
    jdump(os.path.join(DATA, 'loot_table/blocks', block_id + '.json'), loot)

def main():
    # 1) 地表方块资源
    for i, (bid, block, base, speck) in enumerate(GROUND):
        block_resources(block, base, speck, seed=i * 7 + 3)

    # 2) surface_rule 按群系分支
    ns_path = os.path.join(DATA, 'worldgen/noise_settings/saleia.json')
    cfg = json.load(open(ns_path, encoding='utf-8'))
    seq = cfg['surface_rule']['sequence']
    # 保留第 0 条基岩；移除旧的兜底 saleia_rock block 规则，重建
    new_seq = seq[:1]
    for bid, block, base, speck in GROUND:
        new_seq.append({
            'type': 'minecraft:condition',
            'if_true': {'type': 'minecraft:biome', 'biome_is': [f'{NS}:{bid}']},
            'then_run': {'type': 'minecraft:block',
                         'result_state': {'Name': f'{MODID}:{block}'}}})
    # 兜底：未知群系用 azure ground
    new_seq.append({'type': 'minecraft:block',
                    'result_state': {'Name': f'{MODID}:saleia_azure_ground'}})
    cfg['surface_rule']['sequence'] = new_seq
    jdump(ns_path, cfg)

    # 3) 光屑堆贴图（银白发光碎屑，3 层用同一贴图）
    texdir = os.path.join(ASSETS, 'textures/block')
    glitter_base = (222, 230, 246); glitter_speck = (255, 255, 255)
    noise_tex(glitter_base, glitter_speck, 16, 91).save(os.path.join(texdir, 'silver_glitter.png'))
    jdump(os.path.join(ASSETS, 'blockstates', 'silver_glitter.json'),
          {'variants': {'': {'model': f'{MODID}:block/silver_glitter'}}})
    jdump(os.path.join(ASSETS, 'models/block', 'silver_glitter.json'), {
        'parent': 'minecraft:block/cube_all',
        'textures': {'all': f'{MODID}:block/silver_glitter'}})
    jdump(os.path.join(ASSETS, 'models/item', 'silver_glitter.json'),
          {'parent': f'{MODID}:block/silver_glitter'})
    glitter_loot = {
        'type': 'minecraft:block',
        'pools': [{'rolls': 1, 'bonus_rolls': 0,
                   'entries': [{'type': 'minecraft:item', 'name': f'{MODID}:silver_glitter'}],
                   'conditions': [{'condition': 'minecraft:survives_explosion'}]}]}
    jdump(os.path.join(RES, 'data/etbw4_core/loot_table/blocks', 'silver_glitter.json'), glitter_loot)
    jdump(os.path.join(DATA, 'loot_table/blocks', 'silver_glitter.json'), glitter_loot)

    # 4) 银木蝶 geckolib 占位资源
    geo_dir = os.path.join(ASSETS, 'geo/entity')
    anim_dir = os.path.join(ASSETS, 'animations/entity')
    ent_tex_dir = os.path.join(ASSETS, 'textures/entity')
    os.makedirs(geo_dir, exist_ok=True)
    os.makedirs(anim_dir, exist_ok=True)
    os.makedirs(ent_tex_dir, exist_ok=True)
    # 复制 shadow_troll geo，改 identifier
    src_geo = '/root/uploads/1797231159781779757-shadow_troll_boss.geo.json'
    geo = json.load(open(src_geo, encoding='utf-8'))
    geo['minecraft:geometry'][0]['description']['identifier'] = 'geometry.silver_moth'
    jdump(os.path.join(geo_dir, 'silver_moth.json'), geo)
    # 极简动画（漂浮），bone 用 shadow_troll 里的 "All"
    jdump(os.path.join(anim_dir, 'silver_moth.animation.json'), {
        'format_version': '1.8.0',
        'animations': {
            'idle': {
                'loop': True,
                'animation_length': 2.0,
                'bones': {
                    'All': {
                        'rotation': {
                            '0.0': [0, 0, -3], '0.5': [0, 0, 3],
                            '1.0': [0, 0, -3], '1.5': [0, 0, 3], '2.0': [0, 0, -3]
                        },
                        'position': {
                            '0.0': [0, 0, 0], '1.0': [0, 1.5, 0], '2.0': [0, 0, 0]
                        }
                    }
                }
            }
        }})
    # 银蝶占位贴图：银白带紫蓝光泽（64x64，gecko 模型 UV）
    im = Image.new('RGB', (64, 64))
    px = im.load()
    for y in range(64):
        for x in range(64):
            h = (x * 73856093 ^ y * 19349663 ^ 4242) & 0xFFFFFFFF
            r = h % 100
            if r < 12:
                px[x, y] = (248, 250, 255)
            elif r < 24:
                px[x, y] = (198, 208, 238)
            elif r < 32:
                px[x, y] = (150, 168, 220)
            else:
                px[x, y] = (218, 224, 244)
    im.save(os.path.join(ent_tex_dir, 'silver_moth.png'))

    # 5) 语言键
    zh = {
        'block.etbw4_core.saleia_azure_ground': '蓝影岩',
        'block.etbw4_core.saleia_amber_ground': '金琥珀草皮',
        'block.etbw4_core.saleia_silver_ground': '银砂地',
        'block.etbw4_core.saleia_verdant_ground': '繁花草地',
        'block.etbw4_core.saleia_firefly_ground': '荧光草地',
        'block.etbw4_core.saleia_glass_ground': '琉璃地',
        'block.etbw4_core.silver_glitter': '银光屑堆',
        'entity.etbw4_core.silver_moth': '银木蝶',
        'item.etbw4_core.silver_moth_wing': '银木蝶翼',
        'item.etbw4_core.silver_moth_spawn_egg': '银木蝶刷怪蛋',
        'item.etbw4_core.glow_water_bottle': '荧光水瓶',
        'death.attack.silver_moth': '%1$s 被银木蝶的光屑刺伤了',
    }
    en = {
        'block.etbw4_core.saleia_azure_ground': 'Azure Shadow Rock',
        'block.etbw4_core.saleia_amber_ground': 'Golden Amber Turf',
        'block.etbw4_core.saleia_silver_ground': 'Silver Sand',
        'block.etbw4_core.saleia_verdant_ground': 'Verdant Turf',
        'block.etbw4_core.saleia_firefly_ground': 'Firefly Turf',
        'block.etbw4_core.saleia_glass_ground': 'Glass Ground',
        'block.etbw4_core.silver_glitter': 'Silver Glitter Heap',
        'entity.etbw4_core.silver_moth': 'Silver Wood Moth',
        'item.etbw4_core.silver_moth_wing': 'Silver Moth Wing',
        'item.etbw4_core.silver_moth_spawn_egg': 'Silver Wood Moth Spawn Egg',
        'item.etbw4_core.glow_water_bottle': 'Bottle of Glow Water',
        'death.attack.silver_moth': '%1$s was stung by a Silver Wood Moth',
    }
    for lang, data in [('zh_cn', zh), ('en_us', en)]:
        p = os.path.join(ASSETS, 'lang', lang + '.json')
        obj = json.load(open(p, encoding='utf-8'))
        obj.update(data)
        jdump(p, dict(sorted(obj.items())))

    print('[saleia ecology] resources generated OK')

if __name__ == '__main__':
    main()

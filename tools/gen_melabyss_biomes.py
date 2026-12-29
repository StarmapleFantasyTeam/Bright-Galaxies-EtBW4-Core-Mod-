#!/usr/bin/env python3
"""落地蜜渊星 7 群系：焦糖之海(最大)/草莓山脉/香草森林/棒棒糖森林/
巧克力峡谷/蓝莓萤火森林/玉米山脉。生成 biome json、地表方块 resource/
model/loot、改 dimension=multi_noise、noise_settings surface_rule 分群系、
注册 Java、15 语语言键。生物(焦糖鲨/奶油水母/草莓鲸)仅设定预留，不注册实体。"""
import json
import os

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RES = os.path.join(ROOT, 'src/main/resources')
DATA = os.path.join(RES, 'data/etbw4')
ASSETS = os.path.join(RES, 'assets/etbw4_core')
JAVA = os.path.join(ROOT, 'src/main/java/sfmod/etbw4/core')

MODID = 'etbw4_core'
NS = 'etbw4'

# 群系定义：id / 中文名 / 地表方块 / fog/sky/water 色 / temp/downfall / 参数点(t,h,c,e,d,w)
BIOMES = [
    # id, cn, block, fog, sky, water, temp, downfall, (t,h,c,e,d,w)
    ('melabyss_caramel_sea', '焦糖之海', 'melabyss_caramel_sea', 0xC8894B, 0xE8B986, 0xC8894B, 2.0, 0.9, (0.0, -1.0, -0.5, 0.0, 0.0, 0.0)),
    ('melabyss_vanilla_forest', '香草森林', 'melabyss_vanilla_forest', 0xF2E2A4, 0xF7E3D1, 0xD8E4A0, 0.8, 0.6, (0.5, 0.3, 0.3, 0.0, 0.0, 0.2)),
    ('melabyss_strawberry_mountain', '草莓山脉', 'melabyss_strawberry_mountain', 0xE88BA8, 0xF0A0B4, 0xE88BA8, 1.0, 0.5, (0.8, 0.0, 0.6, -0.3, 0.0, -0.2)),
    ('melabyss_lollipop_forest', '棒棒糖森林', 'melabyss_lollipop_forest', 0xECB8D6, 0xD8E8F0, 0xECB8D6, 0.9, 0.7, (0.3, 0.8, 0.2, 0.3, 0.0, 0.4)),
    ('melabyss_chocolate_canyon', '巧克力峡谷', 'melabyss_chocolate_canyon', 0x6B4423, 0x8A5A2E, 0x5C3820, 1.2, 0.2, (1.0, -0.5, 0.4, 0.6, 0.0, 0.0)),
    ('melabyss_blueberry_firefly', '蓝莓萤火森林', 'melabyss_blueberry_firefly', 0x6B5B95, 0x4A3D70, 0x5A4A80, 0.6, 0.8, (-0.5, 0.6, 0.4, 0.0, 0.0, 0.6)),
    ('melabyss_corn_mountain', '玉米山脉', 'melabyss_corn_mountain', 0xEBCD5F, 0xF5D06A, 0xD8BE58, 1.1, 0.4, (0.6, -0.2, 0.7, -0.4, 0.0, -0.5)),
]

def jdump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)
        f.write('\n')

def biome_json(fog, sky, water, temp, downfall):
    return {
        'has_precipitation': True,
        'temperature': temp,
        'downfall': downfall,
        'effects': {
            'fog_color': fog, 'sky_color': sky,
            'water_color': water, 'water_fog_color': water,
            'mood_sound': {'sound': 'minecraft:ambient.cave', 'tick_delay': 6000,
                           'block_search_extent': 8, 'offset': 2.0}
        },
        'spawners': {'monster': [], 'creature': [], 'ambient': [], 'axolotls': [],
                     'underground_water_creature': [], 'water_creature': [],
                     'water_ambient': [], 'misc': []},
        'spawn_costs': {}, 'carvers': {'air': []},
        'features': [[] for _ in range(11)]
    }

def main():
    # 1) biome json
    for bid, cn, block, fog, sky, water, temp, down, params in BIOMES:
        jdump(os.path.join(DATA, 'worldgen/biome', bid + '.json'),
              biome_json(fog, sky, water, temp, down))

    # 2) dimension -> multi_noise（焦糖之海最大：参数点覆盖最广 + offset 最高）
    biomes_param = []
    for bid, cn, block, fog, sky, water, temp, down, (t, h, c, e, d, w) in BIOMES:
        off = 0.1 if bid == 'melabyss_caramel_sea' else 0.0  # 焦糖海面积加权
        biomes_param.append({
            'biome': f'{NS}:{bid}',
            'parameters': {'temperature': t, 'humidity': h, 'continentalness': c,
                           'erosion': e, 'depth': d, 'weirdness': w, 'offset': off}
        })
    dim = {
        'type': f'{NS}:melabyss',
        'generator': {
            'type': 'minecraft:noise', 'settings': f'{NS}:melabyss',
            'biome_source': {'type': 'minecraft:multi_noise', 'large_biomes': False,
                             'biomes': biomes_param}
        }
    }
    jdump(os.path.join(DATA, 'dimension/melabyss.json'), dim)

    # 3) noise_settings: 补 humidity 路由 + surface_rule 按群系地表
    ns_path = os.path.join(DATA, 'worldgen/noise_settings/melabyss.json')
    cfg = json.load(open(ns_path, encoding='utf-8'))
    nr = cfg.setdefault('noise_router', {})
    if 'humidity' not in nr:
        nr['humidity'] = 'minecraft:overworld/humidity'

    def surface_block(name):
        return {'type': 'minecraft:block',
                'result_state': {'Name': f'{MODID}:{name}'}}

    def biome_surface(bid, block):
        return {'type': 'minecraft:condition',
                'if_true': {'type': 'minecraft:biome', 'biome_is': [f'{NS}:{bid}']},
                'then_run': surface_block(block)}

    seq = cfg['surface_rule']['sequence']
    # 保留 bedrock + 基岩序列，追加群系地表条件（放在最前面优先匹配）
    new_seq = [seq[0]]  # bedrock
    for bid, cn, block, *_ in BIOMES:
        new_seq.append(biome_surface(bid, block))
    # 兜底：焦糖海岩
    new_seq.append(surface_block('melabyss_caramel_sea'))
    cfg['surface_rule']['sequence'] = new_seq
    jdump(ns_path, cfg)

    # 4) 方块 resource: blockstate / block model / item model / loot
    for bid, cn, block, *_ in BIOMES:
        jdump(os.path.join(ASSETS, 'blockstates', block + '.json'),
              {'variants': {'': {'model': f'{MODID}:block/{block}'}}})
        jdump(os.path.join(ASSETS, 'models/block', block + '.json'),
              {'parent': 'minecraft:block/cube_all',
               'textures': {'all': f'{MODID}:block/{block}'}})
        jdump(os.path.join(ASSETS, 'models/item', block + '.json'),
              {'parent': f'{MODID}:block/{block}'})
        jdump(os.path.join(DATA, 'loot_table/blocks', block + '.json'),
              {'type': 'minecraft:block', 'pools': [{
                  'rolls': 1, 'bonus_rolls': 0,
                  'entries': [{'type': 'minecraft:item', 'name': f'{MODID}:{block}'}],
                  'conditions': [{'condition': 'minecraft:survives_explosion'}]}]})

    # 5) 语言键（15 语）：biome 名 + block 名，非中文用英文原名
    langs = [f[:-5] for f in os.listdir(os.path.join(ASSETS, 'lang')) if f.endswith('.json')]
    en_names = {
        'melabyss_caramel_sea': 'Caramel Sea',
        'melabyss_vanilla_forest': 'Vanilla Forest',
        'melabyss_strawberry_mountain': 'Strawberry Mountain',
        'melabyss_lollipop_forest': 'Lollipop Forest',
        'melabyss_chocolate_canyon': 'Chocolate Canyon',
        'melabyss_blueberry_firefly': 'Blueberry Firefly Forest',
        'melabyss_corn_mountain': 'Corn Mountain',
    }
    for lang in langs:
        p = os.path.join(ASSETS, 'lang', lang + '.json')
        d = json.load(open(p, encoding='utf-8'))
        zh = lang in ('zh_cn', 'zh_tw', 'lzh')
        for bid, cn, block, *_ in BIOMES:
            name = cn if zh else en_names[bid]
            d[f'biome.{NS}.{bid}'] = name
            d[f'block.{MODID}.{block}'] = (cn + '岩') if zh else (en_names[bid] + ' Rock')
        with open(p, 'w', encoding='utf-8') as f:
            json.dump(d, f, ensure_ascii=False, indent=2)
            f.write('\n')
    print('langs updated:', len(langs))

    # 6) ModBlocks 注册（在 MELABYSS_ROCK 后插入）
    p = os.path.join(JAVA, 'registry/ModBlocks.java')
    s = open(p, encoding='utf-8').read()
    anchor = '''    public static final DeferredBlock<Block> MELABYSS_ROCK = BLOCKS.register("melabyss_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.6f).sound(SoundType.STONE)));'''
    lines = [anchor]
    mapcolors = {'melabyss_caramel_sea': 'COLOR_ORANGE',
                 'melabyss_strawberry_mountain': 'COLOR_PINK',
                 'melabyss_vanilla_forest': 'COLOR_YELLOW',
                 'melabyss_lollipop_forest': 'COLOR_MAGENTA',
                 'melabyss_chocolate_canyon': 'COLOR_BROWN',
                 'melabyss_blueberry_firefly': 'COLOR_PURPLE',
                 'melabyss_corn_mountain': 'COLOR_YELLOW'}
    for bid, cn, block, *_ in BIOMES:
        lines.append(f'''    /** 蜜渊星 · {cn}地表岩。 */
    public static final DeferredBlock<Block> {block.upper()} = BLOCKS.register("{block}",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.{mapcolors[block]})
                    .strength(1.4f).sound(SoundType.STONE)));''')
    s = s.replace(anchor, '\n'.join(lines))
    open(p, 'w', encoding='utf-8').write(s)
    print('ModBlocks updated')

    # 7) ModItems 注册
    p = os.path.join(JAVA, 'registry/ModItems.java')
    s = open(p, encoding='utf-8').read()
    anchor = '        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_ROCK);'
    lines = [anchor] + [f'        ITEMS.registerSimpleBlockItem(ModBlocks.{b[2].upper()});' for b in BIOMES]
    s = s.replace(anchor, '\n'.join(lines))
    open(p, 'w', encoding='utf-8').write(s)
    print('ModItems updated')

    # 8) ModCreativeTabs 加入
    p = os.path.join(JAVA, 'registry/ModCreativeTabs.java')
    s = open(p, encoding='utf-8').read()
    anchor = '                        acceptBlock(output, ModBlocks.MELABYSS_ROCK.get());'
    lines = [anchor] + [f'                        acceptBlock(output, ModBlocks.{b[2].upper()}.get());' for b in BIOMES]
    s = s.replace(anchor, '\n'.join(lines))
    open(p, 'w', encoding='utf-8').write(s)
    print('ModCreativeTabs updated')

if __name__ == '__main__':
    main()

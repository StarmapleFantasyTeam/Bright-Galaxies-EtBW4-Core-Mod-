package sfmod.etbw4.core.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.block.ChargePadBlock;
import sfmod.etbw4.core.block.MagmaMistGeyserBlock;
import sfmod.etbw4.core.block.EnergyStorageBlock;
import sfmod.etbw4.core.block.SaleiaPlantBlock;
import sfmod.etbw4.core.block.StarlightChargerBlock;
import sfmod.etbw4.core.block.ToxicPlantBlock;

/** 方块注册表。 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Etbw4Core.MODID);

    public static final DeferredBlock<Block> ENERGY_STORAGE = BLOCKS.register("energy_storage",
            () -> new EnergyStorageBlock(props(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> CHARGE_PAD = BLOCKS.register("charge_pad",
            () -> new ChargePadBlock(props(MapColor.COLOR_YELLOW)));
    public static final DeferredBlock<Block> STARLIGHT_CHARGER = BLOCKS.register("starlight_charger",
            () -> new StarlightChargerBlock(props(MapColor.COLOR_LIGHT_GRAY)));
    // 星光充能台二阶 / 三阶 / 创造级（demo19.1 分档：10/20t、25/10t、瞬间满+无视夜晚）
    public static final DeferredBlock<Block> STARLIGHT_CHARGER_MK2 = BLOCKS.register("starlight_charger_mk2",
            () -> new StarlightChargerBlock(props(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> STARLIGHT_CHARGER_MK3 = BLOCKS.register("starlight_charger_mk3",
            () -> new StarlightChargerBlock(props(MapColor.COLOR_LIGHT_BLUE)));
    public static final DeferredBlock<Block> STARLIGHT_CHARGER_CREATIVE = BLOCKS.register("starlight_charger_creative",
            () -> new StarlightChargerBlock(props(MapColor.COLOR_MAGENTA)));

    /** 冰晶（寒涡星）：冰雹期间按 64 格网格生成，采集后用于合成抗热模块。
     *  光照 8 级 + 模型面级 block_light=15（贴图自发光，冷蓝辉光不受环境光影响）。 */
    public static final DeferredBlock<Block> ICE_CRYSTAL = BLOCKS.register("ice_crystal",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(0.6f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .lightLevel(state -> 8)));

    /** 风晶块（14077）：9× 风晶碎片 / 9× 风晶石合成，存储 / 建筑 / 展示兼可回收。 */
    public static final DeferredBlock<Block> WINDRITE_BLOCK = BLOCKS.register("windrite_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(3.0f)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 5)));

    // ===== 星体唱片机（14081）：右击开面板，支持播放/暂停/单曲循环/自动续播；三级槽位 18/36/72 =====
    /** 星体唱片机 · 一级（18 唱片槽）。 */
    public static final DeferredBlock<Block> STAR_JUKEBOX_MK1 = BLOCKS.register("star_jukebox_mk1",
            () -> new sfmod.etbw4.core.jukebox.StarJukeboxBlock(props(MapColor.COLOR_PURPLE)));
    /** 星体唱片机 · 二级（36 唱片槽）。 */
    public static final DeferredBlock<Block> STAR_JUKEBOX_MK2 = BLOCKS.register("star_jukebox_mk2",
            () -> new sfmod.etbw4.core.jukebox.StarJukeboxBlock(props(MapColor.COLOR_MAGENTA)));
    /** 星体唱片机 · 三级（72 唱片槽）。 */
    public static final DeferredBlock<Block> STAR_JUKEBOX_MK3 = BLOCKS.register("star_jukebox_mk3",
            () -> new sfmod.etbw4.core.jukebox.StarJukeboxBlock(props(MapColor.COLOR_PINK)));

    /** 荧光水（萨莱娅 · 萤火花海）：液体方块，光照 8 级；非无限、泡入获夜视+生命恢复II。 */
    public static final DeferredBlock<LiquidBlock> GLOW_WATER_BLOCK = BLOCKS.register("glow_water",
            () -> new LiquidBlock(ModFluids.GLOW_WATER.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .replaceable().noCollission().strength(100.0f)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable().liquid()
                    .lightLevel(state -> 8)
                    .sound(SoundType.WET_GRASS)));

    private static BlockBehaviour.Properties props(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color)
                .strength(3.0f, 8.0f).requiresCorrectToolForDrops().sound(SoundType.METAL);
    }

    // ===== 星球专属地形方块（每星球一种基底岩）=====
    /** 寒涡星 · 冰岩（蓝灰）。 */
    public static final DeferredBlock<Block> CRYORA_ROCK = BLOCKS.register("cryora_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(1.8f).sound(SoundType.STONE)));
    /** 妊神星 · 冰岩（晶白，可登陆空维度基底）。 */
    public static final DeferredBlock<Block> HAUMEA_ROCK = BLOCKS.register("haumea_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(1.8f).sound(SoundType.STONE)));
    /** 灼焰星 · 基底岩石（暗玄武）。 */
    public static final DeferredBlock<Block> KAUSIA_STONE = BLOCKS.register("kausia_stone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(2.2f).sound(SoundType.STONE)));
    /** 灼炎星 · 灰烬石（全星球主地形岩石；火山岩只留给火山与岩浆湖衬底）。 */
    public static final DeferredBlock<Block> KAUSIA_ASH_STONE = BLOCKS.register("kausia_ash_stone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(2.2f).sound(SoundType.STONE)));
    /** 灼焰星 · 火山岩（表层；挖掘掉落火山碎片）。 */
    public static final DeferredBlock<Block> VOLCANIC_ROCK = BLOCKS.register("volcanic_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK)
                    .strength(2.0f).sound(SoundType.STONE)));
    /** 灼焰星 · 熔原岩（火山群系表层，炽红焦土）。 */
    public static final DeferredBlock<Block> KAUSIA_FLAME_PLAIN_ROCK = BLOCKS.register("kausia_flame_plain_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(2.0f).sound(SoundType.STONE)));
    /** 灼焰星 · 熔雾间歇泉（熔原群系专属；顶部气孔贴图/侧面沿用熔原岩；9~20s 喷发火焰 5s，喷发时站顶点燃 3s）。 */
    public static final DeferredBlock<Block> KAUSIA_GEYSER = BLOCKS.register("kausia_geyser",
            () -> new MagmaMistGeyserBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(2.0f).sound(SoundType.STONE).randomTicks()));
    /** 灼焰星 · 深岩（深层专属，类深板岩；y&lt;10 取代基底岩）。 */
    public static final DeferredBlock<Block> KAUSIA_DEEPGROUND_ROCK = BLOCKS.register("kausia_deepground_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK)
                    .strength(3.0f).sound(SoundType.DEEPSLATE)));
    /** 灼焰星 · 地表岩（通用荒原群系表层；ash 系方块仅留给灰烬森林生态）。 */
    public static final DeferredBlock<Block> KAUSIA_SURFACE_ROCK = BLOCKS.register("kausia_surface_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2.0f).sound(SoundType.STONE)));
    /** 灰烬森林 · 草方块（顶=灰烬森林草皮，侧=ash_grass_side 占位，底=灰烬岩；未来侧/底贴图由开发组单独绘制）。 */
    public static final DeferredBlock<Block> KAUSIA_ASH_FOREST_GRASS = BLOCKS.register("kausia_ash_forest_grass",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.6f).sound(SoundType.GRASS)));
    /** 灼焰星 · 灰烬土（炽灵火焰射线将草方块烧蚀后的产物；灰褐底 + 灰烬斑与炭粒）。 */
    public static final DeferredBlock<Block> KAUSIA_ASH_SOIL = BLOCKS.register("kausia_ash_soil",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(0.6f).sound(SoundType.GRASS)));
    /** 灰烬森林 · 炎烬木原木（灰烬森林独有树木品种；贴图暂用占位，未来单独绘制树皮/年轮双贴图）。 */
    public static final DeferredBlock<RotatedPillarBlock> KAUSIA_ASH_WOOD = BLOCKS.register("kausia_ash_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(2.0f).sound(SoundType.WOOD)));
    /** 灰烬森林 · 炎烬木板（可合成相关木材代替原版木头；贴图暂用原木占位）。 */
    public static final DeferredBlock<Block> KAUSIA_ASH_PLANKS = BLOCKS.register("kausia_ash_planks",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(1.8f).sound(SoundType.WOOD)));
    /** 毒蚀星 · 草甸（表层草方块：顶=毒蚀草皮，侧/底=毒蚀岩）。 */
    public static final DeferredBlock<Block> BROTIA_GRASS = BLOCKS.register("brotia_grass",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.6f).sound(SoundType.GRASS)));
    /** 毒蚀星 · 灰偏绿岩（地面主色）。 */
    public static final DeferredBlock<Block> BROTIA_ROCK = BLOCKS.register("brotia_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(1.8f).sound(SoundType.STONE)));
    /** 蜜渊星 · 蜜糖岩（琥珀色）。 */
    public static final DeferredBlock<Block> MELABYSS_ROCK = BLOCKS.register("melabyss_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 蜜渊星 · 焦糖之海地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_CARAMEL_SEA = BLOCKS.register("melabyss_caramel_sea",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 香草森林地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_VANILLA_FOREST = BLOCKS.register("melabyss_vanilla_forest",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 草莓山脉地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_STRAWBERRY_MOUNTAIN = BLOCKS.register("melabyss_strawberry_mountain",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 棒棒糖森林地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_LOLLIPOP_FOREST = BLOCKS.register("melabyss_lollipop_forest",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 巧克力峡谷地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_CHOCOLATE_CANYON = BLOCKS.register("melabyss_chocolate_canyon",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 蓝莓萤火森林地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_BLUEBERRY_FIREFLY = BLOCKS.register("melabyss_blueberry_firefly",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 蜜渊星 · 玉米山脉地表岩。 */
    public static final DeferredBlock<Block> MELABYSS_CORN_MOUNTAIN = BLOCKS.register("melabyss_corn_mountain",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.4f).sound(SoundType.STONE)));
    /** 萨莱娅星 · 晶体岩（淡蓝）。 */
    public static final DeferredBlock<Block> SALEIA_ROCK = BLOCKS.register("saleia_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(2.4f).sound(SoundType.STONE)));
    /** 比邻星 b · 风化岩（锈红）。 */
    public static final DeferredBlock<Block> PROXIMA_B_ROCK = BLOCKS.register("proxima_b_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)
                    .strength(1.8f).sound(SoundType.STONE)));
    /** 谷神星 · 表岩（灰褐，小行星带，地表主色）。 */
    public static final DeferredBlock<Block> CERES_SURFACE_ROCK = BLOCKS.register("ceres_surface_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
                    .strength(1.7f).sound(SoundType.STONE)));
    /** 谷神星 · 深岩（深层专属，类深板岩；y&lt;10 取代表岩）。 */
    public static final DeferredBlock<Block> CERES_DEEPGROUND_ROCK = BLOCKS.register("ceres_deepground_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(3.0f).sound(SoundType.DEEPSLATE)));
    /** 土卫六 · 甲烷雾岩（橙褐）。 */
    public static final DeferredBlock<Block> TITAN_ROCK = BLOCKS.register("titan_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 冥王星 · 褐岩（地底固定基底；地表群系不生成）。 */
    public static final DeferredBlock<Block> PLUTO_BROWN_ROCK = BLOCKS.register("pluto_brown_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 冥王星 · 冰岩（地表群系 A；预留氮晶石晶体簇群系载体）。 */
    public static final DeferredBlock<Block> PLUTO_ICY_ROCK = BLOCKS.register("pluto_icy_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 冥王星 · 赤岩（地表群系 B：红岩地）。 */
    public static final DeferredBlock<Block> PLUTO_RED_ROCK = BLOCKS.register("pluto_red_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 冥王星 · 氮晶石（氮晶石冰原群系地表晶体，微光；挥发性强 → 较脆）。 */
    public static final DeferredBlock<Block> PLUTO_NITROGEN_CRYSTAL = BLOCKS.register("pluto_nitrogen_crystal",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(1.2f).sound(SoundType.AMETHYST).lightLevel(state -> 7)));

    // ===== 塞德娜 Sedna（内奥尔特云分离型天体 · 星际引擎前置材料星，V7.3 流程链）=====
    /** 塞德娜 · 托林岩（维度基底；表面覆盖全太阳系最红的托林有机物）。 */
    public static final DeferredBlock<Block> SEDNA_ROCK = BLOCKS.register("sedna_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)
                    .strength(1.6f).sound(SoundType.STONE)));
    /** 塞德娜 · 乙烷冰（乙烷冰原群系地表；表面乙烷冷凝层）。 */
    public static final DeferredBlock<Block> SEDNA_ETHANE_ICE = BLOCKS.register("sedna_ethane_ice",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(0.9f).sound(SoundType.AMETHYST)));
    /** 塞德娜 · 托林晶体（乙烷冰原群系地表晶体，微光；星际引擎前置材料）。 */
    public static final DeferredBlock<Block> SEDNA_THOLIN_CRYSTAL = BLOCKS.register("sedna_tholin_crystal",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(1.2f).sound(SoundType.AMETHYST).lightLevel(state -> 7)));

    // ===== 奥尔特云环境带（环境级非维度内容 · 非必经奖励型支线）=====
    /** 奥尔特云 · 彗核冰（长周期彗星彗核开采产物；实用科技奖励线材料锚点）。 */
    public static final DeferredBlock<Block> OORT_COMET_ICE = BLOCKS.register("oort_comet_ice",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                    .strength(0.8f).sound(SoundType.AMETHYST).lightLevel(state -> 4)));

    // ===== 毒蚀星剧毒植被（部分带毒）=====
    /** 紫色藤蔓（安全，非毒）。 */
    public static final DeferredBlock<Block> BROTIA_TENDRIL = BLOCKS.register("brotia_tendril",
            () -> new ToxicPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.2f).sound(SoundType.GRASS).noCollission().noOcclusion(), false));
    /** 紫色孢簇（带毒）。 */
    public static final DeferredBlock<Block> BROTIA_SPORE = BLOCKS.register("brotia_spore",
            () -> new ToxicPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.2f).sound(SoundType.GRASS).noCollission().noOcclusion(), true));
    /** 绿色疫蔓（带毒）。 */
    public static final DeferredBlock<Block> BROTIA_BLIGHT = BLOCKS.register("brotia_blight",
            () -> new ToxicPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN)
                    .strength(0.2f).sound(SoundType.GRASS).noCollission().noOcclusion(), true));

    // ===== 萨莱娅星生态（6 大群系骨架，V2.5 §3）=====
    // 蓝影山 · 蓝影晶岩（发光）+ 蓝影草
    public static final DeferredBlock<Block> AZURE_CRYSTAL_ROCK = BLOCKS.register("azure_crystal_rock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(1.8f).sound(SoundType.AMETHYST).lightLevel(state -> 8)));
    public static final DeferredBlock<Block> AZURE_GRASS = BLOCKS.register("azure_grass",
            () -> new SaleiaPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN)
                    .noCollission().noOcclusion().sound(SoundType.GRASS)));

    // 金琥珀平原 · 琥珀树（原木 + 树叶）+ 金琥珀草
    public static final DeferredBlock<Block> AMBER_LOG = BLOCKS.register("amber_log",
            () -> new net.minecraft.world.level.block.RotatedPillarBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                            .strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> AMBER_LEAVES = BLOCKS.register("amber_leaves",
            () -> leaves(MapColor.COLOR_YELLOW));
    public static final DeferredBlock<Block> AMBER_GRASS = BLOCKS.register("amber_grass",
            () -> new SaleiaPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .noCollission().noOcclusion().sound(SoundType.GRASS)));

    // 银树森林 · 银树（原木 + 树叶）【光屑堆机制下轮挂载】
    public static final DeferredBlock<Block> SILVER_LOG = BLOCKS.register("silver_log",
            () -> new net.minecraft.world.level.block.RotatedPillarBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
                            .strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> SILVER_LEAVES = BLOCKS.register("silver_leaves",
            () -> leaves(MapColor.COLOR_LIGHT_GRAY));

    // 繁花密林 · 致密树（原木 + 树叶）+ 稀有草药
    public static final DeferredBlock<Block> DENSE_LOG = BLOCKS.register("dense_log",
            () -> new net.minecraft.world.level.block.RotatedPillarBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                            .strength(2.6f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> DENSE_LEAVES = BLOCKS.register("dense_leaves",
            () -> leaves(MapColor.COLOR_GREEN));
    public static final DeferredBlock<Block> RARE_HERB = BLOCKS.register("rare_herb",
            () -> new SaleiaPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN)
                    .noCollission().noOcclusion().sound(SoundType.GRASS)));

    // 萤火花海 · 萤火花（发光）【荧光水湖机制下轮挂载】
    public static final DeferredBlock<Block> FIREFLY_FLOWER = BLOCKS.register("firefly_flower",
            () -> new SaleiaPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)
                    .noCollission().noOcclusion().sound(SoundType.GRASS).lightLevel(state -> 10)));

    // 琉璃蘑菇林 · 琉璃蘑菇（方块）+ 琉璃茎
    public static final DeferredBlock<Block> GLASS_MUSHROOM = BLOCKS.register("glass_mushroom",
            () -> new sfmod.etbw4.core.block.GlassMushroomBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE)
                            .strength(0.3f).sound(SoundType.GLASS).noOcclusion()
                            .lightLevel(state -> 6)));
    public static final DeferredBlock<Block> GLASS_STEM = BLOCKS.register("glass_stem",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(0.3f).sound(SoundType.GLASS).noOcclusion()));

    // ===== 萨莱娅星 6 群系地表方块（14097）：surface_rule 按 biome 分支落这些地表 =====
    public static final DeferredBlock<Block> SALEIA_AZURE_GROUND = BLOCKS.register("saleia_azure_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE)
                    .strength(2.0f).sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SALEIA_AMBER_GROUND = BLOCKS.register("saleia_amber_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.8f).sound(SoundType.GRASS)));
    public static final DeferredBlock<Block> SALEIA_SILVER_GROUND = BLOCKS.register("saleia_silver_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
                    .strength(1.0f).sound(SoundType.SAND)));
    public static final DeferredBlock<Block> SALEIA_VERDANT_GROUND = BLOCKS.register("saleia_verdant_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN)
                    .strength(0.7f).sound(SoundType.GRASS)));
    public static final DeferredBlock<Block> SALEIA_FIREFLY_GROUND = BLOCKS.register("saleia_firefly_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN)
                    .strength(0.7f).sound(SoundType.GRASS).lightLevel(state -> 2)));
    public static final DeferredBlock<Block> SALEIA_GLASS_GROUND = BLOCKS.register("saleia_glass_ground",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(0.6f).sound(SoundType.GLASS).noOcclusion()));

    /** 银光屑堆（银树森林）：类雪 1~3 层叠加、不融化；整堆破坏时每层独立 40% 判定生成银木蝶。 */
    public static final DeferredBlock<Block> SILVER_GLITTER = BLOCKS.register("silver_glitter",
            () -> new sfmod.etbw4.core.block.SilverGlitterHeapBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY)
                            .strength(0.2f).sound(SoundType.SNOW).noCollission()
                            .lightLevel(state -> 4).randomTicks()));

    /** 树叶通用属性（透明、不遮挡）。 */
    private static Block leaves(MapColor color) {
        return new net.minecraft.world.level.block.LeavesBlock(
                BlockBehaviour.Properties.of().mapColor(color)
                        .strength(0.2f).sound(SoundType.GRASS).noOcclusion());
    }

    private ModBlocks() {
    }
}

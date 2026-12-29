package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.item.AlienMaskItem;
import sfmod.etbw4.core.item.GalaxyEssenceItem;
import sfmod.etbw4.core.item.MusicDiscGlacioWarpsVariationItem;
import sfmod.etbw4.core.item.StarBatteryItem;
import sfmod.etbw4.core.item.StarCoreItem;
import sfmod.etbw4.core.item.TradeCredentialItem;

/** 物品注册表。 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Etbw4Core.MODID);

    public static final DeferredItem<Item> STAR_BATTERY = ITEMS.register("star_battery",
            () -> new StarBatteryItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> STAR_CORE = ITEMS.register("star_core",
            () -> new StarCoreItem(new Item.Properties()));
    public static final DeferredItem<Item> GALAXY_ESSENCE = ITEMS.register("galaxy_essence",
            () -> new GalaxyEssenceItem(new Item.Properties()));

    /** 风晶碎片（14077）：风晶冰雹期间挖掘冰晶块所得，主线关键资源。 */
    public static final DeferredItem<Item> WINDRITE_SHARDS = ITEMS.register("windrite_shards",
            () -> new Item(new Item.Properties()));
    /** 风晶石（14077）：4× 风晶碎片合成，主线关键道具的中间档材料。 */
    public static final DeferredItem<Item> WINDRITE_GEM = ITEMS.register("windrite_gem",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENV_MODULE = ITEMS.register("env_module",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> FIELD_DEVICE = ITEMS.register("field_device",
            () -> new Item(new Item.Properties().stacksTo(1)));
    /** 抗热模块（占位配方：冰晶×4 + 铁锭×4 + 星系精华）：豁免灼焰星高温。 */
    public static final DeferredItem<Item> HEAT_RESIST_MODULE = ITEMS.register("heat_resist_module",
            () -> new Item(new Item.Properties().stacksTo(1)));
    /** 烈焰骑士刷怪蛋（手动召唤测试，不自然生成）。 */
    public static final DeferredItem<Item> FLAME_KNIGHT_SPAWN_EGG = ITEMS.register("flame_knight_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.FLAME_KNIGHT, 0xE25822, 0xFFD36B,
                    new Item.Properties()));
    /** 腐化飞龙刷怪蛋（手动召唤测试，不自然生成）。 */
    public static final DeferredItem<Item> CORRUPTION_DRAGON_SPAWN_EGG = ITEMS.register("corruption_dragon_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.CORRUPTION_DRAGON, 0x7A4FA3, 0x9BFF6B,
                    new Item.Properties()));
    /** 小行星骷髅刷怪蛋（谷神星必战 BOSS，手动召唤测试，不自然生成）。 */
    public static final DeferredItem<Item> ASTEROID_SKULL_SPAWN_EGG = ITEMS.register("asteroid_skull_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.ASTEROID_SKULL, 0xE8E4D8, 0x6B6B6B,
                    new Item.Properties()));

    /** 帕娅刷怪蛋（同伴 NPC，框架测试用；正式由剧情放置）。 */
    public static final DeferredItem<Item> PAYA_SPAWN_EGG = ITEMS.register("paya_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.PAYA, 0x5A3825, 0xE8B87A,
                    new Item.Properties()));

    // ===== 荧光水 / 荧光鱼（V7.0 §六.3-4：萤火花海荧光水湖，只能在荧光水中钓到）=====
    /** 荧光水桶：采集荧光水源（非无限，全靠桶搬运）。 */
    public static final DeferredItem<Item> GLOW_WATER_BUCKET = ITEMS.register("glow_water_bucket",
            () -> new BucketItem(ModFluids.GLOW_WATER.get(),
                    new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
    /** 荧光鱼（食材）：食用获发亮 10s；仅荧光水钓鱼 / 击杀荧光鱼获得。 */
    public static final DeferredItem<Item> GLOW_FISH = ITEMS.register("glow_fish",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.1f)
                    .effect(() -> new MobEffectInstance(MobEffects.GLOWING, 200, 0), 1.0f)
                    .build())));
    /** 荧光鱼桶：荧光鱼 + 荧光水一起打包（可搬运活鱼与水源）。 */
    public static final DeferredItem<Item> GLOW_FISH_BUCKET = ITEMS.register("glow_fish_bucket",
            () -> new MobBucketItem(ModEntities.GLOW_FISH.get(), ModFluids.GLOW_WATER.get(),
                    SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));
    /** 荧光鱼刷怪蛋（调试用）。 */
    public static final DeferredItem<Item> GLOW_FISH_SPAWN_EGG = ITEMS.register("glow_fish_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GLOW_FISH, 0x35E0C8, 0xFFEC8A,
                    new Item.Properties()));
    /** 火山碎片（灼焰星火山岩挖掘掉落）：用于合成抗热模块等。 */
    public static final DeferredItem<Item> VOLCANIC_FRAGMENT = ITEMS.register("volcanic_fragment",
            () -> new Item(new Item.Properties()));
    /** 灰烬碎片（灼焰星灰烬系方块/炎烬木挖掘附带掉落）：提取机器与配方待定，本版先落基础架构。 */
    public static final DeferredItem<Item> ASH_FRAGMENT = ITEMS.register("ash_fragment",
            () -> new Item(new Item.Properties()));
    /** 外星防毒面具（毒蚀星饰品，Curios 槽位）：佩戴后免疫毒蚀星环境常驻负面。 */
    public static final DeferredItem<Item> ALIEN_MASK = ITEMS.register("alien_mask",
            () -> new AlienMaskItem(new Item.Properties().stacksTo(1)));

    // ===== 星际通信（demo37.2 起通信系统整体归属核心模组）=====
    /** 星际通信模块：单一级别，任意 Unbound 飞船均可安装（手持右键飞船，每艘一份）；
     *  乘坐已安装飞船时按 G 呼出星际通信终端（NPC 任务 / 领奖 / 小游戏 / 联机邀请）。 */
    public static final DeferredItem<Item> INTERSTELLAR_COMM_MODULE = ITEMS.register("interstellar_comm_module",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));

    // ===== §84 银河币 / 远程交易凭证 / 进阶型通信模块（通信模块双子页体系）=====
    /** 银河币：实体货币物品（与星尘信用点 SC 余额体系并列），由进阶通信终端按
     *  SERVER 配置汇率与 SC 双向兑换（默认 50 SC = 1 币）；也是 NPC 交易的通用付款物品。 */
    public static final DeferredItem<Item> GALAXY_COIN = ITEMS.register("galaxy_coin",
            () -> new Item(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON)));
    /** 远程交易凭证：绑定一个「民族·职业」的交易表（NBT），放入进阶终端凭证槽后可在
     *  橱窗中对该民族·职业远程交易。买了即绑定、永久解锁、不可改绑；数据失效软降级。 */
    public static final DeferredItem<Item> TRADE_CREDENTIAL = ITEMS.register("trade_credential",
            () -> new TradeCredentialItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    /** 进阶型星际通信模块：两套独立物品体系（与基础模块并列，同一艘船装其一）。
     *  安装后按 G 打开进阶终端 GUI——通信页（NPC 任务）+ 橱窗页（凭证远程交易 /
     *  SC↔银河币兑换 / 储存槽）。 */
    public static final DeferredItem<Item> ADVANCED_COMM_MODULE = ITEMS.register("advanced_comm_module",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));

    // ===== 唱片《星际航线》(Stellar Travels)——非剧情演出 CG 内插曲；将来由一个特定任务获得 =====
    /** 唱片《星际航线》(Stellar Travels)：可放入唱片机播放（JukeboxSong → etbw4_core:star_voyage）。 */
    public static final DeferredItem<Item> MUSIC_DISC_STAR_VOYAGE = ITEMS.register("music_disc_star_voyage",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.RARE)
                    .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG,
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_voyage")))));

    // ===== 彩蛋唱片《霜原跃迁 · 旋律变奏版》——《霜原跃迁》旋律变奏，非叙事曲，太好听故单独发行 =====
    /** 彩蛋唱片《梦幻的星海回声》（注册名仍为 glacio_warps_variation）：可放唱片机播放（JukeboxSong → etbw4_core:glacio_warps_variation）；带来历 tooltip。 */
    public static final DeferredItem<Item> MUSIC_DISC_GLACIO_WARPS_VARIATION = ITEMS.register("music_disc_glacio_warps_variation",
            () -> new MusicDiscGlacioWarpsVariationItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG,
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "glacio_warps_variation")))));

    // ===== 萨莱娅星生态资源物品（6 群系骨架，V2.5 §3；由对应块 loot_table 副产物掉落）=====
    /** 琥珀树脂（金琥珀平原：琥珀树/树叶掉落）。 */
    public static final DeferredItem<Item> AMBER_RESIN = ITEMS.register("amber_resin",
            () -> new Item(new Item.Properties()));
    /** 银木（银树森林：银木原木掉落）。 */
    public static final DeferredItem<Item> SILVER_WOOD = ITEMS.register("silver_wood",
            () -> new Item(new Item.Properties()));
    /** 致密木材（繁花密林：致密原木掉落）。 */
    public static final DeferredItem<Item> DENSE_WOOD = ITEMS.register("dense_wood",
            () -> new Item(new Item.Properties()));
    /** 萤光花粉（萤火花海：萤火花掉落）。 */
    public static final DeferredItem<Item> FIREFLY_POLLEN = ITEMS.register("firefly_pollen",
            () -> new Item(new Item.Properties()));
    /** 发光酶（琉璃蘑菇林：琉璃蘑菇掉落）。 */
    public static final DeferredItem<Item> GLOW_ENZYME = ITEMS.register("glow_enzyme",
            () -> new Item(new Item.Properties()));
    /** 琉璃蘑菇孢子（琉璃蘑菇林：琉璃蘑菇掉落）。 */
    public static final DeferredItem<Item> GLASS_MUSHROOM_SPORE = ITEMS.register("glass_mushroom_spore",
            () -> new Item(new Item.Properties()));

    // ===== 银木蝶相关（14097 / V2.5 §4.1）=====
    /** 银木蝶翼：银木蝶掉落物（唯一来源：玩家亲手击杀银木蝶）。 */
    public static final DeferredItem<Item> SILVER_MOTH_WING = ITEMS.register("silver_moth_wing",
            () -> new Item(new Item.Properties()));
    /** 银木蝶刷怪蛋（调试用；正常玩法银木蝶仅由破坏光屑堆触发）。 */
    public static final DeferredItem<Item> SILVER_MOTH_SPAWN_EGG = ITEMS.register("silver_moth_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.SILVER_MOTH, 0xE6ECF8, 0xB4C8F0,
                    new Item.Properties()));
    /** 炽灵刷怪蛋（调试/测试用；正常玩法灼焰星群系自然生成）。 */
    public static final DeferredItem<Item> BLAZE_SPIRIT_SPAWN_EGG = ITEMS.register("blaze_spirit_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.BLAZE_SPIRIT, 0xFF6A1A, 0xFFE08A,
                    new Item.Properties()));
    /** 荧光水瓶：饮用获夜视 30s + 速度 10s + 生命恢复II 10s（V2.5 §4.2，桶/瓶取消耗源）。 */
    public static final DeferredItem<Item> GLOW_WATER_BOTTLE = ITEMS.register("glow_water_bottle",
            () -> new sfmod.etbw4.core.item.GlowWaterBottleItem(new Item.Properties()
                    .stacksTo(1).craftRemainder(net.minecraft.world.item.Items.GLASS_BOTTLE)));

    // 方块物品（与 ModBlocks 同 ID 自动注册；1.21.1 起 registerSimpleBlockItem 在 Items 侧）
    static {
        ITEMS.registerSimpleBlockItem(ModBlocks.ENERGY_STORAGE);
        ITEMS.registerSimpleBlockItem(ModBlocks.CHARGE_PAD);
        ITEMS.registerSimpleBlockItem(ModBlocks.STARLIGHT_CHARGER);
        ITEMS.registerSimpleBlockItem(ModBlocks.STARLIGHT_CHARGER_MK2);
        ITEMS.registerSimpleBlockItem(ModBlocks.STARLIGHT_CHARGER_MK3);
        ITEMS.registerSimpleBlockItem(ModBlocks.STARLIGHT_CHARGER_CREATIVE);
        ITEMS.registerSimpleBlockItem(ModBlocks.ICE_CRYSTAL);
        ITEMS.registerSimpleBlockItem(ModBlocks.WINDRITE_BLOCK);
        // 星体唱片机（14081）三级
        ITEMS.registerSimpleBlockItem(ModBlocks.STAR_JUKEBOX_MK1);
        ITEMS.registerSimpleBlockItem(ModBlocks.STAR_JUKEBOX_MK2);
        ITEMS.registerSimpleBlockItem(ModBlocks.STAR_JUKEBOX_MK3);
        // 星球专属地形方块
        ITEMS.registerSimpleBlockItem(ModBlocks.CRYORA_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.HAUMEA_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_STONE);
        ITEMS.registerSimpleBlockItem(ModBlocks.VOLCANIC_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_FLAME_PLAIN_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_GEYSER);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_DEEPGROUND_ROCK);
        // 灼焰星 3 群系拆分新增方块（此前漏注册 BlockItem，创造栏 accept 无效 stack 崩溃）
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_SURFACE_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_ASH_STONE);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_ASH_FOREST_GRASS);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_ASH_WOOD);
        ITEMS.registerSimpleBlockItem(ModBlocks.KAUSIA_ASH_PLANKS);
        ITEMS.registerSimpleBlockItem(ModBlocks.BROTIA_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.BROTIA_GRASS);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_CARAMEL_SEA);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_VANILLA_FOREST);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_STRAWBERRY_MOUNTAIN);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_LOLLIPOP_FOREST);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_CHOCOLATE_CANYON);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_BLUEBERRY_FIREFLY);
        ITEMS.registerSimpleBlockItem(ModBlocks.MELABYSS_CORN_MOUNTAIN);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.PROXIMA_B_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.CERES_SURFACE_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.CERES_DEEPGROUND_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.TITAN_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.PLUTO_BROWN_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.PLUTO_ICY_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.PLUTO_RED_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.PLUTO_NITROGEN_CRYSTAL);
        // 塞德娜 + 奥尔特云
        ITEMS.registerSimpleBlockItem(ModBlocks.SEDNA_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.SEDNA_ETHANE_ICE);
        ITEMS.registerSimpleBlockItem(ModBlocks.SEDNA_THOLIN_CRYSTAL);
        ITEMS.registerSimpleBlockItem(ModBlocks.OORT_COMET_ICE);
        // 毒蚀星植被
        ITEMS.registerSimpleBlockItem(ModBlocks.BROTIA_TENDRIL);
        ITEMS.registerSimpleBlockItem(ModBlocks.BROTIA_SPORE);
        ITEMS.registerSimpleBlockItem(ModBlocks.BROTIA_BLIGHT);
        // 萨莱娅星生态资源方块
        ITEMS.registerSimpleBlockItem(ModBlocks.AZURE_CRYSTAL_ROCK);
        ITEMS.registerSimpleBlockItem(ModBlocks.AZURE_GRASS);
        ITEMS.registerSimpleBlockItem(ModBlocks.AMBER_LOG);
        ITEMS.registerSimpleBlockItem(ModBlocks.AMBER_LEAVES);
        ITEMS.registerSimpleBlockItem(ModBlocks.AMBER_GRASS);
        ITEMS.registerSimpleBlockItem(ModBlocks.SILVER_LOG);
        ITEMS.registerSimpleBlockItem(ModBlocks.SILVER_LEAVES);
        ITEMS.registerSimpleBlockItem(ModBlocks.DENSE_LOG);
        ITEMS.registerSimpleBlockItem(ModBlocks.DENSE_LEAVES);
        ITEMS.registerSimpleBlockItem(ModBlocks.RARE_HERB);
        ITEMS.registerSimpleBlockItem(ModBlocks.FIREFLY_FLOWER);
        ITEMS.registerSimpleBlockItem(ModBlocks.GLASS_MUSHROOM);
        ITEMS.registerSimpleBlockItem(ModBlocks.GLASS_STEM);
        // 萨莱娅 6 群系地表 + 银光屑堆（14097）
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_AZURE_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_AMBER_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_SILVER_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_VERDANT_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_FIREFLY_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SALEIA_GLASS_GROUND);
        ITEMS.registerSimpleBlockItem(ModBlocks.SILVER_GLITTER);
    }

    private ModItems() {
    }
}

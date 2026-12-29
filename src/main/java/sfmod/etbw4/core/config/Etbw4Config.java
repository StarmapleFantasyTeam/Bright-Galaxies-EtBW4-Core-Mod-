package sfmod.etbw4.core.config;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 服务端机制配置（demo37.0 / 14037 起 <b>type=SERVER</b>）：
 *
 * <p><b>Unbound 重制版</b>：自研飞船终端与跃迁链路已整体移除（warp_cinematic /
 * wormhole_enabled / wormhole_throat_seconds / wormhole_ui / old_wormhole_effect
 * 随航系统删除），跨维度航行由 Unbound 的火箭与深空航线承担。
 * 本配置目前承载保留机制的参数（后续新增项写在这里）。</p>
 *
 * <p><b>§78 星球天然磁场倍率</b>：六颗虚构星球按 server 配置固化——房主/OP 权威、
 * 客户端不可篡改（即用户所谓“作弊级配置统一走 server 配置”）；后期“天然取能”
 * 设备按 {@link #fieldMultiplier(ResourceLocation)} 读倍率，0 = 无天然磁场、设备不工作。
 * 倍率不是离散等级（3.8 / 1.8 这类小数装不进等级枚举），故用 DoubleValue 连续值。</p>
 *
 * <p>视觉设置类（面板/着色器/弹窗样式）在 {@link Etbw4ClientConfig}（CLIENT），
 * 用非作弊指令 {@code /etbw4} 快捷调整。</p>
 */
public final class Etbw4Config {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // ===== §78 星球天然磁场倍率（server 权威）=====
    // 键名用维度 path（行星 id），完整 id = etbw4:<path>，见 fieldMultiplier。

    /** 寒涡星：自身无原生磁场，蹭森勒尔（Senleer，冰巨星）的天然磁层，轨道距离适中——净 3.8×。 */
    public static final ModConfigSpec.DoubleValue FIELD_CRYORA = BUILDER
            .comment("寒涡星 cryora 磁场倍率：蹭森勒尔（冰巨星）天然磁层，距离适中；0=无磁场。")
            .defineInRange("planet_fields.cryora", 3.8D, 0.0D, 128.0D);

    /** 灼焰星：无天然磁场。 */
    public static final ModConfigSpec.DoubleValue FIELD_KAUSIA = BUILDER
            .comment("灼焰星 kausia 磁场倍率：无天然磁场；0=不产电。")
            .defineInRange("planet_fields.kausia", 0.0D, 0.0D, 128.0D);

    /** 毒蚀星：自带天然磁场——4×。 */
    public static final ModConfigSpec.DoubleValue FIELD_BROTIA = BUILDER
            .comment("毒蚀星 brotia 磁场倍率：天然磁场；0=无磁场。")
            .defineInRange("planet_fields.brotia", 4.0D, 0.0D, 128.0D);

    /** 蜜渊星：无天然磁场。 */
    public static final ModConfigSpec.DoubleValue FIELD_MELABYSS = BUILDER
            .comment("蜜渊星 melabyss 磁场倍率：无天然磁场；0=不产电。")
            .defineInRange("planet_fields.melabyss", 0.0D, 0.0D, 128.0D);

    /** 萨莱娅：自带天然磁场——1.8×。 */
    public static final ModConfigSpec.DoubleValue FIELD_SALEIA = BUILDER
            .comment("萨莱娅 saleia 磁场倍率：天然磁场；0=无磁场。")
            .defineInRange("planet_fields.saleia", 1.8D, 0.0D, 128.0D);

    /** 奥森利斯：人造卫星自带磁场发生器（人造级，非星球自身磁场）——3×。 */
    public static final ModConfigSpec.DoubleValue FIELD_ORSONLIS = BUILDER
            .comment("奥森利斯 orsonlis 磁场倍率：人造卫星自带磁场发生器（人造级），非星球原生磁场；0=关闭。")
            .defineInRange("planet_fields.orsonlis", 3.0D, 0.0D, 128.0D);

    // ===== §84 经济体系（进阶通信终端：SC↔银河币兑换 / 凭证定价）=====

    /** 信用点→银河币汇率：N 信用点 = 1 银河币（进阶通信终端双向兑换，默认 50）。 */
    public static final ModConfigSpec.IntValue CREDIT_TO_COIN = BUILDER
            .comment("信用点->银河币汇率：N 信用点 = 1 银河币（进阶通信终端双向兑换）。")
            .defineInRange("economy.credit_to_coin", 50, 1, 4096);

    /** 凭证售价：1 张远程交易凭证 = N 银河币（NPC 现场交易；addon 注册期固化进交易表，改价需重启）。 */
    public static final ModConfigSpec.IntValue CREDENTIAL_PRICE = BUILDER
            .comment("凭证售价：1 张远程交易凭证 = N 银河币（NPC 现场交易出售；改价需重启生效）。")
            .defineInRange("economy.credential_price", 5, 1, 4096);

    // ===== §195 Create Energy Compat（Unbound ↔ 机械动力能量互通，server 权威）=====

    /** 兼容总开关：false = 完全隔离（连 Unbound 原生 1:1 直通也一并屏蔽，两套能量互不往来）。 */
    public static final ModConfigSpec.BooleanValue CREATE_ENERGY_COMPAT = BUILDER
            .comment("Create Energy Compat: Unbound 与机械动力(Create)生态能量互通总开关。",
                    "false = 完全隔离：Unbound 设备不再接收/输出机械动力侧能量，两套能量互不往来。")
            .define("compat.create_energy_compat", true);

    // ===== 萨莱娅双饰品豁免：配置化 Curios 物品 ID（server 权威）=====
    /** 大气压调节器物品 ID（抵消 3.18atm：消缓慢II/挖掘疲劳I，虚弱II→I）。 */
    public static final ModConfigSpec.ConfigValue<String> SALEIA_PRESSURE_ITEM = BUILDER
            .comment("萨莱娅大气压调节器的物品 ID（Curios 槽）。默认 etbw4_core:env_module。")
            .define("saleia.pressure_item", "etbw4_core:env_module");

    /** 引力稳定装置物品 ID（抵消 1.26G：消剩余虚弱I；双持完全豁免）。 */
    public static final ModConfigSpec.ConfigValue<String> SALEIA_GRAVITY_ITEM = BUILDER
            .comment("萨莱娅引力稳定装置的物品 ID（Curios 槽）。默认 etbw4_core:field_device。")
            .define("saleia.gravity_item", "etbw4_core:field_device");

    /**
     * 机械动力能量单位 = N 倍 Unbound 能量单位（默认 0.8）。
     * 例：Unbound 每秒供能 20、机械动力同时每秒供能 50，
     * 机器实际充能速度 = 20 + 50 x 0.8 = 60 Unbound/秒。
     * 两套单位各用各的、可同时累加供能；换算产生的分数按设备逐 tick 进位累加，不丢能量。
     * 设 1.0 即恢复 Unbound 原生 1:1 直通口径。
     */
    public static final ModConfigSpec.DoubleValue CREATE_ENERGY_RATIO = BUILDER
            .comment("机械动力能量单位 = N 倍 Unbound 能量单位（默认 0.8）。",
                    "例：Unbound 每秒供能 20、机械动力同时每秒供能 50，机器实际充能 = 20 + 50x0.8 = 60 Unbound/秒。",
                    "两套单位各用各的、可同时累加供能，分数逐 tick 进位不丢能量；设 1.0 恢复原生 1:1 直通。")
            .defineInRange("compat.create_energy_ratio", 0.8D, 0.05D, 20.0D);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Etbw4Config() {
    }
    /**
     * 查询某维度的天然磁场倍率（未列出的维度一律 0 = 无磁场、不产电）。
     *
     * <p>只认 {@code etbw4} 命名空间下的六颗虚构星球 id（完整 id 形如 {@code etbw4:cryora}）；
     * 主世界、霜原星、木卫六等其余维度一律返回 0。倍率为连续 Double（3.8 / 1.8 等）。</p>
     */
    public static double fieldMultiplier(ResourceLocation dimension) {
        if (dimension == null || !"etbw4".equals(dimension.getNamespace())) return 0.0D;
        return switch (dimension.getPath()) {
            case "cryora"   -> safe(FIELD_CRYORA);
            case "kausia"   -> safe(FIELD_KAUSIA);
            case "brotia"   -> safe(FIELD_BROTIA);
            case "melabyss" -> safe(FIELD_MELABYSS);
            case "saleia"   -> safe(FIELD_SALEIA);
            case "orsonlis" -> safe(FIELD_ORSONLIS);
            default         -> 0.0D;
        };
    }

    /** 防御式读取 SERVER 配置：物理客户端 / 配置未就绪时返回默认值，绝不抛异常。 */
    private static double safe(ModConfigSpec.DoubleValue value) {
        try {
            return value.get();
        } catch (Throwable t) {
            return value.getDefault();
        }
    }

    /** IntValue 防御式读取（同 {@link #safe}；addon 注册期配置未加载时回落默认值）。 */
    public static int safeInt(ModConfigSpec.IntValue value) {
        try {
            return value.get();
        } catch (Throwable t) {
            return value.getDefault();
        }
    }

    /** 信用点→银河币汇率（N 信用点 = 1 银河币；防御式）。 */
    public static int creditToCoin() {
        return safeInt(CREDIT_TO_COIN);
    }

    /** 凭证售价（银河币/张；防御式，addon 注册期回落默认值）。 */
    public static int credentialPrice() {
        return safeInt(CREDENTIAL_PRICE);
    }

    /** Create Energy Compat 是否启用（§195；防御式，配置未就绪回落 true）。 */
    public static boolean createEnergyCompat() {
        try {
            return CREATE_ENERGY_COMPAT.get();
        } catch (Throwable t) {
            return CREATE_ENERGY_COMPAT.getDefault();
        }
    }

    /** 机械动力→Unbound 换算率（§195；防御式并夹取到合法区间，默认 0.8）。 */
    public static double createEnergyRatio() {
        double v;
        try {
            v = CREATE_ENERGY_RATIO.get();
        } catch (Throwable t) {
            v = CREATE_ENERGY_RATIO.getDefault();
        }
        return Math.max(0.05D, Math.min(20.0D, v));
    }
}

package sfmod.etbw4.core.planet.env;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.config.Etbw4Config;
import sfmod.etbw4.core.planet.SaleiaKeys;

/**
 * 星球环境规格（V5.2 §6 / §6.2，V5.4 增补）：每颗已实装星球的环境框架参数。
 *
 * <ul>
 *   <li><b>温度类型</b> {@link TempType}：决定无防护时持续施加的环境威胁；</li>
 *   <li><b>天气事件</b> {@link WeatherKind}：寒涡星冰雹雨（70% 概率 / 28,000 刻）、
 *       灼焰星烈焰雨（40% 概率 / 32,800 刻），为<b>星球自定义天气类型</b>
 *       （不再以原版雨/晴为载体），状态存于 {@link PlanetWeatherState}，
 *       由 {@link PlanetEnvHandler} 的天气状态机驱动；</li>
 *   <li><b>昼夜</b>：萨莱娅 30 小时（由 SaleiaEnvHandler 的回拨逻辑承载）；
 *       比邻星 b 23680 tick（不稳定、非完全潮汐锁定）；毒蚀星 43000 tick（近日点/远日点）；其余默认。</li>
 * </ul>
 *
 * <p>V5.4 变更：原「霜原星」更名为真实天体 <b>比邻星 b（Proxima B）</b>
 * （叙事由 SE 原版比邻星 Proxima Centauri 承接），并新增
 * <b>奥森利斯 Orsonlis</b>——萨莱娅的科技金属人造卫星（非必须前往的分支星球）。
 */
public enum PlanetEnvs {

    /**
     * 比邻星 b Proxima B（起点，原「霜原星」更名的真实天体）：已知距太阳系最近的系外行星（4.24 光年）。
     * 大气可呼吸，无环境威胁。昼长不稳定（23680 tick ≈0.987 MC 日，缓慢漂移），
     * 但不完全潮汐锁定——保留昼夜交替，从而保留昼夜温差。
     */
    PROXIMA_B("proxima_b", TempType.NONE, WeatherKind.NONE, 0f, 0),

    /** 寒涡星：-220°C 极寒，寒涡风暴 70% / 28,000 刻（轮次制），风暴期间按 64 格网格生成冰晶。 */
    CRYORA("cryora", TempType.FREEZE, WeatherKind.VORTEX_STORM, 0.70f, 28_000),

    /** 灼焰星：260°C 恒温，烈焰雨 40% / 32,800 刻，雨停后 5 秒余烬延迟（着火不立刻灭）。 */
    KAUSIA("kausia", TempType.SCORCH, WeatherKind.FLAME_RAIN, 0.40f, 32_800),

    /**
     * 毒蚀星：腐蚀炼狱，无防护持续中毒 + 护甲腐蚀（防护物：耐蚀合金）。
     * 昼长 43000 tick；近日点/远日点轨道：近日点恒星视大小 2.06 倍 / 均温 80°C，
     * 远日点 0.73 倍 / 均温 30°C（视大小动态由 Etbw4SkyProfile.sizeScale 实现）。
     */
    BROTIA("brotia", TempType.CORROSIVE, WeatherKind.NONE, 0f, 0),

    /** 蜜渊星：甜美前兆，糖浆黏滞（缓慢），落入焦糖海（水）加倍。 */
    MELABYSS("melabyss", TempType.STICKY, WeatherKind.NONE, 0f, 0),

    /** 萨莱娅星（终局）：3.18 atm / 1.26G / 30 小时昼夜。 */
    SALEIA("saleia", TempType.PRESSURE, WeatherKind.NONE, 0f, 0),

    /**
     * 奥森利斯 Orsonlis（萨莱娅的科技金属人造卫星，分支星球）：
     * 206 K（≈-67°C）低温 + 0.05 atm 稀薄人造大气，无特殊天气。
     * 地表为纯铁块；公转周期 = 萨莱娅昼夜循环 × 1.34。
     */
    ORSONLIS("orsonlis", TempType.FREEZE, WeatherKind.NONE, 0f, 0);

    /** 环境威胁类型（决定无防护时的 Debuff 结算分支）。 */
    public enum TempType {
        /** 无环境威胁（霜原星）。 */
        NONE,
        /** 极寒冻伤（寒涡星 -220°C）：冻伤伤害 + 缓慢；环境调节模块豁免。 */
        FREEZE,
        /** 高温灼烧（灼焰星 260°C）：持续点燃；抗热模块豁免。 */
        SCORCH,
        /** 腐蚀大气（毒蚀星）：中毒 + 护甲耐久损耗；防护物待定。 */
        CORROSIVE,
        /** 糖浆黏滞（蜜渊星）：缓慢 I；环境调节模块豁免。 */
        STICKY,
        /** 高气压 + 高重力（萨莱娅）：由 SaleiaEnvHandler 结算。 */
        PRESSURE
    }

    /** 星球天气事件类型（14077 起按注册 ID 定名，写入存档）。 */
    public enum WeatherKind {
        /** 无特殊天气。 */
        NONE("none"),
        /** 寒涡风暴（vortex_storm，寒涡星基础极端天气）：定向斜雪 + 风推；
         *  可作为风晶冰雹的前置 / 伴随天气。 */
        VORTEX_STORM("vortex_storm"),
        /** 风晶冰雹（windrite_hail，寒涡星核心资源天气）：地表缓缓凝结风晶冰晶块，
         *  采集得 windrite_shards（主线关键资源）；特效复用寒涡斜雪 + 风推。 */
        WINDRITE_HAIL("windrite_hail"),
        /** 烈焰雨（flame_rain，灼焰星）：露天点燃，雨停后 100 刻余烬延迟。 */
        FLAME_RAIN("flame_rain"),
        /** 银树飘落（silver_fall，萨莱娅 · 银树森林）：仅夜间触发，定时在银树附近生成
         *  银光屑堆（≤3 层），天亮强制结束但已存光屑保留（V2.5 §4.4）。 */
        SILVER_FALL("silver_fall");

        private final String id;

        WeatherKind(String id) {
            this.id = id;
        }

        /** 注册 ID（存档 NBT 与指令使用）。 */
        public String id() {
            return id;
        }

        /** 按注册 ID 查找；未知 / null 一律回 NONE（存档容错）。 */
        public static WeatherKind byId(String id) {
            for (WeatherKind k : values()) {
                if (k.id.equals(id)) {
                    return k;
                }
            }
            return NONE;
        }
    }

    /**
     * 星球的第二天气（同一星球可轮替的事件）。当前仅寒涡星有
     * {@link WeatherKind#WINDRITE_HAIL}；其余星球返回 {@link WeatherKind#NONE}。
     */
    public WeatherKind altWeather() {
        return this == CRYORA ? WeatherKind.WINDRITE_HAIL : WeatherKind.NONE;
    }

    /** 烈焰雨余烬延迟：雨停后 5 秒（100 刻）内露天持续点燃。 */
    public static final int EMBER_TICKS = 100;
    /** 冰晶生成网格间距（V5.2 §6.2：仅在寒涡风暴期间生成冰晶，64 格间距）。 */
    public static final int ICE_GRID_SPACING = 64;
    /** 寒涡风暴单轮时长上限（刻）：每轮 ≤2000 刻，风向固定。 */
    public static final int STORM_ROUND_MAX_TICKS = 2000;
    /** 寒涡风暴风推强度（每 tick 速度增量）。 */
    public static final double STORM_PUSH_STRENGTH = 0.03;

    private final String id;
    private final TempType tempType;
    private final WeatherKind weather;
    private final float weatherChance;
    private final int weatherDuration;

    PlanetEnvs(String id, TempType tempType, WeatherKind weather, float weatherChance, int weatherDuration) {
        ResourceLocation loc = ResourceLocation.fromNamespaceAndPath("etbw4", id);
        this.id = id;
        this.tempType = tempType;
        this.weather = weather;
        this.weatherChance = weatherChance;
        this.weatherDuration = weatherDuration;
        this.dimension = ResourceKey.create(Registries.DIMENSION, loc);
    }

    private final ResourceKey<Level> dimension;

    public String id() {
        return id;
    }

    public ResourceKey<Level> dimension() {
        return dimension;
    }

    public TempType tempType() {
        return tempType;
    }

    public WeatherKind weather() {
        return weather;
    }

    /** 天气事件触发概率（晴期判定时转雨的概率）。 */
    public float weatherChance() {
        return weatherChance;
    }

    /** 天气事件持续时长（刻）。 */
    public int weatherDuration() {
        return weatherDuration;
    }

    /**
     * 该星球的天然磁场倍率（§78）：运行时从 SERVER 配置实时读取，不固化在枚举构造期
     * （倍率可由 OP 用配置改，取值必须跟随最新值）。0 = 无天然磁场，天然取能设备不工作。
     *
     * <p>Unbound 的环境 API 无磁场维度属性（只有空气/热/酸/重力/失重），故磁场作为
     * etbw4 自研环境属性补在此处；真源在 {@link Etbw4Config#fieldMultiplier(ResourceLocation)}。</p>
     */
    public double fieldMultiplier() {
        return Etbw4Config.fieldMultiplier(dimension.location());
    }

    /** 按维度查找环境规格；非星球维度返回 null。 */
    @Nullable
    public static PlanetEnvs byDimension(ResourceKey<Level> dimension) {
        for (PlanetEnvs env : values()) {
            if (env.dimension.equals(dimension)) return env;
        }
        return null;
    }

    /**
     * 按维度查天然磁场倍率（§78）：星球维度读配置，非星球维度一律 0。
     * 供后期「天然取能器」等设备直接按环境规格取值。
     */
    public static double fieldMultiplier(ResourceKey<Level> dimension) {
        PlanetEnvs env = byDimension(dimension);
        return env == null ? 0.0D : env.fieldMultiplier();
    }

    static {
        // 校验：萨莱娅的键必须与既有 SaleiaKeys 一致，避免两处定义漂移
        if (!SALEIA.dimension.equals(SaleiaKeys.SALEIA_DIMENSION)) {
            throw new IllegalStateException("PlanetEnvs.SALEIA dimension mismatch with SaleiaKeys");
        }
    }
}

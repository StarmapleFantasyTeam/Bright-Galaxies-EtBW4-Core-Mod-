package sfmod.etbw4.core.client.render;

import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 单个维度的自定义天空配置（数据来源：{@code EtBW4_System.txt}）。
 *
 * <p>每个维度一套 profile，由 {@code data/etbw4/dimension_type/<id>.json} 的
 * {@code "effects": "etbw4:<id>"} 指定，并在客户端
 * {@code RegisterDimensionSpecialEffectsEvent} 中注册为 {@link Etbw4SkyEffects}。
 *
 * <p>颜色为 ARGB int；贴图全部位于 {@code assets/etbw4_core/textures/sky/}。
 */
public final class Etbw4SkyProfile {

    /** 主恒星辉光星 Luminae（F7V，2.06 M☉ / 1.383 L☉）—— 暖黄白（其余维度沿用）。 */
    public static final ResourceLocation SUN_LUMINAE = rl("star_yellow");
    /** 萨莱娅天空专用 Luminae 恒星盘（14087）：由用户给的 10×10 star_luminae.png
     *  橙色放射配色重制为 128² 圆形公告板（四角透明，避免小方块），盘面填充率 ~0.464。 */
    public static final ResourceLocation STAR_LUMINAE_SKY = rl("star_luminae_sky");
    /** 红矮星比邻星（Proxima Centauri，M5.5Ve）—— 比邻星 b 的天空主星，最大。 */
    public static final ResourceLocation STAR_RED_DWARF = rl("star_red_dwarf");
    /** 黄 / 橙矮星（南门二 A/B）—— 比邻星 b 天空中的两颗很小伴星。 */
    public static final ResourceLocation STAR_YELLOW = rl("star_yellow");
    /** 白星（备用）。 */
    public static final ResourceLocation STAR_WHITE = rl("star_white");
    /** 奥森利斯 Orsonlis —— 萨莱娅的科技金属人造卫星。 */
    public static final ResourceLocation MOON_ORSONLIS = rl("moon_orsonlis");
    /** 萨莱娅星本体（从奥森利斯天空回看）。 */
    public static final ResourceLocation PLANET_SALEIA = rl("planet_saleia");
    /** 萨莱娅的太阳（用户提供图1：橙黄同心放射）。 */
    public static final ResourceLocation STAR_ORANGE = rl("star_orange");
    /** 寒涡星天空中的母行星（气态巨行星霜主星，用户提供图2：冰蓝云雾带状）。 */
    public static final ResourceLocation STAR_GAS = rl("star_gas");
    /** 卡戎 Charon —— 冥王星的卫星（冥王星天空渲染；星图不添加本体）。 */
    public static final ResourceLocation MOON_CHARON = rl("moon_charon");

    /**
     * 「地球看太阳」的视直径基准 = 17.0°。
     *
     * <p>取原版太阳四边形的规格：30×30 单位、位于 y=+100 →
     * {@code 2·atan(15/100) = 16.99°}。原版太阳即地球的太阳，
     * 且其贴图（sun.png）圆盘<b>填满整个四边形</b>（实测 alpha≥128 半径 = 1.000），
     * 因此 17.0° 既是四边形口径也是<b>观感口径</b>的 1.00×。</p>
     *
     * <p>本模组的天体公告板把整张贴图映射到四边形上，而自制星体贴图的
     * 有效圆盘只填充四边形的 40%~61%（见 {@link #discFill}）。若直接按
     * 17.0×比例 填名义视直径，实际观感会偏小 2 倍以上。因此用户给定的
     * 比例（寒涡星 0.90 / 灼焰星 1.238 / 蜜渊星 1.00 / 毒蚀星 1.181 /
     * 萨莱娅 1.04）须经 {@link #apparentSize} 按贴图填充率反算，
     * 保证「看天空时的观感大小」与地球太阳精确成比例。</p>
     */
    public static final float SUN_EARTH_BASELINE_DEG = 17.0F;

    /**
     * 各贴图的有效圆盘填充率 = alpha≥128 半径 / 四边形半宽（PIL 实测中位数）。
     *
     * <p>公告板四边形半宽 = {@code bodyRadius·tan(名义视直径/2)}，
     * 贴图圆盘半径 = 填充率 × 四边形半宽，故观感视直径 =
     * {@code 2·atan(填充率·tan(名义视直径/2))}。</p>
     */
    private static float discFill(ResourceLocation texture) {
        if (texture.equals(STAR_RED_DWARF)) return 0.609F;   // star_red_dwarf.png
        if (texture.equals(STAR_ORANGE)) return 0.453F;      // star_orange.png
        if (texture.equals(STAR_LUMINAE_SKY)) return 0.464F; // star_luminae_sky.png（14087 圆形恒星盘）
        if (texture.equals(STAR_GAS)) return 0.453F;         // star_gas.png
        if (texture.equals(STAR_WHITE)) return 0.406F;       // star_white.png
        if (texture.equals(PLANET_SALEIA)) return 0.656F;    // planet_saleia.png
        return 0.438F;                                       // star_yellow.png（SUN_LUMINAE）
    }

    /**
     * 由「相对地球太阳的观感比例」反算名义视直径（度）。
     *
     * <p>解 {@code 2·atan(k·tan(θ/2)) = 17.0° × ratio}：
     * {@code θ = 2·atan(tan(17.0°·ratio/2) / k)}，k = {@link #discFill}。</p>
     */
    private static float apparentSize(ResourceLocation texture, float earthRatio) {
        double visibleDeg = SUN_EARTH_BASELINE_DEG * earthRatio;
        double t = Math.tan(Math.toRadians(visibleDeg * 0.5F)) / discFill(texture);
        return (float) Math.toDegrees(2.0 * Math.atan(t));
    }

    private static ResourceLocation rl(String name) {
        // 原版纹理 ResourceLocation 必须显式带 ".png"（如 textures/environment/sun.png），
        // TextureManager 不会自动补扩展名；漏写会 FileNotFoundException → 紫黑棋盘格
        //（demo36.1 修复：冥王星星空/恒星/卡戎全部丢失贴图的根因）。
        return ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "textures/sky/" + name + ".png");
    }

    private static final int K = 0xFF;

    /** 昼：天顶色 / 地平色；夜：夜空基调（fog 与星空底）。 */
    public record SkyColors(int zenith, int horizon, int night) {
    }

    private final ResourceLocation effectsId;
    private final SkyColors day;
    private final SkyColors night;
    private final int starTint;
    private final float starBrightness;
    private final int starCount;
    private final int starSeed;
    private final float dayStarBrightness;
    private final List<CelestialBody> bodies;
    /** 可选：视直径随世界时刻的倍率函数（rawDayTicks → 倍率），用于近日点/远日点恒星大小变化；默认恒 1。 */
    private final java.util.function.DoubleUnaryOperator sizeScaleFn;

    private Etbw4SkyProfile(ResourceLocation effectsId, SkyColors day, SkyColors night,
                            int starTint, float starBrightness, int starCount, int starSeed,
                            float dayStarBrightness, List<CelestialBody> bodies) {
        this(effectsId, day, night, starTint, starBrightness, starCount, starSeed,
                dayStarBrightness, bodies, null);
    }

    private Etbw4SkyProfile(ResourceLocation effectsId, SkyColors day, SkyColors night,
                            int starTint, float starBrightness, int starCount, int starSeed,
                            float dayStarBrightness, List<CelestialBody> bodies,
                            java.util.function.DoubleUnaryOperator sizeScaleFn) {
        this.effectsId = effectsId;
        this.day = day;
        this.night = night;
        this.starTint = starTint;
        this.starBrightness = starBrightness;
        this.starCount = starCount;
        this.starSeed = starSeed;
        this.dayStarBrightness = dayStarBrightness;
        this.bodies = List.copyOf(bodies);
        this.sizeScaleFn = sizeScaleFn;
    }

    public ResourceLocation effectsId() {
        return effectsId;
    }

    public SkyColors day() {
        return day;
    }

    public SkyColors night() {
        return night;
    }

    public int starTint() {
        return starTint;
    }

    public float starBrightness() {
        return starBrightness;
    }

    public int starCount() {
        return starCount;
    }

    public int starSeed() {
        return starSeed;
    }

    /**
     * 白昼星空亮度系数 0..1：白昼（nightFactor≈0）时仍能透出的星空强度。
     * 0 = 白昼无星（默认，与地球一致）；毒蚀星取 0.34（深紫天幕 34% 透感）。
     */
    public float dayStarBrightness() {
        return dayStarBrightness;
    }

    public List<CelestialBody> bodies() {
        return bodies;
    }

    /**
     * 天体视直径在当前时刻的倍率（默认 1）。毒蚀星用它在近日点(2.06)/远日点(0.73)间平滑变化。
     */
    public float sizeScale(double rawDayTicks) {
        return sizeScaleFn == null ? 1.0F : (float) sizeScaleFn.applyAsDouble(rawDayTicks);
    }

    // ------------------------------------------------------------------
    // 注册表
    // ------------------------------------------------------------------

    private static final Map<ResourceLocation, Etbw4SkyProfile> PROFILES = new LinkedHashMap<>();

    public static void bootstrap() {
        if (!PROFILES.isEmpty()) {
            return;
        }
        build();
    }

    /** 取 profile；未注册时返回 null。 */
    public static Etbw4SkyProfile get(ResourceLocation effectsId) {
        return PROFILES.get(effectsId);
    }

    public static Iterable<Etbw4SkyProfile> all() {
        return PROFILES.values();
    }

    // ------------------------------------------------------------------
    // 各星球配置
    // ------------------------------------------------------------------

    /**
     * 主恒星 Luminae 的视直径基准：F7V（1.2 R☉ / 1.383 L☉），三组质心距母恒星约 0.16 光年
     * （≈10,000 AU）。按设定「压缩进同一星系」取可见圆面的艺术化口径，
     * 组 A 最远故略小、组 C 最近故略大。
     *
     * <p>V5.5 起改为按用户给定比例相对「地球看太阳」：
     * 寒涡星 ×0.90、灼焰星 ×1.238、蜜渊星 ×1.00、毒蚀星 ×1.181、萨莱娅 ×1.04。
     */
    private static CelestialBody sun(ResourceLocation texture, float sizeDeg, int tint,
                                     float noonAz, float noonEl) {
        return new CelestialBody(texture, sizeDeg, noonAz, noonEl, 24000.0F, 0.0F, tint, true, 1.0F);
    }

    /** 奥森利斯（及萨莱娅回看）的公转周期：昼夜循环的 1.34 倍 —— 比一昼夜慢 34%。 */
    public static final float ORSONLIS_PERIOD_TICKS = 24000.0F * 1.34F;

    private static void build() {
        // ===== 寒涡星 Cryora（500 光年阶段 · 气态巨行星霜主星的冰霜卫星）=====
        // 自转 0.65 d / 倾角 28° / 升交点 120°；Hue 0.55 · Sat 0.8 · 18 atm（V5.5：原 0.03 atm 上调）
        // 天空中悬挂的是母行星霜主星（Glacia，气态巨行星，不可前往）；
        // 18 倍大气压挡住 26% 母行星光 → alpha 0.74
        // 原「霜原星 Glacio」已合并入寒涡星；夜晚可见极稀薄大气下的密集星空。
        // demo20 修复：①补上真正的主恒星（随昼夜升落，与光照同步——此前缺失导致
        //   「天体恒挂而光照昼夜循环」的观感割裂）；②母行星改为普通 alpha 混合
        //   （原附加发光使它在夜间亮得像第二颗太阳，被误认为昼夜不同步）。
        register("cryora",
                new SkyColors(argb(K, 0x40, 0x56, 0x78), argb(K, 0x68, 0x80, 0x9C), argb(K, 0x05, 0x08, 0x12)),
                new SkyColors(argb(K, 0x06, 0x0A, 0x16), argb(K, 0x10, 0x18, 0x28), argb(K, 0x02, 0x03, 0x06)),
                0xFFBFD4FF, 1.20F, 2200, 0x1C2, 0.0F,
                List.of(
                        // 主恒星 Luminae：随 24000 tick 昼夜正常升落（与原版光照同锚点）
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.55F), 0xFFF8F0E0, 200.0F, 62.0F),
                        // 母行星霜主星（气态巨行星）：潮汐锁定 → 恒定悬挂空中，不随时间升落；
                        // 观感 = 地球看太阳 × 0.90；alpha 0.74 = 26% 被 18 倍大气压挡住；
                        // glow=false —— 行星反射光，夜间随天幕变暗，不再像发光恒星
                        new CelestialBody(STAR_GAS, apparentSize(STAR_GAS, 0.90F), 160.0F, 48.0F,
                                24000.0F, 0.0F, 0xFFF0F8FF, false, 0.74F, true)));

        // ===== 灼焰星 Kausia（500 光年阶段 · 绕质心 A）=====
        // 自转 0.80 d / 倾角 15° / 升交点 -35°；Hue 0.08 · Sat 1.2 橙色天空，0.12 atm
        // 视直径 = 地球看太阳 × 1.238（+23.8%）
        register("kausia",
                new SkyColors(argb(K, 0x8C, 0x46, 0x1A), argb(K, 0xFF, 0x8A, 0x3C), argb(K, 0x0A, 0x04, 0x02)),
                new SkyColors(argb(K, 0x0E, 0x05, 0x02), argb(K, 0x1C, 0x0A, 0x04), argb(K, 0x03, 0x01, 0x01)),
                0xFFFFD2A6, 1.00F, 1300, 0x2A3, 0.0F,
                List.of(sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 1.238F), 0xFFFFB27A, 168.0F, 66.0F)));

        // ===== 毒蚀星 Brotia（1000 光年阶段 · 绕质心 B）=====
        // 自转 1.10 d / 倾角 18° / 升交点 40°；Hue 0.25 · Sat 1.4 黄绿毒雾，2.4 atm
        // 昼长 43000 tick；近日点/远日点轨道（周期同昼长）：
        //   近日点(t=0)   恒星视大小 = 地球太阳 ×2.06，平均温度 80°C
        //   远日点(t=21500) 恒星视大小 = 地球太阳 ×0.73，平均温度 30°C
        // 视直径按余弦在 0.73..2.06 间平滑变化（中值 1.395 / 振幅 0.665）。
        final double BROTIA_ORBIT = 43000.0;
        register("brotia",
                // 深紫色天幕（毒雾弥漫）；dayStarBrightness 0.34 = 白昼透出稀疏星空（34% 透感），夜晚完整星空
                new SkyColors(argb(K, 0x2A, 0x10, 0x3C), argb(K, 0x4C, 0x22, 0x60), argb(K, 0x08, 0x02, 0x12)),
                new SkyColors(argb(K, 0x12, 0x06, 0x1E), argb(K, 0x22, 0x0E, 0x30), argb(K, 0x03, 0x01, 0x08)),
                0xFFE2CCF0, 1.00F, 1200, 0x3B4, 0.34F,
                List.of(sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 1.0F), 0xFFD8E878, 194.0F, 60.0F)),
                t -> 1.395 + 0.665 * Math.cos(2.0 * Math.PI * t / BROTIA_ORBIT));

        // ===== 蜜渊星 Melabyss（1000 光年阶段 · 绕质心 B）=====
        // 自转 1.05 d / 倾角 22° / 升交点 60°；Hue 0.95 · Sat 1.3 亮粉天空 + 暗黄霞光，1.1 atm
        // 视直径 = 地球看太阳 × 1.00（与地球相同）
        // 按用户要求：不渲染 Melabyss I / II，本维度只有主恒星。
        register("melabyss",
                new SkyColors(argb(K, 0xE8, 0x7A, 0xA6), argb(K, 0xFF, 0xB4, 0xC8), argb(K, 0x10, 0x06, 0x0C)),
                new SkyColors(argb(K, 0x14, 0x08, 0x12), argb(K, 0x24, 0x10, 0x20), argb(K, 0x04, 0x02, 0x04)),
                0xFFFFD8E6, 1.05F, 1500, 0x4C5, 0.0F,
                List.of(sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 1.00F), 0xFFFFD9C8, 164.0F, 64.0F)));

        // ===== 萨莱娅星 Saleia（一万光年之外 · 绕质心 C）=====
        // 自转 1.25 d（30 h）/ 倾角 16° / 升交点 -35°；Hue 0.62 · Sat 1.25 深邃靛蓝，3.18 atm
        // 太阳贴图 = 用户给的 star_luminae.png（Luminae 本体，14087 改用）——
        // 原 10×10 全不透明小图会渲染成方块，故据其橙黄放射配色重制为 128² 圆形公告板
        // star_luminae_sky.png（四角透明）；视直径 = 地球看太阳 × 1.04（+4%）。
        // 附带 Orsonlis「奥森利斯」科技金属人造卫星（R=83,000 km，距地表 627,040 km）。
        register("saleia",
                new SkyColors(argb(K, 0x1C, 0x26, 0x66), argb(K, 0x46, 0x5C, 0xA8), argb(K, 0x04, 0x06, 0x14)),
                new SkyColors(argb(K, 0x05, 0x08, 0x1C), argb(K, 0x0C, 0x14, 0x30), argb(K, 0x01, 0x02, 0x06)),
                0xFFC8D8FF, 0.95F, 1400, 0x5D6, 0.0F,
                List.of(
                        sun(STAR_LUMINAE_SKY, apparentSize(STAR_LUMINAE_SKY, 1.04F), 0xFFFFF4E8, 192.0F, 70.0F),
                        // 潮汐锁定 → 天空中近乎静止的金属巨构；公转周期 = 昼夜循环 × 1.34
                        new CelestialBody(MOON_ORSONLIS, 11.5F, 118.0F, 41.0F,
                                ORSONLIS_PERIOD_TICKS, 0.18F, 0xFFD8E0EC, false, 1.0F)));

        // ===== 比邻星 b Proxima B（原「霜原星」更名的真实天体）=====
        // 已知距太阳系最近的系外行星（4.24 光年），绕红矮星比邻星（M5.5Ve）公转。
        // 昼长不稳定（红矮星周期略偏离标准 MC 日 → 昼夜节奏缓慢漂移），但【不完全潮汐锁定】：
        // 保留昼夜交替，从而保留真实的昼夜温差（完全锁定会一面永昼一面永夜，温差机制失效）。
        // 天空按用户要求渲染：1 颗最大的红矮星（本地主星）+ 南门二双星 A/B（两颗很小的黄色恒星）。
        final float PROXIMA_DAY = 23680.0F; // ≈0.987 MC 日：比标准日略短，形成缓慢漂移的"不稳定昼长"
        register("proxima_b",
                new SkyColors(argb(K, 0x5C, 0x3C, 0x34), argb(K, 0x8A, 0x5C, 0x48), argb(K, 0x06, 0x03, 0x03)),
                new SkyColors(argb(K, 0x08, 0x04, 0x03), argb(K, 0x14, 0x0A, 0x08), argb(K, 0x02, 0x01, 0x01)),
                0xFFFFC8B0, 1.30F, 2400, 0x6E7, 0.0F,
                List.of(
                        // 红矮星：最大，提供主照明，随本地「日」升落。
                        // 直接裸值 = 公告板四边形名义口径（度），沿用原版正方形贴图风格，
                        // 与贴图填充率（star_red_dwarf.png ≈ 0.609）相乘得到观感口径。
                        // 想要更大/更小直接改这个 18.0F 即可（≈地球太阳观感的 0.65 倍）。
                        new CelestialBody(STAR_RED_DWARF, 18.0F, 205.0F, 58.0F,
                                PROXIMA_DAY, 0.05F, 0xFFFFC8A0, true, 1.0F),
                        // 南门二 A（G2V）/ B（K1V）：极小、同初相 → 天空中始终成双
                        new CelestialBody(STAR_YELLOW, 4.2F, 292.0F, 33.0F,
                                24000.0F * 240.0F, 0.42F, 0xFFFFF6D8, true, 1.0F),
                        new CelestialBody(STAR_YELLOW, 3.4F, 299.0F, 27.0F,
                                24000.0F * 240.0F, 0.42F, 0xFFFFE8B8, true, 1.0F)));

        // ===== 奥森利斯 Orsonlis（萨莱娅的人造金属卫星 · 分支星球）=====
        // 与萨莱娅潮汐锁定；Hue 0.58 · Sat 0.5 冷灰蓝人造大气边缘光，0.05 atm
        // 地表为纯铁块（minecraft:iron_block）；非必须前往的分支星球。
        register("orsonlis",
                new SkyColors(argb(K, 0x2C, 0x3A, 0x54), argb(K, 0x58, 0x6E, 0x92), argb(K, 0x03, 0x04, 0x08)),
                new SkyColors(argb(K, 0x04, 0x06, 0x0C), argb(K, 0x0A, 0x10, 0x1C), argb(K, 0x01, 0x01, 0x03)),
                0xFFD0DCEC, 1.25F, 2400, 0x7F8, 0.0F,
                List.of(
                        // 与萨莱娅同看 Luminae：观感同样为地球太阳 × 1.04（距离只差 71 万 km，可忽略）
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 1.04F), 0xFFE6EEF8, 165.0F, 55.0F),
                        // 从奥森利斯回看萨莱娅：R=7,964 km / 距质心 710,040 km → 视直径约 1.3°，
                        // 此处略放大到 2.6° 以便在天空中辨识；连同其冰晶巨环一起入画。
                        // 公转周期与萨莱娅看卫星一致（潮汐锁定同一周期 = 昼夜 × 1.34）。
                        new CelestialBody(PLANET_SALEIA, 2.6F, 96.0F, 24.0F,
                                ORSONLIS_PERIOD_TICKS, 0.18F, 0xFFFFFFFF, false, 1.0F)));

        // ===== 谷神星 Ceres（太阳系前置 · 主小行星带矮行星）=====
        // 距日 ~2.77 AU → 太阳视直径偏小；真空 / -105°C；密集星空
        register("ceres",
                new SkyColors(argb(K, 0x4A, 0x52, 0x5C), argb(K, 0x70, 0x78, 0x82), argb(K, 0x05, 0x07, 0x0E)),
                new SkyColors(argb(K, 0x06, 0x08, 0x10), argb(K, 0x12, 0x16, 0x22), argb(K, 0x02, 0x03, 0x06)),
                0xFFDDE4EE, 1.30F, 2100, 0x8A9, 0.0F,
                List.of(sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.6F), 0xFFE8E8F0, 200.0F, 60.0F)));

        // ===== 土卫六 Titan（土星卫星 · 甲烷厚雾）=====
        // -179°C / 1.5× 大气压；厚甲烷雾压暗太阳光；天空中悬挂母行星土星（复用 STAR_GAS 气态巨行星贴图）
        register("titan",
                new SkyColors(argb(K, 0x7A, 0x4E, 0x2C), argb(K, 0xB8, 0x72, 0x3C), argb(K, 0x07, 0x04, 0x02)),
                new SkyColors(argb(K, 0x06, 0x04, 0x02), argb(K, 0x12, 0x0A, 0x04), argb(K, 0x02, 0x01, 0x01)),
                0xFFE0C090, 0.85F, 900, 0x9B0, 0.0F,
                List.of(
                        // 厚雾下太阳（压暗、偏橙）
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.7F), 0xFFD8A050, 196.0F, 58.0F),
                        // 母行星土星：潮汐锁定 → 恒挂空中；周期极慢（×30）近乎静止；
                        // glow=false（demo20）：行星反射光，夜间不再像第二颗太阳
                        new CelestialBody(STAR_GAS, 9.5F, 130.0F, 44.0F,
                                24000.0F * 30.0F, 0.2F, 0xFFE8C890, false, 0.9F, true)));

        // ===== 冥王星 Pluto（柯伊伯带矮行星 · 远端）=====
        // 距日 ~39 AU → 太阳极小且暗；-229°C / 无大气；极稀薄下密集星空
        register("pluto",
                new SkyColors(argb(K, 0x6A, 0x74, 0x84), argb(K, 0x9C, 0xA6, 0xB4), argb(K, 0x04, 0x05, 0x09)),
                new SkyColors(argb(K, 0x04, 0x05, 0x0A), argb(K, 0x0C, 0x10, 0x18), argb(K, 0x01, 0x02, 0x04)),
                0xFFDDE6F0, 1.40F, 2400, 0xAC1, 0.0F,
                List.of(
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.4F), 0xFFC8B0A0, 205.0F, 56.0F),
                        // 卡戎 Charon：冥王星-卡戎近乎双星系统（潮汐锁定），
                        // 公转周期 = 冥王星"日"（6.39 地球日）× 24000 刻。
                        // 直接裸值 = 公告板四边形名义口径（度），想改大小直接改 7.0F。
                        new CelestialBody(MOON_CHARON, 7.0F, 60.0F, 38.0F,
                                24000.0F * 6.39F, 0.45F, 0xFFC9CDD4, false, 1.0F)));

        // ===== 塞德娜 Sedna（内奥尔特云分离型天体 · 太阳系最后一站）=====
        // 距日 ~83 AU → 太阳只有一枚刺眼的暗红点；-261°C / 无大气；
        // 托林暗红地表之上是全太阳系最纯粹的星空（无卫星、无伴星）
        register("sedna",
                new SkyColors(argb(K, 0x3A, 0x2E, 0x30), argb(K, 0x5C, 0x4A, 0x4C), argb(K, 0x02, 0x02, 0x05)),
                new SkyColors(argb(K, 0x03, 0x02, 0x06), argb(K, 0x0B, 0x0A, 0x14), argb(K, 0x01, 0x01, 0x03)),
                0xFFE8E0F2, 1.55F, 2600, 0x9D7, 0.0F,
                List.of(
                        // 太阳：83 AU 外仅为一颗极小的暗黄点（地球视半径的 0.27 倍）
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.27F), 0xFFD8B898, 210.0F, 55.0F)));

        // ===== 妊神星 Haumea（柯伊伯带矮行星 · 可登陆空维度）=====
        // 距日 ~43 AU → 太阳为一枚小亮白点；-241°C / 无大气 / 高反照率结晶冰原；
        // 尚无卫星天象与星环渲染（两颗卫星维度待定），纯净深空星空
        register("haumea",
                new SkyColors(argb(K, 0x1B, 0x22, 0x33), argb(K, 0x3A, 0x42, 0x58), argb(K, 0x02, 0x03, 0x07)),
                new SkyColors(argb(K, 0x02, 0x03, 0x07), argb(K, 0x09, 0x0C, 0x16), argb(K, 0x01, 0x01, 0x03)),
                0xFFEAF2FF, 1.50F, 2600, 0x4A1, 0.0F,
                List.of(
                        // 太阳：43 AU 外为一颗小亮白点（地球视半径的 0.52 倍）
                        sun(SUN_LUMINAE, apparentSize(SUN_LUMINAE, 0.52F), 0xFFF0F4FF, 208.0F, 56.0F)));
    }

    /** 带视直径动态倍率的注册（近日点/远日点机制）：scale(t) 输入 rawDayTicks，输出视直径倍率。 */
    private static void register(String path, SkyColors day, SkyColors night,
                                 int starTint, float starBrightness, int starCount, int starSeed,
                                 float dayStarBrightness, List<CelestialBody> bodies,
                                 java.util.function.DoubleUnaryOperator scale) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("etbw4", path);
        PROFILES.put(id, new Etbw4SkyProfile(id, day, night, starTint, starBrightness,
                starCount, starSeed, dayStarBrightness, new ArrayList<>(bodies), scale));
    }

    private static void register(String path, SkyColors day, SkyColors night,
                                 int starTint, float starBrightness, int starCount, int starSeed,
                                 float dayStarBrightness, List<CelestialBody> bodies) {
        // profile/effects id 必须用 "etbw4" 命名空间——与 dimension_type/*.json 的
        // "effects" 字段（etbw4:<id>）一致；注册命名空间（etbw4_core）会导致
        // 永远匹配不上而回落主世界天空（demo35 修复：冥王星等天空未生效的根因）。
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("etbw4", path);
        PROFILES.put(id, new Etbw4SkyProfile(id, day, night, starTint, starBrightness,
                starCount, starSeed, dayStarBrightness, new ArrayList<>(bodies)));
    }

    private static int argb(int a, int r, int g, int b) {
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}

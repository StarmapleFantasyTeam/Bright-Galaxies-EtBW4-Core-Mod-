package sfmod.etbw4.mobile.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.slf4j.LoggerFactory;

import java.util.Locale;

/**
 * EtBW4 Mobile 客户端配置（modid {@code etbw4_mobile}，CLIENT）：
 *
 * <ul>
 *   <li>{@code apply_on_desktop}：桌面端也应用本分支优化（默认 false —— 桌面端
 *       完全不干预，与主模组行为一致）；</li>
 *   <li>{@code shader_strategy}：AUTO（默认，移动端=关闭 PostChain）/ OFF / LITE / FULL ——
 *       OFF 与 LITE 均拦截主模组 PostChain（高配调色/饱和度后处理），保留天空着色
 *       与原版基础光照；FULL 完全跟随 etbw4_core 配置；</li>
 *   <li>{@code holo_tier}：全息 UI 动画分级 AUTO（默认）/ INSTANT / FADE / FULL ——
 *       覆写主模组 HoloAnimPolicy（桌面默认 FULL）：AUTO 在移动端=INSTANT（禁用动画
 *       瞬间显示）、桌面=FULL；显式值直接采用；Android 显式 FULL 会一次性警告；</li>
 *   <li>{@code log_diagnostics}：启动期环境诊断日志。</li>
 * </ul>
 */
public final class Etbw4MobileConfig {

    /** 着色器降级策略。 */
    public enum ShaderStrategy {
        /** AUTO：移动端关闭 PostChain，桌面端不干预。 */
        AUTO,
        /** OFF：强制拦截 PostChain（建议配合 /etbw4 shader all false 写回主模组配置）。 */
        OFF,
        /** LITE：拦截 PostChain，保留天空着色与原版光照（轻微降级语义）。 */
        LITE,
        /** FULL：不拦截，完全跟随 etbw4_core 配置（高配光影）。 */
        FULL
    }

    /** 全息动画分级（覆写主模组 HoloAnimPolicy 默认）。 */
    public enum HoloTier {
        /** 移动端 INSTANT（禁用动画瞬间显示）/ 桌面 FULL。 */
        AUTO,
        /** 瞬间显示 / 消失（零动画运算）。 */
        INSTANT,
        /** 淡入淡出（渐变出现 / 渐隐）。 */
        FADE,
        /** 完整全息面板动画（Android 显式开启会警告）。 */
        FULL
    }

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue APPLY_ON_DESKTOP = BUILDER
            .comment("Also apply mobile optimizations on desktop (false = desktop untouched)")
            .define("apply_on_desktop", false);

    public static final ModConfigSpec.EnumValue<ShaderStrategy> SHADER_STRATEGY = BUILDER
            .comment("AUTO = off on mobile / untouched on desktop; OFF|LITE = skip PostChain "
                    + "(sky shading + vanilla lighting kept); FULL = follow etbw4_core config")
            .defineEnum("shader_strategy", ShaderStrategy.AUTO);

    public static final ModConfigSpec.EnumValue<HoloTier> HOLO_TIER = BUILDER
            .comment("Holographic UI animation tier: AUTO (mobile=instant / desktop=full), "
                    + "INSTANT, FADE, FULL (full warns on Android)")
            .defineEnum("holo_tier", HoloTier.AUTO);

    public static final ModConfigSpec.BooleanValue LOG_DIAGNOSTICS = BUILDER
            .comment("Log environment diagnostics at startup")
            .define("log_diagnostics", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Etbw4MobileConfig() {
    }

    // —— 防御式读取（配置未加载 / 异常时回退默认，绝不抛出） ——

    public static boolean applyOnDesktopSafe() {
        try {
            return APPLY_ON_DESKTOP.get();
        } catch (Exception e) {
            return false;
        }
    }

    public static ShaderStrategy shaderStrategySafe() {
        try {
            return SHADER_STRATEGY.get();
        } catch (Exception e) {
            return ShaderStrategy.AUTO;
        }
    }

    public static HoloTier holoTierSafe() {
        try {
            return HOLO_TIER.get();
        } catch (Exception e) {
            return HoloTier.AUTO;
        }
    }

    public static boolean logDiagnosticsSafe() {
        try {
            return LOG_DIAGNOSTICS.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 写回并保存（指令用；失败仅记日志）。 */
    public static void logDiagnostics(boolean v) {
        try {
            LOG_DIAGNOSTICS.set(v);
        } catch (Exception e) {
            LoggerFactory.getLogger(Etbw4MobileConfig.class)
                    .warn("[EtBW4 Mobile] config write failed: {}", e.toString());
        }
    }

    // —— 指令写回（解析 + set + 门控失效；返回 false = 未识别取值） ——

    public static boolean setShaderStrategy(String s) {
        ShaderStrategy v = parse(s, names(ShaderStrategy.values()), ShaderStrategy.class, ShaderStrategy.AUTO);
        if (v == null) return false;
        try {
            SHADER_STRATEGY.set(v);
        } catch (Exception e) {
            return false;
        }
        sfmod.etbw4.mobile.shader.MobileShaderGate.invalidate();
        return true;
    }

    public static boolean setHoloTier(String s) {
        HoloTier v = parse(s, names(HoloTier.values()), HoloTier.class, HoloTier.AUTO);
        if (v == null) return false;
        try {
            HOLO_TIER.set(v);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String[] names(Enum<?>[] values) {
        String[] out = new String[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[i].name().toLowerCase(Locale.ROOT);
        return out;
    }

    /** 大小写不敏感解析，未识别返回 null。 */
    @SuppressWarnings("unchecked")
    private static <E extends Enum<E>> E parse(String s, String[] allowed, Class<E> type, E fallback) {
        if (s == null) return null;
        String t = s.trim().toLowerCase(Locale.ROOT);
        for (String a : allowed) {
            if (a.equals(t)) {
                return Enum.valueOf(type, a.toUpperCase(Locale.ROOT));
            }
        }
        return null;
    }
}

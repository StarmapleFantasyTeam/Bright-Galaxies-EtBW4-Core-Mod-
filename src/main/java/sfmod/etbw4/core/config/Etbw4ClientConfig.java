package sfmod.etbw4.core.config;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.Collections;
import java.util.List;

/**
 * 客户端视觉配置（demo19.1）：
 * <ul>
 *   <li><b>holographic_fancy_toast</b>：全息进度弹窗（Holographic Fancy Toast）
 *       总开关——true=自研全息面板（默认），false=原版 vanilla 风格 toast；
 *       可经 {@code /etbw4 fancy_toast true|false} 快速切换（同步写入本配置）；</li>
 *   <li><b>shader_enabled</b>：星球自定义后处理着色器全局开关（默认开），
 *       {@code /etbw4 shader all true|false} 切换；</li>
 *   <li><b>holo_highlight_enabled</b>：准心全息高亮（内置、无需玉 Jade）总开关
 *       （默认开）——瞄准方块 / 实体时显示本模组全息信息面板；动画分级由
 *       {@code HoloAnimPolicy} 解析（桌面端 FULL，移动端分支覆写为 INSTANT / FADE）；</li>
 *   <li><b>shader_&lt;星球&gt;</b>：各已实装着色器星球独立开关（默认全开），
 *       {@code /etbw4 shader &lt;维度&gt; true|false} 切换（如
 *       {@code /etbw4 shader etbw4:cryora false}）。两个视觉指令均无需作弊权限。</li>
 * </ul>
 */
public final class Etbw4ClientConfig {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // —— 全息面板时序（14026 起自服务端配置迁入：视觉/客户端参数归全局配置）——
    public static final ModConfigSpec.IntValue TOAST_STAY_TICKS =
            BUILDER.comment("Base stay duration of custom toast (ticks)")
                    .defineInRange("toast_stay_ticks", 100, 20, 1200);
    public static final ModConfigSpec.IntValue TOAST_ANIM_TICKS =
            BUILDER.comment("Base slide-in/out animation duration (ticks)")
                    .defineInRange("toast_anim_ticks", 10, 2, 60);
    public static final ModConfigSpec.IntValue TOAST_GLITCH_TICKS =
            BUILDER.comment("Signal-interrupt glitch duration before the panel collapses (ticks)")
                    .defineInRange("toast_glitch_ticks", 8, 2, 30);

    // —— 成就弹窗队列化（V7.2 §14.11）：多成就共享一块面板，条目间只换内容 ——
    public static final ModConfigSpec.BooleanValue TOAST_QUEUE_ENABLED =
            BUILDER.comment("Queue multiple advancements into one shared holographic panel "
                    + "(true = V7.2 behavior; false = legacy one-per-advancement, later overrides earlier)")
                    .define("toast_queue_enabled", true);
    public static final ModConfigSpec.IntValue TOAST_SWITCH_TICKS =
            BUILDER.comment("Per-item switch transition (info fade-out / fade-in + bar retract), ticks")
                    .defineInRange("toast_switch_ticks", 8, 2, 60);
    public static final ModConfigSpec.IntValue TOAST_QUEUE_GRACE_TICKS =
            BUILDER.comment("Idle grace after the last queued item fades; if a new advancement arrives "
                    + "within this window it is spliced in without replaying the slide-in (0 = collapse immediately)")
                    .defineInRange("toast_queue_grace_ticks", 20, 0, 200);
    public static final ModConfigSpec.IntValue TOAST_QUEUE_MAX =
            BUILDER.comment("Max queued advancements; oldest unshown item is dropped beyond this")
                    .defineInRange("toast_queue_max", 32, 1, 256);

    public static final ModConfigSpec.BooleanValue HOLO_FANCY_TOAST =
            BUILDER.comment("Holographic Fancy Toast: true = EtBW4 holographic progress panel, false = vanilla-style toast")
                    .define("holographic_fancy_toast", true);

    public static final ModConfigSpec.BooleanValue ARRIVAL_TOAST_ENABLED =
            BUILDER.comment("Show EtBW4 holographic arrival toast when reaching a planet (false = silent arrival)")
                    .define("arrival_toast_enabled", true);

    // —— 星尘信用点 HUD（demo38）：物品栏右上角货币图标 + 动态余额（余额变动即时刷新）——
    public static final ModConfigSpec.BooleanValue INVENTORY_COIN_HUD =
            BUILDER.comment("Stardust Credit HUD on inventory screen top-right: coin icon + live balance (synced on change)")
                    .define("inventory_coin_hud", true);

    public static final ModConfigSpec.BooleanValue SHADER_ENABLED =
            BUILDER.comment("Planet custom post-process shaders master switch (per-planet toggles below)")
                    .define("shader_enabled", true);

    // —— 天空渲染双轨（V7.3）：默认走 unbound 环境系统（environment/dimension + timeline 驱动
    // 天空色/雾/太阳角），etbw4 自研 Etbw4SkyProfile 仅在本开关开启时注册生效。
    public static final ModConfigSpec.BooleanValue LEGACY_SKY_PROFILES =
            BUILDER.comment("Sky rendering mode: false (default) = use Unbound's built-in environment "
                    + "system (environment/dimension json + timeline tracks drive sky/fog/sun angles); "
                    + "true = register the legacy EtBW4 custom sky profiles (per-dimension Etbw4SkyProfile)")
                    .define("legacy_sky_profiles", false);

    // —— 蜜渊星儿童节太阳彩蛋（每年 5/30–6/2，替换主恒星 Talos 贴图；关闭 = 保持原天空）——
    public static final ModConfigSpec.BooleanValue MELABYSS_CHILDREN_DAY_SUN =
            BUILDER.comment("Melabyss Children's Day sun easter egg: from May 30 to June 2 each year, "
                    + "replace the main star Talos with a cartoon sun texture. Set false to keep the "
                    + "normal sky all year round.")
                    .define("melabyss_children_day_sun_easter_egg", true);

    public static final ModConfigSpec.BooleanValue HOLO_HIGHLIGHT_ENABLED =
            BUILDER.comment("Crosshair-target holographic highlight (built-in, no Jade). Animation tier "
                    + "resolved by HoloAnimPolicy (FULL on desktop, INSTANT/FADE on mobile branch)")
                    .define("holo_highlight_enabled", true);

    // —— 实体扫描（V7.2 §14.10）：仅控制「实体扫描模式」的开关与自定义着色 ——
    // 关闭时方块信息面板仍照常显示，仅实体不再按分类着色（回落 demo35 蓝系旧面板）。
    public static final ModConfigSpec.BooleanValue ENTITY_HOLOGRAM_ENABLED =
            BUILDER.comment("Entity-scan mode of the crosshair holographic highlight: when true, aiming "
                    + "at an entity switches to the tactical scan panel (health/armor + category color). "
                    + "When false, entity targeting falls back to the legacy blue panel (block-info style). "
                    + "The master holo_highlight_enabled still hides everything when off.")
                    .define("entity_hologram_enable", true);

    // 自定义实体分类着色：每条 "namespace:path=#RRGGBB"（玩家设置优先于内置默认分类）。
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ENTITY_HOLOGRAM_CUSTOM_COLORS =
            BUILDER.comment("Custom entity category colors for the tactical scan panel. Each entry: "
                    + "'namespace:path=#RRGGBB' (e.g. 'minecraft:enderman=#9B59B6'). Player setting "
                    + "overrides the built-in default classification; no per-entity hardcoding.")
                    .defineList("entity_hologram_custom_colors", Collections.emptyList(),
                            o -> o instanceof String s && s.indexOf('=') > 0 && s.indexOf('#') > 0
                                    && s.indexOf('#') == s.length() - 7);

    // —— 全息面板自定义（demo20.1：位置为"面板中心点"在屏幕上的百分比坐标；-1 = 各面板默认位置）——
    public static final ModConfigSpec.DoubleValue HOLO_PANEL_X_PERCENT =
            BUILDER.comment("Holo panel anchor X (percent of screen width where panel CENTER sits, 0-100; 50 = centered)")
                    .defineInRange("holo_panel_x_percent", 50.0, 0.0, 100.0);
    public static final ModConfigSpec.DoubleValue HOLO_PANEL_Y_PERCENT =
            BUILDER.comment("Holo panel anchor Y (percent of screen height, 0-100; -1 = per-panel default position)")
                    .defineInRange("holo_panel_y_percent", -1.0, -1.0, 100.0);
    public static final ModConfigSpec.DoubleValue HOLO_PANEL_SCALE =
            BUILDER.comment("Holo panel UI scale (0.5 - 2.0, 1.0 = default size)")
                    .defineInRange("holo_panel_scale", 1.0, 0.5, 2.0);

    public static final ModConfigSpec.BooleanValue SHADER_CRYORA =
            BUILDER.comment("Custom shader: etbw4:cryora").define("shader_cryora", true);
    public static final ModConfigSpec.BooleanValue SHADER_KAUSIA =
            BUILDER.comment("Custom shader: etbw4:kausia").define("shader_kausia", true);
    public static final ModConfigSpec.BooleanValue SHADER_BROTIA =
            BUILDER.comment("Custom shader: etbw4:brotia").define("shader_brotia", true);
    public static final ModConfigSpec.BooleanValue SHADER_MELABYSS =
            BUILDER.comment("Custom shader: etbw4:melabyss").define("shader_melabyss", true);
    public static final ModConfigSpec.BooleanValue SHADER_SALEIA =
            BUILDER.comment("Custom shader: etbw4:saleia").define("shader_saleia", true);
    public static final ModConfigSpec.BooleanValue SHADER_PROXIMA_B =
            BUILDER.comment("Custom shader: etbw4:proxima_b").define("shader_proxima_b", true);
    public static final ModConfigSpec.BooleanValue SHADER_ORSONLIS =
            BUILDER.comment("Custom shader: etbw4:orsonlis").define("shader_orsonlis", true);
    public static final ModConfigSpec.BooleanValue SHADER_CERES =
            BUILDER.comment("Custom shader: etbw4:ceres").define("shader_ceres", true);
    public static final ModConfigSpec.BooleanValue SHADER_TITAN =
            BUILDER.comment("Custom shader: etbw4:titan").define("shader_titan", true);
    public static final ModConfigSpec.BooleanValue SHADER_PLUTO =
            BUILDER.comment("Custom shader: etbw4:pluto").define("shader_pluto", true);

    // —— 灼焰星背景音乐（demo36 / V7.2 §14.12）：进入 etbw4:kausia 起播，1.5s 交叉淡入、无缝循环 ——
    public static final ModConfigSpec.BooleanValue KAUSIA_MUSIC_ENABLED =
            BUILDER.comment("Kausia (灼焰星) background music: auto-play on entering etbw4:kausia, "
                    + "1.5s crossfade loop, fade out on leaving / during cinematic")
                    .define("kausia_music_enabled", true);
    public static final ModConfigSpec.DoubleValue KAUSIA_MUSIC_VOLUME =
            BUILDER.comment("Kausia background music volume (0.0 - 1.0)")
                    .defineInRange("kausia_music_volume", 0.7, 0.0, 1.0);

    // —— BOSS 战斗音乐（V7.3）：与烈焰骑士 / 腐化飞龙交战起播，脱战淡出，曲长循环 ——
    public static final ModConfigSpec.BooleanValue BOSS_MUSIC_ENABLED =
            BUILDER.comment("Boss battle music: auto-play while fighting the Flame Knight (kausia) "
                    + "or Corruption Dragon (brotia), fade out after combat ends")
                    .define("boss_music_enabled", true);
    public static final ModConfigSpec.DoubleValue BOSS_MUSIC_VOLUME =
            BUILDER.comment("Boss battle music volume (0.0 - 1.0)")
                    .defineInRange("boss_music_volume", 0.7, 0.0, 1.0);

    // —— 寒涡星风暴天气 BGM（14075）：风暴开启起播、风暴结束淡出，曲长循环 ——
    public static final ModConfigSpec.BooleanValue CRYORA_STORM_MUSIC_ENABLED =
            BUILDER.comment("Cryora storm weather music: auto-play while a storm rages on etbw4:cryora, "
                    + "1.5s crossfade in/out, fade out when the storm ends")
                    .define("cryora_storm_music_enabled", true);
    public static final ModConfigSpec.DoubleValue CRYORA_STORM_MUSIC_VOLUME =
            BUILDER.comment("Cryora storm music volume (0.0 - 1.0)")
                    .defineInRange("cryora_storm_music_volume", 0.7, 0.0, 1.0);

    // —— 萨莱娅银树飘落天气 BGM：夜间银树飘落起播、天亮/结束淡出，曲长循环 ——
    public static final ModConfigSpec.BooleanValue SALEIA_SILVER_FALL_MUSIC_ENABLED =
            BUILDER.comment("Saleia silver-fall weather music: auto-play while silver leaves fall on "
                    + "etbw4:saleia at night, 1.5s crossfade in/out, fade out when it ends")
                    .define("saleia_silver_fall_music_enabled", true);
    public static final ModConfigSpec.DoubleValue SALEIA_SILVER_FALL_MUSIC_VOLUME =
            BUILDER.comment("Saleia silver-fall music volume (0.0 - 1.0)")
                    .defineInRange("saleia_silver_fall_music_volume", 0.7, 0.0, 1.0);

    // —— 挑战级成就 / 抵达星球专属提示音（demo36 / V7.2 §14.11）——
    public static final ModConfigSpec.BooleanValue ACHIEVEMENT_SOUND_ENABLED =
            BUILDER.comment("EtBW4 custom achievement sound for CHALLENGE advancements and planet-arrival "
                    + "toasts (these toasts also show for 10s). Disabling keeps the longer display but "
                    + "silences the sound.")
                    .define("achievement_sound_enabled", true);

    // —— TASK / GOAL 普通成就弹窗（demo36.1）：6 秒 + 专属音效，与挑战级 / 抵达星球分流 ——
    public static final ModConfigSpec.IntValue TOAST_TASK_STAY_TICKS =
            BUILDER.comment("Stay duration of TASK / GOAL advancement toasts in ticks (20 = 1s). "
                    + "The countdown bar retracts proportionally to this duration automatically. "
                    + "CHALLENGE / planet-arrival toasts keep their own fixed 10s duration.")
                    .defineInRange("toast_task_stay_ticks", 120, 20, 1200);
    public static final ModConfigSpec.BooleanValue TASK_GOAL_SOUND_ENABLED =
            BUILDER.comment("Play the dedicated TASK / GOAL achievement sound (achievement_task.ogg). "
                    + "Independent from achievement_sound_enabled which governs CHALLENGE / arrival.")
                    .define("task_goal_sound_enabled", true);
    public static final ModConfigSpec.BooleanValue TOAST_SHOW_PERCENTAGE =
            BUILDER.comment("Show the numeric countdown percentage at the top-right of the holographic "
                    + "panel. OFF by default: the bar visualizes remaining time, not load progress.")
                    .define("toast_show_percentage", false);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Etbw4ClientConfig() {
    }

    /** 全息进度弹窗（Holographic Fancy Toast）是否启用（防御式读取）。 */
    public static boolean holoFancyToast() {
        try {
            return HOLO_FANCY_TOAST.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 成就弹窗队列化是否启用（防御式读取）。 */
    public static boolean toastQueueEnabled() {
        try {
            return TOAST_QUEUE_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 条目切换过渡时长（防御式读取）。 */
    public static int toastSwitchTicks() {
        try {
            return TOAST_SWITCH_TICKS.get();
        } catch (Exception e) {
            return 8;
        }
    }

    /** 空闲宽限期（防御式读取）。 */
    public static int toastQueueGraceTicks() {
        try {
            return TOAST_QUEUE_GRACE_TICKS.get();
        } catch (Exception e) {
            return 20;
        }
    }

    /** 队列上限（防御式读取）。 */
    public static int toastQueueMax() {
        try {
            return TOAST_QUEUE_MAX.get();
        } catch (Exception e) {
            return 32;
        }
    }

    /** 抵达星球全息 toast 是否显示（防御式读取）；关闭 = 静默抵达。 */
    public static boolean arrivalToastEnabled() {
        try {
            return ARRIVAL_TOAST_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 物品栏右上角 SC 货币 HUD 是否显示（防御式读取）。 */
    public static boolean inventoryCoinHud() {
        try {
            return INVENTORY_COIN_HUD.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 灼焰星背景音乐是否启用（防御式读取）。 */
    public static boolean kausiaMusicEnabled() {
        try {
            return KAUSIA_MUSIC_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 灼焰星背景音乐音量（防御式读取，0-1）。 */
    public static double kausiaMusicVolume() {
        try {
            return KAUSIA_MUSIC_VOLUME.get();
        } catch (Exception e) {
            return 0.7;
        }
    }

    /** BOSS 战斗音乐是否启用（防御式读取）。 */
    public static boolean bossMusicEnabled() {
        try {
            return BOSS_MUSIC_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** BOSS 战斗音乐音量（防御式读取，0-1）。 */
    public static double bossMusicVolume() {
        try {
            return BOSS_MUSIC_VOLUME.get();
        } catch (Exception e) {
            return 0.7;
        }
    }

    /** 寒涡星风暴 BGM 是否启用（防御式读取）。 */
    public static boolean cryoraStormMusicEnabled() {
        try {
            return CRYORA_STORM_MUSIC_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 寒涡星风暴 BGM 音量（防御式读取，0-1）。 */
    public static double cryoraStormMusicVolume() {
        try {
            return CRYORA_STORM_MUSIC_VOLUME.get();
        } catch (Exception e) {
            return 0.7;
        }
    }

    /** 萨莱娅银树飘落 BGM 是否启用（防御式读取）。 */
    public static boolean saleiaSilverFallMusicEnabled() {
        try {
            return SALEIA_SILVER_FALL_MUSIC_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 萨莱娅银树飘落 BGM 音量（防御式读取，0-1）。 */
    public static double saleiaSilverFallMusicVolume() {
        try {
            return SALEIA_SILVER_FALL_MUSIC_VOLUME.get();
        } catch (Exception e) {
            return 0.7;
        }
    }

    /** 挑战级成就 / 抵达星球专属提示音是否启用（防御式读取）。 */
    public static boolean achievementSoundEnabled() {
        try {
            return ACHIEVEMENT_SOUND_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** TASK / GOAL 普通成就弹窗显示时长（tick，默认 120 = 6 秒；防御式读取）。 */
    public static int toastTaskStayTicks() {
        try {
            return TOAST_TASK_STAY_TICKS.get();
        } catch (Exception e) {
            return 120;
        }
    }

    /** TASK / GOAL 普通成就专属提示音是否启用（防御式读取）。 */
    public static boolean taskGoalSoundEnabled() {
        try {
            return TASK_GOAL_SOUND_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 是否在全息面板右上角显示倒计时百分比（默认关；防御式读取）。 */
    public static boolean toastShowPercentage() {
        try {
            return TOAST_SHOW_PERCENTAGE.get();
        } catch (Exception e) {
            return false;
        }
    }

    /** 准心全息高亮是否启用（防御式读取）。 */
    public static boolean holoHighlightEnabled() {
        try {
            return HOLO_HIGHLIGHT_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 实体扫描模式是否启用（防御式读取）；关闭则实体回落蓝系旧面板。 */
    public static boolean entityHologramEnabled() {
        try {
            return ENTITY_HOLOGRAM_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 自定义实体着色表（防御式读取，可能为空）。 */
    @SuppressWarnings("unchecked")
    public static List<String> entityHologramCustomColors() {
        try {
            return (List<String>) ENTITY_HOLOGRAM_CUSTOM_COLORS.get();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    /** 面板锚点 X（屏幕宽度百分比，0-100；防御式读取）。 */
    public static double holoPanelXPercent() {
        try {
            return HOLO_PANEL_X_PERCENT.get();
        } catch (Exception e) {
            return 50.0;
        }
    }

    /** 面板锚点 Y（屏幕高度百分比；&lt;0 = 各面板默认位置，防御式读取）。 */
    public static double holoPanelYPercent() {
        try {
            return HOLO_PANEL_Y_PERCENT.get();
        } catch (Exception e) {
            return -1.0;
        }
    }

    /** 面板 UI 缩放（0.5-2.0，防御式读取）。 */
    public static double holoPanelScale() {
        try {
            double v = HOLO_PANEL_SCALE.get();
            return (v >= 0.5 && v <= 2.0) ? v : 1.0;
        } catch (Exception e) {
            return 1.0;
        }
    }

    /** 着色器全局开关（防御式读取）。 */
    public static boolean shaderEnabled() {
        try {
            return SHADER_ENABLED.get();
        } catch (Exception e) {
            return true;
        }
    }

    /** 蜜渊星儿童节太阳彩蛋是否启用（防御式读取；false = 全年保持原天空）。 */
    public static boolean melabyssChildrenDaySun() {
        try {
            return MELABYSS_CHILDREN_DAY_SUN.get();
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * 是否注册自研天空 profile（V7.3 双轨，防御式读取）。
     * 默认 false：天空走 unbound 环境系统；true：恢复 etbw4 自研 Etbw4SkyProfile。
     */
    public static boolean legacySkyProfiles() {
        try {
            return LEGACY_SKY_PROFILES.get();
        } catch (Exception e) {
            return false;
        }
    }

    /** 按维度路径读取星球着色器开关（未知维度 = 关）。 */
    public static boolean shaderFor(String dimPath) {
        try {
            return switch (dimPath) {
                case "cryora" -> SHADER_CRYORA.get();
                case "kausia" -> SHADER_KAUSIA.get();
                case "brotia" -> SHADER_BROTIA.get();
                case "melabyss" -> SHADER_MELABYSS.get();
                case "saleia" -> SHADER_SALEIA.get();
                case "proxima_b" -> SHADER_PROXIMA_B.get();
                case "orsonlis" -> SHADER_ORSONLIS.get();
                case "ceres" -> SHADER_CERES.get();
                case "titan" -> SHADER_TITAN.get();
                case "pluto" -> SHADER_PLUTO.get();
                default -> false;
            };
        } catch (Exception e) {
            return false;
        }
    }
}

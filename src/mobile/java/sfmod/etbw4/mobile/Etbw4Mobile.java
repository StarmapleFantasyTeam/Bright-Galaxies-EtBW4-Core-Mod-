package sfmod.etbw4.mobile;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sfmod.etbw4.mobile.config.Etbw4MobileConfig;
import sfmod.etbw4.mobile.env.MobileEnv;
import sfmod.etbw4.mobile.holo.HoloPolicyBridge;

/**
 * EtBW4 Mobile（etbw4_mobile · 移动端兼容分支，独立 jar）：
 *
 * <p>面向 Pojav / FCL（Fold Craft Launcher 1.3.4+）等 Android 端启动器的
 * 渲染兼容与性能优化分支。参考 SableBridge 2.2.x 的手法（平台检测 +
 * Mixin 拦截 + 私有目录原生库加载），对本模组与依赖模组做"现有适配"：</p>
 *
 * <ul>
 *   <li><b>着色器策略</b>（本轮核心）：移动端默认<b>关闭</b>自定义 PostChain
 *       调色管线（高配光影部分）；显式开启时自动<b>轻微降级</b>——
 *       跳过 PostChain，仅保留天空着色（Etbw4SkyEffects，独立于 PostChain）
 *       与原版基础光照着色，不做高配光影；</li>
 *   <li><b>过场动画</b>：CG（JumpCinematic）默认不变，本分支不做任何干预；</li>
 *   <li><b>全息 UI 动画分级</b>（手机端可配置 {@code holo_tier}）：移动端默认
 *       {@code INSTANT}（禁用动画、瞬间显示，最大性能）；显式 {@code FADE}
 *       （淡入淡出）/ {@code FULL}（完整动画，Android 显式开启会警告）；
 *       经 {@code HoloPolicyBridge} 覆写主模组 {@code HoloAnimPolicy}
 *       （原生在主模组，UI 始终为本模组全息面板样式）；</li>
 *   <li><b>依赖模组适配</b>：检测 Sable / SableBridge / Create / AeroWarptics
 *       等加载状态——Android 端缺 SableBridge 时给出一次性引导提示
 *       （SableBridge 负责把 Rapier 原生库解压到应用私有目录并加载）；</li>
 *   <li><b>指令</b>：{@code /etbw4mobile status|shaders|holo}（客户端指令，
 *       无需作弊）；</li>
 *   <li><b>语言</b>：中 / 英 / 繁 三语（无文言）。</li>
 * </ul>
 *
 * <p>实现方式：Mixin 注入 {@code etbw4_core} 的 {@code PlanetShaderHandler}
 * （PostChain 门控）——目标是本模组家族自己的类（非 MC 类），NeoForge 1.21.1
 * 运行时为 mojmap 命名，注入无需 refmap；etbw4_core 缺席时
 * MixinConfigPlugin 自动跳过全部注入，分支可独立加载。全息动画分级则由
 * {@code HoloPolicyBridge} 在客户端初始化时覆写主模组 {@code HoloAnimPolicy}，
 * 不依赖 Mixin。</p>
 */
@Mod(Etbw4Mobile.MODID)
public final class Etbw4Mobile {

    public static final String MODID = "etbw4_mobile";

    /** 与主模组当前 build 对齐（demo36 = 14036）。 */
    public static final String VERSION = "14036";

    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public Etbw4Mobile(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, Etbw4MobileConfig.SPEC);

        // 全息动画分级桥接（覆写主模组 HoloAnimPolicy；主模组缺席时静默跳过）
        HoloPolicyBridge.install();

        // 启动期一次性诊断（桌面端静默，移动端与开启诊断时输出）
        MobileEnv.logDiagnostics();

        LOGGER.info("[EtBW4 Mobile] v{} loaded — mobile={}, strategy={}, holo={}",
                VERSION,
                MobileEnv.isMobile() ? "android" : "desktop",
                Etbw4MobileConfig.shaderStrategySafe(),
                Etbw4MobileConfig.holoTierSafe());
    }
}

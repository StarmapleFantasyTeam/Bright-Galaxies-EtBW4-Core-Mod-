package sfmod.etbw4.mobile.holo;

import net.neoforged.fml.ModList;
import org.slf4j.LoggerFactory;
import sfmod.etbw4.core.client.HoloAnimPolicy;
import sfmod.etbw4.mobile.config.Etbw4MobileConfig;
import sfmod.etbw4.mobile.env.MobileEnv;

/**
 * 全息动画分级桥接（移动端 → 主模组 {@link HoloAnimPolicy}）：
 *
 * <p>把移动端配置 {@code holo_tier} 与运行环境（Android / 桌面）解析为
 * {@link HoloAnimPolicy.Tier}，经 {@link HoloAnimPolicy#setOverride} 覆写主模组
 * 默认分级（桌面 FULL）。</p>
 *
 * <ul>
 *   <li><b>AUTO</b>（默认）：移动端 = {@code INSTANT}（禁用动画、瞬间显示，最大性能）；
 *       桌面 = {@code FULL}（完整全息面板）；</li>
 *   <li><b>INSTANT</b>：瞬间显示 / 消失（零动画运算）；</li>
 *   <li><b>FADE</b>：淡入淡出（渐变出现 / 渐隐）；</li>
 *   <li><b>FULL</b>：完整动画；<b>Android 上显式开启会一次性警告</b>
 *       "低性能设备不建议开启完整动画"。</li>
 * </ul>
 *
 * <p>主模组（etbw4_core）缺席时不安装（静默回退主模组默认）。</p>
 */
public final class HoloPolicyBridge {

    private static volatile boolean warnedFull;
    private static volatile boolean installed;

    private HoloPolicyBridge() {
    }

    /** 是否已安装分级覆写（主模组缺席时为 false）。 */
    public static boolean isInstalled() {
        return installed;
    }

    /** 主模组在场时调用一次：安装分级覆写。 */
    public static void install() {
        if (!ModList.get().isLoaded("etbw4_core")) {
            return;
        }
        try {
            HoloAnimPolicy.setOverride(HoloPolicyBridge::resolve);
            installed = true;
        } catch (Throwable t) {
            LoggerFactory.getLogger("etbw4_mobile")
                    .warn("[EtBW4 Mobile] holo policy install failed: {}", t.toString());
        }
    }

    /** 解析当前分级（每次 HoloAnimPolicy.resolve() 调用时执行）。 */
    static HoloAnimPolicy.Tier resolve() {
        Etbw4MobileConfig.HoloTier t = Etbw4MobileConfig.holoTierSafe();
        if (t != Etbw4MobileConfig.HoloTier.AUTO) {
            maybeWarnFullOnAndroid(t);
            return switch (t) {
                case INSTANT -> HoloAnimPolicy.Tier.INSTANT;
                case FADE -> HoloAnimPolicy.Tier.FADE;
                case FULL -> HoloAnimPolicy.Tier.FULL;
                default -> fallback();
            };
        }
        // AUTO（demo20.1 起：按安卓版本自动选择最佳分级）
        //  - 桌面端套用本分支（apply_on_desktop）：FADE（保留展开/收缩观感）
        //  - Android API ≥ 31（Android 12+，机型普遍较新）：FADE（淡入滑入 + 收缩，
        //    去掉信号中断抖动/撕裂等随机数开销）
        //  - Android API < 31 或版本未知：INSTANT（保守，零动画运算）
        if (MobileEnv.isMobile() || Etbw4MobileConfig.applyOnDesktopSafe()) {
            if (!MobileEnv.isAndroid()) return HoloAnimPolicy.Tier.FADE;
            int sdk = MobileEnv.androidSdk();
            return sdk >= 31 ? HoloAnimPolicy.Tier.FADE : HoloAnimPolicy.Tier.INSTANT;
        }
        return HoloAnimPolicy.Tier.FULL;
    }

    private static HoloAnimPolicy.Tier fallback() {
        return MobileEnv.isMobile() ? HoloAnimPolicy.Tier.INSTANT : HoloAnimPolicy.Tier.FULL;
    }

    private static void maybeWarnFullOnAndroid(Etbw4MobileConfig.HoloTier t) {
        if (t == Etbw4MobileConfig.HoloTier.FULL && MobileEnv.isAndroid() && !warnedFull) {
            warnedFull = true;
            LoggerFactory.getLogger("etbw4_mobile").warn(
                    "[EtBW4 Mobile] 低性能设备已显式启用完整全息动画（FULL）——不建议，可能引发卡顿 / 掉帧。");
        }
    }
}

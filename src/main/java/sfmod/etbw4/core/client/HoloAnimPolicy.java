package sfmod.etbw4.core.client;

import java.util.function.Supplier;

/**
 * 全息 UI 动画分级策略（主模组原生实现；移动端分支经 {@link #setOverride} 覆写默认）。
 *
 * <ul>
 *   <li>{@code INSTANT}：瞬间显示 / 消失——零动画运算（移动端默认）；</li>
 *   <li>{@code FADE}：渐变出现 / 渐隐（淡入淡出，无抖动 / 扫描线 / 撕裂 / 分段进度）；</li>
 *   <li>{@code FULL}：完整全息面板动画（滑入 + 信号中断抖动 + 扫描线 + 分段进度条）——桌面端默认。</li>
 * </ul>
 *
 * <p>默认（无覆写）= {@code FULL}（与历史桌面端行为一致）。移动端分支在客户端初始化时
 * 依据"低性能模式 / fancy"覆写为 {@code INSTANT} / {@code FADE}，并在 Android 端选择
 * {@code FULL} 时给出"低性能设备不建议开启"的警告。</p>
 *
 * <p>本策略同时驱动两处全息 UI：进度弹窗（{@code ProgressToastManager}）与准心高亮
 * （{@code HolographicHighlight}），保证两端动画分级一致。</p>
 */
public final class HoloAnimPolicy {

    /** 全息动画分级。 */
    public enum Tier {
        /** 瞬间显示 / 消失（无动画）。 */
        INSTANT,
        /** 渐变出现 / 渐隐（淡入淡出）。 */
        FADE,
        /** 完整全息面板动画（滑入 + 信号中断 + 扫描线 + 分段进度条）。 */
        FULL
    }

    private static volatile Supplier<Tier> override;

    private HoloAnimPolicy() {
    }

    /** 移动端分支覆写默认分级（传 {@code null} 复位为 FULL）。 */
    public static void setOverride(Supplier<Tier> supplier) {
        override = supplier;
    }

    /** 是否存在覆写（用于状态汇报 / 调试）。 */
    public static boolean isOverridden() {
        return override != null;
    }

    /**
     * 解析当前分级：覆写优先（异常回落默认），否则 {@link Tier#FULL}。
     */
    public static Tier resolve() {
        Supplier<Tier> o = override;
        if (o != null) {
            try {
                Tier t = o.get();
                if (t != null) return t;
            } catch (Throwable ignored) {
                // 覆写异常：回落默认，绝不抛出
            }
        }
        return Tier.FULL;
    }
}

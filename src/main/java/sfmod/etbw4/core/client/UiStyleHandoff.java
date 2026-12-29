package sfmod.etbw4.core.client;

import net.neoforged.fml.ModList;

/**
 * 主模组 UI 让位桥（demo36.2 / V7.2 §14.15）。
 *
 * <p>独立扩展模组 {@code etbw4_uistyle} 在场时，主模组内置的 Jade 式高亮、
 * 全息成就弹窗与 toast 拦截<b>自动停用</b>，由扩展独家接管——避免两套 UI 重复渲染。
 * 扩展缺席时一切保持原状（旧行为完整保留），因此这是一次可回退的软拆分。</p>
 *
 * <p>抵达星球弹窗由网络层经 {@link #forwardArrival} 反射转发；本类只依赖
 * {@link ModList}，无任何编译期依赖、可在服务端安全加载。</p>
 */
public final class UiStyleHandoff {

    private static final String UI_MOD_ID = "etbw4_uistyle";

    private UiStyleHandoff() {
    }

    /** 扩展模组是否加载（异常一律回落 false）。 */
    public static boolean active() {
        try {
            ModList list = ModList.get();
            return list != null && list.isLoaded(UI_MOD_ID);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * 把抵达 / 进度弹窗反射转发给扩展模组；成功返回 true，扩展缺席或版本过旧返回 false
     * （调用方回落内置弹窗）。
     */
    public static boolean forwardArrival(String titleKey, String arg) {
        try {
            Class<?> c = Class.forName("sfmod.etbw4.fancyuistyle.progress.ProgressToastManager");
            c.getMethod("showArrival", String.class, String.class).invoke(null, titleKey, arg);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }
}

package sfmod.etbw4.mobile.shader;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import sfmod.etbw4.mobile.config.Etbw4MobileConfig;
import sfmod.etbw4.mobile.env.MobileEnv;

import java.lang.reflect.Field;

/**
 * PostChain 门控（由 {@code MixinPlanetShaderHandler} 在
 * {@code PlanetShaderHandler#onClientTick} HEAD 处调用）。
 *
 * <p>降级语义（用户指定）：移动端默认<b>关闭</b>自定义着色器；显式开启时
 * <b>轻微降级</b>——跳过 PostChain 调色管线（高配光影部分），<b>保留天空着色</b>
 * （{@code Etbw4SkyEffects} 为独立的天空渲染层，挂在 dimension_type 的
 * effects 上，与 PostChain 无关）与<b>原版基础光照着色</b>。</p>
 *
 * <p>拦截时的链清理：若主模组已激活过 PostChain（如策略中途切换），经反射
 * 复位 {@code PlanetShaderHandler.activeChain} 并 shutdown，避免遗留链持续渲染
 * ——全程 try-catch，主模组缺席时静默。</p>
 */
public final class MobileShaderGate {

    private static volatile boolean chainCleaned;
    private static Field activeChainField;

    private MobileShaderGate() {
    }

    /** true = 本次 tick 应拦截主模组的 PostChain 管线。 */
    public static boolean blockPostChain() {
        if (!gateApplies()) return false;
        return switch (Etbw4MobileConfig.shaderStrategySafe()) {
            case OFF, LITE, AUTO -> true;   // AUTO 在移动端即为关闭（桌面端已被门控放行）
            case FULL -> false;
        };
    }

    /** 门控总开关：桌面端且未开启 apply_on_desktop 时不做任何干预。 */
    public static boolean gateApplies() {
        return MobileEnv.isMobile() || Etbw4MobileConfig.applyOnDesktopSafe();
    }

    /** 策略切换后调用（指令），允许重新执行一次链清理。 */
    public static void invalidate() {
        chainCleaned = false;
    }

    /**
     * 反射清理主模组已激活的 PostChain 链（幂等：一次会话清理一次；
     * activeChain 只会在本分支未拦截的时段被激活，清理是兜底）。
     */
    public static void ensureCleaned() {
        if (chainCleaned) return;
        chainCleaned = true;
        try {
            if (activeChainField == null) {
                Class<?> c = Class.forName("sfmod.etbw4.core.client.render.PlanetShaderHandler");
                activeChainField = c.getDeclaredField("activeChain");
                activeChainField.setAccessible(true);
            }
            Object chain = activeChainField.get(null);
            if (chain != null) {
                GameRenderer gr = Minecraft.getInstance().gameRenderer;
                if (gr != null && gr.currentEffect() == chain) {
                    gr.shutdownEffect();
                }
                activeChainField.set(null, null);
            }
        } catch (Throwable ignored) {
            // 主模组缺席 / 字段改名：静默（无链可清理）
        }
    }
}

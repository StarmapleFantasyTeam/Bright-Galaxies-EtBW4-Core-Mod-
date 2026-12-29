package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

/**
 * 客户端资源探测（§84 凭证虚拟交易校验）：仅供 {@code TradeCredentials} 的
 * 资源探测回落路径调用——专用服上该类<b>永远不会被引用</b>（专用服
 * {@code ServerLifecycleHooks.getCurrentServer()} 恒非 null，走不到这里），
 * 类加载安全。任何异常由调用方兜底，本类自身也不抛出。
 */
public final class ClientResourceProbe {

    private ClientResourceProbe() {}

    /** 资源是否存在（客户端资源管理器含数据包资源）。环境不可用时宽松放行（true）。 */
    public static boolean exists(@Nullable ResourceLocation loc) {
        if (loc == null) return false;
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc == null || mc.getResourceManager() == null) return true;
            return mc.getResourceManager().getResource(loc).isPresent();
        } catch (Throwable t) {
            return true;
        }
    }
}

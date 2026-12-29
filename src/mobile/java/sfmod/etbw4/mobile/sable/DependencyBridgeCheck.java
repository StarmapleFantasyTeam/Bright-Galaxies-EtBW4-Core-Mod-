package sfmod.etbw4.mobile.sable;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import sfmod.etbw4.mobile.Etbw4Mobile;
import sfmod.etbw4.mobile.env.MobileEnv;

/**
 * 依赖模组适配检测（"现有适配"，参考 SableBridge 2.2.x 的职责划分）：
 *
 * <p>Android 端运行 Create: Aeronautics 需要 Sable 物理前置，而 Sable 的
 * Rapier 原生库（{@code sable_rapier_*.so}）必须从应用<b>运行目录</b>加载。
 * 自本分支起，<b>etbw4_mobile 已内置四 ABI 的安卓版 Rapier 原生</b>，并经
 * {@code MixinRapier3D} 接管 {@code Rapier3D.loadLibrary}，把原生解压到
 * {@code <游戏目录>/.sable/natives/}（整合包实例目录，不被系统当作缓存清理）——
 * 即由本模组直接充当安卓原生桥，<b>不再依赖 SableBridge</b>。</p>
 *
 * <ul>
 *   <li>Android + Sable 存在 + SableBridge 也在 → 日志提示让位（由 SableBridge 处理）；</li>
 *   <li>Android + Sable 存在 + SableBridge 不在 → 日志确认本模组内置桥已接管；</li>
 *   <li>其余依赖（etbw4_core / create / stellaris / aerowarptics）状态在
 *       {@code /etbw4mobile status} 中汇报。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Mobile.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class DependencyBridgeCheck {

    private static boolean hinted;

    private DependencyBridgeCheck() {
    }

    /** 模组加载状态查询（ModList 不可用时按未加载）。 */
    public static boolean loaded(String modId) {
        try {
            return ModList.get().isLoaded(modId);
        } catch (Throwable t) {
            return false;
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (hinted) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        hinted = true;

        if (!MobileEnv.isAndroid()) return;
        if (!loaded("sable")) return; // 未装 Aeronautics/Sable 物理前置则无需桥

        if (loaded("sablebridge")) {
            Etbw4Mobile.LOGGER.info(
                    "[EtBW4 Mobile] 检测到 SableBridge 在场——Rapier 安卓原生由其处理，本模组 Mixin 已让位");
        } else {
            Etbw4Mobile.LOGGER.info(
                    "[EtBW4 Mobile] Sable 在场且未装 SableBridge——本模组内置 Rapier 安卓原生桥已接管（无需 SableBridge）");
        }
    }
}

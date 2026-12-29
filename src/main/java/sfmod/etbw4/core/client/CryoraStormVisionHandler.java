package sfmod.etbw4.core.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 寒涡风暴·视野强行削减（14078）。
 *
 * <p>寒涡风暴（{@code vortex_storm}）作为极端型天气，触发时把雾的近 / 远平面距离
 * 一并压缩 20%（{@link #VISION_FACTOR}），表现为可见距离被强行拉近。风晶冰雹
 * （{@code windrite_hail}）不削减视野——该判定由服务端下发：冰雹时
 * {@link CryoraStormMusicHandler#isVortexActive()} 为 false，本处理器直接跳过。</p>
 *
 * <p>削减为<b>强制</b>效果，读取的是服务端原始天气信号（不受 BGM 配置开关影响）。
 * 仅在客户端、且玩家位于 {@code etbw4:cryora} 维度、且风暴激活时生效；离开维度 /
 * 风暴结束后随信号复位，视野即时恢复。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class CryoraStormVisionHandler {

    /** 视野保留比例：0.8 = 可见距离削减 20%。 */
    private static final float VISION_FACTOR = 0.80F;

    private CryoraStormVisionHandler() {
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        // 仅寒涡风暴激活时削减；冰雹 / 其它维度 / 晴期一律跳过
        if (!CryoraStormMusicHandler.isVortexActive()) {
            return;
        }
        event.scaleNearPlaneDistance(VISION_FACTOR);
        event.scaleFarPlaneDistance(VISION_FACTOR);
        // ViewportEvent.RenderFog 的距离改动必须 cancel 才会生效（NeoForge 契约）
        event.setCanceled(true);
    }
}

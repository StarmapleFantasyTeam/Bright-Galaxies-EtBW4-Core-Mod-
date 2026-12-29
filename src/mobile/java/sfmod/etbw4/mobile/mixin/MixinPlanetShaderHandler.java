package sfmod.etbw4.mobile.mixin;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sfmod.etbw4.mobile.shader.MobileShaderGate;

/**
 * PostChain 门控：拦截 {@code etbw4_core} 的
 * {@code PlanetShaderHandler#onClientTick(ClientTickEvent.Post)}（每 tick 驱动
 * GameRenderer.postEffect 的入口）。
 *
 * <p>策略 OFF / LITE（AUTO 在移动端亦即关闭）时取消主模组本次 tick 的
 * PostChain 加载 / resize 逻辑——高配光影（调色 + 饱和度后处理）不运行；
 * <b>天空着色</b>（{@code Etbw4SkyEffects}，dimension_type effects 独立层）
 * 与<b>原版基础光照</b>不受影响，即"只保留天空着色和基础的光照着色"。</p>
 *
 * <p>目标为本模组家族自有类（非 MC 类），方法名运行时不变，无需 refmap。</p>
 */
@Mixin(targets = "sfmod.etbw4.core.client.render.PlanetShaderHandler")
public abstract class MixinPlanetShaderHandler {

    @Inject(method = "onClientTick", at = @At("HEAD"), cancellable = true)
    private static void etbw4mobile$gatePostChain(ClientTickEvent.Post event, CallbackInfo ci) {
        if (MobileShaderGate.blockPostChain()) {
            MobileShaderGate.ensureCleaned();
            ci.cancel();
        }
    }
}

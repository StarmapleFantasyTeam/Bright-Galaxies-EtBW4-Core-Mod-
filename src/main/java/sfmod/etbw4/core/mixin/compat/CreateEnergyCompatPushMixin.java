package sfmod.etbw4.core.mixin.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import me.moltea.unbound.machine.DeviceBlockEntity;
import sfmod.etbw4.core.compat.CreateEnergyCompat;

/**
 * §195 Create Energy Compat：拦截 Unbound 转换器（Converter）的外推通道
 * {@code NeoForgeEnergy.push}（经 {@code Services.ENERGY} 调用）。
 *
 * <p>原桥 1:1 直推；本 mixin 把入参的 Unbound 单位按 {@code 1/ratio}（默认 1.25）
 * 放大成 FE 推给目标，再按实际推入量折回 Unbound 单位作为返回值（调用方用它直接
 * 扣设备储能），分数进位累加不丢能量。兼容关闭时返回 0 = 完全隔离。</p>
 */
@Mixin(targets = "me.moltea.unbound.neoforge.energy.NeoForgeEnergy")
public abstract class CreateEnergyCompatPushMixin {

    @Inject(method = "push", at = @At("HEAD"), cancellable = true, remap = false)
    private void etbw4$compatPush(ServerLevel level, BlockPos pos, Direction side, int amount,
                                  CallbackInfoReturnable<Integer> cir) {
        if (!CreateEnergyCompat.enabled()) {
            cir.setReturnValue(0);
            return;
        }
        // 原桥守卫原样保留：目标不能是 Unbound 设备自身（防自环）
        if (amount > 0 && !(level.getBlockEntity(pos) instanceof DeviceBlockEntity)) {
            cir.setReturnValue(CreateEnergyCompat.pushForeign(level, pos, side, amount));
        } else {
            cir.setReturnValue(0);
        }
    }
}

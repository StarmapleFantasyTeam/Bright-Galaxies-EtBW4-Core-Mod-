package sfmod.etbw4.core.mixin.compat;

import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import me.moltea.unbound.machine.DeviceBlockEntity;
import sfmod.etbw4.core.compat.CreateEnergyCompat;

/**
 * §195 Create Energy Compat：拦截 Unbound 的 NeoForge FE 直通桥
 * {@code NeoForgeEnergy$Handler}（所有带电设备的 FE 收/放口），接入核心模组的
 * 受控换算层 {@link CreateEnergyCompat}。
 *
 * <p>原桥口径为 1 FE = 1 Unbound 单位无差别直通；本 mixin 把它替换成：</p>
 * <ul>
 *   <li>兼容开启：FE↔Unbound 按 {@code compat.create_energy_ratio}（默认 0.8）双向换算，
 *       分数逐设备进位累加不丢能量；</li>
 *   <li>兼容关闭：完全隔离——FE 收/放一律拒绝（0），可收/可放探针返回 false，
 *       Create 生态侧看不到可用的能量接口。</li>
 * </ul>
 *
 * <p>目标类是 Unbound 的包私有 record，经 targets 字符串定位；方法名与运行时
 * 一致（unbound 未混淆），remap 关闭避免注解处理器误映射。</p>
 */
@Mixin(targets = "me.moltea.unbound.neoforge.energy.NeoForgeEnergy$Handler")
public abstract class CreateEnergyCompatHandlerMixin {

    @Shadow(remap = false)
    @Final
    private DeviceBlockEntity device;

    @Shadow(remap = false)
    @Final
    @Nullable
    private Direction side;

    /** FE → Unbound：机械动力侧能量按 0.8（可配）换算充入设备，与 Unbound 内部电网同时累加。 */
    @Inject(method = "receiveEnergy", at = @At("HEAD"), cancellable = true, remap = false)
    private void etbw4$compatReceive(int maxReceive, boolean simulate, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(CreateEnergyCompat.enabled()
                ? CreateEnergyCompat.receiveForeign(device, side, maxReceive, simulate)
                : 0);
    }

    /** Unbound → FE：设备储能按 1/ratio（默认 1.25）放大后给机械动力生态抽用。 */
    @Inject(method = "extractEnergy", at = @At("HEAD"), cancellable = true, remap = false)
    private void etbw4$compatExtract(int maxExtract, boolean simulate, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(CreateEnergyCompat.enabled()
                ? CreateEnergyCompat.extractForeign(device, side, maxExtract, simulate)
                : 0);
    }

    /** 兼容关闭：对外宣告不可收。 */
    @Inject(method = "canReceive", at = @At("HEAD"), cancellable = true, remap = false)
    private void etbw4$compatCanReceive(CallbackInfoReturnable<Boolean> cir) {
        if (!CreateEnergyCompat.enabled()) cir.setReturnValue(false);
    }

    /** 兼容关闭：对外宣告不可抽。 */
    @Inject(method = "canExtract", at = @At("HEAD"), cancellable = true, remap = false)
    private void etbw4$compatCanExtract(CallbackInfoReturnable<Boolean> cir) {
        if (!CreateEnergyCompat.enabled()) cir.setReturnValue(false);
    }

    /** FE 侧读数同步换算：储能按 1/ratio 折算成 FE 口径显示。 */
    @Inject(method = "getEnergyStored", at = @At("RETURN"), cancellable = true, remap = false)
    private void etbw4$compatStored(CallbackInfoReturnable<Integer> cir) {
        if (CreateEnergyCompat.enabled()) {
            cir.setReturnValue((int) Math.round(cir.getReturnValueI() / CreateEnergyCompat.ratio()));
        }
    }

    /** FE 侧读数同步换算：容量按 1/ratio 折算成 FE 口径显示。 */
    @Inject(method = "getMaxEnergyStored", at = @At("RETURN"), cancellable = true, remap = false)
    private void etbw4$compatMaxStored(CallbackInfoReturnable<Integer> cir) {
        if (CreateEnergyCompat.enabled()) {
            cir.setReturnValue((int) Math.round(cir.getReturnValueI() / CreateEnergyCompat.ratio()));
        }
    }
}

package sfmod.etbw4.core.mixin;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Camera 方法访问器（14026 跃迁电影运镜）：{@code setPosition} 为 protected，
 * 过场镜头接管（{@code ViewportEvent.ComputeCameraAngles} 只暴露 setAngles）
 * 需经 Invoker 调用以设置分离机位坐标。
 */
@Mixin(Camera.class)
public interface CameraAccessor {

    @Invoker("setPosition")
    void etbw4$setPosition(double x, double y, double z);
}

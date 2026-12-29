package sfmod.etbw4.core.mixin.client;

import me.moltea.unbound.client.sky.Sky;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

/**
 * Unbound {@code client/sky/Skies} 私有天空表访问器。
 *
 * <p>用于向 {@code SKIES} 注入 etbw4 天体的天空（如寒涡星的森勒尔+星环）。
 * unbound 的 {@code SkyRendererMixin.unbound$keepSkyForTelescope} 对
 * <b>任意</b> {@code Skies.of(level) != null} 的维度接管天空渲染——
 * 只要表里有条目，unbound 就会画出其中的主天体、伴天体与星环。</p>
 *
 * <p>{@code SKIES} 在 unbound 类静态初始化中创建（HashMap，可变），
 * 通过本访问器读取前访问任意 {@code Skies.of} 即可确保初始化完成。</p>
 */
@Mixin(targets = "me.moltea.unbound.client.sky.Skies")
public interface UnboundSkiesAccessor {

    @Accessor("SKIES")
    static Map<ResourceKey<Level>, Sky> unbound$skies() {
        throw new AssertionError("mixin accessor 未被应用");
    }
}

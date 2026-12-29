package sfmod.etbw4.core.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.client.gui.components.toasts.AdvancementToast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * AdvancementToast 字段访问器（demo20.1）：读取原版成就 toast 持有的
 * {@link AdvancementHolder}，供全息成就面板展示标题 / 类型。
 *
 * <p><b>14026 修复</b>：1.21.1 的字段名为 {@code advancement}（此前误写 {@code holder}
 * 导致访问器失效，原版成就完成提示未被全息面板接管）。</p>
 */
@Mixin(AdvancementToast.class)
public interface AdvancementToastAccessor {

    @Accessor("advancement")
    AdvancementHolder etbw4$getHolder();
}

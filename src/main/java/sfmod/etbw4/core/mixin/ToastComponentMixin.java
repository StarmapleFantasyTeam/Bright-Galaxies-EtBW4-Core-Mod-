package sfmod.etbw4.core.mixin;

import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.client.gui.components.toasts.AdvancementToast;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.client.UiStyleHandoff;
import sfmod.etbw4.core.progress.ProgressToastManager;

/**
 * 成就弹窗全息化（demo20.1）：拦截 {@link ToastComponent#addToast(Toast)}，
 * 当弹入的是原版 {@link AdvancementToast} 且"全息面板"开关开启时，改由
 * {@link ProgressToastManager} 以全息面板呈现（标题=成就名，副标题=原版类型文案：
 * 任务/目标/挑战），并取消原版右上角 toast——成就 UI 与模组事件弹窗风格统一。
 *
 * <p>开关关闭（{@code holographic_fancy_toast=false}）或成就无展示信息时交还
 * 原版行为，安全兜底。</p>
 */
@Mixin(ToastComponent.class)
public abstract class ToastComponentMixin {

    @Inject(method = "addToast", at = @At("HEAD"), cancellable = true)
    private void etbw4$holographicAdvancement(Toast toast, CallbackInfo ci) {
        // demo36.2：扩展模组在场 → 交还 vanilla 链路，由扩展自己的 mixin 接管
        if (UiStyleHandoff.active()) return;
        if (!(toast instanceof AdvancementToast advToast)) return;
        if (!Etbw4ClientConfig.holoFancyToast()) return;   // 全息面板关闭：原版行为
        try {
            DisplayInfo display = ((AdvancementToastAccessor) advToast)
                    .etbw4$getHolder().value().display().orElse(null);
            if (display == null) return;                   // 无展示信息：原版行为
            ProgressToastManager.showAdvancement(display.getTitle(), typeLabel(display.getType()), display.getType());
            ci.cancel();
        } catch (Throwable ignored) {
            // 任何异常都交还原版，绝不让成就弹窗把客户端炸掉
        }
    }

    /** 成就类型 → 原版翻译键（任务/目标/挑战，复用 vanilla 文案）。 */
    private static Component typeLabel(AdvancementType type) {
        return Component.translatable(switch (type == null ? AdvancementType.TASK : type) {
            case TASK -> "advancements.toast.task";
            case GOAL -> "advancements.toast.goal";
            case CHALLENGE -> "advancements.toast.challenge";
        });
    }
}

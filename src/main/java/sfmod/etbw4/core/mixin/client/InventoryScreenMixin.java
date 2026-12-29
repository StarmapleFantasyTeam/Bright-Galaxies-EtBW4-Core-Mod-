package sfmod.etbw4.core.mixin.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sfmod.etbw4.core.client.StellarCoinHud;

/**
 * 物品栏货币 HUD（demo38）：在 {@link InventoryScreen#render} 尾部叠加
 * 星尘信用点（SC）信息层——右上角货币图标 + 动态余额（服务端余额变动即时推送刷新，
 * 见 {@link StellarCoinHud}）。不改动物品栏本体任何渲染，仅追加绘制。
 */
@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", at = @At("TAIL"))
    private void etbw4$stellarCoinHud(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        StellarCoinHud.render((InventoryScreen) (Object) this, graphics);
    }
}

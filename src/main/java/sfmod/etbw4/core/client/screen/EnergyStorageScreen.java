package sfmod.etbw4.core.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import sfmod.etbw4.core.terminal.EnergyStorageMenu;

/**
 * 储能舱电池屏幕（demo19.1）：4 电池槽 + 能量条（账本 /100）+ 玩家背包。
 */
public class EnergyStorageScreen extends net.minecraft.client.gui.screens.inventory.AbstractContainerScreen<EnergyStorageMenu> {

    private static final int IMG_W = 176, IMG_H = 156;

    public EnergyStorageScreen(EnergyStorageMenu menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title);
        this.imageWidth = IMG_W;
        this.imageHeight = IMG_H;
    }

    @Override
    protected void init() {
        super.init();
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(gfx, mouseX, mouseY, partialTick);
        super.render(gfx, mouseX, mouseY, partialTick);
        this.renderTooltip(gfx, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics gfx, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // 面板底
        gfx.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xF00B1622);
        gfx.renderOutline(x, y, this.imageWidth, this.imageHeight, 0xFF2BB8D9);
        gfx.fill(x, y, x + this.imageWidth, y + 1, 0xFF3AE8FF);

        // 标题
        gfx.drawString(this.font, this.title, x + 8, y + 6, 0xFFB8F6FF, false);

        // 电池槽底（4 格）
        for (int i = 0; i < 4; i++) {
            int sx = x + 52 + i * 18;
            int sy = y + 25;
            gfx.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xFF081A2C);
            gfx.renderOutline(sx - 1, sy - 1, 18, 18, 0xFF3A9AB8);
        }

        // 能量条（账本 /100）
        int barX = x + 8, barY = y + 46, barW = 160, barH = 8;
        gfx.fill(barX, barY, barX + barW, barY + barH, 0xFF081A2C);
        float pct = Math.min(1f, this.menu.energyValue() / EnergyStorageMenu.maxEnergy());
        int fillW = (int) (barW * pct);
        if (fillW > 0) {
            gfx.fill(barX, barY, barX + fillW, barY + barH, 0xFF3AE8FF);
        }
        gfx.renderOutline(barX, barY, barW, barH, 0xFF2BB8D9);
        String text = String.format("%.0f / %.0f", this.menu.energyValue(), EnergyStorageMenu.maxEnergy());
        gfx.drawString(this.font, text, x + 8, barY + barH + 2, 0xFF60A8C0, false);
    }
}

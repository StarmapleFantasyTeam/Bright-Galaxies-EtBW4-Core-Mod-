package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;

/**
 * 星尘信用点（SC）货币 HUD（demo38）：物品栏（InventoryScreen）右上角的
 * <b>货币图标 + 动态余额</b>信息层（布局对照概念图：紫色币标在框右上角外侧，右侧为数值条）。
 *
 * <p><b>动态取值</b>：数值来自服务端同步（{@code StellarCoinSyncPayload}）——登录全量同步、
 * 之后余额每次变动（任务奖励入账 / 商店扣款 / 作弊调整 / 小游戏结算）服务端即时推送，
 * 本类缓存后下一帧渲染即刷新，无需重开界面。</p>
 *
 * <p><b>渲染位置</b>：锚定物品栏面板右上角外侧（{@code topPos - 12}），与面板右缘对齐；
 * JEI 类侧边模组在屏幕更右侧，不冲突。客户端配置 {@code inventory_coin_hud} 可整体关闭。</p>
 *
 * <p><b>dist 安全</b>：仅由客户端 mixin（etbw4_core.mixins.json client 列表）与
 * {@code Etbw4Network} 反射（客户端类缺席静默）触达，服务端不加载。</p>
 */
public final class StellarCoinHud {
    private StellarCoinHud() {}

    /** 货币图标（16×16 像素图，渲染为 9×9 原版图标尺寸）。 */
    public static final ResourceLocation ICON =
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "textures/gui/stellar_coin.png");

    /** 余额数值色：亮青蓝（对照概念图的蓝色数值条）。 */
    private static final int VALUE_COLOR = 0x7FD6FF;

    /** 客户端缓存的最新余额（服务端推送覆盖；未同步前显示 0）。 */
    private static volatile long balance = 0L;

    /** 服务端余额同步入口（Etbw4Network 反射调用）。 */
    public static void acceptBalance(long value) {
        balance = Math.max(0L, value);
    }

    /** 当前余额（客户端缓存）。 */
    public static long balance() {
        return balance;
    }

    /** 物品栏渲染尾部调用（InventoryScreenMixin @At("TAIL")）。 */
    public static void render(InventoryScreen screen, GuiGraphics g) {
        if (!Etbw4ClientConfig.inventoryCoinHud()) return;
        Font font = Minecraft.getInstance().font;

        String value = format(balance());
        int textW = font.width(value);
        int right = screen.getGuiLeft() + screen.getXSize(); // 面板右缘
        int y = screen.getGuiTop() - 12;                     // 面板上方一行
        if (y < 2) y = 2;

        int iconX = right - textW - 14;
        int textX = iconX + 12;
        // 图标：16×16 贴图缩至 9×9（原版物品图标尺寸）
        g.blit(ICON, iconX, y, 9, 9, 0f, 0f, 16, 16, 16, 16);
        g.drawString(font, value, textX, y + 1, VALUE_COLOR, true);
    }

    /** 千位分隔格式化（仅非负数）。 */
    private static String format(long v) {
        String s = Long.toString(Math.max(0L, v));
        StringBuilder sb = new StringBuilder(s.length() + s.length() / 3);
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.length() - i) % 3 == 0) sb.append(',');
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}

package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import sfmod.etbw4.core.client.AdvancedCommClientState.Entry;

import java.util.ArrayList;
import java.util.List;

/**
 * 进阶通信终端 GUI（§84）：双子页框架。
 *
 * <p><b>橱窗页</b>：凭证通讯录（服务端同步快照，无效凭证灰显且不可交易）+
 * 兑换区（SC ↔ 银河币 50:1）+ 银河币储存槽存取 + 提示区（准入拒绝红字等）。
 * <b>通信页</b>：服务端收集的 NPC 任务等文本区（原聊天终端内容搬进 GUI）。</p>
 *
 * <p>本类为框架层：动作（放入凭证/兑换/存取/远程交易打开）经
 * {@link AdvancedCommActions} 发 C2S 包，由服务端权威处理后再同步刷新。
 * 全部绘制 try-catch 保护，异常不崩溃。</p>
 */
public final class AdvancedCommScreen extends Screen {

    /** 页签。 */
    private enum Tab { SHOWCASE, COMM }

    private static final int PANEL_W = 260;
    private static final int PANEL_H = 200;

    private Tab tab = Tab.SHOWCASE;
    private final List<String> commLines;
    /** 通信页滚动偏移。 */
    private int commScroll = 0;
    /** 选中的通讯录条目（交易打开由动作层处理）。 */
    private Entry selected = null;

    private AdvancedCommScreen(List<String> commLines) {
        super(Component.literal("星际通信终端"));
        this.commLines = commLines == null ? List.of() : commLines;
    }

    /** 入口（服务端载荷反射调用，{@code Etbw4Network.handleOpenAdvancedComm}）。 */
    public static void open(List<String> commLines) {
        try {
            AdvancedCommClientState.commLines = commLines;
            AdvancedCommActions.requestSync();
            Minecraft mc = Minecraft.getInstance();
            if (mc != null && mc.player != null) {
                mc.setScreen(new AdvancedCommScreen(commLines));
            }
        } catch (Throwable ignored) {}
    }

    @Override
    public boolean isPauseScreen() { return false; }

    // ===== 布局 =====

    private int left() { return (this.width - PANEL_W) / 2; }
    private int top() { return (this.height - PANEL_H) / 2; }

    // ===== 渲染 =====

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        try {
            g.fill(0, 0, this.width, this.height, 0xC8_08_0C_14);
            int x = left(), y = top();
            g.fill(x, y, x + PANEL_W, y + PANEL_H, 0xF0_0E_14_22);
            g.renderOutline(x, y, PANEL_W, PANEL_H, 0xFF_3A_6E_A0);
            drawHeader(g, x, y);
            if (tab == Tab.SHOWCASE) renderShowcase(g, x, y, mouseX, mouseY);
            else renderComm(g, x, y, mouseX, mouseY);
            drawNotice(g, x, y + PANEL_H);
        } catch (Throwable ignored) {}
    }

    private void drawHeader(GuiGraphics g, int x, int y) {
        // 标题
        g.drawString(this.font, "§b📡 星际通信终端", x + 8, y + 6, 0xFFFFFF, true);
        // SC 余额（右上）
        long sc = StellarCoinHud.balance();
        g.drawString(this.font, "§eSC: §f" + sc, x + PANEL_W - this.font.width("SC: " + sc) - 10,
                y + 6, 0xFFFFFF, true);
        // 页签
        int tabY = y + 18;
        drawTab(g, x + 8, tabY, 70, "🛰 橱窗", tab == Tab.SHOWCASE, () -> tab = Tab.SHOWCASE);
        drawTab(g, x + 84, tabY, 70, "📡 通信", tab == Tab.COMM, () -> tab = Tab.COMM);
    }

    private void drawTab(GuiGraphics g, int x, int y, int w, String label, boolean active, Runnable onClick) {
        int bg = active ? 0xFF_1B_3A_5C : 0xF0_10_18_28;
        g.fill(x, y, x + w, y + 12, bg);
        g.renderOutline(x, y, w, 12, active ? 0xFF_4F_C3_E8 : 0xFF_2A_3E_58);
        g.drawString(this.font, label, x + (w - this.font.width(label)) / 2, y + 3,
                active ? 0xFFFFFF : 0xFF_9A_B8_D0, false);
        this.tabButtons.add(new int[]{x, y, w, 12});
        if (active) this.lastTabRect = null;
        // 点击判定延后到 mouseClicked（存 rect）
        if (onClick != null) tabActions.put(x + "," + y, onClick);
    }

    private final java.util.Map<String, Runnable> tabActions = new java.util.HashMap<>();
    private final List<int[]> tabButtons = new ArrayList<>();
    private int[] lastTabRect = null;

    /** 橱窗页。 */
    private void renderShowcase(GuiGraphics g, int x, int y, int mx, int my) {
        int bodyY = y + 34;
        // 凭证槽（9 格）
        g.drawString(this.font, "§7凭证槽（远程交易授权）", x + 8, bodyY, 0xFFFFFF, false);
        int slotY = bodyY + 11;
        List<Entry> entries = AdvancedCommClientState.credentialEntries;
        for (int i = 0; i < 9; i++) {
            int sx = x + 8 + i * 18;
            g.fill(sx, slotY, sx + 16, slotY + 16, 0xFF_14_1C_2C);
            g.renderOutline(sx, slotY, 16, 16, 0xFF_2A_3E_58);
            Entry e = entryAtSlot(entries, i);
            if (e != null) {
                int c = e.valid() ? e.tint() : 0xFF_66_66_66;
                // 徽记：菱形
                int cx = sx + 8, cy = slotY + 8;
                vLine(g, cx, cy - 5, cy - 1, c);
                vLine(g, cx - 1, cy, cy, c); vLine(g, cx + 1, cy, cy, c);
                g.fill(cx - 1, cy + 1, cx + 2, cy + 2, c);
                vLine(g, cx - 3, cy + 3, cy + 4, c); vLine(g, cx + 2, cy + 3, cy + 4, c);
                if (!e.valid()) g.drawString(this.font, "§c×", sx + 5, slotY + 4, 0xFFFFFF, false);
            }
        }
        // 通讯录列表
        int listY = slotY + 22;
        g.drawString(this.font, "§7通讯录", x + 8, listY, 0xFFFFFF, false);
        int rowY = listY + 11;
        int rowH = 10;
        int maxRows = 4;
        int shown = 0;
        selected = null;
        for (Entry e : entries) {
            if (shown >= maxRows || rowY + rowH > y + PANEL_H - 46) break;
            String label = (e.valid() ? "§f" : "§8") + e.title() + " §7· §7" + e.sub();
            boolean hover = mx >= x + 8 && mx <= x + PANEL_W - 8 && my >= rowY && my < rowY + rowH;
            if (hover) g.fill(x + 6, rowY - 1, x + PANEL_W - 6, rowY + rowH - 1, 0x40_4F_C3_E8);
            g.drawString(this.font, label, x + 10, rowY, 0xFFFFFF, false);
            if (hover && e.valid()) selected = e;
            rowY += rowH;
            shown++;
        }
        if (entries.isEmpty()) {
            g.drawString(this.font, "§8（无凭证——与原住民交易购买后放入）", x + 10, rowY, 0xFFFFFF, false);
        }
        // 兑换区 + 储存槽
        int bottomY = y + PANEL_H - 44;
        g.fill(x + 8, bottomY, x + PANEL_W - 8, bottomY + 18, 0xFF_12_1A_28);
        long coins = AdvancedCommClientState.coinCount;
        g.drawString(this.font, "§e银河币储存槽: §f" + coins, x + 14, bottomY + 5, 0xFFFFFF, false);
        // 按钮
        button(g, x + 110, bottomY + 3, 66, 12, "50SC→1币",
                () -> AdvancedCommActions.exchangeScToCoin(50));
        button(g, x + 180, bottomY + 3, 30, 12, "1币→SC",
                () -> AdvancedCommActions.exchangeCoinToSc(1));
        button(g, x + 14, bottomY + 20, 44, 12, "取出×1",
                () -> AdvancedCommActions.takeCoins(1));
        button(g, x + 62, bottomY + 20, 44, 12, "存入手持",
                () -> AdvancedCommActions.depositHeldCoins());
        if (selected != null) {
            g.drawString(this.font, "§a▶ 点击交易: " + selected.title(), x + 112, bottomY + 24,
                    0xFFFFFF, false);
        }
    }

    private void renderComm(GuiGraphics g, int x, int y, int mx, int my) {
        int bodyY = y + 34;
        int maxH = y + PANEL_H - 12 - bodyY;
        g.enableScissor(x + 4, bodyY, x + PANEL_W - 4, bodyY + maxH);
        int rowY = bodyY - commScroll;
        for (String line : commLines) {
            if (rowY > bodyY + maxH) break;
            if (rowY + 10 >= bodyY) {
                g.drawString(this.font, line, x + 10, rowY, 0xFFFFFF, false);
            }
            rowY += 10;
        }
        g.disableScissor();
    }

    private void drawNotice(GuiGraphics g, int x, int y) {
        String n = AdvancedCommClientState.currentNotice();
        if (n.isEmpty()) return;
        g.drawString(this.font, n, x + 8, y + 2, AdvancedCommClientState.noticeColor, true);
    }

    // ===== 交互 =====

    private record Btn(int x, int y, int w, int h, Runnable action) {}
    private final List<Btn> buttons = new ArrayList<>();

    private void button(GuiGraphics g, int x, int y, int w, int h, String label, Runnable action) {
        g.fill(x, y, x + w, y + h, 0xFF_1B_3A_5C);
        g.renderOutline(x, y, w, h, 0xFF_4F_C3_E8);
        g.drawString(this.font, label, x + (w - this.font.width(label)) / 2, y + (h - 8) / 2,
                0xFFFFFF, false);
        buttons.add(new Btn(x, y, w, h, action));
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        for (Btn b : buttons) {
            if (mx >= b.x() && mx < b.x() + b.w() && my >= b.y() && my < b.y() + b.h()) {
                try { b.action().run(); } catch (Throwable ignored) {}
                return true;
            }
        }
        for (int[] t : tabButtons) {
            if (mx >= t[0] && mx < t[0] + t[2] && my >= t[1] && my < t[1] + t[3]) {
                Runnable r = tabActions.get(t[0] + "," + t[1]);
                if (r != null) { try { r.run(); } catch (Throwable ignored) {} }
                return true;
            }
        }
        // 通讯录点击 → 远程交易
        if (selected != null) {
            try {
                AdvancedCommActions.openRemoteTrade(selected.people(), selected.job());
            } catch (Throwable ignored) {}
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double dx, double dy) {
        if (tab == Tab.COMM) {
            commScroll = Math.max(0, commScroll - (int) dy * 12);
            return true;
        }
        return super.mouseScrolled(mx, my, dx, dy);
    }

    // ===== 工具 =====

    private static Entry entryAtSlot(List<Entry> entries, int slot) {
        for (Entry e : entries) if (e.slot() == slot) return e;
        return null;
    }

    private static void vLine(GuiGraphics g, int x, int y0, int y1, int color) {
        g.fill(x, y0, x + 1, y1 + 1, color);
    }
}

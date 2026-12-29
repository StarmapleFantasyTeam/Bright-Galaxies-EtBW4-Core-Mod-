package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 虚拟交易面板（§84 方案③）：凭证通讯录点击后打开——不绑实体、纯交易表驱动，
 * NPC 不在场也能交易。左列货品列表（代价 → 结果、售罄置灰），右侧 NPC 模型
 * 渲染区（模型快照缺席时显示民族徽记，不影响交易）。点击货品行 → C2S 购买
 * （服务端权威扣银河币/物品、发货，守恒校验）。
 *
 * <p>全部绘制防御式，异常不崩溃。</p>
 */
public final class VirtualTradeScreen extends Screen {

    private static final int PANEL_W = 250;
    private static final int PANEL_H = 190;

    /** 一条货品（服务端序列化行解析而来）。 */
    private record Offer(String wantsId, int wantsCount, String extraId, int extraCount,
                         String givesId, int givesCount, int uses, int maxUses, int xp,
                         int index) {
        boolean outOfStock() { return maxUses > 0 && uses >= maxUses; }
    }

    private final List<Offer> offers = new ArrayList<>();
    private final String title;
    private final String sub;
    private final String people;
    private final String job;
    private final int tint;
    private int scroll = 0;
    /** 服务端回执提示（购买成功/失败，经 AdvancedCommClientState.notice 不冲突——本面板独立提示）。 */
    private String localNotice = "";
    private long localNoticeUntil = 0L;

    private VirtualTradeScreen(List<String> rows, String title, String sub, String tint,
                               String people, String job) {
        super(Component.literal("远程交易"));
        this.title = title == null || title.isBlank() ? "???" : title;
        this.sub = sub == null ? "" : sub;
        this.people = people;
        this.job = job;
        int c = 0xFF555555;
        try { c = (int) Long.parseLong(tint, 16); } catch (Throwable ignored) {}
        this.tint = 0xFF000000 | c;
        parse(rows);
        VirtualTradeClient.setContext(people, job);
    }

    /** 反射入口（{@code Etbw4Network.handleVirtualTradeOffers}）。 */
    public static void open(List<String> offers, String title, String sub, String tint,
                            String people, String job) {
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc != null && mc.player != null) {
                mc.setScreen(new VirtualTradeScreen(offers, title, sub, tint, people, job));
            }
        } catch (Throwable ignored) {}
    }

    @Override
    public void removed() {
        VirtualTradeClient.clearContext();
        NativePortrait.discard();
        super.removed();
    }

    private void parse(List<String> rows) {
        try {
            if (rows == null) return;
            int idx = 0;
            for (String raw : rows) {
                String[] f = raw.split("\u001f", -1);
                if (f.length < 9) continue;
                try {
                    offers.add(new Offer(f[0], Integer.parseInt(f[1]), f[2], Integer.parseInt(f[3]),
                            f[4], Integer.parseInt(f[5]), Integer.parseInt(f[6]),
                            Integer.parseInt(f[7]), Integer.parseInt(f[8]), idx++));
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
    }

    @Override
    public boolean isPauseScreen() { return false; }

    private int left() { return (this.width - PANEL_W) / 2; }
    private int top() { return (this.height - PANEL_H) / 2; }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        try {
            g.fill(0, 0, this.width, this.height, 0xC8_08_0C_14);
            int x = left(), y = top();
            g.fill(x, y, x + PANEL_W, y + PANEL_H, 0xF0_0E_14_22);
            g.renderOutline(x, y, PANEL_W, PANEL_H, 0xFF_3A_6E_A0);
            // 标题 + 民族色条
            g.fill(x, y, x + 3, y + PANEL_H, tint);
            g.drawString(this.font, "§b🛰 远程交易 §7· §f" + title + " §7· " + sub,
                    x + 10, y + 6, 0xFFFFFF, true);
            g.drawString(this.font, "§e银河币: §f" + AdvancedCommClientState.coinCount,
                    x + PANEL_W - 84, y + 6, 0xFFFFFF, true);
            // 货品列表
            int listY = y + 20;
            int maxH = y + PANEL_H - 34 - listY;
            g.enableScissor(x + 4, listY, x + PANEL_W - 4, listY + maxH);
            int rowY = listY - scroll;
            Offer clicked = null;
            for (Offer o : offers) {
                if (rowY > listY + maxH) break;
                if (rowY + 22 >= listY) {
                    boolean hover = mouseX >= x + 6 && mouseX <= x + PANEL_W - 6
                            && mouseY >= rowY && mouseY < rowY + 22;
                    if (hover && !o.outOfStock()) {
                        g.fill(x + 6, rowY, x + PANEL_W - 6, rowY + 22, 0x40_4F_C3_E8);
                        clicked = o;
                    }
                    drawOffer(g, o, x + 10, rowY);
                }
                rowY += 22;
            }
            g.disableScissor();
            if (offers.isEmpty()) {
                g.drawString(this.font, "§8（该交易表暂无可交易条目）", x + 12, listY + 6, 0xFFFFFF, false);
            }
            // NPC 模型渲染区：在线/离线都用模型快照（Portrait 同款链路）；模型缺席回落民族徽记
            int ex = x + PANEL_W - 34, ey = y + 24;
            if (!NativePortrait.render(g, people, job, ex - 14, ey - 10, ex + 14, ey + 26)) {
                drawEmblem(g, ex, ey);
            }
            // 提示条
            String n = System.currentTimeMillis() < localNoticeUntil ? localNotice : "";
            if (!n.isEmpty()) g.drawString(this.font, n, x + 10, y + PANEL_H + 4, 0xFFFFFF, true);
        } catch (Throwable ignored) {}
    }

    private void drawOffer(GuiGraphics g, Offer o, int x, int y) {
        int color = o.outOfStock() ? 0xFF666666 : 0xFFFFFF;
        String style = o.outOfStock() ? "§8" : "§f";
        String want = shortName(o.wantsId()) + " ×" + o.wantsCount();
        String give = shortName(o.givesId()) + " ×" + o.givesCount();
        String arrow = o.extraId().isEmpty() ? "§7→" : "§7+ " + shortName(o.extraId()) + " ×" + o.extraCount() + " §7→";
        g.drawString(this.font, style + want + " " + arrow + " §e" + give,
                x, y + 2, color, false);
        String stock = o.outOfStock() ? "§c售罄" : "§8剩 " + Math.max(0, o.maxUses() - o.uses());
        g.drawString(this.font, stock + " §8· 经验 +" + o.xp(), x, y + 12, color, false);
    }

    /** 民族徽记（模型快照缺席时的降级显示）。 */
    private void drawEmblem(GuiGraphics g, int cx, int cy) {
        g.fill(cx - 14, cy - 10, cx + 14, cy + 26, 0x40_00_00_00);
        g.renderOutline(cx - 14, cy - 10, 28, 36, tint);
        for (int dy = -6; dy <= 6; dy++) {
            int w = 6 - Math.abs(dy);
            g.fill(cx - w, cy + 4 + dy, cx + w + 1, cy + 5 + dy, tint);
        }
    }

    private static String shortName(String id) {
        if (id == null || id.isEmpty()) return "?";
        int i = id.indexOf(':');
        String n = i >= 0 ? id.substring(i + 1) : id;
        return n.replace('_', ' ');
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        try {
            int x = left(), y = top();
            int listY = y + 20;
            if (mx >= x + 6 && mx <= x + PANEL_W - 6 && my >= listY) {
                int rowY = listY - scroll;
                for (Offer o : offers) {
                    if (my >= rowY && my < rowY + 22) {
                        if (o.outOfStock()) {
                            localNotice = "§c该货品已售罄";
                            localNoticeUntil = System.currentTimeMillis() + 2000;
                        } else {
                            boolean ok = VirtualTradeClient.buy(o.index());
                            if (ok) {
                                localNotice = "§a交易成功";
                                localNoticeUntil = System.currentTimeMillis() + 2000;
                            } else {
                                localNotice = "§c交易失败（银河币/物品不足？）";
                                localNoticeUntil = System.currentTimeMillis() + 2000;
                            }
                        }
                        return true;
                    }
                    rowY += 22;
                }
            }
        } catch (Throwable ignored) {}
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double dx, double dy) {
        scroll = Math.max(0, scroll - (int) dy * 24);
        return true;
    }

    @Override
    public void tick() {
        // 展示型界面：无 tick 逻辑（购买经动作包，服务端权威）
        super.tick();
    }
}

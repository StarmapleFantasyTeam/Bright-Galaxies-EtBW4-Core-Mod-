package sfmod.etbw4.core.client.jukebox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.network.JukeboxControlPayload;
import sfmod.etbw4.core.network.JukeboxPanelPayload;
import sfmod.etbw4.core.network.JukeboxTrack;

/**
 * 星体唱片机面板（14081）：曲目网格 + 播放控制。
 *
 * <p>既是单方块 GUI，也是飞船 Ctrl+Y 聚合面板（{@code shipPanel=true}）。角色手持唱片点击空槽
 * 放入、手持空手点击有歌槽取出；点击曲目行播放。顶部按钮控制播放/暂停、上一首/下一首、
 * 单曲循环 ↔ 自动续播。关闭面板不停止音乐（边驾驶边听）。</p>
 */
public final class StarJukeboxScreen extends Screen {

    private String sessionKey;
    private java.util.List<JukeboxTrack> tracks = java.util.List.of();
    private int current;
    private boolean playing;
    private boolean repeatOne;
    private boolean shipPanel;
    private String title;

    private int scroll = 0;
    private static final int ROW_H = 20;
    private int panelW, panelH, left, top;
    private int listTop, listH;
    private Button modeButton;

    public StarJukeboxScreen(JukeboxPanelPayload payload) {
        super(Component.literal("星体唱片机"));
        apply(payload);
    }

    /** 用服务端快照刷新（面板已打开时）。 */
    public void apply(JukeboxPanelPayload payload) {
        this.sessionKey = payload.sessionKey();
        this.tracks = payload.tracks();
        this.current = payload.current();
        this.playing = payload.playing();
        this.repeatOne = payload.repeatOne();
        this.shipPanel = payload.shipPanel();
        this.title = payload.title();
        if (modeButton != null) {
            modeButton.setMessage(Component.literal(repeatOne ? "模式:单曲循环" : "模式:自动续播"));
        }
    }

    public String sessionKey() {
        return sessionKey;
    }

    @Override
    protected void init() {
        panelW = Math.min(460, this.width - 20);
        panelH = Math.min(360, this.height - 20);
        left = (this.width - panelW) / 2;
        top = (this.height - panelH) / 2;
        listTop = top + 58;
        listH = panelH - 108;

        int btnY = top + 30;
        int bw = 62, bh = 20, gap = 4;
        int bx = left + 8;
        addRenderableWidget(Button.builder(Component.literal("⏵ 播放/暂停"), b ->
                send(playing ? JukeboxControlPayload.PAUSE : JukeboxControlPayload.PLAY, 0))
                .pos(bx, btnY).size(bw + 14, bh).build());
        bx += bw + 14 + gap;
        addRenderableWidget(Button.builder(Component.literal("⏮ 上一首"), b ->
                send(JukeboxControlPayload.PREV, 0)).pos(bx, btnY).size(bw, bh).build());
        bx += bw + gap;
        addRenderableWidget(Button.builder(Component.literal("⏭ 下一首"), b ->
                send(JukeboxControlPayload.NEXT, 0)).pos(bx, btnY).size(bw, bh).build());
        bx += bw + gap;
        modeButton = addRenderableWidget(Button.builder(
                Component.literal(repeatOne ? "模式:单曲循环" : "模式:自动续播"), b ->
                send(JukeboxControlPayload.TOGGLE_MODE, 0))
                .pos(bx, btnY).size(bw + 22, bh).build());
        bx += bw + 22 + gap;
        addRenderableWidget(Button.builder(Component.literal("关闭"), b ->
                send(JukeboxControlPayload.CLOSE, 0))
                .pos(bx, btnY).size(bw - 20, bh).build());
    }

    private void send(int action, int index) {
        if (sessionKey == null) return;
        PacketDistributor.sendToServer(new JukeboxControlPayload(sessionKey, action, index));
    }

    /** 点击曲目行：按手持物品与槽状态决定 插入 / 取出 / 播放。 */
    private void clickRow(int idx) {
        if (idx < 0 || idx >= tracks.size()) return;
        JukeboxTrack t = tracks.get(idx);
        ItemStack held = Minecraft.getInstance().player != null
                ? Minecraft.getInstance().player.getMainHandItem() : ItemStack.EMPTY;
        boolean slotHasSong = !t.soundId().isEmpty();
        boolean heldIsDisc = !held.isEmpty() && held.get(net.minecraft.core.component.DataComponents.JUKEBOX_PLAYABLE) != null;

        if (heldIsDisc && !slotHasSong) {
            send(JukeboxControlPayload.INSERT, idx);
        } else if (held.isEmpty() && slotHasSong) {
            send(JukeboxControlPayload.EXTRACT, idx);
        } else {
            send(JukeboxControlPayload.SELECT_PLAY, idx);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= left + 6 && mouseX <= left + panelW - 6
                && mouseY >= listTop && mouseY <= listTop + listH) {
            int row = (int) ((mouseY - listTop + scroll) / ROW_H);
            clickRow(row);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double deltaX, double deltaY) {
        int maxScroll = Math.max(0, tracks.size() * ROW_H - listH);
        scroll = net.minecraft.util.Mth.clamp(scroll - (int) (deltaY * ROW_H), 0, maxScroll);
        return true;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(0, 0, this.width, this.height, 0xC8_05_08_10);
        g.fill(left, top, left + panelW, top + panelH, 0xF0_0D_12_1E);
        g.renderOutline(left, top, panelW, panelH, 0xFF_4A_7F_B5);

        String shown = title != null && title.startsWith("gui.")
                ? (shipPanel ? "飞船唱片机 · 聚合面板" : "星体唱片机")
                : (title == null ? "星体唱片机" : title);
        int songCount = 0;
        for (JukeboxTrack t : tracks) if (!t.soundId().isEmpty()) songCount++;
        g.drawString(this.font, "§b" + shown + "  §7· 曲目 " + songCount + "/" + tracks.size()
                        + "  §7· " + (playing ? "§a播放中" : "§8暂停"),
                left + 8, top + 8, 0xFFFFFF, true);
        g.drawString(this.font, "§8手持唱片点空槽放入 · 空手点曲目取出/点有歌槽播放",
                left + 8, top + 46, 0xAAAAAA, false);

        g.enableScissor(left + 4, listTop, left + panelW - 4, listTop + listH);
        int y = listTop - scroll;
        for (int i = 0; i < tracks.size(); i++) {
            if (y + ROW_H < listTop) { y += ROW_H; continue; }
            if (y > listTop + listH) break;
            JukeboxTrack t = tracks.get(i);
            boolean selected = i == current;
            boolean hover = mouseX >= left + 6 && mouseX <= left + panelW - 6
                    && mouseY >= y && mouseY < y + ROW_H;
            int bg = selected ? 0x30_4A_7F_B5 : (hover ? 0x20_FFFFFF : 0x00_000000);
            if (bg != 0) g.fill(left + 6, y, left + panelW - 6, y + ROW_H - 1, bg);
            String line = String.format("%2d. ", i + 1);
            if (t.soundId().isEmpty()) {
                line += "§8— 空槽 —";
            } else {
                line += (selected ? "§a▶ " : "§f♪ ") + t.display();
            }
            g.drawString(this.font, line, left + 12, y + 4, 0xFFFFFF, false);
            y += ROW_H;
        }
        g.disableScissor();

        g.drawString(this.font, "§8模式: " + (repeatOne ? "单曲循环" : "自动续播")
                        + "  · Ctrl+Y 在飞船上随时呼出",
                left + 8, top + panelH - 18, 0x888888, false);
        super.render(g, mouseX, mouseY, partialTick);
    }
}

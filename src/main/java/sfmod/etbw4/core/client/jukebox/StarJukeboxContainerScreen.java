package sfmod.etbw4.core.client.jukebox;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.jukebox.StarJukeboxMenu;
import sfmod.etbw4.core.network.JukeboxControlPayload;
import sfmod.etbw4.core.network.JukeboxPanelPayload;

/**
 * 星体唱片机容器式界面（14083）：原版物品槽网格 + 播放控制条。
 *
 * <p>唱片槽由 {@link StarJukeboxMenu} 用 ItemStackHandler 暴露，玩家像操作普通容器一样
 * 拖入/取出唱片（仅已绑定歌曲的唱片可放入）。当前播放槽以金色描边高亮。
 * 点击有唱片的槽可直接选曲播放；关闭界面不停止音乐（边驾驶边听）。</p>
 */
public final class StarJukeboxContainerScreen extends AbstractContainerScreen<StarJukeboxMenu> {

    private static final int COLS = 9;
    private static final int SLOT = 18;

    private Button playButton;
    private Button modeButton;
    private JukeboxPanelPayload panel;

    public StarJukeboxContainerScreen(StarJukeboxMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = 114 + ((menu.discSlots() + COLS - 1) / COLS) * SLOT + 54;
        this.titleLabelY = 6;
        this.inventoryLabelY = 18 + ((menu.discSlots() + COLS - 1) / COLS) * SLOT + 2;
    }

    /** 面板状态快照到达时刷新（音频/曲目信息）。 */
    public void apply(JukeboxPanelPayload payload) {
        this.panel = payload;
        if (playButton != null) {
            playButton.setMessage(Component.literal(
                    menu.playing() ? "⏸ 暂停" : "⏵ 播放"));
        }
        if (modeButton != null) {
            modeButton.setMessage(Component.literal(
                    menu.repeatOne() ? "单曲循环" : "自动续播"));
        }
    }

    public String sessionKey() {
        return menu.sessionKey();
    }

    @Override
    protected void init() {
        super.init();
        // 控制条置于快捷栏下方（快捷栏相对顶 = 108 + rows*18）
        int controlY = topPos + 112 + ((menu.discSlots() + COLS - 1) / COLS) * SLOT;
        int bw = 62, bh = 18, gap = 5;
        int bx = leftPos + 8;
        playButton = addRenderableWidget(Button.builder(
                Component.literal(menu.playing() ? "⏸ 暂停" : "⏵ 播放"),
                b -> send(JukeboxControlPayload.PLAY)).pos(bx, controlY).size(bw, bh).build());
        bx += bw + gap;
        addRenderableWidget(Button.builder(Component.literal("⏮ 上一首"),
                b -> send(JukeboxControlPayload.PREV)).pos(bx, controlY).size(bw, bh).build());
        bx += bw + gap;
        addRenderableWidget(Button.builder(Component.literal("⏭ 下一首"),
                b -> send(JukeboxControlPayload.NEXT)).pos(bx, controlY).size(bw, bh).build());
        bx += bw + gap;
        modeButton = addRenderableWidget(Button.builder(
                Component.literal(menu.repeatOne() ? "单曲循环" : "自动续播"),
                b -> send(JukeboxControlPayload.TOGGLE_MODE)).pos(bx, controlY).size(bw, bh).build());
    }

    private void send(int action) {
        PacketDistributor.sendToServer(new JukeboxControlPayload(menu.sessionKey(), action, 0));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    /** 点击唱片槽：空手点有唱片的槽选曲播放（不取出），其余交由原版容器逻辑。 */
    @Override
    protected void slotClicked(Slot slot, int slotId, int mouseButton, ClickType type) {
        if (slotId >= 0 && slotId < menu.discSlots()
                && type == ClickType.PICKUP && mouseButton == 0
                && menu.getCarried().isEmpty()
                && slot != null && !slot.getItem().isEmpty()) {
            send(JukeboxControlPayload.SELECT_PLAY, slotId);
            return;
        }
        super.slotClicked(slot, slotId, mouseButton, type);
    }

    private void send(int action, int index) {
        PacketDistributor.sendToServer(new JukeboxControlPayload(menu.sessionKey(), action, index));
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        // 深色底板 + 蓝色边框（与本模组其它面板风格一致）
        g.fill(x - 4, y - 4, x + imageWidth + 4, y + imageHeight + 4, 0xF0_0D_12_1E);
        g.renderOutline(x - 4, y - 4, imageWidth + 8, imageHeight + 8, 0xFF_4A_7F_B5);
        // 唱片槽区底色（与 Menu 槽位一致：起点相对 y=18，9 列）
        int gridH = ((menu.discSlots() + COLS - 1) / COLS) * SLOT;
        g.fill(x + 6, y + 16, x + 6 + COLS * SLOT, y + 18 + gridH, 0x30_00_00_00);
        // 背包区底色（起点相对 y=18+gridH+14）
        int invTop = 18 + gridH + 14;
        g.fill(x + 6, y + invTop - 4, x + 6 + COLS * SLOT, y + invTop + 4 * SLOT + 2, 0x20_00_00_00);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        super.render(g, mouseX, mouseY, partialTick);

        // 每帧同步按钮标签（DataSlot 由服务端推送，可能晚于 apply）
        if (playButton != null) {
            playButton.setMessage(Component.literal(menu.playing() ? "⏸ 暂停" : "⏵ 播放"));
        }
        if (modeButton != null) {
            modeButton.setMessage(Component.literal(menu.repeatOne() ? "单曲循环" : "自动续播"));
        }

        // 当前播放槽金色描边
        int cur = menu.current();
        if (cur >= 0 && cur < menu.discSlots()) {
            int sx = leftPos + 8 + (cur % COLS) * SLOT;
            int sy = topPos + 18 + (cur / COLS) * SLOT;
            g.renderOutline(sx, sy, SLOT, SLOT, 0xFF_FFD24A);
        }

        // 标题与状态行
        String state = menu.playing() ? "§a播放中" : "§8暂停";
        String mode = menu.repeatOne() ? "单曲循环" : "自动续播";
        g.drawString(this.font, "§b星体唱片机  §7· " + state + "  §7· " + mode,
                leftPos + 8, topPos + 6, 0xFFFFFF, false);
        String hint = menu.shipPanel()
                ? "§8飞船聚合面板 · 多台唱片机槽位累加 · Ctrl+Y 随时呼出"
                : "§8可拖入唱片（仅已绑定曲目） · 空手点击唱片槽选曲";
        g.drawString(this.font, hint, leftPos + 8, topPos + imageHeight - 12, 0x888888, false);

        this.renderTooltip(g, mouseX, mouseY);
    }
}

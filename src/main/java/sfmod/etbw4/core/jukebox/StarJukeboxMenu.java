package sfmod.etbw4.core.jukebox;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import sfmod.etbw4.core.registry.ModMenuTypes;

import java.util.List;

/**
 * 星体唱片机容器菜单（14083）：容器式物品栏界面替代原文本列表。
 *
 * <p>唱片槽用 {@link SlotItemHandler} + {@link JukeboxAggregateHandler} 渲染为原版物品格：
 * 玩家可直接拖入/取出唱片，槽位仅接受已绑定歌曲的唱片（见 BE handler.isItemValid）。
 * 飞船聚合面板把多台唱片机的槽扁平化后一并展示。</p>
 *
 * <p>播放控制（播放/暂停/上一首/下一首/模式）继续走既有 JukeboxControlPayload；
 * 播放状态由 {@link #currentSlot}/{@link #stateSlot} 同步到客户端，供高亮显示。</p>
 */
public class StarJukeboxMenu extends AbstractContainerMenu {

    private static final int COLS = 9;

    private final DataSlot currentSlot;
    private final DataSlot stateSlot;

    private final int discSlots;
    private final boolean shipPanel;
    private final String sessionKey;

    /** 客户端：由 MenuType factory 从网络 buf 构造（槽内容由同步包填充）。 */
    public StarJukeboxMenu(int id, Inventory inv, RegistryFriendlyByteBuf buf) {
        this(id, inv, snapshot(buf.readVarInt()), buf.readUtf(),
                buf.readVarInt(), buf.readVarInt(), buf.readBoolean());
    }

    /** 服务端：由 MenuProvider 构造，注入真实聚合 handler 与当前会话状态。 */
    public StarJukeboxMenu(int id, Inventory inv, JukeboxAggregateHandler discs,
                           String sessionKey, int current, int flags, boolean shipPanel) {
        this(id, inv, discs, sessionKey, current, flags, shipPanel, true);
    }

    private StarJukeboxMenu(int id, Inventory inv, JukeboxAggregateHandler discs,
                            String sessionKey, int current, int flags, boolean shipPanel,
                            boolean unused) {
        super(ModMenuTypes.STAR_JUKEBOX.get(), id);
        this.discSlots = discs.getSlots();
        this.shipPanel = shipPanel;
        this.sessionKey = sessionKey;

        for (int i = 0; i < discs.getSlots(); i++) {
            int x = 8 + (i % COLS) * 18;
            int y = 18 + (i / COLS) * 18;
            this.addSlot(new SlotItemHandler(discs, i, x, y));
        }
        int invTop = 18 + ((discs.getSlots() + COLS - 1) / COLS) * 18 + 14;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 9; c++) {
                this.addSlot(new Slot(inv, 9 + r * 9 + c, 8 + c * 18, invTop + r * 18));
            }
        }
        int barTop = invTop + 3 * 18 + 4;
        for (int c = 0; c < 9; c++) {
            this.addSlot(new Slot(inv, c, 8 + c * 18, barTop));
        }

        DataSlot cur = DataSlot.standalone();
        DataSlot st = DataSlot.standalone();
        cur.set(current);
        st.set(flags);
        this.currentSlot = this.addDataSlot(cur);
        this.stateSlot = this.addDataSlot(st);
    }

    private static JukeboxAggregateHandler snapshot(int slots) {
        ItemStackHandler dummy = new ItemStackHandler(Math.max(0, slots));
        return new JukeboxAggregateHandler(List.of(dummy));
    }

    /** 供 openMenu 的 extraData 写入：会话键 / 槽数 / 当前曲目 / 状态位 / 飞船面板标记。 */
    public static void writeSnapshot(RegistryFriendlyByteBuf buf, String sessionKey, int slots,
                                     int current, int flags, boolean shipPanel) {
        buf.writeVarInt(slots);
        buf.writeUtf(sessionKey);
        buf.writeVarInt(current);
        buf.writeVarInt(flags);
        buf.writeBoolean(shipPanel);
    }

    public int discSlots() { return discSlots; }
    public boolean shipPanel() { return shipPanel; }
    public String sessionKey() { return sessionKey; }
    public int current() { return currentSlot.get(); }
    public boolean playing() { return (stateSlot.get() & 1) != 0; }
    public boolean repeatOne() { return (stateSlot.get() & 2) != 0; }

    public void syncState(int current, int flags) {
        currentSlot.set(current);
        stateSlot.set(flags);
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) return result;

        ItemStack stack = slot.getItem();
        result = stack.copy();
        if (index < this.discSlots) {
            // 唱片槽 → 玩家背包
            if (!this.moveItemStackTo(stack, this.discSlots, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else {
            // 玩家背包 → 唱片槽（仅有效唱片，由 SlotItemHandler.mayPlace 判定）
            if (!this.moveItemStackTo(stack, 0, this.discSlots, false)) {
                return ItemStack.EMPTY;
            }
        }
        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return result;
    }
}

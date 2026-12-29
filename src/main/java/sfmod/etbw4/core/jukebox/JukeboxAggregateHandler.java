package sfmod.etbw4.core.jukebox;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 星体唱片机聚合物品视图（14083）：把 1~N 台唱片机的唱片槽扁平化为一个连续 IItemHandler，
 * 供 {@code StarJukeboxMenu} 用原版 Slot 渲染（容器式物品栏界面）。
 *
 * <p>每条扁平槽位记录其归属的底层 handler 与该 handler 内的局部槽号，读写直接透传。
 * 槽位合法性由底层 {@link StarJukeboxBlockEntity} 的 handler.isItemValid 决定
 * （仅接受已绑定歌曲的唱片），故这里无需重复校验。</p>
 */
public final class JukeboxAggregateHandler implements IItemHandlerModifiable {

    /** 一台唱片机的槽映射：底层 handler + 局部槽号。 */
    private record Binding(IItemHandler handler, int localSlot) { }

    private final List<Binding> bindings;

    public JukeboxAggregateHandler(List<? extends IItemHandler> handlers) {
        List<Binding> list = new ArrayList<>();
        for (IItemHandler h : handlers) {
            for (int i = 0; i < h.getSlots(); i++) {
                list.add(new Binding(h, i));
            }
        }
        this.bindings = Collections.unmodifiableList(list);
    }

    @Override
    public int getSlots() {
        return bindings.size();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        if (slot < 0 || slot >= bindings.size()) return ItemStack.EMPTY;
        Binding b = bindings.get(slot);
        return b.handler().getStackInSlot(b.localSlot());
    }

    /**
     * 客户端收到 container_set_content 同步包时，原版 SlotItemHandler.set 会强转本 handler
     * 为 IItemHandlerModifiable 并回调本方法写回槽位；必须透传到底层 ItemStackHandler，
     * 否则 14083 会因只实现 IItemHandler 而在客户端崩溃（ClassCastException）。
     */
    @Override
    public void setStackInSlot(int slot, ItemStack stack) {
        if (slot < 0 || slot >= bindings.size()) return;
        Binding b = bindings.get(slot);
        if (b.handler() instanceof IItemHandlerModifiable modifiable) {
            modifiable.setStackInSlot(b.localSlot(), stack);
        }
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (slot < 0 || slot >= bindings.size()) return stack;
        Binding b = bindings.get(slot);
        return b.handler().insertItem(b.localSlot(), stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (slot < 0 || slot >= bindings.size()) return ItemStack.EMPTY;
        Binding b = bindings.get(slot);
        return b.handler().extractItem(b.localSlot(), amount, simulate);
    }

    @Override
    public int getSlotLimit(int slot) {
        return 1;
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        if (slot < 0 || slot >= bindings.size()) return false;
        Binding b = bindings.get(slot);
        return b.handler().isItemValid(b.localSlot(), stack);
    }

    /** 由扁平槽位号取回其所属唱片机方块实体（供点击播放定位）。当前仅菜单渲染用，保留扩展点。 */
    public List<Binding> bindings() {
        return bindings;
    }
}

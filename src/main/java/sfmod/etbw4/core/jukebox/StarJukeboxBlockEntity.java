package sfmod.etbw4.core.jukebox;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.registry.ModBlockEntities;

/**
 * 星体唱片机方块实体：持有若干唱片槽（按等级 18/36/72），NBT 持久化。
 *
 * <p>播放状态（当前曲目 / 播放 / 模式）由服务端 {@link JukeboxServerManager} 的会话托管，
 * 不在方块实体里——这样飞船面板可把多台唱片机的槽聚合成一个播放列表而不重复状态。</p>
 */
public class StarJukeboxBlockEntity extends BlockEntity {

    /** 槽位数由方块等级决定，注册时用不同 factory 构造本类实例。 */
    private final ItemStackHandler discs;

    public StarJukeboxBlockEntity(BlockPos pos, BlockState state, int slots) {
        super(ModBlockEntities.STAR_JUKEBOX.get(), pos, state);
        this.discs = new ItemStackHandler(slots) {
            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
                JukeboxServerManager.onDiscsChanged(StarJukeboxBlockEntity.this);
            }

            /**
             * 14083：槽位只接受「已绑定歌曲的唱片」——必须能被解析出 JukeboxSong。
             * 无曲源的假唱片（仅外观像唱片、未绑定曲目）无法放入。
             */
            @Override
            public boolean isItemValid(int slot, net.minecraft.world.item.ItemStack stack) {
                if (stack.isEmpty()) return false;
                net.minecraft.world.level.Level lv = getLevel();
                if (lv == null) {
                    return stack.get(net.minecraft.core.component.DataComponents.JUKEBOX_PLAYABLE) != null;
                }
                return net.minecraft.world.item.JukeboxSong.fromStack(lv.registryAccess(), stack).isPresent();
            }
        };
    }

    public ItemStackHandler getDiscs() {
        return discs;
    }

    public int slotCount() {
        return discs.getSlots();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Discs", discs.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Discs")) {
            discs.deserializeNBT(registries, tag.getCompound("Discs"));
        }
    }
}

package sfmod.etbw4.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.item.StarBatteryItem;
import sfmod.etbw4.core.registry.ModBlockEntities;

/**
 * 储能舱方块实体（§2.1 / §2.2 / 能量系统；demo19.1 绑定电池 UI）。
 * 飞船能量账本所在：内部放置星能电池（4 槽），每 10 tick 从电池抽取 5% 充入账本。
 * <b>能量不存在任何自然恢复</b>（demo19.1 明确修复口径：账本只增/减于
 * 电池抽取与跃迁消耗，绝无被动回充）——只能用电池充能。
 */
public class EnergyStorageBlockEntity extends BlockEntity
        implements net.minecraft.world.MenuProvider {
    public static final float MAX_ENERGY = 100f;
    public static final int BATTERY_SLOTS = 4;

    private final ItemStackHandler batteries = new ItemStackHandler(BATTERY_SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private float energy = 0f;
    private int chargeTick = 0;

    public EnergyStorageBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ENERGY_STORAGE.get(), pos, state);
    }

    public ItemStackHandler getBatteries() {
        return batteries;
    }

    public float getEnergy() {
        return energy;
    }

    public float getEnergyPct() {
        return net.minecraft.util.Mth.clamp(energy / MAX_ENERGY, 0f, 1f);
    }

    public void setEnergy(float e) {
        this.energy = net.minecraft.util.Mth.clamp(e, 0f, MAX_ENERGY);
        setChanged();
    }

    public void addEnergy(float e) {
        setEnergy(this.energy + e);
    }

    public void removeEnergy(float e) {
        setEnergy(this.energy - e);
    }

    /** 储能舱电池 UI（demo19.1：右击储能舱打开，可放入/取出电池）。 */
    @Override
    public net.minecraft.network.chat.Component getDisplayName() {
        return net.minecraft.network.chat.Component.translatable("gui.etbw4_core.energy_storage.title");
    }

    @Nullable
    @Override
    public net.minecraft.world.inventory.AbstractContainerMenu createMenu(int id,
            net.minecraft.world.entity.player.Inventory inventory, net.minecraft.world.entity.player.Player player) {
        return new sfmod.etbw4.core.terminal.EnergyStorageMenu(id, inventory, this);
    }

    public static void serverTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state,
                                  EnergyStorageBlockEntity be) {
        be.tick();
    }

    /** §能量系统：每 10 tick，从任意星能电池抽取能量充入飞船账本 5%。 */
    private void tick() {
        chargeTick++;
        if (chargeTick % 10 != 0) return;
        for (int i = 0; i < batteries.getSlots(); i++) {
            ItemStack stack = batteries.getStackInSlot(i);
            if (stack.getItem() instanceof StarBatteryItem) {
                float toFill = MAX_ENERGY * 0.05f;
                if (energy >= MAX_ENERGY) break;
                float avail = MAX_ENERGY - energy;
                float drain = StarBatteryItem.drain(stack, Math.min(toFill, avail));
                if (drain > 0) addEnergy(drain);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putFloat("Energy", energy);
        tag.put("Batteries", batteries.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        energy = tag.getFloat("Energy");
        if (tag.contains("Batteries")) {
            batteries.deserializeNBT(registries, tag.getCompound("Batteries"));
        }
    }
}

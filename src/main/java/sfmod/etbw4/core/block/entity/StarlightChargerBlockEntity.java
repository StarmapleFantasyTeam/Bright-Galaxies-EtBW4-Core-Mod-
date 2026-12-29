package sfmod.etbw4.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import sfmod.etbw4.core.block.StarlightChargerBlock;
import sfmod.etbw4.core.item.StarBatteryItem;
import sfmod.etbw4.core.registry.ModBlockEntities;

/**
 * 星光充能台方块实体（demo19.1）：单电池槽 + 分档夜间充能。
 *
 * <p>夜晚判定 = 当前星球真正的夜晚：露天（canSeeSky）且天光变暗
 * （{@code getSkyDarken() >= 4}，按维度天球计算，而非原版 24000 tick 固定分段）。
 * 创造级充能台无视夜晚、任何时段瞬间充满（每 tick 充至满容量）。</p>
 */
public class StarlightChargerBlockEntity extends BlockEntity {

    private ItemStack battery = ItemStack.EMPTY;
    private int tickCounter = 0;

    public StarlightChargerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.STARLIGHT_CHARGER.get(), pos, state);
    }

    public ItemStack battery() {
        return battery;
    }

    public void setBattery(ItemStack stack) {
        this.battery = stack;
        setChanged();
    }

    public ItemStack takeBattery() {
        ItemStack out = battery;
        battery = ItemStack.EMPTY;
        setChanged();
        return out;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, StarlightChargerBlockEntity be) {
        be.tick(level, pos, state);
    }

    private void tick(Level level, BlockPos pos, BlockState state) {
        if (battery.isEmpty() || !(battery.getItem() instanceof StarBatteryItem)) return;

        StarlightChargerBlock.Tier tier = StarlightChargerBlock.Tier.byBlock(state);
        float charge = battery.getItem() instanceof StarBatteryItem
                ? StarBatteryItem.getCharge(battery) : 0f;
        if (charge >= StarBatteryItem.MAX_CHARGE) return;

        // 夜晚判定：当前星球真正的夜晚（露天 + 天光变暗）
        if (!tier.ignoresNight) {
            if (!level.canSeeSky(pos.above()) || level.getSkyDarken() < 4) return;
        }

        float amount;
        if (tier.ignoresNight) {
            amount = StarBatteryItem.MAX_CHARGE - charge; // 创造级：瞬间充满
        } else {
            tickCounter++;
            if (tickCounter % tier.intervalTicks != 0) return;
            amount = tier.chargePerCycle;
        }
        StarBatteryItem.charge(battery, amount);
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!battery.isEmpty()) {
            net.minecraft.world.item.component.CustomData cd =
                    battery.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
            tag.put("Battery", battery.save(registries));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        battery = tag.contains("Battery") ? ItemStack.parse(registries, tag.getCompound("Battery")).orElse(ItemStack.EMPTY)
                : ItemStack.EMPTY;
    }
}

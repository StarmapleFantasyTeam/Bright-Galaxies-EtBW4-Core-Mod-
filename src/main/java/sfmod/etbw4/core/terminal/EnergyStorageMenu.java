package sfmod.etbw4.core.terminal;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;
import sfmod.etbw4.core.block.entity.EnergyStorageBlockEntity;
import sfmod.etbw4.core.item.StarBatteryItem;
import sfmod.etbw4.core.registry.ModMenuTypes;

/**
 * 储能舱电池菜单（demo19.1）：4 个电池槽（仅星能电池可放入）+ 玩家背包。
 * 飞船能量账本经 DataSlot 同步到客户端（UI 显示能量条）。
 * 打开方式：右击储能舱方块。
 */
public class EnergyStorageMenu extends AbstractContainerMenu {

    private final EnergyStorageBlockEntity storage;
    private int syncedEnergy;

    /** 服务端：由 BlockEntity createMenu 调用。 */
    public EnergyStorageMenu(int id, Inventory playerInv, EnergyStorageBlockEntity storage) {
        super(ModMenuTypes.ENERGY_STORAGE.get(), id);
        this.storage = storage;

        // 电池槽 ×4（仅星能电池可放入）
        for (int i = 0; i < EnergyStorageBlockEntity.BATTERY_SLOTS; i++) {
            int x = 53 + i * 18;
            this.addSlot(new SlotItemHandler(storage.getBatteries(), i, x, 26) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.getItem() instanceof StarBatteryItem;
                }
            });
        }

        // 玩家背包 3×9 + 快捷栏
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 9; c++) {
                this.addSlot(new Slot(playerInv, 9 + r * 9 + c, 8 + c * 18, 70 + r * 18));
            }
        }
        for (int c = 0; c < 9; c++) {
            this.addSlot(new Slot(playerInv, c, 8 + c * 18, 128));
        }

        // 能量账本（原始值）同步到客户端
        this.addDataSlot(new net.minecraft.world.inventory.DataSlot() {
            @Override
            public int get() {
                return playerInv.player.level().isClientSide
                        ? syncedEnergy
                        : Math.round(storage.getEnergy());
            }

            @Override
            public void set(int value) {
                syncedEnergy = value;
            }
        });
    }

    /** 客户端：经网络 buf 构造（写入的是储能舱坐标）。 */
    public static EnergyStorageMenu networkCreate(int id, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        BlockPos pos = buf.readBlockPos();
        Player player = playerInv.player;
        if (player == null || player.level() == null) return null;
        BlockEntity be = player.level().getBlockEntity(pos);
        if (!(be instanceof EnergyStorageBlockEntity storage)) return null;
        return new EnergyStorageMenu(id, playerInv, storage);
    }

    /** 客户端能量账本原始值（Screen 绘制用）。 */
    public float energyValue() {
        return syncedEnergy;
    }

    /** 飞船能量账本上限（Screen 显示用）。 */
    public static float maxEnergy() {
        return EnergyStorageBlockEntity.MAX_ENERGY;
    }

    public EnergyStorageBlockEntity storage() {
        return storage;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        int batterySlots = EnergyStorageBlockEntity.BATTERY_SLOTS;
        if (index < batterySlots) {
            // 电池槽 → 背包
            if (!this.moveItemStackTo(stack, batterySlots, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else {
            // 背包 → 电池槽（仅星能电池）
            if (!(stack.getItem() instanceof StarBatteryItem)
                    || !this.moveItemStackTo(stack, 0, batterySlots, false)) {
                return ItemStack.EMPTY;
            }
        }
        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return storage.getBlockPos().distToCenterSqr(player.position()) <= 64.0;
    }
}

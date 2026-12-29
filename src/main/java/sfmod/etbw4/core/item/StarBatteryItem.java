package sfmod.etbw4.core.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * 星能电池（§能量系统；demo19.1 容量 1000）：不可堆叠；可被星光充能台在
 * <b>当前星球真正的夜晚</b>充能（各档位速率不同；创造级充能台无视夜晚瞬间充满）；
 * 手持右击飞船单次填充 25% 能量（按实际填充量扣减返还余量）。
 * 能量存于 {@link DataComponents#CUSTOM_DATA}（键 "Energy"，0..1000）。
 */
public class StarBatteryItem extends Item {

    public static final float MAX_CHARGE = 1000f;

    public StarBatteryItem(Properties properties) {
        super(properties);
    }

    public static float getCharge(ItemStack stack) {
        CompoundTag tag = customData(stack);
        return tag.contains("Energy") ? tag.getFloat("Energy") : 0f;
    }

    public static void setCharge(ItemStack stack, float charge) {
        CompoundTag tag = customData(stack);
        tag.putFloat("Energy", Math.max(0f, Math.min(MAX_CHARGE, charge)));
        stack.set(DataComponents.CUSTOM_DATA, net.minecraft.world.item.component.CustomData.of(tag));
    }

    /**
     * 从电池抽取能量，按<b>实际抽取量</b>扣减（返还余量），返回实际抽取量。
     */
    public static float drain(ItemStack stack, float amount) {
        float have = getCharge(stack);
        float taken = Math.min(have, Math.max(0f, amount));
        if (taken > 0f) setCharge(stack, have - taken);
        return taken;
    }

    /**
     * 向电池充入能量（星光充能台），返回<b>实际充入量</b>（受容量钳制）。
     */
    public static float charge(ItemStack stack, float amount) {
        float have = getCharge(stack);
        float added = Math.min(MAX_CHARGE - have, Math.max(0f, amount));
        if (added > 0f) setCharge(stack, have + added);
        return added;
    }

    private static CompoundTag customData(ItemStack stack) {
        net.minecraft.world.item.component.CustomData cd = stack.get(DataComponents.CUSTOM_DATA);
        return cd == null ? new CompoundTag() : cd.copyTag();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.etbw4_core.battery.energy",
                String.format("%.0f", getCharge(stack))));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}

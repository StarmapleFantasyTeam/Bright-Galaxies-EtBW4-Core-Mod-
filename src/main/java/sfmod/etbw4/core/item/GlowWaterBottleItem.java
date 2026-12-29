package sfmod.etbw4.core.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 荧光水瓶（萨莱娅 · 萤火花海，V2.5 §4.2）：饮用后获得
 * 夜视 30s + 速度 10s + 生命恢复II 10s，饮用完返还空玻璃瓶。
 *
 * <p>取水方式：玻璃瓶右键荧光水源 → 消耗源方块，得到本物品（见 ServerEvents）。</p>
 */
public class GlowWaterBottleItem extends Item {

    public GlowWaterBottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public net.minecraft.world.item.UseAnim getUseAnimation(ItemStack stack) {
        return net.minecraft.world.item.UseAnim.DRINK;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32; // 约 1.6 秒饮用
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide) {
            entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 0));      // 30s
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 0));    // 10s
            entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1));      // 恢复II 10s
        }
        ItemStack result = super.finishUsingItem(stack, level, entity);
        // 饮用返还空瓶
        if (result.isEmpty()) {
            return new ItemStack(net.minecraft.world.item.Items.GLASS_BOTTLE);
        }
        return result;
    }
}

package sfmod.etbw4.core.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 荧光鱼（萨莱娅 · 萤火花海荧光水湖特有）：
 * 群游小型鱼，全身青绿荧光；<b>只能用钓竿在荧光水中钓到，普通水源不掉</b>
 * （钓鱼掉落走 {@code etbw4_core:in_glow_water} 条件，见 fishing/fish 覆盖表）。
 * 可用荧光水桶捕装搬运。
 */
public class GlowFishEntity extends AbstractSchoolingFish {

    public GlowFishEntity(EntityType<? extends AbstractSchoolingFish> type, Level level) {
        super(type, level);
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.GLOW_FISH_BUCKET.get());
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.COD_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.COD_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.COD_DEATH;
    }
}

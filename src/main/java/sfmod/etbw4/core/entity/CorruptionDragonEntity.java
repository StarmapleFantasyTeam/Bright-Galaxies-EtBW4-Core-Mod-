package sfmod.etbw4.core.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * 腐化飞龙（V5.2 §BOSS）：毒蚀星 Brotia 的腐蚀炼狱空中霸主。
 *
 * <ul>
 *   <li>血量 <b>2060</b>（V4.0 数值不变），二阶段阈值 <b>&lt;1000</b>；</li>
 *   <li>飞行怪物（复用原版幻翼的飞行与俯冲 AI 骨架）；</li>
 *   <li>攻击附带剧毒 II；二阶段：毒雾脉冲（12 格内玩家剧毒 II）；</li>
 *   <li><b>不注册自然生成</b>，由刷怪蛋手动召唤测试。</li>
 * </ul>
 *
 * <p>当前复用原版幻翼模型作占位，专属模型/动画（腐化飞龙演出）待模型阶段替换。</p>
 */
public class CorruptionDragonEntity extends Phantom {

    private static final float MAX_HEALTH = 2060f;
    private static final float PHASE_TWO_THRESHOLD = 1000f;
    /** 二阶段毒雾脉冲半径。 */
    private static final double POISON_PULSE_RADIUS = 12.0d;

    private boolean phaseTwo;

    public CorruptionDragonEntity(EntityType<? extends Phantom> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, 0.30d)
                .add(Attributes.FLYING_SPEED, 0.15d)
                .add(Attributes.ATTACK_DAMAGE, 10.0d)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9d)
                .add(Attributes.FOLLOW_RANGE, 64.0d);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1)); // 剧毒 II · 5s
        }
        return hit;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide) return;

        if (!phaseTwo && isAlive() && getHealth() < PHASE_TWO_THRESHOLD) {
            enterPhaseTwo();
        }
        if (phaseTwo && isAlive() && tickCount % 100 == 0) {
            poisonPulse();
        }
    }

    private void enterPhaseTwo() {
        phaseTwo = true;
        playSound(SoundEvents.PHANTOM_BITE, 3.0f, 0.6f);
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.getServer().getPlayerList().broadcastSystemMessage(
                    Component.translatable("msg.etbw4_core.phase.corruption_dragon"), false);
        }
    }

    private void poisonPulse() {
        if (!(level() instanceof ServerLevel serverLevel)) return;
        serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE,
                getX(), getY(), getZ(), 60, 2.5d, 1.2d, 2.5d, 0.02d);
        for (Player player : level().getEntitiesOfClass(Player.class,
                getBoundingBox().inflate(POISON_PULSE_RADIUS))) {
            if (!player.isCreative() && !player.isSpectator()) {
                player.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1));
            }
        }
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false; // BOSS 不因远离而消失
    }
}

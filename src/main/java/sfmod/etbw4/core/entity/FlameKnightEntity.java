package sfmod.etbw4.core.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

/**
 * 烈焰骑士（V5.2 §BOSS）：灼焰星 Kausia 的导航中枢守门人。
 *
 * <ul>
 *   <li>血量 <b>1760</b>（V4.0 数值不变），二阶段阈值 <b>&lt;800</b>；</li>
 *   <li>二阶段：移动速度提升、攻击力 +4、周身持续火焰粒子；</li>
 *   <li>攻击附带点燃 4 秒；自身火焰免疫；</li>
 *   <li><b>不注册自然生成</b>（V5.2 流程解耦），由刷怪蛋手动召唤测试。</li>
 * </ul>
 *
 * <p>当前复用原版僵尸的 humanoid 模型与 AI 骨架作为占位（isSunBurnTick 关闭防止日光燃烧），
 * 专属模型/动画/技能（导航中枢守门人演出）待模型阶段替换。</p>
 */
public class FlameKnightEntity extends Zombie {

    private static final float MAX_HEALTH = 1760f;
    private static final float PHASE_TWO_THRESHOLD = 800f;

    private boolean phaseTwo;

    public FlameKnightEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, 0.25d)
                .add(Attributes.ATTACK_DAMAGE, 12.0d)
                .add(Attributes.ARMOR, 8.0d)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0d)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8d)
                .add(Attributes.FOLLOW_RANGE, 48.0d);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals(); // 复用近战 + 仇恨 AI 骨架
    }

    /** 占位模型复用僵尸：关闭"日光燃烧"，避免在霜原星白天自燃。 */
    @Override
    public boolean isSunBurnTick() {
        return false;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            target.igniteForSeconds(4f); // 烈焰骑士：攻击点燃（1.21.1 setSecondsOnFire → igniteForSeconds）
        }
        return hit;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        if (!phaseTwo && isAlive() && getHealth() < PHASE_TWO_THRESHOLD) {
            enterPhaseTwo();
        }
        if (phaseTwo && isAlive() && tickCount % 40 == 0) {
            if (level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.FLAME,
                        getX(), getY() + 1.2d, getZ(), 10, 0.6d, 0.8d, 0.6d, 0.01d);
            }
        }
    }

    private void enterPhaseTwo() {
        phaseTwo = true;
        var speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.setBaseValue(0.35d);
        var damage = getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null) damage.setBaseValue(damage.getBaseValue() + 4.0d);

        playSound(SoundEvents.BLAZE_SHOOT, 2.0f, 0.7f);
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.FLAME,
                    getX(), getY() + 1.0d, getZ(), 80, 1.2d, 1.2d, 1.2d, 0.08d);
            serverLevel.getServer().getPlayerList().broadcastSystemMessage(
                    Component.translatable("msg.etbw4_core.phase.flame_knight"), false);
        }
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false; // BOSS 不因远离而消失
    }
}

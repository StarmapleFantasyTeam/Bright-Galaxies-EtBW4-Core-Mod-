package sfmod.etbw4.core.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * 小行星骷髅（V6.4 §6.4 · 谷神星必战小型 BOSS）：
 *
 * <ul>
 *   <li>血量 <b>830</b>，定位小型必战，无二阶段（沿用 V4.0 数值）；</li>
 *   <li>移动速度约 0.6× 玩家；无基础护甲抗性（高爆发可快速压血）；</li>
 *   <li>占位复用原版僵尸的 humanoid 模型与近战 AI 骨架（专属模型/动画待模型阶段替换）；</li>
 *   <li>框架级技能 <b>陨石袭击</b>：周期性朝目标落点投放陨石撞击（小范围爆炸 +
 *       流星粒子预警），演示技能钩子；</li>
 *   <li>完整技能组（1. 陨石袭击 TNT 级爆炸 / 2. 潮汐之力地形塌陷 /
 *       3. 小行星能量回血 + 星体之箭反制 / 固定掉落池）按设计文档列为 T9/T10 待定项，
 *       待后续轮次补全；</li>
 *   <li><b>不注册自然生成</b>，由刷怪蛋手动召唤测试（与烈焰骑士/腐化飞龙一致）。</li>
 * </ul>
 */
public class AsteroidSkullEntity extends Zombie {

    private static final float MAX_HEALTH = 830f;
    /** 陨石袭击周期（ticks）。 */
    private static final int METEOR_PERIOD = 150;

    private ServerBossEvent bossEvent;
    private int meteorTimer = METEOR_PERIOD;

    public AsteroidSkullEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, 0.18d)   // 约 0.6× 玩家移速（占位）
                .add(Attributes.ATTACK_DAMAGE, 10.0d)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5d)
                .add(Attributes.FOLLOW_RANGE, 48.0d);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals(); // 复用近战 + 仇恨 AI 骨架
    }

    @Override
    public boolean isSunBurnTick() {
        return false; // 谷神星真空无日光燃烧
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false; // BOSS 不因远离而消失
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            living.knockback(0.6d, getX() - living.getX(), getZ() - living.getZ());
        }
        return hit;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        // ---- Boss 血条管理 ----
        if (bossEvent == null) {
            bossEvent = new ServerBossEvent(
                    Component.translatable("entity.etbw4_core.asteroid_skull.name"),
                    ServerBossEvent.BossBarColor.WHITE, ServerBossEvent.BossBarOverlay.PROGRESS);
            bossEvent.setDarkenScreen(false);
        }
        bossEvent.setProgress(getHealth() / getMaxHealth());
        if (isAlive()) {
            for (ServerPlayer p : level().getServer().getPlayerList().getPlayers()) {
                double dx = p.getX() - getX(), dy = p.getY() - getY(), dz = p.getZ() - getZ();
                if (dx * dx + dy * dy + dz * dz <= 96.0 * 96.0) {
                    bossEvent.addPlayer(p);
                } else {
                    bossEvent.removePlayer(p);
                }
            }
        }

        // ---- 框架级技能：陨石袭击（朝目标落点投放陨石撞击）----
        if (isAlive() && --meteorTimer <= 0) {
            meteorTimer = METEOR_PERIOD;
            LivingEntity target = getTarget();
            if (target != null && target.isAlive()) {
                double x = target.getX(), z = target.getZ();
                double y = target.getY() + 1.0d;
                // 流星粒子预警（从高空坠落）
                if (level() instanceof ServerLevel sl) {
                    for (int i = 0; i < 18; i++) {
                        double t = i / 18.0d;
                        sl.sendParticles(ParticleTypes.LAVA, x, y + (1.0d - t) * 24.0d, z,
                                1, 0.1d, 0.1d, 0.1d, 0.02d);
                    }
                }
                // 陨石撞击：小范围爆炸（不破坏地形），近似「12+爆炸」伤害
                level().explode(this, x, y, z, 2.0f, false, Level.ExplosionInteraction.NONE);
                playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.4f, 0.7f);
            }
        }
    }

    @Override
    public void remove(net.minecraft.world.entity.Entity.RemovalReason reason) {
        if (bossEvent != null) bossEvent.removeAllPlayers();
        super.remove(reason);
    }
}

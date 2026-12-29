package sfmod.etbw4.core.companion;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * 帕娅（同伴 NPC，框架版）：乐意与自己信任的人共同作战的女性角色。
 *
 * <p>行为框架：</p>
 * <ul>
 *   <li>跟随：信任玩家走远则追上，太远瞬移补位（仅限合作区间内的维度，见
 *       {@link CompanionManager#isPhaseAllowed}）；玩家可右键让她原地等待/恢复跟随；</li>
 *   <li>并肩作战：近战支援目标 = 玩家当前攻击目标 / 攻击玩家的敌人；</li>
 *   <li>阶段联动：{@link CompanionStage#DEPARTED} 后拒绝再跟随（跃迁告别）；</li>
 *   <li>模型：框架期复用人形占位渲染（后续替换为正式角色模型与专属贴图）。</li>
 * </ul>
 *
 * <p>任务目标与完整剧情对话后续补充（{@link CompanionManager#bond} 为任务完成入口）。</p>
 */
public class PayaCompanionEntity extends PathfinderMob {

    private static final EntityDataAccessor<Boolean> STAYING =
            SynchedEntityData.defineId(PayaCompanionEntity.class, EntityDataSerializers.BOOLEAN);

    /** 信任玩家 UUID（实体侧持久化；权威状态在 CompanionSavedData）。 */
    @Nullable
    private UUID trustedPlayerId;

    public PayaCompanionEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setPersistenceRequired(); // 不自然消失
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.ARMOR, 4.0)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STAYING, false);
    }

    // ===== 目标注册 =====

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new FollowTrustedGoal(this, 1.15, 4.0, 2.5));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.1, false));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        // 并肩作战：优先支援信任玩家的攻击目标；其次反击伤害自己的敌人
        this.targetSelector.addGoal(1, new AssistTrustedGoal(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this).setAlertOthers());
    }

    // ===== 信任玩家 =====

    public void setTrustedPlayer(@Nullable UUID id) {
        this.trustedPlayerId = id;
    }

    @Nullable
    public UUID trustedPlayerId() {
        return trustedPlayerId;
    }

    @Nullable
    protected Player trustedPlayer() {
        if (trustedPlayerId == null || level().isClientSide) return null;
        return level().getServer().getPlayerList().getPlayer(trustedPlayerId);
    }

    /** 原地等待（右键切换）。 */
    public void setStaying(boolean staying) {
        this.entityData.set(STAYING, staying);
        this.getNavigation().stop();
    }

    public boolean isStaying() {
        return this.entityData.get(STAYING);
    }

    // ===== 交互：右键 = 同行/等待；潜行右键 = 解除同行 =====

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!(level() instanceof ServerLevel server) || !(player instanceof ServerPlayer sp)) {
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        CompanionStage stage = CompanionManager.stage(server);
        switch (stage) {
            case NOT_MET -> sp.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.greet"));
            case BONDED -> {
                // 信任建立后她会主动请求带上她共同作战
                CompanionManager.startFollowing(sp, this);
            }
            case FOLLOWING -> {
                if (player.isShiftKeyDown()) {
                    CompanionManager.stopFollowing(server);
                    setTrustedPlayer(null);
                    sp.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.leave"));
                } else {
                    setStaying(!isStaying()); // 右键切换原地等待/恢复跟随
                    sp.sendSystemMessage(Component.translatable(isStaying()
                            ? "companion.etbw4_core.paya.stay" : "companion.etbw4_core.paya.resume"));
                }
            }
            case DEPARTED -> sp.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.refuse_departed"));
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    // ===== 阶段联动 =====

    /** 当前维度是否允许同行（合作区间外她不再跟随）。 */
    public boolean phaseAllowedHere() {
        return CompanionManager.isPhaseAllowed(level().dimension());
    }

    /** 告别台词（跃迁引擎打造后）。 */
    public void sayDeparture(Player player) {
        player.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.depart"));
    }

    // ===== 生存细节 =====

    @Override
    public boolean removeWhenFarAway(double dist) {
        return false; // 同伴不因距离消失（跨星球不跟随由阶段逻辑控制）
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.VILLAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PLAYER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PLAYER_DEATH;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (trustedPlayerId != null) tag.putUUID("PayaTrusted", trustedPlayerId);
        tag.putBoolean("PayaStaying", isStaying());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("PayaTrusted")) trustedPlayerId = tag.getUUID("PayaTrusted");
        setStaying(tag.getBoolean("PayaStaying"));
    }

    // ===== 自定义目标 =====

    /**
     * 跟随信任玩家：距离 &gt; 开始距离时寻路追上，&gt; 瞬移距离则直接瞬移补位；
     * 原地等待 / 阶段非 FOLLOWING / 区间外维度时不跟随。
     */
    static class FollowTrustedGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final PayaCompanionEntity mob;
        private final double speed;
        private final double startDist;
        private final double teleportDist;
        private Player target;

        FollowTrustedGoal(PayaCompanionEntity mob, double speed, double startDist, double teleportDist) {
            this.mob = mob;
            this.speed = speed;
            this.startDist = startDist;
            this.teleportDist = teleportDist;
            this.setFlags(java.util.EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (mob.isStaying() || !mob.phaseAllowedHere()
                    || CompanionManager.stage((ServerLevel) mob.level()) != CompanionStage.FOLLOWING) return false;
            Player p = mob.trustedPlayer();
            if (p == null || p.level() != mob.level() || p.isSpectator()) return false;
            if (mob.distanceToSqr(p) < startDist * startDist) return false;
            target = p;
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return target != null && target.isAlive() && mob.distanceToSqr(target) > startDist * startDist * 0.5;
        }

        @Override
        public void start() {
            mob.getNavigation().moveTo(target, speed);
        }

        @Override
        public void stop() {
            target = null;
            mob.getNavigation().stop();
        }

        @Override
        public void tick() {
            if (target == null) return;
            mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (mob.distanceToSqr(target) > teleportDist * teleportDist) {
                tryTeleportNear(target);
            } else {
                mob.getNavigation().moveTo(target, speed);
            }
        }

        private void tryTeleportNear(Player p) {
            for (int i = 0; i < 10; i++) {
                double dx = (mob.getRandom().nextInt(2 * 3) - 3) + p.getX();
                double dz = (mob.getRandom().nextInt(2 * 3) - 3) + p.getZ();
                double dy = p.getY();
                if (mob.randomTeleport(dx, dy, dz, true)) return;
            }
        }
    }

    /**
     * 并肩作战：把信任玩家当前攻击的敌人（或最近攻击玩家的敌人）作为支援目标。
     */
    static class AssistTrustedGoal extends net.minecraft.world.entity.ai.goal.target.TargetGoal {
        private final PayaCompanionEntity mob;
        @Nullable
        private LivingEntity assistTarget;

        AssistTrustedGoal(PayaCompanionEntity mob) {
            super(mob, false);
            this.mob = mob;
        }

        @Override
        public boolean canUse() {
            if (CompanionManager.stage((ServerLevel) mob.level()) != CompanionStage.FOLLOWING) return false;
            Player p = mob.trustedPlayer();
            if (p == null || p.level() != mob.level()) return false;
            LivingEntity candidate = p.getLastHurtMob();
            if (candidate == null || !candidate.isAlive()
                    || candidate == mob || !canAttack(candidate)) {
                // 兜底：攻击玩家的最近敌人
                candidate = p.getLastHurtByMob();
                if (candidate == null || !candidate.isAlive() || candidate == mob) return false;
            }
            assistTarget = candidate;
            return canAttack(assistTarget);
        }

        @Override
        public void start() {
            mob.setTarget(assistTarget);
            super.start();
        }

        private boolean canAttack(LivingEntity t) {
            return mob.canAttack(t) && mob.distanceToSqr(t) < 24 * 24;
        }
    }

    /** 占位：物品栏图标相关后续接角色卡。 */
    public ItemStack pickUpFallback() {
        return ItemStack.EMPTY;
    }

    /** 空闲目标搜索框（后续任务联动扩展用）。 */
    public AABB searchBox() {
        return this.getBoundingBox().inflate(16.0);
    }
}

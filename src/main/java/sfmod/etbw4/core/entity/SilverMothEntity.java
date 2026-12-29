package sfmod.etbw4.core.entity;

import me.moltea.unbound.api.creature.Species;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 银木蝶（萨莱娅 · 银树森林，V2.5 §4.1）：半敌对飞行生物。
 *
 * <ul>
 *   <li><b>非自然生成</b>：仅由玩家破坏银光屑堆时触发（每层 40% 独立判定）；</li>
 *   <li><b>限时挑战</b>：生成后 30 秒（600 tick）倒计时，超时强制消失且不掉落；</li>
 *   <li><b>亲手击杀</b>：只有玩家亲自造成最后一击（{@code source.getDirectEntity() instanceof Player}）
 *       才掉落银木蝶翼 ×1 + 经验 60~80；宠物/傀儡/陷阱/环境击杀一律不掉落；</li>
 *   <li><b>乱飞</b>：持续随机漂浮，不落地、不自然刷怪。</li>
 * </ul>
 *
 * <p>模型为临时占位（geckolib 加载 shadow_troll 几何体），正式蝶形模型后续替换；
 * 实体行为与玩法逻辑不依赖具体模型。</p>
 */
public class SilverMothEntity extends Mob implements GeoEntity {

    /** 30 秒限时（tick）。 */
    public static final int LIFETIME_TICKS = 600;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public SilverMothEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        // 飞行生物：不重力、不自然消失由 lifetime 自行控制
        this.setNoGravity(true);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)      // 6 颗心
                .add(Attributes.MOVEMENT_SPEED, 0.6)
                .add(Attributes.FLYING_SPEED, 0.9)
                .add(Attributes.FOLLOW_RANGE, 12.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        // 乱飞：覆盖每 tick 的随机横向漂移（见 aiStep）
        // Unbound 生命图志：接入物种招式/研究 AI（14098），使观察 30 秒可「已研究」
        Species.goals(this, this.goalSelector);
    }

    /**
     * Unbound 生命图志：右键交互先交给 Species 处理（已遇见/已研究/样本判定），
     * 无专属交互时回落到默认行为。
     */
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        InteractionResult kept = Species.interact(this, player, hand);
        return kept != null ? kept : super.mobInteract(player, hand);
    }

    /** 飞行生物标记（供移动/渲染判断；Entity 无此方法故不加 @Override）。 */
    public boolean isFlying() {
        return true;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        // 乱飞：给一个持续的小随机水平脉冲 + 轻微上下浮动
        if (this.tickCount % 10 == 0 && !this.level().isClientSide) {
            double dx = (this.random.nextDouble() - 0.5) * 0.6;
            double dy = (this.random.nextDouble() - 0.5) * 0.3;
            double dz = (this.random.nextDouble() - 0.5) * 0.6;
            this.setDeltaMovement(this.getDeltaMovement().add(dx, dy, dz));
        }
        // 30 秒超时：强制消失，不掉落
        if (!this.level().isClientSide && this.tickCount >= LIFETIME_TICKS) {
            this.discard();
        }
    }

    /** 超时（discard）不触发 die()，故不掉落；只有玩家亲手击杀的 die() 才给掉落。 */
    @Override
    protected void dropCustomDeathLoot(net.minecraft.server.level.ServerLevel level,
                                       DamageSource source, boolean recentlyHit) {
        // 只有玩家亲手最后一击才掉落（die() 内已判定，见 isValidPlayerKill）
        if (isValidPlayerKill(source)) {
            this.spawnAtLocation(new ItemStack(ModItems.SILVER_MOTH_WING.get()), 0.0F);
        }
    }

    /** 1.21.1 无 onDeath：用 die() 在玩家亲手击杀时给经验 60~80（超时 discard 不走此处）。 */
    @Override
    public void die(DamageSource source) {
        boolean playerKill = isValidPlayerKill(source);
        super.die(source);
        if (!this.level().isClientSide && playerKill
                && source.getEntity() instanceof ServerPlayer player) {
            int xp = 60 + this.random.nextInt(21); // 60~80
            player.giveExperiencePoints(xp);
        }
    }

    private static boolean isValidPlayerKill(DamageSource source) {
        // getDirectEntity = 直接造成击杀的实体（玩家亲手），非宠物/陷阱/环境
        return source.getDirectEntity() instanceof Player;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.AMETHYST_BLOCK_HIT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.AMETHYST_BLOCK_CHIME;
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return null; // 乱飞无声，超时悲鸣由客户端粒子层处理
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    // ===== geckolib 占位渲染 =====
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        // 占位模型无需复杂控制器：保留一个空控制器让 geckolib 正常初始化
        registrar.add(new software.bernie.geckolib.animation.AnimationController<>(
                this, 0, state -> state.setAndContinue(
                        software.bernie.geckolib.animation.RawAnimation.begin().thenLoop("idle"))));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}

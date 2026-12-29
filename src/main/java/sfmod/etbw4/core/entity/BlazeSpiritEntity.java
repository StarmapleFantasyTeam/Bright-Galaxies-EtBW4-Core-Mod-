package sfmod.etbw4.core.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import sfmod.etbw4.core.registry.ModBlocks;

import java.util.HashSet;
import java.util.Set;

/**
 * 炽灵（Blaze Spirit）· 灼焰星自然生成敌对飞行生物（取代烈焰人）。
 *
 * <p>继承原版 {@link Blaze} 骨架，天然具备飞行、火球攻击与火焰免疫（灼焰星全生物火焰免疫基线）；
 * 在此基础上新增<b>火焰射线</b>：</p>
 * <ul>
 *   <li>不破坏地形（岩石、泥土、原木、建筑方块一律不动）；</li>
 *   <li>命中玩家持续燃烧；</li>
 *   <li>射线扫过的植物转为 {@link Blocks#DEAD_BUSH}（沙漠枯树枝）；</li>
 *   <li>射线扫过的草方块转为 {@code etbw4_core:kausia_ash_soil}（灰烬土）；</li>
 *   <li>射线终点周围 5×5 区域内的水源替换为空气，并短暂冒白色烟雾提示蒸发。</li>
 * </ul>
 *
 * <p>不碰掉落物，符合 §305「灼焰星掉落物不会被环境因素直接烧毁」基线。</p>
 */
public class BlazeSpiritEntity extends Blaze {

    private static final float BEAM_RANGE = 18.0F;
    private static final int BEAM_DURATION_TICKS = 24;      // 1.2 s
    private static final int BEAM_COOLDOWN_TICKS = 180;     // 9 s
    private static final int WATER_EVAPORATE_RADIUS = 2;    // 5×5 水平区域（±2）
    private static final int WATER_EVAPORATE_Y = 1;         // 垂直 ±1
    private static final double HIT_RADIUS = 0.95D;

    public BlazeSpiritEntity(EntityType<? extends BlazeSpiritEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Blaze.createAttributes()
                .add(Attributes.MAX_HEALTH, 32.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.24D)
                .add(Attributes.ATTACK_DAMAGE, 7.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals(); // 保留原版飞行与火球攻击
        this.goalSelector.addGoal(1, new FlameBeamGoal());
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    /** 火焰射线：锁定玩家后持续 1.2 s 沿直线喷射，逐 tick 改写植物/草并点燃玩家。 */
    private final class FlameBeamGoal extends Goal {
        private int cooldown = 100;
        private int firingTicks = 0;
        private Player target;
        private Vec3 origin;
        private Vec3 direction;
        private final Set<BlockPos> altered = new HashSet<>();

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public boolean canUse() {
            if (cooldown > 0) {
                cooldown--;
                return false;
            }
            LivingEntity t = BlazeSpiritEntity.this.getTarget();
            if (!(t instanceof Player player) || !player.isAlive()) return false;
            if (BlazeSpiritEntity.this.distanceToSqr(player) > BEAM_RANGE * BEAM_RANGE) return false;
            if (!BlazeSpiritEntity.this.hasLineOfSight(player)) return false;

            origin = BlazeSpiritEntity.this.getEyePosition();
            direction = player.getEyePosition().subtract(origin).normalize();
            target = player;
            firingTicks = BEAM_DURATION_TICKS;
            cooldown = BEAM_COOLDOWN_TICKS;
            altered.clear();
            BlazeSpiritEntity.this.playSound(SoundEvents.BLAZE_SHOOT, 1.4F, 0.6F);
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return firingTicks > 0 && target != null && target.isAlive();
        }

        @Override
        public void stop() {
            if (target != null && !altered.isEmpty() && level() instanceof ServerLevel server) {
                // 射线终点周围 5×5 水源蒸发 + 白烟提示
                BlockPos center = BlockPos.containing(origin.add(direction.scale(BEAM_RANGE - 1.0D)));
                evaporateWaterAround(server, center);
            }
            target = null;
            altered.clear();
        }

        @Override
        public void tick() {
            firingTicks--;
            if (!(level() instanceof ServerLevel server)) return;

            // 火焰射线视觉：沿射线均匀喷射火焰粒子（客户端可见的连续光束）
            for (float d = 0.6F; d <= BEAM_RANGE; d += 0.4F) {
                Vec3 p = origin.add(direction.scale(d));
                server.sendParticles(ParticleTypes.FLAME, p.x, p.y, p.z, 2,
                        0.08D, 0.08D, 0.08D, 0.01D);
            }

            // 玩家持续燃烧：射线持续期间反复刷新点燃，离开后仍保留余火
            for (Player player : server.players()) {
                if (!player.isAlive()) continue;
                if (distanceToRay(player.getEyePosition()) < HIT_RADIUS
                        || distanceToRay(player.position().add(0, 0.9D, 0)) < HIT_RADIUS) {
                    player.igniteForSeconds(3.0F);
                }
            }

            // 沿射线改写植物与草方块（不破坏地形）
            for (float d = 0.4F; d <= BEAM_RANGE; d += 0.35F) {
                Vec3 p = origin.add(direction.scale(d));
                BlockPos pos = BlockPos.containing(p);
                if (!altered.add(pos)) continue;
                if (server.getBlockState(pos).isAir()) continue;
                transformPlantOrGrass(server, pos);
            }
        }

        private double distanceToRay(Vec3 point) {
            Vec3 rel = point.subtract(origin);
            double proj = rel.dot(direction);
            if (proj < 0.0D || proj > BEAM_RANGE) return Double.MAX_VALUE;
            return rel.distanceTo(direction.scale(proj));
        }
    }

    /** 植物 → 沙漠枯树枝；草方块 → 灰烬土。其余方块完全不动。 */
    private static void transformPlantOrGrass(ServerLevel server, BlockPos pos) {
        BlockState state = server.getBlockState(pos);
        Block block = state.getBlock();
        if (isGrassLike(state)) {
            server.setBlock(pos, ModBlocks.KAUSIA_ASH_SOIL.get().defaultBlockState(), 3);
            return;
        }
        if (isPlant(state, block)) {
            server.setBlock(pos, Blocks.DEAD_BUSH.defaultBlockState(), 3);
        }
    }

    private static boolean isGrassLike(BlockState state) {
        return state.is(Blocks.GRASS_BLOCK)
                || state.is(Blocks.PODZOL)
                || state.is(Blocks.MYCELIUM)
                || state.is(Blocks.MOSS_BLOCK)
                || state.is(ModBlocks.KAUSIA_ASH_FOREST_GRASS.get())
                || state.is(ModBlocks.BROTIA_GRASS.get());
    }

    private static boolean isPlant(BlockState state, Block block) {
        return block instanceof BushBlock
                || state.is(BlockTags.FLOWERS)
                || state.is(BlockTags.CROPS)
                || state.is(BlockTags.LEAVES)
                || state.is(Blocks.SHORT_GRASS)
                || state.is(Blocks.TALL_GRASS)
                || state.is(Blocks.FERN)
                || state.is(Blocks.LARGE_FERN)
                || state.is(Blocks.VINE)
                || state.is(Blocks.LILY_PAD)
                || state.is(Blocks.GLOW_LICHEN)
                || block instanceof sfmod.etbw4.core.block.ToxicPlantBlock
                || block instanceof sfmod.etbw4.core.block.SaleiaPlantBlock
                || state.is(ModBlocks.GLASS_MUSHROOM.get());
    }

    /** 5×5 水平（±2）、垂直 ±1 内的水源替换为空气，并在替换瞬间冒白色烟雾。 */
    private static void evaporateWaterAround(ServerLevel server, BlockPos center) {
        for (int dx = -WATER_EVAPORATE_RADIUS; dx <= WATER_EVAPORATE_RADIUS; dx++) {
            for (int dz = -WATER_EVAPORATE_RADIUS; dz <= WATER_EVAPORATE_RADIUS; dz++) {
                for (int dy = -WATER_EVAPORATE_Y; dy <= WATER_EVAPORATE_Y; dy++) {
                    BlockPos pos = center.offset(dx, dy, dz);
                    BlockState state = server.getBlockState(pos);
                    if (state.getFluidState().is(Fluids.WATER) || state.is(Blocks.WATER)) {
                        server.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                        server.sendParticles(ParticleTypes.CLOUD,
                                pos.getX() + 0.5D, pos.getY() + 0.6D, pos.getZ() + 0.5D,
                                8, 0.25D, 0.35D, 0.25D, 0.02D);
                        server.sendParticles(ParticleTypes.SMOKE,
                                pos.getX() + 0.5D, pos.getY() + 0.7D, pos.getZ() + 0.5D,
                                4, 0.15D, 0.45D, 0.15D, 0.01D);
                    }
                }
            }
        }
    }
}

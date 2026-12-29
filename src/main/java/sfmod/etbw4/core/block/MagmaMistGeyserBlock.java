package sfmod.etbw4.core.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * 灼焰星 · 熔原群系专属：熔雾间歇泉（etbw4_core:kausia_geyser）。
 *
 * <p>外观：顶部为熔雾气孔贴图、侧面/底面沿用熔原岩贴图。</p>
 *
 * <p>行为（用户口径）：</p>
 * <ul>
 *   <li><b>喷发节律</b>：每格以 9~20 秒（180~400 gt）不等间隔自发喷发，每轮持续
 *       5 秒（100 gt）；由计划刻（scheduleTick）驱动，随区块存盘持久化，不依赖
 *       randomTick 的低概率兜底（randomTick 仅作为刻丢失后的自愈通道）。</li>
 *   <li><b>生效条件</b>：方块下方 20 层以内存在 ≥9 格连通岩浆池（正下方列播种、
 *       BFS 6 邻接扩散，仅限岩浆），且上方无任何完整方块阻挡（喷发通道）；
 *       可充当燃烧陷阱——不满足时保持休眠，条件在世界演化中满足后自动开始喷发。
 *       <b>下界维度与灼焰星维度豁免</b>（无视环境条件直接有效）。</li>
 *   <li><b>喷发表现</b>：喷发期间方块上方持续喷射火焰粒子（客户端 animateTick，
 *       附带浓烟；偶尔蹦出熔岩火星）。</li>
 *   <li><b>灼烧</b>：喷发时踩到方块顶部的生物会被点燃，着火持续 3 秒（60 gt）——
 *       站立期间每刻刷新，离开后余烬再烧满 3 秒；防火生物免疫。</li>
 *   <li><b>掉落</b>：精准采集 + 镐 + ≥铁镐等级才掉本体（GeyserProperToolCondition），
 *       否则掉普通地表岩（熔原岩）。</li>
 * </ul>
 */
public final class MagmaMistGeyserBlock extends Block {

    /** 是否处于喷发中。 */
    public static final BooleanProperty ERUPTING = BooleanProperty.create("erupting");

    /** 喷发持续：5 秒 = 100 gt。 */
    private static final int ERUPT_TICKS = 100;
    /** 间歇下限：9 秒 = 180 gt。 */
    private static final int IDLE_MIN_TICKS = 180;
    /** 间歇跨度：9~20 秒 = 180~400 gt。 */
    private static final int IDLE_SPAN_TICKS = 221;
    /** 站顶点燃时长：3 秒 = 60 gt。 */
    private static final int FIRE_TICKS = 60;

    /** 生效条件：岩浆池探测深度（方块下方层数）。 */
    private static final int LAVA_CHECK_DEPTH = 20;
    /** 生效条件：连通岩浆池最小格数。 */
    private static final int LAVA_MIN_CONNECTED = 9;

    /** 灼焰星维度（豁免维度之一）。 */
    private static final ResourceKey<Level> KAUSIA_DIMENSION = ResourceKey.create(
            Registries.DIMENSION, ResourceLocation.parse("etbw4:kausia"));

    public MagmaMistGeyserBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(ERUPTING, Boolean.FALSE));
    }

    @Override
    protected void createBlockStateDefinition(@NotNull StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ERUPTING);
    }

    /** 首次进入世界（特征放置 / 玩家放置）即排定首次喷发；内部状态切换不重复排定。 */
    @Override
    protected void onPlace(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos,
                           @NotNull BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (level.isClientSide() || state.getValue(ERUPTING)) {
            return;
        }
        // 特征/玩家放置走这里；同方块内部 tick 切换由 tick() 自己接管排程
        if (oldState.getBlock() != this) {
            level.scheduleTick(pos, this, nextIdleDelay(level.random));
        }
    }

    /** 刻丢失自愈通道：闲置态随机补排一次喷发（重复排程只影响单轮时长，无副作用）。 */
    @Override
    protected void randomTick(@NotNull BlockState state, @NotNull ServerLevel level,
                              @NotNull BlockPos pos, @NotNull RandomSource random) {
        if (!state.getValue(ERUPTING)) {
            level.scheduleTick(pos, this, nextIdleDelay(random));
        }
    }

    /** 计划刻：闲置→（生效条件满足才）喷发 100 gt 后转回；条件不满足则继续休眠等待。 */
    @Override
    protected void tick(@NotNull BlockState state, @NotNull ServerLevel level,
                        @NotNull BlockPos pos, @NotNull RandomSource random) {
        if (state.getValue(ERUPTING)) {
            level.setBlock(pos, state.setValue(ERUPTING, Boolean.FALSE), 3);
            level.scheduleTick(pos, this, nextIdleDelay(random));
        } else if (canErupt(level, pos)) {
            level.setBlock(pos, state.setValue(ERUPTING, Boolean.TRUE), 3);
            level.scheduleTick(pos, this, ERUPT_TICKS);
        } else {
            // 环境条件不满足：保持休眠，按间歇继续重试（岩浆池/上方通道变化后可激活）
            level.scheduleTick(pos, this, nextIdleDelay(random));
        }
    }

    /** 客户端粒子：喷发期间方块上方持续喷射火焰 + 浓烟，偶尔蹦出熔岩火星。 */
    @Override
    public void animateTick(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos,
                            @NotNull RandomSource random) {
        if (!state.getValue(ERUPTING)) {
            return;
        }
        double cx = pos.getX() + 0.5;
        double cy = pos.getY() + 1.02;
        double cz = pos.getZ() + 0.5;
        // 火焰主束：每帧 2~3 条向上喷焰
        int flames = 2 + random.nextInt(2);
        for (int i = 0; i < flames; i++) {
            level.addParticle(ParticleTypes.FLAME,
                    cx + (random.nextDouble() - 0.5) * 0.55,
                    cy,
                    cz + (random.nextDouble() - 0.5) * 0.55,
                    (random.nextDouble() - 0.5) * 0.04,
                    0.14 + random.nextDouble() * 0.14,
                    (random.nextDouble() - 0.5) * 0.04);
        }
        // 熔雾（大烟）罩顶
        level.addParticle(ParticleTypes.LARGE_SMOKE,
                cx + (random.nextDouble() - 0.5) * 0.6,
                cy + 0.35 + random.nextDouble() * 0.5,
                cz + (random.nextDouble() - 0.5) * 0.6,
                0.0, 0.02 + random.nextDouble() * 0.03, 0.0);
        // 偶发熔岩火星（约 1/6 调用）
        if (random.nextInt(6) == 0) {
            level.addParticle(ParticleTypes.LAVA,
                    cx + (random.nextDouble() - 0.5) * 0.4,
                    cy + 0.1,
                    cz + (random.nextDouble() - 0.5) * 0.4,
                    0.0, 0.2, 0.0);
        }
    }

    /** 喷发时踩到顶部：点燃 3 秒（站立期间持续刷新，离开后余烬烧满 3 秒）。 */
    @Override
    public void stepOn(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state,
                       @NotNull Entity entity) {
        super.stepOn(level, pos, state, entity);
        if (level.isClientSide()) {
            return;
        }
        if (state.getValue(ERUPTING) && entity instanceof LivingEntity living && !living.fireImmune()) {
            living.setRemainingFireTicks(Math.max(living.getRemainingFireTicks(), FIRE_TICKS));
        }
    }

    /**
     * 生效条件（燃烧陷阱布置校验）：下界/灼焰星维度直接豁免；
     * 其余维度需「下方 20 层内 ≥9 格连通岩浆池」+「上方无完整方块阻挡」。
     * 仅在计划刻状态切换时调用（每 9~20 秒一次），无逐刻开销。
     */
    private boolean canErupt(ServerLevel level, BlockPos pos) {
        ResourceKey<Level> dim = level.dimension();
        if (dim == Level.NETHER || dim == KAUSIA_DIMENSION) {
            return true;
        }
        // 上方喷发通道：任意完整方块（isCollisionShapeFullBlock）即阻挡
        int maxY = level.getMaxBuildHeight();
        for (BlockPos p = pos.above(); p.getY() <= maxY; p = p.above()) {
            if (level.getBlockState(p).isCollisionShapeFullBlock(level, p)) {
                return false;
            }
        }
        return countConnectedLavaBelow(level, pos) >= LAVA_MIN_CONNECTED;
    }

    /**
     * 统计连通岩浆：以正下方 20 层内的岩浆格为种子，BFS 6 邻接扩散（只向下限深度
     * 约束、水平不限），找满 {@link #LAVA_MIN_CONNECTED} 格即提前返回。
     */
    private int countConnectedLavaBelow(ServerLevel level, BlockPos pos) {
        Set<BlockPos> visited = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        int bottomY = pos.getY() - LAVA_CHECK_DEPTH;
        for (int dy = 1; dy <= LAVA_CHECK_DEPTH; dy++) {
            BlockPos p = pos.below(dy);
            if (level.getFluidState(p).is(FluidTags.LAVA)) {
                visited.add(p);
                queue.add(p);
            }
        }
        int count = 0;
        while (!queue.isEmpty()) {
            BlockPos cur = queue.poll();
            count++;
            if (count >= LAVA_MIN_CONNECTED) {
                return count;
            }
            for (Direction dir : Direction.values()) {
                BlockPos nb = cur.relative(dir);
                if (nb.getY() >= bottomY && nb.getY() < pos.getY()
                        && visited.add(nb) && level.getFluidState(nb).is(FluidTags.LAVA)) {
                    queue.add(nb);
                }
            }
        }
        return count;
    }

    private static int nextIdleDelay(RandomSource random) {
        return IDLE_MIN_TICKS + random.nextInt(IDLE_SPAN_TICKS);
    }
}

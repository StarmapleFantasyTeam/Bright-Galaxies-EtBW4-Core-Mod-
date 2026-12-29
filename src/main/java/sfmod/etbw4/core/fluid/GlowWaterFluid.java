package sfmod.etbw4.core.fluid;

import java.util.Optional;
import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.FluidType;
import sfmod.etbw4.core.registry.ModBlocks;
import sfmod.etbw4.core.registry.ModFluids;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 荧光水（萨莱娅 · 萤火花海，V7.0 §六.3-4）：发光 8 级、非无限（不自然造源）、
 * 泡入获夜视+生命恢复II（见 {@code ServerEvents#onLivingTick}）。
 *
 * <p>荧光鱼<b>只能在荧光水中钓到</b>：钓鱼掉落走 {@code etbw4_core:in_glow_water}
 * 自定义条件（浮漂落点流体判定），普通水源不掉。</p>
 */
public abstract class GlowWaterFluid extends FlowingFluid {

    /** NeoForge 强制要求自定义 Fluid 暴露 FluidType，否则流体 tick/扩散时抛
     *  "Mod fluids must override getFluidType."（蜜渊星荧光水湖加载即崩的根因）。 */
    @Override
    public FluidType getFluidType() {
        return ModFluids.GLOW_WATER_TYPE.get();
    }

    @Override
    public Fluid getFlowing() {
        return ModFluids.GLOW_WATER_FLOWING.get();
    }

    @Override
    public Fluid getSource() {
        return ModFluids.GLOW_WATER.get();
    }

    @Override
    public Item getBucket() {
        return ModItems.GLOW_WATER_BUCKET.get();
    }

    @Override
    public void animateTick(Level level, BlockPos pos, FluidState state, RandomSource random) {
        if (!state.isSource() && !state.getValue(FALLING)) {
            if (random.nextInt(64) == 0) {
                level.playLocalSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS,
                        random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
            }
        } else if (random.nextInt(10) == 0) {
            level.addParticle(ParticleTypes.UNDERWATER,
                    pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(),
                    0.0, 0.0, 0.0);
        }
        // 荧光微尘：任意水面偶尔上浮一颗端烛光粒子，呼应"荧光"
        if (random.nextInt(16) == 0) {
            level.addParticle(ParticleTypes.END_ROD,
                    pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(),
                    0.0, 0.01, 0.0);
        }
    }

    @Nullable
    @Override
    public ParticleOptions getDripParticle() {
        return ParticleTypes.DRIPPING_WATER;
    }

    /** 非无限：永不自然生成新水源（规则无视，源只能由桶采集搬运）。 */
    @Override
    protected boolean canConvertToSource(Level level) {
        return false;
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
        Block.dropResources(state, level, pos, blockEntity);
    }

    @Override
    public int getSlopeFindDistance(LevelReader level) {
        return 4;
    }

    @Override
    public BlockState createLegacyBlock(FluidState state) {
        return ModBlocks.GLOW_WATER_BLOCK.get().defaultBlockState()
                .setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid == ModFluids.GLOW_WATER.get() || fluid == ModFluids.GLOW_WATER_FLOWING.get();
    }

    @Override
    public int getDropOff(LevelReader level) {
        return 1;
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return 5;
    }

    @Override
    public boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos,
                                     Fluid fluid, Direction direction) {
        return direction == Direction.DOWN && !fluid.is(FluidTags.WATER);
    }

    @Override
    protected float getExplosionResistance() {
        return 100.0F;
    }

    @Override
    public Optional<SoundEvent> getPickupSound() {
        return Optional.of(SoundEvents.BUCKET_FILL);
    }

    /** 源（桶可采集，湖面即此形态）。 */
    public static class Source extends GlowWaterFluid {
        @Override
        public boolean isSource(FluidState state) {
            return true;
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }
    }

    /** 流动态。 */
    public static class Flowing extends GlowWaterFluid {
        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }
    }
}

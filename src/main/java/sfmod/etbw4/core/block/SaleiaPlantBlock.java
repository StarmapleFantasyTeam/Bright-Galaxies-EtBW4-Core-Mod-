package sfmod.etbw4.core.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import sfmod.etbw4.core.registry.ModBlocks;

/**
 * 萨莱娅星地表植物基类（V2.5 §3 骨架）：cross 贴图、无碰撞；
 * 仅允许落在萨莱娅晶体岩或原版泥土类方块上（避免世界生成后悬空脱附）。
 * 发光植物（萤火花）通过构造时传入含 {@code lightLevel} 的属性实现。
 */
public class SaleiaPlantBlock extends BushBlock {

    public static final MapCodec<SaleiaPlantBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(BlockBehaviour.propertiesCodec())
                    .apply(instance, SaleiaPlantBlock::new));

    public SaleiaPlantBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(ModBlocks.SALEIA_ROCK.get()) || super.mayPlaceOn(state, level, pos);
    }

    /** 地表散布后稳定留存，不依赖特定基底。 */
    @Override
    protected boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader level, BlockPos pos) {
        return true;
    }
}

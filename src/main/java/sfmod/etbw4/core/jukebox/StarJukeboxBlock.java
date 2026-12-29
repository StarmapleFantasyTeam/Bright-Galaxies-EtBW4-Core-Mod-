package sfmod.etbw4.core.jukebox;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.registry.ModBlockEntities;
import sfmod.etbw4.core.registry.ModBlocks;

/**
 * 星体唱片机方块（14081）：右击打开唱片面板。
 *
 * <p>三个等级共用本类，槽位数由方块种类判定（mk1=18 / mk2=36 / mk3=72）。</p>
 */
public class StarJukeboxBlock extends BaseEntityBlock {

    private static final MapCodec<StarJukeboxBlock> CODEC =
            BlockBehaviour.simpleCodec(StarJukeboxBlock::new);

    public StarJukeboxBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return ModBlockEntities.STAR_JUKEBOX.get().create(pos, state);
    }

    /** 按方块等级返回槽位数。 */
    public static int slotsOf(BlockState state) {
        if (state.getBlock() == ModBlocks.STAR_JUKEBOX_MK3.get()) return 72;
        if (state.getBlock() == ModBlocks.STAR_JUKEBOX_MK2.get()) return 36;
        return 18;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    /** 右击打开面板：服务端聚合单台唱片机曲目并下发。 */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (player instanceof net.minecraft.server.level.ServerPlayer sp) {
            JukeboxServerManager.openBlock(sp, pos);
        }
        return InteractionResult.CONSUME;
    }
}

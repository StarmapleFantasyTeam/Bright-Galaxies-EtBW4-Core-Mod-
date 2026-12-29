package sfmod.etbw4.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.block.entity.EnergyStorageBlockEntity;
import sfmod.etbw4.core.registry.ModBlockEntities;

/**
 * 储能舱方块（§2.1 / §2.2；demo19.1 绑定电池 UI）。内部放置星能电池（4 槽），
 * 每 10 tick 从电池抽取能量充入飞船账本——<b>能量不存在任何自然恢复</b>，
 * 只能用电池充能（星光充能台为电池充能）。必须位于飞船结构内部。
 */
public class EnergyStorageBlock extends BaseEntityBlock {
    public EnergyStorageBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<EnergyStorageBlock> codec() {
        return BlockBehaviour.simpleCodec(EnergyStorageBlock::new);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return ModBlockEntities.ENERGY_STORAGE.get().create(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    /** 右击打开储能舱电池 UI（demo19.1）。 */
    @Override
    protected net.minecraft.world.InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                                                   net.minecraft.world.entity.player.Player player,
                                                                   net.minecraft.world.phys.BlockHitResult hit) {
        if (level.isClientSide) return net.minecraft.world.InteractionResult.SUCCESS;
        if (level.getBlockEntity(pos) instanceof EnergyStorageBlockEntity be && player instanceof
                net.minecraft.server.level.ServerPlayer sp) {
            sp.openMenu(be, buf -> buf.writeBlockPos(pos));
        }
        return net.minecraft.world.InteractionResult.CONSUME;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                 BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, ModBlockEntities.ENERGY_STORAGE.get(),
                        EnergyStorageBlockEntity::serverTick);
    }
}

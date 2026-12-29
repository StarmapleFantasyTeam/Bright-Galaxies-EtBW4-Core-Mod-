package sfmod.etbw4.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModEntities;

/**
 * 银光屑堆（萨莱娅 · 银树森林，V2.5 §4.1 / §4.4）：类雪多层方块。
 *
 * <ul>
 *   <li>最多 <b>3 层</b>（{@link #LAYERS}），右键放置可逐层叠加；</li>
 *   <li><b>不融化</b>：无 randomTick 消融逻辑；</li>
 *   <li>整堆一次破坏（类雪），破坏时<b>每层独立 40% 概率</b>生成一只银木蝶；
 *       多层同时触发时按层延迟 1~2 秒依次出现（交给 {@code SilverMothScheduler}）；</li>
 *   <li>光屑堆由银树飘落天气在夜间定时生成（3 层上限），天亮后已有堆保留。</li>
 * </ul>
 */
public class SilverGlitterHeapBlock extends Block {

    public static final MapCodec<SilverGlitterHeapBlock> CODEC =
            simpleCodec(SilverGlitterHeapBlock::new);
    public static final IntegerProperty LAYERS = BlockStateProperties.LAYERS;
    public static final int MAX_LAYERS = 3;
    /** 每层生成银木蝶的概率。 */
    public static final float MOTH_CHANCE = 0.40F;

    private static final VoxelShape[] SHAPE = new VoxelShape[]{
            Shapes.empty(),
            Block.box(0, 0, 0, 16, 5, 16),
            Block.box(0, 0, 0, 16, 11, 16),
            Block.box(0, 0, 0, 16, 16, 16)
    };

    public SilverGlitterHeapBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(LAYERS, 1));
    }

    @Override
    protected @NotNull MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LAYERS);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos,
                                  CollisionContext context) {
        return SHAPE[Math.min(MAX_LAYERS, state.getValue(LAYERS))];
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos,
                                           CollisionContext context) {
        // 修复：LAYERS 合法域为 1~8，但 SHAPE 仅 4 项且本方块最多 3 层。
        // 必须先钳到 MAX_LAYERS 再取索引，否则 LAYERS>=5 时 -1 越界
        // （BlockState 缓存烘焙阶段触发 ArrayIndexOutOfBounds，见 §237）。
        int layers = Math.min(MAX_LAYERS, state.getValue(LAYERS));
        return SHAPE[Math.max(0, layers - 1)];
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos,
                                        CollisionContext context) {
        return SHAPE[Math.min(MAX_LAYERS, state.getValue(LAYERS))];
    }

    @Override
    protected boolean useShapeForLightOcclusion(BlockState state) {
        return true;
    }

    /** 右键逐层叠加（≤3 层）；满层时用主手物品替换（类雪行为）。 */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        int layers = state.getValue(LAYERS);
        if (layers < MAX_LAYERS) {
            level.setBlock(pos, state.setValue(LAYERS, layers + 1), 3);
            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return InteractionResult.PASS;
    }

    @Override
    protected boolean canBeReplaced(BlockState state, net.minecraft.world.item.context.BlockPlaceContext ctx) {
        return state.getValue(LAYERS) < MAX_LAYERS
                && ctx.getItemInHand().is(this.asItem());
    }

    @Override
    public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext ctx) {
        BlockState existing = ctx.getLevel().getBlockState(ctx.getClickedPos());
        if (existing.is(this)) {
            int layers = existing.getValue(LAYERS);
            return existing.setValue(LAYERS, Math.min(MAX_LAYERS, layers + 1));
        }
        return this.defaultBlockState();
    }

    /**
     * 玩家整堆破坏：读破坏前的层数，每层独立 40% 判定银木蝶；
     * 多层命中时按层错开 1~2 秒依次出现（避免一窝蜂糊脸）。
     */
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        int layers = state.getValue(LAYERS);
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            int delaySec = 0;
            for (int layer = 1; layer <= layers; layer++) {
                if (player.getRandom().nextFloat() < MOTH_CHANCE) {
                    // 每层独立判定：命中则排队生成，第 1 层立即、后续逐层 +1~2 秒
                    sfmod.etbw4.core.entity.SilverMothScheduler.schedule(
                            serverLevel, pos, delaySec * 20L);
                    delaySec += 1 + player.getRandom().nextInt(2); // 1~2 秒
                }
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}

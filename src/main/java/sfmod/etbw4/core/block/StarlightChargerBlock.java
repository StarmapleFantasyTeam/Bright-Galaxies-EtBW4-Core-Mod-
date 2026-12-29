package sfmod.etbw4.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.block.entity.StarlightChargerBlockEntity;
import sfmod.etbw4.core.item.StarBatteryItem;
import sfmod.etbw4.core.registry.ModBlockEntities;

/**
 * 星光充能台（demo19.1 分档实装）：夜间用星光为星能电池充能。
 *
 * <p><b>夜晚判定 = 当前星球真正的夜晚</b>（按维度天球计算的天光暗度，
 * 而非原版 24000 tick 的固定分段）：露天 + 天光变暗（skyDarken ≥ 4）。</p>
 * <ul>
 *   <li><b>一阶</b>（starlight_charger）：每 20 tick（1 秒）充 5 点；</li>
 *   <li><b>二阶</b>（starlight_charger_mk2）：每 20 tick 充 10 点；</li>
 *   <li><b>三阶</b>（starlight_charger_mk3）：每 10 tick（0.5 秒）充 25 点；</li>
 *   <li><b>创造级</b>（starlight_charger_creative）：无视夜晚、任何时段瞬间充满。</li>
 * </ul>
 * 交互：手持电池右击放入；空手右击取出。
 */
public class StarlightChargerBlock extends BaseEntityBlock {

    public enum Tier {
        MK1("starlight_charger", 20, 5f, false),
        MK2("starlight_charger_mk2", 20, 10f, false),
        MK3("starlight_charger_mk3", 10, 25f, false),
        CREATIVE("starlight_charger_creative", 1, StarBatteryItem.MAX_CHARGE, true);

        public final String blockPath;
        public final int intervalTicks;
        public final float chargePerCycle;
        public final boolean ignoresNight;

        Tier(String blockPath, int intervalTicks, float chargePerCycle, boolean ignoresNight) {
            this.blockPath = blockPath;
            this.intervalTicks = intervalTicks;
            this.chargePerCycle = chargePerCycle;
            this.ignoresNight = ignoresNight;
        }

        public static Tier byBlock(BlockState state) {
            String path = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
            for (Tier t : values()) {
                if (t.blockPath.equals(path)) return t;
            }
            return MK1;
        }
    }

    public StarlightChargerBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return BlockBehaviour.simpleCodec(StarlightChargerBlock::new);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return ModBlockEntities.STARLIGHT_CHARGER.get().create(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    /** 手持电池放入 / 空手取出。 */
    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, net.minecraft.world.InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return net.minecraft.world.ItemInteractionResult.SUCCESS;
        if (level.getBlockEntity(pos) instanceof StarlightChargerBlockEntity be) {
            if (stack.getItem() instanceof StarBatteryItem) {
                if (be.battery().isEmpty()) {
                    be.setBattery(stack.copyWithCount(1));
                    stack.shrink(1);
                    player.displayClientMessage(net.minecraft.network.chat.Component.translatable(
                            "msg.etbw4_core.starlight.inserted"), true);
                    return net.minecraft.world.ItemInteractionResult.CONSUME;
                }
                player.displayClientMessage(net.minecraft.network.chat.Component.translatable(
                        "msg.etbw4_core.starlight.occupied"), true);
                return net.minecraft.world.ItemInteractionResult.SUCCESS;
            }
        }
        return net.minecraft.world.ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (level.getBlockEntity(pos) instanceof StarlightChargerBlockEntity be) {
            ItemStack battery = be.takeBattery();
            if (!battery.isEmpty()) {
                if (!player.getInventory().add(battery)) {
                    player.drop(battery, false);
                }
                player.displayClientMessage(net.minecraft.network.chat.Component.translatable(
                        "msg.etbw4_core.starlight.taken"), true);
                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.PASS;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                 BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, ModBlockEntities.STARLIGHT_CHARGER.get(),
                        StarlightChargerBlockEntity::serverTick);
    }
}

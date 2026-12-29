package sfmod.etbw4.core.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * 充能方块（§2.1）：飞船核心设备之一，作为独立充能来源。
 * 飞行时必须位于船上，地面可外接供电。
 */
public class ChargePadBlock extends Block {
    public ChargePadBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}

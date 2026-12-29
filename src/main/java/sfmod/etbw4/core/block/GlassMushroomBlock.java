package sfmod.etbw4.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 琉璃蘑菇（萨莱娅 · 琉璃蘑菇林，V2.5 §4.3）：采集规则——
 *
 * <ul>
 *   <li><b>精准采集</b>：掉琉璃蘑菇方块本身，不流水；</li>
 *   <li><b>暴力采集</b>：原地生成 1 格荧光水源（存续 5 秒后干涸）+
 *       必掉琉璃蘑菇孢子 ×1~2，<b>不掉方块本身</b>。</li>
 * </ul>
 *
 * <p>掉落全部在代码内处理（loot table 置空），精准判定读主手"精准采集"附魔等级。</p>
 */
public class GlassMushroomBlock extends Block {

    public static final MapCodec<GlassMushroomBlock> CODEC = simpleCodec(GlassMushroomBlock::new);

    public GlassMushroomBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            ItemStack tool = player.getMainHandItem();
            net.minecraft.core.Holder<net.minecraft.world.item.enchantment.Enchantment> silkTouch =
                    level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                            .getOrThrow(Enchantments.SILK_TOUCH);
            int silk = net.minecraft.world.item.enchantment.EnchantmentHelper
                    .getItemEnchantmentLevel(silkTouch, tool);
            if (silk > 0) {
                // 精准：掉方块本身
                player.spawnAtLocation(new ItemStack(this.asItem()), 0.0F);
            } else {
                // 暴力：临时荧光水源 + 孢子 ×1~2，不掉方块
                TempGlowWaterScheduler.spawnTemporary(serverLevel, pos.above());
                int count = 1 + player.getRandom().nextInt(2);
                player.spawnAtLocation(new ItemStack(ModItems.GLASS_MUSHROOM_SPORE.get(), count), 0.0F);
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}

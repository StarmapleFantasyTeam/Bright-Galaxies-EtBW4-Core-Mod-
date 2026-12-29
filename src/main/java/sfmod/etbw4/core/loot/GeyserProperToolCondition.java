package sfmod.etbw4.core.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.core.Holder;
import sfmod.etbw4.core.registry.ModLootConditions;

/**
 * 间歇泉挖掘工具判定条件（用户口径）：
 * <b>精准采集 + 镐 + 至少铁镐等级</b> 三者同时满足才成立（掉落间歇泉本体）；
 * 不成立时由 loot 表回退到普通地表岩（熔原岩）。
 *
 * <p>铁镐等级判定：按 Tier 的 incorrect_blocks_for_drops 标签——钻石矿属于
 * needs_iron_tool，木/石/金镐的 incorrect 表都包含它；铁/钻石/下界合金（及
 * 同级模组材料）不包含。即「挖得动钻石矿」等价于「≥铁镐等级」。</p>
 */
public final class GeyserProperToolCondition implements LootItemCondition {

    public static final GeyserProperToolCondition INSTANCE = new GeyserProperToolCondition();
    public static final MapCodec<GeyserProperToolCondition> CODEC = MapCodec.unit(INSTANCE);

    /** 铁镐等级分界参照：钻石矿需要铁镐及以上才能采集掉落。 */
    private static final Block TIER_BOUNDARY_BLOCK = Blocks.DIAMOND_ORE;

    private GeyserProperToolCondition() {
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.GEYSER_PROPER_TOOL.get();
    }

    @Override
    public boolean test(LootContext context) {
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (tool == null || tool.isEmpty()) {
            return false;
        }
        if (!(tool.getItem() instanceof PickaxeItem) || !(tool.getItem() instanceof TieredItem tiered)) {
            return false;
        }
        Tier tier = tiered.getTier();
        TagKey<Block> incorrect = tier.getIncorrectBlocksForDrops();
        // incorrect 表包含钻石矿 → 低于铁镐等级
        if (BuiltInRegistries.BLOCK.getOrCreateTag(incorrect)
                .contains(TIER_BOUNDARY_BLOCK.builtInRegistryHolder())) {
            return false;
        }
        Holder<Enchantment> silkTouch = context.getLevel().registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
        return EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) > 0;
    }
}

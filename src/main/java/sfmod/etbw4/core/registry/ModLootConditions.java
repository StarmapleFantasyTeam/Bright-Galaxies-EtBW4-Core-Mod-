package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.loot.InGlowWaterCondition;

/** 战利品条件注册表。 */
public final class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, Etbw4Core.MODID);

    /** 荧光水判定：钓鱼浮漂落点在荧光水中才成立（普通水源钓不到荧光鱼）。 */
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> IN_GLOW_WATER =
            LOOT_CONDITIONS.register("in_glow_water",
                    () -> new LootItemConditionType(InGlowWaterCondition.CODEC));

    /** 间歇泉工具判定：精准采集 + 镐 + ≥铁镐等级才掉本体，否则回退普通地表岩。 */
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> GEYSER_PROPER_TOOL =
            LOOT_CONDITIONS.register("geyser_proper_tool",
                    () -> new LootItemConditionType(sfmod.etbw4.core.loot.GeyserProperToolCondition.CODEC));

    private ModLootConditions() {
    }
}

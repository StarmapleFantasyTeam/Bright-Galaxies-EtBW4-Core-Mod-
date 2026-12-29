package sfmod.etbw4.core.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.phys.Vec3;
import sfmod.etbw4.core.registry.ModLootConditions;
import sfmod.etbw4.core.registry.ModTags;

/**
 * 荧光水判定条件：战利品上下文 ORIGIN（钓鱼时=浮漂落点）所在流体
 * （含其正下方一格）为荧光水才成立。用于覆盖原版 gameplay/fishing/fish 表，
 * 让荧光鱼只在荧光水湖中上钩。
 */
public final class InGlowWaterCondition implements LootItemCondition {

    public static final InGlowWaterCondition INSTANCE = new InGlowWaterCondition();
    public static final MapCodec<InGlowWaterCondition> CODEC = MapCodec.unit(INSTANCE);

    private InGlowWaterCondition() {
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.IN_GLOW_WATER.get();
    }

    @Override
    public boolean test(LootContext context) {
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin == null) {
            return false;
        }
        BlockPos pos = BlockPos.containing(origin);
        // 浮漂浮在水面：先查本体格，再查下方一格（源所在层）
        return context.getLevel().getFluidState(pos).is(ModTags.GLOW_WATER_FLUID)
                || context.getLevel().getFluidState(pos.below()).is(ModTags.GLOW_WATER_FLUID);
    }
}

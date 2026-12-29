package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

/** 标签常量。 */
public final class ModTags {
    /** 荧光水流体标签（source + flowing）：钓鱼门槛 / 鱼类 AI 判定用。 */
    public static final TagKey<Fluid> GLOW_WATER_FLUID =
            TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("etbw4", "glow_water"));

    private ModTags() {
    }
}

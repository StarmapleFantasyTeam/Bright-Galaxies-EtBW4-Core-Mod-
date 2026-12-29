package sfmod.etbw4.core.client.render;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/** 本模组实体模型层定义常量。 */
public final class Etbw4ModelLayers {

    /** 荧光鱼（复用原版鳕鱼骨架几何）。 */
    public static final ModelLayerLocation GLOW_FISH = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "glow_fish"), "main");

    private Etbw4ModelLayers() {
    }
}

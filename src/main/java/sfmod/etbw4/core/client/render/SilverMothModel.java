package sfmod.etbw4.core.client.render;

import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.entity.SilverMothEntity;
import software.bernie.geckolib.model.GeoModel;

/** 银木蝶 geckolib 模型：几何体临时复用 shadow_troll（占位），正式蝶形模型后续替换路径即可。 */
public class SilverMothModel extends GeoModel<SilverMothEntity> {

    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(
            Etbw4Core.MODID, "geo/entity/silver_moth.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            Etbw4Core.MODID, "textures/entity/silver_moth.png");
    private static final ResourceLocation ANIM = ResourceLocation.fromNamespaceAndPath(
            Etbw4Core.MODID, "animations/entity/silver_moth.animation.json");

    @Override
    public ResourceLocation getModelResource(SilverMothEntity entity) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(SilverMothEntity entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(SilverMothEntity entity) {
        return ANIM;
    }
}

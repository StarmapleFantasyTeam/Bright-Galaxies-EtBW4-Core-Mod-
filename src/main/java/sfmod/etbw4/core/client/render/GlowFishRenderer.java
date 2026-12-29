package sfmod.etbw4.core.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.client.GlowFishModel;
import sfmod.etbw4.core.entity.GlowFishEntity;

/** 荧光鱼渲染器：仿 CodRenderer（摆尾 + 离水翻转），换荧光贴图。 */
public class GlowFishRenderer extends MobRenderer<GlowFishEntity, GlowFishModel> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            Etbw4Core.MODID, "textures/entity/glow_fish.png");

    public GlowFishRenderer(EntityRendererProvider.Context context) {
        super(context, new GlowFishModel(context.bakeLayer(Etbw4ModelLayers.GLOW_FISH)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(GlowFishEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void setupRotations(GlowFishEntity entity, PoseStack poseStack,
                                  float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
        float sway = 4.3F * Mth.sin(0.6F * (float) entity.tickCount);
        poseStack.mulPose(Axis.YP.rotationDegrees(sway));
        if (!entity.isDeadOrDying() && !entity.isInWater()) {
            poseStack.translate(0.0F, 0.2F, 0.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        }
    }
}

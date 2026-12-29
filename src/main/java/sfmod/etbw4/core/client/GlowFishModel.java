package sfmod.etbw4.core.client;

import net.minecraft.client.model.CodModel;
import net.minecraft.client.model.geom.ModelPart;
import sfmod.etbw4.core.entity.GlowFishEntity;

/**
 * 荧光鱼模型：复用原版鳕鱼骨架（CodModel 泛型为 T extends Entity，可直接换成荧光鱼）。
 * 贴图走 hue-shift 过的荧光青绿 cod.png（32×32 UV 完全匹配）。
 */
public class GlowFishModel extends CodModel<GlowFishEntity> {

    public GlowFishModel(ModelPart root) {
        super(root);
    }
}

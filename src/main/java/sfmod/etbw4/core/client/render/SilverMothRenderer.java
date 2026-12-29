package sfmod.etbw4.core.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import sfmod.etbw4.core.entity.SilverMothEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

/** 银木蝶渲染器：geckolib 占位模型（shadow_troll 几何体），整体缩到蝴蝶尺度。
 *  正式蝶形模型就绪后只需替换 SilverMothModel 资源路径，本类无需改。 */
public class SilverMothRenderer extends GeoEntityRenderer<SilverMothEntity> {

    public SilverMothRenderer(EntityRendererProvider.Context context) {
        super(context, new SilverMothModel());
        // 占位几何体体型巨大：缩到 0.28 倍匹配 0.5×0.4 的碰撞箱
        this.withScale(0.28F);
        this.shadowRadius = 0.3F;
    }
}

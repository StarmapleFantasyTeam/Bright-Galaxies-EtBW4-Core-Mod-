package sfmod.etbw4.core.item;

import net.minecraft.world.item.Item;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * 外星防毒面具（V6.4 毒蚀星）：Curios 饰品（强制依赖 Curios API）。
 *
 * <p>实现 {@link ICurioItem} 使其可装备进任意 Curios 饰品槽位。佩戴后由
 * {@code PlanetEnvHandler} 结算：免疫毒蚀星（Brotia）环境的常驻负面——
 * 剧毒 II / 缓慢 II / 护甲耐久腐蚀。地面毒蚀植被的接触毒为独立机制，
 * 不受面具豁免（环境本身 ≠ 植株触碰）。</p>
 */
public class AlienMaskItem extends Item implements ICurioItem {

    public AlienMaskItem(Properties properties) {
        super(properties);
    }
}

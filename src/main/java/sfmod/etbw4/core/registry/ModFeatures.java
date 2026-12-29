package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.world.feature.BrotiaPlantFeature;
import sfmod.etbw4.core.world.feature.SaleiaEcologyFeature;

/** 世界生成特征注册表（V6.4：毒蚀星植被散布 / V2.5：萨莱娅生态散布）。 */
public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, Etbw4Core.MODID);

    public static final DeferredHolder<Feature<?>, BrotiaPlantFeature> BROTIA_PLANT =
            FEATURES.register("brotia_plant", BrotiaPlantFeature::new);

    /** 萨莱娅星生态散布（6 群系骨架）：单特性按群系程序化生成签名资源。 */
    public static final DeferredHolder<Feature<?>, SaleiaEcologyFeature> SALEIA_ECOLOGY =
            FEATURES.register("saleia_ecology", SaleiaEcologyFeature::new);

    /** 灼焰星岩浆湖（全地形散布，最大直径 80 格；细胞级确定性跨区块生成）。 */
    public static final DeferredHolder<Feature<?>, sfmod.etbw4.core.world.feature.KausiaLavaLakeFeature> KAUSIA_LAVA_LAKE =
            FEATURES.register("kausia_lava_lake", sfmod.etbw4.core.world.feature.KausiaLavaLakeFeature::new);

    /** 火山地形（火山岩锥体 + 火山口恒为岩浆；细胞级确定性跨区块生成）。 */
    public static final DeferredHolder<Feature<?>, sfmod.etbw4.core.world.feature.KausiaVolcanoFeature> KAUSIA_VOLCANO =
            FEATURES.register("kausia_volcano", sfmod.etbw4.core.world.feature.KausiaVolcanoFeature::new);

    /** 灼焰星新群系小岩浆湖（烈焰平原/灰烬森林专属；不规则浅池，岩浆面 18~34 格上限）。 */
    public static final DeferredHolder<Feature<?>, sfmod.etbw4.core.world.feature.KausiaSmallLavaLakeFeature> KAUSIA_SMALL_LAVA_LAKE =
            FEATURES.register("kausia_small_lava_lake", sfmod.etbw4.core.world.feature.KausiaSmallLavaLakeFeature::new);

    /** 熔原群系专属：熔雾间歇泉散布（顶部气孔贴图；9~20s 喷发火焰 5s；仅熔原生成）。 */
    public static final DeferredHolder<Feature<?>, sfmod.etbw4.core.world.feature.KausiaGeyserFeature> KAUSIA_GEYSER =
            FEATURES.register("kausia_geyser", sfmod.etbw4.core.world.feature.KausiaGeyserFeature::new);

    /** 灰烬森林植被（烈焰枯树枝 + 炎烬木枯树；装饰性特征，仅灰烬森林群系）。 */
    public static final DeferredHolder<Feature<?>, sfmod.etbw4.core.world.feature.KausiaAshEcologyFeature> KAUSIA_ASH_ECOLOGY =
            FEATURES.register("kausia_ash_ecology", sfmod.etbw4.core.world.feature.KausiaAshEcologyFeature::new);

    private ModFeatures() {
    }
}

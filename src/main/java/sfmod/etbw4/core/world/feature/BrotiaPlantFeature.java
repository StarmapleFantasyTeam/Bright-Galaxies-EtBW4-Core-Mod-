package sfmod.etbw4.core.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModBlocks;

/**
 * 毒蚀星剧毒植被散布特征（V6.4）：在群系地表之上散布「紫色藤蔓 / 紫色孢簇 / 绿色疫蔓」。
 *
 * <p>由 {@code data/etbw4/worldgen/configured_feature/brotia_plant.json} +
 * {@code placed_feature/brotia_plant.json}（in_square + heightmap(MOTION_BLOCKING) + count）
 * 驱动：每个放置点在本特征内于其地表正上方放一株植物，紫色为主、绿色为辅，
 * 其中孢簇与疫蔓带毒（与腐化飞龙同款 {@code MobEffects.POISON}），藤蔓安全。</p>
 */
public final class BrotiaPlantFeature extends Feature<NoneFeatureConfiguration> {

    public BrotiaPlantFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos pos = context.origin();          // XZ 已 in_square，Y 已 = MOTION_BLOCKING 地表

        BlockState ground = level.getBlockState(pos);
        if (ground.isAir() || !ground.canOcclude()) {
            return false;                          // 必须落在实心地表（毒蚀星岩石）上
        }
        BlockPos plantPos = pos.above();
        BlockState at = level.getBlockState(plantPos);
        if (!at.isAir() && !at.is(Blocks.WATER)) {
            return false;                          // 目标格需为空（或水面之上）
        }

        Block plant = pickPlant(random);
        level.setBlock(plantPos, plant.defaultBlockState(), 2);
        return true;
    }

    /** 紫色（藤蔓 / 孢簇）占多数，绿色（疫蔓）为辅。 */
    private static Block pickPlant(RandomSource random) {
        double r = random.nextDouble();
        if (r < 0.40) return ModBlocks.BROTIA_TENDRIL.get();   // 紫色藤蔓（安全）
        if (r < 0.75) return ModBlocks.BROTIA_SPORE.get();     // 紫色孢簇（带毒）
        return ModBlocks.BROTIA_BLIGHT.get();                  // 绿色疫蔓（带毒）
    }
}

package sfmod.etbw4.core.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModBlocks;

/**
 * 灰烬森林 · 植被特征（V8 灼焰星生态拆分）。
 *
 * <p>灰烬森林两种生成物，全部为<b>装饰性特征</b>（纯氛围、无交互、掉落走方块本体）：</p>
 * <ul>
 *   <li><b>烈焰枯树枝</b>（高频）：地表 1~3 格的散乱断枝，贴近"灰烬风暴扫过后的残骸"氛围；</li>
 *   <li><b>炎烬木枯树</b>（低频）：4~6 格树干 + 1~2 根侧枝的立枯树形态，灰烬森林独有
 *       树木品种。贴图占位阶段不带树叶（叶子贴图未绘制），未来补叶时在此扩展。</li>
 * </ul>
 *
 * <p>两个形态由 placed_feature 分频控制：枯枝 placed 高 count、枯树 placed 加
 * rarity_filter。本类按 config 无参（NoneFeatureConfiguration），形态随机。</p>
 */
public final class KausiaAshEcologyFeature extends Feature<NoneFeatureConfiguration> {

    public KausiaAshEcologyFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource random = ctx.random();
        BlockPos origin = ctx.origin();

        int x = origin.getX() + random.nextInt(16) - 8;
        int z = origin.getZ() + random.nextInt(16) - 8;
        int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
        BlockPos base = new BlockPos(x, surfaceY, z).above();

        // 落点必须是灰烬森林草方块，避免生成在岩浆湖里或悬空
        if (!level.getBlockState(base.below()).is(ModBlocks.KAUSIA_ASH_FOREST_GRASS.get())) {
            return false;
        }

        // 30% 概率生成枯树（placed 层再叠 rarity_filter 双重控频），否则小枯枝
        if (random.nextFloat() < 0.30f) {
            return placeDeadTree(level, random, base);
        }
        return placeDeadBranch(level, random, base);
    }

    /** 烈焰枯树枝：1~3 格立柱 + 30% 概率一根侧向断枝。 */
    private boolean placeDeadBranch(WorldGenLevel level, RandomSource random, BlockPos base) {
        int h = 1 + random.nextInt(3);
        for (int i = 0; i < h; i++) {
            level.setBlock(base.above(i), ModBlocks.KAUSIA_ASH_WOOD.get().defaultBlockState(), 3);
        }
        if (random.nextFloat() < 0.30f) {
            // 侧向断枝：从顶部向随机水平方向伸 1 格
            int[] dir = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}[random.nextInt(4)];
            BlockPos tip = base.above(h - 1).offset(dir[0], 0, dir[1]);
            level.setBlock(tip, ModBlocks.KAUSIA_ASH_WOOD.get().defaultBlockState(), 3);
        }
        return true;
    }

    /** 炎烬木枯树：4~6 格树干 + 1~2 根侧枝（无叶，占位阶段形态）。 */
    private boolean placeDeadTree(WorldGenLevel level, RandomSource random, BlockPos base) {
        int h = 4 + random.nextInt(3);
        for (int i = 0; i < h; i++) {
            level.setBlock(base.above(i), ModBlocks.KAUSIA_ASH_WOOD.get().defaultBlockState(), 3);
        }
        int branches = 1 + random.nextInt(2);
        for (int b = 0; b < branches; b++) {
            // 侧枝从树干中上段伸出，水平 1~2 格 + 端头向上 1 格
            int attachY = h / 2 + random.nextInt(Math.max(1, h - h / 2));
            int[] dir = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}[random.nextInt(4)];
            BlockPos arm = base.above(attachY);
            int len = 1 + random.nextInt(2);
            for (int i = 1; i <= len; i++) {
                level.setBlock(arm.offset(dir[0] * i, 0, dir[1] * i),
                        ModBlocks.KAUSIA_ASH_WOOD.get().defaultBlockState(), 3);
            }
            level.setBlock(arm.offset(dir[0] * len, 1, dir[1] * len),
                    ModBlocks.KAUSIA_ASH_WOOD.get().defaultBlockState(), 3);
        }
        return true;
    }
}

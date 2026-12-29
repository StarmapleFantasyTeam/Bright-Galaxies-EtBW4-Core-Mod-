package sfmod.etbw4.core.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModBlocks;

/**
 * 萨莱娅星生态散布特征（6 大群系骨架，V2.5 §3）：单特性按放置点所在群系程序化生成
 * 该群系的签名资源（树 / 草 / 花 / 晶岩 / 蘑菇）。由 6 个 placed_feature 以不同 count
 * 驱动，复用 in_square + heightmap(MOTION_BLOCKING) 套路（同 {@link BrotiaPlantFeature}）。
 *
 * <p>本类仅承载"骨架"资源散布；光屑堆、荧光水、琉璃蘑菇 5 秒水源等<b>交互机制</b>留待下一轮，
 * 其群系归属已在此预留（银树森林 / 萤火花海 / 琉璃蘑菇林）。</p>
 */
public final class SaleiaEcologyFeature extends Feature<NoneFeatureConfiguration> {

    public SaleiaEcologyFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos pos = context.origin();              // Y 已 = MOTION_BLOCKING 地表

        BlockState ground = level.getBlockState(pos);
        if (ground.isAir() || !ground.canOcclude()) {
            return false;                            // 必须落在实心地表（萨莱娅晶体岩）上
        }
        BlockPos plantPos = pos.above();
        BlockState at = level.getBlockState(plantPos);
        if (!at.isAir() && !at.is(Blocks.WATER)) {
            return false;
        }

        ResourceKey<Biome> biomeKey = level.getBiome(pos).unwrapKey().orElse(null);
        if (biomeKey == null) return false;
        String id = biomeKey.location().getPath();

        switch (id) {
            case "saleia_azure"  -> placeAzure(level, plantPos, random);
            case "saleia_amber"  -> placeAmber(level, plantPos, random);
            case "saleia_silver" -> placeSilver(level, plantPos, random);
            case "saleia_verdant"-> placeVerdant(level, plantPos, random);
            case "saleia_firefly"-> placeFirefly(level, plantPos, random);
            case "saleia_glass"  -> placeGlass(level, plantPos, random);
            default -> { /* 未知群系：不生成 */ }
        }
        return true;
    }

    // ---- 蓝影山：蓝影晶岩（发光）/ 蓝影草 ----
    private void placeAzure(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.45f) {
            setIfAir(level, p, ModBlocks.AZURE_CRYSTAL_ROCK.get());
        } else {
            setIfAir(level, p, ModBlocks.AZURE_GRASS.get());
        }
    }

    // ---- 金琥珀平原：琥珀树 / 金琥珀草 ----
    private void placeAmber(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.25f) {
            tree(level, p, r, ModBlocks.AMBER_LOG.get(), ModBlocks.AMBER_LEAVES.get(), 4, 7);
        } else {
            setIfAir(level, p, ModBlocks.AMBER_GRASS.get());
        }
    }

    // ---- 银树森林：银树 + 地面银光屑堆（V2.5 §4.1：破坏虫屑堆触发银木蝶）----
    private void placeSilver(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.55f) {
            tree(level, p, r, ModBlocks.SILVER_LOG.get(), ModBlocks.SILVER_LEAVES.get(), 5, 9);
        } else if (r.nextFloat() < 0.35f) {
            // 银树脚下散落 1~3 层光屑堆（世界生成期静态；夜间飘落天气可再补）
            BlockPos ground = p.below();
            if (level.getBlockState(ground).canOcclude()) {
                int layers = 1 + r.nextInt(3);
                level.setBlock(p, ModBlocks.SILVER_GLITTER.get().defaultBlockState()
                        .setValue(sfmod.etbw4.core.block.SilverGlitterHeapBlock.LAYERS, layers), 2);
            }
        }
    }

    // ---- 繁花密林：致密树 / 稀有草药 ----
    private void placeVerdant(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.40f) {
            tree(level, p, r, ModBlocks.DENSE_LOG.get(), ModBlocks.DENSE_LEAVES.get(), 5, 8);
        } else {
            setIfAir(level, p, ModBlocks.RARE_HERB.get());
        }
    }

    // ---- 萤火花海：萤火花（荧光水湖机制下轮）----
    private void placeFirefly(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.12f) {
            tree(level, p, r, ModBlocks.SILVER_LOG.get(), ModBlocks.SILVER_LEAVES.get(), 4, 6);
        } else {
            setIfAir(level, p, ModBlocks.FIREFLY_FLOWER.get());
        }
    }

    // ---- 琉璃蘑菇林：琉璃蘑菇（5 秒水源机制下轮）----
    private void placeGlass(WorldGenLevel level, BlockPos p, RandomSource r) {
        if (r.nextFloat() < 0.30f) {
            // 偶发双格：茎 + 盖
            setIfAir(level, p, ModBlocks.GLASS_STEM.get());
            setIfAir(level, p.above(), ModBlocks.GLASS_MUSHROOM.get());
        } else {
            setIfAir(level, p, ModBlocks.GLASS_MUSHROOM.get());
        }
    }

    // ---- 通用：原木树干 + 树叶团块 ----
    private void tree(WorldGenLevel level, BlockPos base, RandomSource r,
                      Block log, Block leaves, int hMin, int hMax) {
        int h = hMin + r.nextInt(hMax - hMin + 1);
        for (int i = 0; i < h; i++) {
            setIfAir(level, base.above(i), log);
        }
        BlockPos top = base.above(h);
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (Math.abs(dx) + Math.abs(dz) + Math.abs(dy) > 3) continue;
                    BlockPos fp = top.offset(dx, dy, dz);
                    BlockState s = level.getBlockState(fp);
                    if (s.isAir() || s.canBeReplaced()) {
                        level.setBlock(fp, leaves.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private void setIfAir(WorldGenLevel level, BlockPos p, Block block) {
        BlockState s = level.getBlockState(p);
        if (s.isAir() || s.canBeReplaced()) {
            level.setBlock(p, block.defaultBlockState(), 2);
        }
    }
}

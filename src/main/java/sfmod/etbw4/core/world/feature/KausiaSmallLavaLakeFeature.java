package sfmod.etbw4.core.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;
import sfmod.etbw4.core.registry.ModBlocks;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 灼焰星 · 新群系小岩浆湖（烈焰平原 / 灰烬森林专属；V8 灼焰星生态拆分）。
 *
 * <p><b>与主群系细胞型岩浆湖（KausiaLavaLakeFeature）的关系</b>：主群系的细胞型
 * 岩浆湖/岩浆河/火山保持现状、完全不动；本特征只挂在烈焰平原与灰烬森林两个新群系，
 * 呈现<b>原版主世界式的岩浆池</b>效果。</p>
 *
 * <p><b>§207 改版：替换地表层，不再往上加</b>——旧版把岩浆放在
 * {@code getHeight(...)}（地表上方一格）造成「抬高的盆座」观感；新版取
 * {@code getHeight(...) - 1}（地表实体层）为基准面，岩浆<b>替换</b>地表层并向
 * 下挖出渐浅碗形，池缘一圈基底岩<b>替换</b>地表块收边（与原版湖同类结构），
 * 不再向上堆叠。</p>
 *
 * <p><b>尺寸口径</b>：单池岩浆面格数约 18~34 格（用户定稿）。不规则椭圆盘：
 * 半径 rx/rz 各 2~3 独立随机，再乘 0.78~1.22 位置噪声扰动形成参差边缘。</p>
 *
 * <p><b>§207 群系边界完整化</b>：落点约束在区块内部（局部 5~10），池体最大外延
 * 半径 3 + 池缘收边 1 = 4 格 &lt; 余量 5 格 → 池体（含收边）完整落在本区块内，
 * 不依赖对邻区块的跨界写入（FEATURES 阶段写入半径仅 1 区块），彻底杜绝
 * 跨区块 / 跨群系交界处的截断；群系外侧自然也不会多生成新的池。</p>
 */
public final class KausiaSmallLavaLakeFeature extends Feature<NoneFeatureConfiguration> {

    /** 岩浆面目标格数下限（用户定稿 18）。 */
    private static final int MIN_SURFACE = 18;
    /** 岩浆面目标格数上限（用户定稿 34）。 */
    private static final int MAX_SURFACE = 34;
    /** 落点在区块内的最小边距（格）：> 池体最大外延 4。 */
    private static final int CHUNK_MARGIN = 5;

    public KausiaSmallLavaLakeFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource random = ctx.random();
        BlockPos origin = ctx.origin();
        int chunkX = origin.getX() >> 4;
        int chunkZ = origin.getZ() >> 4;

        // 落点约束在区块内部（局部 5~10）：池体含收边完整落在本区块，
        // 任何群系边界都先生成完整，不截断
        int x = (chunkX << 4) + CHUNK_MARGIN + random.nextInt(16 - CHUNK_MARGIN * 2);
        int z = (chunkZ << 4) + CHUNK_MARGIN + random.nextInt(16 - CHUNK_MARGIN * 2);
        int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
        if (groundY < level.getMinBuildHeight() + 3) {
            return false;
        }

        // 不规则椭圆盘：rx/rz 各 2~3，列半径受位置噪声扰动（参差边缘）
        int rx = 2 + random.nextInt(2);
        int rz = 2 + random.nextInt(2);
        int depth = 1 + random.nextInt(3); // 中心挖深 1~3 层

        List<BlockPos> lavaCells = new ArrayList<>();
        Set<Long> lavaKeys = new HashSet<>();
        for (int dx = -rx; dx <= rx; dx++) {
            for (int dz = -rz; dz <= rz; dz++) {
                double nx = dx / (double) rx;
                double nz = dz / (double) rz;
                double dist = Math.sqrt(nx * nx + nz * nz);
                // 位置噪声：按列坐标确定性扰动，让边缘参差而非规则椭圆
                double wobble = (Math.sin(dx * 31.7 + dz * 17.3) * 0.5
                        + Math.sin(dx * 11.1 - dz * 23.9) * 0.5) * 0.22;
                if (dist + wobble > 1.0) {
                    continue;
                }
                BlockPos p = new BlockPos(x + dx, groundY, z + dz);
                lavaCells.add(p);
                lavaKeys.add(BlockPos.asLong(p.getX(), groundY, p.getZ()));
            }
        }

        // 尺寸封顶：若扰动后超出 18~34 区间，按参数自然裁剪（最多保留上限格数）
        if (lavaCells.size() > MAX_SURFACE) {
            lavaCells = lavaCells.subList(0, MAX_SURFACE);
            lavaKeys.clear();
            for (BlockPos p : lavaCells) {
                lavaKeys.add(BlockPos.asLong(p.getX(), groundY, p.getZ()));
            }
        }
        if (lavaCells.size() < MIN_SURFACE / 2) {
            return false; // 形态过碎，放弃本次生成
        }

        // 碗形池体：岩浆替换地表层并向下渐浅挖空，盆底用维度基底岩衬砌
        for (BlockPos p : lavaCells) {
            // 该列实际地表（地形起伏时取较低者，岩浆不悬空、山侧则嵌入坡体）
            int colY = Math.min(groundY,
                    level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, p.getX(), p.getZ()) - 1);
            int dCenter = Math.max(Math.abs(p.getX() - x), Math.abs(p.getZ() - z));
            int colDepth = Math.max(1, depth - dCenter / 2);

            // 清掉池面上方的地表饰层（草 / 花等），露出完整岩浆面
            for (int dy = 1; dy <= 2; dy++) {
                BlockPos above = new BlockPos(p.getX(), colY + dy, p.getZ());
                if (!level.getBlockState(above).isAir()) {
                    level.setBlock(above, Blocks.AIR.defaultBlockState(), 3);
                }
            }
            // 挖坑：岩浆替换地表实体层（替换而非往上加）
            for (int dy = 0; dy <= colDepth; dy++) {
                BlockPos target = new BlockPos(p.getX(), colY - dy, p.getZ());
                if (dy == colDepth) {
                    // 盆底衬砌：维度基底岩
                    level.setBlock(target, ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 3);
                } else {
                    level.setBlock(target, Blocks.LAVA.defaultBlockState(), 3);
                }
            }
        }

        // 池缘收边：一圈基底岩替换地表块（与原版湖的石头围堤同构，不再抬升）
        for (BlockPos p : lavaCells) {
            for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int nx = p.getX() + dir[0];
                int nz = p.getZ() + dir[1];
                if (lavaKeys.contains(BlockPos.asLong(nx, groundY, nz))) {
                    continue;
                }
                int rimY = Math.min(groundY,
                        level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, nx, nz) - 1);
                BlockPos rim = new BlockPos(nx, rimY, nz);
                if (!level.getBlockState(rim).isAir()) {
                    level.setBlock(rim, ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 3);
                }
            }
        }
        return true;
    }
}

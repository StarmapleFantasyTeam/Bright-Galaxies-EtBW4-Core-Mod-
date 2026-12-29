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

/**
 * 灼焰星 · 火山地形（V7.0 §四）：火山岩锥体，<b>火山口始终被岩浆填满</b>。
 *
 * <p><b>跨区块确定性</b>：同 {@link KausiaLavaLakeFeature}——世界按 160×160 格细胞
 * 划分（55% 细胞成火山），底面半径 12-20、锥高 16-28；每个区块只画
 * "当前区块 ∩ 火山圆底"的一份，由细胞种子保证相邻区块接缝对齐。</p>
 *
 * <p>结构：火山岩锥体（坡度 1.4 次幂曲线）；火山口半径 = 底半径 × 0.3，
 * 口内削平成坑并灌满岩浆源（顶部 2 层）；口沿一圈抬升的火山岩火山环。
 * 火山岩挖掘掉落火山碎片（既有 loot_table）。</p>
 */
public final class KausiaVolcanoFeature extends Feature<NoneFeatureConfiguration> {

    /** 细胞边长（格）：10 区块 = 160 格。 */
    private static final int CELL = 160;

    public KausiaVolcanoFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        int cx = context.origin().getX() >> 4;
        int cz = context.origin().getZ() >> 4;
        long seed = level.getSeed();

        int cellX0 = (cx << 4) / CELL;
        int cellZ0 = (cz << 4) / CELL;
        for (int cellX = cellX0 - 1; cellX <= cellX0 + 1; cellX++) {
            for (int cellZ = cellZ0 - 1; cellZ <= cellZ0 + 1; cellZ++) {
                VolcanoSpec spec = specFor(cellX, cellZ, seed);
                if (spec == null) {
                    continue;
                }
                // §207 群系边界完整化：只有火山底面与当前区块相交时才做群系判定，
                // 避免 getBiome 触及 FEATURES 阶段可达半径（8 区块）之外的区块；
                // 判定为纯位置函数，任何区块算出一致 → 跨区块接缝对齐。
                if (!intersectsChunk(spec, cx, cz)) {
                    continue;
                }
                // 火山心必须落在主群系（kausia_biome）：主群系湖/火山不在新群系
                // 内"播种"新火山，但跨界火山由邻群系区块补画（JSON 已同步挂载），
                // 交界处的火山完整生成、不再截断。
                if (!isKausiaMainBiome(level, spec.cx, spec.cz, cx, cz)) {
                    continue;
                }
                fillChunkPart(level, spec, cx, cz);
            }
        }
        return true;
    }

    /** 火山底面包围盒是否与当前区块相交（半径 +2 冗余）。 */
    private static boolean intersectsChunk(VolcanoSpec spec, int cx, int cz) {
        int minX = cx << 4, maxX = minX + 15;
        int minZ = cz << 4, maxZ = minZ + 15;
        int r = spec.radius + 2;
        return spec.cx + r >= minX && spec.cx - r <= maxX
                && spec.cz + r >= minZ && spec.cz - r <= maxZ;
    }

    /** 群系判定：指定列是否为主群系（kausia_biome）。
     *  【14088】采样点钳制到当前区块内 + 异常兜底，杜绝 FEATURES 阶段越界读
     *  未生成区块抛 IllegalStateException → 集成服务端失败区块重放 → 存档卡死。 */
    private static boolean isKausiaMainBiome(WorldGenLevel level, int x, int z,
                                             int chunkX, int chunkZ) {
        int minX = (chunkX << 4) + 1, maxX = (chunkX << 4) + 14;
        int minZ = (chunkZ << 4) + 1, maxZ = (chunkZ << 4) + 14;
        int sx = Math.max(minX, Math.min(maxX, x));
        int sz = Math.max(minZ, Math.min(maxZ, z));
        try {
            int surfaceY = Math.max(level.getMinBuildHeight() + 1,
                    level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, sx, sz) - 1);
            return level.getBiome(new BlockPos(sx, surfaceY, sz))
                    .unwrapKey()
                    .map(key -> "kausia_biome".equals(key.location().getPath()))
                    .orElse(false);
        } catch (RuntimeException e) {
            return false;
        }
    }

    /** 细胞 → 火山规格（确定性；未成火山返回 null）。 */
    private VolcanoSpec specFor(int cellX, int cellZ, long seed) {
        RandomSource random = RandomSource.create(seed
                ^ (cellX * 0x9E37_79B9L) ^ (cellZ * 0x85EB_CA77L) ^ 0x5A5A_5A5AL);
        if (random.nextFloat() > 0.55f) {
            return null; // 45% 细胞无火山
        }
        int margin = 24;
        int cx = cellX * CELL + margin + random.nextInt(CELL - margin * 2);
        int cz = cellZ * CELL + margin + random.nextInt(CELL - margin * 2);
        int radius = 12 + random.nextInt(9);   // 底半径 12-20
        int height = 16 + random.nextInt(13);  // 锥高 16-28
        return new VolcanoSpec(cx, cz, radius, height);
    }

    /** 只写当前区块范围内的火山柱。 */
    private void fillChunkPart(WorldGenLevel level, VolcanoSpec spec, int cx, int cz) {
        int minX = cx << 4, maxX = minX + 15;
        int minZ = cz << 4, maxZ = minZ + 15;
        int craterR = Math.max(2, Math.round(spec.radius * 0.30f));
        int rimR = craterR + 2;
        float craterFloorH = spec.height * 0.45f;

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                int dx = x - spec.cx;
                int dz = z - spec.cz;
                float dist = (float) Math.sqrt(dx * dx + dz * dz);
                if (dist > spec.radius + 1.5f) {
                    continue;
                }
                int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
                if (surfaceY < level.getMinBuildHeight() + 2) {
                    continue;
                }
                int maxY = level.getMaxBuildHeight() - 2;

                if (dist < craterR) {
                    // —— 火山口内部：削平 + 岩浆池（顶部 2 层岩浆源，口内始终是岩浆）——
                    int poolTop = surfaceY + Math.round(craterFloorH);
                    int coneTop = poolTop - 2;
                    fillColumn(level, x, z, surfaceY + 1, Math.min(coneTop, maxY),
                            ModBlocks.VOLCANIC_ROCK.get().defaultBlockState());
                    for (int y = Math.min(coneTop + 1, maxY); y <= Math.min(poolTop, maxY); y++) {
                        level.setBlock(new BlockPos(x, y, z), Blocks.LAVA.defaultBlockState(), 2);
                    }
                } else if (dist < rimR) {
                    // —— 火山口环：口沿抬升 ——
                    float rimBoost = (rimR - dist) * 1.2f;
                    int top = surfaceY + Math.round(Math.max(craterFloorH + rimBoost,
                            spec.height * coneProfile(dist, spec.radius)));
                    fillColumn(level, x, z, surfaceY + 1, Math.min(top, maxY),
                            ModBlocks.VOLCANIC_ROCK.get().defaultBlockState());
                } else {
                    // —— 锥体：1.4 次幂坡度曲线 ——
                    int top = surfaceY + Math.round(spec.height * coneProfile(dist, spec.radius));
                    fillColumn(level, x, z, surfaceY + 1, Math.min(top, maxY),
                            ModBlocks.VOLCANIC_ROCK.get().defaultBlockState());
                }
            }
        }
    }

    /** 锥体剖面：锥底 1.0 → 锥顶 0.0（1.4 次幂）。 */
    private float coneProfile(float dist, int radius) {
        float t = Math.max(0f, 1f - dist / radius);
        return (float) Math.pow(t, 1.4);
    }

    /** 从 y0 到 y1（含）填充方块。 */
    private void fillColumn(WorldGenLevel level, int x, int z, int y0, int y1,
                            net.minecraft.world.level.block.state.BlockState state) {
        for (int y = y0; y <= y1; y++) {
            level.setBlock(new BlockPos(x, y, z), state, 2);
        }
    }

    /** 火山规格。 */
    private record VolcanoSpec(int cx, int cz, int radius, int height) {
    }
}

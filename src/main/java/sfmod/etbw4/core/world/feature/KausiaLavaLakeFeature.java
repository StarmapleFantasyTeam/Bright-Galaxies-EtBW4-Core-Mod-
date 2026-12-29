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
import java.util.List;

/**
 * 灼焰星 · 岩浆湖 + 弧线峡谷岩浆河地形（V7.1 §14.5 湖 / V7.4 河）。
 *
 * <p><b>跨区块确定性</b>：世界按 192×192 格细胞划分，每细胞由种子决定"是否成湖 /
 * 湖心 / 半径"。湖心 = 细胞中心 ± 10 格抖动，半径上限 38——相邻细胞湖心最小间距
 * 192−20=172 格，故<b>任意两湖边界间隔 ≥ 172−38−38 = 96 格</b>（≥80 ✓）；
 * 成湖概率 75%。半径加权：70% 小湖 4-10、25% 中湖 11-20、5% 巨湖 21-38。</p>
 *
 * <p><b>球状湖体</b>：地表岩浆面 + 星球专属石头（kausia_stone）围堤；湖体往下按球冠
 * 剖面加深 D·√(1−(d/r)²)，中心 5-12 层，盆底衬星球专属石头。
 * 火山岩（volcanic_rock）只属于真火山（KausiaVolcanoFeature），岩浆湖/岩浆河
 * 一律用维度自然生成的普通石头。</p>
 *
 * <p><b>弧线峡谷岩浆河（V7.4）</b>：相邻两湖之间按二次贝塞尔弧线连一条岩浆河，
 * 控制点法向偏移 bend×弦长（bend 由种子确定性取 0.16~0.32、正负随机），
 * 河流绕弧而非直线。横截面做<b>不规则 U 型峡谷</b>而非纯垂直挖坑：
 * 河心（直径 ≤6 格）岩浆面下沉 2 层形成河槽，外圈星球专属石头河岸斜坡，最外为
 * <b>不规则峡谷岩壁</b>——逐列位置噪声决定壁高（1~3 层错落）、壁缘位置
 * （±1.2 格参差）、壁根下扎（1~2 层），星球专属石头为主偶混火山灰石 →
 * 侧壁高低起伏、边缘不齐、壁体扎根，呈现真实峡谷的粗粝纵深感。河两端跳过湖体，
 * 不与球冠剖面冲突。河流只连右邻/下邻细胞避免重复，确定性种子保证跨区块接缝对齐。</p>
 */
public final class KausiaLavaLakeFeature extends Feature<NoneFeatureConfiguration> {

    /** 细胞边长（格）：12 区块 = 192 格。 */
    private static final int CELL = 192;
    /** 湖心抖动幅度（±格）。 */
    private static final int JITTER = 10;
    /** 最大半径。 */
    private static final int MAX_RADIUS = 38;
    /** 湖间最小边界间隔（格）——CELL−2×JITTER−2×MAX_RADIUS = 96 ≥ 80。 */
    public static final int MIN_BOUNDARY_GAP = 96;
    /** 最深/最浅湖深（层）。 */
    private static final int DEPTH_MIN = 5;
    private static final int DEPTH_MAX = 12;
    /** 巨湖概率权重分界。 */
    private static final float SMALL_CUT = 0.70f;
    private static final float MID_CUT = 0.95f;

    // —— 岩浆河参数 ——
    /** 河心岩浆半径（格）：直径 5 格，满足"最宽 ≤6 格"。 */
    private static final double RIVER_CORE = 2.5;
    /** 河岸斜坡外缘半径（格）。 */
    private static final double RIVER_BANK = 4.0;
    /** 峡谷壁外缘半径（格）。 */
    private static final double RIVER_WALL = 6.0;
    /** 连河两湖的最小边界间隔（格）——用户要求 ≥80。 */
    private static final int RIVER_MIN_GAP = 80;
    /** 河床岩浆下沉层数（格）——河心低于地表形成河槽。 */
    private static final int RIVER_DEPTH = 2;
    /** 峡谷壁抬高层数（格）——侧壁高于地表形成纵深。 */
    private static final int WALL_HEIGHT = 2;

    public KausiaLavaLakeFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        int cx = context.origin().getX() >> 4;   // 当前生成区块坐标
        int cz = context.origin().getZ() >> 4;
        long seed = level.getSeed();

        int cellX0 = (cx << 4) / CELL;
        int cellZ0 = (cz << 4) / CELL;
        // 收集 ±1 细胞的湖（湖体不越出本细胞，扫 ±1 兜底参数调整）
        List<CellLake> lakes = new ArrayList<>();
        for (int cellX = cellX0 - 1; cellX <= cellX0 + 1; cellX++) {
            for (int cellZ = cellZ0 - 1; cellZ <= cellZ0 + 1; cellZ++) {
                LakeSpec spec = specFor(cellX, cellZ, seed);
                if (spec == null) {
                    continue;
                }
                // §207 群系边界完整化：湖心必须落在主群系（kausia_biome）才"播种"；
                // 主群系湖不在新群系内生成新湖，但跨界湖体由邻群系区块补画
                // （JSON 已同步挂载本特征），交界处的湖完整生成、不再截断。
                // 【14088 修复】群系判定采样点钳制到当前区块内，绝不再读远处湖心列。
                if (!isKausiaMainBiome(level, spec.cx, spec.cz, cx, cz)) {
                    continue;
                }
                lakes.add(new CellLake(cellX, cellZ, spec));
                fillChunkPart(level, spec, cx, cz);
            }
        }
        // 岩浆河：每个湖只连右邻 / 下邻，避免同一对画两次
        for (CellLake a : lakes) {
            CellLake right = findLake(lakes, a.cellX + 1, a.cellZ);
            if (right != null) {
                drawRiver(level, a, right, cx, cz, seed);
            }
            CellLake down = findLake(lakes, a.cellX, a.cellZ + 1);
            if (down != null) {
                drawRiver(level, a, down, cx, cz, seed);
            }
        }
        return true;
    }

    private CellLake findLake(List<CellLake> lakes, int cellX, int cellZ) {
        for (CellLake lake : lakes) {
            if (lake.cellX == cellX && lake.cellZ == cellZ) {
                return lake;
            }
        }
        return null;
    }

    /** 细胞 → 湖规格（确定性；无湖返回 null）。 */
    private LakeSpec specFor(int cellX, int cellZ, long seed) {
        RandomSource random = RandomSource.create(seed
                ^ (cellX * 0x51ED_270BL) ^ (cellZ * 0x2545_F491L));
        if (random.nextFloat() > 0.75f) {
            return null; // 25% 细胞无湖
        }
        int cx = cellX * CELL + CELL / 2 - JITTER + random.nextInt(JITTER * 2 + 1);
        int cz = cellZ * CELL + CELL / 2 - JITTER + random.nextInt(JITTER * 2 + 1);
        float roll = random.nextFloat();
        int radius;
        if (roll < SMALL_CUT) {
            radius = 4 + random.nextInt(7);
        } else if (roll < MID_CUT) {
            radius = 11 + random.nextInt(10);
        } else {
            radius = 21 + random.nextInt(MAX_RADIUS - 21 + 1);
        }
        return new LakeSpec(cx, cz, radius);
    }

    /**
     * §207 群系判定：湖心所在细胞是否应在本区块"播种"（主群系 kausia_biome）。
     *
     * <p><b>14088 卡死修复</b>：原实现直接对湖心 {@code (x,z)} 采样
     * {@code getHeight(WORLD_SURFACE_WG)}。湖心最远可距当前区块 ~121 格（≈8 区块），
     * 而 FEATURES 阶段 {@code WorldGenRegion} 只能读取已生成的有限邻域；采样远处列
     * 会抛 {@code IllegalStateException: Requested chunk unavailable during world
     * generation}。集成服务端主线程反复重放该失败区块 → 整个存档 TPS 归零、指令/
     * 聊天/存档全部卡死（用户实测"传送灼焰星后彻底卡死"）。</p>
     *
     * <p>修法：把高度/群系采样的世界坐标<b>钳制到当前区块 16×16 范围内</b>
     * （该范围在 FEATURES 阶段一定已生成、高度图可用）。群系尺度远大于区块，
     * 当前区块内任一点的代表群系即可稳定判定该细胞是否主群系；判定仍是纯位置
     * 函数（由细胞种子 + 维度群系分布决定），跨区块接缝保持一致。</p>
     *
     * <p>另加兜底：任何世界生成异常都返回 {@code false} 跳过该湖，绝不让异常冒泡
     * 到主线程——宁可少生成一个湖，也不能再让整个存档卡死。</p>
     */
    private static boolean isKausiaMainBiome(WorldGenLevel level, int x, int z,
                                             int chunkX, int chunkZ) {
        // 钳制到当前区块内部（离边缘留 1 格，规避邻块高度图边界）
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
            // 兜底：世界生成阶段任何越界/缺块异常都视为"非本群系"，跳过该湖，
            // 保证主线程绝不因单个地物异常陷入失败区块重放 → 存档卡死。
            return false;
        }
    }

    /** 最大深度：半径 4→5 层、38→12 层。 */
    private static int maxDepth(int radius) {
        float t = (radius - 4f) / (MAX_RADIUS - 4f);
        return DEPTH_MIN + Math.round((DEPTH_MAX - DEPTH_MIN) * t);
    }

    /** 球冠剖面深度：到湖心 d 处的湖深 = D·√(1−(d/r)²)，边缘 ≥1 层。 */
    private static int depthAt(int dist2, int r, int depthMax) {
        float ratio = 1.0f - (float) dist2 / ((float) r * r);
        if (ratio < 0f) {
            return 0;
        }
        return Math.max(1, Math.round(depthMax * (float) Math.sqrt(ratio)));
    }

    /** 只写当前区块范围内的湖体部分。 */
    private void fillChunkPart(WorldGenLevel level, LakeSpec spec, int cx, int cz) {
        int minX = cx << 4, maxX = minX + 15;
        int minZ = cz << 4, maxZ = minZ + 15;
        int r = spec.radius;
        int r2 = r * r;
        int depthMax = maxDepth(r);

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                int dx = x - spec.cx;
                int dz = z - spec.cz;
                int dist2 = dx * dx + dz * dz;

                if (dist2 <= r2) {
                    int depth = depthAt(dist2, r, depthMax);
                    int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
                    if (surfaceY < level.getMinBuildHeight() + depth + 2) continue;
                    for (int dy = 1; dy <= 3; dy++) {
                        BlockPos above = new BlockPos(x, surfaceY + dy, z);
                        if (level.getBlockState(above).canBeReplaced()) {
                            level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
                        }
                    }
                    for (int dy = 0; dy < depth; dy++) {
                        level.setBlock(new BlockPos(x, surfaceY - dy, z),
                                Blocks.LAVA.defaultBlockState(), 2);
                    }
                    level.setBlock(new BlockPos(x, surfaceY - depth, z),
                            ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 2);
                } else if (dist2 <= (r + 1) * (r + 1) + r) {
                    int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
                    if (surfaceY < level.getMinBuildHeight() + 2) continue;
                    level.setBlock(new BlockPos(x, surfaceY, z),
                            ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 2);
                }
            }
        }
    }

    /**
     * 相邻两湖间画一条弧线峡谷岩浆河（只写当前区块部分）。
     * 河两端跳过湖体，避免覆盖球冠剖面。
     */
    private void drawRiver(WorldGenLevel level, CellLake a, CellLake b,
                           int cx, int cz, long seed) {
        LakeSpec la = a.spec, lb = b.spec;
        double dx = lb.cx - la.cx, dz = lb.cz - la.cz;
        double chord = Math.hypot(dx, dz);
        // 边界间隔 <80 或异常远的跳过（相邻细胞理论 ≥96）
        if (chord - la.radius - lb.radius < RIVER_MIN_GAP || chord > 320) {
            return;
        }
        // 确定性弧度：bend 0.16~0.32、正负随机，由两细胞坐标 + 种子决定
        long key = (Math.min(a.cellX, b.cellX) * 0x9E37_79B9L)
                ^ (Math.max(a.cellZ, b.cellZ) * 0x85EB_CA6BL) ^ seed;
        RandomSource rng = RandomSource.create(key);
        double bend = (0.16 + rng.nextDouble() * 0.16) * (rng.nextBoolean() ? 1.0 : -1.0);
        double nx = -dz / chord, ny = dx / chord;                 // 弦法向
        double mpx = (la.cx + lb.cx) / 2, mpz = (la.cz + lb.cz) / 2;
        double cxp = mpx + nx * bend * chord;                     // 贝塞尔控制点
        double czp = mpz + ny * bend * chord;

        // 采样弧线路径（每约 0.5 格一点），跳过两端湖体
        int steps = (int) (chord * 2) + 1;
        List<int[]> path = new ArrayList<>();
        int bx0 = Integer.MAX_VALUE, bx1 = Integer.MIN_VALUE;
        int bz0 = Integer.MAX_VALUE, bz1 = Integer.MIN_VALUE;
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps, u = 1 - t;
            int px = (int) Math.round(u * u * la.cx + 2 * u * t * cxp + t * t * lb.cx);
            int pz = (int) Math.round(u * u * la.cz + 2 * u * t * czp + t * t * lb.cz);
            if (Math.hypot(px - la.cx, pz - la.cz) < la.radius
                    || Math.hypot(px - lb.cx, pz - lb.cz) < lb.radius) {
                continue; // 河两端不入湖
            }
            path.add(new int[]{px, pz});
            bx0 = Math.min(bx0, px); bx1 = Math.max(bx1, px);
            bz0 = Math.min(bz0, pz); bz1 = Math.max(bz1, pz);
        }
        if (path.isEmpty()) {
            return;
        }

        // 包围盒裁剪：河包围盒与当前区块不相交则跳过
        int minX = cx << 4, maxX = minX + 15;
        int minZ = cz << 4, maxZ = minZ + 15;
        if (bx1 + RIVER_WALL < minX || bx0 - RIVER_WALL > maxX
                || bz1 + RIVER_WALL < minZ || bz0 - RIVER_WALL > maxZ) {
            return;
        }

        // 区块内每格算到弧线的最短距离，按不规则 U 型峡谷横截面写入
        int wall = (int) RIVER_WALL + 2;
        for (int x = Math.max(minX, bx0 - wall); x <= Math.min(maxX, bx1 + wall); x++) {
            for (int z = Math.max(minZ, bz0 - wall); z <= Math.min(maxZ, bz1 + wall); z++) {
                double best = Double.MAX_VALUE;
                for (int[] p : path) {
                    double ddx = x - p[0], ddz = z - p[1];
                    double dd = ddx * ddx + ddz * ddz;
                    if (dd < best) best = dd;
                }
                double dist = Math.sqrt(best);

                // 逐列确定性噪声（同一 world 坐标任何区块算出同值 → 跨区块一致）
                int noise = wallNoise(x, z, seed);
                // 峡谷壁边缘扰动：±1.2 格参差，绝无整齐圆环
                double wallEdge = RIVER_WALL + ((noise & 7) - 3) * 0.35;
                if (dist > wallEdge) continue;

                int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
                if (surfaceY < level.getMinBuildHeight() + RIVER_DEPTH + WALL_HEIGHT + 2) continue;
                BlockPos pos = new BlockPos(x, 0, z);

                // 河心半径也带轻微扰动，河岸线不是笔直两条线
                double coreEdge = RIVER_CORE + ((noise >> 3 & 3) - 1) * 0.35;
                double bankEdge = RIVER_BANK + ((noise >> 5 & 3) - 1) * 0.4;

                if (dist <= coreEdge) {
                    // 河心：岩浆面下沉 RIVER_DEPTH 层（河槽低于地表）
                    for (int dy = 1; dy <= 3; dy++) {
                        BlockPos above = pos.atY(surfaceY + dy);
                        if (level.getBlockState(above).canBeReplaced()) {
                            level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
                        }
                    }
                    for (int dy = 0; dy < RIVER_DEPTH; dy++) {
                        level.setBlock(pos.atY(surfaceY - dy),
                                Blocks.LAVA.defaultBlockState(), 2);
                    }
                } else if (dist <= bankEdge) {
                    // 河岸斜坡：星球专属石头地表（与自然地形一致）
                    level.setBlock(pos.atY(surfaceY),
                            ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 2);
                } else {
                    // 峡谷壁：不规则岩石——壁高 1~3 层错落、壁根下扎 1~2 层、
                    // 星球专属石头为主偶混火山灰石，呈现真实峡谷岩壁的粗粝纵深
                    int height = 1 + ((noise >> 7) % 3);           // 壁高 1~3
                    int rootDepth = 1 + ((noise >> 10) % 2);       // 壁根深度 1~2
                    for (int dy = 1; dy <= height; dy++) {
                        boolean ash = ((noise >> (12 + dy)) & 3) == 0;  // ~25% 火山灰石
                        level.setBlock(pos.atY(surfaceY + dy), ash
                                ? ModBlocks.KAUSIA_ASH_STONE.get().defaultBlockState()
                                : ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 2);
                    }
                    for (int dy = 0; dy < rootDepth; dy++) {
                        level.setBlock(pos.atY(surfaceY - dy),
                                ModBlocks.KAUSIA_STONE.get().defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    /** 逐列确定性整数噪声（0~65535）：纯位置函数，跨区块结果一致。 */
    private static int wallNoise(int x, int z, long seed) {
        long h = seed ^ (x * 0x27D4EB2DL) ^ (z * 0x165667B1L);
        h ^= h >>> 15;
        h *= 0x2545F4914F6CDD1DL;
        h ^= h >>> 13;
        return (int) (h & 0xFFFF);
    }

    /** 湖规格。 */
    private record LakeSpec(int cx, int cz, int radius) {
    }

    /** 带细胞坐标的湖（用于配对连河）。 */
    private record CellLake(int cellX, int cellZ, LakeSpec spec) {
    }
}

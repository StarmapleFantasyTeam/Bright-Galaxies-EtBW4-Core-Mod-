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
 * 灼焰星 · 熔原群系专属：熔雾间歇泉散布特征（etbw4_core:kausia_geyser）。
 *
 * <p>仅挂在 kausia_flame_plain（熔原）群系——其他群系不生成（用户口径）。</p>
 *
 * <p>每次尝试在熔原地表替换 1 块熔原岩为间歇泉（50% 概率向邻块再扩 1~2 格小簇，
 * 形成"气孔群"观感）。落点校验：地表必须是熔原岩（避免落在岩浆湖面/火山锥上），
 * 且上方为空气；全部落在本区块 0~15 范围内，无跨界写入。</p>
 */
public final class KausiaGeyserFeature extends Feature<NoneFeatureConfiguration> {

    public KausiaGeyserFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        RandomSource random = ctx.random();
        BlockPos origin = ctx.origin();

        // 落点约束在区块内部，杜绝跨区块截断
        int x = origin.getX() + random.nextInt(16);
        int z = origin.getZ() + random.nextInt(16);
        int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
        BlockPos base = new BlockPos(x, surfaceY, z);

        // 地表必须是熔原岩（熔原群系地表），且上方为空气——避免生成在岩浆湖/火山上
        if (!level.getBlockState(base).is(ModBlocks.KAUSIA_FLAME_PLAIN_ROCK.get())
                || !level.getBlockState(base.above()).isAir()) {
            return false;
        }

        level.setBlock(base, ModBlocks.KAUSIA_GEYSER.get().defaultBlockState(), 3);

        // 50% 概率再扩 1~2 格邻块小簇（气孔群）
        if (random.nextFloat() < 0.50f) {
            int extra = 1 + random.nextInt(2);
            for (int i = 0; i < extra; i++) {
                int[] dir = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}[random.nextInt(4)];
                BlockPos nb = base.offset(dir[0], 0, dir[1]);
                int lx = nb.getX() - origin.getX();
                int lz = nb.getZ() - origin.getZ();
                if (lx < 0 || lx > 15 || lz < 0 || lz > 15) {
                    continue;
                }
                if (!level.getBlockState(nb).is(ModBlocks.KAUSIA_FLAME_PLAIN_ROCK.get())
                        || !level.getBlockState(nb.above()).isAir()) {
                    continue;
                }
                level.setBlock(nb, ModBlocks.KAUSIA_GEYSER.get().defaultBlockState(), 3);
            }
        }
        return true;
    }
}

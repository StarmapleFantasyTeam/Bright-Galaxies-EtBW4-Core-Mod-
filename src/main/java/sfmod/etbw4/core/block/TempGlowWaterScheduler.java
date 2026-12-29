package sfmod.etbw4.core.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import sfmod.etbw4.core.registry.ModBlocks;
import sfmod.etbw4.core.registry.ModFluids;

import java.util.ArrayList;
import java.util.List;

/**
 * 琉璃蘑菇暴力采集产生的临时荧光水源调度器（V2.5 §4.3）：
 * 原地放置 1 格荧光水源，存续 5 秒（100 tick）后自动干涸消失。
 *
 * <p>任务按维度隔离，由 {@code ServerEvents#onServerTick} 每 tick 推进。</p>
 */
public final class TempGlowWaterScheduler {

    private record Task(String dimId, BlockPos pos, long atTick) {
    }

    private static final List<Task> QUEUE = new ArrayList<>();

    private TempGlowWaterScheduler() {
    }

    /** 在 pos 放置一格荧光水源，并于 100 tick 后清除（若仍是本模组荧光水）。 */
    public static void spawnTemporary(ServerLevel level, BlockPos pos) {
        BlockState src = ModBlocks.GLOW_WATER_BLOCK.get().defaultBlockState();
        level.setBlock(pos, src, 3);
        QUEUE.add(new Task(level.dimension().location().toString(),
                pos.immutable(), level.getGameTime() + 100L));
    }

    public static void serverTick(Iterable<ServerLevel> levels) {
        if (QUEUE.isEmpty()) return;
        long now = -1L;
        for (ServerLevel level : levels) {
            now = level.getGameTime();
            break;
        }
        if (now < 0L) return;

        List<Task> done = new ArrayList<>();
        for (Task task : QUEUE) {
            if (task.atTick() > now) continue;
            done.add(task);
            for (ServerLevel level : levels) {
                if (level.dimension().location().toString().equals(task.dimId())) {
                    BlockState st = level.getBlockState(task.pos());
                    // 只清掉仍是荧光水的方块（玩家若用桶接走则已变空气，不误伤）
                    if (st.is(ModBlocks.GLOW_WATER_BLOCK.get())
                            || st.getFluidState().getType().isSame(ModFluids.GLOW_WATER.get())) {
                        level.setBlock(task.pos(), net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
                    }
                    break;
                }
            }
        }
        QUEUE.removeAll(done);
    }
}

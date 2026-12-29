package sfmod.etbw4.core.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import sfmod.etbw4.core.registry.ModEntities;

import java.util.ArrayList;
import java.util.List;

/**
 * 银木蝶延迟生成队列（V2.5 §4.1「多层依次出现」）：
 * 破坏多层光屑堆时，各层命中的蝶按 1~2 秒错峰出现，避免一窝蜂糊脸。
 *
 * <p>队列按服务端维度隔离（用维度 ResourceKey 做键），每 tick 由
 * {@code ServerEvents#onServerTick} 推进一次。</p>
 */
public final class SilverMothScheduler {

    private record Task(String dimId, BlockPos pos, long atTick) {
    }

    private static final List<Task> QUEUE = new ArrayList<>();

    private SilverMothScheduler() {
    }

    /** 排一只银木蝶在 delayTicks 后于 pos 上方浮现。 */
    public static void schedule(ServerLevel level, BlockPos pos, long delayTicks) {
        QUEUE.add(new Task(level.dimension().location().toString(),
                pos.immutable(), level.getGameTime() + Math.max(0L, delayTicks)));
    }

    /** 每服务端 tick 推进；到期则在对应维度生成实体。 */
    public static void serverTick(Iterable<ServerLevel> levels) {
        if (QUEUE.isEmpty()) return;
        long now = -1L;
        // 逐维度取当前 gameTime（各维度 gameTime 一致，用第一个即可）
        for (ServerLevel level : levels) {
            now = level.getGameTime();
            break;
        }
        if (now < 0L) return;

        List<Task> spawned = new ArrayList<>();
        for (Task task : QUEUE) {
            if (task.atTick() > now) continue;
            spawned.add(task);
            for (ServerLevel level : levels) {
                if (level.dimension().location().toString().equals(task.dimId())) {
                    SilverMothEntity moth = ModEntities.SILVER_MOTH.get().create(level);
                    if (moth != null) {
                        BlockPos p = task.pos();
                        moth.setPos(p.getX() + 0.5, p.getY() + 0.8, p.getZ() + 0.5);
                        level.addFreshEntity(moth);
                    }
                    break;
                }
            }
        }
        QUEUE.removeAll(spawned);
    }
}

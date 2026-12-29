package sfmod.etbw4.core.boss;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.entity.CorruptionDragonEntity;
import sfmod.etbw4.core.entity.FlameKnightEntity;
import sfmod.etbw4.core.network.BossMusicPayload;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * BOSS 战斗音乐·服务端交战追踪（V7.3）。
 *
 * <p>每 {@value #SCAN_INTERVAL} 刻扫描一次全部在线玩家：以玩家为中心
 * {@value #RANGE} 格范围内寻找存活的 BOSS 实体（灼焰烈焰骑士 / 毒蚀腐化飞龙），
 * 满足任一条件即判定「交战中」：</p>
 * <ul>
 *   <li>BOSS 的攻击目标（{@code Mob#getTarget()}，服务端 AI 权威）是该玩家；</li>
 *   <li>玩家最近攻击的目标（{@code Player#getLastHurtMob()}）是该 BOSS；</li>
 *   <li>玩家最近受击来源（{@code LivingEntity#getLastHurtByMob()}）是该 BOSS。</li>
 * </ul>
 *
 * <p>交战状态变化时通过 {@link BossMusicPayload} 下发：进入交战立即起播；
 * 脱战经 {@value #STOP_GRACE_SCANS} 次连续未命中（防抖 {@value #STOP_GRACE_SCANS}
 * × {@value #SCAN_INTERVAL} 刻）后下发停止，避免目标短暂丢失导致音乐闪烁。</p>
 *
 * <p>客户端 {@code getTarget()} 不同步，因此判定必须在服务端完成——
 * 本类即为此而设，本身不触碰任何音频状态。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class BossMusicTracker {

    /** 交战判定半径（格）。 */
    private static final double RANGE = 48.0;
    /** 扫描间隔（刻）——每 0.5s 一次，足够跟手且开销可忽略。 */
    private static final int SCAN_INTERVAL = 10;
    /** 脱战防抖：连续 N 次扫描未交战才下发停止。 */
    private static final int STOP_GRACE_SCANS = 2;

    /** 玩家 → 当前交战曲目标识（"kausia" / "brotia"）。 */
    private static final Map<UUID, String> ENGAGED = new HashMap<>();
    /** 玩家 → 连续未交战扫描计数（脱战防抖）。 */
    private static final Map<UUID, Integer> IDLE_SCANS = new HashMap<>();

    private BossMusicTracker() {
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server.getTickCount() % SCAN_INTERVAL != 0) {
            return;
        }

        Set<UUID> online = new HashSet<>();
        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            online.add(p.getUUID());
            String boss = detect(p);
            String current = ENGAGED.get(p.getUUID());

            if (boss != null) {
                IDLE_SCANS.remove(p.getUUID());
                if (!boss.equals(current)) {
                    ENGAGED.put(p.getUUID(), boss);
                    PacketDistributor.sendToPlayer(p, new BossMusicPayload(boss));
                }
            } else {
                int idle = IDLE_SCANS.merge(p.getUUID(), 1, Integer::sum);
                if (current != null && idle >= STOP_GRACE_SCANS) {
                    ENGAGED.remove(p.getUUID());
                    IDLE_SCANS.remove(p.getUUID());
                    PacketDistributor.sendToPlayer(p, new BossMusicPayload(""));
                }
            }
        }

        // 离线玩家状态清理（断线重连后重新判定即可）
        ENGAGED.keySet().retainAll(online);
        IDLE_SCANS.keySet().retainAll(online);
    }

    /** 交战检测：返回曲目标识，未交战返回 {@code null}。 */
    private static String detect(ServerPlayer p) {
        if (engaged(p, FlameKnightEntity.class)) {
            return "kausia";
        }
        if (engaged(p, CorruptionDragonEntity.class)) {
            return "brotia";
        }
        return null;
    }

    /** 范围内是否存在与玩家交战的存活 BOSS。 */
    private static <T extends Mob> boolean engaged(ServerPlayer p, Class<T> bossClass) {
        List<T> bosses = p.serverLevel().getEntitiesOfClass(bossClass,
                p.getBoundingBox().inflate(RANGE), Mob::isAlive);
        for (T boss : bosses) {
            if (boss.getTarget() == p || p.getLastHurtMob() == boss || p.getLastHurtByMob() == boss) {
                return true;
            }
        }
        return false;
    }
}

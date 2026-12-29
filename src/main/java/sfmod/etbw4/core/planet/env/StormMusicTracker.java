package sfmod.etbw4.core.planet.env;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.network.StormMusicPayload;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * 寒涡星风暴 BGM·服务端天气追踪（14075）。
 *
 * <p>每 {@value #SCAN_INTERVAL} 刻扫描在线玩家：玩家位于 {@code etbw4:cryora}
 * 且 {@link PlanetWeatherState#current} 为 {@link PlanetEnvs.WeatherKind#VORTEX_STORM}
 * 时下发 {@link StormMusicPayload}{@code (true)}；风暴结束 / 离开维度下发
 * {@code false}。仅在状态变化时发包（风暴一轮 28,000 刻，开销可忽略）。</p>
 *
 * <p>14077 起天气随存档持久化（{@code PlanetWeatherSavedData}），重启后风暴仍在继续；
 * 玩家重连 / 维度变化后本追踪器会在一个扫描周期内重新同步客户端状态。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class StormMusicTracker {

    /** 扫描间隔（刻）：1 秒，风暴起止 / 跨维度切换最多 1 秒延迟，无感。 */
    private static final int SCAN_INTERVAL = 20;

    /** 已下发「播放中」的玩家（仅状态变化时发包）。 */
    private static final Set<UUID> ACTIVE = new HashSet<>();

    private StormMusicTracker() {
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
            boolean want = PlanetEnvs.CRYORA.dimension().equals(p.serverLevel().dimension())
                    && PlanetWeatherState.current(p.serverLevel()) == PlanetEnvs.WeatherKind.VORTEX_STORM;
            boolean current = ACTIVE.contains(p.getUUID());
            if (want != current) {
                PacketDistributor.sendToPlayer(p, new StormMusicPayload(want));
                if (want) {
                    ACTIVE.add(p.getUUID());
                } else {
                    ACTIVE.remove(p.getUUID());
                }
            }
        }
        ACTIVE.retainAll(online);
    }
}

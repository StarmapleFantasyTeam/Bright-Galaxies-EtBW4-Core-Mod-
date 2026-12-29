package sfmod.etbw4.core.planet.env;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.network.SilverFallMusicPayload;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * 萨莱娅星银树飘落天气 BGM·服务端天气追踪。
 *
 * <p>每 {@value #SCAN_INTERVAL} 刻扫描在线玩家：玩家位于 {@code etbw4:saleia}、
 * 所处群系为 {@code etbw4:saleia_silver}（银树森林），且
 * {@link PlanetWeatherState#current} 为 {@link PlanetEnvs.WeatherKind#SILVER_FALL}
 * 时下发 {@link SilverFallMusicPayload}{@code (true)}；飘落结束 / 天亮 / 离开维度 /
 * 走出银树林群系下发 {@code false}。银树飘落为<b>局部天气</b>——仅在银树林生效，
 * 其他群系即使维度天气已触发也不播放。仅在状态变化时发包（开销可忽略）。</p>
 *
 * <p>天气随存档持久化（{@code PlanetWeatherSavedData}），玩家重连 / 维度变化后
 * 本追踪器会在一个扫描周期内重新同步客户端状态。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class SilverFallMusicTracker {

    /** 扫描间隔（刻）：1 秒，飘落起止 / 跨维度切换最多 1 秒延迟，无感。 */
    private static final int SCAN_INTERVAL = 20;

    /** 已下发「播放中」的玩家（仅状态变化时发包）。 */
    private static final Set<UUID> ACTIVE = new HashSet<>();

    private SilverFallMusicTracker() {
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
            boolean want = PlanetEnvs.SALEIA.dimension().equals(p.serverLevel().dimension())
                    && PlanetWeatherState.current(p.serverLevel()) == PlanetEnvs.WeatherKind.SILVER_FALL
                    && isInSilverGrove(p);
            boolean current = ACTIVE.contains(p.getUUID());
            if (want != current) {
                PacketDistributor.sendToPlayer(p, new SilverFallMusicPayload(want));
                if (want) {
                    ACTIVE.add(p.getUUID());
                } else {
                    ACTIVE.remove(p.getUUID());
                }
            }
        }
        ACTIVE.retainAll(online);
    }

    /** 玩家当前是否站在银树森林群系（etbw4:saleia_silver）——银树飘落为局部天气。 */
    private static boolean isInSilverGrove(ServerPlayer p) {
        try {
            ResourceKey<Biome> biome = p.serverLevel().getBiome(p.blockPosition()).unwrapKey().orElse(null);
            return biome != null && "saleia_silver".equals(biome.location().getPath());
        } catch (Throwable t) {
            return false;
        }
    }
}

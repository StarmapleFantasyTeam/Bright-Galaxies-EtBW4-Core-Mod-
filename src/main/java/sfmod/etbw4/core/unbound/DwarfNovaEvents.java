package sfmod.etbw4.core.unbound;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import me.moltea.unbound.api.notice.NoticeKind;
import me.moltea.unbound.api.notice.Notices;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 矮新星「双子 U」爆发周期（V7.3）。
 *
 * <p>激变变星机制：吸积盘物质积累到临界温度 → 粘滞度突增 → 整盘倾泻增亮
 * （1-2 天内亮 2-6 星等）→ 数日后回落。表现为<b>周期性间歇爆发</b>。</p>
 *
 * <p>游戏内节奏：每 {@value #CYCLE_TICKS} 刻（3 游戏日）一个周期，
 * 爆发窗口持续 {@value #OUTBURST_TICKS} 刻（0.5 游戏日）。爆发开始时通过
 * Unbound 通讯频道（{@code Notices.CHANNEL}）向全服播报，玩家在窗口期内
 * 用天文望远镜观测即完成异象发现；窗口结束后回落，等待下一轮。</p>
 *
 * <p>观测数据供天文台研究课题 {@code dwarf_nova_monitor} 收集
 * （见 {@link Etbw4UnboundAddon#registerDwarfNovaSight}）。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class DwarfNovaEvents {

    /** 爆发周期：3 游戏日（72000 刻）。 */
    public static final int CYCLE_TICKS = 3 * 24000;

    /** 爆发窗口：0.5 游戏日（12000 刻）。 */
    public static final int OUTBURST_TICKS = 12000;

    /** 上刻是否处于爆发期（沿检测，只在进入窗口的瞬间播报）。 */
    private static boolean wasOutburst = false;

    private DwarfNovaEvents() {
    }

    /** 某维度当前是否处于矮新星爆发窗口（基于主世界昼夜时钟）。 */
    public static boolean isOutburst(Level level) {
        return level != null && level.getDayTime() % CYCLE_TICKS < OUTBURST_TICKS;
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        ServerLevel overworld = server.overworld();
        boolean outburst = isOutburst(overworld);
        if (outburst && !wasOutburst) {
            Component msg = Component.translatable("notice.etbw4_core.dwarf_nova.outburst");
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                try {
                    Notices.send(player, NoticeKind.CHANNEL, msg);
                } catch (RuntimeException e) {
                    // unbound 版本差异兜底：退化为聊天栏消息
                    player.sendSystemMessage(msg);
                }
            }
        }
        wasOutburst = outburst;
    }
}

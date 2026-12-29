package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

import java.util.List;

/**
 * S2C：星体唱片机面板数据（服务端聚合 → 客户端 Screen）。
 *
 * <p>既用于单方块 GUI，也用于飞船聚合面板。服务端把当前会话的全部曲目、当前索引、
 * 播放状态与模式序列化下发；客户端据此渲染列表与按钮状态。</p>
 *
 * <p>flags 位掩码：bit0=playing，bit1=单曲循环模式，bit2=飞船聚合面板。</p>
 *
 * @param sessionKey 会话键
 * @param title      面板标题（平文本）
 * @param tracks     聚合曲目列表
 * @param current    当前曲目索引（-1 = 未选）
 * @param flags      状态位掩码
 */
public record JukeboxPanelPayload(String sessionKey, String title, List<JukeboxTrack> tracks,
                                  int current, int flags) implements CustomPacketPayload {

    public static final int FLAG_PLAYING = 1;
    public static final int FLAG_REPEAT_ONE = 2;
    public static final int FLAG_SHIP_PANEL = 4;

    public static final Type<JukeboxPanelPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "jukebox_panel"));

    public static final StreamCodec<ByteBuf, JukeboxPanelPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, JukeboxPanelPayload::sessionKey,
            ByteBufCodecs.STRING_UTF8, JukeboxPanelPayload::title,
            JukeboxTrack.STREAM_CODEC.apply(ByteBufCodecs.list()), JukeboxPanelPayload::tracks,
            ByteBufCodecs.VAR_INT, JukeboxPanelPayload::current,
            ByteBufCodecs.VAR_INT, JukeboxPanelPayload::flags,
            JukeboxPanelPayload::new);

    public boolean playing() {
        return (flags & FLAG_PLAYING) != 0;
    }

    public boolean repeatOne() {
        return (flags & FLAG_REPEAT_ONE) != 0;
    }

    public boolean shipPanel() {
        return (flags & FLAG_SHIP_PANEL) != 0;
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

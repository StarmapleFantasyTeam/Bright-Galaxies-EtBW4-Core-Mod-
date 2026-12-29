package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * C2S：星体唱片机面板操作（客户端按钮 → 服务端权威会话）。
 *
 * @param sessionKey 会话键（b:坐标 / s:uuid）
 * @param action     操作：0=选曲并播放，1=播放/继续，2=暂停，3=下一首，4=上一首，
 *                   5=切换单曲循环/自动续播，6=关闭面板，7=插入唱片，8=取出唱片
 * @param index      操作目标槽位索引（action=0/7/8 时用）
 */
public record JukeboxControlPayload(String sessionKey, int action, int index)
        implements CustomPacketPayload {

    public static final int SELECT_PLAY = 0;
    public static final int PLAY = 1;
    public static final int PAUSE = 2;
    public static final int NEXT = 3;
    public static final int PREV = 4;
    public static final int TOGGLE_MODE = 5;
    public static final int CLOSE = 6;
    public static final int INSERT = 7;
    public static final int EXTRACT = 8;

    public static final Type<JukeboxControlPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "jukebox_control"));

    public static final StreamCodec<ByteBuf, JukeboxControlPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, JukeboxControlPayload::sessionKey,
            ByteBufCodecs.VAR_INT, JukeboxControlPayload::action,
            ByteBufCodecs.VAR_INT, JukeboxControlPayload::index,
            JukeboxControlPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

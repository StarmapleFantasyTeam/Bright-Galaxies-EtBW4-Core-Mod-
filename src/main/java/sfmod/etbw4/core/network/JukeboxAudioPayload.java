package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：星体唱片机音频指令（服务端会话 → 客户端 {@code StarJukeboxMusicHandler}）。
 *
 * <p>服务端是播放状态的权威：曲目切换、暂停、循环都由服务端 tick 驱动，本载荷只下发
 * “现在该播哪一首（soundId）/ 停止”。客户端据此起播无衰减 RECORDS 音源。</p>
 *
 * @param sessionKey 会话键（方块用 "b:x,y,z"，飞船用 "s:uuid"）——区分多个并发唱片机
 * @param soundId    要播放的 SoundEvent 注册名；空串 = 停止
 * @param title      曲目显示名（平文本），用于面板高亮
 * @param playing    true=播放，false=暂停/停止
 */
public record JukeboxAudioPayload(String sessionKey, String soundId, String title, boolean playing)
        implements CustomPacketPayload {

    public static final Type<JukeboxAudioPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "jukebox_audio"));

    public static final StreamCodec<ByteBuf, JukeboxAudioPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, JukeboxAudioPayload::sessionKey,
            ByteBufCodecs.STRING_UTF8, JukeboxAudioPayload::soundId,
            ByteBufCodecs.STRING_UTF8, JukeboxAudioPayload::title,
            ByteBufCodecs.BOOL, JukeboxAudioPayload::playing,
            JukeboxAudioPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

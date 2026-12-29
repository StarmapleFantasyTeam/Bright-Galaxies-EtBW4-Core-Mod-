package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 星体唱片机曲目引用：标识一张唱片所在的具体槽位，并携带解析后的曲目信息。
 *
 * <p>服务端从唱片 ItemStack 解析 {@code JukeboxSong} 后填充 soundId（SoundEvent 注册名）、
 * display（曲目显示名）与 lengthTicks（时长）；客户端仅凭 soundId 即可用无衰减 SoundInstance
 * 播放，无需自己解析数据包注册表。</p>
 *
 * @param pos        唱片所在唱片机方块坐标
 * @param slot       唱片机内的槽位序号
 * @param soundId    曲目 SoundEvent 的注册名（如 {@code minecraft:music_disc_cat}）
 * @param display    曲目显示名（已平文本化）
 * @param lengthTicks 曲目时长（tick，来自 JukeboxSong.lengthInTicks）
 */
public record JukeboxTrack(BlockPos pos, int slot, String soundId, String display, int lengthTicks) {

    public static final StreamCodec<ByteBuf, JukeboxTrack> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public JukeboxTrack decode(ByteBuf buf) {
            int x = ByteBufCodecs.VAR_INT.decode(buf);
            int y = ByteBufCodecs.VAR_INT.decode(buf);
            int z = ByteBufCodecs.VAR_INT.decode(buf);
            int slot = ByteBufCodecs.VAR_INT.decode(buf);
            String soundId = ByteBufCodecs.STRING_UTF8.decode(buf);
            String display = ByteBufCodecs.STRING_UTF8.decode(buf);
            int length = ByteBufCodecs.VAR_INT.decode(buf);
            return new JukeboxTrack(new BlockPos(x, y, z), slot, soundId, display, length);
        }

        @Override
        public void encode(ByteBuf buf, JukeboxTrack track) {
            ByteBufCodecs.VAR_INT.encode(buf, track.pos().getX());
            ByteBufCodecs.VAR_INT.encode(buf, track.pos().getY());
            ByteBufCodecs.VAR_INT.encode(buf, track.pos().getZ());
            ByteBufCodecs.VAR_INT.encode(buf, track.slot());
            ByteBufCodecs.STRING_UTF8.encode(buf, track.soundId());
            ByteBufCodecs.STRING_UTF8.encode(buf, track.display());
            ByteBufCodecs.VAR_INT.encode(buf, track.lengthTicks());
        }
    };
}

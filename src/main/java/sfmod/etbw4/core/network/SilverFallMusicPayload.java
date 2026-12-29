package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：萨莱娅星银树飘落天气 BGM 开关
 * （服务端 {@code SilverFallMusicTracker} → 客户端 {@code SilverFallMusicHandler}）。
 *
 * <p>服务端每 20 刻按 {@code PlanetWeatherState} 判定玩家所在维度（etbw4:saleia）
 * 是否正在飘落（{@code SILVER_FALL}），状态变化时下发本载荷；客户端据此起播 /
 * 淡出银树飘落曲（1.5s 渐变、曲末交叉淡变循环）。</p>
 *
 * <p>{@code active=true} = 飘落进行中（播放），{@code false} = 飘落结束 / 离开维度（停止）。</p>
 */
public record SilverFallMusicPayload(boolean active) implements CustomPacketPayload {

    public static final Type<SilverFallMusicPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "silver_fall_music"));

    public static final StreamCodec<ByteBuf, SilverFallMusicPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, SilverFallMusicPayload::active,
            SilverFallMusicPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

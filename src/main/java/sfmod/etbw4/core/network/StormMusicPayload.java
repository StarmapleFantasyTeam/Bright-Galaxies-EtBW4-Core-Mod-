package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：寒涡星风暴天气 BGM 开关
 * （服务端 {@code StormMusicTracker} → 客户端 {@code CryoraStormMusicHandler}）。
 *
 * <p>服务端每 20 刻按 {@code PlanetWeatherState} 判定玩家所在维度是否正在刮
 * {@code STORM}（且为 etbw4:cryora），状态变化时下发本载荷；客户端据此起播 /
 * 淡出风暴曲（1.5s 渐变、曲末交叉淡变循环）。</p>
 *
 * <p>{@code active=true} = 风暴进行中（播放），{@code false} = 风暴结束 / 离开维度（停止）。</p>
 */
public record StormMusicPayload(boolean active) implements CustomPacketPayload {

    public static final Type<StormMusicPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "storm_music"));

    public static final StreamCodec<ByteBuf, StormMusicPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, StormMusicPayload::active,
            StormMusicPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

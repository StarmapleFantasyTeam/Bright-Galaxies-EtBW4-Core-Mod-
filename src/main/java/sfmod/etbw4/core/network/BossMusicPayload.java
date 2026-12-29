package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：BOSS 战斗音乐开关（服务端 {@code BossMusicTracker} → 客户端 {@code BossMusicHandler}）。
 *
 * <p>服务端每 10 刻扫描一次玩家与 BOSS（灼焰烈焰骑士 / 毒蚀腐化飞龙）的交战状态，
 * 状态变化时下发本载荷；客户端据此起播 / 停止对应战斗曲目并做 1.5s 淡变。</p>
 *
 * <p>{@code boss} 取值：{@code "kausia"} = 烈焰骑士交战中（播灼焰星 BOSS 战曲）、
 * {@code "brotia"} = 腐化飞龙交战中（播毒蚀星 BOSS 战曲）、{@code ""}（空串）= 停止播放。</p>
 */
public record BossMusicPayload(String boss) implements CustomPacketPayload {

    public static final Type<BossMusicPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "boss_music"));

    public static final StreamCodec<ByteBuf, BossMusicPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, BossMusicPayload::boss,
            BossMusicPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

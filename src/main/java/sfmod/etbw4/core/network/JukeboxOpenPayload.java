package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * C2S：请求打开星体唱片机面板。
 *
 * <p>两种来源：</p>
 * <ul>
 *   <li>方块右键：客户端发带坐标的请求（mode=0），服务端聚合单台唱片机；</li>
 *   <li>飞船 Ctrl+Y：客户端发空请求（mode=1），服务端按玩家所乘飞船 UUID 聚合甲板内所有唱片机。</li>
 * </ul>
 *
 * @param mode 0=单方块，1=飞船聚合
 * @param pos  单方块坐标（mode=0 时有效，其余传 BlockPos.ZERO）
 */
public record JukeboxOpenPayload(int mode, BlockPos pos) implements CustomPacketPayload {

    public static final int BLOCK = 0;
    public static final int SHIP = 1;

    public static final Type<JukeboxOpenPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "jukebox_open"));

    public static final StreamCodec<ByteBuf, JukeboxOpenPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, JukeboxOpenPayload::mode,
            BlockPos.STREAM_CODEC, JukeboxOpenPayload::pos,
            JukeboxOpenPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

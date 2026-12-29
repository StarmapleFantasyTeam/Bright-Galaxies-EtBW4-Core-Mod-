package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * C2S：进阶通信终端动作（§84）。客户端 GUI 按钮 → 服务端权威处理。
 *
 * @param action 动作码（{@link AdvancedCommActions} 常量）
 * @param value  附加数值（数量/槽位）
 * @param people 远程交易用民族 id（其余动作传空串）
 * @param job    远程交易用职业 id（其余动作传空串）
 */
public record AdvancedCommActionPayload(int action, int value, String people, String job)
        implements CustomPacketPayload {

    public static final Type<AdvancedCommActionPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "advanced_comm_action"));

    public static final StreamCodec<ByteBuf, AdvancedCommActionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, AdvancedCommActionPayload::action,
            ByteBufCodecs.VAR_INT, AdvancedCommActionPayload::value,
            ByteBufCodecs.STRING_UTF8, AdvancedCommActionPayload::people,
            ByteBufCodecs.STRING_UTF8, AdvancedCommActionPayload::job,
            AdvancedCommActionPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

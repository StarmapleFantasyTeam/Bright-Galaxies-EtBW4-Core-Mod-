package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

import java.util.List;

/**
 * S2C：虚拟交易面板数据（§84）。服务端解析凭证绑定的交易表后下发。
 *
 * @param offers 交易条目，每条格式
 *               {@code wantsId\u001fwantsCount\u001fextraId\u001fextraCount\u001fgivesId\u001fgivesCount\u001fuses\u001fmaxUses\u001fxp}
 *               （extraId 为空串表示无第二代价；id 含命名空间）
 * @param title  面板标题（民族名）
 * @param sub    面板副标题（职业名）
 * @param tint   民族主题色（ARGB 十六进制文本）
 * @param people 民族 id（购买回执用）
 * @param job    职业 id（购买回执用）
 */
public record VirtualTradeOffersPayload(List<String> offers, String title, String sub,
                                        String tint, String people, String job)
        implements CustomPacketPayload {

    public static final Type<VirtualTradeOffersPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "virtual_trade_offers"));

    public static final StreamCodec<ByteBuf, VirtualTradeOffersPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), VirtualTradeOffersPayload::offers,
            ByteBufCodecs.STRING_UTF8, VirtualTradeOffersPayload::title,
            ByteBufCodecs.STRING_UTF8, VirtualTradeOffersPayload::sub,
            ByteBufCodecs.STRING_UTF8, VirtualTradeOffersPayload::tint,
            ByteBufCodecs.STRING_UTF8, VirtualTradeOffersPayload::people,
            ByteBufCodecs.STRING_UTF8, VirtualTradeOffersPayload::job,
            VirtualTradeOffersPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

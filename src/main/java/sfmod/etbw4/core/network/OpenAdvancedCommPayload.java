package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

import java.util.List;

/**
 * S2C：打开进阶通信终端 GUI（§84）。服务端在 {@code /etbw4 comm}（G 键）时检测
 * 到进阶型通信模块（或调试直连态）后下发；客户端据此打开
 * {@code AdvancedCommScreen} 双子页（橱窗 = 凭证通讯录/兑换/储存槽；通信 = NPC 任务等）。
 *
 * @param commLines 通信页文本行（服务端收集各 {@code CommSectionProvider} 区内容，
 *                  带 § 样式码；客户端按 {@code Component.literal} 渲染）
 */
public record OpenAdvancedCommPayload(List<String> commLines) implements CustomPacketPayload {

    public static final Type<OpenAdvancedCommPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "open_advanced_comm"));

    public static final StreamCodec<ByteBuf, OpenAdvancedCommPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), OpenAdvancedCommPayload::commLines,
            OpenAdvancedCommPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

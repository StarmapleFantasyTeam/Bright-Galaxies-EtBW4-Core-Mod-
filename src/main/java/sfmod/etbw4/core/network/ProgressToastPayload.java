package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：进度弹窗触发（服务端事件 → 客户端 ProgressToastManager）。
 * <ul>
 *   <li>{@code titleKey}：进度标题的翻译键（如 {@code msg.etbw4_core.door.bound}）；</li>
 *   <li>{@code arg}：标题参数（无参传空串；有参时作为 {@code Component.translatable} 的
 *       第一个替换参数，如星球名）；</li>
 *   <li>客户端始终以自研全息面板呈现（屏幕正上方；demo19 起不再回退原版 toast）。</li>
 * </ul>
 */
public record ProgressToastPayload(String titleKey, String arg) implements CustomPacketPayload {

    public static final Type<ProgressToastPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "progress_toast"));

    public static final StreamCodec<ByteBuf, ProgressToastPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ProgressToastPayload::titleKey,
            ByteBufCodecs.STRING_UTF8, ProgressToastPayload::arg,
            ProgressToastPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

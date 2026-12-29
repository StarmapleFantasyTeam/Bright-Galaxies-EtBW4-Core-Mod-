package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

import java.util.List;

/**
 * S2C：进阶通信终端数据舱同步（§84）。服务端在打开 GUI / 每次动作处理后下发快照。
 *
 * @param entries 凭证通讯录条目，每条格式
 *                {@code slot\u001fpeople\u001fjob\u001ftitle\u001fsub\u001ftint\u001fvalid}
 *                （title/sub 为带 § 样式码的展示文本）
 * @param coins   银河币储存槽余额
 * @param notice  提示区消息（可为空串；红字警告如「无效的凭证数据，无法使用」）
 */
public record AdvancedCommSyncPayload(List<String> entries, long coins, String notice)
        implements CustomPacketPayload {

    public static final char SEP = '';

    public static final Type<AdvancedCommSyncPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "advanced_comm_sync"));

    public static final StreamCodec<ByteBuf, AdvancedCommSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), AdvancedCommSyncPayload::entries,
            ByteBufCodecs.VAR_LONG, AdvancedCommSyncPayload::coins,
            ByteBufCodecs.STRING_UTF8, AdvancedCommSyncPayload::notice,
            AdvancedCommSyncPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

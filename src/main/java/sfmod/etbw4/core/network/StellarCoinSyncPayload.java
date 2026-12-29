package sfmod.etbw4.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import sfmod.etbw4.core.Etbw4Core;

/**
 * S2C：星尘信用点（SC）余额同步（服务端 {@link sfmod.etbw4.core.economy.StardustCredits}
 * 余额变动/登录时下发 → 客户端 {@code StellarCoinHud} 缓存）。
 *
 * <p>用途：物品栏（InventoryScreen）右上角货币 HUD 的动态数值层——余额每次变动
 * （任务奖励入账 / 商店扣款 / 作弊调整）服务端即推送最新值，HUD 立即刷新。</p>
 */
public record StellarCoinSyncPayload(long balance) implements CustomPacketPayload {

    public static final Type<StellarCoinSyncPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "stellar_coin_sync"));

    public static final StreamCodec<ByteBuf, StellarCoinSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_LONG, StellarCoinSyncPayload::balance,
            StellarCoinSyncPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

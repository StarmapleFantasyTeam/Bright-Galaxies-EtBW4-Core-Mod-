package sfmod.etbw4.core.trade;

import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;
import me.moltea.unbound.api.natives.Natives;
import me.moltea.unbound.api.natives.NativeEvents;
import me.moltea.unbound.api.natives.NativeOffer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4Config;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 凭证交易自动注册 addon（§84）：给<b>每一个</b>已注册 (民族, 职业) 追加一条
 * 「凭证交易」——银河币付款、凭证出货。走 Unbound 附属交易标准姿势
 * {@link Natives#addTrade}，本模组自带民族与附属民族全部自动覆盖；
 * 后续任何附属新增走 trades 体系的民族也自动获得凭证商品——零维护。
 *
 * <p><b>买即绑定</b>：监听 {@link NativeEvents#TRADED}，玩家买到凭证
 * （result 为凭证物品）时立即从交易方读出 (people, job) 写入凭证 NBT——
 * 用户定案「你一旦买了都绑定上了」。绑定失败（背包扫描不到空白凭证等）时
 * 该凭证保持空白，玩家仍可手持右键原住民兜底绑定（{@link TradeCredentialEvents}）。</p>
 *
 * <p><b>时序安全</b>：register 在 Unbound 启动期调用，此时民族表（NativeRoster）
 * 已就绪、本模组物品注册已在 NeoForge 注册期完成（addTrade 只存物品 id，
 * 实体出 offer 时才解析 Item）；单个 (民族, 职业) 注册失败不影响其余，绝不抛出。</p>
 */
public final class TradeCredentialAddon implements UnboundAddon {

    private static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    @Override
    public void register(AddonContext ctx) {
        int registered = 0;
        for (String[] pair : TradeCredentials.allValidPairs()) {
            String people = pair[0];
            String job = pair[1];
            try {
                NativeOffer offer = NativeOffer.of(
                        ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "galaxy_coin"),
                        Math.max(1, Etbw4Config.credentialPrice()),
                        ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "trade_credential"),
                        1);
                Natives.addTrade(ctx, people, job, 1, offer);
                registered++;
            } catch (Throwable t) {
                // 单个民族/职业注册失败不影响其余（附属数据可能尚未就绪）
                LOGGER.warn("[EtBW4] credential trade skipped for {}·{}: {}",
                        people, job, t.toString());
            }
        }
        LOGGER.info("[EtBW4] credential trades registered: {} (People×Job pairs, price {} galaxy coins)",
                registered, Etbw4Config.credentialPrice());

        // 买即绑定：凭证成交时自动写入交易方的 (people, job)
        NativeEvents.TRADED.register(TradeCredentialAddon::onTraded);
    }

    /** TRADED 回调：result 是凭证 → 扫描买家背包，为第一张空白凭证写入绑定。 */
    private static void onTraded(ServerPlayer player, net.minecraft.world.entity.LivingEntity trader,
                                 net.minecraft.world.item.trading.MerchantOffer offer) {
        try {
            if (player == null || trader == null || offer == null) return;
            ItemStack result = offer.getResult();
            if (result == null || result.getItem() != ModItems.TRADE_CREDENTIAL.get()) return;

            String people = Natives.people(trader);
            String job = Natives.job(trader);
            if (people == null || job == null) return;

            // 卖出的凭证已复制进买家背包：扫描找到第一张空白凭证完成绑定
            var inv = player.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) {
                ItemStack stack = inv.getItem(i);
                if (!stack.isEmpty() && stack.getItem() == ModItems.TRADE_CREDENTIAL.get()
                        && TradeCredentials.bind(stack, people, job)) {
                    return;
                }
            }
            // 背包未找到（极端时序）：凭证保持空白，走右键兜底绑定，不报错
        } catch (Throwable ignored) {
            // 绑定失败绝不影响交易流程
        }
    }
}

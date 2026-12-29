package sfmod.etbw4.core.comm;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import sfmod.etbw4.core.config.Etbw4Config;
import sfmod.etbw4.core.economy.GalaxyCoin;
import sfmod.etbw4.core.network.AdvancedCommActionPayload;
import sfmod.etbw4.core.network.AdvancedCommSyncPayload;
import sfmod.etbw4.core.registry.ModItems;
import sfmod.etbw4.core.trade.TradeCredentials;

import java.util.ArrayList;
import java.util.List;

/**
 * 进阶通信终端服务端权威处理器（§84）：C2S 动作 → 数据舱变更 → 同步快照。
 *
 * <p><b>守恒原则</b>：SC（存档 SavedData）↔ 银河币（数据舱/物品）兑换、存取、
 * 凭证进出全部原子化——先校验后变更，失败不产生任何副作用；每步异常被捕获，
 * 处理后必发同步包让 GUI 反映真实状态。</p>
 */
public final class AdvancedCommServer {

    private AdvancedCommServer() {}

    /** C2S 动作分发（由 {@code Etbw4Network} 注册调用）。 */
    public static void handleAction(AdvancedCommActionPayload payload, ServerPlayer player) {
        int action = payload.action();
        int value = payload.value();
        String notice = "";
        try {
            notice = switch (action) {
                case AdvancedCommOps.SYNC -> "";
                case AdvancedCommOps.DEPOSIT_HELD_CREDENTIAL ->
                        depositHeldCredential(player);
                case AdvancedCommOps.REMOVE_CREDENTIAL -> {
                    removeCredential(player, value);
                    yield "";
                }
                case AdvancedCommOps.EXCHANGE_SC_TO_COIN ->
                        exchangeScToCoin(player, value);
                case AdvancedCommOps.EXCHANGE_COIN_TO_SC ->
                        exchangeCoinToSc(player, value);
                case AdvancedCommOps.TAKE_COINS -> {
                    takeCoins(player, value);
                    yield "";
                }
                case AdvancedCommOps.DEPOSIT_HELD_COINS -> depositHeldCoins(player);
                case AdvancedCommOps.OPEN_REMOTE_TRADE -> {
                    openRemoteTrade(player, payload.people(), payload.job());
                    yield "";
                }
                case AdvancedCommOps.BUY_VIRTUAL_OFFER ->
                        sfmod.etbw4.core.trade.VirtualTradeServer.buy(
                                player, payload.people(), payload.job(), value);
                default -> "";
            };
        } catch (Throwable ignored) {
            // 处理异常：仍发同步（快照即真相），GUI 不崩
        }
        sync(player, notice);
    }

    // ===== 凭证 =====

    /** 存入手持凭证：无效凭证 → 红字拒绝（用户定案），有效 → 放入空位。 */
    private static String depositHeldCredential(ServerPlayer player) {
        ItemStack held = player.getMainHandItem();
        if (held.isEmpty() || held.getItem() != ModItems.TRADE_CREDENTIAL.get()) {
            return "§7手持的不是凭证。";
        }
        if (!TradeCredentials.usable(held)) {
            return "§c无效的凭证数据，无法使用";   // 红字拒绝
        }
        ItemStack copy = held.copyWithCount(1);
        if (!AdvancedCommData.insertCredential(player, copy, -1)) {
            return "§e凭证槽已满。";
        }
        if (!player.getAbilities().instabuild) held.shrink(1);
        return "";
    }

    /** 从凭证槽取出到背包（背包满落地）。 */
    private static void removeCredential(ServerPlayer player, int slot) {
        ItemStack stack = AdvancedCommData.removeCredential(player, slot);
        if (!stack.isEmpty()) {
            if (!player.getInventory().add(stack)) player.drop(stack, false);
        }
    }

    // ===== 兑换（SC ↔ 银河币，汇率走 SERVER 配置）=====

    private static String exchangeScToCoin(ServerPlayer player, int coinAmount) {
        if (coinAmount <= 0) return "";
        int rate = Math.max(1, Etbw4Config.creditToCoin());
        long cost = (long) rate * coinAmount;
        if (GalaxyCoin.get(player) < cost) {
            return "§cSC 不足（需要 " + cost + " SC = " + coinAmount + " 银河币）。";
        }
        if (!GalaxyCoin.spend(player, cost)) return "§cSC 不足。";
        AdvancedCommData.addCoins(player, coinAmount);
        return "";
    }

    private static String exchangeCoinToSc(ServerPlayer player, int coinAmount) {
        if (coinAmount <= 0) return "";
        long got = AdvancedCommData.takeCoins(player, coinAmount);
        if (got <= 0) return "§e储存槽银河币不足。";
        // 先取后加（守恒）：实际取出数 × 汇率入账（GalaxyCoin.add 内部自动同步 HUD）
        int rate = Math.max(1, Etbw4Config.creditToCoin());
        GalaxyCoin.add(player, got * rate);
        if (got < coinAmount) return "§e储存槽银河币不足（实际兑换 " + got + "）。";
        return "";
    }

    // ===== 银河币存取 =====

    /** 储存槽 → 背包。 */
    private static void takeCoins(ServerPlayer player, int amount) {
        if (amount <= 0) return;
        long got = AdvancedCommData.takeCoins(player, amount);
        if (got <= 0) return;
        ItemStack coins = new ItemStack(ModItems.GALAXY_COIN.get(), (int) Math.min(got, Integer.MAX_VALUE));
        if (!player.getInventory().add(coins)) player.drop(coins, false);
    }

    /** 手持银河币整组存入。 */
    private static String depositHeldCoins(ServerPlayer player) {
        ItemStack held = player.getMainHandItem();
        if (held.isEmpty() || held.getItem() != ModItems.GALAXY_COIN.get()) {
            return "§7手持的不是银河币。";
        }
        AdvancedCommData.addCoins(player, held.getCount());
        if (!player.getAbilities().instabuild) held.setCount(0);
        return "";
    }

    // ===== 远程交易（虚拟交易表方案，任务 51 实装面板）=====

    /** 校验凭证可用后请求打开虚拟交易面板（Task 51：解析交易表 → MerchantOffers → 下发）。 */
    private static void openRemoteTrade(ServerPlayer player, String people, String job) {
        if (!TradeCredentials.usable(makeProbe(people, job))) {
            sync(player, "§c无效的凭证数据，无法使用");
            return;
        }
        sfmod.etbw4.core.trade.VirtualTradeServer.open(player, people, job);
    }

    private static ItemStack makeProbe(String people, String job) {
        ItemStack probe = new ItemStack(ModItems.TRADE_CREDENTIAL.get());
        TradeCredentials.bind(probe, people, job);
        return probe;
    }

    // ===== 同步 =====

    /** 数据舱快照 → S2C（GUI 打开时与每次动作后调用）。 */
    public static void sync(ServerPlayer player, String notice) {
        try {
            List<ItemStack> slots = AdvancedCommData.credentials(player);
            List<String> entries = new ArrayList<>();
            for (int i = 0; i < slots.size(); i++) {
                ItemStack stack = slots.get(i);
                if (stack.isEmpty()) continue;
                String people = TradeCredentials.people(stack);
                String job = TradeCredentials.job(stack);
                if (people == null || job == null) continue;
                boolean valid = TradeCredentials.usable(stack);
                String title = TradeCredentials.peopleName(people).getString();
                String sub = TradeCredentials.jobName(people, job).getString();
                int tint = TradeCredentials.tintOf(people);
                entries.add(i + "\u001f" + people + "\u001f" + job + "\u001f" + title
                        + "\u001f" + sub + "\u001f" + Integer.toHexString(tint)
                        + "\u001f" + valid);
            }
            sfmod.etbw4.core.network.Etbw4Network.sendAdvancedCommSync(player,
                    entries, AdvancedCommData.coinCount(player), notice == null ? "" : notice);
        } catch (Throwable ignored) {}
    }
}

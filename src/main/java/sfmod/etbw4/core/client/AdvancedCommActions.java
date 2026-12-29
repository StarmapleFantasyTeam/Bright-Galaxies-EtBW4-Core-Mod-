package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import sfmod.etbw4.core.comm.AdvancedCommOps;
import sfmod.etbw4.core.network.AdvancedCommActionPayload;

/**
 * 进阶通信终端客户端动作发送（§84）：GUI 按钮 → C2S 包（服务端权威）。
 * 全部防御式：unbound 不在场 / 网络异常静默。
 */
public final class AdvancedCommActions {

    /** 动作码常量（通用层，编译期内联）。 */
    public static final int SYNC = AdvancedCommOps.SYNC;
    public static final int DEPOSIT_HELD_CREDENTIAL = AdvancedCommOps.DEPOSIT_HELD_CREDENTIAL;
    public static final int REMOVE_CREDENTIAL = AdvancedCommOps.REMOVE_CREDENTIAL;
    public static final int EXCHANGE_SC_TO_COIN = AdvancedCommOps.EXCHANGE_SC_TO_COIN;
    public static final int EXCHANGE_COIN_TO_SC = AdvancedCommOps.EXCHANGE_COIN_TO_SC;
    public static final int TAKE_COINS = AdvancedCommOps.TAKE_COINS;
    public static final int DEPOSIT_HELD_COINS = AdvancedCommOps.DEPOSIT_HELD_COINS;
    public static final int OPEN_REMOTE_TRADE = AdvancedCommOps.OPEN_REMOTE_TRADE;

    private AdvancedCommActions() {}

    /** 请求同步数据舱快照（GUI 打开时 / 动作后刷新）。 */
    public static void requestSync() {
        send(SYNC, 0, "", "");
    }

    /** 存入手持凭证（主手；无效凭证服务端拒绝 → 客户端提示区红字）。 */
    public static void depositHeldCredential() {
        send(DEPOSIT_HELD_CREDENTIAL, -1, "", "");
    }

    /** 从凭证槽取出（slot 0–8）。 */
    public static void removeCredential(int slot) {
        send(REMOVE_CREDENTIAL, slot, "", "");
    }

    /** SC → 银河币（amount 个银河币所需 SC）。 */
    public static void exchangeScToCoin(int coinAmount) {
        send(EXCHANGE_SC_TO_COIN, coinAmount, "", "");
    }

    /** 银河币 → SC（amount 个银河币）。 */
    public static void exchangeCoinToSc(int coinAmount) {
        send(EXCHANGE_COIN_TO_SC, coinAmount, "", "");
    }

    /** 从储存槽取出银河币到背包。 */
    public static void takeCoins(int amount) {
        send(TAKE_COINS, amount, "", "");
    }

    /** 手持银河币存入储存槽（整组）。 */
    public static void depositHeldCoins() {
        send(DEPOSIT_HELD_COINS, 0, "", "");
    }

    /** 打开远程交易面板（凭证通讯录点击）。 */
    public static void openRemoteTrade(String people, String job) {
        send(OPEN_REMOTE_TRADE, 0, people == null ? "" : people, job == null ? "" : job);
    }

    private static void send(int action, int value, String people, String job) {
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc == null || mc.player == null || mc.getConnection() == null) return;
            mc.getConnection().send(new AdvancedCommActionPayload(action, value, people, job));
        } catch (Throwable ignored) {}
    }
}

package sfmod.etbw4.core.comm;

/**
 * 进阶通信终端动作码（§84，通用常量）：客户端 {@code AdvancedCommActions} 与
 * 服务端 {@code AdvancedCommServer} 共用。public static final int 编译期内联，
 * 客户端/服务端引用均无类加载风险。
 */
public final class AdvancedCommOps {

    private AdvancedCommOps() {}

    /** 请求同步数据舱快照。 */
    public static final int SYNC = 0;
    /** 存入手持凭证（无效凭证 → 服务端红字拒绝）。 */
    public static final int DEPOSIT_HELD_CREDENTIAL = 1;
    /** 从凭证槽取出（value = 槽位 0–8）。 */
    public static final int REMOVE_CREDENTIAL = 2;
    /** SC → 银河币（value = 银河币数量）。 */
    public static final int EXCHANGE_SC_TO_COIN = 3;
    /** 银河币 → SC（value = 银河币数量）。 */
    public static final int EXCHANGE_COIN_TO_SC = 4;
    /** 储存槽 → 背包（value = 数量）。 */
    public static final int TAKE_COINS = 5;
    /** 手持银河币整组存入。 */
    public static final int DEPOSIT_HELD_COINS = 6;
    /** 打开远程交易面板（people/job 字段）。 */
    public static final int OPEN_REMOTE_TRADE = 7;
    /** 购买虚拟交易货品（value = 货品行索引，people/job 定位交易表）。 */
    public static final int BUY_VIRTUAL_OFFER = 8;
}

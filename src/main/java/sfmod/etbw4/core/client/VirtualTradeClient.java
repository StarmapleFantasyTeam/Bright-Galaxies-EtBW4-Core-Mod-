package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import sfmod.etbw4.core.comm.AdvancedCommOps;
import sfmod.etbw4.core.network.AdvancedCommActionPayload;

/**
 * 虚拟交易客户端动作（§84）：货品购买 → C2S（服务端权威守恒）。
 * 返回是否已发包（服务端结果经同步回执/本地提示呈现）。
 */
public final class VirtualTradeClient {

    private VirtualTradeClient() {}

    /** 购买货品行（index 对应当日缓存行索引）。 */
    public static boolean buy(int index) {
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc == null || mc.player == null || mc.getConnection() == null) return false;
            String people = currentPeople();
            String job = currentJob();
            if (people == null || job == null) return false;
            mc.getConnection().send(new AdvancedCommActionPayload(
                    AdvancedCommOps.BUY_VIRTUAL_OFFER, index, people, job));
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    // 当前面板上下文（VirtualTradeScreen 打开时登记）

    private static volatile String people = null;
    private static volatile String job = null;

    /** 面板打开时登记当前交易表（VirtualTradeScreen 调用）。 */
    public static void setContext(String people, String job) {
        VirtualTradeClient.people = people;
        VirtualTradeClient.job = job;
    }

    /** 面板关闭时清除。 */
    public static void clearContext() {
        people = null;
        job = null;
    }

    private static String currentPeople() { return people; }
    private static String currentJob() { return job; }
}

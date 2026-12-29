package sfmod.etbw4.core.cheat;

/**
 * 作弊/调试模式（demo19.1）：经 {@code /etbw4cheat debug <true|false>}（OP 权限 2）
 * 切换的运行时开关。
 *
 * <p>启用后<b>无需任何前置条件即可跃迁</b>（与创造模式同权）——能量、储能舱、
 * 机械门、升级模块、Rift Drive 等全部豁免，且跃迁完全不消耗能量。
 * 该状态不持久化（服务器重启后自动关闭）。</p>
 */
public final class CheatMode {

    private static volatile boolean debug = false;

    private CheatMode() {
    }

    /** 调试模式是否启用。 */
    public static boolean isDebug() {
        return debug;
    }

    /** 设置调试模式（由 /etbw4cheat 指令调用）。 */
    public static void setDebug(boolean value) {
        debug = value;
    }

    /** 玩家是否豁免全部前置（创造模式或调试模式）。 */
    public static boolean bypassAll(net.minecraft.server.level.ServerPlayer player) {
        return debug || player.isCreative();
    }
}

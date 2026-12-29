package sfmod.etbw4.core.comm;

import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

/**
 * 邀请对局桥接接口：核心模组负责邀请的<b>生命周期与 UI</b>
 * （锁定、实时倒计时、接受/拒绝/超时、结果展示），扩展模组（如 etbw4-minigame）
 * 实现{@link CommInviteBridge}提供「对局房间」语义，并初始化时调用
 * {@link CommInviteManager#setBridge} 注册。
 *
 * <p>核心不反向依赖小游戏实现：扩展未加载时邀请功能提示「对局扩展未就绪」。</p>
 */
public interface CommInviteBridge {

    /**
     * 发起者侧校验：是否在对局房、模式是否可邀请、房间是否还有空位。
     * 校验失败时应自行向发起者发送原因；返回 false 表示中止邀请。
     */
    boolean inviteAllowed(ServerPlayer from);

    /** 目标玩家是否已在某个对局/占用中（不可被邀请）。 */
    boolean isPlayerBusy(UUID uuid);

    /** 发起者当前所在对局房间号；null 表示不在任何可邀请的对局中。 */
    String roomIdOf(UUID from);

    /** 对局房间标签（显示给被邀请方，如「星际五子棋 · 房间 AB12」）；null 表示房间已失效。 */
    String roomLabel(String roomId);

    /**
     * 对局房间详情（§176 邀请弹窗展示用）：返回 {@code [游戏名, 关卡名]}；
     * 关卡信息不可用时关卡名可为空串；房间失效返回 null。
     * default null：未升级的扩展实现安全回落（弹窗退化为只显示游戏名）。
     */
    default String[] roomDetail(String roomId) { return null; }

    /** 被邀请方加入房间（含 lateJoin、状态下发、双方提示语）；返回是否成功。 */
    boolean joinRoom(String roomId, ServerPlayer target);
}

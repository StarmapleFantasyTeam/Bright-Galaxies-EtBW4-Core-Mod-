package sfmod.etbw4.core.comm;

import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 联机邀请管理器（demo37.2 起归属<b>核心模组</b>）：玩家之间互相邀请加入小游戏对战。
 *
 * <p>核心负责<b>通信侧生命周期与 UI</b>；对局房间语义由扩展模组通过
 * {@link CommInviteBridge} 提供（minigame 初始化时注册）。</p>
 *
 * <p>生命周期：</p>
 * <ol>
 *   <li>{@code /etbw4 invite <玩家>}（或 {@code /minigame invite} 委托）→
 *       被邀请方聊天栏弹出邀请，附 <b>[✔ 接受] / [✘ 拒绝]</b> 可点击按钮；</li>
 *   <li><b>邀请期间按钮锁定</b>：发起者不能再次邀请；服务端每秒向发起者
 *       action bar 下发实时倒计时「等待对方接受（剩余 Xs）」；</li>
 *   <li>被邀请方<b>拒绝后</b>立即解锁、可重新邀请；</li>
 *   <li><b>60 秒内未选择 → 默认拒绝</b>（超时），发起者按钮自动恢复可用；</li>
 *   <li>对方做出选择时，房主面板（{@link CommTerminal#showHostPanel}）显示
 *       「对方已接受 / 已拒绝」，接受者进入房主 UI 的<b>玩家列表</b>。</li>
 * </ol>
 */
public final class CommInviteManager {
    private CommInviteManager() {}

    /** 邀请有效期：60 秒，超时默认拒绝。 */
    private static final long TIMEOUT_MS = 60_000L;
    /** 「最近邀请结果」在房主面板上的保留时长。 */
    private static final long RESULT_TTL_MS = 120_000L;

    private record Invite(UUID from, UUID target, String fromName, String targetName,
                          String roomId, long expiresAt) {}

    /** 被邀请方 UUID → 待处理邀请。 */
    private static final Map<UUID, Invite> INCOMING = new ConcurrentHashMap<>();
    /** 发起方 UUID → 待处理邀请（存在即表示其邀请按钮处于锁定/变灰状态）。 */
    private static final Map<UUID, Invite> OUTGOING = new ConcurrentHashMap<>();
    /** 发起方 UUID → 最近邀请结果文本（带时间戳，供房主面板展示）。 */
    private static final Map<UUID, String> LAST_RESULT = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> LAST_RESULT_AT = new ConcurrentHashMap<>();
    /** 对局房间桥接（由扩展模组注册，如 etbw4-minigame）。 */
    private static volatile CommInviteBridge bridge;
    /** 服务端 tick 计数（用于每秒刷新倒计时）。 */
    private static int cdTick;

    /** 注册对局房间桥接（扩展模组初始化时调用，幂等）。 */
    public static void setBridge(CommInviteBridge b) {
        bridge = b;
    }

    private static CommInviteBridge bridge(ServerPlayer p) {
        CommInviteBridge b = bridge;
        if (b == null) {
            p.sendSystemMessage(Component.literal(
                    "§c[联机邀请] 对局扩展未就绪（未检测到小游戏模组），联机邀请不可用。"));
        }
        return b;
    }

    // ===== 每 tick：超时清理 + 实时倒计时 =====

    public static void onServerTick(ServerTickEvent.Post event) {
        long now = System.currentTimeMillis();

        // 超时：默认拒绝，双方通知，发起者按钮自动恢复
        if (!OUTGOING.isEmpty()) {
            Iterator<Map.Entry<UUID, Invite>> it = OUTGOING.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<UUID, Invite> e = it.next();
                if (now < e.getValue().expiresAt()) continue;
                it.remove();
                INCOMING.remove(e.getValue().target(), e.getValue());
                ServerPlayer target = player(e.getValue().target());
                if (target != null) {
                    target.sendSystemMessage(Component.literal(
                            "§8[联机邀请] 来自 §f" + e.getValue().fromName() + " §7的邀请已超时，自动拒绝。"));
                }
                ServerPlayer from = player(e.getKey());
                if (from != null) {
                    from.sendSystemMessage(Component.literal(
                            "§8[小游戏邀请] §f" + e.getValue().targetName() + " §760 秒内未响应，邀请已失效，"
                                    + "§a邀请按钮已恢复，可重新邀请。"));
                    // §176 用户定案：超时自动拒绝 → 邀请方 actionbar 提示「小游戏邀请已超时」
                    actionBar(from, "小游戏邀请已超时");
                    recordResult(e.getKey(), "§f" + e.getValue().targetName()
                            + " §860 秒未响应，邀请超时失效（可重新邀请）");
                    CommTerminal.showHostPanel(from);
                }
            }
        } else if (!INCOMING.isEmpty()) {
            // 兜底：OUTGOING 被清（如发起者下线）时仍要清理 INCOMING 过期项
            Iterator<Map.Entry<UUID, Invite>> it = INCOMING.entrySet().iterator();
            while (it.hasNext()) {
                if (now < it.next().getValue().expiresAt()) continue;
                it.remove();
            }
        }

        // 实时倒计时：每秒向发起者 action bar 下发「等待对方接受（剩余 Xs）」
        if (++cdTick % 20 == 0 && !OUTGOING.isEmpty()) {
            for (Map.Entry<UUID, Invite> e : OUTGOING.entrySet()) {
                ServerPlayer from = player(e.getKey());
                if (from == null) continue;
                long left = Math.max(0, (e.getValue().expiresAt() - now + 999) / 1000);
                actionBar(from, "§8▣ 等待对方接受 §f" + e.getValue().targetName()
                        + " §7的邀请（§e" + left + "s§7）");
            }
        }
    }

    // ===== 发起 / 接受 / 拒绝 =====

    /** 发起者邀请目标玩家加入自己的对局。 */
    public static boolean invite(ServerPlayer from, String targetName) {
        // 邀请按钮锁定：上一份邀请未被响应（未拒绝/未超时）前不能再次邀请
        Invite pending = OUTGOING.get(from.getUUID());
        if (pending != null) {
            long left = Math.max(0, (pending.expiresAt() - System.currentTimeMillis() + 999) / 1000);
            from.sendSystemMessage(Component.literal(
                    "§8[联机邀请] ▣ 邀请按钮已锁定 — 正在等待 §f" + pending.targetName()
                            + " §8接受（§e剩余 " + left + "s§8）。对方拒绝或超时后才能重新邀请。"));
            return false;
        }
        CommInviteBridge b = bridge(from);
        if (b == null) return false;
        if (!b.inviteAllowed(from)) return false;

        ServerPlayer target = from.server.getPlayerList().getPlayerByName(targetName);
        if (target == null) {
            from.sendSystemMessage(Component.literal("§c[联机邀请] 找不到在线玩家：§e" + targetName));
            return false;
        }
        if (target.getUUID().equals(from.getUUID())) {
            from.sendSystemMessage(Component.literal("§c[联机邀请] 不能邀请自己。"));
            return false;
        }
        if (b.isPlayerBusy(target.getUUID())) {
            from.sendSystemMessage(Component.literal(
                    "§c[联机邀请] §f" + target.getName().getString() + " §c已在对局中。"));
            return false;
        }
        if (INCOMING.containsKey(target.getUUID())) {
            from.sendSystemMessage(Component.literal(
                    "§c[联机邀请] §f" + target.getName().getString()
                            + " §c已有一份待处理的邀请，请稍后再试。"));
            return false;
        }

        String roomId = b.roomIdOf(from.getUUID());
        if (roomId == null) {
            from.sendSystemMessage(Component.literal("§c[联机邀请] 对局房间已失效，请重新开局后再邀请。"));
            return false;
        }
        long expires = System.currentTimeMillis() + TIMEOUT_MS;
        Invite inv = new Invite(from.getUUID(), target.getUUID(), from.getName().getString(),
                target.getName().getString(), roomId, expires);
        INCOMING.put(target.getUUID(), inv);
        OUTGOING.put(from.getUUID(), inv);

        String label = b.roomLabel(roomId);
        // §176 弹窗详情（游戏名/关卡名）；扩展未升级时 detail 为 null，退化为 roomLabel
        String[] detail = b.roomDetail(roomId);
        String gameName = detail != null && detail.length > 0 ? detail[0] : label;
        String levelName = detail != null && detail.length > 1 ? detail[1] : "";
        // 聊天栏只做入口引导：不再提供接受/拒绝按钮，响应统一走通信模块全息弹窗
        target.sendSystemMessage(Component.literal("§b═══ [小游戏邀请] ═══"));
        target.sendSystemMessage(Component.literal(
                "§f" + from.getName().getString() + " §7邀请你进行 §e" + gameName
                        + (levelName == null || levelName.isEmpty() ? "" : " §7关卡 §e" + levelName)
                        + " §7的多人对战，请乘上飞船并通过§b通信模块§7查看详情。"));
        target.sendSystemMessage(Component.literal(
                "§8· 邀请 §e60 秒§8内有效（超时自动拒绝）；打开通信终端（按 §eG§8）查看并响应。"));
        from.sendSystemMessage(Component.literal(
                "§a[小游戏邀请] 已向 §f" + target.getName().getString()
                        + " §a发出邀请，60 秒内有效。对方打开通信模块查看详情后决定是否接受。"));
        // 发起者「变灰的邀请按钮」：锁定提示（对方响应前不可再邀请）
        from.sendSystemMessage(Component.literal(
                "§8▣ [邀请 <" + target.getName().getString() + ">] 等待对方接受…（§8对方响应前邀请按钮已锁定）"));
        actionBar(from, "§8▣ 等待对方接受 §f" + target.getName().getString() + " §7的邀请（§e60s§7）");
        return true;
    }

    /** 被邀请方接受邀请（fromName 用于校验点击的按钮对应哪位发起者）。 */
    public static boolean accept(ServerPlayer target, String fromName) {
        Invite inv = INCOMING.get(target.getUUID());
        if (inv == null || System.currentTimeMillis() >= inv.expiresAt()) {
            INCOMING.remove(target.getUUID());
            target.sendSystemMessage(Component.literal("§e[联机邀请] 没有有效的邀请（可能已超时）。"));
            return false;
        }
        if (!inv.fromName().equalsIgnoreCase(fromName)) {
            target.sendSystemMessage(Component.literal(
                    "§c[联机邀请] 该按钮对应 §f" + inv.fromName() + " §c的邀请。"));
            return false;
        }
        INCOMING.remove(target.getUUID());
        OUTGOING.remove(inv.from());
        CommInviteBridge b = bridge(target);
        if (b == null) return false;
        if (b.roomLabel(inv.roomId()) == null || !b.joinRoom(inv.roomId(), target)) {
            target.sendSystemMessage(Component.literal("§c[联机邀请] 对方房间已解散/结束/人数已满。"));
            notifyFrom(inv, "§8[联机邀请] §f" + inv.targetName() + " §7接受了邀请，但房间已失效。");
            unlockFrom(inv, null);
            return false;
        }
        notifyFrom(inv, "§a[联机邀请] §f" + inv.targetName() + " §a接受了邀请，已加入你的对局。");
        unlockFrom(inv, "§f" + inv.targetName() + " §a已接受邀请 ✓（已加入对局玩家列表）");
        ServerPlayer from = player(inv.from());
        if (from != null) CommTerminal.showHostPanel(from);
        return true;
    }

    /** 被邀请方拒绝邀请（拒绝后发起者立即解锁、可重新邀请）。 */
    public static boolean deny(ServerPlayer target, String fromName) {
        Invite inv = INCOMING.remove(target.getUUID());
        if (inv == null) {
            target.sendSystemMessage(Component.literal("§e[联机邀请] 没有待处理的邀请。"));
            return false;
        }
        if (!inv.fromName().equalsIgnoreCase(fromName)) {
            target.sendSystemMessage(Component.literal(
                    "§c[联机邀请] 该按钮对应 §f" + inv.fromName() + " §c的邀请。"));
            INCOMING.put(target.getUUID(), inv); // 放回，避免误删其他人的邀请
            return false;
        }
        OUTGOING.remove(inv.from());
        target.sendSystemMessage(Component.literal("§7[小游戏邀请] 已拒绝 §f" + inv.fromName() + " §7的邀请。"));
        // §176 用户定案：拒绝后仅以 actionbar 提示邀请方「对方拒绝参与小游戏对战」，
        // 不再追加聊天栏系统消息；最近结果仍记录（房主面板可见）。
        ServerPlayer from = player(inv.from());
        if (from != null) {
            actionBar(from, "对方拒绝参与小游戏对战");
            recordResult(inv.from(), "§f" + inv.targetName() + " §c拒绝了邀请 ✘（邀请按钮已恢复，可重新邀请）");
            CommTerminal.showHostPanel(from);
        } else {
            recordResult(inv.from(), "§f" + inv.targetName() + " §c拒绝了邀请 ✘（邀请按钮已恢复，可重新邀请）");
        }
        return true;
    }

    // ===== 状态查询（供房主面板渲染）=====

    /**
     * 被邀请方待处理邀请详情（§176 全息弹窗展示用）：
     * 返回 {@code [邀请方名, 游戏名, 关卡名, 剩余秒]}；无有效邀请返回 null。
     */
    public static String[] incomingDetail(UUID target) {
        Invite inv = INCOMING.get(target);
        if (inv == null || System.currentTimeMillis() >= inv.expiresAt()) return null;
        CommInviteBridge b = bridge;
        String[] detail = b != null ? b.roomDetail(inv.roomId()) : null;
        String gameName = detail != null && detail.length > 0 && !detail[0].isEmpty()
                ? detail[0] : inv.roomId();
        String levelName = detail != null && detail.length > 1 ? detail[1] : "";
        int left = (int) Math.max(0, (inv.expiresAt() - System.currentTimeMillis() + 999) / 1000);
        return new String[]{inv.fromName(), gameName, levelName, String.valueOf(left)};
    }

    /** 发起者是否有一份等待响应的邀请（按钮锁定中）。 */
    public static boolean hasPending(UUID from) { return OUTGOING.containsKey(from); }

    /** 发起者待处理邀请的目标名，无则 null。 */
    public static String pendingTargetName(UUID from) {
        Invite inv = OUTGOING.get(from);
        return inv != null ? inv.targetName() : null;
    }

    /** 发起者邀请剩余秒数（向上取整），无待处理邀请返回 0。 */
    public static int pendingSecondsLeft(UUID from) {
        Invite inv = OUTGOING.get(from);
        if (inv == null) return 0;
        return (int) Math.max(0, (inv.expiresAt() - System.currentTimeMillis() + 999) / 1000);
    }

    /** 发起者最近一条邀请结果（120 秒内有效），无则 null。 */
    public static String lastResult(UUID from) {
        Long at = LAST_RESULT_AT.get(from);
        if (at == null || System.currentTimeMillis() - at > RESULT_TTL_MS) return null;
        return LAST_RESULT.get(from);
    }

    private static void recordResult(UUID from, String msg) {
        LAST_RESULT.put(from, msg);
        LAST_RESULT_AT.put(from, System.currentTimeMillis());
    }

    /** 解除发起者锁定：清 action bar、记录结果。msg 为 null 时只清倒计时。 */
    private static void unlockFrom(Invite inv, String resultMsg) {
        ServerPlayer from = player(inv.from());
        if (from == null) {
            if (resultMsg != null) recordResult(inv.from(), resultMsg);
            return;
        }
        actionBar(from, "");
        if (resultMsg != null) {
            recordResult(inv.from(), resultMsg);
            from.sendSystemMessage(Component.literal("§6[房主面板] " + resultMsg));
        }
    }

    private static ServerPlayer player(UUID uuid) {
        try {
            var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
            return server != null ? server.getPlayerList().getPlayer(uuid) : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static void actionBar(ServerPlayer p, String text) {
        p.displayClientMessage(Component.literal(text), true);
    }

    private static void notifyFrom(Invite inv, String msg) {
        ServerPlayer from = player(inv.from());
        if (from != null) from.sendSystemMessage(Component.literal(msg));
    }

    private static net.minecraft.network.chat.MutableComponent button(String text, String hover, String command) {
        return Component.literal(text).withStyle(style -> style
                .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command))
                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                        Component.literal(hover + " §8" + command))));
    }
}

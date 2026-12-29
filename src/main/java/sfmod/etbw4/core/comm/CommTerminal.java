package sfmod.etbw4.core.comm;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 星际通信终端（demo37.2 起归属<b>核心模组</b>）：按 G（或 {@code /etbw4 comm}）
 * 在聊天栏弹出的可点击菜单。
 *
 * <p>当前为调试态：{@link CommModuleHandler#REQUIRE_INSTALLED_SHIP} = {@code false}，
 * 无条件打开（Unbound 槽位封死第三方模块，暂不做模块门槛）。待 Unbound 开放自定义
 * 模块注册后把该开关改回 {@code true}，即恢复「乘坐已装模块飞船」的原设计。</p>
 *
 * <p>核心负责<b>框架</b>：</p>
 * <ul>
 *   <li>乘坐/模块校验（{@link CommModuleHandler#ridingInstalledShip}，受开关控制）与链路状态头；</li>
 *   <li><b>内容扩展点</b>：已注册的 {@link CommSectionProvider} 依序追加功能区
 *       （etbw4-minigame 注册 NPC 任务 / 领取奖励 / 小游戏 / 房主玩家列表等区）；</li>
 *   <li><b>邀请状态区</b>：发起者的邀请按钮状态（锁定倒计时/可用）与最近邀请结果。</li>
 * </ul>
 */
public final class CommTerminal {
    private CommTerminal() {}

    /** 已注册的内容扩展（扩展模组初始化时注册）。 */
    private static final List<CommSectionProvider> PROVIDERS = new CopyOnWriteArrayList<>();

    /** 注册内容扩展区（幂等）。 */
    public static void registerSection(CommSectionProvider provider) {
        if (!PROVIDERS.contains(provider)) PROVIDERS.add(provider);
    }

    /** 打开通信终端（服务端校验：须乘坐已装模块的飞船）。返回是否成功。 */
    public static boolean open(ServerPlayer player) {
        if (!CommModuleHandler.ridingInstalledShip(player)) {
            player.sendSystemMessage(Component.literal(
                    "§c[星际通信] §7需要乘坐§f已安装星际通信模块§7的飞船才能远程通信。"
                            + "§8（手持模块右键飞船即可安装）"));
            return false;
        }
        // §186 扩展点分流：依次询问已注册的附属模组是否接管本次打开。
        // 小游戏邀请弹窗等功能由 etbw4-minigame 通过 onCommOpen 实现并自带；
        // 核心不识别任何具体模组、不含弹窗逻辑、不反射 uistyle。无 provider 接管时
        // 行为与旧版一致（继续走常规终端面板）。
        for (CommSectionProvider p : PROVIDERS) {
            try {
                if (p.onCommOpen(player)) return true;
            } catch (Throwable ignored) {
                // 某扩展接管失败不影响其他扩展与常规面板
            }
        }
        // §84 进阶分流：进阶模块（或调试直连态）→ 双子页 GUI；基础 → 聊天菜单。
        // 调试态（REQUIRE_INSTALLED_SHIP=false）无条件走 GUI，便于实机验证橱窗/兑换功能。
        boolean advanced = !CommModuleHandler.REQUIRE_INSTALLED_SHIP
                || CommModuleHandler.ridingAdvancedShip(player);
        if (advanced) {
            List<String> textLines = new ArrayList<>();
            for (Component c : collectCommLines(player)) textLines.add(c.getString());
            sfmod.etbw4.core.network.Etbw4Network.sendOpenAdvanced(player, textLines);
            return true;
        }
        for (Component c : collectCommLines(player)) player.sendSystemMessage(c);
        return true;
    }

    /** 收集通信页全部文本行（SectionProvider 区 + 邀请状态区 + 头尾），GUI 与聊天菜单共用。 */
    private static List<Component> collectCommLines(ServerPlayer player) {
        String ship = CommModuleHandler.shipLabel(player);
        List<Component> lines = new ArrayList<>();
        lines.add(line("§6═══════ 📡 星际通信终端 ═══════"));
        if (CommModuleHandler.REQUIRE_INSTALLED_SHIP) {
            lines.add(line("§7链路：§f" + ship + " §8· 通信模块 ✓ 在线"));
        } else {
            lines.add(line("§7链路：§f" + ship + " §8· §e调试直连（暂不校验通信模块）"));
        }
        for (CommSectionProvider p : PROVIDERS) {
            try {
                lines.addAll(p.sections(player));
            } catch (Throwable t) {
                lines.add(line("§8  · （某扩展区加载失败：" + t.getClass().getSimpleName() + "）"));
            }
        }
        appendInviteSection(lines, player);
        lines.add(line("§8── 通信结束 · G 键随时呼出 ──"));
        return lines;
    }

    /**
     * 房主面板刷新（邀请事件后由 {@code CommInviteManager} 调用）：
     * 展示「对方是否接受」、最新玩家列表与邀请按钮状态。
     */
    public static void showHostPanel(ServerPlayer player) {
        List<Component> lines = new ArrayList<>();
        lines.add(line("§6─── 📡 房主面板 · 邀请状态刷新 ───"));
        for (CommSectionProvider p : PROVIDERS) {
            try {
                lines.addAll(p.refreshSections(player));
            } catch (Throwable ignored) {}
        }
        appendInviteSection(lines, player);
        lines.add(line("§8──（G 键呼出完整通信终端）──"));
        for (Component c : lines) player.sendSystemMessage(c);
    }

    /** 邀请状态区：按钮锁定/可用 + 最近邀请结果。 */
    private static void appendInviteSection(List<Component> lines, ServerPlayer player) {
        lines.add(line("§e◆ 联机邀请"));
        if (CommInviteManager.hasPending(player.getUUID())) {
            int left = CommInviteManager.pendingSecondsLeft(player.getUUID());
            lines.add(line("§8  ▣ [邀请 <" + CommInviteManager.pendingTargetName(player.getUUID()) + ">] "
                    + "等待对方接受（§8剩余 " + left + "s§8）— 对方响应前不可重新邀请"));
        } else {
            lines.add(click("§b  ✚ 邀请玩家联机 §8(用法: /etbw4 invite <玩家>)",
                    "§7点击查看邀请用法；60 秒未响应自动恢复按钮",
                    "/etbw4 help invite"));
        }
        String result = CommInviteManager.lastResult(player.getUUID());
        if (result != null) {
            lines.add(line("§7  最近邀请结果：§r" + result));
        }
    }

    // ===== 组件工具 =====

    private static Component line(String text) {
        return Component.literal(text);
    }

    /** 可点击文本：点击执行命令，悬停显示说明。 */
    private static MutableComponent click(String text, String hover, String command) {
        return Component.literal(text)
                .withStyle(style -> style
                        .withColor(ChatFormatting.WHITE)
                        .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command))
                        .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                                Component.literal(hover + " §8" + command))));
    }
}

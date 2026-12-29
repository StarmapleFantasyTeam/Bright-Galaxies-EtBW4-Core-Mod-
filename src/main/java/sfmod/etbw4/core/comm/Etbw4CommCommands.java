package sfmod.etbw4.core.comm;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 星际通信命令（归属核心模组）：
 * <ul>
 *   <li>{@code /etbw4 comm}：呼出星际通信终端（等价按 G 键）；</li>
 *   <li>{@code /etbw4 invite <玩家>}：邀请联机对战（对方响应前按钮锁定 + 实时倒计时）；</li>
 *   <li>{@code /etbw4 accept|deny <发起者>}：接受 / 拒绝邀请（60 秒后默认拒绝）。</li>
 * </ul>
 *
 * <p>说明：{@code /etbw4} 根节点可能已被客户端视觉指令注册——本类智能挂载
 * （根节点存在则往里加子命令，否则自建）。minigame 的 {@code /minigame comm|invite|...}
 * 作为兼容入口继续可用（内部委托到这里）。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class Etbw4CommCommands {

    private Etbw4CommCommands() {}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        var dispatcher = event.getDispatcher();

        CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild("etbw4");
        if (root == null) {
            root = dispatcher.register(Commands.literal("etbw4"));
        }
        LiteralArgumentBuilder<CommandSourceStack> comm = Commands.literal("comm")
                .executes(ctx -> open(ctx.getSource().getPlayerOrException()));
        LiteralArgumentBuilder<CommandSourceStack> invite = Commands.literal("invite")
                .then(Commands.argument("player", EntityArgument.player())
                        .executes(ctx -> invite(ctx.getSource().getPlayerOrException(),
                                EntityArgument.getPlayer(ctx, "player"))));
        LiteralArgumentBuilder<CommandSourceStack> accept = Commands.literal("accept")
                .then(Commands.argument("from", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .executes(ctx -> accept(ctx.getSource().getPlayerOrException(),
                                com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "from"))));
        LiteralArgumentBuilder<CommandSourceStack> deny = Commands.literal("deny")
                .then(Commands.argument("from", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .executes(ctx -> deny(ctx.getSource().getPlayerOrException(),
                                com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "from"))));

        // 幂等挂载：minigame 委托 / 本体注册不会重复添加（Brigadier 重复注册会抛异常）
        if (root.getChild("comm") == null) root.addChild(comm.build());
        if (root.getChild("invite") == null) root.addChild(invite.build());
        if (root.getChild("accept") == null) root.addChild(accept.build());
        if (root.getChild("deny") == null) root.addChild(deny.build());
    }

    private static int open(ServerPlayer player) {
        return CommTerminal.open(player) ? 1 : 0;
    }

    private static int invite(ServerPlayer from, ServerPlayer target) {
        return CommInviteManager.invite(from, target.getName().getString()) ? 1 : 0;
    }

    private static int accept(ServerPlayer target, String from) {
        return CommInviteManager.accept(target, from) ? 1 : 0;
    }

    private static int deny(ServerPlayer target, String from) {
        return CommInviteManager.deny(target, from) ? 1 : 0;
    }
}

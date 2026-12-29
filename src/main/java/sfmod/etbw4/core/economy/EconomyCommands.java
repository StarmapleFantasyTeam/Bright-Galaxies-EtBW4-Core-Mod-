package sfmod.etbw4.core.economy;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import sfmod.etbw4.core.Etbw4Core;

import java.util.Collection;
import java.util.List;

/**
 * 经济命令（归属核心模组，demo37.3 自 minigame 迁入——货币与商店类 NPC 属通用内容）：
 * <ul>
 *   <li>{@code /etbw4 coin}：查询 SC（星尘信用点 / galaxy_coin）余额；</li>
 *   <li>{@code /etbw4 shop}：查看 SC 商店商品表（{@link ShopRegistry}）；</li>
 *   <li>{@code /etbw4cheat add_money <int> [targets]}：增减 SC（作弊，OP 权限 2）；</li>
 *   <li>{@code /etbw4cheat buy <item>}：免花费购买商品（作弊，OP 权限 2）。</li>
 * </ul>
 *
 * <p>{@code /etbw4} 根节点智能挂载（存在则往里加子命令，否则自建）；
 * {@code /etbw4cheat} 根节点由 {@code sfmod.etbw4.core.cheat.Etbw4CheatCommands} 注册，
 * 此处同样幂等挂载。提示文本沿用 {@code etbw4.minigame.cmd.*} 系列语言键
 * （键全局合并；由 minigame lang 提供——移除该键时需同步迁到本模组 lang）。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class EconomyCommands {

    private EconomyCommands() {}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        var dispatcher = event.getDispatcher();

        // ===== /etbw4 coin | shop（根节点幂等挂载）=====
        CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild("etbw4");
        if (root == null) {
            root = dispatcher.register(Commands.literal("etbw4"));
        }
        if (root.getChild("coin") == null) {
            root.addChild(Commands.literal("coin")
                    .executes(ctx -> balance(ctx.getSource())).build());
        }
        if (root.getChild("shop") == null) {
            root.addChild(Commands.literal("shop")
                    .executes(ctx -> shop(ctx.getSource())).build());
        }

        // ===== /etbw4cheat add_money | buy（作弊，OP 权限 2，根节点幂等挂载）=====
        CommandNode<CommandSourceStack> cheatRoot = dispatcher.getRoot().getChild("etbw4cheat");
        if (cheatRoot == null) {
            cheatRoot = dispatcher.register(Commands.literal("etbw4cheat")
                    .requires(src -> src.hasPermission(2)));
        }
        if (cheatRoot.getChild("add_money") == null) {
            LiteralArgumentBuilder<CommandSourceStack> addMoney = Commands.literal("add_money")
                    .requires(src -> src.hasPermission(2))
                    .then(Commands.argument("amount", IntegerArgumentType.integer())
                            .then(Commands.argument("targets", EntityArgument.players())
                                    .executes(ctx -> addMoney(ctx.getSource(),
                                            IntegerArgumentType.getInteger(ctx, "amount"),
                                            EntityArgument.getPlayers(ctx, "targets"))))
                            .executes(ctx -> addMoney(ctx.getSource(),
                                    IntegerArgumentType.getInteger(ctx, "amount"),
                                    List.of(ctx.getSource().getPlayerOrException()))));
            cheatRoot.addChild(addMoney.build());
        }
        if (cheatRoot.getChild("buy") == null) {
            LiteralArgumentBuilder<CommandSourceStack> buy = Commands.literal("buy")
                    .requires(src -> src.hasPermission(2))
                    .then(Commands.argument("item", StringArgumentType.word())
                            .suggests((c, b) -> SharedSuggestionProvider.suggest(
                                    ShopRegistry.ids().toArray(new String[0]), b))
                            .executes(ctx -> buy(ctx.getSource().getPlayerOrException(),
                                    StringArgumentType.getString(ctx, "item"))));
            cheatRoot.addChild(buy.build());
        }
    }

    /** 多行文本合并下发（本地化行组件逐行拼接）。 */
    private static Component joinLines(List<Component> lines) {
        MutableComponent out = Component.empty();
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) out = out.append("\n");
            out = out.append(lines.get(i));
        }
        return out;
    }

    // ===== 实现 =====

    private static int balance(CommandSourceStack src) {
        StardustCredits credits = StardustCredits.get(src.getServer().overworld());
        if (src.getEntity() instanceof ServerPlayer p) {
            p.sendSystemMessage(Component.translatable("etbw4.minigame.cmd.balance", credits.get(p.getUUID())));
            return 1;
        }
        src.sendSuccess(() -> Component.translatable("etbw4.minigame.cmd.balance_console"), false);
        return 1;
    }

    private static int addMoney(CommandSourceStack src, int amount, Collection<ServerPlayer> targets) {
        StardustCredits credits = StardustCredits.get(src.getServer().overworld());
        for (ServerPlayer p : targets) {
            long now = credits.add(p.getUUID(), amount);
            p.sendSystemMessage(Component.translatable("etbw4.minigame.cmd.money_changed",
                    (amount >= 0 ? "+" : "") + amount, now));
        }
        src.sendSuccess(() -> Component.translatable("etbw4.minigame.cmd.money_adjusted", targets.size()), false);
        return 1;
    }

    private static int buy(ServerPlayer player, String itemId) {
        ShopRegistry.Entry entry = ShopRegistry.get(itemId);
        if (entry == null) {
            player.sendSystemMessage(Component.translatable("etbw4.minigame.cmd.unknown_item",
                    itemId, String.join(", ", ShopRegistry.ids())));
            return 0;
        }
        // 作弊：直接发货不扣款
        var item = net.minecraft.core.registries.BuiltInRegistries.ITEM.get(entry.item());
        if (item == null) {
            player.sendSystemMessage(Component.translatable("etbw4.minigame.cmd.item_not_registered", entry.item()));
            return 0;
        }
        player.getInventory().add(new net.minecraft.world.item.ItemStack(item, entry.count()));
        player.sendSystemMessage(Component.translatable("etbw4.minigame.cmd.buy_cheat",
                Component.translatable(entry.nameKey()), entry.count(), entry.price()));
        return 1;
    }

    private static int shop(CommandSourceStack src) {
        List<Component> lines = new java.util.ArrayList<>();
        lines.add(Component.translatable("etbw4.minigame.cmd.shop_header"));
        lines.add(Component.translatable("etbw4.minigame.cmd.shop_real"));
        for (ShopRegistry.Entry e : ShopRegistry.all()) {
            Component tag = e.kind() == ShopRegistry.Kind.REAL_ITEM
                    ? Component.translatable("etbw4.minigame.cmd.shop_tag_real")
                    : Component.translatable("etbw4.minigame.cmd.shop_tag_upgrade");
            lines.add(Component.translatable("etbw4.minigame.cmd.shop_item",
                    tag, e.id(), Component.translatable(e.nameKey()), e.count(), e.price()));
        }
        src.sendSuccess(() -> joinLines(lines), false);
        return 1;
    }
}

package sfmod.etbw4.core.cheat;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.planet.PlanetData;
import sfmod.etbw4.core.planet.PlanetRegistry;
import sfmod.etbw4.core.planet.env.PlanetEnvs;
import sfmod.etbw4.core.planet.env.PlanetWeatherState;

/**
 * 作弊指令清单（demo21，需 OP 权限 2，与视觉类 /etbw4 指令分离）。
 *
 * <p>全部子命令均使用<b>字面量节点</b>或<b>建议器</b>，聊天栏 Tab 键全程可补全：</p>
 * <ul>
 *   <li>{@code /etbw4cheat debug [true|false]}：调试模式（BoolArgument 自带补全）；</li>
 *   <li>{@code /etbw4cheat planet_weather ...}：星球天气查询 / 设定；</li>
 *   <li>{@code /etbw4cheat planet_weather}：裸指令查询当前维度天气状态；</li>
 *   <li>{@code /etbw4cheat planet_weather <clear|flame_rain|vortex_storm|windrite_hail|storm> [秒]}：
 *       字面量节点原生补全——覆盖 14078 后的全部自定义天气。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class Etbw4CheatCommands {

    private Etbw4CheatCommands() {
    }

    /** 星球 id 建议器：Tab 补全全部已加载星球 id 路径（建议时即时加载注册表 + 服务端维度兜底）。 */
    private static final SuggestionProvider<CommandSourceStack> PLANET_SUGGESTIONS =
            (ctx, builder) -> {
                try {
                    // 注册表只在星图/跃迁时加载——建议器必须自己确保已加载
                    PlanetRegistry.load(ctx.getSource().getServer().getResourceManager());
                    for (PlanetData p : PlanetRegistry.planets()) {
                        if (p.visitable()) {
                            builder.suggest(p.id().getPath());
                        }
                    }
                } catch (Exception ignored) {
                    // 注册表加载失败时静默（维度兜底仍可补全）
                }
                try {
                    for (net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> key
                            : ctx.getSource().getServer().levelKeys()) {
                        if (key.location().getNamespace().equals("etbw4")) {
                            builder.suggest(key.location().getPath());
                        }
                    }
                } catch (Exception ignored) {
                }
                return builder.buildFuture();
            };

    /** 星球维度建议器：Tab 补全本服务器全部 etbw4 命名空间维度（如 etbw4:kausia）。 */
    private static final SuggestionProvider<CommandSourceStack> DIMENSION_SUGGESTIONS =
            (ctx, builder) -> {
                try {
                    for (net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> key
                            : ctx.getSource().getServer().levelKeys()) {
                        if (key.location().getNamespace().equals("etbw4")) {
                            builder.suggest(key.location().toString());
                            builder.suggest(key.location().getPath());
                        }
                    }
                } catch (Exception ignored) {
                }
                return builder.buildFuture();
            };

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                LiteralArgumentBuilder.<CommandSourceStack>literal("etbw4cheat")
                        .requires(source -> source.hasPermission(2))
                        .then(net.minecraft.commands.Commands.literal("debug")
                                .executes(ctx -> {
                                    boolean on = CheatMode.isDebug();
                                    ctx.getSource().sendSuccess(() -> Component.translatable(
                                            on ? "msg.etbw4_core.cmd.debug_query_on"
                                               : "msg.etbw4_core.cmd.debug_query_off"), false);
                                    return 1;
                                })
                                .then(net.minecraft.commands.Commands.argument("enabled", BoolArgumentType.bool())
                                        .executes(ctx -> {
                                            boolean v = BoolArgumentType.getBool(ctx, "enabled");
                                            CheatMode.setDebug(v);
                                            ServerPlayer player = ctx.getSource().getPlayer();
                                            String key = v ? "msg.etbw4_core.cmd.debug_on"
                                                           : "msg.etbw4_core.cmd.debug_off";
                                            ctx.getSource().sendSuccess(() -> Component.translatable(key), true);
                                            if (player != null) {
                                                player.displayClientMessage(
                                                        Component.translatable(key), true);
                                            }
                                            return 1;
                                        })))
                        // —— 星球天气切换（R9，demo21 重构为字面量节点：全程 Tab 补全）——
                        // clear=晴 / rain=星球天气（灼焰星烈焰雨、寒涡星风暴）/ thunder=雨+雷
                        .then(weatherNode()));

        // —— 把外星天气追加到原版 /weather 命令树，与其共用同一套桥接执行逻辑 ——
        // 原版 clear/rain/thunder 保持不变，仅追加外星天气字面量子节点；
        // 字面量节点天然进入 tab 补全候选，无需额外 suggestion provider。
        appendToVanillaWeather(event);
    }

    /** 往原版 {@code /weather} 节点下追加外星天气字面量（失败静默，不影响启动）。 */
    private static void appendToVanillaWeather(RegisterCommandsEvent event) {
        try {
            com.mojang.brigadier.tree.CommandNode<CommandSourceStack> weather =
                    event.getDispatcher().getRoot().getChild("weather");
            if (weather == null) return;
            for (String w : PlanetWeatherBridge.ALIEN_WEATHERS) {
                // 已存在同名子节点则跳过（防重复注册）
                if (weather.getChild(w) != null) continue;
                weather.addChild(PlanetWeatherBridge.literalNode(w).build());
            }
        } catch (Throwable ignored) {
            // 原版命令树结构差异时静默降级：planet_weather 仍完整可用
        }
    }

    /**
     * {@code planet_weather} 子树（V7.1 §14.5：星球<b>自定义天气类型</b> + 维度补全）：
     * <ul>
     *   <li>裸指令：查询当前维度天气状态（类型 + 剩余秒）；</li>
     *   <li>{@code <clear|flame_rain|vortex_storm|windrite_hail> [秒]}：对当前维度设定
     *       自定义天气（storm 为 vortex_storm 的兼容别名）；</li>
     *   <li>{@code <维度> [<天气> [秒]]}：对任意星球维度查询/设定
     *       （{@code <维度>} 由 {@link #DIMENSION_SUGGESTIONS} Tab 补全）。</li>
     * </ul>
     */
    private static LiteralArgumentBuilder<CommandSourceStack> weatherNode() {
        LiteralArgumentBuilder<CommandSourceStack> node =
                net.minecraft.commands.Commands.literal("planet_weather")
                        .executes(ctx -> weatherQuery(ctx, ctx.getSource().getLevel()));
        // 当前维度：从共用天气清单生成字面量节点（含 silver_fall，tab 补全自动同步）
        for (String w : PlanetWeatherBridge.ALL_WEATHERS) {
            node.then(weatherLiteral(w));
        }
        node.then(weatherLiteral("storm")); // 兼容别名
        // 指定星球维度（Tab 补全）后查询/设天气，同样从共用清单生成
        com.mojang.brigadier.builder.RequiredArgumentBuilder<CommandSourceStack, String> dimNode =
                net.minecraft.commands.Commands.argument("dimension", StringArgumentType.string())
                        .suggests(DIMENSION_SUGGESTIONS)
                        .executes(ctx -> weatherQuery(ctx, resolveTargetLevel(ctx)));
        for (String w : PlanetWeatherBridge.ALL_WEATHERS) {
            dimNode.then(weatherLiteral(w));
        }
        dimNode.then(weatherLiteral("storm"));
        node.then(dimNode);
        return node;
    }

    /**
     * 单个天气字面量节点：{@code <literal> [秒]}。
     * 走 {@link PlanetWeatherBridge} 统一执行（与原版 weather 共用一套语义）。
     */
    private static LiteralArgumentBuilder<CommandSourceStack> weatherLiteral(String name) {
        return PlanetWeatherBridge.literalNode(name);
    }

    /** 查询维度天气状态（自定义类型 + 剩余秒）。 */
    private static int weatherQuery(CommandContext<CommandSourceStack> ctx, ServerLevel level) {
        PlanetEnvs.WeatherKind kind = PlanetWeatherState.current(level);
        int remain = PlanetWeatherState.remainingSeconds(level);
        ctx.getSource().sendSuccess(() -> Component.translatable(
                "msg.etbw4_core.cmd.weather_query",
                level.dimension().location().toString(),
                kind.id(),
                String.valueOf(remain)), false);
        return 1;
    }

    /** 目标维度：dimension 参数（若有）→ 按完整 id 或路径匹配服务器已加载维度；否则当前维度。 */
    private static ServerLevel resolveTargetLevel(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        String dimArg = null;
        try {
            dimArg = StringArgumentType.getString(ctx, "dimension");
        } catch (IllegalArgumentException ignored) {
        }
        if (dimArg == null || dimArg.isBlank()) {
            return source.getLevel();
        }
        ResourceLocation loc;
        try {
            loc = ResourceLocation.parse(dimArg.contains(":")
                    ? dimArg : "etbw4:" + dimArg);
        } catch (Exception e) {
            return source.getLevel();
        }
        for (ServerLevel level : source.getServer().getAllLevels()) {
            if (level.dimension().location().equals(loc)) {
                return level;
            }
        }
        // 路径兜底匹配（防命名空间笔误）
        for (ServerLevel level : source.getServer().getAllLevels()) {
            if (level.dimension().location().getPath().equals(loc.getPath())) {
                return level;
            }
        }
        return source.getLevel();
    }

    /** 机制参数设置反馈（写入 SERVER 配置，随服务器保存持久化）。 */
    private static int setMech(CommandContext<CommandSourceStack> ctx, String name, Object value) {
        String shown = value instanceof Boolean b ? (b ? "true" : "false") : String.valueOf(value);
        ctx.getSource().sendSuccess(() -> Component.translatable(
                "msg.etbw4_core.cmd.set", name, shown), true);
        return 1;
    }

    private static boolean setBool(net.neoforged.neoforge.common.ModConfigSpec.BooleanValue opt, boolean v) {
        opt.set(v);
        return v;
    }

    private static int setInt(net.neoforged.neoforge.common.ModConfigSpec.IntValue opt, int v) {
        opt.set(v);
        return v;
    }

}

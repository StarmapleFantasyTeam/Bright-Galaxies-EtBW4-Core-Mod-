package sfmod.etbw4.core.client;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.client.HoloEntityClassifier;
import sfmod.etbw4.core.config.Etbw4ClientConfig;

import java.util.List;
import java.util.Locale;

/**
 * 客户端视觉指令（demo19.1，均无需作弊权限）：
 * <ul>
 *   <li>{@code /etbw4 fancy_toast <true|false>}：全息进度弹窗（Holographic Fancy
 *       Toast）总开关——true=自研全息面板，false=原版 vanilla 风格 toast；
 *       同步写入客户端配置 {@code holographic_fancy_toast}；</li>
 *   <li>{@code /etbw4 shader <all|星球维度注册名> <true|false>}：全局或指定星球的
 *       自定义后处理着色器开关（如 {@code /etbw4 shader etbw4:cryora false}），
 *       同步写入客户端配置 {@code shader_enabled} / {@code shader_<星球>}。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class Etbw4ClientCommands {

    private Etbw4ClientCommands() {
    }

    /** shader 开关目标建议器（Tab 补全）：all + 全部已实装星球维度。 */
    private static final com.mojang.brigadier.suggestion.SuggestionProvider<net.minecraft.commands.CommandSourceStack>
            SHADER_TARGET_SUGGESTIONS = (ctx, builder) -> {
        builder.suggest("all");
        for (String dim : new String[]{"saleia", "proxima_b", "kausia", "cryora", "brotia",
                "melabyss", "orsonlis", "ceres", "titan", "pluto"}) {
            builder.suggest("etbw4:" + dim);
            builder.suggest(dim);
        }
        return builder.buildFuture();
    };

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        var dispatcher = event.getDispatcher();

        dispatcher.register(net.minecraft.commands.Commands.literal("etbw4")
                .then(net.minecraft.commands.Commands.literal("fancy_toast")
                        .then(net.minecraft.commands.Commands.argument("enabled", BoolArgumentType.bool())
                                .executes(ctx -> {
                                    boolean v = BoolArgumentType.getBool(ctx, "enabled");
                                    Etbw4ClientConfig.HOLO_FANCY_TOAST.set(v);
                                    feedback(ctx.getSource(), v
                                            ? "msg.etbw4_core.cmd.fancy_toast_on"
                                            : "msg.etbw4_core.cmd.fancy_toast_off");
                                    return 1;
                                })))
                .then(net.minecraft.commands.Commands.literal("arrival_toast")
                        .then(net.minecraft.commands.Commands.argument("enabled", BoolArgumentType.bool())
                                .executes(ctx -> {
                                    boolean v = BoolArgumentType.getBool(ctx, "enabled");
                                    Etbw4ClientConfig.ARRIVAL_TOAST_ENABLED.set(v);
                                    feedback(ctx.getSource(), v
                                            ? "msg.etbw4_core.cmd.arrival_toast_on"
                                            : "msg.etbw4_core.cmd.arrival_toast_off");
                                    return 1;
                                })))
                .then(net.minecraft.commands.Commands.literal("holopanel")
                        .then(net.minecraft.commands.Commands.literal("x")
                                .then(net.minecraft.commands.Commands.argument("percent", DoubleArgumentType.doubleArg(0.0, 100.0))
                                        .executes(ctx -> setPanelX(DoubleArgumentType.getDouble(ctx, "percent")))))
                        .then(net.minecraft.commands.Commands.literal("y")
                                .then(net.minecraft.commands.Commands.argument("percent", DoubleArgumentType.doubleArg(-1.0, 100.0))
                                        .executes(ctx -> setPanelY(DoubleArgumentType.getDouble(ctx, "percent")))))
                        .then(net.minecraft.commands.Commands.literal("scale")
                                .then(net.minecraft.commands.Commands.argument("value", DoubleArgumentType.doubleArg(0.5, 2.0))
                                        .executes(ctx -> setPanelScale(DoubleArgumentType.getDouble(ctx, "value"))))))
                .then(net.minecraft.commands.Commands.literal("shader")
                        .then(net.minecraft.commands.Commands.argument("target", StringArgumentType.string())
                                .suggests(SHADER_TARGET_SUGGESTIONS)
                                .then(net.minecraft.commands.Commands.argument("enabled", BoolArgumentType.bool())
                                        .executes(ctx -> {
                                            boolean v = BoolArgumentType.getBool(ctx, "enabled");
                                            String target = StringArgumentType.getString(ctx, "target")
                                                    .toLowerCase(Locale.ROOT);
                                            if (target.startsWith("etbw4:")) {
                                                target = target.substring("etbw4:".length());
                                            }
                                            String path = target;
                                            if (path.contains(":")) {
                                                path = path.substring(path.indexOf(':') + 1);
                                            }
                                            if ("all".equals(path)) {
                                                Etbw4ClientConfig.SHADER_ENABLED.set(v);
                                                feedback(ctx.getSource(), v
                                                        ? "msg.etbw4_core.cmd.shader_all_on"
                                                        : "msg.etbw4_core.cmd.shader_all_off");
                                            } else if (setPerDim(path, v)) {
                                                feedback(ctx.getSource(), Component.translatable(
                                                        v ? "msg.etbw4_core.cmd.shader_dim_on"
                                                          : "msg.etbw4_core.cmd.shader_dim_off",
                                                        "etbw4:" + path));
                                            } else {
                                                feedback(ctx.getSource(), "msg.etbw4_core.cmd.shader_unknown");
                                            }
                                            return 1;
                                        })))));

        // —— V7.2 §14.10：实体扫描开关与自定义着色（均非作弊，写回客户端配置）——
        dispatcher.register(net.minecraft.commands.Commands.literal("etbw4")
                .then(net.minecraft.commands.Commands.literal("hologram")
                        .then(net.minecraft.commands.Commands.literal("entity")
                                .then(net.minecraft.commands.Commands.argument("enabled", BoolArgumentType.bool())
                                        .executes(ctx -> {
                                            boolean v = BoolArgumentType.getBool(ctx, "enabled");
                                            Etbw4ClientConfig.ENTITY_HOLOGRAM_ENABLED.set(v);
                                            feedback(ctx.getSource(), v
                                                    ? "msg.etbw4_core.cmd.holo_entity_on"
                                                    : "msg.etbw4_core.cmd.holo_entity_off");
                                            return 1;
                                        })))
                        .then(net.minecraft.commands.Commands.literal("color")
                                .then(net.minecraft.commands.Commands.argument("entityId", StringArgumentType.string())
                                        .suggests(HOLO_ENTITY_SUGGESTIONS)
                                        .then(net.minecraft.commands.Commands.argument("color", StringArgumentType.string())
                                                .executes(ctx -> setHoloColor(ctx.getSource(),
                                                        StringArgumentType.getString(ctx, "entityId"),
                                                        StringArgumentType.getString(ctx, "color"))))))));
    }

    /** 实体着色指令的实体 id 建议器（Tab 补全）：全部已注册实体 + 现有自定义项。 */
    private static final SuggestionProvider<CommandSourceStack> HOLO_ENTITY_SUGGESTIONS =
            (ctx, builder) -> {
                for (ResourceLocation rl : BuiltInRegistries.ENTITY_TYPE.keySet()) {
                    builder.suggest(rl.toString());
                }
                for (String k : HoloEntityClassifier.customColors().keySet()) {
                    builder.suggest(k);
                }
                return builder.buildFuture();
            };

    /** /etbw4 hologram color <实体id> <#RRGGBB>：即时设色并写回客户端配置。 */
    private static int setHoloColor(CommandSourceStack source, String idStr, String colorStr) {
        String key = idStr.trim().toLowerCase(Locale.ROOT);
        if (key.indexOf(':') < 0) key = "minecraft:" + key;
        if (!HoloEntityClassifier.isKnownEntity(key)) {
            feedback(source, "msg.etbw4_core.cmd.holo_unknown_entity");
            return 0;
        }
        int rgb = HoloEntityClassifier.parseHexColor(colorStr);
        if (rgb < 0) {
            feedback(source, "msg.etbw4_core.cmd.holo_color_badformat");
            return 0;
        }
        List<String> next = HoloEntityClassifier.putCustom(key, rgb);
        try {
            Etbw4ClientConfig.ENTITY_HOLOGRAM_CUSTOM_COLORS.set(next);
        } catch (Exception e) {
            feedback(source, "msg.etbw4_core.cmd.holo_color_writefail");
            return 0;
        }
        feedback(source, Component.translatable("msg.etbw4_core.cmd.holo_color_set", key, colorStr));
        return 1;
    }

    private static boolean setPerDim(String dimPath, boolean v) {
        return switch (dimPath) {
            case "cryora" -> set(Etbw4ClientConfig.SHADER_CRYORA, v);
            case "kausia" -> set(Etbw4ClientConfig.SHADER_KAUSIA, v);
            case "brotia" -> set(Etbw4ClientConfig.SHADER_BROTIA, v);
            case "melabyss" -> set(Etbw4ClientConfig.SHADER_MELABYSS, v);
            case "saleia" -> set(Etbw4ClientConfig.SHADER_SALEIA, v);
            case "proxima_b" -> set(Etbw4ClientConfig.SHADER_PROXIMA_B, v);
            case "orsonlis" -> set(Etbw4ClientConfig.SHADER_ORSONLIS, v);
            case "ceres" -> set(Etbw4ClientConfig.SHADER_CERES, v);
            case "titan" -> set(Etbw4ClientConfig.SHADER_TITAN, v);
            case "pluto" -> set(Etbw4ClientConfig.SHADER_PLUTO, v);
            default -> false;
        };
    }

    private static boolean set(net.neoforged.neoforge.common.ModConfigSpec.BooleanValue value, boolean v) {
        try {
            value.set(v);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // —— demo20.1：全息面板位置 / 缩放快捷指令（写回客户端配置，立即生效） ——

    private static int setPanelX(double v) {
        try {
            Etbw4ClientConfig.HOLO_PANEL_X_PERCENT.set(v);
            ok(Component.literal(String.format("全息面板锚点 X = %.0f%%（立即生效，已写入配置）", v)));
        } catch (Exception e) {
            ok(Component.literal("写入配置失败: " + e));
        }
        return 1;
    }

    private static int setPanelY(double v) {
        try {
            Etbw4ClientConfig.HOLO_PANEL_Y_PERCENT.set(v);
            ok(v < 0
                    ? Component.literal("全息面板锚点 Y = 各面板默认位置（已写入配置）")
                    : Component.literal(String.format("全息面板锚点 Y = %.0f%%（立即生效，已写入配置）", v)));
        } catch (Exception e) {
            ok(Component.literal("写入配置失败: " + e));
        }
        return 1;
    }

    private static int setPanelScale(double v) {
        try {
            Etbw4ClientConfig.HOLO_PANEL_SCALE.set(v);
            ok(Component.literal(String.format("全息面板缩放 = %.2f×（立即生效，已写入配置）", v)));
        } catch (Exception e) {
            ok(Component.literal("写入配置失败: " + e));
        }
        return 1;
    }

    private static void ok(Component msg) {
        net.minecraft.client.Minecraft.getInstance().player
                .displayClientMessage(msg, false);
    }

    private static void feedback(net.minecraft.commands.CommandSourceStack source, String key) {
        source.sendSuccess(() -> Component.translatable(key), false);
    }

    private static void feedback(net.minecraft.commands.CommandSourceStack source, Component msg) {
        source.sendSuccess(() -> msg, false);
    }
}

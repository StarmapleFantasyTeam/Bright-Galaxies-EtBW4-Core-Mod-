package sfmod.etbw4.mobile.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import sfmod.etbw4.mobile.Etbw4Mobile;
import sfmod.etbw4.mobile.config.Etbw4MobileConfig;
import sfmod.etbw4.mobile.env.MobileEnv;
import sfmod.etbw4.mobile.holo.HoloPolicyBridge;
import sfmod.etbw4.mobile.sable.DependencyBridgeCheck;
import sfmod.etbw4.mobile.shader.MobileShaderGate;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

import static com.mojang.brigadier.builder.LiteralArgumentBuilder.literal;

/**
 * 客户端指令 {@code /etbw4mobile}（无需作弊权限）：
 * <pre>
 *   /etbw4mobile status                         环境与策略诊断
 *   /etbw4mobile shaders &lt;auto|off|lite|full&gt;   着色器策略（同步写配置）
 *   /etbw4mobile holo &lt;auto|instant|fade|full&gt;  全息 UI 动画分级（写配置）
 * </pre>
 */
@EventBusSubscriber(modid = Etbw4Mobile.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class Etbw4MobileCommands {

    private Etbw4MobileCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterClientCommandsEvent event) {
        LiteralArgumentBuilder<CommandSourceStack> root = literal("etbw4mobile");

        root.then(LiteralArgumentBuilder.<CommandSourceStack>literal("status").executes(ctx -> {
            status();
            return 1;
        }));

        root.then(LiteralArgumentBuilder.<CommandSourceStack>literal("shaders")
                .then(RequiredArgumentBuilder.<CommandSourceStack, String>argument("mode", StringArgumentType.word())
                        .suggests((ctx, b) -> suggest(b, Etbw4MobileConfig.names(Etbw4MobileConfig.ShaderStrategy.values())))
                        .executes(ctx -> {
                            String mode = StringArgumentType.getString(ctx, "mode");
                            if (Etbw4MobileConfig.setShaderStrategy(mode)) {
                                msg(Component.translatable("etbw4mobile.cmd.set", "shader_strategy", mode));
                            } else {
                                msg(Component.translatable("etbw4mobile.cmd.invalid_mode", mode,
                                        String.join(", ", Etbw4MobileConfig.names(Etbw4MobileConfig.ShaderStrategy.values()))));
                            }
                            return 1;
                        })));

        root.then(LiteralArgumentBuilder.<CommandSourceStack>literal("holo")
                .then(RequiredArgumentBuilder.<CommandSourceStack, String>argument("mode", StringArgumentType.word())
                        .suggests((ctx, b) -> suggest(b, Etbw4MobileConfig.names(Etbw4MobileConfig.HoloTier.values())))
                        .executes(ctx -> {
                            String mode = StringArgumentType.getString(ctx, "mode");
                            if (Etbw4MobileConfig.setHoloTier(mode)) {
                                msg(Component.translatable("etbw4mobile.cmd.set", "holo_tier", mode));
                            } else {
                                msg(Component.translatable("etbw4mobile.cmd.invalid_mode", mode,
                                        String.join(", ", Etbw4MobileConfig.names(Etbw4MobileConfig.HoloTier.values()))));
                            }
                            return 1;
                        })));

        event.getDispatcher().register(root);
    }

    // ------------------------------------------------------------------ status

    private static void status() {
        String v = Etbw4Mobile.VERSION;
        line(Component.translatable("etbw4mobile.status.header", v));

        // 平台
        if (MobileEnv.isMobile()) {
            line(Component.translatable("etbw4mobile.status.platform.mobile", MobileEnv.deviceAbi()));
        } else {
            line(Component.translatable("etbw4mobile.status.platform.desktop"));
        }

        // GPU
        String gpu = MobileEnv.gpuRenderer();
        if (gpu == null) {
            line(Component.translatable("etbw4mobile.status.gpu.unknown"));
        } else {
            List<String> flags = MobileEnv.gpuFlags();
            line(Component.translatable("etbw4mobile.status.gpu", gpu,
                    flags.isEmpty() ? "-" : String.join(", ", flags)));
        }

        // 着色器策略
        Etbw4MobileConfig.ShaderStrategy st = Etbw4MobileConfig.shaderStrategySafe();
        boolean blocked = MobileShaderGate.blockPostChain();
        line(Component.translatable("etbw4mobile.status.shader",
                st.name().toLowerCase(Locale.ROOT),
                blocked
                        ? Component.translatable("etbw4mobile.status.shader.blocked").getString()
                        : Component.translatable("etbw4mobile.status.shader.allowed").getString()));

        // 全息动画分级（解析后实际生效的 tier）
        line(Component.translatable("etbw4mobile.status.holo",
                HoloPolicyBridge.isInstalled()
                        ? resolveTierName()
                        : Component.translatable("etbw4mobile.status.holo.native").getString()));

        // 依赖模组状态
        line(Component.translatable("etbw4mobile.status.deps", depsLine()));
    }

    private static String resolveTierName() {
        // 与 HoloPolicyBridge.resolve() 同源，仅用于展示
        Etbw4MobileConfig.HoloTier t = Etbw4MobileConfig.holoTierSafe();
        if (t != Etbw4MobileConfig.HoloTier.AUTO) return t.name().toLowerCase(Locale.ROOT);
        return (MobileEnv.isMobile() || Etbw4MobileConfig.applyOnDesktopSafe())
                ? "instant" : "full";
    }

    private static String depsLine() {
        return "etbw4_core " + mark(DependencyBridgeCheck.loaded("etbw4_core"))
                + " · create " + mark(DependencyBridgeCheck.loaded("create"))
                + " · stellaris " + mark(DependencyBridgeCheck.loaded("stellaris"))
                + " · aerowarptics " + mark(DependencyBridgeCheck.loaded("aerowarptics"))
                + " · sable " + mark(DependencyBridgeCheck.loaded("sable"))
                + " · sablebridge " + mark(DependencyBridgeCheck.loaded("sablebridge"));
    }

    private static String mark(boolean ok) {
        return ok ? "✓" : "✗";
    }

    // ------------------------------------------------------------------

    private static CompletableFuture<Suggestions> suggest(SuggestionsBuilder b, String[] options) {
        String remaining = b.getRemaining().toLowerCase(Locale.ROOT);
        for (String o : options) {
            if (o.startsWith(remaining)) b.suggest(o);
        }
        return b.buildFuture();
    }

    private static void line(Component c) {
        msg(c);
    }

    private static void msg(Component c) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            mc.player.displayClientMessage(c, false);
        }
    }
}

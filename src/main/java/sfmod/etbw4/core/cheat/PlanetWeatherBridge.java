package sfmod.etbw4.core.cheat;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import sfmod.etbw4.core.planet.env.PlanetEnvs;
import sfmod.etbw4.core.planet.env.PlanetWeatherState;

import java.util.List;

/**
 * 星球天气命令的<b>共用桥接</b>：{@code /etbw4cheat planet_weather} 与追加到原版
 * {@code /weather} 的外星天气子节点，均通过本类解析、校验与执行，保证两条命令
 * 使用同一套天气语义（生效条件、持久化、反馈文案一致）。
 *
 * <p>自然触发与 Unbound 提示仍由 {@code PlanetEnvHandler} / {@code SaleiaEnvHandler}
 * 负责；本类只是把同样的 {@link PlanetWeatherState#set} 能力挂到快捷命令上，不改
 * 任何天气的生效条件与提示逻辑。</p>
 */
public final class PlanetWeatherBridge {

    /** 可经命令设置的外星天气字面量（tab 补全候选词，统一来源）。 */
    public static final List<String> ALIEN_WEATHERS = List.of(
            "flame_rain", "vortex_storm", "windrite_hail", "silver_fall"
    );

    /** 含晴天的全部候选（planet_weather 用）。 */
    public static final List<String> ALL_WEATHERS = List.of(
            "clear", "flame_rain", "vortex_storm", "windrite_hail", "silver_fall"
    );

    private PlanetWeatherBridge() {
    }

    /** 天气字面量 → WeatherKind；未知返回 null。含中文别名与 storm 兼容别名。 */
    public static PlanetEnvs.WeatherKind resolve(String name) {
        if (name == null) return null;
        return switch (name) {
            case "clear", "sunny", "晴" -> PlanetEnvs.WeatherKind.NONE;
            case "flame_rain", "烈焰雨", "烈焰" -> PlanetEnvs.WeatherKind.FLAME_RAIN;
            case "vortex_storm", "storm", "风暴", "寒涡风暴" -> PlanetEnvs.WeatherKind.VORTEX_STORM;
            case "windrite_hail", "风晶冰雹", "冰雹" -> PlanetEnvs.WeatherKind.WINDRITE_HAIL;
            case "silver_fall", "银树飘落", "银树", "飘落" -> PlanetEnvs.WeatherKind.SILVER_FALL;
            case "rain" -> null; // 泛化由调用方按 env 决定
            default -> null;
        };
    }

    /** 该天气能否在该维度生效：silver_fall 专属 saleia；其余按星球主/副天气。 */
    public static boolean isValid(PlanetEnvs.WeatherKind kind, ServerLevel level) {
        if (kind == null) return false;
        if (kind == PlanetEnvs.WeatherKind.NONE) return true;
        if (kind == PlanetEnvs.WeatherKind.SILVER_FALL) {
            return level.dimension().location().getPath().equals("saleia");
        }
        PlanetEnvs env = PlanetEnvs.byDimension(level.dimension());
        if (env == null) return false;
        return kind == env.weather() || kind == env.altWeather();
    }

    /** 可用天气提示串（如 "vortex_storm / windrite_hail / silver_fall"）。 */
    public static String allowedText(ServerLevel level) {
        PlanetEnvs env = PlanetEnvs.byDimension(level.dimension());
        StringBuilder sb = new StringBuilder("clear");
        if (level.dimension().location().getPath().equals("saleia")) {
            sb.append(" / silver_fall");
        }
        if (env != null) {
            if (env.weather() != PlanetEnvs.WeatherKind.NONE) {
                sb.append(" / ").append(env.weather().id());
            }
            if (env.altWeather() != PlanetEnvs.WeatherKind.NONE) {
                sb.append(" / ").append(env.altWeather().id());
            }
        }
        return sb.toString();
    }

    /**
     * 统一执行：解析 → 校验 → 设置/清除 → 反馈。原版 weather 与 planet_weather 共用。
     *
     * @return 1 成功，0 失败
     */
    public static int apply(CommandContext<CommandSourceStack> ctx, String weather,
                            int seconds, ServerLevel level) {
        PlanetEnvs.WeatherKind kind = resolve(weather);
        // rain 泛化：该星球的主天气（外星维度）；主世界保持原版语义由调用方另行处理
        if ("rain".equals(weather)) {
            PlanetEnvs env = PlanetEnvs.byDimension(level.dimension());
            kind = env != null ? env.weather() : PlanetEnvs.WeatherKind.NONE;
        }
        if (kind == null) {
            ctx.getSource().sendFailure(Component.literal(
                    "weather 取值：" + String.join(" / ", ALL_WEATHERS)));
            return 0;
        }
        if (!isValid(kind, level)) {
            ctx.getSource().sendFailure(Component.translatable(
                    "msg.etbw4_core.cmd.weather_invalid",
                    level.dimension().location().toString(), allowedText(level)));
            return 0;
        }
        if (kind == PlanetEnvs.WeatherKind.NONE) {
            PlanetWeatherState.clear(level);
        } else {
            PlanetWeatherState.set(level, kind, seconds);
        }
        String shown = kind == PlanetEnvs.WeatherKind.NONE ? "clear" : kind.id();
        ctx.getSource().sendSuccess(() -> Component.translatable(
                "msg.etbw4_core.cmd.weather", level.dimension().location().toString(),
                shown, String.valueOf(seconds)), true);
        return 1;
    }

    /**
     * 构建一个外星天气字面量子树（{@code <name> [seconds]}），供 planet_weather 与原版
     * weather 追加共用。字面量节点天然带 tab 补全，候选词来自 {@link #ALIEN_WEATHERS}。
     */
    public static LiteralArgumentBuilder<CommandSourceStack> literalNode(String name) {
        return Commands.literal(name)
                .executes(ctx -> apply(ctx, name, 600, ctx.getSource().getLevel()))
                .then(Commands.argument("seconds", IntegerArgumentType.integer(1, 600000))
                        .executes(ctx -> apply(ctx, name,
                                IntegerArgumentType.getInteger(ctx, "seconds"),
                                ctx.getSource().getLevel())));
    }
}

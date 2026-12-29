package sfmod.etbw4.core.planet.env;

import net.minecraft.server.level.ServerLevel;

/**
 * 星球自定义天气状态门面（V7.1 §14.5 / 14077 持久化改造）。
 *
 * <ul>
 *   <li>状态 = {@link PlanetEnvs.WeatherKind}（按注册 ID：none / vortex_storm /
 *       windrite_hail / flame_rain）+ 到期 gameTime；</li>
 *   <li>由 {@link PlanetEnvHandler} 的自然天气状态机按星球概率开启，
 *       也可由 {@code /etbw4cheat planet_weather} 指令直接设定；</li>
 *   <li><b>14077 起随存档持久化</b>：真正的状态在 {@link PlanetWeatherSavedData}
 *       （每维度一份 SavedData，与主世界天气同理），退出重进 / 重启后按剩余时间继续，
 *       不再回到晴天。本类保留静态 API 供既有调用方使用。</li>
 * </ul>
 */
public final class PlanetWeatherState {

    private PlanetWeatherState() {
    }

    /** 当前生效天气（过期/未设置 = NONE 晴）。 */
    public static PlanetEnvs.WeatherKind current(ServerLevel level) {
        return PlanetWeatherSavedData.get(level).current(level.getGameTime());
    }

    /** 剩余秒数（未生效返回 0）。 */
    public static int remainingSeconds(ServerLevel level) {
        return PlanetWeatherSavedData.get(level).remainingSeconds(level.getGameTime());
    }

    /** 设定天气与持续时长（秒）。 */
    public static void set(ServerLevel level, PlanetEnvs.WeatherKind kind, int seconds) {
        PlanetWeatherSavedData.get(level).set(kind, seconds, level.getGameTime());
    }

    /** 清除天气（回晴）。 */
    public static void clear(ServerLevel level) {
        PlanetWeatherSavedData.get(level).clear();
    }
}

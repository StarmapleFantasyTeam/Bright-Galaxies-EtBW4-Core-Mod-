package sfmod.etbw4.core.planet.env;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

/**
 * 星球自定义天气·存档数据（14077）：每个维度一份，随 level.dat / 维度数据持久化。
 *
 * <p>和主世界天气同理——主世界把雨/晴与剩余刻数写进 ServerLevelData；本模组把
 * {@code WeatherKind} 的注册 ID 与到期 gameTime 写进维度 SavedData（文件
 * {@code data/etbw4_planet_weather.nbt}），退出重进 / 服务器重启后按剩余时间继续，
 * 而不是回到晴天。</p>
 *
 * <p>NBT：{@code kind}=天气注册 ID（none/vortex_storm/windrite_hail/flame_rain），
 * {@code until}=到期的绝对 gameTime。到期后惰性返回 NONE（与原版天气一致，
 * 不主动删除数据）。</p>
 */
public final class PlanetWeatherSavedData extends SavedData {

    private String kindId = PlanetEnvs.WeatherKind.NONE.id();
    private long untilGameTime;

    public static PlanetWeatherSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(PlanetWeatherSavedData::new, PlanetWeatherSavedData::load),
                "etbw4_planet_weather");
    }

    public static PlanetWeatherSavedData load(CompoundTag tag, HolderLookup.Provider registries) {
        PlanetWeatherSavedData data = new PlanetWeatherSavedData();
        data.kindId = tag.getString("kind");
        data.untilGameTime = tag.getLong("until");
        return data;
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag tag, HolderLookup.Provider registries) {
        tag.putString("kind", kindId);
        tag.putLong("until", untilGameTime);
        return tag;
    }

    /** 当前天气（到期返回 NONE）。 */
    PlanetEnvs.WeatherKind current(long gameTime) {
        if (gameTime >= untilGameTime) {
            return PlanetEnvs.WeatherKind.NONE;
        }
        return PlanetEnvs.WeatherKind.byId(kindId);
    }

    /** 剩余秒数（未生效 / 已过期返回 0）。 */
    int remainingSeconds(long gameTime) {
        long remain = untilGameTime - gameTime;
        return remain > 0 ? (int) Math.min(Integer.MAX_VALUE, remain / 20L) : 0;
    }

    /** 设定天气与持续秒数。 */
    void set(PlanetEnvs.WeatherKind kind, int seconds, long gameTime) {
        this.kindId = kind.id();
        this.untilGameTime = gameTime + Math.max(0, seconds) * 20L;
        setDirty();
    }

    /** 清除天气（回晴）。 */
    void clear() {
        this.kindId = PlanetEnvs.WeatherKind.NONE.id();
        this.untilGameTime = 0L;
        setDirty();
    }
}

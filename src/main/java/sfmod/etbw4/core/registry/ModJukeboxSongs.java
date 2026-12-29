package sfmod.etbw4.core.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 唱片曲目（JukeboxSong）注册表 —— 1.21.1 数据驱动唱片。
 *
 * <ul>
 *   <li>{@code star_voyage}：唱片《星际航线》(Stellar Travels)——彩蛋级叙事曲 /
 *       《群星征途》UnBound 宣传曲，亦为非剧情演出 CG 内插曲（中英双语曲名）。
 *       作曲/演唱：Suno AI，作词：Suno AI、星辰之枫。
 *       游戏内以唱片形式发行，将来由一个特定任务获得
 *       （当前先注册进核心模组，奖励链路接入时引用 {@link #STAR_VOYAGE_ITEM}）。</li>
 * </ul>
 */
public final class ModJukeboxSongs {
    public static final DeferredRegister<JukeboxSong> JUKEBOX_SONGS =
            DeferredRegister.create(Registries.JUKEBOX_SONG, Etbw4Core.MODID);

    /** 《星际航线》(Stellar Travels)曲目：时长约 195.8s（≈3:16），比较器输出 6（用户定案）。 */
    public static final DeferredHolder<JukeboxSong, JukeboxSong> STAR_VOYAGE =
            JUKEBOX_SONGS.register("star_voyage", () -> new JukeboxSong(
                    ModSounds.STAR_VOYAGE,
                    Component.translatable("jukebox_song." + Etbw4Core.MODID + ".star_voyage"),
                    195.81f,
                    6));

    private ModJukeboxSongs() {
    }
}

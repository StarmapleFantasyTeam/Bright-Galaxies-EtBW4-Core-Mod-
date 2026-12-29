package sfmod.etbw4.core.mixin.client;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.registry.ModSounds;

/**
 * 唱片《星际航线》按客户端游戏语言自动切换音源。
 *
 * <p>按客户端语言三选一：中文系（简体 {@code zh_cn} / 繁体 {@code zh_tw} / 文言
 * {@code lzh} 等，代码以 {@code zh} 开头）播放既有中文曲
 * {@code etbw4_core:star_voyage}；俄语系（{@code ru} 开头，如 {@code ru_ru}）
 * 播放俄语版 {@code etbw4_core:star_voyage_ru}；其余语言
 * （{@code en_us} / {@code ja_jp} / …）自动切到英文通用版
 * {@code etbw4_core:star_voyage_en}（Stellar Roar）。</p>
 *
 * <p>实现选择：仅 {@link Redirect} 拦截 {@code LevelRenderer.playJukeboxSong} 内构造
 * {@link SimpleSoundInstance} 时传入的 {@link SoundEvent}，曲目时长、比较器输出、
 * “正在播放”标题（{@code jukebox_song.etbw4_core.star_voyage}，本身已按语言翻译）
 * 全部沿用同一条 JukeboxSong 数据，避免注册第二条曲目带来的 datapack / 客户端不同步。</p>
 *
 * <p>该判断为纯客户端行为，不影响服务端；语言代码来自
 * {@link Minecraft#getLanguageManager()#getSelected()}。</p>
 */
@Mixin(LevelRenderer.class)
public abstract class JukeboxLanguageMixin {

    private static final ResourceLocation STAR_VOYAGE_ID =
            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_voyage");

    @Redirect(
            method = "playJukeboxSong(Lnet/minecraft/core/Holder;Lnet/minecraft/core/BlockPos;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/sounds/SimpleSoundInstance;forJukeboxSong(Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/client/resources/sounds/SimpleSoundInstance;"
            )
    )
    private SimpleSoundInstance etbw4$localizedStarVoyage(SoundEvent soundEvent, Vec3 pos) {
        SoundEvent chosen = soundEvent;
        if (soundEvent != null && STAR_VOYAGE_ID.equals(soundEvent.getLocation())) {
            String code = Minecraft.getInstance().getLanguageManager().getSelected();
            String lower = code == null ? "" : code.toLowerCase(Locale.ROOT);
            if (lower.startsWith("zh") || lower.equals("lzh")) {
                chosen = soundEvent; // 中文系沿用既有中文曲
            } else if (lower.startsWith("ru")) {
                chosen = ModSounds.STAR_VOYAGE_RU.get();
            } else {
                chosen = ModSounds.STAR_VOYAGE_EN.get();
            }
        }
        return SimpleSoundInstance.forJukeboxSong(chosen, pos);
    }
}

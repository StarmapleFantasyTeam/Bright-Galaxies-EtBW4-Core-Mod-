package sfmod.etbw4.core.client.jukebox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import sfmod.etbw4.core.network.JukeboxAudioPayload;
import sfmod.etbw4.core.network.JukeboxPanelPayload;

import java.util.HashMap;
import java.util.Map;

/**
 * 星体唱片机客户端中枢（14081，反射入口）：
 * <ul>
 *   <li>收到面板数据 → 打开 / 刷新 {@link StarJukeboxScreen}；</li>
 *   <li>收到音频指令 → 无衰减 RECORDS 音源播放 / 停止（按 sessionKey 管理多个会话）。</li>
 * </ul>
 *
 * <p>仅由 {@code Etbw4Network} 经反射进入以保证服务端 dist 安全。</p>
 */
public final class StarJukeboxClient {

    /** 最近一次面板快照（Screen 绘制读取）。 */
    public static JukeboxPanelPayload lastPanel;

    /** sessionKey → 当前正在播放的 SoundInstance。 */
    private static final Map<String, SoundInstance> PLAYING = new HashMap<>();

    private StarJukeboxClient() {
    }

    /** 面板状态快照到达：容器式菜单由服务端 openMenu 打开，这里只刷新已打开的 Screen。 */
    public static void onPanel(JukeboxPanelPayload payload) {
        lastPanel = payload;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen == null) return;
        if (mc.screen instanceof StarJukeboxContainerScreen screen
                && screen.sessionKey().equals(payload.sessionKey())) {
            screen.apply(payload);
        }
        // 14083：不再主动 setScreen —— 面板由服务端 openMenu + MenuType 打开，
        // 避免旧文本列表 Screen 与容器式 Screen 互相覆盖。
    }

    /** 音频指令到达。 */
    public static void onAudio(JukeboxAudioPayload payload) {
        Minecraft mc = Minecraft.getInstance();
        String key = payload.sessionKey();
        SoundInstance old = PLAYING.remove(key);
        if (old != null) mc.getSoundManager().stop(old);
        if (payload.playing() && !payload.soundId().isEmpty()) {
            try {
                SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse(payload.soundId()));
                if (sound != null) {
                    SoundInstance inst = new SimpleSoundInstance(
                            sound.getLocation(), SoundSource.RECORDS,
                            4.0f, 1.0f,
                            RandomSource.create(),
                            false, 0,
                            SoundInstance.Attenuation.NONE,
                            0.0, 0.0, 0.0, true);
                    PLAYING.put(key, inst);
                    mc.getSoundManager().play(inst);
                }
            } catch (Throwable ignored) {
                // 曲目音源缺失：静默跳过，不影响面板
            }
        }
    }

    /** 面板关闭时由 Screen 调用：停止该会话音频。 */
    public static void stopAudio(String sessionKey) {
        SoundInstance old = PLAYING.remove(sessionKey);
        if (old != null) Minecraft.getInstance().getSoundManager().stop(old);
    }
}

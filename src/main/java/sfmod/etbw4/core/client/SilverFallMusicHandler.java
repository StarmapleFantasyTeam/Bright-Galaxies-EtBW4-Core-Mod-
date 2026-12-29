package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.network.SilverFallMusicPayload;
import sfmod.etbw4.core.registry.ModSounds;

/**
 * 萨莱娅星银树飘落天气 BGM：飘落期间播放 {@link ModSounds#SILVER_FALL_MUSIC}，
 * 飘落结束 / 天亮 / 离开维度 1.5s 淡出；曲目临近结尾前 1.5s 起播第二实例交叉淡变，
 * 实现整段飘落期间的<b>无缝循环</b>（CryoraStormMusicHandler / Kausia / Boss 同款方案）。
 *
 * <p>服务端 {@code SilverFallMusicTracker} 按 {@code PlanetWeatherState} 下发开关
 * （见 {@link #handle(SilverFallMusicPayload)}）；受客户端配置
 * {@code saleia_silver_fall_music_enabled} / {@code saleia_silver_fall_music_volume} 控制。</p>
 *
 * <p>该类含客户端专属引用，仅由 {@code Etbw4Network} 经反射进入
 * （服务端 dist 不会加载本类）。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class SilverFallMusicHandler {

    /** 曲目时长（秒，源文件 silver_fall_music.ogg 实测 159.85s）。 */
    private static final float TRACK_SECONDS = 159.85f;
    /** 交叉淡入/淡出时长（秒）。 */
    private static final float CROSSFADE_SECONDS = 1.5f;
    private static final long DURATION_TICKS = Math.round(TRACK_SECONDS * 20);
    private static final long CROSSFADE_TICKS = Math.round(CROSSFADE_SECONDS * 20);

    /** 服务端下发的期望状态（true = 银树飘落进行中）。 */
    private static volatile boolean desired;

    private static FadingMusicInstance current;
    private static FadingMusicInstance pending;
    private static long currentStartTick;
    private static long pendingStartTick;

    private SilverFallMusicHandler() {
    }

    /** 网络层反射入口（服务端天气状态 → 客户端主线程）。 */
    public static void handle(SilverFallMusicPayload payload) {
        desired = payload.active();
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            // 回主菜单 / 断线：立即清空（无需淡变）
            stopAll();
            desired = false;
            return;
        }

        boolean want = desired && Etbw4ClientConfig.saleiaSilverFallMusicEnabled();
        float targetVol = (float) Etbw4ClientConfig.saleiaSilverFallMusicVolume();
        long now = mc.level.getGameTime();

        if (!want) {
            fadeOutAll();
            if (current != null && current.curVol <= 0.001f
                    && (pending == null || pending.curVol <= 0.001f)) {
                stopAll();
            }
            return;
        }

        if (current == null) {
            current = new FadingMusicInstance();
            current.curVol = 0f;
            current.targetVol = targetVol;
            Minecraft.getInstance().getSoundManager().play(current);
            currentStartTick = now;
        } else {
            advanceLoop(now, targetVol);
        }
    }

    /** 推进循环：临近结尾 1.5s 起播下一实例交叉淡变，满曲时替换主实例。 */
    private static void advanceLoop(long now, float targetVol) {
        long elapsed = now - currentStartTick;

        // 回合切换：pending 已播放满整曲 → 旧实例淡完，替换为主实例
        if (pending != null && elapsed >= DURATION_TICKS) {
            stopInstance(current);
            current = pending;
            pending = null;
            currentStartTick = pendingStartTick;
            current.targetVol = targetVol;
            elapsed = 0;
        }

        // 临近结尾 1.5s：起播下一实例（淡入），当前实例淡出
        long elapsed2 = now - currentStartTick;
        if (pending == null && elapsed2 >= DURATION_TICKS - CROSSFADE_TICKS
                && elapsed2 < DURATION_TICKS) {
            pending = new FadingMusicInstance();
            pending.curVol = 0f;
            pending.targetVol = targetVol;
            Minecraft.getInstance().getSoundManager().play(pending);
            pendingStartTick = now;
            current.targetVol = 0f;
        }
    }

    private static void fadeOutAll() {
        if (current != null) current.targetVol = 0f;
        if (pending != null) pending.targetVol = 0f;
    }

    private static void stopAll() {
        stopInstance(current);
        stopInstance(pending);
        current = null;
        pending = null;
    }

    private static void stopInstance(FadingMusicInstance inst) {
        if (inst == null) return;
        Minecraft.getInstance().getSoundManager().stop(inst);
    }

    /**
     * 可淡变的飘落音乐实例：每 tick 让 {@link #curVol} 逼近 {@link #targetVol}，
     * {@link #getVolume()} 返回实时音量实现平滑淡变。曲目不自动循环（looping=false），
     * 由 {@link #advanceLoop(long, float)} 手动交叉淡变循环。
     */
    private static final class FadingMusicInstance extends
            net.minecraft.client.resources.sounds.SimpleSoundInstance
            implements TickableSoundInstance {

        float curVol;
        float targetVol;

        FadingMusicInstance() {
            super(ModSounds.SILVER_FALL_MUSIC.get().getLocation(),
                    net.minecraft.sounds.SoundSource.MUSIC,
                    1.0f, 1.0f,
                    RandomSource.create(),
                    false, 0,
                    SoundInstance.Attenuation.NONE,
                    0.0, 0.0, 0.0, true);
            this.curVol = 0f;
            this.targetVol = 0f;
        }

        @Override
        public float getVolume() {
            return curVol;
        }

        @Override
        public boolean isStopped() {
            return false;
        }

        @Override
        public void tick() {
            float step = (1.0f / (float) CROSSFADE_TICKS);
            if (curVol < targetVol) {
                curVol = Math.min(targetVol, curVol + step);
            } else if (curVol > targetVol) {
                curVol = Math.max(targetVol, curVol - step);
            }
        }
    }
}

package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.registry.ModSounds;

/**
 * 灼焰星（Kausia）背景音乐（V7.2 §14.12 / demo36）：
 * 玩家进入 {@code etbw4:kausia} 维度时无缝起播，离开（含回主菜单）或
 * 过场 CG 期间淡出，回到维度后淡入；曲目临近结尾前 1.5s 起播第二实例并交叉淡变，
 * 旧实例淡出、新实例淡入，实现<b>无缝循环</b>。所有衔接均为 1.5s 渐变交叉。
 *
 * <p>受客户端配置 {@code kausia_music_enabled} / {@code kausia_music_volume} 控制。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class KausiaMusicHandler {

    /** 灼焰星维度路径（id = {@code etbw4:kausia}）。 */
    private static final String KAUSIA_DIM_PATH = "kausia";
    /** 曲目时长（秒，由源文件 灼焰星.mp3 解析得到，约 8.83s）。 */
    private static final float TRACK_SECONDS = 8.832f;
    /** 交叉淡入/淡出时长（秒 = 1.5s）。 */
    private static final float CROSSFADE_SECONDS = 1.5f;

    private static final int TICKS_PER_SEC = 20;
    private static final long DURATION_TICKS = Math.round(TRACK_SECONDS * TICKS_PER_SEC);
    private static final long CROSSFADE_TICKS = Math.round(CROSSFADE_SECONDS * TICKS_PER_SEC);

    private static FadingMusicInstance current;   // 当前正在播放的实例
    private static FadingMusicInstance pending;   // 交叉淡变中的下一实例（null = 无）
    private static long currentStartTick;
    private static long pendingStartTick;

    private KausiaMusicHandler() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            stopAll();
            return;
        }

        boolean inKausia = KAUSIA_DIM_PATH.equals(mc.level.dimension().location().getPath())
                && Etbw4Core.MODID.equals(mc.level.dimension().location().getNamespace());
        boolean enabled = Etbw4ClientConfig.kausiaMusicEnabled();
        boolean cgPaused = false; // demo37.0：跃迁 CG 移除，音乐常开
        boolean want = inKausia && enabled && !cgPaused;

        float targetVol = (float) Etbw4ClientConfig.kausiaMusicVolume();

        if (want) {
            if (current == null) {
                // 进入灼焰星：起播并 1.5s 淡入
                startNew(targetVol);
            } else {
                advanceLoop(mc.level.getGameTime(), targetVol);
            }
        } else {
            // 离开维度 / 关闭 / CG 期间：全部淡出，淡完即停
            fadeOutAll();
            if (current != null && current.curVol <= 0.001f && (pending == null || pending.curVol <= 0.001f)) {
                stopAll();
            }
        }
    }

    /** 推进循环：处理临近结尾的交叉淡变与回合切换。 */
    private static void advanceLoop(long now, float targetVol) {
        long elapsed = now - currentStartTick;

        // 回合切换：pending 已播放满整曲 → 旧实例已淡出，替换为主实例并停止旧实例
        if (pending != null && elapsed >= DURATION_TICKS) {
            stopInstance(current);
            current = pending;
            pending = null;
            currentStartTick = pendingStartTick;
            current.targetVol = targetVol;
            elapsed = 0;
        }

        // 临近结尾 1.5s：起播下一实例（淡入），当前实例转为淡出 → 交叉淡变
        long elapsed2 = now - currentStartTick;
        if (pending == null && elapsed2 >= DURATION_TICKS - CROSSFADE_TICKS
                && elapsed2 < DURATION_TICKS) {
            pending = new FadingMusicInstance();
            pending.curVol = 0f;
            pending.targetVol = targetVol;
            playInstance(pending);
            pendingStartTick = now;
            current.targetVol = 0f;   // 旧实例在 1.5s 内淡出
        }
    }

    private static void startNew(float targetVol) {
        current = new FadingMusicInstance();
        current.curVol = 0f;
        current.targetVol = targetVol;
        playInstance(current);
        Minecraft mc = Minecraft.getInstance();
        currentStartTick = mc.level.getGameTime();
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

    private static void playInstance(FadingMusicInstance inst) {
        Minecraft.getInstance().getSoundManager().play(inst);
    }

    private static void stopInstance(FadingMusicInstance inst) {
        if (inst == null) return;
        Minecraft.getInstance().getSoundManager().stop(inst);
    }

    /**
     * 可淡变的背景音乐实例：用 {@link #curVol}/{@link #targetVol} 每 tick 逼近，
     * 由 {@link SoundManager} 的 tick 驱动 {@link #update()}（{@link TickableSoundInstance}），
     * {@link #getVolume()} 返回实时音量实现平滑淡变。曲目不自动循环（looping=false），
     * 由 {@link KausiaMusicHandler#advanceLoop(long, float)} 手动做交叉淡变循环。
     */
    private static final class FadingMusicInstance extends
            net.minecraft.client.resources.sounds.SimpleSoundInstance
            implements TickableSoundInstance {

        float curVol;
        float targetVol;

        FadingMusicInstance() {
            super(ModSounds.KAUSIA_MUSIC.get().getLocation(),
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
            // 1.5s 淡变：每 tick 逼近目标（CROSSFADE_TICKS 步）
            float step = (1.0f / (float) CROSSFADE_TICKS);
            if (curVol < targetVol) {
                curVol = Math.min(targetVol, curVol + step);
            } else if (curVol > targetVol) {
                curVol = Math.max(targetVol, curVol - step);
            }
        }
    }
}

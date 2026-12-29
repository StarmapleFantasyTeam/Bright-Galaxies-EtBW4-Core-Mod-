package sfmod.etbw4.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.network.BossMusicPayload;
import sfmod.etbw4.core.registry.ModSounds;

/**
 * BOSS 战斗音乐（V7.3）：与灼焰烈焰骑士 / 毒蚀腐化飞龙交战时起播对应曲目，
 * 脱战 / BOSS 死亡后 1.5s 淡出；曲目临近结尾前 1.5s 起播第二实例交叉淡变，
 * 实现战斗期间的<b>无缝循环</b>（KausiaMusicHandler 同款淡变方案）。
 *
 * <p>交战判定在服务端（{@code BossMusicTracker}）完成——客户端拿不到
 * {@code Mob#getTarget()} 的同步值——经 {@link BossMusicPayload} 下发到本类。
 * 受客户端配置 {@code boss_music_enabled} / {@code boss_music_volume} 控制。</p>
 *
 * <p>该类含客户端专属引用，仅由 {@code Etbw4Network} 经反射进入
 * （服务端 dist 不会加载本类）。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class BossMusicHandler {

    /** 曲目：声音事件 + 时长（秒，由转换后 OGG 实测）。 */
    private record Track(DeferredHolder<SoundEvent, SoundEvent> sound, float seconds, long ticks) {
        Track(DeferredHolder<SoundEvent, SoundEvent> sound, float seconds) {
            this(sound, seconds, Math.round(seconds * 20));
        }
    }

    /** 灼焰星 BOSS 战曲（烈焰骑士）：2'39.65"（源 灼焰星BOSS战.mp3）。 */
    private static final Track KAUSIA = new Track(ModSounds.KAUSIA_BOSS_MUSIC, 159.6535f);
    /** 毒蚀星 BOSS 战曲（腐化飞龙）：3'19.57"（源 毒蚀星BOSS战.mp3）。 */
    private static final Track BROTA = new Track(ModSounds.BROTA_BOSS_MUSIC, 199.5735f);
    /** 交叉淡入/淡出时长（秒）。 */
    private static final float CROSSFADE_SECONDS = 1.5f;
    private static final long CROSSFADE_TICKS = Math.round(CROSSFADE_SECONDS * 20);

    /** 服务端下发的期望曲目（"kausia" / "brotia" / null = 停止）。 */
    private static volatile String desired;

    private static FadingMusicInstance current;   // 当前正在播放的实例
    private static FadingMusicInstance pending;   // 交叉淡变中的下一实例（null = 无）
    private static Track currentTrack;
    private static long currentStartTick;
    private static long pendingStartTick;

    private BossMusicHandler() {
    }

    /** 网络层反射入口（服务端事件 → 客户端主线程）。 */
    public static void handle(BossMusicPayload payload) {
        String boss = payload.boss();
        desired = (boss == null || boss.isEmpty()) ? null : boss;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            // 回主菜单 / 断线：立即清空（无需淡变）
            stopAll();
            desired = null;
            return;
        }

        boolean enabled = Etbw4ClientConfig.bossMusicEnabled();
        Track want = enabled ? resolve(desired) : null;
        float targetVol = (float) Etbw4ClientConfig.bossMusicVolume();
        long now = mc.level.getGameTime();

        if (want == null) {
            // 脱战 / 关闭：全部淡出，淡完即停
            fadeOutAll();
            if (current != null && current.curVol <= 0.001f
                    && (pending == null || pending.curVol <= 0.001f)) {
                stopAll();
            }
            return;
        }

        if (current == null) {
            // 进入交战：起播并 1.5s 淡入
            startNew(want, now, targetVol);
        } else if (currentTrack != want) {
            // 双 BOSS 同场切换曲目：旧实例立即停，新曲淡入
            stopAll();
            startNew(want, now, targetVol);
        } else {
            advanceLoop(now, targetVol);
        }
    }

    private static Track resolve(String id) {
        if ("kausia".equals(id)) return KAUSIA;
        if ("brotia".equals(id)) return BROTA;
        return null;
    }

    /** 推进循环：处理临近结尾的交叉淡变与回合切换。 */
    private static void advanceLoop(long now, float targetVol) {
        Track track = currentTrack;
        long elapsed = now - currentStartTick;

        // 回合切换：pending 已播放满整曲 → 旧实例已淡出，替换为主实例
        if (pending != null && elapsed >= track.ticks()) {
            stopInstance(current);
            current = pending;
            pending = null;
            currentStartTick = pendingStartTick;
            current.targetVol = targetVol;
            elapsed = 0;
        }

        // 临近结尾 1.5s：起播下一实例（淡入），当前实例淡出 → 交叉淡变
        long elapsed2 = now - currentStartTick;
        if (pending == null && elapsed2 >= track.ticks() - CROSSFADE_TICKS
                && elapsed2 < track.ticks()) {
            pending = new FadingMusicInstance(track);
            pending.curVol = 0f;
            pending.targetVol = targetVol;
            Minecraft.getInstance().getSoundManager().play(pending);
            pendingStartTick = now;
            current.targetVol = 0f;
        }
    }

    private static void startNew(Track track, long now, float targetVol) {
        currentTrack = track;
        current = new FadingMusicInstance(track);
        current.curVol = 0f;
        current.targetVol = targetVol;
        Minecraft.getInstance().getSoundManager().play(current);
        currentStartTick = now;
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
        currentTrack = null;
    }

    private static void stopInstance(FadingMusicInstance inst) {
        if (inst == null) return;
        Minecraft.getInstance().getSoundManager().stop(inst);
    }

    /**
     * 可淡变的战斗音乐实例：每 tick 让 {@link #curVol} 逼近 {@link #targetVol}，
     * {@link #getVolume()} 返回实时音量实现平滑淡变。曲目不自动循环（looping=false），
     * 由 {@link BossMusicHandler#advanceLoop(long, float)} 手动交叉淡变循环。
     */
    private static final class FadingMusicInstance extends
            net.minecraft.client.resources.sounds.SimpleSoundInstance
            implements TickableSoundInstance {

        float curVol;
        float targetVol;

        FadingMusicInstance(Track track) {
            super(track.sound().get().getLocation(),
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

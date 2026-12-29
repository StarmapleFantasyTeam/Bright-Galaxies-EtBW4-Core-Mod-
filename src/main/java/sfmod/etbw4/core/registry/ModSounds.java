package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 音效注册表（demo36 / V7.2 §14.12）：
 * <ul>
 *   <li>{@code kausia_music}：灼焰星背景音乐（BGM），由 {@code KausiaMusicHandler}
 *       控制进入维度起播、1.5s 交叉淡入、无缝循环、离开维度 1.5s 淡出；</li>
 *   <li>{@code achievement}：挑战级成就 / 抵达星球弹窗专属提示音（UI 音效，
 *       由 {@code ProgressToastManager} 在相关弹窗展示时触发，10 秒展示）；</li>
 *   <li>{@code achievement_task}：TASK / GOAL 普通成就弹窗提示音（6 秒展示，
 *       与挑战级 / 抵达星球分流，可配置开关）。</li>
 * </ul>
 */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, Etbw4Core.MODID);

    /** 灼焰星背景音乐。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> KAUSIA_MUSIC =
            SOUND_EVENTS.register("kausia_music", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "kausia_music")));

    /** 挑战成就 / 抵达星球提示音（10 秒展示，保持原音效）。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> ACHIEVEMENT =
            SOUND_EVENTS.register("achievement", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "achievement")));

    /** TASK / GOAL 普通成就提示音（6 秒展示，与挑战级 / 抵达星球分流）。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> ACHIEVEMENT_TASK =
            SOUND_EVENTS.register("achievement_task", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "achievement_task")));

    /** 唱片《星际航线》(Stellar Travels)曲目音源（中文系，非剧情演出 CG 内插曲，游戏内以唱片发行）。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> STAR_VOYAGE =
            SOUND_EVENTS.register("star_voyage", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_voyage")));

    /**
     * 唱片《星际航线》英文通用版音源（Stellar Roar）：客户端语言非中文系时由
     * {@code JukeboxLanguageMixin} 自动替换 {@link #STAR_VOYAGE} 播放。
     */
    public static final DeferredHolder<SoundEvent, SoundEvent> STAR_VOYAGE_EN =
            SOUND_EVENTS.register("star_voyage_en", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_voyage_en")));

    /**
     * 唱片《星际航线》俄语版音源：客户端语言为俄语（{@code ru} 开头）时由
     * {@code JukeboxLanguageMixin} 自动替换 {@link #STAR_VOYAGE} 播放。
     */
    public static final DeferredHolder<SoundEvent, SoundEvent> STAR_VOYAGE_RU =
            SOUND_EVENTS.register("star_voyage_ru", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_voyage_ru")));

    /**
     * 萨莱娅星银树飘落天气 BGM 音源：夜间 SILVER_FALL 天气期间由
     * {@code SilverFallMusicHandler} 自动播放（服务端 {@code SilverFallMusicTracker} 下发状态）。
     */
    public static final DeferredHolder<SoundEvent, SoundEvent> SILVER_FALL_MUSIC =
            SOUND_EVENTS.register("silver_fall_music", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "silver_fall_music")));

    /**
     * 彩蛋唱片《霜原跃迁 · 旋律变奏版》(Glacio Warps - Melody Variation) 音源。
     * 《霜原跃迁》旋律变奏版，太好听故单独发行唱片作为彩蛋，非叙事曲、无中英双版；
     * 由 data/etbw4_core/jukebox_song/glacio_warps_variation.json 引用。
     */
    public static final DeferredHolder<SoundEvent, SoundEvent> GLACIO_WARPS_VARIATION =
            SOUND_EVENTS.register("glacio_warps_variation", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "glacio_warps_variation")));

    /** 灼焰星 BOSS（烈焰骑士）战斗音乐，由 {@code BossMusicHandler} 交战起播、脱战淡出。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> KAUSIA_BOSS_MUSIC =
            SOUND_EVENTS.register("kausia_boss_music", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "kausia_boss_music")));

    /** 毒蚀星 BOSS（腐化飞龙）战斗音乐，由 {@code BossMusicHandler} 交战起播、脱战淡出。 */
    public static final DeferredHolder<SoundEvent, SoundEvent> BROTA_BOSS_MUSIC =
            SOUND_EVENTS.register("brotia_boss_music", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "brotia_boss_music")));

    /**
     * 寒涡星风暴天气 BGM，由 {@code CryoraStormMusicHandler} 在风暴期间播放——
     * 服务端 {@code StormMusicTracker} 按 {@code PlanetWeatherState} 下发开关，
     * 1.5s 淡入淡出、曲末交叉淡变无缝循环。
     */
    public static final DeferredHolder<SoundEvent, SoundEvent> CRYORA_VORTEX_STORM =
            SOUND_EVENTS.register("cryora_vortex_storm", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "cryora_vortex_storm")));

    private ModSounds() {
    }
}

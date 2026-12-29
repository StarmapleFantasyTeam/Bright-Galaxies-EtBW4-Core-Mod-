package sfmod.etbw4.core.client.render;

import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * EtBW4 自定义维度天空（旧版星系 SkyProvider / JITL 风格）。
 *
 * <p>每个维度一套，由 {@code data/etbw4/dimension_type/<id>.json} 的
 * {@code "effects": "etbw4:<id>"} 激活，并在客户端
 * {@code RegisterDimensionSpecialEffectsEvent} 中注册。
 *
 * <p>通过 NeoForge 的 {@code IDimensionSpecialEffectsExtension#renderSky} 钩子
 * <b>完整接管</b>天空绘制（天穹 + 星空 + 天体公告板），原版主世界的
 * 天空盘 / 太阳 / 月亮 / 星空逻辑完全不会执行。
 *
 * <p>雾色同样来自该星球的大气设定（Hue / Saturation / Pressure），
 * 与天空基色保持一致。
 */
public class Etbw4SkyEffects extends DimensionSpecialEffects {

    private final ResourceLocation effectsId;
    private final Etbw4SkyProfile profile;

    public Etbw4SkyEffects(ResourceLocation effectsId, Etbw4SkyProfile profile) {
        // cloudHeight = NaN → 不渲染云；hasGround = false；SkyType.NORMAL；
        // forceBrightLightmap = false；constantAmbientLight = false
        super(Float.NaN, false, SkyType.NORMAL, false, false);
        this.effectsId = effectsId;
        this.profile = profile;
    }

    public ResourceLocation effectsId() {
        return effectsId;
    }

    public Etbw4SkyProfile profile() {
        return profile;
    }

    /**
     * 接管天空渲染。返回值恒为 true，令 vanilla 的 renderSky 直接 return。
     */
    @Override
    public boolean renderSky(net.minecraft.client.multiplayer.ClientLevel level, int ticks,
                             float partialTick, org.joml.Matrix4f frustumMatrix,
                             net.minecraft.client.Camera camera, org.joml.Matrix4f projectionMatrix,
                             boolean isFoggy, Runnable setupFog) {
        return Etbw4SkyRenderer.render(level, partialTick, frustumMatrix, camera,
                projectionMatrix, isFoggy, setupFog, profile);
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 color, float brightness) {
        // 地平色在昼 / 夜之间插值：暗处偏夜基调，亮处偏昼基调
        float[] day = argb(profile.day().horizon());
        float[] night = argb(profile.night().horizon());
        return new Vec3(
                lerp(night[0], day[0], brightness),
                lerp(night[1], day[1], brightness),
                lerp(night[2], day[2], brightness));
    }

    @Override
    public boolean isFoggyAt(int x, int y) {
        return false;
    }

    /** 原版日出霞光：自定义天空不使用（各天体自带附加混合光晕）。 */
    @Override
    public float @Nullable [] getSunriseColor(float timeOfDay, float partialTick) {
        return null;
    }

    private static float[] argb(int value) {
        return new float[]{
                ((value >> 16) & 0xFF) / 255.0F,
                ((value >> 8) & 0xFF) / 255.0F,
                (value & 0xFF) / 255.0F,
                ((value >> 24) & 0xFF) / 255.0F};
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}

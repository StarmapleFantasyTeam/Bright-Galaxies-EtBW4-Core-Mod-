package sfmod.etbw4.core.client.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Random;

/**
 * 自定义维度天空渲染层（旧版星系 SkyProvider / JITL 风格）。
 *
 * <p>由 {@link Etbw4SkyEffects#renderSky} 调用，完整接管该维度的天空绘制：
 * <ol>
 *   <li>渐变天穹（horizon → zenith，地平线以下渐入夜色）</li>
 *   <li>程序化星空（按 profile 的 tint / brightness / count / seed）</li>
 *   <li>各天体公告板（主恒星、人造卫星、远距伴星）</li>
 * </ol>
 * 完全不经过原版主世界天空的天空盘 / 太阳 / 月亮 / 星空逻辑。
 */
public final class Etbw4SkyRenderer {

    /** 天穹分段：12 条纬带 × 32 经段。 */
    private static final int DOME_BANDS = 12;
    private static final int DOME_SEGMENTS = 32;
    /** 星空几何半径（绘制时按远平面整体缩放，保证低视距下不被裁剪）。 */
    private static final float STAR_RADIUS = 100.0F;
    /** 星点贴图（纹理 id 必须带 ".png"，否则 TextureManager 找不到文件 → 紫黑棋盘星）。 */
    public static final ResourceLocation STAR_DOT =
            ResourceLocation.fromNamespaceAndPath("etbw4_core", "textures/sky/star_dot.png");

    private Etbw4SkyRenderer() {
    }

    // ==================================================================
    // 入口
    // ==================================================================

    /**
     * @return 始终 true —— 表示本帧天空已完整接管，原版逻辑不再执行。
     */
    public static boolean render(ClientLevel level, float partialTick,
                                 Matrix4f frustumMatrix, Camera camera, Matrix4f projectionMatrix,
                                 boolean isFoggy, Runnable setupFog, Etbw4SkyProfile profile) {
        // 原版契约：钩子返回 true 时 vanilla 会直接 return，因此 setupFog 必须由我们自己调用
        setupFog.run();
        if (isFoggy) {
            return true;
        }
        // 与原版一致：镜头位于岩浆 / 细雪中，或带失明 / 黑暗效果时不绘制天空
        FogType fluid = camera.getFluidInCamera();
        if (fluid == FogType.POWDER_SNOW || fluid == FogType.LAVA) {
            return true;
        }
        if (camera.getEntity() instanceof LivingEntity living
                && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS))) {
            return true;
        }

        float skyRadius = skyRadius();
        float tod = level.getTimeOfDay(partialTick);
        float dayFactor = dayFactor(tod);
        float rain = level.getRainLevel(partialTick);
        double rawDayTicks = level.getDayTime() + partialTick;

        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();

        PoseStack pose = new PoseStack();
        pose.mulPose(frustumMatrix);

        // 1) 渐变天穹
        drawDome(pose, projectionMatrix, profile, dayFactor, skyRadius);

        // 2) 星空
        // 白昼分量：dayStarBrightness 在 dayFactor 高位（nightFactor≈0）时透出稀疏星空；
        // 夜晚分量：nightFactor 满值 → 与主世界一致的完整星空。
        float night = nightFactor(tod);
        float dayStar = profile.dayStarBrightness() * (1.0F - night);
        float starBright = profile.starBrightness() * (night + dayStar) * (1.0F - rain);
        if (starBright > 0.01F) {
            drawStars(pose, projectionMatrix, profile, starBright, skyRadius, setupFog);
        }

        // 3) 天体公告板
        drawBodies(pose, projectionMatrix, level, profile, rawDayTicks, rain, skyRadius);

        // 4) 还原渲染状态。原版 renderSky 末尾在画完地平线黑盘后有显式
        //    setShaderColor(1,1,1,1) 复位（LevelRenderer.java:1655）再 depthMask(true)；
        //    此前误把「黑盘用的 (0,0,0,1)」留作收尾且不复位 → renderSky 返回后
        //    整帧后续地形 / 实体渲染全部被乘成黑色（demo36.1 修复冥王星地形全黑）。
        //    本渲染器的天穹在 gl<0 区域已用 night 基色覆盖，无需原版黑盘。
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(true);
        return true;
    }

    /** 天穹半径：受投影远平面约束，低视距下也不会被裁掉。 */
    private static float skyRadius() {
        float far = Minecraft.getInstance().gameRenderer.getDepthFar();
        return Mth.clamp(far * 0.45F, 24.0F, 400.0F);
    }

    /** 白昼强度 0..1（原版 skyDarken 曲线，令天空基色与光照同步变化）。 */
    private static float dayFactor(float tod) {
        float f = 1.0F - (Mth.cos(tod * Mth.TWO_PI) * 2.0F + 0.2F);
        f = Mth.clamp(f, 0.0F, 1.0F);
        return 1.0F - f;
    }

    /** 夜晚强度 0..1（原版 getStarBrightness 曲线）。 */
    private static float nightFactor(float tod) {
        float f = 1.0F - (Mth.cos(tod * Mth.TWO_PI) * 2.0F + 0.25F);
        f = Mth.clamp(f, 0.0F, 1.0F);
        return f * f * 0.5F;
    }

    // ==================================================================
    // 1) 渐变天穹
    // ==================================================================

    private static void drawDome(PoseStack pose, Matrix4f projection, Etbw4SkyProfile profile,
                                 float dayFactor, float radius) {
        float[] zc = argb(blend(profile.day().zenith(), profile.night().zenith(), dayFactor));
        float[] hc = argb(blend(profile.day().horizon(), profile.night().horizon(), dayFactor));
        float[] bc = argb(blend(profile.day().night(), profile.night().night(), dayFactor));

        Matrix4f m = pose.last().pose();
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder bb = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);

        for (int band = 0; band < DOME_BANDS; band++) {
            float el0 = -90.0F + (180.0F / DOME_BANDS) * band;
            float el1 = el0 + 180.0F / DOME_BANDS;
            float[] c0 = colorAt(el0, hc, zc, bc);
            float[] c1 = colorAt(el1, hc, zc, bc);
            for (int seg = 0; seg < DOME_SEGMENTS; seg++) {
                float az0 = (360.0F / DOME_SEGMENTS) * seg;
                float az1 = az0 + 360.0F / DOME_SEGMENTS;
                // 相机在天穹内部 → 采用内向绕序（v00 → v10 → v11 → v01）
                vertex(bb, m, az0, el0, radius, c0);
                vertex(bb, m, az0, el1, radius, c1);
                vertex(bb, m, az1, el1, radius, c1);
                vertex(bb, m, az1, el0, radius, c0);
            }
        }

        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        BufferUploader.drawWithShader(bb.buildOrThrow());
    }

    private static float[] colorAt(float el, float[] horizon, float[] zenith, float[] below) {
        return el >= 0.0F ? lerp(horizon, zenith, el / 90.0F) : lerp(horizon, below, -el / 90.0F);
    }

    private static void vertex(BufferBuilder bb, Matrix4f m, float azDeg, float elDeg,
                               float radius, float[] c) {
        double az = Math.toRadians(azDeg);
        double el = Math.toRadians(elDeg);
        float x = (float) (Math.sin(az) * Math.cos(el) * radius);
        float y = (float) (Math.sin(el) * radius);
        float z = (float) (Math.cos(az) * Math.cos(el) * radius);
        bb.addVertex(m, x, y, z).setColor(c[0], c[1], c[2], c[3]);
    }

    // ==================================================================
    // 2) 程序化星空
    // ==================================================================

    private static void drawStars(PoseStack pose, Matrix4f projection, Etbw4SkyProfile profile,
                                  float brightness, float skyRadius, Runnable setupFog) {
        float scale = (skyRadius * 0.94F) / STAR_RADIUS;

        PoseStack pose2 = new PoseStack();
        pose2.mulPose(pose.last().pose());
        pose2.scale(scale, scale, scale);
        Matrix4f m = pose2.last().pose();

        Random random = new Random(profile.starSeed());
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder bb = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

        float[] tint = argb(profile.starTint());
        float tr = tint[0], tg = tint[1], tb = tint[2];
        Vector3f dir = new Vector3f();
        Vector3f corner = new Vector3f();
        Quaternionf q = new Quaternionf();

        for (int i = 0; i < profile.starCount(); i++) {
            // 均匀球面采样
            double u = random.nextDouble() * 2.0 - 1.0;
            double phi = random.nextDouble() * Mth.TWO_PI;
            double s = Math.sqrt(Math.max(0.0, 1.0 - u * u));
            dir.set((float) (s * Math.cos(phi)), (float) u, (float) (s * Math.sin(phi)))
                    .normalize(STAR_RADIUS);

            float size = 0.55F + random.nextFloat() * 1.35F;
            float mag = random.nextFloat();
            float cr, cg, cb;
            if (mag > 0.86F) {           // 蓝白亮星
                cr = 0.92F; cg = 0.96F; cb = 1.00F;
                size *= 1.5F;
            } else if (mag > 0.70F) {    // 暖白
                cr = 1.00F; cg = 0.98F; cb = 0.88F;
            } else if (mag > 0.58F) {    // 橙
                cr = 1.00F; cg = 0.90F; cb = 0.74F;
            } else {                     // 暗星
                cr = 0.88F; cg = 0.90F; cb = 1.00F;
                size *= 0.72F;
            }

            q.set(new Quaternionf().rotateTo(new Vector3f(0.0F, 0.0F, -1.0F), dir))
                    .rotateZ(random.nextFloat() * Mth.TWO_PI);

            float[][] corners = {{-size, -size}, {size, -size}, {size, size}, {-size, size}};
            float[][] uvs = {{0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}, {0.0F, 0.0F}};
            for (int v = 0; v < 4; v++) {
                corner.set(corners[v][0], corners[v][1], 0.0F).rotate(q).add(dir);
                bb.addVertex(m, corner.x, corner.y, corner.z)
                        .setUv(uvs[v][0], uvs[v][1])
                        .setColor(tr * cr, tg * cg, tb * cb, brightness);
            }
        }

        MeshData mesh = bb.buildOrThrow();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, STAR_DOT);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE,
                GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        FogRenderer.setupNoFog();
        BufferUploader.drawWithShader(mesh);
        setupFog.run();
        RenderSystem.defaultBlendFunc();
    }

    // ==================================================================
    // 3) 天体公告板
    // ==================================================================

    private static void drawBodies(PoseStack pose, Matrix4f projection, ClientLevel level,
                                   Etbw4SkyProfile profile, double rawDayTicks,
                                   float rain, float skyRadius) {
        float bodyRadius = skyRadius * 0.80F;

        for (CelestialBody body : profile.bodies()) {
            Vector3f dir = body.direction(rawDayTicks);
            float el = CelestialBody.elevationOf(dir);
            if (el <= -1.0F) {
                continue;                                   // 已沉入地平线以下
            }
            // 地平线附近淡入，避免「突然弹出」
            float alpha = body.alpha()
                    * Mth.clamp((el + 1.0F) / 3.0F, 0.0F, 1.0F)
                    * (1.0F - rain * 0.85F);
            if (alpha <= 0.01F) {
                continue;
            }

            float az = CelestialBody.azimuthOf(dir);
            // 视直径动态倍率（毒蚀星近日点/远日点）：默认 1，不影响其他星球
            float sizeScale = profile.sizeScale(rawDayTicks);
            float half = bodyRadius * (float) Math.tan(Math.toRadians(body.angularSizeDeg() * 0.5F * sizeScale));
            float[] tint = argb(body.tint());

            PoseStack pose2 = new PoseStack();
            pose2.mulPose(pose.last().pose());
            // 偏航 = 方位角 + 180°、俯仰 = 高度角 → 四边形法向指向相机，纹理上下保持世界方向
            pose2.mulPose(Axis.YP.rotationDegrees(az + 180.0F));
            pose2.mulPose(Axis.XP.rotationDegrees(el));
            pose2.translate(0.0F, 0.0F, -bodyRadius);
            Matrix4f m = pose2.last().pose();

            Tesselator tesselator = Tesselator.getInstance();
            BufferBuilder bb = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
            bb.addVertex(m, -half, -half, 0.0F).setUv(0.0F, 1.0F);
            bb.addVertex(m, half, -half, 0.0F).setUv(1.0F, 1.0F);
            bb.addVertex(m, half, half, 0.0F).setUv(1.0F, 0.0F);
            bb.addVertex(m, -half, half, 0.0F).setUv(0.0F, 0.0F);

            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderTexture(0, body.texture());
            RenderSystem.setShaderColor(tint[0], tint[1], tint[2], alpha);
            if (body.glow()) {
                RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE,
                        GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            } else {
                RenderSystem.defaultBlendFunc();
            }
            BufferUploader.drawWithShader(bb.buildOrThrow());
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
    }

    // ==================================================================
    // 颜色工具
    // ==================================================================

    /** ARGB int → [r, g, b, a] 归一化分量。 */
    private static float[] argb(int value) {
        return new float[]{
                ((value >> 16) & 0xFF) / 255.0F,
                ((value >> 8) & 0xFF) / 255.0F,
                (value & 0xFF) / 255.0F,
                ((value >> 24) & 0xFF) / 255.0F};
    }

    private static int blend(int a, int b, float t) {
        float[] ca = argb(a);
        float[] cb = argb(b);
        int al = (int) (Mth.clamp(Mth.lerp(t, ca[3], cb[3]), 0.0F, 1.0F) * 255.0F);
        int r = (int) (Mth.clamp(Mth.lerp(t, ca[0], cb[0]), 0.0F, 1.0F) * 255.0F);
        int g = (int) (Mth.clamp(Mth.lerp(t, ca[1], cb[1]), 0.0F, 1.0F) * 255.0F);
        int bl = (int) (Mth.clamp(Mth.lerp(t, ca[2], cb[2]), 0.0F, 1.0F) * 255.0F);
        return (al << 24) | (r << 16) | (g << 8) | bl;
    }

    private static float[] lerp(float[] a, float[] b, float t) {
        return new float[]{
                Mth.lerp(t, a[0], b[0]),
                Mth.lerp(t, a[1], b[1]),
                Mth.lerp(t, a[2], b[2]),
                Mth.lerp(t, a[3], b[3])};
    }
}

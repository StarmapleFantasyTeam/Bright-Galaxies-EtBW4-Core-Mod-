package sfmod.etbw4.core.client.render;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

/**
 * 天空中一个独立渲染的天体（恒星 / 卫星 / 伴星）。
 *
 * <p>运动模型：天体沿一条过其「顶点」的大圆匀速运行。
 * <ul>
 *   <li>{@code azimuthDeg} —— 顶点方位角（0 = 正南，90 = 正东，180 = 正北，270 = 正西）</li>
 *   <li>{@code elevationDeg} —— 顶点高度角（天体一天中最高的那一刻）</li>
 *   <li>{@code periodTicks} —— 公转一周所需 tick；主恒星用 24000（= 一个 MC 日），
 *       卫星 / 远距伴星用更大值以获得独立的升落节奏</li>
 *   <li>{@code phaseOffset} —— 0..1 的初相，用于把多个天体错开</li>
 * </ul>
 *
 * <p>由 {@link #direction(double)} 求出世界方向向量后，渲染层用
 * 「偏航 = 方位角 + 180° / 俯仰 = 高度角」的公告板矩阵绘制，
 * 使纹理始终朝向观察者、上下方向保持世界一致（旧版星系 SkyProvider 的风格）。
 */
public record CelestialBody(
        ResourceLocation texture,
        /** 视直径（度）。太阳约 20°，行星 / 卫星 8~14°，远距伴星 3~6°。 */
        float angularSizeDeg,
        /** 顶点方位角（度）。 */
        float azimuthDeg,
        /** 顶点高度角（度）。 */
        float elevationDeg,
        /** 公转一周所需 tick。 */
        float periodTicks,
        /** 0..1 初相偏移。 */
        float phaseOffset,
        /** ARGB 叠加色，0xFFFFFFFF 表示不着色。 */
        int tint,
        /** 附加混合（发光体：恒星、伴星）。 */
        boolean glow,
        /** 基础不透明度 0..1。 */
        float alpha,
        /** 潮汐锁定：天体恒定悬挂于其顶点（不随时间升落），如寒涡星的母行星霜主星。 */
        boolean tidallyLocked) {

    /**
     * 兼容构造（默认非潮汐锁定）。
     */
    public CelestialBody(ResourceLocation texture, float angularSizeDeg, float azimuthDeg,
                         float elevationDeg, float periodTicks, float phaseOffset,
                         int tint, boolean glow, float alpha) {
        this(texture, angularSizeDeg, azimuthDeg, elevationDeg, periodTicks, phaseOffset,
                tint, glow, alpha, false);
    }

    /**
     * 天体在 {@code rawDayTicks}（= {@code level.getDayTime() + partialTick}）时刻的世界方向向量。
     * 约定：+X = 东，+Y = 上，+Z = 南。
     *
     * <p>潮汐锁定天体忽略时间，恒位于其顶点（{@link #azimuthDeg} / {@link #elevationDeg}），
     * 太阳仍按 {@code periodTicks=24000} 正常升落，二者互不干扰。
     */
    public Vector3f direction(double rawDayTicks) {
        if (tidallyLocked) {
            double az = Math.toRadians(azimuthDeg);
            double el = Math.toRadians(elevationDeg);
            double cosEl = Math.cos(el);
            double sinEl = Math.sin(el);
            return new Vector3f((float) (Math.sin(az) * cosEl), (float) sinEl, (float) (Math.cos(az) * cosEl));
        }
        double t = Mth.frac(rawDayTicks / (double) periodTicks + phaseOffset);
        // ang = 0 时天体位于顶点（正午）；ang = ±90 时恰在地平线上（升点 / 落点）
        double angRad = Math.toRadians((t - 0.25) * 360.0);
        double az = Math.toRadians(azimuthDeg);
        double el = Math.toRadians(elevationDeg);

        double cosA = Math.cos(angRad);
        double sinA = Math.sin(angRad);
        double cosEl = Math.cos(el);
        double sinEl = Math.sin(el);

        // 顶点 Q = dir(az, el) = (sin az·cos el, sin el, cos az·cos el)
        double qx = Math.sin(az) * cosEl;
        double qy = sinEl;
        double qz = Math.cos(az) * cosEl;
        // 大圆在水平面上的横向基向量 W = (cos az, 0, -sin az)，与 Q 正交且为单位向量
        double wx = Math.cos(az);
        double wz = -Math.sin(az);

        // 罗德里格旋转：P' = Q·cos(ang) + W·sin(ang)
        return new Vector3f(
                (float) (qx * cosA + wx * sinA),
                (float) (qy * cosA),
                (float) (qz * cosA + wz * sinA));
    }

    /** 高度角（度），-90..90。 */
    public static float elevationOf(Vector3f dir) {
        return (float) Math.toDegrees(Math.asin(Mth.clamp(dir.y(), -1.0F, 1.0F)));
    }

    /** 方位角（度），0 = 正南，90 = 正东。 */
    public static float azimuthOf(Vector3f dir) {
        return (float) Math.toDegrees(Math.atan2(dir.x(), dir.z()));
    }
}

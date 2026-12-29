package sfmod.etbw4.core.planet;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * 星球数据（源：Stellaris datapack {@code data/<ns>/planets/*.json}）。
 * 字段与 Stellaris 官方文档对齐：system / level / name / translatable /
 * oxygen / temperature / distanceFromEarth(km) / gravity。
 *
 * <p>demo11 起新增「恒星系 &gt; 行星 &gt; 卫星」三级星图所需的字段：
 * <ul>
 *   <li>{@link CelestialKind kind}：行星 / 卫星（恒星系为按 {@code system} 字段聚合的虚拟层）；</li>
 *   <li>{@link #parent}：卫星的母行星 id（如 cryora → senleer、orsonlis → saleia）；</li>
 *   <li>{@link #visitable}：是否可跃迁前往（气态巨行星母星不可前往，跃迁封锁）；</li>
 *   <li>{@link #planetTexture}：终端详情区展示用贴图（可选）。</li>
 * </ul>
 *
 * <p>demo37.1 距离双字段（V7.2 设定）：
 * <ul>
 *   <li>{@link #distanceKm}：行星轨道精确距离（km；如灼焰 56,768,650、森勒尔 1,433,533,800、
 *       蜜渊/毒蚀按 1AU 负偏移换算）——同恒星系的卫星沿用母行星值；</li>
 *   <li>{@link #systemDistanceLy}：母恒星系距地球（光年；500/800/10000，太阳系与比邻星系为 0）
 *       ——Unbound 星图轨道半径与燃料档位以此为准。</li>
 * </ul>
 */
public record PlanetData(
        ResourceLocation id,
        String system,
        ResourceKey<Level> level,
        String name,
        String translatable,
        boolean oxygen,
        int temperature,
        long distanceKm,
        long systemDistanceLy,
        float gravity,
        CelestialKind kind,
        @Nullable ResourceLocation parent,
        boolean visitable,
        @Nullable ResourceLocation planetTexture) {

    /** 天体类型：行星 / 气态巨行星（母行星）/ 卫星。恒星系为虚拟层（由 system 字段聚合），不作为独立条目。 */
    public enum CelestialKind {
        PLANET,
        GAS_GIANT,
        MOON;

        /** json 中 {@code "kind"} 字段的解析（缺省按行星处理）。 */
        public static CelestialKind parse(String raw) {
            return switch (raw == null ? "" : raw.trim().toLowerCase(java.util.Locale.ROOT)) {
                case "moon" -> MOON;
                case "gas_giant" -> GAS_GIANT;
                default -> PLANET;
            };
        }
    }

    /** 显示名：优先用翻译键，缺省用 name。 */
    public String displayName() {
        return translatable == null || translatable.isBlank() ? name : translatable;
    }

    /** 是否为终局星球萨莱娅（用于能量规则 75% 固定消耗）。 */
    public boolean isSaleia() {
        return id.getPath().contains("saleia");
    }

    /** 是否为卫星（绕母行星公转，如寒涡星 / 奥森利斯）。 */
    public boolean isMoon() {
        return kind == CelestialKind.MOON;
    }

    /** 是否可跃迁前往（母行星等不可前往天体在终端上封锁跃迁）。 */
    public boolean isVisitable() {
        return visitable;
    }

    /** 详情区贴图：json 未提供时回落到 {@code etbw4_core:textures/planet/<id>.png}。 */
    public ResourceLocation planetTexture() {
        if (planetTexture != null) return planetTexture;
        return ResourceLocation.fromNamespaceAndPath(id.getNamespace(), "textures/planet/" + id.getPath() + ".png");
    }
}

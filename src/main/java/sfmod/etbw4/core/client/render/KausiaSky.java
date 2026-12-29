package sfmod.etbw4.core.client.render;

import me.moltea.unbound.client.sky.CelestialBody;
import me.moltea.unbound.client.sky.Skies;
import me.moltea.unbound.client.sky.Sky;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import sfmod.etbw4.core.mixin.client.UnboundSkiesAccessor;

import java.util.List;

/**
 * 灼焰星 Kausia 天空（14085）：自定义恒星 + 无月亮 + 暗红夜空。
 *
 * <p>需求：灼焰星此前显示主世界太阳/月亮；改为——
 * <ol>
 *   <li>恒星用 {@code star_proletes.png}（青白星形，用户指定）；</li>
 *   <li>没有月亮；</li>
 *   <li>夜晚不是完全黑夜，保留一点暗红色大气微光。</li>
 * </ol>
 * unbound 的 SkyRendererMixin 在 {@code unbound$sky != null} 时隐藏原版日月，
 * 因此只要给 kausia 注入一条 Sky 记录（sun=proletes、bodies 空、rings 空），
 * 原版日月自动消失，只渲染我们注入的恒星。</p>
 *
 * <p>夜晚暗红大气由 {@code data/etbw4/timeline/kausia.json} 的 sky_color /
 * fog_color / sky_light 夜间关键帧实现（38/300 归一化 ≈ 0.127 的天光底；
 * 暗红色 #4a1c12），本类只负责天体层。</p>
 */
public final class KausiaSky {

    private static final Logger LOGGER = LogUtils.getLogger();

    /** 恒星 sprite：图集项 environment/celestial/star_proletes.png → etbw4_core:star_proletes。 */
    private static final ResourceLocation STAR_PROLETES =
            ResourceLocation.fromNamespaceAndPath("etbw4_core", "star_proletes");

    /** 恒星视直径：unbound sun() 用 size=11×倍率；灼焰星原设 ×1.238。 */
    private static final float STAR_SIZE = 11.0F * 1.238F;

    /** 恒星日行周期（刻）：跟随昼夜循环。 */
    private static final float STAR_PERIOD = 24000.0F;

    private KausiaSky() {
    }

    /** 注入灼焰星天空。须在客户端初始化（FMLClientSetupEvent）时调用；失败静默降级。 */
    public static void inject() {
        try {
            // 触发 unbound Skies 静态初始化后再写入注入表
            Skies.of(Level.OVERWORLD);

            ResourceKey<Level> kausia = ResourceKey.create(Registries.DIMENSION,
                    ResourceLocation.fromNamespaceAndPath("etbw4", "kausia"));

            // 唯一的恒星（proletes）；bodies 空 → 无月亮/无行星；rings 空 → 无环。
            CelestialBody star = new CelestialBody(
                    STAR_PROLETES, STAR_SIZE, STAR_PERIOD,
                    0.0F, 0.0F, 0.0F, 1.0F, 0);

            UnboundSkiesAccessor.unbound$skies().put(kausia, new Sky(star, List.of(), null));
            LOGGER.info("[EtBW4] Kausia sky injected: proletes star, no moon");
        } catch (Throwable t) {
            LOGGER.warn("[EtBW4] Kausia sky injection skipped: {}", t.toString());
        }
    }
}

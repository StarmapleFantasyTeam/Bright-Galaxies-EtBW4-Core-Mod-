package sfmod.etbw4.core.client.render;

import me.moltea.unbound.client.sky.CelestialBody;
import me.moltea.unbound.client.sky.Skies;
import me.moltea.unbound.client.sky.Sky;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.Registries;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import sfmod.etbw4.core.mixin.client.UnboundSkiesAccessor;

import java.util.List;

/**
 * 森勒尔星环（V7.3 / 14085 归属修正）：寒涡星（cryora）天空注入。
 *
 * <p>寒涡星是森勒尔（冰巨星）的冰霜卫星——站在寒涡星地表仰望，母行星带着
 * 星环悬在天空（土卫六→土星的对应关系）。unbound 对附属维度的天空只有
 * 环境色/雾（environment + timeline），天体渲染走 {@code client/sky/Skies}
 * 的内部表——附属 API 不开放此表，故通过 {@link UnboundSkiesAccessor}
 * 注入一条 Sky 记录。</p>
 *
 * <p><b>14085 归属修正</b>：unbound 的 {@code Rings} 是天空级图层，围绕天顶中心
 * 渲染，无法绑定单个天体——独立注入会让环看起来环绕寒涡星自转（错误归属）。
 * 现改为把环合成进森勒尔天体贴图 {@code senleer_ringed.png}（256²，环随天体移动、
 * 正确前后遮挡），Sky 的 rings 传 null。森勒尔深空天体球（Etbw4UnboundAddon）
 * 则用本体 + 独立 128² 环贴图 {@code space/senleer_rings.png}（inner 1.76 / outer 2.94）。</p>
 */
public final class SenleerSkyRings {

    private static final Logger LOGGER = LogUtils.getLogger();

    /** 森勒尔本体在寒涡星天空中的尺寸（参考 unbound 土卫六在土星天空的 3.15 放大）。 */
    private static final float SENLEER_SIZE = 12.0F;

    /** 母行星视运动周期（刻）：寒涡星公转约 0.6 游戏日（缓慢横越天空）。 */
    private static final float SENLEER_PERIOD = 14320.0F;

    private SenleerSkyRings() {
    }

    /**
     * 注入寒涡星天空。须在客户端初始化（FMLClientSetupEvent）时调用；
     * unbound 缺失或内部结构变化时静默降级（只影响天空观感，不阻塞启动）。
     */
    public static void inject() {
        try {
            // 触发 unbound Skies 静态初始化（其内部表构建完成后再注入）
            Skies.of(Level.OVERWORLD);

            ResourceKey<Level> cryora = ResourceKey.create(Registries.DIMENSION,
                    ResourceLocation.fromNamespaceAndPath("etbw4", "cryora"));

            // 14083 修复：unbound 的 celestials 图集由 DirectoryLister("environment/celestial", "")
            // 构建，把 textures/environment/celestial/<name>.png 映射为 sprite id "<namespace>:<name>"
            // （不含目录前缀）。此前写成 "environment/celestial/senleer" 导致图集查不到 → 品红缺失贴图。
            // 主恒星：Bright Stars 系主星（远日，小而稳定，日行运动）
            CelestialBody star = new CelestialBody(
                    ResourceLocation.fromNamespaceAndPath("unbound", "distant_sun"),
                    0.55F, 24000.0F, 0.0F, 0.0F, 0.0F, 0.7F, 0);

            // 14085 归属修正：unbound 的 Rings 是天空级层（围绕天顶中心渲染），
            // 独立注入会让环看起来围绕寒涡星自转，而非环绕森勒尔母行星——错误归属。
            // 改为把环直接合成进森勒尔天体贴图（senleer_ringed.png，环随天体走、正确遮挡），
            // 并撤掉独立 Rings 层（传 null）。此设计对应「从土卫六看带环土星」：
            // 环属于母行星本体，不在卫星地表横贯天空。
            CelestialBody senleer = new CelestialBody(
                    ResourceLocation.fromNamespaceAndPath("etbw4_core", "senleer_ringed"),
                    SENLEER_SIZE, SENLEER_PERIOD, 45.0F, -18.0F, 0.0F, 0.95F, 0);

            UnboundSkiesAccessor.unbound$skies().put(cryora, new Sky(star, List.of(senleer), null));
            LOGGER.info("[EtBW4] Ringed Senleer injected into cryora sky (rings bound to body, no sky-level Rings)");
        } catch (Throwable t) {
            LOGGER.warn("[EtBW4] Senleer sky injection skipped: {}", t.toString());
        }
    }
}

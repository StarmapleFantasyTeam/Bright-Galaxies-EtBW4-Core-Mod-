package sfmod.etbw4.core.client.render;

import com.mojang.logging.LogUtils;
import me.moltea.unbound.client.sky.CelestialBody;
import me.moltea.unbound.client.sky.Skies;
import me.moltea.unbound.client.sky.Sky;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.slf4j.Logger;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.mixin.client.UnboundSkiesAccessor;

import java.time.LocalDate;
import java.util.List;

/**
 * 各 etbw4 可登陆星球的天空天体统一注入（14087 / 12-15 定案）。
 *
 * <p>Unbound 的天空渲染器只对 {@code Skies.of(level) != null} 的维度接管，
 * 一旦某维度在内部 {@code SKIES} 表里有条目，原版太阳/月亮即被隐藏，
 * 只渲染本类注入的恒星与伴星。此前只有灼焰星（KausiaSky）与寒涡星
 * （SenleerSkyRings）注入过，萨莱娅 / 毒蚀星 / 蜜渊星没有条目 →
 * 天空仍显示主世界太阳与月亮。本类一次补全这些维度的天体。</p>
 *
 * <p>视直径（{@code size}，单位：度）为最终定稿值，直接采用用户给定数值——
 * 相对灼焰星母恒星 proletes 的倍率对照见下（灼焰星 1.0x = 13.618°）：</p>
 * <ul>
 *   <li>萨莱娅 saleia：母恒星 Luminae 12.62°（0.94x）+ 奥森利斯卫星 15.18°（1.81x）</li>
 *   <li>毒蚀星 brotia：母恒星 Pulai 13.8°（1.18x）+ 伴恒星 Talos 4.07°</li>
 *   <li>蜜渊星 melabyss：母恒星 Talos 17.6°（2.06x）+ 伴恒星 Pulai 3.83°</li>
 *   <li>寒涡星 cryora：母恒星 Proletes 6.274°（0.412x）+ 母行星森勒尔 15.6°（2.87x）</li>
 * </ul>
 *
 * <p>灼焰星本体仍由 {@link KausiaSky} 注入（proletes 13.618°，无伴星），保持不变。</p>
 *
 * <p>贴图走 Unbound 的 celestials 图集：图集项
 * {@code assets/etbw4_core/textures/environment/celestial/<name>.png} → sprite id
 * {@code etbw4_core:<name>}（不含目录前缀）。相关贴图已从 sky/ 目录复制到 atlas 目录。</p>
 *
 * <p><b>蜜渊星儿童节太阳彩蛋（§304）</b>：每年 5 月 30 日～6 月 2 日（含首尾，按系统本地日期），
 * 主恒星 Talos 的 sprite 替换为 {@code etbw4_core:star_talos_children_day}（128×128 卡通太阳），
 * 位置 / 视直径 / 伴星 Pulai 均不变；其余日期与配置关闭时完全保持原天空。
 * 开关为 {@code etbw4-client.toml} 的 {@code melabyss_children_day_sun_easter_egg}（默认开），
 * 客户端 tick 每 100 tick 检测日期窗口与配置变化并热切换，无需重启。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class Etbw4PlanetSkies {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static ResourceLocation sprite(String name) {
        return ResourceLocation.fromNamespaceAndPath("etbw4_core", name);
    }

    private static ResourceKey<Level> dim(String path) {
        return ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("etbw4", path));
    }

    /** 恒星日行周期（刻）。 */
    private static final float DAY = 24000.0F;
    /** 奥森利斯公转周期（刻）= 昼夜循环 × 1.34。 */
    private static final float ORSONLIS_PERIOD = 24000.0F * 1.34F;
    /** 森勒尔母行星视运动周期（刻）。 */
    private static final float SENLEER_PERIOD = 14320.0F;

    /** 蜜渊星主恒星：常规 Talos 贴图与儿童节卡通太阳贴图。 */
    private static final ResourceLocation STAR_TALOS = sprite("star_talos");
    private static final ResourceLocation STAR_TALOS_CHILDREN_DAY = sprite("star_talos_children_day");
    /** 彩蛋状态热检查间隔（tick，约 5 秒）。 */
    private static final int SYNC_INTERVAL_TICKS = 100;
    private static int syncCounter = 0;
    /** 当前已注入的彩蛋状态；null = 尚未注入。 */
    private static Boolean eggActive = null;

    /** 主恒星（太阳位）：day 周期、无相位/倾角偏差、亮度 1.0、单帧贴图。 */
    private static CelestialBody star(ResourceLocation sprite, float size) {
        return new CelestialBody(sprite, size, DAY, 0.0F, 0.0F, 0.0F, 1.0F, 0);
    }

    /** 伴天体（卫星 / 行星 / 远处伴恒星）：可指定周期、方位、仰角与亮度。 */
    private static CelestialBody body(ResourceLocation sprite, float size, float period,
                                       float phase, float tilt, float brightness) {
        return new CelestialBody(sprite, size, period, phase, tilt, 0.0F, brightness, 0);
    }

    private Etbw4PlanetSkies() {
    }

    /** 每年 5/30–6/2（含首尾）为儿童节太阳彩蛋窗口，按系统本地日期判断。 */
    public static boolean isChildrenDayWindow() {
        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int day = today.getDayOfMonth();
        return (month == 5 && day >= 30) || (month == 6 && day <= 2);
    }

    /** 彩蛋是否应当生效：配置开启且处于日期窗口内。 */
    private static boolean shouldUseEgg() {
        return Etbw4ClientConfig.melabyssChildrenDaySun() && isChildrenDayWindow();
    }

    /** 构造蜜渊星天空：仅主恒星贴图随彩蛋切换，其余参数与常态完全一致。 */
    private static Sky melabyssSky(boolean egg) {
        ResourceLocation sun = egg ? STAR_TALOS_CHILDREN_DAY : STAR_TALOS;
        return new Sky(
                star(sun, 17.6F),
                List.of(body(sprite("star_pulai"), 3.83F, DAY, 190.0F, 54.0F, 0.85F)),
                null);
    }

    /** 注入全部星球天空。须在客户端初始化（FMLClientSetupEvent）时调用；失败静默降级。 */
    public static void inject() {
        try {
            // 触发 unbound Skies 静态初始化后再写入注入表
            Skies.of(Level.OVERWORLD);

            var skies = UnboundSkiesAccessor.unbound$skies();

            // 萨莱娅：Luminae 恒星（0.94x, 12.62°）+ 奥森利斯卫星（1.81x, 15.18°）
            skies.put(dim("saleia"), new Sky(
                    star(sprite("star_luminae"), 12.62F),
                    List.of(body(sprite("moon_orsonlis"), 15.18F, ORSONLIS_PERIOD,
                            118.0F, 41.0F, 0.9F)),
                    null));

            // 毒蚀星：Pulai 恒星（1.18x, 13.8°）+ 远处伴恒星 Talos（4.07°）
            skies.put(dim("brotia"), new Sky(
                    star(sprite("star_pulai"), 13.8F),
                    List.of(body(sprite("star_talos"), 4.07F, DAY, 205.0F, 58.0F, 0.85F)),
                    null));

            // 蜜渊星：Talos 恒星（2.06x, 17.6°）+ 远处伴恒星 Pulai（3.83°）
            // 5/30–6/2 且配置开启时，主恒星替换为儿童节卡通太阳贴图
            boolean egg = shouldUseEgg();
            skies.put(dim("melabyss"), melabyssSky(egg));
            eggActive = egg;

            // 寒涡星：Proletes 恒星（0.412x, 6.274°）+ 母行星森勒尔（2.87x, 15.6°）
            // 环已合成进 senleer_ringed 贴图（随天体移动 + 正确遮挡），Sky.rings 传 null。
            skies.put(dim("cryora"), new Sky(
                    star(sprite("star_proletes"), 6.274F),
                    List.of(body(sprite("senleer_ringed"), 15.6F, SENLEER_PERIOD,
                            45.0F, -18.0F, 0.95F)),
                    null));

            LOGGER.info("[EtBW4] Planet skies injected: saleia(Luminae+Orsonlis), "
                    + "brotia(Pulai+Talos), melabyss(Talos+Pulai"
                    + (egg ? ", children-day sun" : "") + "), cryora(Proletes+Senleer)");
        } catch (Throwable t) {
            LOGGER.warn("[EtBW4] Planet sky injection skipped: {}", t.toString());
        }
    }

    /** 客户端 tick：定期检测日期窗口与配置开关变化，热切换蜜渊星太阳贴图（无需重启）。 */
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (++syncCounter < SYNC_INTERVAL_TICKS) {
            return;
        }
        syncCounter = 0;
        syncChildrenDayEgg();
    }

    /** 同步儿童节彩蛋状态；关闭或离开日期窗口时恢复常规 Talos 贴图。 */
    public static void syncChildrenDayEgg() {
        if (eggActive == null) {
            return;
        }
        try {
            boolean want = shouldUseEgg();
            if (want == eggActive) {
                return;
            }
            UnboundSkiesAccessor.unbound$skies().put(dim("melabyss"), melabyssSky(want));
            eggActive = want;
            LOGGER.info("[EtBW4] Melabyss Children's Day sun easter egg {}: {}",
                    want ? "enabled" : "disabled", want ? STAR_TALOS_CHILDREN_DAY : STAR_TALOS);
        } catch (Throwable t) {
            LOGGER.warn("[EtBW4] Melabyss Children's Day sun sync skipped: {}", t.toString());
        }
    }
}

package sfmod.etbw4.core.unbound;

import me.moltea.unbound.api.creature.Species;
import me.moltea.unbound.api.creature.SpeciesSpec;
import me.moltea.unbound.api.sky.BodyKind;
import me.moltea.unbound.api.sky.Sky;
import me.moltea.unbound.api.sky.Telescope;
import me.moltea.unbound.api.space.Space;
import me.moltea.unbound.api.space.SpaceBodyKind;
import me.moltea.unbound.api.space.SpaceBodySpec;
import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;
import me.moltea.unbound.api.travel.Craft;
import me.moltea.unbound.api.travel.Destination;
import me.moltea.unbound.api.travel.DestinationSpec;
import me.moltea.unbound.api.travel.Travel;
import me.moltea.unbound.api.travel.TravelEvents;
import me.moltea.unbound.progress.Goal;
import me.moltea.unbound.progress.Guide;
import me.moltea.unbound.progress.GuideAddons;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.registry.ModItems;
import sfmod.etbw4.core.planet.PlanetData;
import sfmod.etbw4.core.planet.PlanetRegistry;
import sfmod.etbw4.core.planet.SaleiaKeys;

import java.util.ArrayList;
import java.util.List;

/**
 * demo37.0（Unbound 重制版）：EtBW4 核心模组的 Unbound 扩展入口。
 *
 * <p>自研飞船终端与跃迁链路已整体移除，跨维度航行全部交给 Unbound：</p>
 * <ol>
 *   <li><b>天体注册</b>：把 {@code data/etbw4/planets/*.json} 的星球清单注册为
 *       Unbound Destination——{@code dimension()} 直接沿用 etbw4 原维度
 *       （维度 json / dimension_type / worldgen 原样保留），环境设定（重力/大气）
 *       由 {@code data/etbw4/environment/dimension/*.json} 让 Unbound 识别
 *       （属性不变，双轨保留 etbw4 天气系统）；</li>
 *   <li><b>深空航行（星际航线）</b>：全部可前往星球 {@code craft(DEEP_SPACE_ROCKET)}
 *       （Road.SPACE，主世界发射），卫星 {@code moonOf()} 挂到已注册的母行星；</li>
 *   <li><b>抵达提示</b>：监听 Unbound {@link TravelEvents#LANDING}，降落到 etbw4
 *       星球时复用原有全息抵达横幅（成就音效 + 10 秒展示）。</li>
 * </ol>
 *
 * <p>发现机制：NeoForgePlatform 扫描 mod 文件的 class interfaces 找到本类
 * （public 无参构造，无需注解），{@code Addons.load()} 在 Unbound 主类构造期调用。</p>
 */
public final class Etbw4UnboundAddon implements UnboundAddon {

    private static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    /** 地球表面重力（m/s²）：PlanetData.gravity → Unbound 相对倍数换算基准。 */
    private static final float EARTH_GRAVITY = 9.81F;

    /**
     * 已由 Unbound 内置流程覆盖的太阳系天体（2026-12-11）：
     * 谷神星 / 土卫六 / 冥王星 / 土星。这些世界 Unbound 日志里本来就有自己的
     * 条目（世界页 world 节点 + 土星星辰观测卡），etbw4 再注册独立天体卡会
     * 出现重复。现在跳过星志书/望远镜天体注册，仅保留目的地（维度不变），
     * etbw4 侧的独立规划内容改由 {@code UnboundJournalAppendMixin} 追加到
     * Unbound 原有条目文本之后（合并展示，不再各说各话）。
     */
    private static final java.util.Set<String> UNBOUND_COVERED_BODIES =
            java.util.Set.of("ceres", "titan", "pluto", "saturn");

    @Override
    public void register(AddonContext ctx) {
        // Unbound addon 注册期早于任何 ResourceManager——内置星球清单走 classpath 直读
        PlanetRegistry.loadBuiltin();

        int registered = 0;
        int celestial = 0;
        for (PlanetData planet : PlanetRegistry.planets()) {
            // 星志书 / 天文观测：所有天体（含不可登陆的气态巨行星）都登记为可观测天体，
            // 让初始那本书的「天体」页能看到 etbw4 星球。id 前缀固定 body/ + ctx.id(path)，
            // 恰好落入 JournalScreen.cards(box, "body/", ...) 的过滤条件。
            // 例外：谷神星/土卫六/冥王星/土星已由 Unbound 内置条目覆盖，跳过避免重复。
            if (UNBOUND_COVERED_BODIES.contains(planet.id().getPath())) {
                LOGGER.info("[EtBW4] skip star-journal body {}: covered by unbound builtin",
                        planet.id());
            } else {
                registerStarJournalBody(ctx, planet, celestial);
            }
            celestial++;

            // 气态巨行星（森勒尔/土星）不可登陆：不注册 destination，
            // 但上面已作为望远镜观测天体登记在星志书里
            if (!planet.isVisitable()) {
                continue;
            }
            DestinationSpec spec = new DestinationSpec(planet.id().getPath())
                    // 星球维度保留：仍用 etbw4 自己的 dimension json 与群系/世界生成
                    .dimension(planet.level())
                    // 深空航行（星际航线）：Road.SPACE，主世界发射，DEEP_SPACE_ROCKET 档
                    .craft(Craft.DEEP_SPACE_ROCKET)
                    // 重力换算：m/s² → 相对地球倍数（萨莱娅 12.36 → 1.26G，与设定一致）
                    .gravity(planet.gravity() / EARTH_GRAVITY)
                    .name(planet.translatable() == null || planet.translatable().isBlank()
                            ? planet.name() : planet.translatable())
                    .orbit(orbitOf(planet))
                    .fuel(fuelOf(planet));
            // 深空球面 chart：优先用 etbw4_core:textures/space/<id>.png（128x128 正方形
            // 展开图，源 Space Engine Surface/base.png 降级）——深空 PlanetBall 按经纬度
            // 采样此图动态球面化，必须是无透明边、无预设明暗的纯展开图，成品球图会出
            // 「球中球」怪圈。缺席时回落旧详情贴图 planetTexture() 保持兼容。
            // 注意：详情区/星志书观测 UI 仍走 planetTexture()（方形成品球图，两路互不干扰）。
            // addon 注册期早于 ResourceManager，用 classpath 直读探测资源存在（同
            // PlanetRegistry.loadBuiltin 思路），只给已放展开图的星球切换，其余安全回落。
            String chartPath = "textures/space/" + planet.id().getPath() + ".png";
            ResourceLocation texture;
            if (Etbw4UnboundAddon.class.getResourceAsStream(
                    "/assets/" + Etbw4Core.MODID + "/" + chartPath) != null) {
                texture = ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, chartPath);
            } else {
                texture = planet.planetTexture();
            }
            spec.chart(texture);
            // 卫星挂母行星：仅当母行星也是可前往星球（已注册 destination）
            if (planet.isMoon() && planet.parent() != null
                    && registeredDestination(planet.parent().getPath())) {
                spec.moonOf(ctx.id(planet.parent().getPath()));
            }
            Travel.addDestination(ctx, spec);
            registered++;
            LOGGER.info("[EtBW4] Unbound destination registered: {} -> {} (gravity {}G)",
                    planet.id(), planet.level().location(), String.format("%.2f", planet.gravity() / EARTH_GRAVITY));
        }
        LOGGER.info("[EtBW4] Unbound addon ready: {} destinations on the deep-space road, {} star-journal bodies",
                registered, celestial);

        // 奥尔特云环境带（V7.3）：环境级非必经支线——不设维度、不设降落点。
        // 以 CLUSTER 深空天象（异象式发现）注册：天文中望远镜（天体照相仪档）发现后
        // 点亮星志书隐藏节点；彗核冰（OORT_COMET_ICE）为其奖励科技材料锚点。
        // 后续对接点（注释留底）：
        //  1) 深空航路雾带（塞德娜→霜原星途中环境效果）：可挂自研星图渲染层；
        //  2) 天文台课题奖励：Stations.addResearch(...).anomalies(n, ctx.id("oort_cloud"))
        //     可直接引用本 sight id——完成奥尔特云支线给实用科技（跃迁耗能微降 /
        //     燃料效率 / 星图增强），不卡主线（软奖励，非任何硬前置）。
        registerOortCloudSight(ctx);

        // 矮新星「双子 U」（V7.3）：激变变星异象事件——吸积盘周期性间歇爆发。
        // 观测侧：CLUSTER 类异象（折射镜档），星志书隐藏节点，异象式发现；
        // 事件侧：DwarfNovaEvents 服务端周期管理（3 天周期 / 爆发 0.5 天），
        // 爆发窗口开始时通过 Unbound 通讯频道（Notices.CHANNEL）全服播报；
        // 奖励侧：天文台研究课题「矮新星周期监测」引用本 sight（anomalies），
        // 完成给星核电池（实用科技软奖励，非任何硬前置）。
        registerDwarfNovaSight(ctx);

        // 柯伊伯带真实天体：创神星 / 妊神星（太阳系天体球，独立于 planets/*.json 维度体系）
        registerKuiperBeltBodies(ctx);

        // J1407b「超级土星」（2026-12-11）：系外气态巨行星 + 迄今观测到最大的星环系
        registerJ1407bSpaceBody(ctx);

        // 森勒尔 Senleer（2026-12-14）：冰巨星母行星 + 青绿环系，寒涡星的母星
        registerSenleerSpaceBody(ctx);

        // 生命图志（14098）：萨莱娅已定型的银木蝶接入 Species.add 官方 API。
        // id 必须与实体注册名 silver_moth 一致（AddonSpecies 按 ENTITY_TYPE 键懒关联），
        // 维度用 etbw4:saleia → worldOf 返回 "etbw4:saleia"，图志自动归入萨莱娅世界分组。
        // 仅登记图志卡片元数据；招式/交互挂钩在 SilverMothEntity 类内接 Species.goals/interact。
        registerSilverMothSpecies(ctx);

        // 星球 BOSS 图志（14100）：灼焰星烈焰骑士 / 毒蚀星腐化飞龙 / 谷神星小行星骷髅
        // 接入生命图志「研究与守卫」栏。Species.add 只给 beast 分组，group 由
        // AtlasBossGroupMixin 按 id 覆盖为 master/guardian；谷神星用 unbound:ceres
        // 维度并入 Unbound 内置谷神星页面，灼焰/毒蚀用各自 etbw4 维度。
        registerBossSpecies(ctx);

        // 星尘日志（14099）：彩蛋唱片《梦幻的星海回声》的来龙去脉条目——
        // 用 GuideAddons.add 注册为常驻可见的文本节点（持有唱片即解锁），
        // 文本走 guide.etbw4_core.node.<path>.title/.text/.task。
        registerGlacioVariationLoreNode(ctx);

        // 抵达提示：降落 etbw4 星球时复用全息抵达横幅（Unbound 航行流程驱动)
        TravelEvents.LANDING.register((ServerPlayer player, Destination dest,
                                       net.minecraft.core.BlockPos pos, boolean first) -> {
            ResourceLocation dim = dest.dimension().location();
            if (!Etbw4Core.MODID.equals(dim.getNamespace()) && !"etbw4".equals(dim.getNamespace())) {
                return;
            }
            sfmod.etbw4.core.network.Etbw4Network.sendArrival(player, dim.getPath());
        });
    }

    /**
     * 奥尔特云深空天象（V7.3）：CLUSTER 类异象，天体照相仪（ASTROGRAPH）档可观测。
     *
     * <p>星志书节点 id 必须与 {@code Sky.sight} 的 progressId 一致：
     * {@code "sight/" + ctx.id(path)}（unbound AddonSky.sightKey 前缀 "sight/"）。
     * 节点 hidden=true：星志书里默认不可见，望远镜首次发现后由进度键点亮——
     * 与原版异象（星云/星团/星系）一致的发现节奏。文本走
     * {@code sky_sight.etbw4_core.oort_cloud} 语言键。</p>
     */
    private void registerOortCloudSight(AddonContext ctx) {
        try {
            Sky.sight(ctx, "oort_cloud", me.moltea.unbound.api.sky.SightKind.CLUSTER, Telescope.ASTROGRAPH)
                    // 天球位置：放在行星天体网格之外，避免与既有天体重叠
                    .at(0.62F, 0.32F)
                    .size(4.0F)
                    // 苍白冰蓝色调（冰尘雾带）
                    .color(0xFFB8D0E8)
                    .register();

            String journalId = "sight/" + ctx.id("oort_cloud");
            GuideAddons.add(
                    journalId,
                    Guide.Chapter.valueOf("interstellar"),  // 塞德娜支线：星际章节（发现后归入此阶段）
                    List.of("journal"),
                    true,                       // hidden：望远镜发现前不显示（异象式发现）
                    () -> Items.SPYGLASS,
                    me.moltea.unbound.progress.Goal.known(journalId));
            LOGGER.info("[EtBW4] Oort Cloud sight registered: {}", journalId);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip oort_cloud sight: {}", e.toString());
        }
    }

    /**
     * 矮新星「双子 U」（V7.3）：激变变星周期爆发异象。
     *
     * <p>现实原型 U Gem / SS Cyg：白矮星-伴星密近双星，吸积盘热粘滞不稳定导致
     * 间歇性增亮（1-2 天内亮 2-6 星等，数天到数周后回落）——与超新星
     * 「爆发即终结」不同，矮新星是<b>可复现的周期事件</b>。unbound 原生异象只有
     * 一次性脚本化的超新星（蟹状星云线），本异象填补「激变变星」空档。</p>
     *
     * <p>爆发周期由 {@link DwarfNovaEvents} 服务端驱动：每 3 游戏日爆发 0.5 游戏日，
     * 爆发开始时通过通讯频道播报。异象本体注册为 CLUSTER 类（折射镜档可观测），
     * 星志书隐藏节点异象式发现；天文台研究课题 {@code dwarf_nova_monitor} 引用
     * 本 sight 的 anomalies 数据，完成奖励星核电池。</p>
     */
    private void registerDwarfNovaSight(AddonContext ctx) {
        try {
            ResourceLocation sightId = Sky.sight(ctx, "dwarf_nova",
                            me.moltea.unbound.api.sky.SightKind.CLUSTER, Telescope.REFRACTOR)
                    // 天球位置：天鹰座方向（与 U Gem 实际天区风格一致的虚构挂点）
                    .at(0.71F, 0.44F)
                    .size(1.6F)
                    // 冰蓝白星光（吸积盘热斑色温）
                    .color(0xFFCFE4FF)
                    .register();

            String journalId = "sight/" + ctx.id("dwarf_nova");
            GuideAddons.add(
                    journalId,
                    Guide.Chapter.valueOf("space"),     // 太空章节：星舰时代从太空观测的异象
                    List.of("journal"),
                    true,                       // hidden：望远镜首次发现后点亮（异象式发现）
                    () -> Items.SPYGLASS,
                    Goal.known(journalId));

            // 天文台研究课题：引用本异象的观测数据（ anomalies 2 份）
            me.moltea.unbound.api.space.Stations.addResearch(ctx,
                    new me.moltea.unbound.api.space.ResearchSpec("dwarf_nova_monitor")
                            .minutes(30)
                            .anomalies(2, sightId.toString())
                            .result(ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "star_battery")));

            LOGGER.info("[EtBW4] Dwarf nova sight registered: {} (outburst every {} ticks)",
                    journalId, DwarfNovaEvents.CYCLE_TICKS);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip dwarf_nova sight: {}", e.toString());
        }
    }

    /**
     * 柯伊伯带真实天体补录：创神星（Quaoar）——2026-11-30。
     *
     * <p>与 {@code planets/*.json} 的可登陆维度体系相互独立：这里注册的是 Unbound
     * 太阳系里的<b>天体球</b>（api.space），星舰可瞄准、飞近、看环、停表面；文本走
     * {@code space_body.etbw4_core.<path>} 及 .facts/.near。Unbound 内置太阳系天体
     * 本就不含这颗（见 PROGRESS §59），正好补齐。</p>
     *
     * <p>2026-12-14 去重（Unbound 0.18.2）：<b>妊神星 Haumea 及其卫星
     * hiiaka/namaka 已由官方实装</b>（moltea/unbound_issues#50），故移除本项目
     * 先前单独注册的 haumea 天体球，避免星图重复。维度数据仍留包内作弊可达。</p>
     *
     * <p>参数按反编译 API 换算：{@code orbit(AU, 角度)} 内部 {@code 12000×AU^0.7}；
     * {@code size(半径比)} 地球=1.0、内置谷神星 0.0743/冥王星 0.186；
     * {@code look(倾角, 自转小时, 霾色, 高光色)}；{@code rings(内倍率, 外倍率, 环贴图, 不透明度)}。</p>
     */
    private void registerKuiperBeltBodies(AddonContext ctx) {
        // 创神星：43.7 AU、半径约 555km（地球比 0.087）、自转 8.77h；
        // 招牌是两道位于洛希极限之外的环（Q1R≈7.3R / Q2R≈4.5R），这里用较宽的外环表达。
        // 官方 0.18.2 未实装 quaoar，保留本补录。
        try {
            ResourceLocation quaoar = Space.addBody(ctx, new SpaceBodySpec("quaoar")
                    .kind(SpaceBodyKind.DWARF)
                    .orbit(43.7D, 118.0F)
                    .size(0.087D)
                    .look(12.0F, 8.77F, 0xFFC8B8A8, 0xFFE6D8C8)
                    .rings(4.5D, 7.3D, ctx.id("textures/space/quaoar_rings.png"), 0.55F)
                    .chart(ctx.id("textures/space/quaoar.png")));
            LOGGER.info("[EtBW4] Space body registered: quaoar -> {}", quaoar);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip quaoar space body: {}", e.toString());
        }
        // 注：haumea/hiiaka/namaka 天体球已在 0.18.2 由 Unbound 官方注册，跳过。
    }

    /**
     * J1407b「超级土星」（2026-12-11）：半人马座 J1407 系统的系外气态巨行星。
     *
     * <p>现实原型：距太阳约 434 光年，约 16-40 倍木星质量（年轻气态巨行星/褐矮星
     * 边界）；2007 年凌星数据揭示了一座直径约 0.18 AU 的巨型环系——约土星环的
     * 两百倍宽，比土星环明显得多，被媒体称为「超级土星」。不可登陆（无 solid
     * surface），注册为深空天体球：星舰可瞄准、飞近、看环；文本走
     * {@code space_body.etbw4_core.j1407b} 及 .facts/.near。</p>
     *
     * <p>参数换算同柯伊伯带补录：{@code orbit(AU, 角度)} 内部 {@code 12000×AU^0.7}
     * ——434 光年无法直接映射，取 434 作「天文单位位标」让它在星图上落到
     * 柯伊伯带之外很远的位置（系外天体的示意表达）；环系用远超土星的
     * 内 2.0 / 外 9.5 半径倍率表达「环比行星大一个数量级」的观感。</p>
     */
    private void registerJ1407bSpaceBody(AddonContext ctx) {
        try {
            ResourceLocation j1407b = Space.addBody(ctx, new SpaceBodySpec("j1407b")
                    .kind(SpaceBodyKind.PLANET)
                    .orbit(434.0D, 207.0F)
                    .size(1.15D)
                    .look(19.0F, 10.0F, 0xFFC89860, 0xFFE8C8A0)
                    .rings(2.0D, 9.5D, ctx.id("textures/space/j1407b_rings.png"), 0.75F)
                    .chart(ctx.id("textures/space/j1407b.png")));
            LOGGER.info("[EtBW4] Space body registered: j1407b -> {}", j1407b);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip j1407b space body: {}", e.toString());
        }
    }

    /**
     * 森勒尔 Senleer（2026-12-14）：冰巨星母行星，寒涡星（cryora）的母星。
     *
     * <p>设定（PROGRESS）：青绿+浅黄条纹气态巨行星，近天王星/海王星一档的冰巨星，
     * 500 光年外的独立恒星系统。不可登陆（无 solid surface），注册为深空天体球：
     * 星舰可瞄准、飞近、看环。环系为青绿色，内外半径倍率按用户 14085 定案
     * inner 1.76 / outer 2.94（≈土星环宽 1.14×，明显但不过分夸张）。</p>
     *
     * <p>对应地表侧：寒涡星天空的森勒尔环不再用天空级 Rings（会错误环绕寒涡星），
     * 改为合成进天体贴图 {@code senleer_ringed.png}（见 SenleerSkyRings）。
     * 深空球用本体贴图 + 独立 128² 环贴图 {@code space/senleer_rings.png}。</p>
     */
    private void registerSenleerSpaceBody(AddonContext ctx) {
        try {
            ResourceLocation senleer = Space.addBody(ctx, new SpaceBodySpec("senleer")
                    .kind(SpaceBodyKind.PLANET)
                    .orbit(500.0D, 96.0F)   // 500 光年位标 → 星图远端；角度避让 j1407b(207°)
                    .size(3.9D)              // 冰巨星≈天王星/海王星一档（地球半径×3.9）
                    .look(28.0F, 17.0F, 0xFF9ED8D2, 0xFFE8DCB0)  // 倾角/自转h/青绿霾/浅黄高光
                    .rings(1.76D, 2.94D, ctx.id("textures/space/senleer_rings.png"), 0.62F)
                    .chart(ctx.id("textures/space/senleer.png")));
            LOGGER.info("[EtBW4] Space body registered: senleer -> {}", senleer);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip senleer space body: {}", e.toString());
        }
    }

    /**
     * 生命图志（14098）：把萨莱娅「银木蝶」登记为 Unbound 物种。
     *
     * <p>走官方 {@link Species#add} API——无需 mixin。id 用 {@code "silver_moth"}，
     * 经 {@code ctx.id} 解析为 {@code etbw4_core:silver_moth}，与
     * {@code ModEntities.SILVER_MOTH} 的实体注册名一致，图志按 ENTITY_TYPE 键懒关联。</p>
     *
     * <p>维度 {@code etbw4:saleia} 经 {@code AddonSpecies.worldOf} 返回完整字符串
     * {@code "etbw4:saleia"}，图志据此把它归入萨莱娅世界分组。银木蝶是半敌对飞行
     * 限时生物，不做驯服/繁育/剪取，只标 {@code flies()} + 群系 + 群大小 + 掉落的
     * 蝶翼样本；招式与交互挂钩在 {@code SilverMothEntity} 类内接
     * {@code Species.goals}/{@code Species.interact}。</p>
     */
    private void registerSilverMothSpecies(AddonContext ctx) {
        try {
            ResourceLocation id = Species.add(ctx, "silver_moth",
                    SpeciesSpec.of(SaleiaKeys.SALEIA_DIMENSION)
                            .temper(SpeciesSpec.Temper.NEUTRAL)
                            .flies()
                            .biomes(ResourceLocation.fromNamespaceAndPath("etbw4", "saleia_silver"))
                            .group(1, 3)
                            .drops(ResourceLocation.fromNamespaceAndPath("etbw4_core", "silver_moth_wing"))
                            .samples(ResourceLocation.fromNamespaceAndPath("etbw4_core", "silver_moth_wing"))
                            .color(0xE2E8F8));
            LOGGER.info("[EtBW4] Life atlas species registered: silver_moth -> {}", id);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip silver moth species: {}", e.toString());
        }
    }

    /**
     * 星球 BOSS 接入生命图志（14100）：灼焰星烈焰骑士 / 毒蚀星腐化飞龙 /
     * 谷神星小行星骷髅，显示在维度详情页「研究与守卫」栏。
     *
     * <p>官方 {@code Species.add} 只给 {@code beast} 分组（进「谁住在哪里」栏），
     * 真正把 group 提升为 {@code master}/{@code guardian} 的是
     * {@link sfmod.etbw4.core.mixin.AtlasBossGroupMixin}（按 id 覆盖 merge 写入的条目）。
     * 这里只负责登记物种元数据 + world 归属：</p>
     * <ul>
     *   <li>烈焰骑士 → 维度 {@code etbw4:kausia} → worldOf 得 {@code etbw4:kausia}；</li>
     *   <li>腐化飞龙 → 维度 {@code etbw4:brotia} → worldOf 得 {@code etbw4:brotia}；</li>
     *   <li>小行星骷髅 → 维度 {@code unbound:ceres} → worldOf 得 {@code ceres}，
     *       合并进 Unbound 内置谷神星页（与 ahuna_tortoise 等 3 物种同页）。</li>
     * </ul>
     *
     * <p>id 必须与实体注册名一致（flame_knight / corruption_dragon / asteroid_skull），
     * 生命图志按 ENTITY_TYPE 键懒关联；击败进度键的授予见
     * {@code ServerEvents.onBossDefeated()}。</p>
     */
    private void registerBossSpecies(AddonContext ctx) {
        registerOneBossSpecies(ctx, "flame_knight", "kausia", 0xFF7A2A);
        registerOneBossSpecies(ctx, "corruption_dragon", "brotia", 0x7A4A9C);
        // 谷神星合并进 Unbound 内置页面：用 unbound:ceres 维度让 worldOf 返回 "ceres"
        registerBossSpeciesInWorld(ctx, "asteroid_skull",
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.registries.Registries.DIMENSION,
                        ResourceLocation.fromNamespaceAndPath("unbound", "ceres")), 0xBFB8A6);
    }

    private void registerOneBossSpecies(AddonContext ctx, String name, String dimensionPath, int color) {
        registerBossSpeciesInWorld(ctx, name,
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.registries.Registries.DIMENSION,
                        ResourceLocation.fromNamespaceAndPath("etbw4", dimensionPath)), color);
    }

    private void registerBossSpeciesInWorld(AddonContext ctx, String name,
                                            net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> dim,
                                            int color) {
        try {
            ResourceLocation id = Species.add(ctx, name,
                    SpeciesSpec.of(dim)
                            .temper(SpeciesSpec.Temper.HOSTILE)
                            .group(1, 1)
                            .color(color));
            LOGGER.info("[EtBW4] Life atlas boss species registered: {} -> {}", name, id);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip boss species {}: {}", name, e.toString());
        }
    }

    /**
     * 星尘日志（14099）：彩蛋唱片《梦幻的星海回声》的来龙去脉条目。
     *
     * <p>这是一首"飞跃星辰"歌词版《霜原跃迁》旋律的融合变奏：本为结局曲
     * 《飞越星辰》准备，因旋律不太适合而落选；落选旋律复用于插曲《霜原跃迁》
     * 并整体重写歌词（正式版 glacio_warps），而这版仍带《飞越星辰》歌词的
     * 融合旋律因太过好听不忍删除，最终单独以唱片形式作为彩蛋收藏。正式演出
     * 使用两曲各自的正式版本，本唱片不承担叙事职能。</p>
     *
     * <p>用 {@link GuideAddons#add} 注册为日志节点（hidden=false 常驻可见、
     * {@link Goal#GRANTED} 始终可点亮），确保玩家随时能读到这段彩蛋故事。
     * 文本走 {@code guide.etbw4_core.node.glacio_variation_lore.title/.text/.task}
     * （由 {@code Guide.textKey} 按 {@code guide.<ns>.node.<path>.<suffix>} 生成）。</p>
     */
    private void registerGlacioVariationLoreNode(AddonContext ctx) {
        try {
            String journalId = ctx.id("glacio_variation_lore").toString();
            GuideAddons.add(
                    journalId,
                    Guide.Chapter.valueOf("interstellar"), // 星际章节：与霜原跃迁/星际航行内容归档
                    List.of("journal"),
                    false,                       // hidden=false：常驻可见，故事随时可读
                    () -> ModItems.MUSIC_DISC_GLACIO_WARPS_VARIATION.get(), // 图标=彩蛋唱片
                    Goal.GRANTED);               // 无门槛点亮
            LOGGER.info("[EtBW4] Stardust journal lore node registered: {}", journalId);
        } catch (RuntimeException e) {
            LOGGER.warn("[EtBW4] skip glacio variation lore node: {}", e.toString());
        }
    }

    /**
     * 把一个 etbw4 天体登记进 Unbound 星志书（初始给的那本书）的「天体」页与天文观测系统。
     *
     * <p>星志书的天体卡片来自 {@code Guide.NODES} 中 id 以 {@code body/} 开头的节点，
     * 需两步配合：</p>
     * <ol>
     *   <li>{@link Sky#body} 把天体注册成可观测天象（在夜空/望远镜中有位置），并给出观测贴图；
     *       {@code Sky.body} 内部用 {@code ctx.id(path)} 生成 id {@code etbw4_core:<path>}，
     *       其 {@code progressId()} 即 {@code body/etbw4_core:<path>}；</li>
     *   <li>{@link GuideAddons#add} 用同样的 {@code body/etbw4_core:<path>} 作为书页节点 id
     *       （不能走 Journal.addNode——它会给 id 加 {@code etbw4_core:} 前缀而错过 body/ 过滤）。
     *       章节按主线流程分配（{@link #chapterFor}），太阳系天体跟随主线，
     *       原创天体排在比邻星（霜原星）之后且需造出星际驱动器才点亮。</li>
     * </ol>
     * 标题文本走 {@code sky_body.etbw4_core.<path>} 语言键（见各语言 lang 文件）。
     */
    private void registerStarJournalBody(AddonContext ctx, PlanetData planet, int index) {
        String path = planet.id().getPath();
        ResourceLocation bodyId = ctx.id(path);
        BodyKind kind = planet.isMoon() ? BodyKind.MOON : BodyKind.PLANET;
        // 观测贴图：复用星球贴图（BodyBuilder.sprite 传的是 gui sprite 名，
        // 这里放 etbw4_core:observatory/body/<id>，资源由 build 期生成）
        ResourceLocation sprite = ResourceLocation.fromNamespaceAndPath(
                Etbw4Core.MODID, "observatory/body/" + path);

        try {
            // 书页节点：id 必须是 Sky.body.progressId() = "body/" + internal(id)
            // 对 addon（非 unbound 命名空间）internal(id) = "etbw4_core:<path>"
            String journalId = "body/" + bodyId.toString();
            Sky.body(ctx, path, kind, Telescope.REFRACTOR)
                    .at(skyX(index), skyY(index))
                    .radius(kind == BodyKind.MOON ? 1.6F : 2.6F)
                    .sprite(sprite)
                    .grants(journalId)          // 望远镜发现时点亮书页节点
                    .register();

            GuideAddons.add(
                    journalId,
                    chapterFor(planet),         // 主线流程章节（比邻星后段/远方之路见 chapterFor）
                    List.of("journal"),         // 挂在初始书根节点下（父节点始终可达，不卡可见性）
                    false,                      // hidden=false：节点在所属章节内可见
                    () -> Items.SPYGLASS,       // PATH 页图标（天体页用 sprite）
                    gatedByStarDrive(planet) ? starDriveGoal() : Goal.GRANTED);
            LOGGER.info("[EtBW4] Star Journal body registered: {} ({}, chapter={}, gated={})",
                    journalId, kind, chapterFor(planet).id(), gatedByStarDrive(planet));
        } catch (RuntimeException e) {
            // 天体已由其它 addon/数据包注册时不让整个模组启动失败
            LOGGER.warn("[EtBW4] skip star-journal body {}: {}", bodyId, e.toString());
        }
    }

    /**
     * 星志书章节分配（流程对齐，2026-12-03）。
     *
     * <p>主线流程：谷神星 → 土卫六 → 冥王星 → 塞德娜 → 霜原星（比邻星）：</p>
     * <ul>
     *   <li>小行星带 / 土星系（谷神星、土卫六、土星本体）→ {@code space}（太空，对应
     *       unbound 星舰时代）；</li>
     *   <li>冥王星及更远（塞德娜、妊神星系支线、霜原星=比邻星）→ {@code interstellar}
     *       （星际，与 unbound 自带 master/pluto 同章）；</li>
     *   <li>原创天体中圈 500/800 ly（森勒尔系、灼焰/毒蚀/蜜渊）→ {@code interstellar}
     *       比邻星后段，需星际驱动器；</li>
     *   <li>原创天体外圈万光年（萨莱娅、奥森利斯）→ {@code far_roads}（远方之路），
     *       需星际驱动器。</li>
     * </ul>
     * 用 {@code Guide.Chapter.valueOf(id)} 按名称解析：只触发 Chapter 内部类初始化，
     * 不会提前触发 Guide 的节点构建（unbound 设计上让 addon 先于 Guide 加载，
     * pending 节点在 Guide 静态初始化末尾 ready() 时统一合入）。
     */
    private static Guide.Chapter chapterFor(PlanetData planet) {
        return switch (planet.id().getPath()) {
            case "ceres", "titan", "saturn" -> Guide.Chapter.valueOf("space");
            case "saleia", "orsonlis" -> Guide.Chapter.valueOf("far_roads");
            default -> Guide.Chapter.valueOf("interstellar");
        };
    }

    /**
     * 原创天体解锁门：非太阳系天体（500~10000 ly，寒涡/灼焰/毒蚀/蜜渊/萨莱娅/
     * 奥森利斯/森勒尔）须先在比邻星（霜原星）造出星际驱动器（任一等级）才点亮。
     */
    private static boolean gatedByStarDrive(PlanetData planet) {
        return planet.systemDistanceLy() > 0L;
    }

    /** 星际驱动器解锁目标（懒加载缓存）。 */
    private static Goal STAR_DRIVE_GOAL;

    /**
     * 解锁目标：玩家拿到任一等级的星际驱动器（{@code unbound:ship_module_star_drive_1~3}）。
     * unbound 的 ProgressManager.checkGoals 每秒评估未点亮节点的 goal，
     * 物品进背包即授予进度键并永久点亮（之后移除物品也不熄灭）。
     * 物品按注册表路径前缀动态解析，避免硬编码 id 与 unbound 改名脱节。
     */
    private static Goal starDriveGoal() {
        if (STAR_DRIVE_GOAL == null) {
            STAR_DRIVE_GOAL = Goal.holdingAny(() -> {
                List<Item> items = new ArrayList<>(3);
                BuiltInRegistries.ITEM.forEach(item -> {
                    ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
                    if ("unbound".equals(id.getNamespace())
                            && id.getPath().startsWith("ship_module_star_drive")) {
                        items.add(item);
                    }
                });
                return items;
            });
        }
        return STAR_DRIVE_GOAL;
    }

    /** 观测天体在天球上的横向分布（0~1 区间的角度份额，避免重叠）。 */
    private static float skyX(int index) {
        return (float) ((index % 6) * 0.14F - 0.35F);
    }

    /** 观测天体在天球上的纵向分布。 */
    private static float skyY(int index) {
        return (float) ((index / 6) * 0.12F - 0.10F);
    }

    /** 母行星是否已注册 destination（本方法在注册循环内以 path 近似判断）。 */
    private boolean registeredDestination(String parentPath) {
        for (PlanetData planet : PlanetRegistry.planets()) {
            if (planet.id().getPath().equals(parentPath) && planet.isVisitable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 星图轨道半径（demo37.1）：按母恒星系光年距离对数缩放（起点内圈、500/800 ly 中圈、
     * 万光年外圈）；卫星在母行星轨道外移 0.25 避免重叠。无光年记录时回落 km 对数。
     */
    private static float orbitOf(PlanetData planet) {
        long ly = planet.systemDistanceLy();
        if (ly > 0L) {
            float base = (float) Math.max(1.0, Math.log10(Math.max(ly, 1.0)));
            return planet.isMoon() ? base + 0.25F : base;
        }
        return (float) Math.max(1.0, Math.log10(Math.max(planet.distanceKm(), 1.0)));
    }

    /**
     * 燃料需求档（demo37.1）：按恒星系光年距离定档——太阳系/比邻星系（0 ly）近程 6、
     * 500/800 ly 中程 8、万光年（10000 ly）深空 12（对应「超空间跃迁核心」解锁）。
     */
    private static int fuelOf(PlanetData planet) {
        long ly = planet.systemDistanceLy();
        if (ly > 0L) return ly <= 1_000L ? 8 : 12;
        return planet.distanceKm() <= 1_000_000L ? 6 : 8;
    }
}

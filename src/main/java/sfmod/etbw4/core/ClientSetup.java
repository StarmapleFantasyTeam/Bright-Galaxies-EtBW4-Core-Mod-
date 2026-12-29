package sfmod.etbw4.core;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.minecraft.client.renderer.entity.PhantomRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import sfmod.etbw4.core.client.render.Etbw4SkyEffects;
import sfmod.etbw4.core.client.render.Etbw4SkyProfile;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.registry.ModEntities;
import sfmod.etbw4.core.registry.ModMenuTypes;

/** 客户端注册（Screen / 维度天空效果）。 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class ClientSetup {

    private static final Logger LOGGER = LogUtils.getLogger();

    private ClientSetup() {
    }

    @SubscribeEvent
    public static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.ENERGY_STORAGE.get(), sfmod.etbw4.core.client.screen.EnergyStorageScreen::new);
        // 14083：星体唱片机容器式界面（原文本列表升级）
        event.register(ModMenuTypes.STAR_JUKEBOX.get(),
                sfmod.etbw4.core.client.jukebox.StarJukeboxContainerScreen::new);
    }

    /** 荧光水流体按半透明层渲染 + 荧光鱼模型层注册。 */
    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(sfmod.etbw4.core.client.render.Etbw4ModelLayers.GLOW_FISH,
                net.minecraft.client.model.CodModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onClientSetup(net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {
        // 1.21.1 仍可用（已标弃用）：自定义流体必须显式挂半透明渲染层
        net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(
                sfmod.etbw4.core.registry.ModFluids.GLOW_WATER.get(),
                net.minecraft.client.renderer.RenderType.translucent());
        net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(
                sfmod.etbw4.core.registry.ModFluids.GLOW_WATER_FLOWING.get(),
                net.minecraft.client.renderer.RenderType.translucent());
        // 各星球天空天体（14087 定案）：一次性注入萨莱娅 / 毒蚀星 / 蜜渊星 / 寒涡星，
        // 有 Sky 条目即隐藏原版日月——解决「萨莱娅天空仍有太阳月亮」。
        // 寒涡星含带环母行星森勒尔（环随天体移动，正确遮挡）。
        event.enqueueWork(sfmod.etbw4.core.client.render.Etbw4PlanetSkies::inject);
        // 灼焰星天空（14085）：proletes 恒星 13.618°（基准 1.0x）+ 无月亮
        event.enqueueWork(sfmod.etbw4.core.client.render.KausiaSky::inject);
    }

    /**
     * 注册全部维度的自定义天空（V7.3 双轨）。
     *
     * <p>默认（{@code legacy_sky_profiles=false}）不注册任何自研 profile——天空渲染交给
     * unbound 环境系统（{@code environment/dimension/*.json} 的 visual 属性 + timeline 轨道
     * 驱动天空色/雾/太阳角/星空亮度）；本开关开启时才恢复自研 Etbw4SkyProfile。</p>
     *
     * <p>key 必须与 {@code dimension_type/*.json} 的 {@code "effects"} 字段一致
     * （即 {@code etbw4:<id>}）。effects id 未注册时 MC 回落 overworld 特效，
     * unbound 环境属性随后覆盖天空——两条轨道由此无缝共存。</p>
     */
    @SubscribeEvent
    public static void onRegisterDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
        if (!Etbw4ClientConfig.legacySkyProfiles()) {
            LOGGER.info("[EtBW4] Sky rendering delegated to Unbound environment system (legacy_sky_profiles=false)");
            return;
        }
        Etbw4SkyProfile.bootstrap();
        for (Etbw4SkyProfile profile : Etbw4SkyProfile.all()) {
            event.register(profile.effectsId(), new Etbw4SkyEffects(profile.effectsId(), profile));
        }
    }

    /**
     * BOSS 渲染器：占位复用原版僵尸 / 幻翼模型。
     * （实体 is-a 被复用类型，渲染器内部调用安全；专属模型待模型阶段替换。）
     */
    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GLOW_FISH.get(), sfmod.etbw4.core.client.render.GlowFishRenderer::new);
        event.registerEntityRenderer(ModEntities.FLAME_KNIGHT.get(), context ->
                (net.minecraft.client.renderer.entity.EntityRenderer<sfmod.etbw4.core.entity.FlameKnightEntity>)
                        (net.minecraft.client.renderer.entity.EntityRenderer<?>) new ZombieRenderer(context));
        event.registerEntityRenderer(ModEntities.CORRUPTION_DRAGON.get(), context ->
                (net.minecraft.client.renderer.entity.EntityRenderer<sfmod.etbw4.core.entity.CorruptionDragonEntity>)
                        (net.minecraft.client.renderer.entity.EntityRenderer<?>) new PhantomRenderer(context));
        event.registerEntityRenderer(ModEntities.ASTEROID_SKULL.get(), context ->
                (net.minecraft.client.renderer.entity.EntityRenderer<sfmod.etbw4.core.entity.AsteroidSkullEntity>)
                        (net.minecraft.client.renderer.entity.EntityRenderer<?>) new ZombieRenderer(context));
        // 帕娅（同伴 NPC）：框架期占位复用人形模型，专属角色模型/贴图待模型阶段替换
        event.registerEntityRenderer(ModEntities.PAYA.get(), context ->
                (net.minecraft.client.renderer.entity.EntityRenderer<sfmod.etbw4.core.companion.PayaCompanionEntity>)
                        (net.minecraft.client.renderer.entity.EntityRenderer<?>) new ZombieRenderer(context));
        // 银木蝶（14097）：geckolib 占位模型（shadow_troll 几何体），正式蝶形模型后续替换
        event.registerEntityRenderer(ModEntities.SILVER_MOTH.get(),
                sfmod.etbw4.core.client.render.SilverMothRenderer::new);
        // 炽灵：继承原版烈焰人骨架，复用 BlazeRenderer（专属模型/贴图后续替换）
        event.registerEntityRenderer(ModEntities.BLAZE_SPIRIT.get(), context ->
                (net.minecraft.client.renderer.entity.EntityRenderer<sfmod.etbw4.core.entity.BlazeSpiritEntity>)
                        (net.minecraft.client.renderer.entity.EntityRenderer<?>) new net.minecraft.client.renderer.entity.BlazeRenderer(context));
    }
}

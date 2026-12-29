package sfmod.etbw4.core;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sfmod.etbw4.core.network.Etbw4Network;
import sfmod.etbw4.core.registry.ModBlockEntities;
import sfmod.etbw4.core.registry.ModBlocks;
import sfmod.etbw4.core.registry.ModCreativeTabs;
import sfmod.etbw4.core.registry.ModEntities;
import sfmod.etbw4.core.registry.ModFeatures;
import sfmod.etbw4.core.registry.ModItems;
import sfmod.etbw4.core.registry.ModMenuTypes;

/**
 * EtBW4 Bright Galaxies（Stellar Voyage 整合包主模组）主类。
 * Minecraft 1.21.1 NeoForge + Create:Aeronautics（飞船物理单位） + Stellaris（星球数据源）。
 */
@Mod(Etbw4Core.MODID)
public final class Etbw4CoreMod {

    public static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    public Etbw4CoreMod(IEventBus modEventBus, net.neoforged.fml.ModContainer modContainer) {
        // 整合包版本名绑定：mods.toml [modproperties.etbw4_core].etbw4_versionName
        // → Etbw4Version（终端左下角展示；etbw4_version.txt 可再覆盖）
        Object versionName = modContainer.getModInfo().getModProperties().get(Etbw4Version.PROPERTY_KEY);
        if (versionName != null) {
            Etbw4Version.bind(versionName.toString());
        }

        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.SERVER,
                sfmod.etbw4.core.config.Etbw4Config.SPEC);
        // 客户端视觉配置（demo19.1）：全息弹窗 + 星球着色器开关（/etbw4 指令读写）
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.CLIENT,
                sfmod.etbw4.core.config.Etbw4ClientConfig.SPEC);

        // 流体（荧光水）必须先于方块注册：方块注册时按 ID 引用流体
        sfmod.etbw4.core.registry.ModFluids.FLUID_TYPES.register(modEventBus);
        sfmod.etbw4.core.registry.ModFluids.FLUIDS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModMenuTypes.MENU_TYPES.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        sfmod.etbw4.core.registry.ModLootConditions.LOOT_CONDITIONS.register(modEventBus);
        sfmod.etbw4.core.registry.ModSounds.SOUND_EVENTS.register(modEventBus);
        // jukebox_song 是 1.21.1 数据包注册表：DeferredRegister 代码注册对它不生效
        // （真机实证：无曲目 tooltip / 无播放字幕 / 无声），改由
        // data/etbw4_core/jukebox_song/star_voyage.json 提供，此行移除以杜绝重复注册。
        modEventBus.addListener(Etbw4Network::onRegisterPayloads);
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerAttributes);
        modEventBus.addListener(this::registerSpawnPlacements);

        // 星际通信系统（demo37.2 起归属核心模组）：模块安装 + 邀请生命周期
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS
                .addListener(sfmod.etbw4.core.comm.CommModuleHandler::onInteract);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS
                .addListener(sfmod.etbw4.core.comm.CommInviteManager::onServerTick);
    }

    /** BOSS 属性注册（V4.0 数值：烈焰骑士 1760 / 腐化飞龙 2060 / 小行星骷髅 830）。 */
    private void registerAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(ModEntities.FLAME_KNIGHT.get(), sfmod.etbw4.core.entity.FlameKnightEntity.createAttributes().build());
        event.put(ModEntities.CORRUPTION_DRAGON.get(), sfmod.etbw4.core.entity.CorruptionDragonEntity.createAttributes().build());
        event.put(ModEntities.ASTEROID_SKULL.get(), sfmod.etbw4.core.entity.AsteroidSkullEntity.createAttributes().build());
        event.put(ModEntities.GLOW_FISH.get(), net.minecraft.world.entity.animal.AbstractFish.createAttributes().build());
        event.put(ModEntities.PAYA.get(), sfmod.etbw4.core.companion.PayaCompanionEntity.createAttributes().build());
        event.put(ModEntities.SILVER_MOTH.get(), sfmod.etbw4.core.entity.SilverMothEntity.createAttributes().build());
        event.put(ModEntities.BLAZE_SPIRIT.get(), sfmod.etbw4.core.entity.BlazeSpiritEntity.createAttributes().build());
    }

    /** 荧光鱼水中生成规则（萤火花海荧光湖，WATER_AMBIENT 刷怪池见 saleia_firefly.json）。 */
    private void registerSpawnPlacements(net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.GLOW_FISH.get(),
                net.minecraft.world.entity.SpawnPlacementTypes.IN_WATER,
                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, reason, pos, random) ->
                        net.minecraft.world.entity.animal.WaterAnimal.checkSurfaceWaterAnimalSpawnRules(
                                type, level, reason, pos, random),
                net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("[EtBW4 Bright Galaxies] build {} loaded (modpack Stellar Voyage {})",
                Etbw4Core.BUILD, Etbw4Version.get());
    }
}

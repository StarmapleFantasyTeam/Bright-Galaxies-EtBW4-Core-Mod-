package sfmod.etbw4.core;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import sfmod.etbw4.core.planet.env.PlanetEnvHandler;

/** 服务端事件：星球环境框架驱动（demo37.0 Unbound 重制版，跃迁链路已移除）。 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class ServerEvents {

    private ServerEvents() {
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            PlanetEnvHandler.serverTick(serverLevel);
        }
    }

    /** 星体唱片机（14081）：服务端每 tick 推进播放会话（曲末切歌 / 单曲循环）。 */
    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        sfmod.etbw4.core.jukebox.JukeboxServerManager.serverTick(event.getServer());
        // 萨莱娅生态调度（14097）：银木蝶错峰生成 + 琉璃蘑菇临时荧光水源 5 秒干涸
        Iterable<net.minecraft.server.level.ServerLevel> levels = event.getServer().getAllLevels();
        sfmod.etbw4.core.entity.SilverMothScheduler.serverTick(levels);
        sfmod.etbw4.core.block.TempGlowWaterScheduler.serverTick(levels);
    }

    /**
     * 荧光水瓶取水（V2.5 §4.2）：玻璃瓶右键荧光水源 → 消耗源方块，给予荧光水瓶。
     * 与桶采集共用"消耗源"口径（荧光水不可再生）。
     */
    @SubscribeEvent
    public static void onBottleFill(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) return;
        net.minecraft.world.entity.player.Player player = event.getEntity();
        net.minecraft.world.item.ItemStack held = event.getItemStack();
        if (!held.is(net.minecraft.world.item.Items.GLASS_BOTTLE)) return;
        net.minecraft.core.BlockPos pos = event.getHitVec().getBlockPos();
        net.minecraft.world.level.Level level = event.getLevel();
        net.minecraft.world.level.material.FluidState fs = level.getFluidState(pos);
        if (!fs.getType().isSame(sfmod.etbw4.core.registry.ModFluids.GLOW_WATER.get())) return;
        if (!fs.isSource()) return;

        // 消耗源方块 + 给瓶 + 空瓶消耗 1（非创造）
        level.setBlock(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
        if (!player.isCreative()) held.shrink(1);
        net.minecraft.world.item.ItemStack bottle =
                new net.minecraft.world.item.ItemStack(sfmod.etbw4.core.registry.ModItems.GLOW_WATER_BOTTLE.get());
        if (held.isEmpty()) {
            player.setItemInHand(event.getHand(), bottle);
        } else if (!player.getInventory().add(bottle)) {
            player.drop(bottle, false);
        }
        event.setCanceled(true);
    }

    /** 星体唱片机（14081）：玩家退出时清理会话监听，避免向离线玩家发包。 */
    @SubscribeEvent
    public static void onPlayerLogout(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
            sfmod.etbw4.core.jukebox.JukeboxServerManager.onPlayerLogout(player);
        }
    }

    /** 玩家登录：全量同步 SC 余额（物品栏右上角货币 HUD 的初始值；之后余额变动即时推送）。 */
    @SubscribeEvent
    public static void onPlayerLoggedIn(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
            long balance = sfmod.etbw4.core.economy.StardustCredits
                    .get(player.serverLevel()).get(player.getUUID());
            sfmod.etbw4.core.network.Etbw4Network.sendStellarCoin(player, balance);
        }
    }

    /**
     * 星球 BOSS 图志点亮（14100）：击败烈焰骑士 / 腐化飞龙 / 小行星骷髅后，
     * 给击杀者及附近参战玩家授予 Unbound 生命图志进度键——
     * {@code fauna/<id>}（卡片从「?」变可见）+ {@code boss/<id>} / {@code elite/<id>}
     * （主宰/守卫击败标记，见 {@code Atlas.defeated}）。三个 BOSS 的图志条目
     * 由 {@code Etbw4UnboundAddon.registerBossSpecies()} 注册，group 提升见
     * {@code AtlasBossGroupMixin}。
     */
    @SubscribeEvent
    public static void onBossDefeated(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        net.minecraft.world.entity.LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        String atlasId;
        String defeatKey;
        if (victim instanceof sfmod.etbw4.core.entity.FlameKnightEntity) {
            atlasId = "etbw4_core:flame_knight";
            defeatKey = "boss/" + atlasId;              // master
        } else if (victim instanceof sfmod.etbw4.core.entity.CorruptionDragonEntity) {
            atlasId = "etbw4_core:corruption_dragon";
            defeatKey = "elite/" + atlasId;             // guardian
        } else if (victim instanceof sfmod.etbw4.core.entity.AsteroidSkullEntity) {
            atlasId = "etbw4_core:asteroid_skull";
            defeatKey = "boss/" + atlasId;              // master
        } else {
            return;
        }

        // 击杀者 + 附近参战玩家（BOSS 支持多人围攻，radius 48）
        java.util.Set<net.minecraft.server.level.ServerPlayer> rewarded = new java.util.HashSet<>();
        if (event.getSource().getEntity() instanceof net.minecraft.server.level.ServerPlayer killer) {
            rewarded.add(killer);
        }
        net.minecraft.world.phys.AABB arena = victim.getBoundingBox().inflate(48.0d);
        for (net.minecraft.server.level.ServerPlayer p
                : victim.level().getEntitiesOfClass(net.minecraft.server.level.ServerPlayer.class, arena)) {
            rewarded.add(p);
        }
        for (net.minecraft.server.level.ServerPlayer player : rewarded) {
            me.moltea.unbound.progress.ProgressManager.grant(player, "fauna/" + atlasId);
            me.moltea.unbound.progress.ProgressManager.grant(player, defeatKey);
        }
    }

    /**
     * 荧光水泡入效果（V7.0 §六.3-4）：眼睛浸在荧光水中时，
     * 每 2s 刷夜视 15s + 生命恢复II 4s（短暂buff，离水后自然消退）。
     */
    @SubscribeEvent
    public static void onEntityTick(net.neoforged.neoforge.event.tick.EntityTickEvent.Pre event) {
        net.minecraft.world.entity.Entity entity = event.getEntity();
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity living)
                || living.level().isClientSide() || living.tickCount % 40 != 0) {
            return;
        }
        if (living.getEyeInFluidType() == sfmod.etbw4.core.registry.ModFluids.GLOW_WATER_TYPE.get()) {
            living.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.NIGHT_VISION, 300, 0, true, false, false));
            living.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.REGENERATION, 80, 1, true, false, false));
        }
    }
}

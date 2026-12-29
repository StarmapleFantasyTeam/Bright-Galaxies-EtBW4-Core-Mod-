package sfmod.etbw4.core.comm;

import me.moltea.unbound.entity.RocketEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 星际通信模块安装与检测（demo37.2 起归属<b>核心模组</b>）。
 *
 * <p>安装：手持「星际通信模块」（etbw4_core:interstellar_comm_module）右键
 * Unbound 飞船实体（{@link RocketEntity}）——实体 persistentData 打上标记并消耗物品。
 * 任意飞船均可安装，每艘一份，重复安装会被拒绝。</p>
 *
 * <p>检测：玩家乘坐的载具即飞船实体且带标记 → 通信就绪。
 * 所有 unbound 引用都被 try-catch 保护（unbound 不在场时优雅降级）。</p>
 *
 * <p>兼容：旧版 minigame 安装的飞船标记（{@code etbw4_minigame_comm_module}）
 * 继续识别，无需重新安装。</p>
 */
public final class CommModuleHandler {
    private CommModuleHandler() {}

    private static final org.apache.logging.log4j.Logger LOGGER =
            org.apache.logging.log4j.LogManager.getLogger(Etbw4Core.MODID);

    /**
     * 是否要求「乘坐已安装通信模块的飞船」才能打开终端。
     *
     * <p>当前为 {@code false}：Unbound 0.15.x 的飞船装配槽位只接受其内置的
     * {@code RocketModule}/{@code ShipCatalog.Module} 枚举物品，第三方物品（含本模组
     * 的星际通信模块）无法装进槽位，模块玩法暂不可用。故临时放开门槛，按 G 无条件
     * 打开终端以便调试。待 Unbound 后续版本开放自定义模块注册后，把本值改回 {@code true}
     * 即恢复「手持模块右键飞船安装 → 乘坐后按 G」的原设计。</p>
     */
    public static final boolean REQUIRE_INSTALLED_SHIP = false;

    /** 飞船实体 persistentData 里「已安装通信模块」的标记键（核心模组版）。 */
    public static final String NBT_COMM = "etbw4_core_comm_module";
    /** 旧版（minigame 时期）标记键，仅读取兼容。 */
    public static final String NBT_COMM_LEGACY = "etbw4_minigame_comm_module";
    /** 进阶型通信模块标记（§84）：独立等级，覆盖安装（同船装哪个等级就是哪个等级）。 */
    public static final String NBT_COMM_ADVANCED = "etbw4_core_comm_advanced";

    /** 右键飞船实体安装模块（手持星际通信模块/进阶型通信模块时）。 */
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) return;
        Entity target = event.getTarget();
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        ItemStack held = event.getItemStack();
        boolean advanced = !held.isEmpty() && held.getItem() == ModItems.ADVANCED_COMM_MODULE.get();
        boolean basic = !held.isEmpty() && held.getItem() == ModItems.INTERSTELLAR_COMM_MODULE.get();
        if (!advanced && !basic) return;

        boolean ok = false;
        try {
            if (target instanceof RocketEntity rocket) {
                if (installed(rocket)) {
                    if (advanced && !rocket.getPersistentData().getBoolean(NBT_COMM_ADVANCED)) {
                        // 进阶覆盖安装：两套独立物品，装哪个等级就是哪个等级（§84 用户定案）
                        rocket.getPersistentData().remove(NBT_COMM);
                        rocket.getPersistentData().remove(NBT_COMM_LEGACY);
                        rocket.getPersistentData().putBoolean(NBT_COMM_ADVANCED, true);
                        if (!player.getAbilities().instabuild) held.shrink(1);
                        ok = true;
                        player.sendSystemMessage(Component.literal(
                                "§b[星际通信] §f进阶型通信模块已覆盖安装（含远程交易橱窗）。"));
                    } else {
                        player.sendSystemMessage(Component.literal(
                                "§e这艘飞船已装有星际通信模块，无需重复安装。"));
                    }
                } else {
                    rocket.getPersistentData().putBoolean(
                            advanced ? NBT_COMM_ADVANCED : NBT_COMM, true);
                    if (!player.getAbilities().instabuild) held.shrink(1);
                    ok = true;
                }
                event.setCancellationResult(net.minecraft.world.InteractionResult.SUCCESS);
                event.setCanceled(true);
            }
        } catch (Throwable ignored) {
            // unbound 不在场：模块物品仍在，可留作收藏
        }
        if (ok && !advanced) {
            player.sendSystemMessage(Component.literal(
                    "§a[星际通信] §f模块已安装到本艘飞船。§7乘坐它时按 §eG§7（可在按键设置里改）"
                            + "打开星际通信终端。"));
            player.level().playSound(null, player.blockPosition(),
                    SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.PLAYERS, 0.8F, 1.4F);
            LOGGER.info("[EtBW4] {} 给飞船 {} 安装了星际通信模块",
                    player.getName().getString(), target.getUUID());
        }
    }

    /** 该飞船是否已安装（新键或旧键任一命中）。 */
    private static boolean installed(RocketEntity rocket) {
        return rocket.getPersistentData().getBoolean(NBT_COMM)
                || rocket.getPersistentData().getBoolean(NBT_COMM_LEGACY)
                || rocket.getPersistentData().getBoolean(NBT_COMM_ADVANCED);
    }

    /** 该飞船是否为进阶等级（凭证橱窗/兑换/远程交易入口）。 */
    private static boolean advancedInstalled(RocketEntity rocket) {
        try {
            return rocket.getPersistentData().getBoolean(NBT_COMM_ADVANCED);
        } catch (Throwable t) {
            return false;
        }
    }

    /** 玩家乘坐的飞船是否为进阶等级（异常/未坐船 false）。 */
    public static boolean ridingAdvancedShip(ServerPlayer player) {
        try {
            return player.getVehicle() instanceof RocketEntity rocket && advancedInstalled(rocket);
        } catch (Throwable t) {
            return false;
        }
    }

    /**
     * 玩家是否满足终端打开条件。
     * 开关关闭（当前调试态）时无条件返回 true；开启时则要求正乘坐已装模块的火箭。
     */
    public static boolean ridingInstalledShip(ServerPlayer player) {
        if (!REQUIRE_INSTALLED_SHIP) return true;
        try {
            Entity vehicle = player.getVehicle();
            return vehicle instanceof RocketEntity rocket && installed(rocket);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** 玩家乘坐飞船的模型名（Unbound tier id），异常时回落通用名。 */
    public static String shipLabel(ServerPlayer player) {
        try {
            if (player.getVehicle() instanceof RocketEntity rocket) {
                return rocket.tier().id();
            }
        } catch (Throwable ignored) {}
        return "starship";
    }
}

package sfmod.etbw4.core.companion;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 帕娅同伴事件接线（框架版）：
 * <ul>
 *   <li>右键实体：非信任玩家的玩家也能听到初见问候（{@link PayaCompanionEntity#mobInteract}
 *       只覆盖玩家与实体直接交互；这里补充潜在的多实体分支入口）；</li>
 *   <li>跃迁引擎兜底识别：{@code ItemCraftedEvent} 中合成 id 含 {@code jump_engine} /
 *       {@code warp_engine} 的物品 → 触发告别（正式物品实装后可改为精确 id 或配方 tag 判定）；</li>
 *   <li>任务完成入口：{@link CompanionManager#bond(ServerPlayer)}（后续任务系统调用）。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class CompanionEvents {

    private CompanionEvents() {
    }

    /** 跃迁引擎 id 兜底关键词（框架期；正式物品实装后收敛为精确判定）。 */
    private static final String[] WARP_ENGINE_HINTS = {"jump_engine", "warp_engine"};

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        String id = null;
        try {
            id = event.getCrafting().getItem().toString();
            var rl = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(event.getCrafting().getItem());
            id = rl.toString();
        } catch (Throwable ignored) {
        }
        if (id == null) return;
        String lower = id.toLowerCase(java.util.Locale.ROOT);
        for (String hint : WARP_ENGINE_HINTS) {
            if (lower.contains(hint)) {
                CompanionManager.onWarpEngineCrafted(player);
                return;
            }
        }
    }

    /** 潜在扩展入口：跨维度跟随拦截（区间外维度拒绝跟随）框架占位。 */
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) return;
        Entity target = event.getTarget();
        if (!(target instanceof PayaCompanionEntity paya)) return;
        // mobInteract 已处理主线交互；此处仅用于框架期日志观测与后续扩展挂点
        if (paya.phaseAllowedHere()) return;
        event.getEntity().sendSystemMessage(
                Component.translatable("companion.etbw4_core.paya.refuse_outside"));
    }
}

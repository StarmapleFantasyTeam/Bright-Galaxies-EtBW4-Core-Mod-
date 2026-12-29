package sfmod.etbw4.core.trade;

import me.moltea.unbound.api.natives.Natives;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.registry.ModItems;

/**
 * 凭证右键绑定兜底（§84）：手持<b>空白凭证</b>右键原住民 → 写入该 NPC 的
 * (民族, 职业)。与「买即绑定」双路径等效（用户定案：买到即绑定，这里兜
 * 时序漏网与手工绑定场景）。已绑定凭证右键无效果（不可改绑）。
 *
 * <p>unbound 不在场 / 目标非原住民时静默放行，绝不干扰普通交互。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class TradeCredentialEvents {

    private TradeCredentialEvents() {}

    @SubscribeEvent
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        try {
            if (event.getLevel().isClientSide()) return;
            ItemStack held = event.getItemStack();
            if (held.isEmpty() || held.getItem() != ModItems.TRADE_CREDENTIAL.get()) return;
            if (TradeCredentials.bound(held)) return;   // 已绑定：不可改绑

            var target = event.getTarget();
            if (!Natives.isNative(target)) return;
            String people = Natives.people(target);
            String job = Natives.job(target);
            if (people == null || job == null) return;

            if (!TradeCredentials.bind(held, people, job)) return;
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
            if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
                player.sendSystemMessage(Component.translatable(
                        "etbw4.trade.credential.bound_msg",
                        TradeCredentials.peopleName(people), TradeCredentials.jobName(people, job)));
                player.level().playSound(null, player.blockPosition(),
                        SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.6F, 1.3F);
            }
        } catch (Throwable ignored) {
            // unbound 不在场 / 任何异常：按普通交互放行
        }
    }
}

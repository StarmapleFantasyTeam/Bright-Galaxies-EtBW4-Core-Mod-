package sfmod.etbw4.core.compat;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;

/**
 * Curios 兼容层（1.21 API）：检测玩家 Curios 槽位是否装备了指定物品。
 */
public final class CuriosCompat {

    private CuriosCompat() {
    }

    public static boolean hasCurio(Player player, ResourceLocation itemId) {
        return CuriosApi.getCuriosInventory(player)
                .map(handler -> {
                    var inv = handler.getEquippedCurios();
                    for (int i = 0; i < inv.getSlots(); i++) {
                        var stack = inv.getStackInSlot(i);
                        if (!stack.isEmpty()
                                && net.minecraft.core.registries.BuiltInRegistries.ITEM
                                .getKey(stack.getItem()).equals(itemId)) {
                            return true;
                        }
                    }
                    return false;
                })
                .orElse(false);
    }
}

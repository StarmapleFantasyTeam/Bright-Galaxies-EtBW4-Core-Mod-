package sfmod.etbw4.core.client.render;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 毒蚀星（Melabyss）视野锁（demo35，用户设定 §14.9）：
 * <ul>
 *   <li>视距始终锁在 <b>5 区块</b>（用户设定 5-8 区块以内）——外部更远位置的环境
 *       被毒气迷雾遮挡无法看清，直接收窄渲染距离即可同时获得遮蔽感与性能；</li>
 *   <li>进入维度时记录玩家原渲染距离，离开时恢复（含退出到主菜单）；
 *       与 melabyss 毒气着色（{@link PlanetShaderHandler}）叠加成完整遮蔽效果。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class PlanetRenderDistanceHandler {

    /** 毒蚀星锁定的渲染距离（区块）。 */
    public static final int MELABYSS_RENDER_DISTANCE = 5;

    private static Integer savedRenderDistance = null;

    private PlanetRenderDistanceHandler() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        boolean inMelabyss = mc.level != null
                && "melabyss".equals(mc.level.dimension().location().getPath());
        int current = mc.options.renderDistance().get();

        if (inMelabyss) {
            if (savedRenderDistance == null) {
                // 进入毒蚀星：记录原值并锁距（重复触发时保持 5，不被玩家调档拉回）
                savedRenderDistance = current;
            }
            if (current != MELABYSS_RENDER_DISTANCE) {
                mc.options.renderDistance().set(MELABYSS_RENDER_DISTANCE);
            }
        } else if (savedRenderDistance != null) {
            // 离开毒蚀星（含 level==null 卸载）：恢复原渲染距离
            mc.options.renderDistance().set(savedRenderDistance);
            savedRenderDistance = null;
        }
    }
}

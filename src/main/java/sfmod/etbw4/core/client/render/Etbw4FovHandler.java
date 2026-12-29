package sfmod.etbw4.core.client.render;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.planet.env.PlanetEnvs;

/**
 * 寒涡星视野收缩处理器（demo11 新增设定）。
 *
 * <p><b>设定来源</b>（用户 demo11 指令）：寒涡星大气压为地球的 18 倍，
 * 「视野要强制缩小 12%」；冰雹期间「也会再缩小 20% 的视野」。
 * 视野缩小思路参考暗影迷雾（shadow_fog）的「浓浊大气压制视野」表现，
 * 这里以真正的 FOV 缩放实现（比贴图暗角更精确、可按数值验收）。</p>
 *
 * <ul>
 *   <li>基础收缩：寒涡星恒定 ×0.88（-12%），晴天即生效；</li>
 *   <li>冰雹附加：再 -20%，与基础收缩<b>加法叠加</b>，
 *       满雹时合计 ×0.68（-32%）；</li>
 *   <li>过渡：冰雹以维度原生雨为载体，按 {@code getRainLevel(partialTick)}
 *       连续插值，天气起止平滑无跳变；</li>
 *   <li>暂不做装备免疫（用户明确「暂未设计好装备这个先不做免疫机制」）。</li>
 * </ul>
 *
 * <p>钩子为 {@link ViewportEvent.ComputeFov}（NeoForge 21.1.249 实际类名；
 * 旧 Forge 的 {@code ComputeFovModifierEvent} 已不存在）。该事件同时服务
 * 世界相机与手持渲染（两者都经 {@code GameRenderer#getFov}），
 * 因此缩放对整体视野一致生效，无世界/手部不同步问题。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class Etbw4FovHandler {

    /** 寒涡星基础视野收缩系数：-12%。 */
    private static final double CRYORA_FOV_SCALE = 0.88;
    /** 冰雹期间附加视野收缩：再 -20%（与基础收缩加法叠加）。 */
    private static final double CRYORA_HAIL_EXTRA = 0.20;

    private Etbw4FovHandler() {
    }

    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }
        // 仅寒涡星生效（其余星球/维度视野不受影响）
        if (PlanetEnvs.byDimension(mc.level.dimension()) != PlanetEnvs.CRYORA) {
            return;
        }

        // 冰雹 = 维度原生雨；getRainLevel 已按 partialTick 插值（0=晴 → 1=满雹）
        float rain = mc.level.getRainLevel((float) event.getPartialTick());
        double scale = CRYORA_FOV_SCALE - CRYORA_HAIL_EXTRA * rain;

        event.setFOV(event.getFOV() * scale);
    }
}

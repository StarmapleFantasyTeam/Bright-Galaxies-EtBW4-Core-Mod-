package sfmod.etbw4.core.client.jukebox;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.network.JukeboxOpenPayload;

/**
 * 星体唱片机飞船面板快捷键（14081）：默认 <b>Ctrl+Y</b>（键位表里登记 Y，判定需按住 Ctrl）。
 *
 * <p>仅在玩家乘坐飞船实体时生效——服务端会再次权威校验所乘飞船并聚合其甲板内唱片机。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class StarJukeboxKeybind {

    /** 键位本体：Y（组合 Ctrl 由 tick 判定），可在「选项 → 按键 → EtBW4」改。 */
    public static final KeyMapping SHIP_JUKEBOX_KEY = new KeyMapping(
            "key.etbw4.ship_jukebox", GLFW.GLFW_KEY_Y, "key.categories.etbw4");

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(SHIP_JUKEBOX_KEY);
        NeoForge.EVENT_BUS.addListener(StarJukeboxKeybind::onClientTick);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        while (SHIP_JUKEBOX_KEY.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.getConnection() == null) continue;
            boolean ctrl = com.mojang.blaze3d.platform.InputConstants.isKeyDown(
                    mc.getWindow().getWindow(), GLFW.GLFW_KEY_LEFT_CONTROL)
                    || com.mojang.blaze3d.platform.InputConstants.isKeyDown(
                    mc.getWindow().getWindow(), GLFW.GLFW_KEY_RIGHT_CONTROL);
            if (!ctrl) continue;
            PacketDistributor.sendToServer(new JukeboxOpenPayload(JukeboxOpenPayload.SHIP,
                    net.minecraft.core.BlockPos.ZERO));
        }
    }

    private StarJukeboxKeybind() {}
}

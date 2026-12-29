package sfmod.etbw4.core.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.lwjgl.glfw.GLFW;
import sfmod.etbw4.core.Etbw4Core;

/**
 * 星际通信终端快捷键（归属<b>核心模组</b>）：默认 <b>G 键</b>，可在
 * 「选项 → 按键设置 → EtBW4」里改。
 *
 * <p>玩法链路：按 G → 客户端发送 {@code /etbw4 comm} 原版命令包 →
 * 核心模组服务端（经 CommModuleHandler 开关校验）在聊天栏弹出通信终端；
 * 各功能区由扩展模组（etbw4-minigame）通过 CommSectionProvider 注入。</p>
 *
 * <p>当前调试态：{@code CommModuleHandler.REQUIRE_INSTALLED_SHIP = false}，
 * 不需要安装模块、不需要乘坐载具，按 G 即可无条件打开终端，方便测试。
 * 恢复模块玩法后：客户端仅在乘坐载具时发包，服务端再权威校验是否装了模块。</p>
 *
 * <p>实现说明：客户端只负责按键 → 命令转发，不注册跨 mod payload。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class CommKeybindHandler {

    /** 星际通信快捷键：默认 G。 */
    public static final KeyMapping COMM_KEY = new KeyMapping(
            "key.etbw4.comm", org.lwjgl.glfw.GLFW.GLFW_KEY_G, "key.categories.etbw4");

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(COMM_KEY);
        // ClientTickEvent 走游戏总线，这里手动挂接
        NeoForge.EVENT_BUS.addListener(CommKeybindHandler::onClientTick);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        while (COMM_KEY.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) continue;
            // 调试态（CommModuleHandler.REQUIRE_INSTALLED_SHIP=false）无条件发包，方便测试；
            // 恢复模块玩法后仍要求乘坐载具才发包（服务端再做权威校验）。
            if (sfmod.etbw4.core.comm.CommModuleHandler.REQUIRE_INSTALLED_SHIP
                    && mc.player.getVehicle() == null) continue;
            if (mc.getConnection() != null) {
                mc.getConnection().sendCommand("etbw4 comm");
            }
        }
    }

    private CommKeybindHandler() {}
}

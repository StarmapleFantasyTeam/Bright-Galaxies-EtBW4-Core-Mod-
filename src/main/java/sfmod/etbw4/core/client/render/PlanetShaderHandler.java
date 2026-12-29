package sfmod.etbw4.core.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;

/**
 * 星球自定义后处理着色器（demo19.1）：
 *
 * <p>玩家处于已实装着色器的星球维度时，加载该星球的 PostChain（调色 + 饱和度，
 * 原版 {@code PostChain} 管线，由 {@code accesstransformer.cfg} 开放的
 * {@code GameRenderer.postEffect} 字段直接驱动，1.21.1 已移除 {@code loadEffect}）。
 * 兼容性约定：</p>
 * <ul>
 *   <li><b>不抢占</b>：当前已存在任何后处理效果（原版爬行者/幻翼/潜影贝着色、
 *       其他模组效果）时本系统保持沉默——只在无效果激活时接管；</li>
 *   <li><b>仅走原版 PostChain/PostPass 管线</b>（core GLSL 150），不注册额外
 *       RenderSystem 状态，不与其他模组的着色注入冲突；</li>
 *   <li>全局开关 {@code shader_enabled} + 各星球独立开关（客户端配置），
 *       {@code /etbw4 shader <all|维度> true|false} 可切换（无需作弊）。</li>
 * </ul>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class PlanetShaderHandler {

    /** 已实装自定义着色器的星球（维度路径 → post 链 id）。 */
    private static final java.util.Map<String, ResourceLocation> CHAINS = java.util.Map.of(
            "cryora", rl("cryora"),
            "kausia", rl("kausia"),
            "brotia", rl("brotia"),
            "melabyss", rl("melabyss"),
            "saleia", rl("saleia"),
            "proxima_b", rl("proxima_b"),
            "orsonlis", rl("orsonlis"),
            "ceres", rl("ceres"),
            "titan", rl("titan"),
            "pluto", rl("pluto"));

    /** 当前由本系统激活的链（用于区分其他模组/原版效果，避免误关）。 */
    private static PostChain activeChain;
    private static int lastW = -1, lastH = -1;

    private PlanetShaderHandler() {
    }

    private static ResourceLocation rl(String name) {
        return ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "shaders/post/" + name);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gameRenderer == null) return;
        GameRenderer gr = mc.gameRenderer;

        String dimPath = mc.level == null ? null : mc.level.dimension().location().getPath();
        boolean want = dimPath != null
                && CHAINS.containsKey(dimPath)
                && Etbw4ClientConfig.shaderEnabled()
                && Etbw4ClientConfig.shaderFor(dimPath);

        PostChain current = gr.currentEffect();

        if (!want) {
            // 仅回收本系统激活的链——其他模组 / 原版实体着色一律不碰
            if (current != null && current == activeChain) {
                gr.shutdownEffect();
                activeChain = null;
            }
            return;
        }

        ResourceLocation desired = CHAINS.get(dimPath);
        if (current != null && current != activeChain) {
            return; // 其他效果在前台（原版实体着色 / 其他模组）：不抢占
        }

        try {
            if (activeChain == null) {
                PostChain chain = new PostChain(mc.getTextureManager(), mc.getResourceManager(),
                        mc.getMainRenderTarget(), desired);
                gr.postEffect = chain;
                activeChain = chain;
                lastW = lastH = -1;
            }
            int w = mc.getMainRenderTarget().width, h = mc.getMainRenderTarget().height;
            if (w != lastW || h != lastH) {
                activeChain.resize(w, h);
                lastW = w;
                lastH = h;
            }
        } catch (Exception e) {
            Etbw4CoreModLog.warn("星球着色器加载失败: {}", e.toString());
            if (gr.currentEffect() == activeChain && activeChain != null) {
                gr.shutdownEffect();
            }
            activeChain = null;
            // 加载失败时置全局关闭，避免每 tick 重试刷日志
            disableCurrentDim(dimPath);
        }
    }

    /** 着色器加载失败 → 自动关闭该星球的着色开关（写回客户端配置）。 */
    private static void disableCurrentDim(String dimPath) {
        try {
            switch (dimPath) {
                case "cryora" -> Etbw4ClientConfig.SHADER_CRYORA.set(false);
                case "kausia" -> Etbw4ClientConfig.SHADER_KAUSIA.set(false);
                case "brotia" -> Etbw4ClientConfig.SHADER_BROTIA.set(false);
                case "melabyss" -> Etbw4ClientConfig.SHADER_MELABYSS.set(false);
                case "saleia" -> Etbw4ClientConfig.SHADER_SALEIA.set(false);
                case "proxima_b" -> Etbw4ClientConfig.SHADER_PROXIMA_B.set(false);
                case "orsonlis" -> Etbw4ClientConfig.SHADER_ORSONLIS.set(false);
                default -> {
                }
            }
        } catch (Exception ignored) {
        }
    }

    private static final class Etbw4CoreModLog {
        static void warn(String msg, Object... args) {
            org.slf4j.LoggerFactory.getLogger(Etbw4Core.MODID).warn(msg, args);
        }
    }
}

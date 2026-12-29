package sfmod.etbw4.core.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.config.Etbw4ClientConfig;

import java.util.ArrayList;
import java.util.List;

/**
 * 准心全息高亮（§新增 · 内置，无需玉 Jade）：
 *
 * <p>瞄准方块 / 实体时，以本模组全息面板样式在屏幕上方居中显示其信息
 * （名称 + 来源模组 + 注册 id；实体额外显示生命值当前/最大 + 护甲值，并按生物分类着色）。
 * 内置兼容 Create（机械动力）/ Stellaris / EtBW4 Bright Galaxies（etbw4_core）/ 原版，无需任何前置。</p>
 *
 * <p>实体扫描模式（V7.2 §14.10）：准星指向实体时面板底色 / 边框光晕 / 扫描线按分类色
 * （敌对红 / 和平绿 / 中立棕，玩家可自定义）渲染，文字保持高对比；关闭
 * {@code entity_hologram_enable} 时实体回落蓝系旧面板，方块面板不受影响。</p>
 *
 * <p>动画分级由 {@link HoloAnimPolicy} 解析：
 * <ul>
 *   <li>{@code INSTANT}：瞬间显示 / 消失（移动端默认，零动画运算）；</li>
 *   <li>{@code FADE}：淡入淡出（渐变出现 / 渐隐）；</li>
 *   <li>{@code FULL}：淡入 + 缓慢脉冲 + 扫描光带（桌面端默认完整动画）。</li>
 * </ul>
 *
 * <p>过场 CG 期间与关闭开关时始终隐藏（与进度弹窗一致）。UI 始终为本模组全息面板，
 * 不与任何其他信息模组混用样式。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class HolographicHighlight {

    private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Etbw4Core.MODID, "holo_highlight");

    private static final int TOP = 66;          // 面板顶部 y（位于进度弹窗之下）
    private static float alpha = 0f;            // 当前整体不透明度（0..1）
    private static float scanPhase = 0f;        // 扫描光带相位（仅 FULL）

    private HolographicHighlight() {
    }

    @SubscribeEvent
    public static void onRegisterLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ID, HolographicHighlight::render);
    }

    // ------------------------------------------------------------------ 渲染

    private static void render(GuiGraphics g, DeltaTracker dt) {
        // demo36.2：扩展模组 etbw4_uistyle 在场时由扩展独家接管，避免重复高亮
        if (UiStyleHandoff.active()) { alpha = 0f; return; }
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            easeOut(0f, dt);
            return;
        }
        if (!Etbw4ClientConfig.holoHighlightEnabled()) {
            easeOut(0f, dt);
            return;
        }

        HitResult hit = mc.hitResult;
        Component title = null;
        List<Component> lines = null;
        // 默认方块信息面板蓝系；实体扫描开启时按分类色覆盖
        HoloPalette palette = HoloPalette.block();
        if (hit != null && hit.getType() == HitResult.Type.BLOCK) {
            BlockHitResult bhr = (BlockHitResult) hit;
            BlockState bs = mc.level.getBlockState(bhr.getBlockPos());
            if (bs.isAir()) {
                easeOut(0f, dt);
                return;
            }
            Block block = bs.getBlock();
            title = block.getName();
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
            lines = buildLines(id, -1f, -1f, -1);
        } else if (hit != null && hit.getType() == HitResult.Type.ENTITY) {
            Entity e = ((EntityHitResult) hit).getEntity();
            if (!e.isAlive()) {
                easeOut(0f, dt);
                return;
            }
            // 渲染距离 / 实体交互范围守卫（超过 96 格视为不可扫描）
            if (mc.player != null && e.distanceTo(mc.player) > 96.0) {
                easeOut(0f, dt);
                return;
            }
            title = e.getName();
            ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
            if (!(e instanceof LivingEntity le)) {
                // 非 LivingEntity（船 / 矿车 / 掉落物 / 弹射物）：不显血甲，蓝系旧面板
                lines = buildLines(id, -1f, -1f, -1);
            } else {
                float hp = le.getHealth();
                float maxHp = le.getMaxHealth();
                int armor = le.getArmorValue();
                lines = buildLines(id, hp, maxHp, armor);
                // 实体扫描关闭 → 回落蓝系旧面板（demo35 行为）；开启 → 按分类色着色
                palette = Etbw4ClientConfig.entityHologramEnabled()
                        ? HoloPalette.forColor(HoloEntityClassifier.colorFor(le))
                        : HoloPalette.block();
            }
        }

        if (title == null || lines == null) {
            easeOut(0f, dt);
            return;
        }

        easeOut(1f, dt);
        if (alpha < 0.02f) {
            alpha = 0f;
            return;
        }

        drawPanel(g, mc.font, title, lines, palette);
    }

    /** 按分级缓动 alpha（INSTANT 瞬变；其余线性逼近）。 */
    private static void easeOut(float target, DeltaTracker dt) {
        HoloAnimPolicy.Tier tier = HoloAnimPolicy.resolve();
        if (tier == HoloAnimPolicy.Tier.INSTANT) {
            alpha = target;
        } else {
            // 帧率无关的逼近系数
            float k = (tier == HoloAnimPolicy.Tier.FULL) ? 0.18f : 0.30f;
            alpha += (target - alpha) * k;
            if (Math.abs(target - alpha) < 0.01f) alpha = target;
        }
    }

    private static void drawPanel(GuiGraphics g, net.minecraft.client.gui.Font font,
                                 Component title, List<Component> lines, HoloPalette pal) {
        // —— 几何 ——
        int padX = 12, top = 6, lineH = 10, gap = 3, bottom = 6;
        int maxW = font.width(title);
        for (Component ln : lines) maxW = Math.max(maxW, font.width(ln));
        int w = maxW + padX * 2;
        int h = top + 12 + (lines.isEmpty() ? 0 : gap + lines.size() * lineH) + bottom;
        if (h <= 0 || w <= 0) return;

        // —— demo20.1：面板中心锚点（百分比）+ UI 缩放（仅高亮面板；弹窗不参与）——
        // 默认（y<0）：面板顶部 y = TOP（进度弹窗之下），中心锚点 = (屏幕 50%, TOP + h/2)
        // clamp：面板整体（含缩放）永不超出画面；顶到上边即锁在画面内最高点
        Minecraft mc = Minecraft.getInstance();
        int guiW = mc.getWindow().getGuiScaledWidth();
        int guiH = mc.getWindow().getGuiScaledHeight();
        float scale = (float) Etbw4ClientConfig.holoPanelScale();
        double xp = Etbw4ClientConfig.holoPanelXPercent();
        double yp = Etbw4ClientConfig.holoPanelYPercent();
        float hw = w * scale / 2f;
        float hh = h * scale / 2f;
        float cx = (float) (guiW * xp / 100.0);
        float cy = yp < 0 ? TOP + h / 2f : (float) (guiH * yp / 100.0);
        cx = Math.max(hw, Math.min(guiW - hw, cx));
        cy = Math.max(hh, Math.min(guiH - hh, cy));

        var pose = g.pose();
        pose.pushPose();
        pose.translate(cx, cy, 0);
        pose.scale(scale, scale, 1f);
        drawPanelAt(g, font, title, lines, w, h, Math.round(-w / 2f), Math.round(-h / 2f), pal);
        pose.popPose();
    }

    /** 在指定左上角绘制面板（几何尺寸已在外部算好）。 */
    private static void drawPanelAt(GuiGraphics g, net.minecraft.client.gui.Font font,
                                    Component title, List<Component> lines,
                                    int w, int h, int x, int y, HoloPalette pal) {
        int padX = 12, top = 6, lineH = 10, gap = 3;

        // —— 面板底 + 外描边 + 顶部亮条（按 palette 着色）——
        g.fill(x, y, x + w, y + h, c(pal.bg, alpha));
        g.renderOutline(x, y, w, h, c(pal.edge, alpha));
        g.fill(x + 1, y + 1, x + w - 1, y + 3, c(pal.topBar, alpha));

        // —— 标题 ——
        g.drawString(font, title, x + padX, y + top, c(pal.title, alpha), true);

        // —— 信息行 ——
        int ly = y + top + 12 + gap;
        for (Component ln : lines) {
            g.drawString(font, ln, x + padX, ly, c(pal.sub, alpha), false);
            ly += lineH;
        }

        // —— FULL：扫描光带（淡入淡出 + 缓慢脉冲边界）——
        if (HoloAnimPolicy.resolve() == HoloAnimPolicy.Tier.FULL) {
            scanPhase = (scanPhase + 0.6f) % (float) (h + 8);
            int sy = y + (int) scanPhase - 4;
            if (sy >= y && sy < y + h - 1) {
                g.fill(x + 2, sy, x + w - 2, sy + 1, c(pal.scan, alpha * 0.6f));
            }
            // 边界脉冲：轻微提亮外描边
            float pulse = 0.6f + 0.4f * (float) Math.abs(Math.sin(scanPhase * 0.15f));
            g.renderOutline(x, y, w, h, c(pal.topBar, alpha * pulse * 0.5f));
        }
    }

    // ------------------------------------------------------------------ 信息行

    /** 依据注册 id 与（实体）血量 / 最大血量 / 护甲构建信息行：来源 + id + 生命 + 护甲。 */
    private static List<Component> buildLines(ResourceLocation id, float hp, float maxHp, int armor) {
        List<Component> lines = new ArrayList<>();
        String ns = id.getNamespace();
        lines.add(Component.translatable("etbw4.holo.source", sourceLabel(ns)));
        lines.add(Component.literal(id.toString()));
        if (hp >= 0f && maxHp >= 0f) {
            lines.add(Component.translatable("etbw4.holo.health_full",
                    String.format("%.1f", hp), String.format("%.1f", maxHp)));
        }
        if (armor > 0) {
            lines.add(Component.translatable("etbw4.holo.armor", String.valueOf(armor)));
        }
        return lines;
    }

    /** 命名空间 → 友好来源标签（内置兼容：Create / Stellaris / EtBW4 Bright Galaxies / 原版）。 */
    private static String sourceLabel(String ns) {
        return switch (ns) {
            case "etbw4_core" -> "EtBW4 Bright Galaxies";
            case "create" -> "机械动力 (Create)";
            case "stellaris" -> "Stellaris";
            case "minecraft" -> "Minecraft";
            case "neoforge" -> "NeoForge";
            default -> ns;
        };
    }

    /** 颜色乘 alpha 系数（ARGB）。 */
    private static int c(int argb, float a) {
        int alphaV = (int) (((argb >>> 24) & 0xFF) * a);
        if (alphaV > 255) alphaV = 255;
        if (alphaV < 0) alphaV = 0;
        return (alphaV << 24) | (argb & 0x00FFFFFF);
    }
}

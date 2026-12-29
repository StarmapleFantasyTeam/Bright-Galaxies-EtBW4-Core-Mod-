package sfmod.etbw4.core.client;

import com.mojang.blaze3d.systems.RenderSystem;
import me.moltea.unbound.mc.render.entity.Portrait;
import me.moltea.unbound.natives.NativeCreature;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Optional;

/**
 * NPC 模型快照渲染（§84 虚拟交易方案）：凭证绑定的是交易表而非实体，远程交易时
 * NPC 可能已卸载——按 (民族, 职业) 在客户端重建「模型快照」实体（不进世界、仅渲染），
 * 复用 Unbound 对话窗口同款 {@link Portrait} 渲染（GeckoLib idle 动画照常）。
 *
 * <p>快照实体按帧缓存（民族·职业不变则复用，避免每帧 new）。任何异常返回
 * 不渲染（调用方回落民族徽记），绝不崩溃。</p>
 */
public final class NativePortrait {

    private NativePortrait() {}

    private static volatile LivingEntity cached = null;
    private static String cachedKey = "";

    /** 构造/取模型快照实体（addon_native 通用实体 + setPeople/setJob）。 */
    private static LivingEntity snapshot(String people, String job) {
        String key = people + "|" + job;
        if (key.equals(cachedKey)) {
            LivingEntity c = cached;
            if (c != null && c.isAlive() || c != null) return c;   // 快照无 tick，恒"可用"
        }
        synchronized (NativePortrait.class) {
            try {
                Minecraft mc = Minecraft.getInstance();
                if (mc == null || mc.level == null) return null;
                Optional<EntityType<?>> opt = BuiltInRegistries.ENTITY_TYPE.getOptional(
                        ResourceLocation.fromNamespaceAndPath("unbound", "addon_native"));
                if (opt.isEmpty()) return null;
                Entity e = opt.get().create(mc.level);
                if (!(e instanceof NativeCreature npc)) return null;
                npc.setPeople(people);
                npc.setJob(job);
                cached = npc;
                cachedKey = key;
                return npc;
            } catch (Throwable t) {
                cached = null;
                cachedKey = "";
                return null;
            }
        }
    }

    /**
     * 在矩形区域内渲染 NPC 模型（缓慢自转 + idle 动画）。模型缺席（unbound 缺席 /
     * 实体类型不在册 / 重建失败）直接返回 false——调用方回落徽记，不影响交易。
     */
    public static boolean render(GuiGraphics g, String people, String job,
                                 int x0, int y0, int x1, int y1) {
        try {
            LivingEntity entity = snapshot(people, job);
            if (entity == null) return false;
            float h = Math.max(0.5F, entity.getBbHeight());
            float scale = Math.min(22.0F / h, 18.0F);
            // 缓慢自转（每 24s 一圈）
            float yawDeg = (System.currentTimeMillis() % 24000L) / 24000.0F * 360.0F;
            Quaternionf rot = new Quaternionf().rotateZ((float) Math.PI)
                    .rotateX(-12.0F * ((float) Math.PI / 180.0F))
                    .rotateY(yawDeg * ((float) Math.PI / 180.0F));
            Vector3f translate = rot.transform(new Vector3f(0.0F, h / 2.0F + 0.06F, 0.0F)).negate();
            float age = (System.currentTimeMillis() % 1000000L) / 50.0F;
            Portrait.entity(g, entity, age, new Portrait.Look(180.0F, 0.0F, 0.0F, true),
                    scale, translate, rot, null, x0, y0, x1, y1);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 丢弃快照缓存（面板关闭时调用）。 */
    public static void discard() {
        cached = null;
        cachedKey = "";
    }

    /** 防未使用告警。 */
    @SuppressWarnings("unused")
    private static void keep() { RenderSystem.enableBlend(); }
}

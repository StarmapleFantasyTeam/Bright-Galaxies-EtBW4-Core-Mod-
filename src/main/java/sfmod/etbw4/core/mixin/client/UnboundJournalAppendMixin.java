package sfmod.etbw4.core.mixin.client;

import me.moltea.unbound.sky.SkyBody;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

/**
 * Unbound 星志书条目文本追加（2026-12-11）。
 *
 * <p>谷神星 / 土卫六 / 冥王星 / 土星已由 Unbound 内置条目覆盖（世界页 world 节点、
 * 星辰页土星观测卡），etbw4 侧不再注册独立天体卡（见 Etbw4UnboundAddon
 * {@code UNBOUND_COVERED_BODIES}），改为把 etbw4 的独立规划内容（自己的维度
 * 版本设定：群系/BOSS/地貌）<b>追加</b>到 Unbound 原有条目文本之后合并展示。</p>
 *
 * <p>为什么走 mixin 而不是语言键覆盖：vanilla {@code ClientLanguage.loadFrom}
 * 按命名空间顺序 {@code putAll}（etbw4_core 先于 unbound），后加载的 unbound
 * 恒胜出——跨命名空间同名键覆盖不生效，只能拦截文本组装点。拦截两处：</p>
 * <ol>
 *   <li>{@code Texts.facts(SkyBody)}：星辰页天体详情的「资料」段——覆盖
 *       Unbound 内置土星卡（ ceres/pluto/titan 未来若被 Unbound 补入天体表同样生效）；</li>
 *   <li>{@code Texts.story(String)}：日志详情的「正文」段，入参是节点 id
 *       （如 {@code node/small/pluto} / {@code world/pluto}）——按后缀匹配
 *       {@code /ceres} 等，世界页与路线页的 Unbound 原有条目都会追加。</li>
 * </ol>
 *
 * <p>追加文本键：{@code msg.etbw4_core.journal.append.<path>}（15 语言齐备）。
 * 追加前检查 {@code Language.has}，键缺席（旧语言包）时静默跳过，不显示原始键。</p>
 */
@Mixin(targets = "me.moltea.unbound.client.gui.Texts")
public abstract class UnboundJournalAppendMixin {

    /** 由 Unbound 内置条目覆盖、需要追加 etbw4 规划内容的世界路径。 */
    private static final Set<String> APPEND_PATHS = Set.of("ceres", "titan", "pluto", "saturn");

    /** 追加文本键前缀。 */
    private static final String KEY_PREFIX = "msg.etbw4_core.journal.append.";

    /**
     * 星辰页天体详情：在 Unbound 内置天体资料后追加 etbw4 规划内容。
     * Unbound 内置 SkyBody 的 id 是纯路径（如 {@code saturn}）。
     */
    @Inject(
            method = "facts(Lme/moltea/unbound/sky/SkyBody;)Lnet/minecraft/network/chat/MutableComponent;",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void etbw4$appendBodyFacts(SkyBody body, CallbackInfoReturnable<MutableComponent> cir) {
        if (body == null) {
            return;
        }
        String id = body.id();
        if (id != null && APPEND_PATHS.contains(id)) {
            append(cir, KEY_PREFIX + id);
        }
    }

    /**
     * 日志详情正文：节点 id 以 {@code /<path>} 结尾时追加（world/node.small/body
     * 各页家族都经过这里，Unbound 原有的谷神星/土卫六/冥王星条目全部覆盖）。
     */
    @Inject(
            method = "story(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void etbw4$appendStory(String nodeId, CallbackInfoReturnable<MutableComponent> cir) {
        if (nodeId == null) {
            return;
        }
        for (String path : APPEND_PATHS) {
            if (nodeId.endsWith("/" + path)) {
                append(cir, KEY_PREFIX + path);
                return;
            }
        }
    }

    /** 在返回组件末尾追加一段 etbw4 文本（键缺席时静默跳过）。 */
    private static void append(CallbackInfoReturnable<MutableComponent> cir, String key) {
        if (!net.minecraft.locale.Language.getInstance().has(key)) {
            return;
        }
        MutableComponent base = cir.getReturnValue();
        if (base == null) {
            return;
        }
        cir.setReturnValue(base.copy()
                .append("\n\n")
                .append(Component.translatable(key)));
    }
}

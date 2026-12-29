package sfmod.etbw4.core.mixin.client;

import me.moltea.unbound.space.SpaceMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * 深空天体球面夜面发光扩展（core 14095，见 PROGRESS §226）。
 *
 * <p>Unbound 的 {@code SpaceSky$Globe} 原生只给 {@code earth} 加载 {@code <id>_night.png}
 * 夜面贴图，且背光面的发光倍率在 {@code bake()} 里硬编码为 {@code 0.62F}
 * （地球城市灯光那套）。公开 API {@code SpaceBodySpec} 没有 night 配置项，
 * 故用两处最小字节码注入让寒涡/灼焰/萨莱娅也支持夜面，并按星球设置倍率：</p>
 * <ul>
 *   <li>cryora 寒涡星：0.38F（少量蓝色冰晶点缀）</li>
 *   <li>kausia 灼焰星：0.78F（熔岩自发光，夜晚亮度基本不变）</li>
 *   <li>saleia 萨莱娅：0.47F（荧光水源发光）</li>
 * </ul>
 *
 * <p>两处注入都在客户端渲染层（构造期读贴图 + bake 合成倍率），
 * 不触碰 worldgen / 维度 / 存档逻辑，无灼焰星那种世界生成卡死风险。
 * 夜面贴图资源位于 {@code assets/unbound/textures/space/<id>_night.png}，
 * 由 Unbound 的 {@code chart()} fallback 规则解析。生成脚本见 tools/gen_night_charts.py。</p>
 */
@Mixin(targets = "me.moltea.unbound.client.space.SpaceSky$Globe")
public class GlobeNightMixin {

    @Shadow
    SpaceMap.Body body;

    /**
     * 构造期：Unbound 原判断为 {@code body.id().equals("earth") ? chart(id + "_night") : null}。
     * 这里把判断扩展为 earth + 三颗自定义星球，使它们也加载各自的夜面发光图。
     *
     * <p>{@code ordinal} 随 Unbound 版本变化，必须与该版本构造函数里 equals 的字节码顺序对齐：
     * <ul>
     *   <li>0.17.0：earth 判断是第 1 个 equals → ordinal=0；</li>
     *   <li>0.18.2：构造新增 SMOOTH / SOFT_LIGHT 两个前置 equals，earth 判断移到第 3 个 →
     *       ordinal=2（其后 pluto/charon 的 shine 判断为 ordinal 3/4）。</li>
     * </ul>
     * 当前依赖 0.18.2，故用 ordinal=2；升级/降级 Unbound 时须重新核对。</p>
     */
    @Redirect(method = "<init>",
              at = @At(value = "INVOKE",
                       target = "Ljava/lang/String;equals(Ljava/lang/Object;)Z",
                       ordinal = 2))
    private boolean etbw4$alsoLoadNight(String self, Object other) {
        return self.equals("earth") || self.equals("cryora")
                || self.equals("kausia") || self.equals("saleia");
    }

    /**
     * bake() 合成夜面图层时把硬编码的 0.62F 倍率按星球替换；
     * 其它天体保持原值。
     */
    @ModifyConstant(method = "bake", constant = @Constant(floatValue = 0.62F))
    private float etbw4$nightBrightness(float original) {
        String id = body.id();
        return switch (id) {
            case "cryora" -> 0.38F;
            case "kausia" -> 0.78F;
            case "saleia" -> 0.47F;
            default -> original;
        };
    }
}

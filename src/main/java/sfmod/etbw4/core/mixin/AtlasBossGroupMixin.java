package sfmod.etbw4.core.mixin;

import me.moltea.unbound.creature.atlas.AddonSpecies;
import me.moltea.unbound.creature.atlas.Atlas;
import sfmod.etbw4.core.unbound.BossGroupIds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

/**
 * 让 etbw4 的三个星球 BOSS 以「主宰 / 守卫」身份进入 Unbound 生命图志
 * 世界详情页的「研究与守卫」栏（{@code atlas.unbound.masters}）。
 *
 * <p>背景：Unbound 官方 {@code Species.add()} 只能注册 {@code group="beast"}
 * 的普通物种（显示在「谁住在哪里」栏）；{@code master}/{@code guardian} 分组
 * 只有内置 atlas.json 里的物种才有。{@code Atlas.merge(Def)} 把 group 写死为
 * {@code "beast"}。官方无公开 API 设置分组，故用本 mixin 在 merge 尾部按 id
 * 覆盖已有条目（world 归属等逻辑仍走原方法，不受影响）。</p>
 *
 * <ul>
 *   <li>{@code master} → 图志击败判定走 {@code boss/<id>}；</li>
 *   <li>{@code guardian} → 走 {@code elite/<id>}（见 {@code Atlas.defeated}）。</li>
 * </ul>
 *
 * <p>注册见 {@code Etbw4UnboundAddon.registerBossSpecies()}；击败时进度键授予
 * 见 {@code ServerEvents.onBossDefeated()}。</p>
 */
@Mixin(targets = "me.moltea.unbound.creature.atlas.Atlas")
public abstract class AtlasBossGroupMixin {

    /** 分组 id 表放在独立类 {@link BossGroupIds}，避免被合并进 Atlas.&lt;clinit&gt; 造成时序 NPE。 */

    /** 暴露私有静态 map：{@code SPECIES = unmodifiableMap(SPECIES_MAP)} 是其只读视图，写它即可。 */
    @Accessor("SPECIES_MAP")
    private static Map<String, Atlas.Entry> etbw4$speciesMap() {
        throw new AssertionError();
    }

    /** merge 尾部：把三个 BOSS 的 group 覆盖为 master/guardian，其余保留。 */
    @Inject(method = "merge(Lme/moltea/unbound/creature/atlas/AddonSpecies$Def;)V", at = @At("TAIL"))
    private static void etbw4$promoteBossGroup(AddonSpecies.Def def, CallbackInfo ci) {
        String id = def.id();
        String group = null;
        if (BossGroupIds.MASTER_BOSSES.contains(id)) {
            group = "master";
        } else if (BossGroupIds.GUARD_BOSSES.contains(id)) {
            group = "guardian";
        }
        if (group == null) {
            return;
        }
        Atlas.Entry replacement = new Atlas.Entry(
                id, group, def.drops(), def.samples(), Map.of(), List.of(), def.wild());
        etbw4$speciesMap().put(id, replacement);
    }
}

package sfmod.etbw4.core.unbound;

import java.util.Set;

/**
 * BOSS 图志分组 id 表（供 {@code AtlasBossGroupMixin} 使用）。
 *
 * <p>为何单独成类：这些集合原先是 mixin 类里的 {@code private static final} 字段，
 * 会被 Mixin 合并进目标类 {@code Atlas.<clinit>}，且合并位置在 {@code Atlas} 原生
 * 静态初始化之后。而 Unbound 图志首次加载时，{@code Atlas.<clinit>} 中段会通过
 * {@code AddonSpecies.ready -> Atlas.merge} 回调我们的 mixin，此时被合并到末尾的
 * 集合字段尚为 null，导致 {@code MASTER_BOSSES.contains()} 抛 NPE。</p>
 *
 * <p>放到独立普通类后，JVM 在首次主动使用（mixin 内 {@code BossGroupIds.MASTER_BOSSES}
 * 访问）时才初始化本类，{@code Set.of(...)} 此刻执行完毕，字段必非 null；且本类
 * 不反向依赖 {@code Atlas}，无循环初始化风险。</p>
 */
public final class BossGroupIds {

    /** 归为「主宰」(master) 的 BOSS 图志 id（与 Species.add 的 id 一致）。 */
    public static final Set<String> MASTER_BOSSES = Set.of(
            "etbw4_core:flame_knight",
            "etbw4_core:asteroid_skull"
    );

    /** 归为「守卫」(guardian) 的 BOSS 图志 id。 */
    public static final Set<String> GUARD_BOSSES = Set.of(
            "etbw4_core:corruption_dragon"
    );

    private BossGroupIds() {
    }
}

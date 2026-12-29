package sfmod.etbw4.core.economy;

import net.minecraft.resources.ResourceLocation;

import java.util.*;

/**
 * 星尘信用点（SC）商店注册表（demo37.3 自 minigame 迁入主模组）。
 *
 * <p>商店类 NPC 属于通用内容（非小游戏专属）：两条消费渠道——① 商人 NPC 兑换
 * 真实道具（火箭/飞船/模块/材料）；② 小游戏内购买增强（虚拟飞船升级，仅作用于
 * 小游戏，不影响真实飞船）。</p>
 *
 * <p>本类只维护静态条目表与价格；实际扣款走 {@link GalaxyCoin}（结算落点
 * {@link StardustCredits}），发货由消费方完成。后续接入 Unbound 商人对话时直接读取此表。</p>
 *
 * <p>条目展示 lang 键沿用 {@code etbw4.minigame.shop.item.<id>}（键全局合并；
 * GAME_UPGRADE 类条目文本由 minigame lang 提供）。</p>
 */
public final class ShopRegistry {
    private ShopRegistry() {}

    /** 商品类型。 */
    public enum Kind {
        /** 真实道具：发货为真实 ItemStack。 */
        REAL_ITEM,
        /** 小游戏增强：虚拟升级，不影响真实飞船。 */
        GAME_UPGRADE
    }

    /** 商品条目。 */
    public record Entry(String id, String display, Kind kind, ResourceLocation item, int count, long price) {
        /** 语言文件键：etbw4.minigame.shop.item.&lt;id&gt;（玩家展示走本地化；display 仅作服务端日志/兜底）。 */
        public String nameKey() { return "etbw4.minigame.shop.item." + id; }
    }

    private static final Map<String, Entry> ENTRIES = new LinkedHashMap<>();

    static {
        // ===== 商人 NPC 兑换（真实道具）=====
        register(new Entry("comm_module", "星际通信模块（安装到飞船，按G远程通信）", Kind.REAL_ITEM,
                ResourceLocation.parse("etbw4_core:interstellar_comm_module"), 1, 150));
        register(new Entry("rocket_fuel", "火箭燃料", Kind.REAL_ITEM,
                ResourceLocation.parse("minecraft:coal"), 16, 40));
        register(new Entry("ship_module", "飞船模块箱", Kind.REAL_ITEM,
                ResourceLocation.parse("minecraft:iron_ingot"), 8, 120));
        register(new Entry("deep_space_kit", "深空物资包", Kind.REAL_ITEM,
                ResourceLocation.parse("minecraft:diamond"), 4, 400));
        // ===== 小游戏内增强（虚拟，不影响真实飞船）=====
        register(new Entry("ship_hull_up", "虚拟飞船·装甲+", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:virtual_hull"), 1, 60));
        register(new Entry("ship_thruster_up", "虚拟飞船·推进+", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:virtual_thruster"), 1, 80));
        register(new Entry("extra_hint", "消消乐·提示", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:extra_hint"), 1, 20));
        // ===== 消消乐道具（游戏内需 SC 购买；网页试玩版免费直接用）=====
        register(new Entry("time_rewind", "消消乐·时空倒流（回退一步）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:time_rewind"), 1, 300));
        register(new Entry("board_refresh", "消消乐·刷新棋盘（重排）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:board_refresh"), 1, 15));
        // ===== 消消乐特效道具（把指定格替换为对应颜色的特效并立即引爆）=====
        register(new Entry("effect_line4", "消消乐·直线脉冲（指定格·单向整行或整列清除）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:effect_line4"), 1, 700));
        register(new Entry("effect_blackhole", "消消乐·黑洞（指定格·同色消除）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:effect_blackhole"), 1, 1200));
        register(new Entry("effect_neutron", "消消乐·中子星（指定格·行列清除）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:effect_neutron"), 1, 850));
        register(new Entry("effect_square", "消消乐·范围爆破（指定格·邻域清除）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:effect_square"), 1, 500));
        register(new Entry("full_clear", "消消乐·全屏消除（全清+强制摧毁陨石）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:full_clear"), 1, 2000));
        register(new Entry("force_swap", "消消乐·强制交换（无需匹配直接交换）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:force_swap"), 1, 150));
        // ===== 星空迷途道具（迷宫航行）=====
        register(new Entry("voyage_shield_1", "星空迷途·能量护盾Ⅰ（10秒内吸收3次伤害）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:voyage_shield_1"), 1, 50));
        register(new Entry("voyage_shield_2", "星空迷途·能量护盾Ⅱ（15秒内吸收5次伤害）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:voyage_shield_2"), 1, 80));
        register(new Entry("voyage_shield_3", "星空迷途·能量护盾Ⅲ（20秒内吸收10次伤害）", Kind.GAME_UPGRADE,
                ResourceLocation.parse("etbw4_minigame:voyage_shield_3"), 1, 120));
    }

    public static void register(Entry e) { ENTRIES.put(e.id(), e); }
    public static Collection<Entry> all() { return ENTRIES.values(); }
    public static Entry get(String id) { return ENTRIES.get(id); }
    public static List<String> ids() { return new ArrayList<>(ENTRIES.keySet()); }
}

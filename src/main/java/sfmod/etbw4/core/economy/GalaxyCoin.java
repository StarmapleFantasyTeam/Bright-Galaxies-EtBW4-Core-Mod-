package sfmod.etbw4.core.economy;

import com.google.gson.JsonObject;
import me.moltea.unbound.natives.quest.QuestReward;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;
import java.util.function.ToDoubleBiFunction;

/**
 * GalaxyCoin——星尘信用点（SC）奖励类型适配器（demo37.3 新增，主模组内置）。
 *
 * <p><b>定位</b>：NPC 奖池中的<b>独立追加奖励表类型</b>，与 Unbound 任务奖励内置的
 * item/xp（及 learn/discount/goods）并列。它不是物品——绑定的是 {@link StardustCredits}
 * SC 账户余额，发放即给玩家 SC 入账。</p>
 *
 * <p><b>任务奖励 JSON 形态</b>（供 NPC 奖励表/对话任务数据引用；类型注册名
 * {@link #TYPE_ID}=<b>stellar_coin</b>，demo38 起自 galaxy_coin 更名）：
 * <pre>{@code
 * "rewards": [
 *   {"type": "stellar_coin", "amount": 300},
 *   {"type": "item", "item": "etbw4_core:xxx", "count": 1}
 * ]
 * }</pre>
 * Unbound 原生 {@code QuestReward.fromJson} 只认 item/xp/learn/discount/goods 五种，
 * stellar_coin 条目需经本类解析并包装为 {@code QuestReward.Custom}（label 走
 * {@link #LABEL_KEY} 本地化，发放回调入账 SC——Unbound 原生发放循环会执行该回调）。
 * 主模组/数据包注册 NPC 任务时，先用 {@link #fromJson} 把 stellar_coin 条目转成
 * Unbound 奖励对象再拼进 rewards 列表。</p>
 *
 * <p><b>coin_bonus 加成机制（判定逻辑不变，与 minigame RewardRules.npcPool 契约一致）</b>：
 * <ul>
 *   <li>奖池换算：{@code round(基础货币奖池 + 10 × Σ已通关关卡 coin_bonus 权重)}（{@link #npcPool}）；</li>
 *   <li><b>仅对货币奖励有效</b>：coin_bonus 只放大 stellar_coin 数额，不作用于 item 类
 *       附加奖励（extra_rewards 附加物品照常原样发放，不受加成）；</li>
 *   <li><b>仅在有基础货币奖池时生效</b>：NPC 若无基础货币、只奖励辅助道具，
 *       则 coin_bonus 对该 NPC 不生效（货池=0，仅按附加物品发放）。</li>
 * </ul>
 * 小游戏侧通关进度（coin_bonus 权重）由 minigame 模组启动时经
 * {@link #setCoinBonusSource} 注册进来——本模组不反向依赖 minigame。</p>
 */
public final class GalaxyCoin {
    private GalaxyCoin() {}

    /** 奖励类型注册名（任务奖励 JSON 的 {@code type} 字段取值，demo38 更名为 stellar_coin）。 */
    public static final String TYPE_ID = "stellar_coin";

    /** 旧类型注册名（demo37.x 的 galaxy_coin）：fromJson 兼容读取，旧 JSON 无需迁移。 */
    public static final String LEGACY_TYPE_ID = "galaxy_coin";

    /** 奖励卡展示文本键（Unbound QuestCardArt 对 Custom 奖励按 translatable(label) 渲染）。 */
    public static final String LABEL_KEY = "etbw4.economy.stellar_coin.label";

    // ===== 奖励类型适配（Unbound QuestReward）=====

    /**
     * 构造 stellar_coin 奖励：包装为 Unbound {@code QuestReward.Custom}。
     * @param amount SC 数额（结算前可先经 {@link #npcPool} 做 coin_bonus 换算）
     */
    public static QuestReward customReward(long amount) {
        return new QuestReward.Custom(LABEL_KEY, (player, quest) -> grant(player, amount));
    }

    /**
     * 解析任务奖励 JSON 中的货币奖励条目：{@code {"type":"stellar_coin","amount":N}}。
     * 兼容旧注册名 {@code galaxy_coin}（demo37.x 数据无需迁移）。
     * @return Unbound 奖励对象（Custom 包装）；type 不匹配时返回 null（调用方继续走原生解析）
     */
    public static QuestReward fromJson(JsonObject json) {
        if (json == null || !json.has("type")) return null;
        String type = json.get("type").getAsString();
        if (!TYPE_ID.equals(type) && !LEGACY_TYPE_ID.equals(type)) return null;
        long amount = json.has("amount") ? json.get("amount").getAsLong() : 0L;
        return customReward(Math.max(0L, amount));
    }

    /** 发放入账：给玩家 SC 余额增加 amount。 */
    public static void grant(ServerPlayer player, long amount) {
        if (player == null || amount <= 0) return;
        StardustCredits.get(player.serverLevel()).add(player.getUUID(), amount);
    }

    // ===== NPC 奖池 coin_bonus 换算 =====

    /**
     * NPC 奖池换算（coin_bonus）：基础奖池 + 10 × Σ已通关关卡加成权重，整体四舍五入取整。
     * 例：基础 300，权重和 14（关1=3、关2=5、关4=6）→ 300 + 10×14 = 440。
     *
     * <p><b>约束</b>：coin_bonus 只对<b>货币奖励</b>有效，且只在 NPC 有<b>基础货币奖励</b>
     * 时才参与换算——NPC 若无基础货币、只奖励辅助道具，则 coin_bonus 对该 NPC 不生效
     * （货池=0，仅按 extra_rewards 发物资）；有基础货币的始终有效。</p>
     *
     * @param base NPC 基础货币奖池（&gt;0 才有意义；0 表示该 NPC 无基础货币，coin_bonus 不生效）
     * @param bonusWeightSum 已通关关卡的 coin_bonus 权重总和（支持小数）
     */
    public static int npcPool(int base, double bonusWeightSum) {
        return (int) Math.round(base + 10.0 * bonusWeightSum);
    }

    /**
     * coin_bonus 权重数据源（小游戏任务适配点）：由 minigame 模组启动时注册，
     * 输入 (玩家 UUID, 游戏 id)，返回该玩家在该游戏已通关关卡的 coin_bonus 权重总和
     * （支持小数；离线/未通关/未注册返回 0）。
     */
    private static volatile ToDoubleBiFunction<UUID, String> bonusSource = null;

    /** 注册 coin_bonus 权重数据源（幂等覆盖；由 minigame 在启动期调用）。 */
    public static void setCoinBonusSource(ToDoubleBiFunction<UUID, String> source) {
        bonusSource = source;
    }

    /** 查询某玩家在某游戏的 coin_bonus 权重总和（未注册数据源时返回 0）。 */
    public static double coinBonusSum(UUID player, String gameId) {
        ToDoubleBiFunction<UUID, String> src = bonusSource;
        if (src == null || player == null || gameId == null) return 0;
        try {
            return src.applyAsDouble(player, gameId);
        } catch (Throwable t) {
            return 0;
        }
    }

    /**
     * 结算某玩家在某游戏任务上的最终货币奖池：
     * {@code npcPool(基础奖池, coinBonusSum(玩家, 游戏))}——基础奖池为 0（NPC 无基础货币）
     * 时 coin_bonus 不生效，直接返回 0。
     */
    public static int settlePool(UUID player, String gameId, int basePool) {
        if (basePool <= 0) return 0;
        return npcPool(basePool, coinBonusSum(player, gameId));
    }

    // ===== SC 余额门面（供 minigame 适配调用，如小游戏内道具购买扣款）=====

    /** 查询 SC 余额。 */
    public static long get(ServerPlayer player) {
        return StardustCredits.get(player.serverLevel()).get(player.getUUID());
    }

    /** 增加 SC（可为负扣款），返回变动后余额。 */
    public static long add(ServerPlayer player, long delta) {
        return StardustCredits.get(player.serverLevel()).add(player.getUUID(), delta);
    }

    /** 尝试消费 SC，余额不足返回 false。 */
    public static boolean spend(ServerPlayer player, long amount) {
        return StardustCredits.get(player.serverLevel()).spend(player.getUUID(), amount);
    }
}

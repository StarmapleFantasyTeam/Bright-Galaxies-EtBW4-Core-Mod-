package sfmod.etbw4.core.quest;

import com.google.gson.JsonObject;
import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.natives.NativeOffer;
import me.moltea.unbound.api.natives.NativeQuestReward;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sfmod.etbw4.core.economy.GalaxyCoin;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * NPC 任务<b>奖励类型注册表</b>（PROGRESS §81，统一任务类型框架）。
 *
 * <p>与 {@link QuestGoalType} 对称：类型以「配置即接口」的可插拔条目注册，core 内置
 * item/xp/learn/discount/goods 及自研 stellar_coin（SC 存档余额），附属模组可追加。</p>
 */
public final class QuestRewardType {
    private static final Logger LOGGER = LogManager.getLogger("etbw4_core");

    /** 奖励类型工厂：JSON 定义 + addon 上下文 → Unbound 原生奖励；null=跳过该条。 */
    @FunctionalInterface
    public interface Factory {
        NativeQuestReward create(JsonObject json, AddonContext ctx);
    }

    private static final Map<String, Factory> TYPES = new LinkedHashMap<>();

    private QuestRewardType() {}

    /** 注册/替换一个奖励类型（同名覆盖）。 */
    public static void register(String type, Factory factory) {
        if (type == null || type.isEmpty() || factory == null) return;
        TYPES.put(type, factory);
    }

    public static boolean has(String type) { return type != null && TYPES.containsKey(type); }

    public static java.util.Set<String> types() { return java.util.Collections.unmodifiableSet(TYPES.keySet()); }

    /** 按 JSON 里的 {@code type} 字段分发构造奖励。 */
    public static NativeQuestReward create(JsonObject json, AddonContext ctx) {
        if (json == null) return null;
        String type = json.has("type") && json.get("type").isJsonPrimitive()
                ? json.get("type").getAsString() : "";
        Factory factory = TYPES.get(type);
        if (factory == null) {
            LOGGER.warn("[Quest] 未知奖励类型 '{}'（已注册：{}）", type, TYPES.keySet());
            return null;
        }
        try {
            return factory.create(json, ctx);
        } catch (Exception e) {
            LOGGER.warn("[Quest] 奖励类型 '{}' 构造失败：{}", type, e.toString());
            return null;
        }
    }

    /** 注册 core 内置的奖励类型（幂等）。 */
    public static void registerBuiltins() {
        register("item", (j, ctx) -> {
            ResourceLocation item = QuestJsonUtils.rl(j, "item");
            return item == null ? null
                    : me.moltea.unbound.api.natives.NativeQuestReward.item(item, QuestJsonUtils.intOf(j, "count", 1));
        });
        register("xp", (j, ctx) ->
                me.moltea.unbound.api.natives.NativeQuestReward.xp(QuestJsonUtils.intOf(j, "amount", 0)));
        register("stellar_coin", (j, ctx) -> {
            long amount = QuestJsonUtils.longOf(j, "amount", 0L);
            if (amount <= 0) { LOGGER.warn("[Quest] stellar_coin 奖励 amount 需为正数"); return null; }
            final long fixed = Math.min(amount, Long.MAX_VALUE);
            return me.moltea.unbound.api.natives.NativeQuestReward.custom(
                    GalaxyCoin.LABEL_KEY,
                    (ServerPlayer p, ResourceLocation questId) -> GalaxyCoin.grant(p, fixed));
        });
        register("learn", (j, ctx) -> {
            String what = QuestJsonUtils.str(j, "what", "");
            return what.isEmpty() ? null : me.moltea.unbound.api.natives.NativeQuestReward.learn(what);
        });
        register("discount", (j, ctx) ->
                me.moltea.unbound.api.natives.NativeQuestReward.discount(
                        QuestJsonUtils.intOf(j, "percent", 0), QuestJsonUtils.str(j, "job", "*")));
        register("goods", (j, ctx) -> {
            JsonObject wants = j.has("wants") && j.get("wants").isJsonObject() ? j.getAsJsonObject("wants") : null;
            JsonObject gives = j.has("gives") && j.get("gives").isJsonObject() ? j.getAsJsonObject("gives") : null;
            ResourceLocation w = wants == null ? null : QuestJsonUtils.rl(wants, "item");
            ResourceLocation gv = gives == null ? null : QuestJsonUtils.rl(gives, "item");
            if (w == null || gv == null) { LOGGER.warn("[Quest] goods 奖励需 wants/gives 物品对"); return null; }
            NativeOffer offer = NativeOffer.of(w, QuestJsonUtils.intOf(wants, "count", 1),
                    gv, QuestJsonUtils.intOf(gives, "count", 1));
            return me.moltea.unbound.api.natives.NativeQuestReward.goods(QuestJsonUtils.str(j, "job", "*"), offer);
        });
    }
}

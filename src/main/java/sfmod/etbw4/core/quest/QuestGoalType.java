package sfmod.etbw4.core.quest;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.natives.NativeQuestGoal;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * NPC 任务<b>目标类型注册表</b>（PROGRESS §81，统一任务类型框架）。
 *
 * <p>架构定位：任务注册主体在 core，目标类型以「类型条目」形式可插拔注册进来——
 * core 内置原生类型（bring/have/slay/key/counted/deliver），附属模组（minigame）
 * 只注册自己的附加类型（minigame）。这就是用户所说的「配置作为类型下的接口、
 * 参数追加在注册类型中、与其他任务共用一套逻辑」（对标 FTB Quests 的 task type
 * 追加逻辑，差异是绑定 Unbound NPC + NPC 对话分支）。</p>
 *
 * <p><b>类型接口</b>：{@link Factory} 接收一个 JSON 目标对象与 {@link AddonContext}
 * （供类型内部按 ctx.id 构造资源标识），返回 {@link NativeQuestGoal}；返回 null
 * 表示该条无法构造（调用方计入跳过并记日志，不崩游戏）。</p>
 */
public final class QuestGoalType {
    private static final Logger LOGGER = LogManager.getLogger("etbw4_core");

    /** 目标类型工厂：JSON 定义 + addon 上下文 → Unbound 原生目标；null=跳过该条。 */
    @FunctionalInterface
    public interface Factory {
        NativeQuestGoal create(JsonObject json, AddonContext ctx);
    }

    private static final Map<String, Factory> TYPES = new LinkedHashMap<>();

    private QuestGoalType() {}

    /** 注册/替换一个目标类型（同名覆盖，便于附属模组扩展内置类型）。 */
    public static void register(String type, Factory factory) {
        if (type == null || type.isEmpty() || factory == null) return;
        TYPES.put(type, factory);
    }

    /** 类型是否已注册。 */
    public static boolean has(String type) { return type != null && TYPES.containsKey(type); }

    /** 全部已注册类型名（诊断/日志用）。 */
    public static java.util.Set<String> types() { return java.util.Collections.unmodifiableSet(TYPES.keySet()); }

    /**
     * 按 JSON 里的 {@code type} 字段分发构造目标。
     * @return 目标对象；未知类型或构造失败返回 null（调用方跳过该条）
     */
    public static NativeQuestGoal create(JsonObject json, AddonContext ctx) {
        if (json == null) return null;
        String type = json.has("type") && json.get("type").isJsonPrimitive()
                ? json.get("type").getAsString() : "";
        Factory factory = TYPES.get(type);
        if (factory == null) {
            LOGGER.warn("[Quest] 未知目标类型 '{}'（已注册：{}）", type, TYPES.keySet());
            return null;
        }
        try {
            return factory.create(json, ctx);
        } catch (Exception e) {
            LOGGER.warn("[Quest] 目标类型 '{}' 构造失败：{}", type, e.toString());
            return null;
        }
    }

    /** 注册 core 内置的 6 种原生目标类型（幂等，重复调用安全）。 */
    public static void registerBuiltins() {
        // bring：上交物品（消耗）
        register("bring", (j, ctx) -> {
            ResourceLocation item = QuestJsonUtils.rl(j, "item");
            return item == null ? null : me.moltea.unbound.api.natives.NativeQuestGoal.bring(item, QuestJsonUtils.intOf(j, "count", 1));
        });
        // have：持有物品（不消耗）
        register("have", (j, ctx) -> {
            ResourceLocation item = QuestJsonUtils.rl(j, "item");
            return item == null ? null : me.moltea.unbound.api.natives.NativeQuestGoal.have(item, QuestJsonUtils.intOf(j, "count", 1));
        });
        // slay：击杀实体
        register("slay", (j, ctx) -> {
            List<ResourceLocation> ents = new ArrayList<>();
            JsonElement arr = j.get("entities");
            if (arr != null && arr.isJsonArray())
                for (JsonElement e : arr.getAsJsonArray()) {
                    ResourceLocation rl = e != null && e.isJsonPrimitive() ? ResourceLocation.tryParse(e.getAsString()) : null;
                    if (rl != null) ents.add(rl);
                }
            return ents.isEmpty() ? null
                    : me.moltea.unbound.api.natives.NativeQuestGoal.slay(
                            QuestJsonUtils.intOf(j, "count", 1), ents.toArray(new ResourceLocation[0]));
        });
        // key：事实钥匙（对话/日志推进）
        register("key", (j, ctx) -> {
            String key = QuestJsonUtils.str(j, "key", "");
            return key.isEmpty() ? null
                    : me.moltea.unbound.api.natives.NativeQuestGoal.key(key, QuestJsonUtils.str(j, "label", key));
        });
        // counted：计数器（需代码 Natives.advance 推进）
        register("counted", (j, ctx) -> {
            String key = QuestJsonUtils.str(j, "key", "");
            return key.isEmpty() ? null
                    : me.moltea.unbound.api.natives.NativeQuestGoal.counted(
                            key, QuestJsonUtils.str(j, "label", key), QuestJsonUtils.intOf(j, "count", 1));
        });
        // deliver：送包裹给指定民族/职业
        register("deliver", (j, ctx) -> {
            ResourceLocation item = QuestJsonUtils.rl(j, "item");
            String toPeople = QuestJsonUtils.str(j, "to_people", "");
            if (item == null || toPeople.isEmpty()) return null;
            me.moltea.unbound.api.natives.NativeQuestGoal d =
                    me.moltea.unbound.api.natives.NativeQuestGoal.deliver(
                            item, QuestJsonUtils.intOf(j, "count", 1),
                            toPeople, QuestJsonUtils.str(j, "to_job", "*"));
            if (QuestJsonUtils.bool(j, "given", false)) d.given();
            return d;
        });
    }
}

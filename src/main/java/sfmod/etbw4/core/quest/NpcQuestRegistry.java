package sfmod.etbw4.core.quest;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.natives.NativeQuest;
import me.moltea.unbound.api.natives.NativeQuestGoal;
import me.moltea.unbound.api.natives.NativeQuestReward;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * NPC 任务注册主体（PROGRESS §81，从 minigame 迁入 core）。
 *
 * <p><b>职责边界</b>：core 持有整张任务表与注册流程——读 {@code config/etbw4/npcs_goal.json}、
 * 逐条解析 goals/rewards、经 Unbound 官方 {@code Natives.addQuest} 注册。目标/奖励的
 * <b>类型构造</b>则交给 {@link QuestGoalType}/{@link QuestRewardType} 注册表：core 内置
 * 原生类型，附属模组（minigame）通过 {@link QuestTypeProvider} 追加自己的类型。</p>
 *
 * <p><b>时序</b>：由 core 的 {@code QuestAddon.register(ctx)} 同步驱动——先 bootstrap
 * 内置类型，再反射加载已知的 provider（软依赖，缺席跳过），最后解析配置并 addQuest。
 * 全程在 addon 自己的 ctx 内，满足 Unbound「只能在 register 内注册」的约束。</p>
 *
 * <p><b>quest_goals.json 保留</b>（用户定案）：minigame 目标类型按 goal id 调用现有
 * {@code QuestGoalConfig.asUnboundGoal}，现有快捷方式不动，将来调试稳定再彻底内联迁移。</p>
 */
public final class NpcQuestRegistry {
    private static final Logger LOGGER = LogManager.getLogger("etbw4_core");

    /** 已知任务类型提供者类名（软依赖：字符串反射，core 不编译期依赖 minigame）。 */
    private static final String[] PROVIDERS = {
            "sfmod.etbw4.minigames.quest.MinigameQuestTypes"
    };

    private NpcQuestRegistry() {}

    /** 配置路径：config/etbw4/npcs_goal.json（用户定案命名）。 */
    public static Path path() {
        return FMLPaths.CONFIGDIR.get().resolve("etbw4").resolve("npcs_goal.json");
    }

    /** 由 core 的 addon register(ctx) 调用：bootstrap → 加载 provider → 解析注册。 */
    public static void registerAll(AddonContext ctx) {
        QuestGoalType.registerBuiltins();
        QuestRewardType.registerBuiltins();
        loadProviders();

        List<String> ok = new ArrayList<>();
        List<String> skipped = new ArrayList<>();
        try {
            Path p = path();
            JsonObject root = readOrTemplate(p);
            JsonArray arr = root.has("quests") && root.get("quests").isJsonArray()
                    ? root.getAsJsonArray("quests") : new JsonArray();
            for (int i = 0; i < arr.size(); i++) {
                JsonElement el = arr.get(i);
                if (el == null || !el.isJsonObject()) { skipped.add("#" + i + " 非对象条目"); continue; }
                try {
                    ok.add(registerOne(ctx, el.getAsJsonObject()));
                } catch (Exception e) {
                    skipped.add("#" + i + " " + e.getMessage());
                }
            }
            LOGGER.info("[Quest] 统一任务注册完成（core 主体）：成功 {} 条，跳过 {}（config/etbw4/npcs_goal.json）",
                    ok.size(), skipped.size());
            for (String s : ok) LOGGER.info("[Quest]   ✓ {}", s);
            for (String s : skipped) LOGGER.warn("[Quest]   ✗ 跳过：{}", s);
        } catch (Exception e) {
            LOGGER.error("[Quest] 统一任务配置读取失败（不影响游戏启动）：{}", e.toString());
        }
    }

    /** 反射加载已知 provider（软依赖，任一失败只记日志）。 */
    private static void loadProviders() {
        for (String cn : PROVIDERS) {
            try {
                Class<?> cls = Class.forName(cn);
                Object inst = cls.getDeclaredConstructor().newInstance();
                if (inst instanceof QuestTypeProvider p) {
                    p.provide();
                    LOGGER.info("[Quest] 类型提供者已加载：{}（目标类型 {} / 奖励类型 {}）",
                            cn, QuestGoalType.types(), QuestRewardType.types());
                }
            } catch (ClassNotFoundException e) {
                LOGGER.debug("[Quest] 类型提供者缺席（附属模组未安装）：{}", cn);
            } catch (Exception e) {
                LOGGER.warn("[Quest] 类型提供者加载失败 {}：{}", cn, e.toString());
            }
        }
    }

    /** 读取配置；文件不存在时写入示例模板并返回空表（不注册任何任务）。 */
    private static JsonObject readOrTemplate(Path p) throws IOException {
        if (!Files.exists(p)) {
            Files.createDirectories(p.getParent());
            Files.writeString(p, template(), StandardCharsets.UTF_8);
            LOGGER.info("[Quest] npcs_goal 模板已写入 {}（含全部目标/奖励类型示例，按需增删）", p);
            return new JsonObject();
        }
        String json = new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
        return JsonParser.parseString(stripComments(json)).getAsJsonObject();
    }

    /** 注册单条任务：id/people/giver/repeat/individual/after + goals + rewards，经注册表分发。 */
    private static String registerOne(AddonContext ctx, JsonObject q) {
        String id = QuestJsonUtils.str(q, "id", "");
        if (id.isEmpty()) throw new IllegalArgumentException("缺少 id 字段");
        String people = QuestJsonUtils.str(q, "people", "");
        if (people.isEmpty()) throw new IllegalArgumentException("缺少 people（民族 id）字段");

        NativeQuest quest = NativeQuest.create().giver(QuestJsonUtils.str(q, "giver", "*"));
        if (q.has("repeat") && q.get("repeat").isJsonPrimitive()) quest.repeat(q.get("repeat").getAsInt());
        if (q.has("individual") && q.get("individual").isJsonPrimitive())
            quest.individual(q.get("individual").getAsBoolean());
        if (q.has("after") && q.get("after").isJsonArray()) {
            List<ResourceLocation> prev = new ArrayList<>();
            for (JsonElement a : q.getAsJsonArray("after"))
                if (a != null && a.isJsonPrimitive()) {
                    ResourceLocation rl = ResourceLocation.tryParse(a.getAsString());
                    if (rl != null) prev.add(rl);
                }
            if (!prev.isEmpty()) quest.after(prev.toArray(new ResourceLocation[0]));
        }

        JsonArray goals = q.has("goals") && q.get("goals").isJsonArray() ? q.getAsJsonArray("goals") : null;
        if (goals == null || goals.isEmpty()) throw new IllegalArgumentException("缺少 goals 数组");
        int goalCount = 0;
        for (JsonElement g : goals) {
            NativeQuestGoal goal = QuestGoalType.create(g != null && g.isJsonObject() ? g.getAsJsonObject() : null, ctx);
            if (goal != null) { quest.goal(goal); goalCount++; }
        }
        if (goalCount == 0) throw new IllegalArgumentException("goals 全部无法解析");

        JsonArray rewards = q.has("rewards") && q.get("rewards").isJsonArray() ? q.getAsJsonArray("rewards") : null;
        int rewardCount = 0;
        if (rewards != null) {
            for (JsonElement r : rewards) {
                NativeQuestReward reward = QuestRewardType.create(r != null && r.isJsonObject() ? r.getAsJsonObject() : null, ctx);
                if (reward != null) { quest.reward(reward); rewardCount++; }
            }
        }

        ResourceLocation questId = me.moltea.unbound.api.natives.Natives.addQuest(ctx, people, id, quest);
        return people + "/" + id + "（" + goalCount + " 目标/" + rewardCount + " 奖励）→ " + questId;
    }

    /** 去掉 // 行注释（同 LevelConfig 手法；模板说明注释靠它容忍）。 */
    private static String stripComments(String s) {
        StringBuilder out = new StringBuilder();
        for (String line : s.split("\\R")) {
            int idx = line.indexOf("//");
            out.append(idx >= 0 ? line.substring(0, idx) : line).append('\n');
        }
        return out.toString();
    }

    /** 示例模板（框架级，全部类型一网打尽）。 */
    private static String template() {
        return """
                {
                  "schema": 1,
                  "_hint": "统一 NPC 任务表（core 注册主体）：原生目标(bring/have/slay/key/counted/deliver)与自研类型(minigame)在此混配，启动时经 Unbound 官方 addQuest 注册。类型以注册表条目可插拔：core 内置原生类型，minigame 附属追加 minigame 目标(按 goal id 调 quest_goals.json)。文本键：quest.etbw4_core.<民族>.<任务id>.title|.brief|.offer|.waiting|.ready|.done 写入语言文件。单条写错只跳过该条(日志说明原因)。改完重启生效。",

                  "quests": [
                    {
                      "id": "voyage_trial_1",
                      "people": "lunarian",
                      "giver": "*",
                      "repeat": 0,
                      "goals": [
                        { "type": "minigame", "goal": "voyage_trial_1" }
                      ],
                      "rewards": [
                        { "type": "stellar_coin", "amount": 300 },
                        { "type": "item", "item": "minecraft:emerald", "count": 2 },
                        { "type": "xp", "amount": 10 }
                      ]
                    },
                    {
                      "id": "glass_donation",
                      "people": "lunarian",
                      "giver": "elder",
                      "goals": [
                        { "type": "bring", "item": "minecraft:glass", "count": 3 }
                      ],
                      "rewards": [
                        { "type": "item", "item": "minecraft:emerald", "count": 2 }
                      ]
                    }

                    // ── 其余类型备查（按需拼进 goals/rewards 数组）──
                    // goals:
                    //   { "type": "have",    "item": "minecraft:emerald", "count": 5 }                    持有(不消耗)
                    //   { "type": "slay",    "count": 5, "entities": ["minecraft:zombie"] }              击杀
                    //   { "type": "key",     "key": "kw", "label": "quest.x.kw" }                         事实钥匙
                    //   { "type": "counted", "key": "trades", "label": "quest.x.t", "count": 2 }         计数
                    //   { "type": "deliver", "item": "minecraft:paper", "count": 1,
                    //     "to_people": "lunarian", "to_job": "elder", "given": true }                    送包裹
                    // rewards:
                    //   { "type": "learn",    "what": "..." }
                    //   { "type": "discount", "percent": 10, "job": "glazier" }
                    //   { "type": "goods",    "job": "glazier",
                    //     "wants": { "item": "minecraft:emerald", "count": 2 },
                    //     "gives": { "item": "minecraft:glass", "count": 4 } }
                  ]
                }
                """;
    }
}

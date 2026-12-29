package sfmod.etbw4.core.quest;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

/** 任务类型工厂共用的 JSON 取值工具（防御式，缺字段走默认值）。 */
final class QuestJsonUtils {
    private QuestJsonUtils() {}

    static String str(JsonObject o, String key, String def) {
        return o.has(key) && o.get(key).isJsonPrimitive() ? o.get(key).getAsString() : def;
    }

    static int intOf(JsonObject o, String key, int def) {
        return o.has(key) && o.get(key).isJsonPrimitive() ? o.get(key).getAsInt() : def;
    }

    static long longOf(JsonObject o, String key, long def) {
        return o.has(key) && o.get(key).isJsonPrimitive() ? o.get(key).getAsLong() : def;
    }

    static boolean bool(JsonObject o, String key, boolean def) {
        return o.has(key) && o.get(key).isJsonPrimitive() ? o.get(key).getAsBoolean() : def;
    }

    static ResourceLocation rl(JsonObject o, String key) {
        String s = str(o, key, "");
        return s.isEmpty() ? null : ResourceLocation.tryParse(s);
    }
}

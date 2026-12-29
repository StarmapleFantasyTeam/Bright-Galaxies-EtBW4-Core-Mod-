package sfmod.etbw4.core.client;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Monster;
import sfmod.etbw4.core.config.Etbw4ClientConfig;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实体分类与着色解析（V7.2 §14.10）：按生物**默认基础行为**把实体落进
 * 敌对 / 和平 / 中立三分类，并叠加玩家自定义着色（玩家设置优先）。
 *
 * <p><b>定调（2026-11-09）</b>：不做逐实体硬编码的"默认倾向表"，只用类继承
 * （{@link NeutralMob} / {@link Monster}）+ {@link MobCategory} 的基础启发式。
 * 模糊实体（铁傀儡 / 雪傀儡 = {@code AbstractGolem}，MobCategory 偏 MISC）按基础行为
 * 落「和平绿」；蜘蛛 / 狼虽为 {@link NeutralMob}，固定判中立，不随实时仇恨跳色。
 * 想改色 / 改归类的实体，由玩家经配置 / {@code /etbw4 hologram color} 手动覆盖即可。</p>
 */
public final class HoloEntityClassifier {

    /** 内置默认分类（按默认基础行为识别）。 */
    public enum Category {
        /** 敌对生物（红 #FF3B30）。 */
        HOSTILE(0xFF3B30),
        /** 和平生物（绿 #34C759）。 */
        PEACEFUL(0x34C759),
        /** 中立生物（棕 #A2845E）。 */
        NEUTRAL(0xA2845E);

        /** 分类代表色（24-bit 0xRRGGBB）。 */
        public final int rgb;

        Category(int rgb) {
            this.rgb = rgb;
        }
    }

    private HoloEntityClassifier() {
    }

    // —— 自定义着色缓存（配置变更时重新解析，禁止逐帧解析）——
    private static volatile List<String> lastList;
    private static final Map<String, Integer> customMap = new HashMap<>();

    /** 按默认基础行为分类（不读取自定义色）。 */
    public static Category classify(LivingEntity e) {
        if (e instanceof NeutralMob) {
            return Category.NEUTRAL;
        }
        if (e instanceof Monster) {
            return Category.HOSTILE;
        }
        return switch (e.getType().getCategory()) {
            case MONSTER -> Category.HOSTILE;
            case CREATURE, AMBIENT, WATER_CREATURE, WATER_AMBIENT, AXOLOTLS,
                 UNDERGROUND_WATER_CREATURE -> Category.PEACEFUL;
            // MISC / UNDEFINED 等（铁傀儡、雪傀儡、玩家）按基础行为落和平绿
            default -> Category.PEACEFUL;
        };
    }

    /** 该实体最终着色（24-bit 0xRRGGBB）：自定义色优先，否则取分类色。 */
    public static int colorFor(LivingEntity e) {
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
        String key = id.toString();
        refreshCustom();
        Integer custom = customMap.get(key);
        if (custom != null) {
            return custom;
        }
        // 兼容只写 path 的写法（minecraft 命名空间）
        if ("minecraft".equals(id.getNamespace())) {
            Integer byPath = customMap.get(id.getPath());
            if (byPath != null) return byPath;
        }
        return classify(e).rgb;
    }

    /** 解析后的自定义着色表（供指令补全使用）。 */
    public static Map<String, Integer> customColors() {
        refreshCustom();
        return customMap;
    }

    /** 写回一条自定义着色（替换同名实体），返回更新后的列表副本。 */
    public static List<String> putCustom(String entityKey, int rgb) {
        refreshCustom();
        customMap.put(entityKey, rgb);
        return serialize();
    }

    /** 当前自定义着色序列化为配置列表格式（供写回配置）。 */
    public static List<String> serialize() {
        List<String> out = new java.util.ArrayList<>();
        for (Map.Entry<String, Integer> en : customMap.entrySet()) {
            out.add(en.getKey() + "=#" + String.format("%06X", en.getValue() & 0x00FFFFFF));
        }
        return out;
    }

    /** 配置变更时重新解析（按列表内容是否变化判定，避免逐帧解析字符串）。 */
    private static void refreshCustom() {
        List<String> list = Etbw4ClientConfig.entityHologramCustomColors();
        if (list == lastList || (list != null && lastList != null && list.equals(lastList))) {
            return;
        }
        synchronized (customMap) {
            customMap.clear();
            if (list != null) {
                for (String entry : list) {
                    int eq = entry.indexOf('=');
                    int hash = entry.indexOf('#');
                    if (eq <= 0 || hash != entry.length() - 7) continue;
                    String k = normalizeKey(entry.substring(0, eq).trim());
                    String hex = entry.substring(hash + 1).trim();
                    if (k.isEmpty() || hex.length() != 6) continue;
                    try {
                        int rgb = Integer.parseUnsignedInt(hex, 16) & 0x00FFFFFF;
                        customMap.put(k, rgb);
                    } catch (NumberFormatException ignored) {
                        // 非法色值：跳过
                    }
                }
            }
        }
        lastList = list;
    }

    /** 实体 key 归一化：缺命名空间补 minecraft:；非法返回原串（下游忽略）。 */
    private static String normalizeKey(String key) {
        if (key.indexOf(':') < 0) {
            key = "minecraft:" + key;
        }
        return key.toLowerCase(java.util.Locale.ROOT);
    }

    /** 供测试 / 调试：实体 id 是否可解析为已注册实体（key 归一化后比对注册表）。 */
    public static boolean isKnownEntity(String key) {
        ResourceLocation rl = ResourceLocation.tryParse(normalizeKey(key));
        return rl != null && BuiltInRegistries.ENTITY_TYPE.containsKey(rl);
    }

    /** 供颜色解析工具使用：#RRGGBB → 24-bit（无效返回 -1）。 */
    public static int parseHexColor(String s) {
        if (s == null) return -1;
        String t = s.trim();
        if (t.startsWith("#")) t = t.substring(1);
        if (t.length() != 6) return -1;
        try {
            return Integer.parseUnsignedInt(t, 16) & 0x00FFFFFF;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

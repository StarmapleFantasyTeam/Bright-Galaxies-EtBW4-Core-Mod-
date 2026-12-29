package sfmod.etbw4.core.planet;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import sfmod.etbw4.core.Etbw4Core;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 星图星球注册表：直接从 Stellaris 的 datapack 目录
 * {@code data/<ns>/planets/*.json} 读取星球清单（与 Stellaris 的注册格式对齐，
 * 见 https://st0x0ef.github.io/stellaris/docs/custom-planets.html）。
 *
 * <p>不依赖 Stellaris 的运行时 API 类，编译与运行均只依赖 Minecraft/NeoForge，
 * 由 Stellaris 负责维度与火箭侧；本注册表只负责"星图导航"的数据源。
 *
 * <p>demo11 起支持「恒星系 &gt; 行星 &gt; 卫星」三级导航：
 * 第一层恒星系按 {@code system} 字段聚合（虚拟节点），第二层行星 / 第三层卫星
 * 由 {@code kind} 与 {@code parent} 字段组织。
 */
public final class PlanetRegistry {
    private static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    private static volatile List<PlanetData> cache = Collections.emptyList();

    private PlanetRegistry() {
    }

    /** 读取当前资源包下全部星球定义（在打开星图 / 服务端启动时调用）。 */
    public static synchronized void load(ResourceManager resourceManager) {
        List<PlanetData> list = new ArrayList<>();
        Map<ResourceLocation, Resource> found =
                resourceManager.listResources("planets", path -> path.getPath().endsWith(".json"));
        for (Map.Entry<ResourceLocation, Resource> entry : found.entrySet()) {
            PlanetData data = parse(entry.getKey(), entry.getValue());
            if (data != null) list.add(data);
        }
        list.sort((a, b) -> Long.compare(a.distanceKm(), b.distanceKm()));
        cache = Collections.unmodifiableList(list);
        LOGGER.info("[EtBW4] StarMap loaded {} planets from datapacks", list.size());
    }

    /**
     * demo37.0（Unbound 重制版）：从模组 jar 内置 classpath 直读星球定义。
     *
     * <p>Unbound 的 addon 注册发生在 {@code ModCommon.init()}（mod 构造阶段），
     * 此时还没有 ResourceManager 可用——内置数据走
     * {@code getResourceAsStream("/data/etbw4/planets/<id>.json")}，同一批 json
     * 仍是唯一数据源（数据包覆盖在 Unbound 星图侧不生效，属预期行为）。</p>
     */
    public static synchronized void loadBuiltin() {
        if (!cache.isEmpty()) return;
        List<PlanetData> list = new ArrayList<>();
        for (String planetId : BUILTIN_PLANET_IDS) {
            String path = "/data/etbw4/planets/" + planetId + ".json";
            try (InputStream in = PlanetRegistry.class.getResourceAsStream(path)) {
                if (in == null) {
                    LOGGER.warn("[EtBW4] builtin planet json missing: {}", path);
                    continue;
                }
                JsonObject obj = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                        .getAsJsonObject();
                PlanetData data = parseJson(
                        ResourceLocation.fromNamespaceAndPath("etbw4", planetId), obj);
                if (data != null) list.add(data);
            } catch (Exception e) {
                LOGGER.warn("[EtBW4] failed to parse builtin planet {}: {}", planetId, e.toString());
            }
        }
        list.sort((a, b) -> Long.compare(a.distanceKm(), b.distanceKm()));
        cache = Collections.unmodifiableList(list);
        LOGGER.info("[EtBW4] StarMap loaded {} builtin planets (Unbound addon registration)", list.size());
    }

    /**
     * 内置星球清单（与 data/etbw4/planets/ 目录对应；新增星球需同步维护）。
     *
     * <p>2026-12-14 去重（Unbound 0.18.2）：glacio（比邻星 b）、sedna（塞德娜）、
     * haumea/hiiaka/namaka（妊神星系）已由 Unbound 官方在 0.18.2 实装为深空天体
     * （见 moltea/unbound_issues#50——这些最初由本项目向作者提议）。本清单不再
     * 注册它们 → 不再生成 etbw4 侧 destination / 星志书观测天体 / 深空天体球，
     * 避免星图重复。对应维度数据（dimension / dimension_type / worldgen / 方块 /
     * 贴图 / 天空 profile）仍保留在包内：生存模式不可抵达，仅可通过
     * {@code /execute in etbw4:<id>} 作弊进入 old 版本维度。</p>
     */
    private static final String[] BUILTIN_PLANET_IDS = {
            "ceres", "titan", "saturn", "pluto",
            "cryora", "kausia", "brotia", "melabyss", "saleia", "orsonlis", "senleer"
    };

    /** 从已解析的 JsonObject 构建星球数据（loadBuiltin / datapack 双通道共用）。 */
    @Nullable
    private static PlanetData parseJson(ResourceLocation id, JsonObject obj) {
        String system = str(obj, "system", "unknown");
        String levelKey = str(obj, "level", "");
        if (levelKey.isBlank()) return null;
        ResourceKey<Level> level = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(levelKey));
        String name = str(obj, "name", id.getPath());
        String translatable = str(obj, "translatable", "");
        boolean oxygen = obj.has("oxygen") && obj.get("oxygen").getAsBoolean();
        int temperature = obj.has("temperature") ? obj.get("temperature").getAsInt() : 0;
        long distanceKm = obj.has("distanceFromEarth") ? obj.get("distanceFromEarth").getAsLong() : 0L;
        long systemDistanceLy = obj.has("systemDistanceLy") ? obj.get("systemDistanceLy").getAsLong() : 0L;
        float gravity = obj.has("gravity") ? obj.get("gravity").getAsFloat() : 9.81f;
        PlanetData.CelestialKind kind = PlanetData.CelestialKind.parse(str(obj, "kind", "planet"));
        String parentRaw = str(obj, "parent", "");
        ResourceLocation parent = parentRaw.isBlank() ? null : ResourceLocation.parse(parentRaw);
        boolean visitable = !obj.has("visitable") || obj.get("visitable").getAsBoolean();
        ResourceLocation planetTexture = obj.has("textures") && obj.get("textures").isJsonObject()
                ? texture(obj.getAsJsonObject("textures"), "planet") : null;
        return new PlanetData(id, system, level, name, translatable, oxygen, temperature, distanceKm,
                systemDistanceLy, gravity, kind, parent, visitable, planetTexture);
    }

    @Nullable
    private static PlanetData parse(ResourceLocation jsonId, Resource resource) {
        try (InputStream in = resource.open()) {
            JsonObject obj = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .getAsJsonObject();
            String system = str(obj, "system", "unknown");
            String levelKey = str(obj, "level", "");
            if (levelKey.isBlank()) return null;
            ResourceLocation levelLoc = ResourceLocation.parse(levelKey);
            ResourceKey<Level> level = ResourceKey.create(Registries.DIMENSION, levelLoc);

            // 星球 id 取 json 文件名（去 planets/ 前缀与 .json 后缀）
            String path = jsonId.getPath();
            String fileName = path.substring(path.lastIndexOf('/') + 1, path.length() - 5);
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(jsonId.getNamespace(), fileName);

            String name = str(obj, "name", fileName);
            String translatable = str(obj, "translatable", "");
            boolean oxygen = obj.has("oxygen") && obj.get("oxygen").getAsBoolean();
            int temperature = obj.has("temperature") ? obj.get("temperature").getAsInt() : 0;
            long distanceKm = obj.has("distanceFromEarth") ? obj.get("distanceFromEarth").getAsLong() : 0L;
            long systemDistanceLy = obj.has("systemDistanceLy") ? obj.get("systemDistanceLy").getAsLong() : 0L;
            float gravity = obj.has("gravity") ? obj.get("gravity").getAsFloat() : 9.81f;

            // demo11：三级星图字段
            PlanetData.CelestialKind kind = PlanetData.CelestialKind.parse(str(obj, "kind", "planet"));
            String parentRaw = str(obj, "parent", "");
            ResourceLocation parent = parentRaw.isBlank() ? null : ResourceLocation.parse(parentRaw);
            boolean visitable = !obj.has("visitable") || obj.get("visitable").getAsBoolean();
            ResourceLocation planetTexture = obj.has("textures") && obj.get("textures").isJsonObject()
                    ? texture(obj.getAsJsonObject("textures"), "planet") : null;

            return new PlanetData(id, system, level, name, translatable, oxygen, temperature, distanceKm,
                    systemDistanceLy, gravity, kind, parent, visitable, planetTexture);
        } catch (Exception e) {
            LOGGER.warn("[EtBW4] Failed to parse planet json {}: {}", jsonId, e.toString());
            return null;
        }
    }

    @Nullable
    private static ResourceLocation texture(JsonObject textures, String key) {
        if (!textures.has(key) || textures.get(key).isJsonNull()) return null;
        String raw = textures.get(key).getAsString();
        return raw.isBlank() ? null : ResourceLocation.parse(raw);
    }

    private static String str(JsonObject obj, String key, String def) {
        return obj.has(key) && !obj.get(key).isJsonNull() ? obj.get(key).getAsString() : def;
    }

    public static List<PlanetData> planets() {
        return cache;
    }

    /** 按 id 查找星球。 */
    @Nullable
    public static PlanetData byId(ResourceLocation id) {
        for (PlanetData p : cache) {
            if (p.id().equals(id)) return p;
        }
        return null;
    }

    // ---------------------------------------------------------------- 三级星图查询

    /** 第一层：恒星系列表（按 system 字段聚合，按系内最近星球距离排序）。 */
    public static List<String> systems() {
        Set<String> names = new LinkedHashSet<>();
        for (PlanetData p : cache) names.add(p.system());
        List<String> out = new ArrayList<>(names);
        out.sort(Comparator.comparingLong(PlanetRegistry::minDistanceOf));
        return out;
    }

    private static long minDistanceOf(String system) {
        long min = Long.MAX_VALUE;
        for (PlanetData p : cache) {
            if (p.system().equals(system)) min = Math.min(min, p.distanceKm());
        }
        return min == Long.MAX_VALUE ? 0L : min;
    }

    /** 第二层：某恒星系下的行星列表（不含卫星），按距离排序。 */
    public static List<PlanetData> planetsOfSystem(String system) {
        List<PlanetData> out = new ArrayList<>();
        for (PlanetData p : cache) {
            if (p.system().equals(system) && !p.isMoon()) out.add(p);
        }
        return out;
    }

    /** 第三层：某行星的卫星列表，按距离排序。 */
    public static List<PlanetData> moonsOf(@Nullable ResourceLocation parentId) {
        if (parentId == null) return List.of();
        List<PlanetData> out = new ArrayList<>();
        for (PlanetData p : cache) {
            if (parentId.equals(p.parent())) out.add(p);
        }
        return out;
    }

    /** 该行星是否拥有卫星（决定双击是否可进入下一层）。 */
    public static boolean hasMoons(ResourceLocation planetId) {
        return !moonsOf(planetId).isEmpty();
    }

    /** 详情区伴随天体：卫星 → 母行星；行星 → 其首颗卫星（无则 null）。 */
    @Nullable
    public static PlanetData companionOf(PlanetData data) {
        if (data.isMoon()) return data.parent() == null ? null : byId(data.parent());
        List<PlanetData> moons = moonsOf(data.id());
        return moons.isEmpty() ? null : moons.get(0);
    }
}

package sfmod.etbw4.core;

import net.neoforged.fml.loading.FMLLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

/**
 * 整合包版本名（版本号规范：{@code demo<N>[.<小版本>] ↔ build 140+<N>}，
 * 当前 {@value #FALLBACK_VERSION} / build 14036；完整定义见开发文档
 * 「开发版本号定义规范」）：
 *
 * <ul>
 *   <li><b>版本名数据源</b>：{@code META-INF/neoforge.mods.toml} 的
 *       {@code [modproperties.etbw4_core]} 节 {@value #PROPERTY_KEY} 字段，
 *       由 {@link Etbw4CoreMod} 构造时经 {@code ModContainer#getModInfo()
 *       .getModProperties()} 读取并 {@link #bind(String)} 绑定
 *       （当前值 {@value #FALLBACK_VERSION}）；</li>
 *   <li><b>整合包覆盖</b>：游戏根目录存在 {@code etbw4_version.txt} 时，
 *       以文件内容为准（整合包方手动固定版本名，无需改模组）；</li>
 *   <li>文件缺失/为空，或其内容命中过期残留值（{@value #LEGACY_AUTO_VERSION}、
 *       {@value #LEGACY_FALLBACK_VERSIONS} 之一）时视为待迁移：改用绑定值并重写文件，
 *       旧版用户升级后不会残留旧版本名；</li>
 *   <li>终端左下角原样展示版本名（如 {@code demo21}）。</li>
 * </ul>
 */
public final class Etbw4Version {
    private static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    /** 游戏根目录下的整合包版本文件名。 */
    public static final String FILE_NAME = "etbw4_version.txt";

    /** mods.toml {@code [modproperties.etbw4_core]} 中承载版本名的键。 */
    public static final String PROPERTY_KEY = "etbw4_versionName";

    /** 当前构建的整合包版本名（与 mods.toml {@value #PROPERTY_KEY} 保持一致；
     *  仅在未能从 mods.toml 绑定时兜底）。 */
    public static final String FALLBACK_VERSION = "1.4.111.build_20261224_2";

    /** 更早构建自动写入的旧展示值；命中时迁移到当前版本名。 */
    private static final String LEGACY_AUTO_VERSION = "1.1.11";

    /** 历史默认版本名集合；命中任一值即视为过期残留，迁移到当前版本名，
     *  避免老用户升级后 {@code etbw4_version.txt} 残留旧名。
     *  （etbw4_demo11.1 = 上一规范期命名；demo15 ~ demo20 = 历史构建默认名） */
    private static final Set<String> LEGACY_FALLBACK_VERSIONS = Set.of("etbw4_demo11.1", "demo15", "demo16", "demo17", "demo18", "demo18.1", "demo18.2", "demo19", "demo19.1", "demo20", "demo21", "demo22", "demo23", "demo24", "demo25", "demo26", "demo27", "demo28", "demo29", "demo30", "demo31", "demo32", "demo33", "demo34", "demo34.1", "demo34.2", "demo34.3", "demo35", "demo36", "demo36.1", "demo36.2", "demo37.3");

    private static volatile String boundVersion;
    private static volatile boolean resolved = false;
    private static volatile String version = FALLBACK_VERSION;

    private Etbw4Version() {
    }

    /**
     * 绑定 mods.toml 中声明的版本名（由 {@link Etbw4CoreMod} 在模组构造阶段调用）。
     * 调用后若已解析过版本则失效缓存，按「文件覆盖 &gt; 绑定值 &gt; 兜底值」重新解析。
     */
    public static void bind(String versionName) {
        if (versionName == null || versionName.isBlank()) return;
        boundVersion = versionName.trim();
        resolved = false;
        LOGGER.debug("[EtBW4] Version name bound from mods.toml: {}", boundVersion);
    }

    /** 版本名（如 {@code demo21}）；首次调用时解析/生成版本文件。 */
    public static String get() {
        if (!resolved) resolve();
        return version;
    }

    /** 终端展示用全串（与 {@link #get()} 一致，原样展示版本名）。 */
    public static String display() {
        return get();
    }

    private static synchronized void resolve() {
        if (resolved) return;
        Path file = gameDir().resolve(FILE_NAME);
        String value = null;
        boolean fromFile = false;

        try {
            if (Files.isRegularFile(file)) {
                String raw = Files.readString(file, StandardCharsets.UTF_8).trim();
                // 非空且非过期残留值 → 整合包方手动指定，优先采用
                // （过期残留 = 旧构建自动值 1.1.11 或历史默认名 etbw4_demo11.1 / demo15 / demo16 / demo17 / demo18）
                if (!raw.isEmpty()
                        && !raw.equals(LEGACY_AUTO_VERSION)
                        && !LEGACY_FALLBACK_VERSIONS.contains(raw)) {
                    value = raw;
                    fromFile = true;
                }
            }
        } catch (IOException e) {
            LOGGER.warn("[EtBW4] Failed to read {}: {}", file, e.toString());
        }

        if (value == null) {
            // 无有效版本文件：使用 mods.toml 绑定值（缺失时兜底），并（重新）生成文件
            value = boundVersion != null ? boundVersion : FALLBACK_VERSION;
            try {
                Files.writeString(file, value + System.lineSeparator(), StandardCharsets.UTF_8);
                LOGGER.info("[EtBW4] Generated {} with modpack version {}", FILE_NAME, value);
            } catch (IOException e) {
                LOGGER.warn("[EtBW4] Failed to generate {} (display-only): {}", FILE_NAME, e.toString());
            }
        }

        version = value;
        resolved = true;
        LOGGER.info("[EtBW4] Modpack version {} (source: {})", version, fromFile ? FILE_NAME : "mods.toml " + PROPERTY_KEY);
    }

    /** 游戏运行目录（客户端/服务端通用）。 */
    private static Path gameDir() {
        return FMLLoader.getGamePath();
    }
}

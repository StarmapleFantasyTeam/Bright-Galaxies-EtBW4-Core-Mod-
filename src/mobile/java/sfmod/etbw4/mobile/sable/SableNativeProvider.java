package sfmod.etbw4.mobile.sable;

import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sfmod.etbw4.mobile.env.MobileEnv;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * 内置 Rapier 安卓原生桥（替代 SableBridge 的解压职责）：
 *
 * <p>Sable 的物理原生 {@code Rapier3D.loadLibrary} 原本从<b>运行目录</b>的
 * {@code .sable/natives/sable_rapier_*_linux.so} 加载。社区模组 SableBridge 2.2.x
 * 把它临时解压到 {@code java.io.tmpdir}（FCL 上即
 * {@code /data/user/0/com.tungsten.fcl/cache/fclauncher/}）——而 Android 系统会
 * 自动清掉这个内部缓存目录，导致 {@code Files.createTempFile} 抛
 * {@code NoSuchFileException}，被误判成"资源包错误"卡在 Loading。</p>
 *
 * <p>本类改为：把 4 个 ABI 的安卓版 {@code .so} <b>直接内置进 etbw4_mobile jar</b>
 * （{@code /natives/sablebridge/}），安卓端<b>按需解压到运行目录的
 * {@code .sable/natives/}</b>（仅在文件缺失或大小不符时解压，即"缺才获取，
 * 不手动删则永不重取"），随后由 {@code MixinRapier3D} 直接 {@code System.load}。
 * 该目录是整合包/实例目录的一部分，不被系统作为缓存清理，从而根治卡死。</p>
 *
 * <p>若用户仍保留 SableBridge，{@code MixinRapier3D} 会自动让位（不取消 Sable
 * 的原生加载），二者安全共存；移除 SableBridge 后由本模组完全接管。</p>
 */
public final class SableNativeProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(SableNativeProvider.class);

    /** 运行目录下的 Sable 原生目录（与 Sable / SableBridge 约定一致）。 */
    private static final String SABLE_NATIVES_REL = ".sable/natives";

    /** jar 内置原生资源根路径。 */
    private static final String RES_ROOT = "/natives/sablebridge/";

    /** ABI → {内置资源名, 落地文件名(Sable 约定), 期望字节数(完整性校验)}。 */
    private enum Abi {
        ARM64("arm64-v8a", "SableRapier_Android_arm64-v8a.so",
                "sable_rapier_aarch64_linux.so", 2_214_640),
        ARM32("armeabi-v7a", "SableRapier_Android_armeabi-v7a.so",
                "sable_rapier_arm32_linux.so", 1_699_820),
        X86_64("x86_64", "SableRapier_Android_x86_64.so",
                "sable_rapier_x86_64_linux.so", 2_314_016),
        X86("x86", "SableRapier_Android_x86.so",
                "sable_rapier_x86_linux.so", 2_392_728);

        final String abi;
        final String resource;
        final String target;
        final long size;

        Abi(String abi, String resource, String target, long size) {
            this.abi = abi;
            this.resource = resource;
            this.target = target;
            this.size = size;
        }

        static Abi fromDevice() {
            String d = MobileEnv.deviceAbi();
            for (Abi a : values()) if (a.abi.equals(d)) return a;
            return null;
        }
    }

    private static volatile String resolvedPath;
    private static volatile String privatePath;
    private static final Object LOCK = new Object();

    private SableNativeProvider() {
    }

    /**
     * 返回设备对应安卓原生库的绝对路径；必要时从 jar 解压。
     * <b>按安卓版本自适应</b>（{@code MobileEnv.androidSdk()}）：
     *
     * <ul>
     *   <li><b>主路径（全版本通用）</b>：解压到 {@code <游戏目录>/.sable/natives/}
     *       （实例/内部存储）——Android 10+ 的链接器命名空间允许 dlopen
     *       应用私有路径，且该目录不属"缓存"、不被系统清理；</li>
     *   <li><b>兜底（仅 API &lt; 29）</b>：主路径创建/解压失败时退回
     *       {@code java.io.tmpdir}——Android 9 及以下无命名空间限制，任意路径
     *       均可 dlopen；API ≥ 29 时 tmpdir（外部可清缓存）既可能被清理、
     *       也可能不可 dlopen，<b>不做</b>无意义兜底，直接给出明确诊断；</li>
     *   <li>API 级别未知（0）按新版本保守处理（无 tmpdir 兜底）。</li>
     * </ul>
     *
     * @return 绝对路径字符串，或 {@code null}（未知架构 / 全部策略失败）
     */
    public static String ensureNative() {
        if (!MobileEnv.isAndroid()) return null;
        Abi abi = Abi.fromDevice();
        if (abi == null) {
            LOGGER.warn("[EtBW4 Mobile] 未知设备 ABI，无法提供内置 Rapier 安卓原生: {}",
                    MobileEnv.deviceAbi());
            return null;
        }
        String cached = resolvedPath;
        if (cached != null && Files.exists(Paths.get(cached))) return cached;

        synchronized (LOCK) {
            if (resolvedPath != null && Files.exists(Paths.get(resolvedPath))) {
                return resolvedPath;
            }
            int sdk = MobileEnv.androidSdk();
            // 主路径：游戏（实例）目录
            String main = tryExtract(abi, gameDir().resolve(SABLE_NATIVES_REL));
            if (main != null) {
                LOGGER.info("[EtBW4 Mobile] 原生策略: 游戏目录 (sdk={} launcher={}) -> {}",
                        sdk, MobileEnv.launcherType(), main);
                resolvedPath = main;
                return main;
            }
            // 版本自适应兜底：仅 Android 9 及以下（无链接器命名空间限制）
            if (sdk > 0 && sdk < 29) {
                String fallback = tryExtract(abi, tmpDir().resolve("etbw4_sable_natives"));
                if (fallback != null) {
                    LOGGER.info("[EtBW4 Mobile] 原生策略: tmpdir 兜底 (sdk={} < 29 无命名空间限制) -> {}",
                            sdk, fallback);
                    resolvedPath = fallback;
                    return fallback;
                }
            }
            LOGGER.error("[EtBW4 Mobile] 内置 Rapier 原生全部策略失败 (sdk={} launcher={})。"
                            + "API>=29 时请确认实例目录位于内部存储（应用私有目录），"
                            + "外部共享存储的实例目录不可 dlopen；仅 API<29 会启用 tmpdir 兜底。",
                    sdk, MobileEnv.launcherType());
            return null;
        }
    }

    /**
     * <b>运行时降级</b>（demo20.1）：主路径 {@link #ensureNative()} 的 .so 若
     * {@code System.load} 失败（典型：实例目录位于 /storage/emulated/0 公共存储，
     * Android 10+ 链接器命名空间拒绝 dlopen），改从<b>应用私有目录</b>解压加载——
     * {@code /data/user/0/<启动器>/...} 恒在命名空间允许列表内，任何实例布局都可用。
     *
     * <p>不预设 API 级别：加载失败是运行时事实，降级与否由实际报错决定。</p>
     *
     * @return 应用私有目录中已解压原生的绝对路径，或 {@code null}（全部失败）
     */
    public static String ensurePrivateNative() {
        if (!MobileEnv.isAndroid()) return null;
        Abi abi = Abi.fromDevice();
        if (abi == null) return null;
        synchronized (LOCK) {
            if (privatePath != null && Files.exists(Paths.get(privatePath))) {
                return privatePath;
            }
            for (Path dir : privateCandidates()) {
                String p = tryExtract(abi, dir.resolve("etbw4_sable_natives"));
                if (p != null) {
                    LOGGER.info("[EtBW4 Mobile] 原生策略: 应用私有目录降级 (launcher={}) -> {}",
                            MobileEnv.launcherType(), p);
                    privatePath = p;
                    return p;
                }
            }
            LOGGER.error("[EtBW4 Mobile] 应用私有目录降级失败：无可用私有目录（tmpdir={}）",
                    System.getProperty("java.io.tmpdir"));
            return null;
        }
    }

    /**
     * 应用私有目录候选（FCL / 通用包名布局；取第一个可创建者）。
     *
     * <p><b>优先用 {@code files} 目录</b>而非 {@code cache}：{@code cache} 会被
     * 系统/手机管家在存储空间紧张时自动清理，把 Rapier 原生放在那里会被删掉、
     * 下次启动被迫重新解压；{@code files} 是应用私有持久存储，不被缓存清理命中，
     * 最契合"缺才获取、不删则永不重取"的约定。{@code cache} 仅作为最后兜底。</p>
     */
    private static java.util.List<Path> privateCandidates() {
        java.util.List<Path> out = new java.util.ArrayList<>();
        String tmp = System.getProperty("java.io.tmpdir", "");
        // 与 tmpdir 同包的 files 目录（不被缓存清理）
        if (tmp.contains("com.tungsten.fcl")) {
            out.add(Paths.get(tmp.replace("/cache/", "/files/")).resolve("etbw4_sable_natives"));
        }
        // 显式已知启动器的 files 目录（持久、不被管家清缓存）
        out.add(Paths.get("/data/user/0/com.tungsten.fcl/files/etbw4_sable_natives"));
        out.add(Paths.get("/data/data/com.tungsten.fcl/files/etbw4_sable_natives"));
        out.add(Paths.get("/data/user/0/com.kdroid.fcl/files/etbw4_sable_natives"));
        out.add(Paths.get("/data/user/0/com.github.tungstend.fcl/files/etbw4_sable_natives"));
        // 最后兜底：cache（可能被清理），仅当 files 均不可用时尝试
        out.add(Paths.get("/data/user/0/com.tungsten.fcl/cache/etbw4_sable_natives"));
        if (!tmp.isBlank()) out.add(Paths.get(tmp).resolve("etbw4_sable_natives"));
        return out;
    }

    /** 在指定目录尝试解压（缺/校验不符才写），成功返回绝对路径，失败返回 null。 */
    private static String tryExtract(Abi abi, Path dir) {
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            LOGGER.warn("[EtBW4 Mobile] 创建原生目录失败: {}", dir);
            return null;
        }
        Path target = dir.resolve(abi.target);
        try {
            boolean needExtract = !Files.exists(target) || Files.size(target) != abi.size;
            if (needExtract) {
                extract(abi, target);
                LOGGER.info("[EtBW4 Mobile] 已内置解压 Rapier 安卓原生 {} -> {} ({} B)",
                        abi.resource, target, abi.size);
            } else {
                LOGGER.info("[EtBW4 Mobile] 复用已存在的 Rapier 安卓原生: {}", target);
            }
            return target.toAbsolutePath().toString();
        } catch (IOException e) {
            LOGGER.warn("[EtBW4 Mobile] 解压/校验 Rapier 安卓原生失败: {}", target);
            return null;
        }
    }

    private static void extract(Abi abi, Path target) throws IOException {
        String res = RES_ROOT + abi.resource;
        try (InputStream in = SableNativeProvider.class.getResourceAsStream(res)) {
            if (in == null) {
                throw new IOException("jar 内置原生资源缺失: " + res);
            }
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /** 游戏/运行目录（整合包实例目录）；降级到 JVM 工作目录。 */
    private static Path gameDir() {
        try {
            return FMLPaths.GAMEDIR.get();
        } catch (Throwable t) {
            try {
                return Paths.get("").toAbsolutePath();
            } catch (Throwable ignored) {
                return Paths.get(".");
            }
        }
    }

    /** JVM 临时目录（兜底路径用，仅 API < 29 启用）。 */
    private static Path tmpDir() {
        return Paths.get(System.getProperty("java.io.tmpdir", "."));
    }
}

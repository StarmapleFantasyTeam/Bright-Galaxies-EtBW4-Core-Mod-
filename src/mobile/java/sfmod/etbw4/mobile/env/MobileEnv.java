package sfmod.etbw4.mobile.env;

import org.lwjgl.opengl.GL11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 移动端环境检测（参考 SableBridge 2.2.x 的多重检测手法）：
 *
 * <ul>
 *   <li><b>Android 判定</b>：{@code android.os.Build} 类可加载（FCL/Pojav 的
 *       ART 宿主环境必然存在）→ 权威判定；其次 {@code ro.product.*} 系统属性
 *       （Android 系统属性会注入 JVM properties）；再次 Linux + ARM 架构兜底；</li>
 *   <li><b>GPU 渲染器识别</b>：{@code GL_RENDERER} 字符串惰性读取（需 GL 上下文，
 *       客户端指令执行时必然在渲染线程），识别 gl4es / zink / angle / llvmpipe
 *       等翻译层标记——PostChain（core GLSL 150）在 gl4es / ANGLE 翻译层下
 *       兼容性差且开销大，这正是本分支默认关闭 PostChain 的依据；</li>
 *   <li>检测全部防御式，任何异常按"非移动端"处理，绝不影响桌面端。</li>
 * </ul>
 */
public final class MobileEnv {

    private static final Logger LOGGER = LoggerFactory.getLogger(MobileEnv.class);

    private static volatile Boolean androidCache;
    private static volatile String rendererCache;
    private static volatile Integer sdkCache;
    private static volatile String launcherCache;

    private MobileEnv() {
    }

    /** Android 宿主判定（FCL / Pojav 等启动器）。 */
    public static boolean isAndroid() {
        Boolean cached = androidCache;
        if (cached != null) return cached;
        boolean android = detectAndroid();
        androidCache = android;
        return android;
    }

    /** 是否移动端（当前仅 Android 一类；桌面恒 false）。 */
    public static boolean isMobile() {
        return isAndroid();
    }

    /** 设备 ABI 归一化（对应 SableBridge natives 目录命名）。 */
    public static String deviceAbi() {
        String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        if (arch.contains("aarch64") || arch.contains("arm64")) return "arm64-v8a";
        if (arch.contains("x86_64") || arch.contains("amd64")) return "x86_64";
        if (arch.contains("x86") || arch.contains("i686")) return "x86";
        if (arch.contains("arm")) return "armeabi-v7a";
        return arch.isEmpty() ? "unknown" : arch;
    }

    /** GPU 渲染器字符串（惰性，GL 上下文未就绪时返回 null）。 */
    public static String gpuRenderer() {
        String cached = rendererCache;
        if (cached != null) return cached;
        try {
            // 客户端指令 / HUD 渲染均在渲染线程调用，GL 上下文必然可用
            String r = GL11.glGetString(GL11.GL_RENDERER);
            if (r != null) rendererCache = r;
            return r;
        } catch (Throwable t) {
            return null;
        }
    }

    /** 翻译层 / 软渲染标记列表（gl4es、zink、angle、llvmpipe…）。 */
    public static List<String> gpuFlags() {
        List<String> flags = new ArrayList<>();
        String r = gpuRenderer();
        if (r == null) return flags;
        String lr = r.toLowerCase(Locale.ROOT);
        if (lr.contains("gl4es")) flags.add("gl4es");
        if (lr.contains("zink")) flags.add("zink");
        if (lr.contains("angle")) flags.add("angle");
        if (lr.contains("llvmpipe") || lr.contains("softpipe")) flags.add("software");
        if (lr.contains("pojav")) flags.add("pojav");
        if (lr.contains("virgl")) flags.add("virgl");
        return flags;
    }

    /** FCL 启动器版本（若启动器注入了相关属性）。 */
    public static String launcherHint() {
        String[] keys = {"fcl.version", "foldcraftlauncher.version", "pojav.version",
                "zalith.version", "boat.version"};
        for (String k : keys) {
            String v = System.getProperty(k);
            if (v != null && !v.isBlank()) return k + "=" + v;
        }
        return "";
    }

    /**
     * 安卓 API 级别（尽力探测；{@code 0} = 未知）。
     * 探测顺序：启动器注入的系统属性 → {@code /system/build.prop}（世界可读）→
     * {@code os.version} 内核串中的 {@code androidNN} 标记映射。全部防御式。
     */
    public static int androidSdk() {
        Integer c = sdkCache;
        if (c != null) return c;
        int v = detectSdk();
        sdkCache = v;
        return v;
    }

    /** 启动器类型归一化：{@code FCL} / {@code Pojav} / {@code Boat} / {@code unknown}。 */
    public static String launcherType() {
        String c = launcherCache;
        if (c != null) return c;
        String t = detectLauncher();
        launcherCache = t;
        return t;
    }

    // ------------------------------------------------------------------

    private static int detectSdk() {
        try {
            // 1) 启动器注入的安卓系统属性（部分启动器会透传 ro.* 属性）
            for (String k : new String[]{"ro.build.version.sdk", "android.build.version.sdk"}) {
                int v = parseIntSafe(System.getProperty(k));
                if (v > 0) return v;
            }
            // 2) /system/build.prop（世界可读，SELinux 一般允许读 system 分区）
            for (String f : new String[]{"/system/build.prop"}) {
                Path p = Paths.get(f);
                if (!Files.isReadable(p)) continue;
                for (String line : Files.readAllLines(p)) {
                    if (line.startsWith("ro.build.version.sdk=")) {
                        int v = parseIntSafe(line.substring(line.indexOf('=') + 1));
                        if (v > 0) return v;
                    }
                }
            }
            // 3) 内核版本串（如 5.10.101-android13-...）映射 API 级别
            java.util.regex.Matcher m = java.util.regex.Pattern
                    .compile("android(\\d+)")
                    .matcher(System.getProperty("os.version", "").toLowerCase(Locale.ROOT));
            if (m.find()) return versionToApi(parseIntSafe(m.group(1)));
        } catch (Throwable ignored) {
            // 任何异常按未知处理
        }
        return 0;
    }

    /** 安卓版本号 → API 级别（10=29 / 11=30 / 12=31 / 13=33 / 14=34 / 15=35 / 16=36）。 */
    private static int versionToApi(int v) {
        if (v <= 0) return 0;
        return switch (v) {
            case 16 -> 36;
            case 15 -> 35;
            case 14 -> 34;
            case 13 -> 33;
            case 12 -> 31;
            case 11 -> 30;
            case 10 -> 29;
            default -> v < 10 ? 19 + v : 0; // 9→28, 8→27, …
        };
    }

    private static int parseIntSafe(String s) {
        if (s == null) return -1;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String detectLauncher() {
        String hint = launcherHint().toLowerCase(Locale.ROOT);
        if (hint.contains("fcl") || hint.contains("fold")) return "FCL";
        if (hint.contains("pojav")) return "Pojav";
        if (hint.contains("zalith") || hint.contains("boat")) return "Boat";
        // tmpdir 启发式：安卓启动器的 java.io.tmpdir 含自身应用包名/缓存路径
        String tmp = System.getProperty("java.io.tmpdir", "").toLowerCase(Locale.ROOT);
        if (tmp.contains("tungsten.fcl")) return "FCL";
        if (tmp.contains("kdt.pojavlaunch")) return "Pojav";
        if (tmp.contains("zalith") || tmp.contains("boat")) return "Boat";
        return "unknown";
    }

    private static boolean detectAndroid() {
        try {
            // 权威判定：ART 宿主环境必有 android.os.Build（FCL/Pojav 启动的 JVM）
            Class.forName("android.os.Build", false, MobileEnv.class.getClassLoader());
            return true;
        } catch (Throwable ignored) {
            // 非 ART 宿主，继续属性判定
        }
        try {
            // Android 系统属性注入判定
            if (System.getProperty("ro.product.model") != null) return true;
            if (System.getProperty("ro.build.version.release") != null) return true;
            String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
            return os.contains("linux") && (arch.contains("arm") || arch.contains("aarch64"))
                    && System.getProperty("sun.desktop") == null;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 启动期诊断输出（移动端或开启诊断配置时）。 */
    public static void logDiagnostics() {
        try {
            boolean mobile = isMobile();
            boolean verbose = sfmod.etbw4.mobile.config.Etbw4MobileConfig.LOG_DIAGNOSTICS.get();
            if (!mobile && !verbose) return;
            LoggerFactory.getLogger(MobileEnv.class).info(
                    "[EtBW4 Mobile] env: mobile={} abi={} launcher={} sdk={} (API 0=未知; GPU renderer 读取延迟到首次指令/状态查询)",
                    mobile, deviceAbi(), launcherType(), androidSdk());
        } catch (Throwable ignored) {
            // 配置未加载等场景静默
        }
    }
}

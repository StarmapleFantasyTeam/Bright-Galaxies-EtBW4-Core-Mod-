package sfmod.etbw4.core.client;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 全息面板配色（V7.2 §14.10）：面板底 / 边框光晕 / 扫描线按"目标分类色"派生，
 * 文字 / 图标固定高对比（白 / 浅灰）保证可读性。
 *
 * <ul>
 *   <li>{@link #block()}：方块信息面板的原有蓝系（与 {@code ProgressToastManager} 一致）；</li>
 *   <li>{@link #forColor(int)}：由 24-bit 分类色（0xRRGGBB）派生一套着色并缓存，
 *       实体扫描模式按命中实体的分类色取用。</li>
 * </ul>
 *
 * <p>派生规则：背景 = 深青黑底向分类色按 0.30 混合（保持暗底可读性）；边框 / 顶部亮条
 * / 扫描线直接取分类色（不同 alpha）；文字保持亮白 / 浅灰，绝不随分类色变化。</p>
 */
public final class HoloPalette {

    /** 面板底（半透明）。 */
    public final int bg;
    /** 顶部亮条。 */
    public final int topBar;
    /** 外描边 / 边框光晕。 */
    public final int edge;
    /** 扫描线。 */
    public final int scan;
    /** 标题文字（高对比亮白）。 */
    public final int title;
    /** 副文 / 数值（高对比浅灰）。 */
    public final int sub;

    private HoloPalette(int bg, int topBar, int edge, int scan, int title, int sub) {
        this.bg = bg;
        this.topBar = topBar;
        this.edge = edge;
        this.scan = scan;
        this.title = title;
        this.sub = sub;
    }

    // —— 方块信息面板：原有蓝系（alpha 0xCC，与历史一致）——
    private static final HoloPalette BLOCK = new HoloPalette(
            0xCC0A1A2A, 0xCC3AE8FF, 0xCC2BB8D9, 0x9933E0FF, 0xCCB8F6FF, 0x9960A8C0);

    /** 方块信息面板配色（蓝系，实体扫描关闭时实体也回落此套）。 */
    public static HoloPalette block() {
        return BLOCK;
    }

    private static final Map<Integer, HoloPalette> CACHE = new ConcurrentHashMap<>();

    /**
     * 由 24-bit 分类色（0xRRGGBB）派生并缓存一套面板着色。
     *
     * @param rgb 0xRRGGBB（不含 alpha）
     */
    public static HoloPalette forColor(int rgb) {
        return CACHE.computeIfAbsent(rgb & 0x00FFFFFF, HoloPalette::derive);
    }

    private static HoloPalette derive(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;

        // 背景：深青黑 (0x0A1A2A) 向分类色混合 0.30，保持暗底
        int dbR = 0x0A, dbG = 0x1A, dbB = 0x2A;
        int dr = (int) (dbR + (r - dbR) * 0.30);
        int dg = (int) (dbG + (g - dbG) * 0.30);
        int db = (int) (dbB + (b - dbB) * 0.30);
        int bg = 0xCC000000 | ((clamp(dr) << 16) | (clamp(dg) << 8) | clamp(db));

        // 边框 / 顶部亮条 / 扫描线：直接取分类色（不同 alpha）
        int edge = 0xCC000000 | rgb;
        int topBar = 0xCC000000 | ((clamp((int) (r * 1.3)) << 16)
                | (clamp((int) (g * 1.3)) << 8) | clamp((int) (b * 1.3)));
        int scan = 0x99000000 | rgb;

        // 文字固定高对比
        int title = 0xCCFFFFFF;
        int sub = 0xCCB8C8D0;

        return new HoloPalette(bg, topBar, edge, scan, title, sub);
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}

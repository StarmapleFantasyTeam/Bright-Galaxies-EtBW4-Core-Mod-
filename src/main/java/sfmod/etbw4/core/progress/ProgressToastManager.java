package sfmod.etbw4.core.progress;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.client.HoloAnimPolicy;
import sfmod.etbw4.core.config.Etbw4ClientConfig;
import sfmod.etbw4.core.client.UiStyleHandoff;
import sfmod.etbw4.core.registry.ModSounds;

import java.util.ArrayDeque;

/**
 * 自研进度弹窗（§8）：本模组内置 HUD 弹窗，替代 FancyToast 联动。
 *
 * <p><b>全息面板样式</b>（屏幕正上方居中，整体 80% 不透明度）：
 * <ul>
 *   <li>切角八边形面板 + 顶部亮条 + 内外双描边 + 四角 L 形括号（HUD 取景框感）；</li>
 *   <li>持续运行的<b>扫描线</b>（亮线 + 渐隐拖尾，约 3 秒一轮）；</li>
 *   <li>入场：从屏幕上方滑入（ease-out cubic）+ 淡入；</li>
 *   <li>倒计时进度条（Steam 成就框样式，分段式）：进度 = 面板剩余显示时长，
 *       剩余段靠右、从右向左逐段倒走，倒完即结束；</li>
 *   <li>结束：先<b>信号中断</b>（随机水平抖动 + 亮度跳变 + 横向撕裂线），
 *       再从中线<b>收缩</b>消失（ease-in cubic）；</li>
 *   <li>过场 CG 期间始终隐藏（{@code JumpCinematic.isActive()}）。</li>
 * </ul>
 *
 * <p><b>demo19.1</b>：呈现方式改由客户端配置 <b>holographic_fancy_toast</b>
 * （Holographic Fancy Toast）定义——true=全息面板（默认），false=原版 vanilla 风格
 * toast；可经 {@code /etbw4 fancy_toast true|false} 快速切换（无需作弊，同步写配置）。</p>
 *
 * <p><b>V7.2 §14.11 成就队列化</b>：多个成就连续 / 同时完成不再各弹一个、也不互相顶掉，
 * 而是<b>共享一块面板</b>——入场 / 折叠各只做一次，条目间只换内容（进度条收缩 +
 * 成就信息渐隐，UI 骨架不收起），队列清空后进入空闲宽限期，渐隐结束仍无新成就才
 * 触发一次折叠动画隐藏，宽限期内插播新成就则取消折叠直接续播。状态机见 {@link Phase}。</p>
 */
@EventBusSubscriber(modid = Etbw4Core.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class ProgressToastManager {

    // —— 面板几何（GUI scaled px）——
    private static final int W = 240, H = 46, CUT = 10, TOP = 12;

    // —— 全息色系（80% 不透明度 = alpha 0xCC）——
    private static final int COL_BG = 0xCC0A1A2A;      // 面板底（深青黑）
    private static final int COL_TOP_BAR = 0xCC3AE8FF; // 顶部亮条
    private static final int COL_EDGE = 0xCC2BB8D9;    // 外描边
    private static final int COL_EDGE_IN = 0x663A9AB8; // 内描边（40%）
    private static final int COL_BRACKET = 0xCC7CF9FF; // 四角 L 括号
    private static final int COL_SCAN = 0x9933E0FF;    // 扫描线（60%）
    private static final int COL_TITLE = 0xCCB8F6FF;   // 标题（亮青白）
    private static final int COL_SUB = 0x9960A8C0;     // 副文/百分比（60%）
    private static final int COL_BAR_BG = 0x66081A2C;  // 进度条底槽
    private static final int COL_BAR_FG = 0xCC3AE8FF;  // 进度条剩余段
    private static final int COL_DIA = 0xCC7CF9FF;     // 装饰菱形/刻度

    // —— 倒计时进度条（分段式）——
    private static final int SEG_W = 3, SEG_GAP = 1, SEG_COUNT = 52;
    private static final float SCAN_PERIOD = 60f;      // 扫描线周期（帧相位）

    /** 一条弹窗条目（成就名 + 类型文案 + 变体 + 停留时长）。 */
    private record AdvEntry(Component name, Component type, Variant variant, int stay) {
    }

    /**
     * 弹窗变体（demo36.1 起按成就类型分流）：
     * <ul>
     *   <li>{@link #NORMAL}：普通进度提示（机械门绑定 / 跃迁提示等，非成就），
     *       沿用 {@code toast_stay_ticks}，无提示音；</li>
     *   <li>{@link #TASK_GOAL}：TASK / GOAL 普通成就，6 秒（可配置）+ 专属
     *       {@code achievement_task} 音效；</li>
     *   <li>{@link #CHALLENGE}：挑战级成就，10 秒 + 原 {@code achievement} 音效；</li>
     *   <li>{@link #ARRIVAL}：抵达星球，10 秒 + 原 {@code achievement} 音效。</li>
     * </ul>
     * 后三类各自把停留时长写入 {@link AdvEntry#stay()}，进度条严格按该值倒走，
     * 因此不同变体 / 配置值下进度条速度自动匹配显示时长。
     */
    private enum Variant {
        NORMAL, TASK_GOAL, CHALLENGE, ARRIVAL
    }

    /** 挑战级成就 / 抵达星球弹窗的展示时长（秒 → tick，10 秒，保持不变）。 */
    private static final int LONG_STAY_TICKS = 200;

    /** 面板级生命周期阶段（与单条条目解耦）。 */
    private enum Phase {
        /** 无活动。 */
        HIDDEN,
        /** 整批首次滑入 + 淡入。 */
        ENTER,
        /** 显示当前条目（进度条自然倒走）。 */
        SHOW,
        /** 切到下一条：信息渐隐 + 进度条收缩，骨架不动。 */
        SWITCH_OUT,
        /** 取下一条：信息渐显 + 进度条充满，骨架不动。 */
        SWITCH_IN,
        /** 队列已空：信息渐隐 + 进度条收缩，骨架不动。 */
        IDLE_FADE,
        /** 空闲宽限期：静默等待，期间可插播新成就。 */
        GRACE,
        /** 整批折叠：信号中断（仅 FULL）+ 中线收缩。 */
        COLLAPSE
    }

    // —— 队列与状态 ——
    private static final ArrayDeque<AdvEntry> QUEUE = new ArrayDeque<>();
    private static AdvEntry current;
    private static Phase phase = Phase.HIDDEN;
    private static long panelStartTick;   // ENTER 起点
    private static long itemStartTick;    // 当前条目 SHOW 起点
    private static long transStartTick;   // SWITCH_OUT/IN/IDLE_FADE/COLLAPSE 起点
    private static long graceStartTick;   // GRACE 起点
    private static float infoAlpha = 0f;  // 仅乘文本（渐隐但 UI 不收起的关键）
    private static float scanPhase;
    /** 当前条目是否已播放过专属提示音（避免 SHOW 期间重复播放）。 */
    private static boolean soundPlayedForCurrent = false;

    private ProgressToastManager() {
    }

    // ------------------------------------------------------------------ API

    /** 触发一次进度弹窗（无参数标题）。 */
    public static void show(String titleKey) {
        show(titleKey, "");
    }

    /**
     * 全息成就面板（demo20.1 → V7.2 队列化 → demo36.1 成就类型分流）：
     * 原版成就 toast 被 ToastComponentMixin 拦截后由此呈现。
     * 标题=成就名，副标题=类型文案（任务/目标/挑战）。
     * <ul>
     *   <li>TASK / GOAL → {@link Variant#TASK_GOAL}：{@code toast_task_stay_ticks}
     *       （默认 6 秒）+ {@code achievement_task} 专属音效；</li>
     *   <li>CHALLENGE → {@link Variant#CHALLENGE}：10 秒 + 原 {@code achievement} 音效；</li>
     * </ul>
     * 仅入队，由状态机依次播放；多成就共享一块面板。
     */
    public static void showAdvancement(Component name, Component typeLabel, AdvancementType type) {
        boolean challenge = type == AdvancementType.CHALLENGE;
        Variant variant = challenge ? Variant.CHALLENGE : Variant.TASK_GOAL;
        int stay = challenge ? LONG_STAY_TICKS : Etbw4ClientConfig.toastTaskStayTicks();
        enqueue(new AdvEntry(name, typeLabel, variant, stay));
    }

    /**
     * 抵达星球弹窗（demo36 / V7.2 §14.11）：与成就共享同一块全息面板，
     * 使用 etbw4 专属成就音效并延长展示至 10 秒（保持不变，区别于 task/goal）。
     */
    public static void showArrival(String titleKey, String arg) {
        Component title = (arg == null || arg.isEmpty())
                ? Component.translatable(titleKey)
                : Component.translatable(titleKey, arg);
        enqueue(new AdvEntry(title, null, Variant.ARRIVAL, LONG_STAY_TICKS));
    }

    /** 入队一条成就；仅在面板隐藏（HIDDEN）时启动 ENTER，否则继续续播。 */
    private static void enqueue(AdvEntry entry) {
        if (!Etbw4ClientConfig.toastQueueEnabled()) {
            // 回退旧行为：后来的顶掉前一个（直接覆盖 current 并立即 SHOW）
            current = entry;
            soundPlayedForCurrent = false;
            if (phase == Phase.HIDDEN) {
                phase = Phase.ENTER;
                panelStartTick = itemStartTick = now();
            } else {
                itemStartTick = now(); // 仍在播：重置当前条目计时
            }
            return;
        }
        int max = Etbw4ClientConfig.toastQueueMax();
        while (QUEUE.size() >= max) {
            QUEUE.pollFirst(); // 超出上限丢最旧
        }
        QUEUE.addLast(entry);
        Minecraft mc = Minecraft.getInstance();
        if (phase == Phase.HIDDEN) {
            current = QUEUE.pollFirst();
            soundPlayedForCurrent = false;
            phase = Phase.ENTER;
            panelStartTick = itemStartTick = mc.level == null ? 0 : mc.level.getGameTime();
        } else if (phase == Phase.GRACE) {
            // 宽限期内插播：取消折叠，直接续播（不重播滑入）
            current = QUEUE.pollFirst();
            soundPlayedForCurrent = false;
            phase = Phase.SWITCH_IN;
            transStartTick = itemStartTick = mc.level == null ? 0 : mc.level.getGameTime();
        }
        // SHOW / SWITCH_* / IDLE_FADE / COLLAPSE / ENTER 期间：仅入队，续播逻辑在 advance()
    }

    /**
     * 触发一次普通进度弹窗（demo19：机械门绑定 / 跃迁提示等，非成就）。
     * 不入成就队列——清除队列并以单条即时呈现（单次即时，避免被压在成就队列后）。
     */
    public static void show(String titleKey, String arg) {
        Minecraft mc = Minecraft.getInstance();
        Component title = (arg == null || arg.isEmpty())
                ? Component.translatable(titleKey)
                : Component.translatable(titleKey, arg);

        if (!Etbw4ClientConfig.holoFancyToast()) {
            // 原版模式（Holographic Fancy Toast = false）：vanilla 风格 toast（右上角）
            mc.getToasts().addToast(new VanillaProgressToast(title));
            return;
        }

        // 普通提示：清队列、单条即时显示（会打断正在播的成就批次，频率极低）
        QUEUE.clear();
        current = new AdvEntry(title, null, Variant.NORMAL, defaultStayTicks());
        soundPlayedForCurrent = false;
        phase = Phase.ENTER;
        panelStartTick = itemStartTick = mc.level == null ? 0 : mc.level.getGameTime();
    }

    /** 配置读取（防御式）：COMMON 配置未加载/异常时回退默认值，绝不抛出。 */
    private static int[] toastTimings() {
        try {
            return new int[]{
                    Etbw4ClientConfig.TOAST_STAY_TICKS.get(),
                    Etbw4ClientConfig.TOAST_ANIM_TICKS.get(),
                    Etbw4ClientConfig.TOAST_GLITCH_TICKS.get()
            };
        } catch (Exception e) {
            return new int[]{100, 10, 8};
        }
    }

    /** 普通条目（任务/目标/机械门提示）的默认展示时长（tick）。 */
    private static int defaultStayTicks() {
        return toastTimings()[0];
    }

    /**
     * 一条目进入 SHOW 时触发（每条目仅一次）：按变体分流提示音。
     * TASK_GOAL → achievement_task（独立开关）；CHALLENGE / ARRIVAL → 原 achievement；
     * NORMAL（普通进度提示）→ 静默。
     */
    private static void onShowStart() {
        if (current == null || soundPlayedForCurrent) return;
        switch (current.variant()) {
            case TASK_GOAL -> {
                if (Etbw4ClientConfig.taskGoalSoundEnabled()) playSound(ModSounds.ACHIEVEMENT_TASK.get());
                soundPlayedForCurrent = true;
            }
            case CHALLENGE, ARRIVAL -> {
                if (Etbw4ClientConfig.achievementSoundEnabled()) playSound(ModSounds.ACHIEVEMENT.get());
                soundPlayedForCurrent = true;
            }
            case NORMAL -> soundPlayedForCurrent = true; // 普通进度提示无音效，标记避免重复判定
        }
    }

    /** 播放一个已注册 UI 音效（受调用方开关控制，零依赖兜底）。 */
    private static void playSound(net.minecraft.sounds.SoundEvent event) {
        try {
            Minecraft.getInstance().getSoundManager()
                    .play(net.minecraft.client.resources.sounds.SimpleSoundInstance
                            .forUI(event, 1.0f));
        } catch (Exception ignored) {
            // 任何异常都不影响弹窗本身
        }
    }

    /** 当前维度游戏时间（防御式；无 level 时回退 0）。 */
    private static long now() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level == null ? 0 : mc.level.getGameTime();
    }

    // ------------------------------------------------------------------ 状态机

    /** 依据经过时间推进面板级状态机（不含绘制）。 */
    private static void advance(long now, int animTicks, int stayTicks, int switchTicks,
                                int graceTicks, int glitchTicks, boolean instant) {
        // instant（移动端）：所有过渡时长视为 0，状态立即跃迁
        int a = instant ? 0 : animTicks;
        int s = instant ? 0 : switchTicks;
        int g = instant ? 0 : graceTicks;

        switch (phase) {
            case HIDDEN -> { /* 无操作 */ }
            case ENTER -> {
                if (now - panelStartTick >= a) {
                    phase = Phase.SHOW;
                    itemStartTick = now;
                    onShowStart();
                }
            }
            case SHOW -> {
                int stay = (current != null) ? current.stay() : stayTicks;
                if (now - itemStartTick >= stay) {
                    if (!QUEUE.isEmpty()) {
                        phase = Phase.SWITCH_OUT;
                        transStartTick = now;
                    } else {
                        phase = Phase.IDLE_FADE;
                        transStartTick = now;
                    }
                }
            }
            case SWITCH_OUT -> {
                if (now - transStartTick >= s) {
                    current = QUEUE.pollFirst();
                    soundPlayedForCurrent = false;
                    phase = Phase.SWITCH_IN;
                    transStartTick = now;
                }
            }
            case SWITCH_IN -> {
                if (now - transStartTick >= s) {
                    phase = Phase.SHOW;
                    itemStartTick = now;
                    onShowStart();
                }
            }
            case IDLE_FADE -> {
                if (now - transStartTick >= s) {
                    phase = Phase.GRACE;
                    graceStartTick = now;
                }
            }
            case GRACE -> {
                if (now - graceStartTick >= g) {
                    phase = Phase.COLLAPSE;
                    transStartTick = now;
                }
            }
            case COLLAPSE -> {
                long c = now - transStartTick;
                boolean glitching = !instant && glitchTicks > 0 && c < glitchTicks;
                if (!glitching && c >= (instant ? 0 : glitchTicks) + a) {
                    phase = Phase.HIDDEN;
                    QUEUE.clear();
                    current = null;
                    infoAlpha = 0f;
                }
            }
        }
    }

    // ------------------------------------------------------------------ 渲染

    @SubscribeEvent
    public static void onHudRender(RenderGuiEvent.Post event) {
        // demo36.2：扩展模组接管时代理清空队列并彻底隐藏内置面板
        if (UiStyleHandoff.active()) {
            QUEUE.clear();
            current = null;
            phase = Phase.HIDDEN;
            infoAlpha = 0f;
            return;
        }
        if (phase == Phase.HIDDEN || !Etbw4ClientConfig.holoFancyToast()) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            phase = Phase.HIDDEN;
            return;
        }
        long now = mc.level.getGameTime();

        // 扫描线相位持续循环（与面板生命周期无关，保持全息仪器连贯感）
        scanPhase = (scanPhase + event.getPartialTick().getGameTimeDeltaPartialTick(false)) % SCAN_PERIOD;

        // 动画分级（HoloAnimPolicy）
        HoloAnimPolicy.Tier tier = HoloAnimPolicy.resolve();
        boolean instant = tier == HoloAnimPolicy.Tier.INSTANT;

        int[] t = toastTimings();
        int stayTicks = t[0], animTicks = t[1], glitchTicks = t[2];
        int switchTicks = Etbw4ClientConfig.toastSwitchTicks();
        int graceTicks = Etbw4ClientConfig.toastQueueGraceTicks();

        advance(now, animTicks, stayTicks, switchTicks, graceTicks, glitchTicks, instant);

        GuiGraphics g = event.getGuiGraphics();

        // 计算本帧的 alpha / y / visH / infoAlpha / remain / tearing
        float alpha;
        float visH = H;
        int jitter = 0;
        boolean tearing = false;
        long y;
        float remain;
        switch (phase) {
            case HIDDEN -> { return; }
            case ENTER -> {
                if (instant) {
                    y = TOP; alpha = 1f;
                } else {
                    float e = (float) (now - panelStartTick) / (float) Math.max(1, animTicks);
                    float tt = easeOutCubic(Math.min(1f, e));
                    y = (int) lerp(-H - 8, TOP, tt);
                    alpha = tt;
                }
                remain = 1f;
            }
            case SHOW -> {
                y = TOP; alpha = 1f;
                long ie = now - itemStartTick;
                int stay = (current != null) ? current.stay() : stayTicks;
                remain = 1f - Math.min(1f, (float) ie / (float) Math.max(1, stay));
            }
            case SWITCH_OUT, IDLE_FADE -> {
                y = TOP; alpha = 1f;
                float e = instant ? 1f : Math.min(1f, (float) (now - transStartTick) / (float) Math.max(1, switchTicks));
                infoAlpha = 1f - e;             // 仅文本渐隐，骨架不动
                remain = 1f - e;                // 进度条收缩
                drawState(g, alpha, visH, jitter, tearing, y, remain);
                return;
            }
            case SWITCH_IN -> {
                y = TOP; alpha = 1f;
                float e = instant ? 1f : Math.min(1f, (float) (now - transStartTick) / (float) Math.max(1, switchTicks));
                infoAlpha = e;                  // 仅文本渐显，骨架不动
                remain = 1f;                    // 进度条重新充满
                drawState(g, alpha, visH, jitter, tearing, y, remain);
                return;
            }
            case GRACE -> {
                y = TOP; alpha = 1f; infoAlpha = 0f; remain = 0f;
                drawState(g, alpha, visH, jitter, tearing, y, remain);
                return;
            }
            case COLLAPSE -> {
                long c = now - transStartTick;
                if (!instant && glitchTicks > 0 && c < glitchTicks) {
                    y = TOP; alpha = flicker(now);
                    jitter = jitterOf(now); tearing = true; visH = H; infoAlpha = 0f; remain = 0f;
                } else {
                    float base = instant ? 0f : (float) glitchTicks;
                    float tt = easeInCubic(Math.min(1f, (c - base) / (float) Math.max(1, animTicks)));
                    visH = Math.max(0, (int) (H * (1f - tt)));
                    y = TOP + Math.round((H - visH) / 2f);
                    alpha = visH / (float) H;
                    infoAlpha = 0f; remain = 0f;
                }
                drawState(g, alpha, visH, jitter, tearing, y, remain);
                return;
            }
            default -> { return; }
        }

        // ENTER / SHOW：infoAlpha 跟随整体 alpha（无独立渐隐）
        infoAlpha = alpha;
        drawState(g, alpha, visH, jitter, tearing, y, remain);
    }

    /** 统一绘制入口（文本 alpha = 整体 alpha × infoAlpha）。 */
    private static void drawState(GuiGraphics g, float a, float visH, int jitter,
                                  boolean tearing, long y, float remain) {
        if (visH <= 0) return;
        Minecraft mc = Minecraft.getInstance();
        int x = (mc.getWindow().getGuiScaledWidth() - W) / 2 + jitter;
        float textA = a * infoAlpha;
        drawHolo(g, mc.font, x, (int) y, (int) visH, a, textA, remain, tearing);
    }

    // ------------------------------------------------------------------ 面板绘制

    private static void drawHolo(GuiGraphics g, Font font, int x, int y, int h,
                                 float a, float textA, float remain, boolean tearing) {
        // —— 1. 面板底（切角八边形）：中间整块 + 上下切角逐行 ——
        if (h > 2 * CUT) {
            g.fill(x + CUT, y + CUT, x + W - CUT, y + h - CUT, c(COL_BG, a));
        }
        int topRows = Math.min(CUT, h / 2 + 1);
        for (int i = 0; i < topRows; i++) {
            int inset = CUT - i;
            int col = i == 0 ? COL_TOP_BAR : COL_BG;   // 顶行=亮条
            g.fill(x + inset, y + i, x + W - inset, y + i + 1, c(col, a));
            g.fill(x + inset, y + i, x + inset + 1, y + i + 1, c(COL_EDGE, a));
            g.fill(x + W - inset - 1, y + i, x + W - inset, y + i + 1, c(COL_EDGE, a));
        }
        int botStart = Math.max(topRows, h - CUT);
        for (int i = botStart; i < h; i++) {
            int inset = i - (h - CUT) + 1;
            if (inset < 1) inset = 1;
            int col = i == h - 1 ? COL_EDGE : COL_BG;   // 底行=描边色
            g.fill(x + inset, y + i, x + W - inset, y + i + 1, c(col, a));
            g.fill(x + inset, y + i, x + inset + 1, y + i + 1, c(COL_EDGE, a));
            g.fill(x + W - inset - 1, y + i, x + W - inset, y + i + 1, c(COL_EDGE, a));
        }
        // 左右竖描边（中间区）
        if (h > 2 * CUT) {
            g.fill(x + CUT, y + CUT, x + CUT + 1, y + h - CUT, c(COL_EDGE, a));
            g.fill(x + W - CUT - 1, y + CUT, x + W - CUT, y + h - CUT, c(COL_EDGE, a));
        }
        // 内描边（inset 3 的细矩形）
        if (h > 14) {
            g.fill(x + CUT + 3, y + CUT + 3, x + W - CUT - 3, y + CUT + 4, c(COL_EDGE_IN, a));
            g.fill(x + CUT + 3, y + h - CUT - 4, x + W - CUT - 3, y + h - CUT - 3, c(COL_EDGE_IN, a));
            g.fill(x + CUT + 3, y + CUT + 3, x + CUT + 4, y + h - CUT - 3, c(COL_EDGE_IN, a));
            g.fill(x + W - CUT - 4, y + CUT + 3, x + W - CUT - 3, y + h - CUT - 3, c(COL_EDGE_IN, a));
        }

        // —— 2. 四角 L 形括号（HUD 取景框）——
        drawBracket(g, x + 4, y + CUT - 5, 1, 1, a);
        drawBracket(g, x + W - 5, y + CUT - 5, -1, 1, a);
        if (h > 2 * CUT + 6) {
            drawBracket(g, x + 4, y + h - CUT + 3, 1, -1, a);
            drawBracket(g, x + W - 5, y + h - CUT + 3, -1, -1, a);
        }

        // —— 3. 扫描线（亮线 + 渐隐拖尾）——
        float scanY = (scanPhase / SCAN_PERIOD) * (h + 10) - 5;
        if (scanY >= 0 && scanY < h - 1) {
            int sy = y + (int) scanY;
            g.fill(x + 2, sy - 2, x + W - 2, sy - 1, c(COL_SCAN, a * 0.25f));
            g.fill(x + 2, sy - 1, x + W - 2, sy, c(COL_SCAN, a * 0.5f));
            g.fill(x + 2, sy, x + W - 2, sy + 1, c(COL_SCAN, a));
        }

        // —— 4. 信号中断撕裂线 ——
        if (tearing) {
            long tn = System.currentTimeMillis();
            int tearY = y + (int) ((tn * 31L) % Math.max(1, h - 4));
            g.fill(x + 2, tearY, x + W - 2, tearY + 1, c(0xFF9BF0FF, a * 0.8f));
            g.fill(x + 6, tearY + 2, x + W - 10, tearY + 3, c(COL_BG, a * 0.6f));
        }

        // —— 5. 标题 + 副标题（成就类型等）；百分比默认不显示 ——
        // 进度条是「剩余时长可视化」，不是加载进度，无需百分比；
        // 需要时可由 toast_show_percentage=true 打开（demo36.1 起默认 false）。
        if (h > 16 && current != null) {
            boolean showPct = Etbw4ClientConfig.toastShowPercentage();
            int pctW = 0;
            String pct = null;
            if (showPct) {
                pct = (int) Math.ceil(remain * 100) + "%";
                pctW = font.width(pct);
            }
            int titleMaxW = W - 28 - (showPct ? pctW + 8 : 0);
            Component shown = fitTitle(current.name, titleMaxW, font);
            g.drawString(font, shown, x + 14, y + 9, c(COL_TITLE, textA), true);
            if (current.type != null) {
                g.drawString(font, fitTitle(current.type, W - 28, font), x + 14, y + 20,
                        c(COL_SUB, textA), false);
            }
            if (showPct) {
                g.drawString(font, pct, x + W - 14 - pctW, y + 9, c(COL_SUB, textA), false);
            }

            // —— 6. 倒计时进度条（分段式，从右向左倒走；remaining 由 remain 归一化，
            //      而 remain 在 SHOW 阶段按 current.stay() 计算 → 走动速度随显示时长动态变化）——
            int barY = y + h - 15, barH = 4;
            g.fill(x + 14, barY, x + W - 14, barY + barH, c(COL_BAR_BG, a));
            int remaining = (int) Math.ceil(SEG_COUNT * remain);
            for (int i = 0; i < remaining && i < SEG_COUNT; i++) {
                int sx = x + W - 17 - i * (SEG_W + SEG_GAP);
                if (sx < x + 14) break;
                g.fill(sx, barY + 1, sx + SEG_W, barY + barH - 1, c(COL_BAR_FG, a));
            }
            // 端帽 + 底部装饰（中央菱形 + 两侧刻度）
            g.fill(x + 12, barY - 1, x + 14, barY + barH + 1, c(COL_DIA, a));
            g.fill(x + W - 14, barY - 1, x + W - 12, barY + barH + 1, c(COL_DIA, a));
            int cx = x + W / 2;
            g.fill(cx - 4, y + h - 7, cx + 4, y + h - 6, c(COL_DIA, a * 0.7f));
            g.fill(cx - 6, y + h - 6, cx + 6, y + h - 5, c(COL_DIA, a * 0.7f));
            g.fill(cx - 1, y + h - 5, cx + 1, y + h - 3, c(COL_DIA, a * 0.7f));
            g.fill(x + 26, y + h - 6, x + 40, y + h - 5, c(COL_DIA, a * 0.5f));
            g.fill(x + W - 40, y + h - 6, x + W - 26, y + h - 5, c(COL_DIA, a * 0.5f));
        }
    }

    /** 画一个角的 L 形括号（臂长 12、粗 1）；x/y 为角点，sx/sy 为两臂延伸方向。 */
    private static void drawBracket(GuiGraphics g, int x, int y, int sx, int sy, float a) {
        int col = c(COL_BRACKET, a);
        if (sx > 0) g.fill(x, y, x + 12, y + 1, col);
        else g.fill(x - 11, y, x + 1, y + 1, col);
        if (sy > 0) g.fill(x, y, x + 1, y + 12, col);
        else g.fill(x, y - 11, x + 1, y + 1, col);
    }

    // ------------------------------------------------------------------ 原版模式

    /**
     * 原版模式 toast（Holographic Fancy Toast = false 时）：vanilla SystemToast
     * 同款配色与尺寸（右上角），唯一 token，5 秒后自隐。
     */
    private static final class VanillaProgressToast implements net.minecraft.client.gui.components.toasts.Toast {
        private static final long DISPLAY_MS = 5000;

        private final Component title;
        private final Object token = new Object();
        private long firstShown = -1;

        private VanillaProgressToast(Component title) {
            this.title = title;
        }

        @Override
        public int width() {
            return 200;
        }

        @Override
        public int height() {
            return 32;
        }

        @Override
        public Object getToken() {
            return token;
        }

        @Override
        public net.minecraft.client.gui.components.toasts.Toast.Visibility render(
                GuiGraphics g, net.minecraft.client.gui.components.toasts.ToastComponent comp, long time) {
            if (firstShown < 0) firstShown = time;
            if (time - firstShown > DISPLAY_MS * comp.getNotificationDisplayTimeMultiplier()) {
                return net.minecraft.client.gui.components.toasts.Toast.Visibility.HIDE;
            }
            g.fill(0, 0, width(), height(), 0xF0500000);
            g.renderOutline(0, 0, width(), height(), 0xF5005000);
            g.drawString(Minecraft.getInstance().font, title, 8, 8, 0xFFFFFFFF);
            return net.minecraft.client.gui.components.toasts.Toast.Visibility.SHOW;
        }
    }

    // ------------------------------------------------------------------ 工具

    /** 颜色乘 alpha 系数（ARGB）。 */
    private static int c(int argb, float a) {
        int alpha = (int) (((argb >>> 24) & 0xFF) * a);
        if (alpha > 255) alpha = 255;
        if (alpha < 0) alpha = 0;
        return (alpha << 24) | (argb & 0x00FFFFFF);
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    private static float easeOutCubic(float t) {
        return 1f - (1f - t) * (1f - t) * (1f - t);
    }

    private static float easeInCubic(float t) {
        return t * t * t;
    }

    /** 信号中断亮度跳变：每 2 tick 在三档间跳。 */
    private static float flicker(long tick) {
        return switch ((int) ((tick / 2) % 3)) {
            case 0 -> 0.30f;
            case 1 -> 1.0f;
            default -> 0.65f;
        };
    }

    /** 信号中断水平抖动：±1px 伪随机。 */
    private static int jitterOf(long tick) {
        return ((tick * 2654435761L >> 20) & 1L) == 0L ? -1 : 1;
    }

    /** 标题超宽时截断加省略号。 */
    private static Component fitTitle(Component t, int maxW, Font font) {
        String s = t.getString();
        if (maxW <= 0 || font.width(s) <= maxW) return t;
        while (!s.isEmpty() && font.width(s + "…") > maxW) {
            s = s.substring(0, s.length() - 1);
        }
        return Component.literal(s + "…");
    }
}

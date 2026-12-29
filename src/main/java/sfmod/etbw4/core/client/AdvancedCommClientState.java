package sfmod.etbw4.core.client;

import java.util.ArrayList;
import java.util.List;

/**
 * 进阶通信终端客户端状态缓存（§84）：服务端同步的凭证通讯录 / 银河币储存槽 /
 * 通信页文本行的客户端快照，GUI 直接读这里。所有字段可写（由同步载荷刷新），
 * 读取方只做防御式处理——任何异常不影响游戏。
 */
public final class AdvancedCommClientState {

    private AdvancedCommClientState() {}

    /** 通讯录条目（服务端按凭证容器同步；valid=false 的条目仅展示，不可交易）。 */
    public record Entry(int slot, String people, String job,
                        String title, String sub, int tint, boolean valid) {}

    /** 通信页文本行（带 § 样式码，直接用 String 绘制）。 */
    public static volatile List<String> commLines = List.of();

    /** 凭证通讯录快照。 */
    public static volatile List<Entry> credentialEntries = List.of();

    /** 银河币储存槽余额快照。 */
    public static volatile long coinCount = 0L;

    /** 提示区消息（红字警告 / 白字确认），GUI 每帧渲染后倒计时清除。 */
    public static volatile String notice = "";
    public static volatile int noticeColor = 0xFFFFFF;
    public static volatile long noticeUntilMs = 0L;

    /** 设置提示（GUI 提示区）。 */
    public static void setNotice(String text, int color, long durationMs) {
        notice = text == null ? "" : text;
        noticeColor = color;
        noticeUntilMs = System.currentTimeMillis() + durationMs;
    }

    /** 读取提示（过期自动清空）。 */
    public static String currentNotice() {
        if (System.currentTimeMillis() > noticeUntilMs) return "";
        return notice;
    }

    /** 凭证准入拒绝红字（用户定案文案）。 */
    public static void invalidCredential() {
        setNotice("\u00a7c无效的凭证数据，无法使用", 0xFF5555, 3000L);
    }

    /**
     * 服务端同步落地（反射入口，{@code Etbw4Network.handleAdvancedCommSync}）。
     * 条目格式 {@code slot\u001fpeople\u001fjob\u001ftitle\u001fsub\u001ftint\u001fvalid}。
     */
    public static void acceptSync(java.util.List<String> entries, long coins, String notice) {
        try {
            List<Entry> list = new ArrayList<>();
            if (entries != null) {
                for (String raw : entries) {
                    String[] f = raw.split("\u001f", -1);
                    if (f.length < 7) continue;
                    try {
                        list.add(new Entry(Integer.parseInt(f[0]), f[1], f[2], f[3], f[4],
                                (int) Long.parseLong(f[5], 16), Boolean.parseBoolean(f[6])));
                    } catch (Throwable ignored) {}
                }
            }
            credentialEntries = List.copyOf(list);
            coinCount = Math.max(0L, coins);
            if (notice != null && !notice.isBlank()) {
                boolean bad = notice.contains("§c") || notice.contains("\u00a7c");
                setNotice(notice, bad ? 0xFF5555 : 0xFFFFFF, 3000L);
            }
        } catch (Throwable ignored) {}
    }
}

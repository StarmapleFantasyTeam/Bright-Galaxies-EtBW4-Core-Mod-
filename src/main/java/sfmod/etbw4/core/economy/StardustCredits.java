package sfmod.etbw4.core.economy;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 星尘信用点（SC）账户系统，随主世界存档持久化（demo37.3 自 minigame 迁入主模组）。
 *
 * <p>货币奖励类型注册名 {@link GalaxyCoin#TYPE_ID}（stellar_coin，demo38 起自
 * galaxy_coin 更名）——NPC 奖池中与 items/xp 并列的独立追加奖励类型，
 * 结算落点即本账户余额。</p>
 *
 * <p>用途：① 与商人 NPC 兑换道具（商店表 {@link ShopRegistry}，通用内容）；②
 * 在小游戏中购买增强（虚拟飞船升级，不影响真实飞船）。作弊指令
 * {@code /etbw4cheat add_money [整数] {目标}} 增减余额。</p>
 *
 * <p><b>存档兼容</b>：SavedData key 沿用迁移前的 {@code etbw4_minigame_sc}，
 * 旧档余额无缝衔接（不迁移 key 避免旧存档丢余额）。</p>
 *
 * <p><b>客户端同步（demo38）</b>：余额每次变动即时推送给在线玩家
 * （{@code StellarCoinSyncPayload}），登录时全量同步——物品栏右上角货币 HUD 据此动态显示。</p>
 */
public final class StardustCredits extends SavedData {
    private static final String KEY = "etbw4_minigame_sc";
    private final Map<UUID, Long> balances = new HashMap<>();
    /** 每日收益上限（防止刷分破坏经济），默认禁用（=-1）。 */
    private long dailyCap = -1L;

    public static StardustCredits get(ServerLevel overworld) {
        return overworld.getDataStorage().computeIfAbsent(
                new Factory<>(StardustCredits::new, StardustCredits::load),
                KEY);
    }

    private static StardustCredits load(CompoundTag tag, HolderLookup.Provider reg) {
        StardustCredits data = new StardustCredits();
        CompoundTag map = tag.getCompound("balances");
        for (String k : map.getAllKeys()) {
            try {
                data.balances.put(UUID.fromString(k), map.getLong(k));
            } catch (IllegalArgumentException ignored) {
                // 跳过损坏的 key
            }
        }
        if (tag.contains("dailyCap")) data.dailyCap = tag.getLong("dailyCap");
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider reg) {
        CompoundTag map = new CompoundTag();
        for (Map.Entry<UUID, Long> e : balances.entrySet()) {
            map.putLong(e.getKey().toString(), e.getValue());
        }
        tag.put("balances", map);
        tag.putLong("dailyCap", dailyCap);
        return tag;
    }

    public long get(UUID uuid) { return balances.getOrDefault(uuid, 0L); }

    /** 增加余额（可为负表示扣款），返回变动后的余额。 */
    public long add(UUID uuid, long delta) {
        long now = get(uuid);
        long next = Math.max(0L, now + delta);
        balances.put(uuid, next);
        setDirty();
        syncIfOnline(uuid);
        return next;
    }

    /** 尝试消费，余额不足返回 false。 */
    public boolean spend(UUID uuid, long amount) {
        if (amount <= 0) return true;
        if (get(uuid) < amount) return false;
        add(uuid, -amount); // add 内已同步
        return true;
    }

    public void set(UUID uuid, long value) {
        balances.put(uuid, Math.max(0L, value));
        setDirty();
        syncIfOnline(uuid);
    }

    /**
     * 余额变动后即时推送（demo38）：目标玩家在线时经 {@code StellarCoinSyncPayload}
     * 下发最新余额，驱动物品栏右上角货币 HUD 动态刷新。离线则跳过（登录时会全量同步）。
     */
    private void syncIfOnline(UUID uuid) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) return;
        var player = server.getPlayerList().getPlayer(uuid);
        if (player != null) {
            sfmod.etbw4.core.network.Etbw4Network.sendStellarCoin(player, get(uuid));
        }
    }

    public long dailyCap() { return dailyCap; }
    public void setDailyCap(long cap) { this.dailyCap = cap; setDirty(); }
}

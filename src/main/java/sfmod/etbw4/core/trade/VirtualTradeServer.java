package sfmod.etbw4.core.trade;

import me.moltea.unbound.natives.AddonTrades;
import me.moltea.unbound.natives.NativeRoster;
import me.moltea.unbound.natives.NativeSpecies;
import me.moltea.unbound.mc.trade.Trades;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import sfmod.etbw4.core.Etbw4Core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 虚拟交易表服务端解析（§84，用户定案方案③）：凭证绑定的是<b>交易表</b>而非实体，
 * NPC 不在场也能交易。数据来源两路聚合（与 {@code NativeCreature.getOffers()} 同构）：
 * <ol>
 *   <li>数据包交易表：{@code NativeSpecies.trades(job, level)} 取表 id →
 *       公开 API {@code Trades.add(serverLevel, context, offers, tableId)} 解析
 *       （context 用玩家自身——LootContext ORIGIN = 玩家位置，探图类交易效果等同现场）；</li>
 *   <li>附属交易：公开 API {@code AddonTrades.all()} 按 (民族, 职业, 等级) 过滤，
 *       {@code Trades.offer(...)} 重建 MerchantOffer（含本模组注册的凭证交易）。</li>
 * </ol>
 *
 * <p><b>每日补货缓存</b>：按 (玩家, 民族·职业, 游戏日) 缓存快照——同一天内重复打开
 * 货品不洗牌，跨天重建模拟商人补货。全部防御式：unbound 不在场 / 表缺席 → 空面板，
 * 绝不抛异常。</p>
 */
public final class VirtualTradeServer {

    private VirtualTradeServer() {}

    private record CacheKey(java.util.UUID player, String people, String job, long day) {}
    private static final Map<CacheKey, List<String>> CACHE = new ConcurrentHashMap<>();
    private static final int MAX_CACHE = 64;

    /** 打开虚拟交易面板：解析交易表 → 下发 S2C。 */
    public static void open(ServerPlayer player, String people, String job) {
        try {
            if (people == null || job == null || player == null) return;
            final NativeSpecies species = resolveSpecies(people);
            if (species == null) return;

            long day = player.serverLevel().getGameTime() / 24000L;
            CacheKey key = new CacheKey(player.getUUID(), people, job, day);
            List<String> offers = CACHE.computeIfAbsent(key,
                    k -> buildOffers(player, species, people, job));
            if (CACHE.size() > MAX_CACHE) CACHE.clear();   // 简单防膨胀

            String title = TradeCredentials.peopleName(people).getString();
            String sub = TradeCredentials.jobName(people, job).getString();
            int tint = TradeCredentials.tintOf(people);
            sfmod.etbw4.core.network.Etbw4Network.sendVirtualTradeOffers(player,
                    offers, title, sub, Integer.toHexString(tint), people, job);
        } catch (Throwable ignored) {
            // 任何异常：不发面板（GUI 保持原状），不崩
        }
    }

    /** 防御式民族解析（不在册/异常返回 null）。 */
    private static NativeSpecies resolveSpecies(String people) {
        try {
            return NativeRoster.has(people) ? NativeRoster.of(people) : null;
        } catch (Throwable t) {
            return null;
        }
    }

    /**
     * 购买虚拟货品（服务端权威，守恒）：按当日缓存行重建 MerchantOffer →
     * 库存/代价校验 → 背包扣代价 → 发货。返回提示文案（空串 = 成功）。
     */
    public static String buy(ServerPlayer player, String people, String job, int index) {
        try {
            if (people == null || job == null || index < 0) return "§c无效交易。";
            long day = player.serverLevel().getGameTime() / 24000L;
            List<String> rows = CACHE.get(new CacheKey(player.getUUID(), people, job, day));
            if (rows == null || index >= rows.size()) return "§c交易表已刷新，请重新打开。";
            MerchantOffer offer = deserialize(rows.get(index));
            if (offer == null || offer.isOutOfStock()) return "§c该货品已售罄。";

            // 代价校验 + 扣除（costA 必有，costB 可选）
            ItemStack costA = offer.getBaseCostA();
            ItemStack costB = offer.getCostB();
            if (!hasItems(player, costA) || (!costB.isEmpty() && !hasItems(player, costB))) {
                return "§c代价物品不足。";
            }
            removeItems(player, costA.copy());
            if (!costB.isEmpty()) removeItems(player, costB.copy());
            // 发货（背包满落地）
            ItemStack result = offer.getResult().copy();
            if (!player.getInventory().add(result)) player.drop(result, false);
            offer.increaseUses();
            return "";
        } catch (Throwable t) {
            return "§c交易异常，已取消。";
        }
    }

    /** 行文本 → MerchantOffer（购买用重建）。 */
    private static MerchantOffer deserialize(String row) {
        try {
            String[] f = row.split("\u001f", -1);
            if (f.length < 9) return null;
            Item wants = item(ResourceLocation.parse(f[0]));
            if (wants == null) return null;
            ItemCost a = new ItemCost(wants, Integer.parseInt(f[1]));
            Optional<ItemCost> b = Optional.empty();
            if (!f[2].isBlank()) {
                Item extra = item(ResourceLocation.parse(f[2]));
                if (extra != null) b = Optional.of(new ItemCost(extra, Integer.parseInt(f[3])));
            }
            Item gives = item(ResourceLocation.parse(f[4]));
            if (gives == null) return null;
            ItemStack result = new ItemStack(gives, Integer.parseInt(f[5]));
            int uses = Integer.parseInt(f[6]);
            int maxUses = Integer.parseInt(f[7]);
            int xp = Integer.parseInt(f[8]);
            // 7 参构造：(costA, costB, result, maxUses, maxUses2, xp, multiplier)
            MerchantOffer offer = new MerchantOffer(a, b, result, maxUses, maxUses, xp, 0.0F);
            for (int i = 0; i < uses; i++) offer.increaseUses();
            return offer;
        } catch (Throwable t) {
            return null;
        }
    }

    /** 两路聚合解析（数据包表 + 附属交易）。 */
    private static List<String> buildOffers(ServerPlayer player, NativeSpecies species,
                                            String people, String job) {
        List<String> out = new ArrayList<>();
        try {
            MerchantOffers offers = new MerchantOffers();
            var level = player.serverLevel();
            // 路 1：数据包交易表（等级 1–5；缺席表 no-op）
            for (int lv = 1; lv <= 5; lv++) {
                try {
                    ResourceLocation table = species.trades(job, lv);
                    if (table != null) Trades.add(level, player, offers, table);
                } catch (Throwable ignored) {}
            }
            // 路 2：附属交易（Natives.addTrade 注册的全部，含本模组凭证交易）
            try {
                for (AddonTrades.Trade t : AddonTrades.all()) {
                    if (!people.equals(t.species())) continue;
                    if (!"*".equals(t.job()) && !job.equals(t.job())) continue;
                    MerchantOffer offer = addonOffer(t);
                    if (offer != null) offers.add(offer);
                }
            } catch (Throwable ignored) {}
            // 序列化
            for (MerchantOffer offer : offers) {
                try {
                    out.add(serialize(offer));
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
        return out;
    }

    /** 附属交易 record → MerchantOffer（复刻 AddonTrades 内部构造，公开 API）。 */
    private static MerchantOffer addonOffer(AddonTrades.Trade t) {
        try {
            Item wants = item(t.wants());
            Item extra = t.extra() == null ? null : item(t.extra());
            Item gives = item(t.gives());
            if (wants == null || gives == null || (t.extra() != null && extra == null)) return null;
            return Trades.offer(wants, t.wantsCount(), extra, t.extraCount(),
                    new ItemStack(gives, t.givesCount()), 0, t.maxUses(), t.xp(), t.multiplier());
        } catch (Throwable t2) {
            return null;
        }
    }

    private static Item item(ResourceLocation id) {
        try {
            Optional<Item> opt = BuiltInRegistries.ITEM.getOptional(id);
            return opt.orElse(null);
        } catch (Throwable t) {
            return null;
        }
    }

    /** 背包是否有足量代价物品（防御式）。 */
    private static boolean hasItems(ServerPlayer player, ItemStack cost) {
        try {
            return player.getInventory().countItem(cost.getItem()) >= cost.getCount();
        } catch (Throwable t) {
            return false;
        }
    }

    /** 扣除代价物品（按 stack 数量，支持 NBT 匹配简化为物品类型匹配）。 */
    private static void removeItems(ServerPlayer player, ItemStack cost) {
        try {
            int left = cost.getCount();
            var inv = player.getInventory();
            for (int i = 0; i < inv.getContainerSize() && left > 0; i++) {
                ItemStack s = inv.getItem(i);
                if (!s.isEmpty() && s.getItem() == cost.getItem()) {
                    int take = Math.min(left, s.getCount());
                    s.shrink(take);
                    left -= take;
                }
            }
        } catch (Throwable ignored) {}
    }

    /** MerchantOffer → 行文本（客户端虚拟面板渲染用）。 */
    private static String serialize(MerchantOffer offer) {
        var reg = BuiltInRegistries.ITEM;
        ItemStack a = offer.getBaseCostA();
        ItemStack b = offer.getCostB();
        ItemStack r = offer.getResult();
        String extraId = b.isEmpty() ? "" : reg.getKey(b.getItem()).toString();
        return reg.getKey(a.getItem()) + "\u001f" + a.getCount()
                + "\u001f" + extraId + "\u001f" + (b.isEmpty() ? 0 : b.getCount())
                + "\u001f" + reg.getKey(r.getItem()) + "\u001f" + r.getCount()
                + "\u001f" + offer.getUses() + "\u001f" + offer.getMaxUses()
                + "\u001f" + offer.getXp();
    }

    /** 玩家断线清理（防泄漏，可选调用）。 */
    public static void clear(java.util.UUID playerId) {
        try {
            CACHE.keySet().removeIf(k -> k.player().equals(playerId));
        } catch (Throwable ignored) {}
    }
}

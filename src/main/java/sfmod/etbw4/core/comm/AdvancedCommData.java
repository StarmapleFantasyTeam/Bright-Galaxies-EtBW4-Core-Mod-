package sfmod.etbw4.core.comm;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import sfmod.etbw4.core.registry.ModItems;
import sfmod.etbw4.core.trade.TradeCredentials;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * 进阶通信模块数据舱（§84）：玩家的凭证容器（9 格）与银河币储存槽。
 *
 * <p><b>数据归属</b>：玩家 persistentData（键 {@link #NBT_ROOT}）。安装到飞船的是
 * 「天线」（消耗物品、飞船打标记），而凭证与货币储存属于玩家通信账户——随人走、
 * 换船不丢，且调试态（{@code REQUIRE_INSTALLED_SHIP=false}）无坐船要求时体验一致。</p>
 *
 * <p><b>凭证准入（用户定案，虚拟交易校验）</b>：仅 {@link TradeCredentials#usable}
 * 通过的凭证可放入——NBT 数据无法识别（绑定民族/职业被删、交易表无法解析）的凭证
 * 一律<b>拒绝插入</b>，调用方负责在提示区红字显示
 * 「无效的凭证数据，无法使用」（键 {@code etbw4.trade.credential.invalid_slot}）。
 * 本类所有读写全防御式，绝不抛异常、绝不 NPE。</p>
 */
public final class AdvancedCommData {
    private AdvancedCommData() {}

    /** 玩家 persistentData 根键。 */
    public static final String NBT_ROOT = "etbw4_adv_comm";
    /** 凭证容器键（ListNBT，至多 {@link #SLOT_COUNT} 格）。 */
    private static final String NBT_CREDENTIALS = "credentials";
    /** 银河币储存槽键（long 数量）。 */
    private static final String NBT_COINS = "coin_storage";

    /** 凭证容器格数（用户定案：9 格）。 */
    public static final int SLOT_COUNT = 9;

    // ===== 读取 =====

    /** 根 NBT（不存在时返回空 CompoundTag）。 */
    private static CompoundTag root(ServerPlayer player) {
        try {
            return player.getPersistentData().getCompound(NBT_ROOT);
        } catch (Throwable t) {
            return new CompoundTag();
        }
    }

    private static void saveRoot(ServerPlayer player, CompoundTag root) {
        player.getPersistentData().put(NBT_ROOT, root);
    }

    /** 读凭证容器（按槽位对齐，空位为 {@code ItemStack.EMPTY}；异常时返回全空列表）。 */
    public static List<ItemStack> credentials(ServerPlayer player) {
        List<ItemStack> out = new ArrayList<>();
        for (int i = 0; i < SLOT_COUNT; i++) out.add(ItemStack.EMPTY);
        try {
            ListTag list = root(player).getList(NBT_CREDENTIALS, Tag.TAG_COMPOUND);
            var access = player.level().registryAccess();
            for (int i = 0; i < list.size() && i < SLOT_COUNT; i++) {
                CompoundTag entry = list.getCompound(i);
                int slot = entry.getInt("slot");
                if (slot < 0 || slot >= SLOT_COUNT) continue;
                ItemStack stack = ItemStack.parse(access, entry.getCompound("stack")).orElse(ItemStack.EMPTY);
                out.set(slot, stack);
            }
        } catch (Throwable ignored) {}
        return out;
    }

    /** 银河币储存槽余额。 */
    public static long coinCount(ServerPlayer player) {
        try {
            return root(player).getLong(NBT_COINS);
        } catch (Throwable t) {
            return 0L;
        }
    }

    // ===== 凭证写入（槽位准入校验）=====

    /**
     * 尝试把凭证放入指定槽位。<b>准入校验</b>：物品必须是凭证且
     * {@link TradeCredentials#usable} 通过（虚拟交易三条件）；无效凭证返回 false
     * （不放入，提示区红字由调用方显示）。
     *
     * @param slot 目标槽位（0–8；-1 表示自动找第一个空位）
     * @return 是否成功放入
     */
    public static boolean insertCredential(ServerPlayer player, ItemStack stack, int slot) {
        if (stack == null || stack.isEmpty()) return false;
        try {
            if (stack.getItem() != ModItems.TRADE_CREDENTIAL.get()) return false;
            if (!TradeCredentials.usable(stack)) return false;   // 无效凭证：拒绝

            List<ItemStack> slots = credentials(player);
            int target = slot;
            if (target < 0 || target >= SLOT_COUNT) {
                target = -1;
                for (int i = 0; i < SLOT_COUNT; i++) {
                    if (slots.get(i).isEmpty()) { target = i; break; }
                }
                if (target < 0) return false;                    // 容器满
            }
            if (!slots.get(target).isEmpty()) return false;      // 目标槽占用

            CompoundTag entry = new CompoundTag();
            entry.putInt("slot", target);
            entry.put("stack", stack.save(player.level().registryAccess()));
            CompoundTag r = root(player);
            ListTag list = r.getList(NBT_CREDENTIALS, Tag.TAG_COMPOUND);
            // 移除同槽旧条目（防御：正常逻辑不会出现）
            ListTag cleaned = new ListTag();
            for (int i = 0; i < list.size(); i++) {
                if (list.getCompound(i).getInt("slot") != target) cleaned.add(list.getCompound(i));
            }
            cleaned.add(entry);
            r.put(NBT_CREDENTIALS, cleaned);
            saveRoot(player, r);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 从槽位取出凭证（返回该凭证；空槽/越界返回 EMPTY）。 */
    public static ItemStack removeCredential(ServerPlayer player, int slot) {
        try {
            CompoundTag r = root(player);
            ListTag list = r.getList(NBT_CREDENTIALS, Tag.TAG_COMPOUND);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                if (entry.getInt("slot") == slot) {
                    ItemStack stack = ItemStack.parse(player.level().registryAccess(),
                            entry.getCompound("stack")).orElse(ItemStack.EMPTY);
                    list.remove(i);
                    saveRoot(player, r);
                    return stack;
                }
            }
        } catch (Throwable ignored) {}
        return ItemStack.EMPTY;
    }

    // ===== 银河币储存槽 =====

    /** 存入银河币（数量 > 0）。 */
    public static void addCoins(ServerPlayer player, long count) {
        if (count <= 0) return;
        try {
            CompoundTag r = root(player);
            r.putLong(NBT_COINS, Math.min(Long.MAX_VALUE / 2, coinCount(player) + count));
            saveRoot(player, r);
        } catch (Throwable ignored) {}
    }

    /** 从储存槽取出银河币（最多 count 个；返回实际取出数）。 */
    public static long takeCoins(ServerPlayer player, long count) {
        if (count <= 0) return 0L;
        try {
            long have = coinCount(player);
            long take = Math.min(have, count);
            if (take <= 0) return 0L;
            CompoundTag r = root(player);
            r.putLong(NBT_COINS, have - take);
            saveRoot(player, r);
            return take;
        } catch (Throwable t) {
            return 0L;
        }
    }

    /** 提示区红字（凭证准入拒绝等）：客户端 GUI 提示条用。 */
    public static Component invalidCredentialMsg() {
        return Component.translatable("etbw4.trade.credential.invalid_slot").withStyle(s ->
                s.withColor(net.minecraft.ChatFormatting.RED));
    }

    /** 取出银河币音效（GUI 反馈）。 */
    public static void playUiSound(ServerPlayer player) {
        try {
            player.level().playSound(null, player.blockPosition(),
                    SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5F, 1.0F);
        } catch (Throwable ignored) {}
    }

    /** 判空工具（GUI 用）。 */
    public static boolean isEmpty(ItemStack stack) {
        return stack == null || stack.isEmpty();
    }

    /** 槽位里的凭证（越界/空返回 EMPTY）。 */
    @Nullable
    public static ItemStack credentialAt(ServerPlayer player, int slot) {
        if (slot < 0 || slot >= SLOT_COUNT) return ItemStack.EMPTY;
        return credentials(player).get(slot);
    }
}

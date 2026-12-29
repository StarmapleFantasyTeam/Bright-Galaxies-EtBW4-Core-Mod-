package sfmod.etbw4.core.trade;

import me.moltea.unbound.api.natives.Natives;
import me.moltea.unbound.natives.NativeRoster;
import me.moltea.unbound.natives.NativeSpecies;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import sfmod.etbw4.core.client.ClientResourceProbe;
import sfmod.etbw4.core.registry.ModItems;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 远程交易凭证数据层（§84）：凭证 NBT 的读写与防御式解析<b>唯一入口</b>。
 *
 * <p><b>设计目标（用户明确要求）：任何数据缺失 / 民族职业失效都不抛异常</b>。
 * 凭证是实物物品，可能来自旧存档——其绑定的民族·职业在后期被附属移除后，
 * NBT 仍指向不存在的数据。此处一切查询（名称/交易表/有效性）均 try-catch 包裹，
 * 失效凭证一律标记 {@link Status#STALE} 走软降级（橱窗显示为无效授权、不可交易），
 * 绝不 NPE 崩游戏。</p>
 *
 * <p>NBT 结构（凭证物品 stack 上）：
 * <pre>{@code { etbw4_credential: { people: "lunarian", job: "elder" } } }</pre></p>
 */
public final class TradeCredentials {

    private TradeCredentials() {}

    /** 凭证 NBT 根键。 */
    public static final String NBT_ROOT = "etbw4_credential";
    private static final String NBT_PEOPLE = "people";
    private static final String NBT_JOB = "job";

    /** 凭证解析状态。 */
    public enum Status {
        /** 未绑定（空白凭证，可被首次绑定）。 */
        BLANK,
        /** 有效：民族·职业均已注册，交易表可解析。 */
        VALID,
        /** 失效：NBT 存在但指向的民族/职业已不在注册表中（软降级，绝不抛异常）。 */
        STALE
    }

    // ===== NBT 读写（1.21 DataComponents.CUSTOM_DATA，同 StarBatteryItem 范式）=====

    /** 读绑定民族（未绑定/数据异常返回 null）。 */
    @Nullable
    public static String people(ItemStack stack) {
        return readField(stack, NBT_PEOPLE);
    }

    /** 读绑定职业（未绑定/数据异常返回 null）。 */
    @Nullable
    public static String job(ItemStack stack) {
        return readField(stack, NBT_JOB);
    }

    @Nullable
    private static String readField(ItemStack stack, String field) {
        try {
            CustomData cd = stack.get(DataComponents.CUSTOM_DATA);
            if (cd == null) return null;
            CompoundTag root = cd.copyTag();
            CompoundTag cred = root.getCompound(NBT_ROOT);
            String v = cred.getString(field);
            return v.isBlank() ? null : v;
        } catch (Throwable t) {
            return null;
        }
    }

    /** 是否已绑定（people 与 job 均非空）。 */
    public static boolean bound(ItemStack stack) {
        return people(stack) != null && job(stack) != null;
    }

    /**
     * 绑定 (people, job) 到凭证。<b>仅空白凭证可写</b>——已绑定的凭证拒绝改绑
     * （用户定案「一次性绑定」）。绑定不校验民族是否存在（允许绑定后再失效的场景）。
     * @return 是否成功写入
     */
    public static boolean bind(ItemStack stack, @Nullable String people, @Nullable String job) {
        if (stack == null || people == null || people.isBlank()
                || job == null || job.isBlank() || bound(stack)) {
            return false;
        }
        try {
            CompoundTag root = new CompoundTag();
            CustomData cd = stack.get(DataComponents.CUSTOM_DATA);
            if (cd != null) root = cd.copyTag();
            CompoundTag cred = root.getCompound(NBT_ROOT);
            cred.putString(NBT_PEOPLE, people);
            cred.putString(NBT_JOB, job);
            root.put(NBT_ROOT, cred);
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    // ===== 状态解析（全部防御式） =====

    /** 解析凭证状态（BLANK / VALID / STALE）。VALID 要求注册表在册且交易表可探测。 */
    public static Status status(ItemStack stack) {
        String p = people(stack);
        String j = job(stack);
        if (p == null || j == null) return Status.BLANK;
        return usable(stack) ? Status.VALID : Status.STALE;
    }

    /** (民族, 职业) 是否都已在 Unbound 注册表中（防御式，任何异常按失效处理）。 */
    public static boolean isValid(@Nullable String people, @Nullable String job) {
        if (people == null || job == null) return false;
        try {
            if (!NativeRoster.has(people)) return false;
            NativeSpecies species = NativeRoster.of(people);
            return species != null && species.job(job) != null;
        } catch (Throwable t) {
            return false;
        }
    }

    /**
     * 交易表可解析检测（§84 虚拟交易方案，用户定案）：探测该 (民族, 职业) 的
     * 交易表 JSON 资源是否存在于当前 ResourceManager（等级 1–5 任一存在即可）。
     * 交易表被后期删除 / 数据包变更导致表缺席 → 凭证按无效处理。
     *
     * <p>探测环境不可用（极端时序，两端 ResourceManager 都拿不到）时<b>宽松放行</b>，
     * 避免误杀正常凭证——注册表校验（{@link #isValid}）已先行通过。</p>
     */
    public static boolean tableAvailable(@Nullable String people, @Nullable String job) {
        if (!isValid(people, job)) return false;
        try {
            NativeSpecies species = NativeRoster.of(people);
            if (species == null) return false;
            for (int level = 1; level <= 5; level++) {
                ResourceLocation table = species.trades(job, level);
                if (table != null && resourceExists(table)) return true;
            }
            return false;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 交易表 JSON 资源探测：优先专用服务端（单人整合服/专用服通用），回落客户端资源管理器。 */
    private static boolean resourceExists(ResourceLocation loc) {
        try {
            var server = ServerLifecycleHooks.getCurrentServer();
            if (server != null) {
                return server.getResourceManager().getResource(loc).isPresent();
            }
        } catch (Throwable ignored) {}
        try {
            // 仅客户端路径会执行到这里（专用服上 currentServer 恒非 null）；类引用懒加载安全
            return ClientResourceProbe.exists(loc);
        } catch (Throwable t) {
            return true; // 无法探测：宽松放行
        }
    }

    /**
     * 凭证是否「可用」（§84 用户定案，凭证槽准入校验唯一入口）：
     * <ol>
     *   <li>NBT 绑定数据可识别（people/job 非空完整）；</li>
     *   <li>民族·职业仍在 Unbound 注册表；</li>
     *   <li>交易表 JSON 资源可探测（后期被删除 → 无效）。</li>
     * </ol>
     * 任一不满足 → 凭证槽<b>拒绝插入</b>，提示区红字
     * {@code etbw4.trade.credential.invalid_slot}（无效的凭证数据，无法使用）。
     */
    public static boolean usable(ItemStack stack) {
        String p = people(stack);
        String j = job(stack);
        if (p == null || j == null) return false;
        return isValid(p, j) && tableAvailable(p, j);
    }

    /** 当前全部有效 (民族, 职业) 组合（凭证自动注册/橱窗全列表用；异常时返回已收集部分）。 */
    public static List<String[]> allValidPairs() {
        List<String[]> pairs = new ArrayList<>();
        try {
            for (var entry : NativeRoster.all().entrySet()) {
                try {
                    for (String job : Natives.jobs(entry.getKey())) {
                        pairs.add(new String[]{entry.getKey(), job});
                    }
                } catch (Throwable ignored) {
                    // 单个民族异常不影响其余民族
                }
            }
        } catch (Throwable ignored) {
            // Unbound 不在场：空表
        }
        return pairs;
    }

    // ===== 显示（本地化复用 Unbound 语言键，附属民族同样适用） =====

    /** 凭证展示名：空白=「远程交易凭证」；已绑定=「XX民族·XX职业凭证」；失效加前缀。 */
    public static Component displayName(ItemStack stack) {
        String p = people(stack);
        String j = job(stack);
        if (p == null || j == null) {
            return Component.translatable("item.etbw4_core.trade_credential");
        }
        Status st = status(stack);
        if (st == Status.STALE) {
            return Component.translatable("item.etbw4_core.trade_credential.stale_name",
                    rawOrUnknown(p), rawOrUnknown(j));
        }
        return Component.translatable("item.etbw4_core.trade_credential.bound_name",
                peopleName(p), jobName(p, j));
    }

    /** 民族本地名（复用 Unbound 键 {@code species.key()}，即 native.<ns>.<people>.name）；失效回落原始 id。 */
    public static Component peopleName(String people) {
        try {
            NativeSpecies species = NativeRoster.of(people);
            if (species != null) {
                return Component.translatable(species.key(people));
            }
        } catch (Throwable ignored) {}
        return Component.literal(rawOrUnknown(people));
    }

    /** 职业本地名（复用 Unbound 键 native.<ns>.<people>.job.<job>）；失效回落原始 id。 */
    public static Component jobName(String people, String job) {
        try {
            NativeSpecies species = NativeRoster.of(people);
            if (species != null) {
                return Component.translatable(species.jobKey(job));
            }
        } catch (Throwable ignored) {}
        return Component.literal(rawOrUnknown(job));
    }

    /** 凭证唯一键（缓存/通讯录索引用）：{@code people|job}；空白凭证返回 null。 */
    @Nullable
    public static String keyOf(ItemStack stack) {
        String p = people(stack);
        String j = job(stack);
        return (p == null || j == null) ? null : p + "|" + j;
    }

    /** 民族主题色（Unbound tint，橱窗 UI 染色用；失效回落灰）。 */
    public static int tintOf(String people) {
        try {
            NativeSpecies species = NativeRoster.of(people);
            if (species != null) return 0xFF000000 | species.tint();
        } catch (Throwable ignored) {}
        return 0xFF555555;
    }

    /** 橱窗通讯录条目：key + 展示行。 */
    public record Entry(String key, String people, String job,
                        Component title, Component sub, int tint, Status status) {}

    /** 从凭证物品构造通讯录条目（无效凭证也生成条目——软降级显示，绝不丢弃）。 */
    @Nullable
    public static Entry entryOf(ItemStack stack) {
        String p = people(stack);
        String j = job(stack);
        if (p == null || j == null) return null;
        Status st = status(stack);
        Component title;
        Component sub;
        int tint;
        if (st == Status.VALID) {
            title = peopleName(p);
            sub = jobName(p, j);
            tint = tintOf(p);
        } else {
            title = Component.translatable("etbw4.comm.window.stale_entry");
            sub = Component.literal(rawOrUnknown(p) + " · " + rawOrUnknown(j));
            tint = 0xFF555555;
        }
        return new Entry(p + "|" + j, p, j, title, sub, tint, st);
    }

    private static String rawOrUnknown(String s) {
        if (s == null || s.isBlank()) return "???";
        return s.replace('_', ' ').toLowerCase(Locale.ROOT);
    }

    /** 空白凭证工厂（注册表就绪后调用；未就绪返回 ItemStack.EMPTY）。 */
    public static ItemStack blankCredential() {
        try {
            return new ItemStack(ModItems.TRADE_CREDENTIAL.get());
        } catch (Throwable t) {
            return ItemStack.EMPTY;
        }
    }

    /** 已绑定凭证工厂（调试/作弊命令用）。 */
    public static ItemStack credentialOf(String people, String job) {
        ItemStack stack = blankCredential();
        if (!stack.isEmpty()) bind(stack, people, job);
        return stack;
    }

    /** 状态徽记色（GUI 用）。 */
    public static ChatFormatting statusColor(Status st) {
        return switch (st) {
            case VALID -> ChatFormatting.AQUA;
            case STALE -> ChatFormatting.RED;
            case BLANK -> ChatFormatting.GRAY;
        };
    }
}

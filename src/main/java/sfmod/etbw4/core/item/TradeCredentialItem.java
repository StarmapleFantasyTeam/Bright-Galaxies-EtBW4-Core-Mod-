package sfmod.etbw4.core.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import sfmod.etbw4.core.trade.TradeCredentials;

import javax.annotation.Nullable;
import java.util.List;

/**
 * 远程交易凭证（§84 进阶通信模块体系·虚拟交易方案）：一张凭证绑定一个
 * 「民族·职业」的<b>交易表</b>（不绑实体——虚拟交易，NPC 不在场也能交易），
 * 放入进阶通信终端的凭证槽后，该民族·职业即出现在橱窗通讯录中，可随时随地远程交易。
 *
 * <p><b>绑定规则</b>（用户定案：永久解锁、买了即绑定、不可改绑）：</p>
 * <ul>
 *   <li>凭证作为商品由 Unbound 交易体系自动发放（{@code TradeCredentialAddon} 给每个
 *       已注册的 (民族, 职业) 追加一条「凭证交易」），玩家与 NPC 现场交易买到凭证时，
 *       {@code NativeEvents.TRADED} 监听立刻把 (people, job) 写进凭证 NBT——买到即绑定；</li>
 *   <li>兜底：手持<b>空白凭证</b>右键任意原住民也可绑定（两路径等效）；</li>
 *   <li>绑定后 NBT 不可改写——「一次性绑定」，重新买新凭证才有别的民族·职业。</li>
 * </ul>
 *
 * <p><b>动态名称</b>：物品名按 NBT 解析为「XX民族·XX职业凭证」；民族/职业的本地化
 * 直接复用 Unbound 的语言键（附属民族同样适用）。</p>
 *
 * <p><b>有效性（虚拟交易三条件，{@code TradeCredentials.usable}）</b>：NBT 数据完整 +
 * 民族·职业在册 + 交易表 JSON 可探测。任一不满足 → 凭证槽拒绝插入（红字
 * 「无效的凭证数据，无法使用」），绝不 NPE。实体模型渲染区与交易解耦：
 * 模型缺失只影响渲染（显示民族徽记），不影响交易。</p>
 */
public final class TradeCredentialItem extends Item {

    public TradeCredentialItem(Properties properties) {
        super(properties);
    }

    /** 凭证是否已绑定（NBT 含 people 与 job 且非空）。 */
    public static boolean bound(ItemStack stack) {
        return TradeCredentials.bound(stack);
    }

    @Override
    public Component getName(ItemStack stack) {
        return TradeCredentials.displayName(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        if (!bound(stack)) {
            tooltip.add(Component.translatable("item.etbw4_core.trade_credential.blank")
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("item.etbw4_core.trade_credential.blank.hint")
                    .withStyle(ChatFormatting.DARK_GRAY));
            return;
        }
        String people = TradeCredentials.people(stack);
        String job = TradeCredentials.job(stack);
        boolean valid = TradeCredentials.isValid(people, job);
        tooltip.add(Component.translatable("item.etbw4_core.trade_credential.bound",
                TradeCredentials.peopleName(people), TradeCredentials.jobName(people, job))
                .withStyle(valid ? ChatFormatting.AQUA : ChatFormatting.GRAY));
        if (!valid) {
            tooltip.add(Component.translatable("item.etbw4_core.trade_credential.stale")
                    .withStyle(ChatFormatting.RED));
        }
        tooltip.add(Component.translatable("item.etbw4_core.trade_credential.desc")
                .withStyle(ChatFormatting.DARK_GRAY));
    }

    /** 凭证不可堆叠合并不同绑定：NBT 不同天然不合并，显式 stacksTo(1) 由注册处保证。 */
    @Override
    public boolean isFoil(ItemStack stack) {
        return bound(stack) && TradeCredentials.isValid(
                TradeCredentials.people(stack), TradeCredentials.job(stack));
    }

    /** 供服务端交易绑定：把 (people, job) 写入凭证（仅空白凭证可写，绑定后拒绝改绑）。 */
    public static boolean bind(ItemStack stack, String people, String job) {
        return TradeCredentials.bind(stack, people, job);
    }
}

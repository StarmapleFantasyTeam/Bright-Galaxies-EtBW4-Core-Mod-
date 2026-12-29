package sfmod.etbw4.core.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/**
 * 彩蛋唱片《梦幻的星海回声》（内部注册名仍是 music_disc_glacio_warps_variation，
 * 曲源 glacio_warps_variation，均保持不变）。
 *
 * <p>这版旋律本为结局曲《飞越星辰》准备，因不太适合结局氛围而落选；落选旋律
 * 复用于插曲《霜原跃迁》并整体重写歌词，成为正式版 glacio_warps。而这版仍带
 * 《飞越星辰》歌词的融合旋律因太过好听不忍删除，最终单独以唱片形式作为彩蛋
 * 收藏——正式演出使用两曲各自的正式版本，本唱片不承担叙事职能。</p>
 *
 * <p>物品通过 {@code jukeboxPlayable} 组件指向 datapack 曲目
 * {@code etbw4_core:glacio_warps_variation}；本类仅追加一段来历 tooltip，
 * 不改变唱片机的任何播放行为。</p>
 */
public class MusicDiscGlacioWarpsVariationItem extends Item {

    public MusicDiscGlacioWarpsVariationItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(
                "item.etbw4_core.music_disc_glacio_warps_variation.tooltip")
                .withStyle(ChatFormatting.ITALIC, ChatFormatting.AQUA));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}

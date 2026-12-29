package sfmod.etbw4.core.comm;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

/**
 * 星际通信终端内容扩展点：由扩展模组（如 etbw4-minigame）注册，
 * 向终端菜单追加自己的功能区（NPC 任务 / 领取奖励 / 小游戏等）。
 *
 * <p>通信系统的框架、模块物品、安装检测、邀请系统全部在核心模组（etbw4_core）；
 * 扩展模组只负责提供「内容区」，核心不反向依赖任何小游戏实现。</p>
 */
public interface CommSectionProvider {

    /** 完整终端菜单（G 键 / /etbw4 comm）追加的内容区。 */
    List<Component> sections(ServerPlayer player);

    /** 房主面板刷新（邀请事件后）追加的内容区，默认空。 */
    default List<Component> refreshSections(ServerPlayer player) {
        return List.of();
    }

    /**
     * 打开通信终端时的扩展钩子（默认不接管）。
     *
     * <p>由<b>附属模组</b>（如 etbw4-minigame）实现：若本次打开应被该模组的功能接管
     * （例如弹出小游戏邀请确认弹窗），则处理后返回 {@code true}；核心据此不再打开
     * 常规终端面板。任一 provider 返回 true 即短路。</p>
     *
     * <p>核心<b>不识别</b>任何具体附属模组/美化模组，只依次询问已注册的 provider；
     * 未注册任何实现时行为与旧版完全一致。这是「核心提供面板框架 + 功能由附属模组
     * 单向追加」架构的通用扩展点——邀请弹窗的实现与归属都在 minigame，核心不含
     * 任何弹窗逻辑，也不反射 uistyle。</p>
     *
     * @return true=本次打开已被接管（核心不再渲染终端面板）；false=走常规流程
     */
    default boolean onCommOpen(ServerPlayer player) {
        return false;
    }
}

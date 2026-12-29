package sfmod.etbw4.core.quest;

import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;

/**
 * NPC 任务注册 addon（PROGRESS §81）：core 作为任务注册主体的 Unbound 入口。
 *
 * <p>与 {@code Etbw4UnboundAddon} 并列，各自拿到 core 命名空间的 ctx。本类只做一件事：
 * 在 register(ctx) 内驱动 {@link NpcQuestRegistry#registerAll}——bootstrap 内置类型、
 * 加载附属类型提供者、解析 npcs_goal.json 并经 Natives.addQuest 注册。
 * 满足 Unbound「注册只能在 addon 自己的 register 内同步进行」的约束。</p>
 *
 * <p>发现机制：NeoForgePlatform 扫描 class interfaces 找 UnboundAddon 实现
 * （public 无参构造，无需注解）。</p>
 */
public final class QuestAddon implements UnboundAddon {

    @Override
    public void register(AddonContext ctx) {
        NpcQuestRegistry.registerAll(ctx);
    }
}

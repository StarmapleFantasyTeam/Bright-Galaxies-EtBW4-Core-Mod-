package sfmod.etbw4.core.quest;

/**
 * 任务类型提供者 SPI（PROGRESS §81）：附属模组实现本接口，向 core 的类型注册表
 * 追加自己的目标/奖励类型，实现「minigame 只负责提供类型、core 负责注册主体」。
 *
 * <p><b>发现机制</b>：core 的注册主体在 bootstrap 内置类型后，通过反射扫描类路径上的
 * 实现（避开 core → minigame 的编译期依赖，保持依赖方向 minigame → core 单向）。
 * 实现类需公开无参构造。缺席（附属模组未安装）时静默跳过，不影响 core 启动。</p>
 */
public interface QuestTypeProvider {
    /** 向注册表追加类型；core 保证调用前已 bootstrap 内置类型。 */
    void provide();
}

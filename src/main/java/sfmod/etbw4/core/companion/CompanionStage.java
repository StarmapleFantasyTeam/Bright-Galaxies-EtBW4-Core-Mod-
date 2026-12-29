package sfmod.etbw4.core.companion;

/**
 * 帕娅（同伴 NPC）合作阶段状态机（框架版）。
 *
 * <p>流程：NOT_MET（初见，未建立信任）→ BONDED（完成其委托任务后建立信任，
 * 她会主动请求同行）→ FOLLOWING（同行作战中）→ DEPARTED（玩家打造出跃迁引擎
 * 前往更远的星球后，她不再跟随，仅在当前星球告别）。</p>
 *
 * <p>合作区间限制：谷神星（ceres）— 霜原星（glacio）区间（含出发前的地球主世界）；
 * 见 {@link CompanionManager#ALLOWED_LEVELS}。区间外的维度她不会跟随。</p>
 */
public enum CompanionStage {
    /** 未结识：任务线尚未完成（对话占位，任务目标后续补充）。 */
    NOT_MET,
    /** 信任已建立：她会主动请求带上她共同作战（单机模式）。 */
    BONDED,
    /** 同行作战中：在允许的星球与玩家并肩。 */
    FOLLOWING,
    /** 已告别：跃迁引擎打造完成、前往其他星球后，不再跟随。 */
    DEPARTED;

    /** lang 键（展示名，后续对话系统复用）。 */
    public String nameKey() {
        return "companion.etbw4_core.paya.stage." + name().toLowerCase(java.util.Locale.ROOT);
    }
}

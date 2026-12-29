package sfmod.etbw4.core.companion;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sfmod.etbw4.core.Etbw4Core;

import java.util.Set;
import java.util.UUID;

/**
 * 帕娅同伴管理器（框架版）：阶段推进 / 同行开始与结束 / 跃迁告别钩子。
 *
 * <p>设计要点：</p>
 * <ul>
 *   <li>合作区间限制：{@link #ALLOWED_LEVELS}（谷神星—霜原星区间，含地球主世界）；
 *       区间外维度她不会跟随（跟随目标判定见 {@link PayaCompanionEntity}）；</li>
 *   <li>「打造出跃迁引擎后不再跟随」：未来跃迁引擎物品实装后，在合成/获得处调用
 *       {@link #onWarpEngineCrafted(ServerPlayer)} 即触发告别（DEPARTED 为终态）；
 *       框架期已订阅 {@code ItemCraftedEvent} 按 id 兜底识别；</li>
 *   <li>任务目标与完整剧情对话后续补充：任务完成入口调用 {@link #bond(ServerPlayer)}。</li>
 * </ul>
 */
public final class CompanionManager {
    private static final Logger LOGGER = LogManager.getLogger(Etbw4Core.MODID);

    /**
     * 合作区间（谷神星—霜原星区间）：地球主世界（出发前）+ 谷神星 + 霜原星。
     * 跃迁引擎解锁后续星球（灼焰/毒蚀/萨莱娅/蜜渊/奥森利斯等）均不在区间内。
     */
    public static final Set<ResourceKey<Level>> ALLOWED_LEVELS = Set.of(
            Level.OVERWORLD,
            ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("etbw4:ceres")),
            ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("etbw4:glacio"))
    );

    private CompanionManager() {
    }

    /** 当前阶段。 */
    public static CompanionStage stage(ServerLevel level) {
        return CompanionSavedData.get(level.getServer()).stage();
    }

    /** 当前信任玩家（可能为 null）。 */
    @Nullable
    public static ServerPlayer trustedPlayer(ServerLevel level) {
        UUID id = CompanionSavedData.get(level.getServer()).trustedPlayerId();
        if (id == null) return null;
        return level.getServer().getPlayerList().getPlayer(id);
    }

    /** 维度是否在合作区间内。 */
    public static boolean isPhaseAllowed(ResourceKey<Level> dimension) {
        return ALLOWED_LEVELS.contains(dimension);
    }

    /**
     * 任务完成入口（框架占位）：建立信任 → BONDED。
     * 后续任务系统实装后由任务回调调用；她此后会主动请求同行。
     */
    public static void bond(ServerPlayer player) {
        CompanionSavedData data = CompanionSavedData.get(player.server);
        if (data.stage() == CompanionStage.DEPARTED) return; // 已告别为终态
        if (data.stage() == CompanionStage.BONDED || data.stage() == CompanionStage.FOLLOWING) return;
        data.setStage(CompanionStage.BONDED);
        data.setTrustedPlayer(player.getUUID());
        player.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.quest_hint"));
        LOGGER.info("[EtBW4] Paya bonded to {}", player.getName().getString());
    }

    /** 开始同行：BONDED → FOLLOWING，记录同伴实体。 */
    public static void startFollowing(ServerPlayer player, PayaCompanionEntity paya) {
        CompanionSavedData data = CompanionSavedData.get(player.server);
        if (data.stage() == CompanionStage.DEPARTED) return;
        data.setStage(CompanionStage.FOLLOWING);
        data.setTrustedPlayer(player.getUUID());
        data.setCompanion(paya);
        paya.setTrustedPlayer(player.getUUID());
        player.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.follow"));
        player.level().playSound(null, player.blockPosition(),
                SoundEvents.VILLAGER_YES, SoundSource.NEUTRAL, 0.8F, 1.0F);
    }

    /** 解除同行（玩家让她原地等待 / 独立行动）：FOLLOWING → BONDED。 */
    public static void stopFollowing(ServerLevel level) {
        CompanionSavedData data = CompanionSavedData.get(level.getServer());
        if (data.stage() == CompanionStage.FOLLOWING) {
            data.setStage(CompanionStage.BONDED);
            data.setCompanion(null);
        }
    }

    /**
     * 跃迁告别（终态）：打造出跃迁引擎、前往其他星球后她不再跟随。
     * 由跃迁引擎合成钩子调用。
     */
    public static void depart(ServerPlayer player) {
        CompanionSavedData data = CompanionSavedData.get(player.server);
        if (data.stage() == CompanionStage.DEPARTED) return;
        data.setStage(CompanionStage.DEPARTED);
        player.sendSystemMessage(Component.translatable("companion.etbw4_core.paya.depart"));
        player.level().playSound(null, player.blockPosition(),
                SoundEvents.VILLAGER_NO, SoundSource.NEUTRAL, 0.8F, 0.8F);
        LOGGER.info("[EtBW4] Paya departed (warp engine crafted)");
    }

    /**
     * 跃迁引擎合成/获得钩子（框架预留）：未来跃迁引擎物品实装后调用。
     * 当前已由 {@link CompanionEvents#onItemCrafted} 按 id 兜底自动识别。
     */
    public static void onWarpEngineCrafted(ServerPlayer player) {
        depart(player);
    }
}

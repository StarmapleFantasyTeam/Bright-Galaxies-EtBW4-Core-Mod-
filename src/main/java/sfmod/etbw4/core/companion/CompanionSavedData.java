package sfmod.etbw4.core.companion;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * 帕娅同伴状态的世界存档（SavedData）：阶段 / 信任玩家 / 同伴实体 UUID。
 * 每个世界一份，随世界持久化；单机（集成服务器）与专用服务器均生效。
 */
public final class CompanionSavedData extends SavedData {

    private static final String DATA_NAME = "etbw4_paya_companion";

    private CompanionStage stage = CompanionStage.NOT_MET;
    @Nullable private UUID trustedPlayerId;
    @Nullable private UUID companionId;

    public static CompanionSavedData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(CompanionSavedData::new, CompanionSavedData::load, null), DATA_NAME);
    }

    public CompanionStage stage() {
        return stage;
    }

    public void setStage(CompanionStage stage) {
        this.stage = stage;
        this.setDirty();
    }

    @Nullable
    public UUID trustedPlayerId() {
        return trustedPlayerId;
    }

    public void setTrustedPlayer(@Nullable UUID id) {
        this.trustedPlayerId = id;
        this.setDirty();
    }

    @Nullable
    public UUID companionId() {
        return companionId;
    }

    public void setCompanion(@Nullable Entity entity) {
        this.companionId = entity != null ? entity.getUUID() : null;
        this.setDirty();
    }

    @Override
    public CompoundTag save(CompoundTag tag, net.minecraft.core.HolderLookup.Provider provider) {
        tag.putString("Stage", stage.name());
        if (trustedPlayerId != null) tag.putUUID("TrustedPlayer", trustedPlayerId);
        if (companionId != null) tag.putUUID("Companion", companionId);
        return tag;
    }

    public static CompanionSavedData load(CompoundTag tag, net.minecraft.core.HolderLookup.Provider provider) {
        CompanionSavedData data = new CompanionSavedData();
        try {
            data.stage = CompanionStage.valueOf(tag.getString("Stage"));
        } catch (IllegalArgumentException ignored) {
            data.stage = CompanionStage.NOT_MET;
        }
        if (tag.hasUUID("TrustedPlayer")) data.trustedPlayerId = tag.getUUID("TrustedPlayer");
        if (tag.hasUUID("Companion")) data.companionId = tag.getUUID("Companion");
        return data;
    }

    /** 兼容旧 API 的辅助（数据路径展示用）。 */
    public static ResourceLocation id() {
        return ResourceLocation.fromNamespaceAndPath("etbw4_core", DATA_NAME);
    }
}

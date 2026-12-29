package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.block.entity.EnergyStorageBlockEntity;

import java.util.function.Supplier;

/** 方块实体注册表。 */
public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Etbw4Core.MODID);

    public static final Supplier<BlockEntityType<EnergyStorageBlockEntity>> ENERGY_STORAGE =
            BLOCK_ENTITIES.register("energy_storage", () -> BlockEntityType.Builder.of(
                    EnergyStorageBlockEntity::new, ModBlocks.ENERGY_STORAGE.get()).build(null));

    public static final Supplier<BlockEntityType<sfmod.etbw4.core.block.entity.StarlightChargerBlockEntity>> STARLIGHT_CHARGER =
            BLOCK_ENTITIES.register("starlight_charger", () -> BlockEntityType.Builder.of(
                    sfmod.etbw4.core.block.entity.StarlightChargerBlockEntity::new,
                    ModBlocks.STARLIGHT_CHARGER.get(),
                    ModBlocks.STARLIGHT_CHARGER_MK2.get(),
                    ModBlocks.STARLIGHT_CHARGER_MK3.get(),
                    ModBlocks.STARLIGHT_CHARGER_CREATIVE.get()).build(null));

    /** 星体唱片机（14081）：一个类型绑定三级方块，槽位数按方块种类判定。 */
    public static final Supplier<BlockEntityType<sfmod.etbw4.core.jukebox.StarJukeboxBlockEntity>> STAR_JUKEBOX =
            BLOCK_ENTITIES.register("star_jukebox", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new sfmod.etbw4.core.jukebox.StarJukeboxBlockEntity(pos, state,
                            sfmod.etbw4.core.jukebox.StarJukeboxBlock.slotsOf(state)),
                    ModBlocks.STAR_JUKEBOX_MK1.get(),
                    ModBlocks.STAR_JUKEBOX_MK2.get(),
                    ModBlocks.STAR_JUKEBOX_MK3.get()).build(null));

    private ModBlockEntities() {
    }
}

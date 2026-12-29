package sfmod.etbw4.core.planet;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

/**
 * 萨莱娅星注册键（从 1.20.1 版本移植，命名空间 etbw4）：
 * 维度 etbw4:saleia 与其主群系 etbw4:saleia_biome。
 */
public final class SaleiaKeys {

    public static final ResourceLocation SALEIA_ID =
            ResourceLocation.fromNamespaceAndPath("etbw4", "saleia");
    public static final ResourceKey<Level> SALEIA_DIMENSION =
            ResourceKey.create(Registries.DIMENSION, SALEIA_ID);
    public static final ResourceKey<Biome> SALEIA_BIOME =
            ResourceKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath("etbw4", "saleia_biome"));

    private SaleiaKeys() {
    }
}

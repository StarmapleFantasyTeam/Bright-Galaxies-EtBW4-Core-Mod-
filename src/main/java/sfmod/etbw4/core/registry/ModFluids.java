package sfmod.etbw4.core.registry;

import java.util.function.Consumer;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.fluid.GlowWaterFluid;

/**
 * 流体注册表（V7.0 §六.3-4）：荧光水。
 * 光照 8 / 密度粘度同水 / 桶装音效沿用原版水桶。
 */
public final class ModFluids {
    /** FluidType 注册（NeoForge 自有注册表，先于 Fluid 挂载）。 */
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Etbw4Core.MODID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, Etbw4Core.MODID);

    /** 荧光水 FluidType：贴图自发光配色（青绿辉光），水下雾偏青。 */
    public static final DeferredHolder<FluidType, FluidType> GLOW_WATER_TYPE = FLUID_TYPES.register("glow_water",
            () -> new FluidType(FluidType.Properties.create()
                    .lightLevel(8)
                    .density(1000)
                    .viscosity(1000)
                    .temperature(300)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                    .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)) {
                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        private static final int TINT = 0xC748F2DC; // 半透明青绿（ARGB，alpha≈0.78）

                        @Override
                        public net.minecraft.resources.ResourceLocation getStillTexture() {
                            return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    Etbw4Core.MODID, "block/glow_water_still");
                        }

                        @Override
                        public net.minecraft.resources.ResourceLocation getFlowingTexture() {
                            return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    Etbw4Core.MODID, "block/glow_water_flow");
                        }

                        @Override
                        public int getTintColor() {
                            return TINT;
                        }
                    });
                }
            });

    /** 荧光水源（湖面形态，桶可采集）。 */
    public static final DeferredHolder<Fluid, GlowWaterFluid.Source> GLOW_WATER = FLUIDS.register("glow_water",
            () -> new GlowWaterFluid.Source());
    /** 荧光水流动态。 */
    public static final DeferredHolder<Fluid, GlowWaterFluid.Flowing> GLOW_WATER_FLOWING = FLUIDS.register("glow_water_flowing",
            () -> new GlowWaterFluid.Flowing());

    private ModFluids() {
    }
}

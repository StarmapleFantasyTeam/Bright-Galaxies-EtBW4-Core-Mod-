package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;

import java.util.function.Supplier;

/** 菜单注册表。 */
public final class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, Etbw4Core.MODID);

    /** 储能舱电池菜单（demo19.1）：右击储能舱打开，4 电池槽。 */
    public static final Supplier<MenuType<sfmod.etbw4.core.terminal.EnergyStorageMenu>> ENERGY_STORAGE =
            MENU_TYPES.register("energy_storage", () -> new MenuType<>(
                    (IContainerFactory<sfmod.etbw4.core.terminal.EnergyStorageMenu>)
                            sfmod.etbw4.core.terminal.EnergyStorageMenu::networkCreate,
                    FeatureFlagSet.of(FeatureFlags.VANILLA)));

    /** 星体唱片机菜单（14083）：容器式物品栏，唱片槽仅接受已绑定歌曲的唱片。 */
    public static final Supplier<MenuType<sfmod.etbw4.core.jukebox.StarJukeboxMenu>> STAR_JUKEBOX =
            MENU_TYPES.register("star_jukebox", () -> new MenuType<>(
                    (IContainerFactory<sfmod.etbw4.core.jukebox.StarJukeboxMenu>)
                            sfmod.etbw4.core.jukebox.StarJukeboxMenu::new,
                    FeatureFlagSet.of(FeatureFlags.VANILLA)));

    private ModMenuTypes() {
    }
}

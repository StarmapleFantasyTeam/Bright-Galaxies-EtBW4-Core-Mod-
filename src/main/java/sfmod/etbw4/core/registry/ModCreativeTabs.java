package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;
import sfmod.etbw4.core.Etbw4Core;

import java.util.function.Supplier;

/** 创造模式标签页。 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Etbw4Core.MODID);

    public static final Supplier<CreativeModeTab> MAIN = CREATIVE_TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.etbw4_core.main"))
                    .icon(() -> new ItemStack(ModItems.STAR_BATTERY.get()))
                    .displayItems((parameters, output) -> {                        acceptBlock(output, ModBlocks.ENERGY_STORAGE.get());
                        acceptBlock(output, ModBlocks.CHARGE_PAD.get());
                        acceptBlock(output, ModBlocks.STARLIGHT_CHARGER.get());
                        acceptBlock(output, ModBlocks.STARLIGHT_CHARGER_MK2.get());
                        acceptBlock(output, ModBlocks.STARLIGHT_CHARGER_MK3.get());
                        acceptBlock(output, ModBlocks.STARLIGHT_CHARGER_CREATIVE.get());                        output.accept(ModItems.STAR_BATTERY.get());
                        output.accept(ModItems.STAR_CORE.get());
                        output.accept(ModItems.GALAXY_ESSENCE.get());
                        output.accept(ModItems.HEAT_RESIST_MODULE.get());
                        output.accept(ModItems.ENV_MODULE.get());
                        output.accept(ModItems.FIELD_DEVICE.get());
                        output.accept(ModItems.ALIEN_MASK.get());
                        // 星际通信模块（通信系统归属核心模组：安装到飞船，按 G 远程通信）
                        output.accept(ModItems.INTERSTELLAR_COMM_MODULE.get());                        acceptBlock(output, ModBlocks.ICE_CRYSTAL.get());
                        output.accept(ModItems.WINDRITE_SHARDS.get());
                        output.accept(ModItems.WINDRITE_GEM.get());
                        acceptBlock(output, ModBlocks.WINDRITE_BLOCK.get());
                        // 星体唱片机（14081）三级
                        acceptBlock(output, ModBlocks.STAR_JUKEBOX_MK1.get());
                        acceptBlock(output, ModBlocks.STAR_JUKEBOX_MK2.get());
                        acceptBlock(output, ModBlocks.STAR_JUKEBOX_MK3.get());
                        output.accept(ModItems.VOLCANIC_FRAGMENT.get());
                        acceptBlock(output, ModBlocks.CRYORA_ROCK.get());
                        acceptBlock(output, ModBlocks.KAUSIA_STONE.get());
                        acceptBlock(output, ModBlocks.KAUSIA_FLAME_PLAIN_ROCK.get());
                        acceptBlock(output, ModBlocks.KAUSIA_GEYSER.get());
                        acceptBlock(output, ModBlocks.KAUSIA_DEEPGROUND_ROCK.get());
                        acceptBlock(output, ModBlocks.KAUSIA_SURFACE_ROCK.get());
                        acceptBlock(output, ModBlocks.KAUSIA_ASH_FOREST_GRASS.get());
                        acceptBlock(output, ModBlocks.KAUSIA_ASH_SOIL.get());
                        acceptBlock(output, ModBlocks.KAUSIA_ASH_WOOD.get());
                        acceptBlock(output, ModBlocks.KAUSIA_ASH_PLANKS.get());
                        output.accept(ModItems.ASH_FRAGMENT.get());
                        acceptBlock(output, ModBlocks.CERES_SURFACE_ROCK.get());
                        acceptBlock(output, ModBlocks.CERES_DEEPGROUND_ROCK.get());
                        acceptBlock(output, ModBlocks.PLUTO_BROWN_ROCK.get());
                        acceptBlock(output, ModBlocks.PLUTO_ICY_ROCK.get());
                        acceptBlock(output, ModBlocks.PLUTO_RED_ROCK.get());
                        acceptBlock(output, ModBlocks.PLUTO_NITROGEN_CRYSTAL.get());
                        acceptBlock(output, ModBlocks.SEDNA_ROCK.get());
                        acceptBlock(output, ModBlocks.SEDNA_ETHANE_ICE.get());
                        acceptBlock(output, ModBlocks.SEDNA_THOLIN_CRYSTAL.get());
                        acceptBlock(output, ModBlocks.OORT_COMET_ICE.get());
                        acceptBlock(output, ModBlocks.VOLCANIC_ROCK.get());
                        acceptBlock(output, ModBlocks.BROTIA_ROCK.get());
                        acceptBlock(output, ModBlocks.MELABYSS_ROCK.get());
                        acceptBlock(output, ModBlocks.MELABYSS_CARAMEL_SEA.get());
                        acceptBlock(output, ModBlocks.MELABYSS_VANILLA_FOREST.get());
                        acceptBlock(output, ModBlocks.MELABYSS_STRAWBERRY_MOUNTAIN.get());
                        acceptBlock(output, ModBlocks.MELABYSS_LOLLIPOP_FOREST.get());
                        acceptBlock(output, ModBlocks.MELABYSS_CHOCOLATE_CANYON.get());
                        acceptBlock(output, ModBlocks.MELABYSS_BLUEBERRY_FIREFLY.get());
                        acceptBlock(output, ModBlocks.MELABYSS_CORN_MOUNTAIN.get());
                        acceptBlock(output, ModBlocks.SALEIA_ROCK.get());
                        acceptBlock(output, ModBlocks.PROXIMA_B_ROCK.get());
                        acceptBlock(output, ModBlocks.BROTIA_TENDRIL.get());
                        acceptBlock(output, ModBlocks.BROTIA_SPORE.get());
                        acceptBlock(output, ModBlocks.BROTIA_BLIGHT.get());
                        output.accept(ModItems.FLAME_KNIGHT_SPAWN_EGG.get());
                        output.accept(ModItems.CORRUPTION_DRAGON_SPAWN_EGG.get());
                        output.accept(ModItems.ASTEROID_SKULL_SPAWN_EGG.get());
                        // 帕娅（同伴 NPC，框架测试）
                        output.accept(ModItems.PAYA_SPAWN_EGG.get());
                        // 荧光水 / 荧光鱼（萤火花海）
                        output.accept(ModItems.GLOW_WATER_BUCKET.get());
                        output.accept(ModItems.GLOW_FISH.get());
                        output.accept(ModItems.GLOW_FISH_BUCKET.get());
                        output.accept(ModItems.GLOW_FISH_SPAWN_EGG.get());
                        // 萨莱娅生态（14097）：6 群系地表 + 银木蝶机制
                        acceptBlock(output, ModBlocks.SALEIA_AZURE_GROUND.get());
                        acceptBlock(output, ModBlocks.SALEIA_AMBER_GROUND.get());
                        acceptBlock(output, ModBlocks.SALEIA_SILVER_GROUND.get());
                        acceptBlock(output, ModBlocks.SALEIA_VERDANT_GROUND.get());
                        acceptBlock(output, ModBlocks.SALEIA_FIREFLY_GROUND.get());
                        acceptBlock(output, ModBlocks.SALEIA_GLASS_GROUND.get());
                        acceptBlock(output, ModBlocks.SILVER_GLITTER.get());
                        output.accept(ModItems.SILVER_MOTH_WING.get());
                        output.accept(ModItems.SILVER_MOTH_SPAWN_EGG.get());
                        output.accept(ModItems.GLOW_WATER_BOTTLE.get());
                        // 唱片《星际航线》(Stellar Travels)（非剧情演出 CG 内插曲，将来由特定任务获得）
                        output.accept(ModItems.MUSIC_DISC_STAR_VOYAGE.get());
                        // 彩蛋唱片《霜原跃迁 · 旋律变奏版》（非叙事曲，单独发行的彩蛋）
                        output.accept(ModItems.MUSIC_DISC_GLACIO_WARPS_VARIATION.get());
                    })
                    .build());

    /** 安全注册方块物品：未注册 BlockItem 的方块静默跳过，避免 accept(AIR) 崩溃。 */
    private static void acceptBlock(CreativeModeTab.Output output, Block block) {
        Item item = block.asItem();
        if (item != Items.AIR) {
            output.accept(new ItemStack(item));
        }
    }

    private ModCreativeTabs() {
    }
}

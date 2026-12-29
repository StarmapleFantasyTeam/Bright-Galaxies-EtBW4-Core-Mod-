package sfmod.etbw4.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import sfmod.etbw4.core.Etbw4Core;
import sfmod.etbw4.core.entity.AsteroidSkullEntity;
import sfmod.etbw4.core.entity.BlazeSpiritEntity;
import sfmod.etbw4.core.entity.CorruptionDragonEntity;
import sfmod.etbw4.core.entity.FlameKnightEntity;
import sfmod.etbw4.core.entity.GlowFishEntity;

/**
 * 实体注册表（V5.2 §BOSS）。
 * 两个 BOSS 均<b>不注册自然生成</b>，由刷怪蛋（ModItems）手动召唤测试。
 */
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Etbw4Core.MODID);

    /** 烈焰骑士：灼焰星 BOSS，1760 血 / 二阶段 &lt;800。 */
    public static final DeferredHolder<EntityType<?>, EntityType<FlameKnightEntity>> FLAME_KNIGHT =
            ENTITY_TYPES.register("flame_knight", () -> EntityType.Builder
                    .<FlameKnightEntity>of(FlameKnightEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 2.4f)
                    .clientTrackingRange(10)
                    .fireImmune()
                    .build("flame_knight"));

    /** 腐化飞龙：毒蚀星 BOSS，2060 血 / 二阶段 &lt;1000。 */
    public static final DeferredHolder<EntityType<?>, EntityType<CorruptionDragonEntity>> CORRUPTION_DRAGON =
            ENTITY_TYPES.register("corruption_dragon", () -> EntityType.Builder
                    .<CorruptionDragonEntity>of(CorruptionDragonEntity::new, MobCategory.MONSTER)
                    .sized(1.8f, 1.4f)
                    .clientTrackingRange(12)
                    .fireImmune()
                    .build("corruption_dragon"));

    /** 小行星骷髅：谷神星必战小型 BOSS，830 血 / 无二阶段。 */
    public static final DeferredHolder<EntityType<?>, EntityType<AsteroidSkullEntity>> ASTEROID_SKULL =
            ENTITY_TYPES.register("asteroid_skull", () -> EntityType.Builder
                    .<AsteroidSkullEntity>of(AsteroidSkullEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.0f)
                    .clientTrackingRange(10)
                    .build("asteroid_skull"));

    /** 荧光鱼：萤火花海荧光水湖群游鱼（WATER_AMBIENT；只能在荧光水中钓到）。 */
    public static final DeferredHolder<EntityType<?>, EntityType<GlowFishEntity>> GLOW_FISH =
            ENTITY_TYPES.register("glow_fish", () -> EntityType.Builder
                    .<GlowFishEntity>of(GlowFishEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.5f, 0.3f)
                    .clientTrackingRange(4)
                    .build("glow_fish"));

    /** 帕娅：同伴 NPC（框架版；不自然生成，剧情/刷怪蛋手动放置）。 */
    public static final DeferredHolder<EntityType<?>, EntityType<sfmod.etbw4.core.companion.PayaCompanionEntity>> PAYA =
            ENTITY_TYPES.register("paya", () -> EntityType.Builder
                    .<sfmod.etbw4.core.companion.PayaCompanionEntity>of(sfmod.etbw4.core.companion.PayaCompanionEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.9f)
                    .clientTrackingRange(10)
                    .build("paya"));

    /** 银木蝶（萨莱娅 · 银树森林）：半敌对飞行生物；非自然生成，仅破坏银光屑堆触发。
     *  占位模型用 shadow_troll（geckolib），正式蝶形模型后续替换。 */
    public static final DeferredHolder<EntityType<?>, EntityType<sfmod.etbw4.core.entity.SilverMothEntity>> SILVER_MOTH =
            ENTITY_TYPES.register("silver_moth", () -> EntityType.Builder
                    .<sfmod.etbw4.core.entity.SilverMothEntity>of(sfmod.etbw4.core.entity.SilverMothEntity::new, MobCategory.MONSTER)
                    .sized(0.5f, 0.4f)
                    .clientTrackingRange(8)
                    .build("silver_moth"));

    /** 炽灵：灼焰星自然生成敌对飞行生物，取代烈焰人；火球 + 火焰射线（植物→枯树枝 / 草→灰烬土 / 5×5 水蒸发）。 */
    public static final DeferredHolder<EntityType<?>, EntityType<BlazeSpiritEntity>> BLAZE_SPIRIT =
            ENTITY_TYPES.register("blaze_spirit", () -> EntityType.Builder
                    .<BlazeSpiritEntity>of(BlazeSpiritEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.8f)
                    .clientTrackingRange(10)
                    .fireImmune()
                    .build("blaze_spirit"));

    private ModEntities() {
    }
}

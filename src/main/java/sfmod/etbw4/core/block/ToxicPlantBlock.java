package sfmod.etbw4.core.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 毒蚀星（Brotia）植被方块。
 *
 * <p>构造参数 {@code poisonous} 决定该植物是否带毒：带毒植物在实体穿行其内时，
 * 施加与腐化飞龙同源的腐蚀效果（{@link MobEffects#POISON} II）。部分植被带毒、
 * 部分不带毒（紫色藤蔓安全、紫色孢簇/绿色疫蔓带毒），对应「微量剧毒植被」设定。
 * 毒蚀星环境的常驻负面（剧毒 II + 缓慢 II）由 {@code PlanetEnvHandler} 结合
 * 外星防毒面具饰品结算，与植株接触毒互不影响。</p>
 */
public class ToxicPlantBlock extends BushBlock {

    public static final MapCodec<ToxicPlantBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    propertiesCodec(),
                    Codec.BOOL.fieldOf("poisonous").forGetter(b -> b.poisonous)
            ).apply(instance, ToxicPlantBlock::new));

    private final boolean poisonous;

    public ToxicPlantBlock(BlockBehaviour.Properties properties, boolean poisonous) {
        super(properties);
        this.poisonous = poisonous;
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    /** 带毒植株：实体（非创造/旁观玩家）穿行时施加剧毒 II（4 秒）。 */
    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (poisonous && !level.isClientSide && entity instanceof LivingEntity living) {
            boolean exempt = entity instanceof Player player
                    && (player.isCreative() || player.isSpectator());
            if (!exempt) {
                living.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 1));
            }
        }
        super.entityInside(state, level, pos, entity);
    }

    /** 地表散布后稳定留存，不依赖特定基底。 */
    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }
}

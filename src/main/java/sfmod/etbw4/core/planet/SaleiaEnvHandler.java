package sfmod.etbw4.core.planet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import sfmod.etbw4.core.compat.CuriosCompat;
import sfmod.etbw4.core.planet.env.PlanetEnvs;
import sfmod.etbw4.core.planet.env.PlanetWeatherState;
import me.moltea.unbound.api.notice.Notices;
import me.moltea.unbound.api.notice.NoticeKind;
import sfmod.etbw4.core.registry.ModBlocks;
import sfmod.etbw4.core.block.SilverGlitterHeapBlock;

/**
 * 萨莱娅星环境机制（从 1.20.1 版本移植，§1 / §2）：
 *
 * <ul>
 *   <li><b>30 小时昼夜</b>：每 5 tick 把 dayTime 回拨 1，昼夜周期拉伸到
 *       30000 tick = 1.25 地球日；</li>
 *   <li><b>3.18 atm 大气压 / 1.26G 重力</b>：无防护持续 Debuff（维度级）——
 *       缓慢 II、虚弱 II、挖掘疲劳 I；
 *       大气压调节器（Curios）→ 消缓慢 II / 挖掘疲劳 I，虚弱 II 降为 I；
 *       引力稳定装置（Curios）→ 消剩余虚弱 I；双持完全豁免；</li>
 *   <li><b>1.26G 重力</b>：由 Stellaris 的 gravity 字段（12.36 m/s²）作用于实体物理。</li>
 * </ul>
 */
public final class SaleiaEnvHandler {

    private SaleiaEnvHandler() {
    }

    /** 萨莱娅昼夜周期（tick）：30 小时 = 30000 tick（1.25 MC 日）。 */
    public static final long DAY_LENGTH = 30_000L;
    /** 夜间起点 / 终点（dayTime % 30000）：黄昏 13000 ~ 黎明 23000（约 10 小时夜）。 */
    private static final long NIGHT_START = 13_000L;
    private static final long NIGHT_END = 23_000L;
    /** 银树飘落单轮时长上限（秒）。 */
    private static final int FALL_DURATION_SECONDS = 420;

    /** 每个服务器 tick 调用（仅萨莱娅星维度）。 */
    public static void serverTick(ServerLevel level) {
        if (!SaleiaKeys.SALEIA_DIMENSION.equals(level.dimension())) return;
        long time = level.getGameTime();

        // 30 小时昼夜（1.25 地球日）
        if (time % 5 == 0) {
            level.setDayTime(level.getDayTime() - 1);
        }

        // 银树飘落天气（V2.5 §4.4）：仅夜间、天亮强制结束
        tickSilverFall(level, time);

        // 环境惩罚：每 2 秒结算一次
        if (time % 40 == 0) {
            for (ServerPlayer player : level.players()) {
                applyEnvironment(player);
            }
        }
    }

    /** 当前是否萨莱娅夜间（按 30000 tick 周期自算，不用 level.isNight()）。 */
    public static boolean isSaleiaNight(ServerLevel level) {
        long dayTime = ((level.getDayTime() % DAY_LENGTH) + DAY_LENGTH) % DAY_LENGTH;
        return dayTime >= NIGHT_START && dayTime < NIGHT_END;
    }

    /**
     * 银树飘落天气（V2.5 §4.4）：夜间随机触发（维度级），仅银树森林群系生成光屑层，
     * 每位置 ≤3 层；天亮立即结束（清状态、停止生成），已生成的光屑堆保留。
     */
    private static void tickSilverFall(ServerLevel level, long time) {
        boolean night = isSaleiaNight(level);
        PlanetEnvs.WeatherKind current = PlanetWeatherState.current(level);

        // 天亮强制结束：清掉飘落状态（已存光屑堆不动）
        if (!night && current == PlanetEnvs.WeatherKind.SILVER_FALL) {
            PlanetWeatherState.clear(level);
            return;
        }

        // 夜间随机触发（每 5 秒判定一次，低概率）
        if (night && current == PlanetEnvs.WeatherKind.NONE && time % 100 == 0) {
            if (level.random.nextFloat() < 0.20F) {
                PlanetWeatherState.set(level, PlanetEnvs.WeatherKind.SILVER_FALL,
                        FALL_DURATION_SECONDS);
                // 局部天气：触发时引导玩家前往银树森林群系见证（Unbound HINT 通知栏）
                Component guide = Component.translatable("msg.etbw4_core.weather.silver_fall");
                for (ServerPlayer p : level.players()) {
                    try {
                        Notices.send(p, NoticeKind.HINT, guide);
                    } catch (RuntimeException e) {
                        // unbound 版本差异兜底：退回原 actionbar
                        p.displayClientMessage(guide, true);
                    }
                }
            }
        }

        // 飘落期间：每 3 秒在玩家附近银树森林群系生成一层光屑（≤3 层）
        if (current == PlanetEnvs.WeatherKind.SILVER_FALL && time % 60 == 0) {
            for (ServerPlayer player : level.players()) {
                spawnGlitterNear(level, player);
            }
        }
    }

    /** 在玩家附近随机点寻找银树森林群系地表，生成/叠加一层银光屑（≤3 层）。 */
    private static void spawnGlitterNear(ServerLevel level, ServerPlayer player) {
        for (int attempt = 0; attempt < 12; attempt++) {
            int dx = level.random.nextInt(33) - 16;
            int dz = level.random.nextInt(33) - 16;
            BlockPos base = player.blockPosition().offset(dx, 0, dz);
            ResourceKey<Biome> biome = level.getBiome(base).unwrapKey().orElse(null);
            if (biome == null || !"saleia_silver".equals(biome.location().getPath())) continue;

            // 从头部向下找第一个实心地表
            BlockPos surface = level.getHeightmapPos(
                    net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, base);
            BlockPos target = surface.above();
            BlockState cur = level.getBlockState(target);
            if (cur.is(ModBlocks.SILVER_GLITTER.get())) {
                int layers = cur.getValue(SilverGlitterHeapBlock.LAYERS);
                if (layers < SilverGlitterHeapBlock.MAX_LAYERS) {
                    level.setBlock(target, cur.setValue(SilverGlitterHeapBlock.LAYERS, layers + 1), 3);
                }
                return;
            }
            if (cur.isAir() && level.getBlockState(surface).canOcclude()) {
                level.setBlock(target, ModBlocks.SILVER_GLITTER.get().defaultBlockState(), 3);
                return;
            }
        }
    }

    private static void applyEnvironment(Player player) {
        if (player.isCreative() || player.isSpectator()) return;

        // Curios 饰品 ID 从 SERVER 配置读取（房主权威，配置化）
        net.minecraft.resources.ResourceLocation regulatorId = net.minecraft.resources.ResourceLocation.tryParse(
                safeConfig(sfmod.etbw4.core.config.Etbw4Config.SALEIA_PRESSURE_ITEM.get(),
                        "etbw4_core:env_module"));
        net.minecraft.resources.ResourceLocation stabilizerId = net.minecraft.resources.ResourceLocation.tryParse(
                safeConfig(sfmod.etbw4.core.config.Etbw4Config.SALEIA_GRAVITY_ITEM.get(),
                        "etbw4_core:field_device"));
        boolean regulator = regulatorId != null && CuriosCompat.hasCurio(player, regulatorId);
        boolean stabilizer = stabilizerId != null && CuriosCompat.hasCurio(player, stabilizerId);

        // 缓慢 II / 挖掘疲劳 I：气压负荷，由大气压调节器豁免
        applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, regulator ? null : 1);
        applyOrRemove(player, MobEffects.DIG_SLOWDOWN, regulator ? null : 0);

        // 虚弱：II 起步；调节器降至 I；稳定装置归零（双持完全豁免）
        int weakness = regulator && stabilizer ? 0 : regulator ? 1 : 2;
        applyOrRemove(player, MobEffects.WEAKNESS, weakness == 0 ? null : weakness - 1);
    }

    /**
     * 应用或解除效果。amplifier 为 null 表示解除；
     * 仅覆盖"本系统施加"的效果（duration ≤ 100），不干扰药水等其他来源。
     *
     * <p>1.21.1 起 LivingEntity 效果 API 全部改为 {@link Holder}{@code <MobEffect>}。
     */
    private static void applyOrRemove(Player player, Holder<MobEffect> effect,
                                      Integer amplifier) {
        MobEffectInstance current = player.getEffect(effect);
        if (amplifier == null) {
            if (current != null && current.getDuration() <= 100 && current.getAmplifier() <= 1) {
                player.removeEffect(effect);
            }
            return;
        }
        if (current != null && current.getAmplifier() > amplifier) {
            player.removeEffect(effect);
            current = null;
        }
        if (current == null
                || (current.getAmplifier() == amplifier && current.getDuration() < 60)) {
            player.addEffect(new MobEffectInstance(effect, 100, amplifier, true, false, true));
        }
    }

    /** 防御式读 SERVER 配置字符串：物理客户端 / 配置未就绪时回落默认值。 */
    private static String safeConfig(String value, String fallback) {
        try {
            return value != null && !value.isBlank() ? value : fallback;
        } catch (Throwable t) {
            return fallback;
        }
    }
}

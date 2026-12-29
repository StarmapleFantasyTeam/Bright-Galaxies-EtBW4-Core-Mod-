package sfmod.etbw4.core.planet.env;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import sfmod.etbw4.core.registry.ModBlocks;
import sfmod.etbw4.core.registry.ModItems;
import sfmod.etbw4.core.compat.CuriosCompat;
import sfmod.etbw4.core.planet.SaleiaEnvHandler;
import me.moltea.unbound.api.notice.Notices;
import me.moltea.unbound.api.notice.NoticeKind;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 星球环境处理器（V5.2 §6.2）：统一驱动全部已实装星球的环境框架。
 *
 * <p>每 tick 由 {@code ServerEvents.onLevelTick} 调用一次（仅星球维度）：</p>
 * <ol>
 *   <li><b>萨莱娅</b>：30 小时昼夜 + 大气/重力 Debuff（沿用 {@link SaleiaEnvHandler}）；</li>
 *   <li><b>天气状态机</b>：晴期每 1,200 判定刻以星球概率开启原生雨——
 *       寒涡星视为<b>冰雹雨</b>（70% / 28,000 刻）、灼焰星视为<b>烈焰雨</b>（40% / 32,800 刻），
 *       开启时向维度内玩家广播提示；</li>
 *   <li><b>冰雹资源窗口</b>：冰雹期间按 64 格网格在地表生成<b>冰晶</b>；</li>
 *   <li><b>余烬延迟</b>：烈焰雨停后 100 刻（5 秒）内仍对露天无防护玩家持续点燃
 *       （对抗原版"雨停/淋雨灭火"，表现为着火不立刻灭）；</li>
 *   <li><b>环境威胁</b>（每 2 秒结算，创造/旁观豁免）：
 *       极寒冻伤（环境调节模块豁免）、高温灼烧（抗热模块豁免）、
 *       毒蚀星剧毒 II + 缓慢 II + 护甲损耗（外星防毒面具豁免）、
 *       糖浆黏滞（环境调节模块豁免）；</li>
 *   <li>玩家进入不同星球时首次以 actionbar 提示对应环境威胁（不刷屏）。</li>
 * </ol>
 */
public final class PlanetEnvHandler {

    private PlanetEnvHandler() {
    }

    /** 天气判定节拍（刻）：晴期每 1,200 刻做一次转雨判定。 */
    private static final int WEATHER_CHECK_INTERVAL = 1200;
    /** 寒涡星天气分配：风晶冰雹（资源型，常态）占比；余下为极端型寒涡风暴（视野削减 20%）。 */
    private static final float HAIL_CHANCE = 0.67f;
    /** 保底晴期（刻）：雨停后至少晴 12,000 刻（10 分钟）再开始转雨判定，
     *  避免高触发概率（寒涡星 70%）下天气近乎连续。 */
    private static final int MIN_CLEAR_TICKS = 12_000;
    /** 环境威胁结算节拍（刻）。 */
    private static final int ENV_INTERVAL = 40;
    /** 灼焰星点燃节拍（刻）：对抗原版雨中灭火，保证持续燃烧。 */
    private static final int IGNITE_INTERVAL = 20;

    /** 烈焰雨余烬截止时间（gameTime）→ 按维度。 */
    private static final Map<net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level>, Long> EMBER_UNTIL =
            new HashMap<>();

    /** 保底晴期截止时间（gameTime）→ 按维度：雨停时写入，到期前不再判定转雨。 */
    private static final Map<net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level>, Long> CLEAR_UNTIL =
            new HashMap<>();

    /** 玩家最近所在星球（用于"进入新星球时提示一次"）。 */
    private static final Map<UUID, PlanetEnvs> LAST_ENV = new HashMap<>();

    public static void serverTick(ServerLevel level) {
        PlanetEnvs env = PlanetEnvs.byDimension(level.dimension());
        if (env == null) {
            // 玩家回到非星球维度：清除记忆，下次进入星球会再提示
            for (ServerPlayer p : level.players()) {
                LAST_ENV.remove(p.getUUID());
            }
            return;
        }

        long time = level.getGameTime();

        // ① 萨莱娅：昼夜拉伸 + 大气/重力 Debuff
        if (env == PlanetEnvs.SALEIA) {
            SaleiaEnvHandler.serverTick(level);
        }

        // ② 天气状态机
        tickWeather(level, env, time);

        // ③ 风晶资源窗口：风晶冰雹期间按 64 格网格生成冰晶（速率保持现状：每 200 刻）
        if (PlanetWeatherState.current(level) == PlanetEnvs.WeatherKind.WINDRITE_HAIL
                && time % 200 == 0) {
            trySpawnIceCrystals(level);
        }

        // ④ 灼焰星点燃节拍（烈焰雨期 + 余烬期）
        if (env == PlanetEnvs.KAUSIA && time % IGNITE_INTERVAL == 0) {
            tickIgnition(level, time);
        }

        // ⑥ 天气特效：烈焰雨火焰粒子雨 / 寒涡风暴定向斜雪 + 风推（原版级视觉密度）
        tickWeatherFX(level, env, time);

        // ⑤ 环境威胁结算
        if (time % ENV_INTERVAL == 0) {
            for (ServerPlayer player : level.players()) {
                applyEnvironment(level, env, player, time);
            }
        }
    }

    // ------------------------------------------------------------------
    // 天气状态机
    // ------------------------------------------------------------------

    private static void tickWeather(ServerLevel level, PlanetEnvs env, long time) {
        if (env.weather() == PlanetEnvs.WeatherKind.NONE) return;
        if (time % WEATHER_CHECK_INTERVAL != 0) return;

        // 自定义天气事件进行中：等它自然到期（到期后回晴，进入保底晴期判定）
        if (PlanetWeatherState.current(level) != PlanetEnvs.WeatherKind.NONE) {
            CLEAR_UNTIL.remove(level.dimension());
            return;
        }

        // 刚转晴：写入保底晴期截止（天气事件结束后至少晴 MIN_CLEAR_TICKS 再判定）
        CLEAR_UNTIL.computeIfAbsent(level.dimension(), k -> time + MIN_CLEAR_TICKS);
        Long clearUntil = CLEAR_UNTIL.get(level.dimension());
        if (time < clearUntil) {
            return;
        }

        // 晴期（保底已过）：以星球概率开启自定义天气事件（触发机制保持现状，未改动）
        if (level.random.nextFloat() < env.weatherChance()) {
            // 寒涡星两种天气：冰雹 67% / 寒涡风暴（极端型）33%；其余星球只有主天气
            PlanetEnvs.WeatherKind kind = env.weather();
            if (env.altWeather() != PlanetEnvs.WeatherKind.NONE
                    && level.random.nextFloat() < HAIL_CHANCE) {
                kind = env.altWeather();
            }
            PlanetWeatherState.set(level, kind, env.weatherDuration() / 20);

            // 主提示 + 该天气专属的附加说明（风暴=视野削减 / 冰雹=视野正常），
            // 走 Unbound 通知栏 HINT（蓝色感叹号）显示；失败兜底回 actionbar
            Component msg = Component.translatable(weatherMessageKey(kind))
                    .copy().append("\n").append(Component.translatable(weatherExtraKey(kind)));
            for (ServerPlayer p : level.players()) {
                try {
                    Notices.send(p, NoticeKind.HINT, msg);
                } catch (RuntimeException e) {
                    // unbound 版本差异兜底：退回原 actionbar
                    p.displayClientMessage(msg, true);
                }
                p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 0.6f, 1.2f);
            }
        }
    }

    /** 天气开启提示的翻译键（按天气注册 ID 分流）。 */
    private static String weatherMessageKey(PlanetEnvs.WeatherKind kind) {
        return switch (kind) {
            case VORTEX_STORM -> "msg.etbw4_core.weather.vortex_storm";
            case WINDRITE_HAIL -> "msg.etbw4_core.weather.windrite_hail";
            case FLAME_RAIN -> "msg.etbw4_core.weather.flame_rain";
            default -> "msg.etbw4_core.weather.flame_rain";
        };
    }

    /** 天气开启时追加的第二行 actionbar 说明（按注册 ID 分流）。 */
    private static String weatherExtraKey(PlanetEnvs.WeatherKind kind) {
        return switch (kind) {
            case VORTEX_STORM -> "msg.etbw4_core.weather.vortex_storm_extra";
            case WINDRITE_HAIL -> "msg.etbw4_core.weather.windrite_hail_extra";
            default -> "msg.etbw4_core.weather.flame_rain_extra";
        };
    }

    // ------------------------------------------------------------------
    // 天气特效（原版级粒子雨/雪）+ 寒涡风暴轮次状态机
    // ------------------------------------------------------------------

    /** 寒涡风暴轮次状态：until=gameTime 截止，windX/Z=本轮固定风向单位向量。 */
    private static final Map<net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level>,
            StormRound> STORM_ROUNDS = new HashMap<>();

    private record StormRound(long until, double windX, double windZ) {
    }

    /** 粒子节拍（刻）：每 2 刻一批，密度接近原版雨/雪观感。 */
    private static final int FX_INTERVAL = 2;
    /** 烈焰雨每批火焰粒子数（每玩家）。 */
    private static final int FLAME_PARTICLES = 10;
    /** 寒涡风暴每批斜雪粒子数（每玩家）。 */
    private static final int SNOW_PARTICLES = 14;

    private static void tickWeatherFX(ServerLevel level, PlanetEnvs env, long time) {
        if (time % FX_INTERVAL != 0) {
            return;
        }
        PlanetEnvs.WeatherKind weather = PlanetWeatherState.current(level);

        if (env == PlanetEnvs.KAUSIA) {
            if (weather != PlanetEnvs.WeatherKind.FLAME_RAIN) {
                return;
            }
            // —— 烈焰雨：自高空坠落的火焰粒子雨 ——
            for (ServerPlayer player : level.players()) {
                for (int i = 0; i < FLAME_PARTICLES; i++) {
                    double x = player.getX() + (level.random.nextDouble() - 0.5) * 32.0;
                    double z = player.getZ() + (level.random.nextDouble() - 0.5) * 32.0;
                    double y = player.getY() + 9.0 + level.random.nextDouble() * 8.0;
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                            x, y, z, 0,
                            (level.random.nextDouble() - 0.5) * 0.06,
                            -0.45 - level.random.nextDouble() * 0.2,
                            (level.random.nextDouble() - 0.5) * 0.06, 1.0);
                }
            }
        } else if (env == PlanetEnvs.CRYORA) {
            // 风晶冰雹与寒涡风暴共用斜雪 + 定向风推（冰雹为风暴的伴随 / 资源天气）
            if (weather != PlanetEnvs.WeatherKind.VORTEX_STORM
                    && weather != PlanetEnvs.WeatherKind.WINDRITE_HAIL) {
                STORM_ROUNDS.remove(level.dimension());
                return;
            }
            // —— 风暴轮次状态机：每轮随机一个方位并保持不变，单轮 ≤2000 刻 ——
            StormRound round = STORM_ROUNDS.get(level.dimension());
            if (round == null || time > round.until()) {
                double angle = level.random.nextDouble() * Math.PI * 2; // 本轮固定风向
                int duration = 600 + level.random.nextInt(PlanetEnvs.STORM_ROUND_MAX_TICKS - 600 + 1);
                round = new StormRound(time + duration, Math.cos(angle), Math.sin(angle));
                STORM_ROUNDS.put(level.dimension(), round);
            }
            for (ServerPlayer player : level.players()) {
                // 定向斜雪：横向速度=风向（高倾斜度），纵向下落
                for (int i = 0; i < SNOW_PARTICLES; i++) {
                    double x = player.getX() + (level.random.nextDouble() - 0.5) * 36.0;
                    double z = player.getZ() + (level.random.nextDouble() - 0.5) * 36.0;
                    double y = player.getY() + 8.0 + level.random.nextDouble() * 8.0;
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.SNOWFLAKE,
                            x, y, z, 0,
                            round.windX() * (0.75 + level.random.nextDouble() * 0.3),
                            -0.35 - level.random.nextDouble() * 0.15,
                            round.windZ() * (0.75 + level.random.nextDouble() * 0.3), 1.0);
                }
                // 定向风推：只看迎风面遮挡（独立于光照/隔冷）——
                // 上风侧首个遮挡方块按材质打折（完整方块 100% 免疫、半砖 50%、
                // 楼梯 68%、栅栏 15%、雪/冰/沙/泥土/植物 0% 穿透）
                if (!player.isSpectator()) {
                    double reduction = CryoraShelter.windReduction(level, player.blockPosition(),
                            round.windX(), round.windZ());
                    if (reduction < 1.0) {
                        double factor = (1.0 - reduction) * PlanetEnvs.STORM_PUSH_STRENGTH;
                        player.push(round.windX() * factor, 0, round.windZ() * factor);
                        player.hasImpulse = true;
                    }
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // 寒涡 → 冰晶（64 格网格）
    // ------------------------------------------------------------------

    private static void trySpawnIceCrystals(ServerLevel level) {
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator()) continue;

            // 在玩家周围随机取一个 64 格网格（网格中心为生成点）
            int spacing = PlanetEnvs.ICE_GRID_SPACING;
            double ang = level.random.nextDouble() * Math.PI * 2;
            double dist = spacing + level.random.nextDouble() * spacing;
            int rawX = (int) Math.round(player.getX() + Math.cos(ang) * dist);
            int rawZ = (int) Math.round(player.getZ() + Math.sin(ang) * dist);

            int gx = ((rawX >> 6) << 6) + (spacing >> 1);
            int gz = ((rawZ >> 6) << 6) + (spacing >> 1);

            // 玩家所在网格跳过（避免脚下凭空出现）
            int playerGridX = ((int) player.getX() >> 6) << 6;
            int playerGridZ = ((int) player.getZ() >> 6) << 6;
            if (gx >> 6 == playerGridX >> 6 && gz >> 6 == playerGridZ >> 6) continue;

            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, gx, gz);
            BlockPos pos = new BlockPos(gx, y, gz);
            if (!level.getBlockState(pos).isAir()) continue;
            if (level.getBlockState(pos.below()).isAir()) continue;

            level.setBlock(pos, ModBlocks.ICE_CRYSTAL.get().defaultBlockState(), 3);
        }
    }

    // ------------------------------------------------------------------
    // 灼焰星点燃 + 余烬延迟
    // ------------------------------------------------------------------

    private static void tickIgnition(ServerLevel level, long time) {
        boolean flameRain = PlanetWeatherState.current(level) == PlanetEnvs.WeatherKind.FLAME_RAIN;
        if (flameRain) {
            // 烈焰雨期持续刷新余烬截止 = 当前时间 + 100 刻；雨停后自然覆盖 5 秒余烬期
            EMBER_UNTIL.put(level.dimension(), time + PlanetEnvs.EMBER_TICKS);
        }
        Long emberUntil = EMBER_UNTIL.get(level.dimension());
        boolean ember = !flameRain && emberUntil != null && time < emberUntil;
        if (!flameRain && !ember) return;

        for (ServerPlayer player : level.players()) {
            if (player.isCreative() || player.isSpectator()) continue;
            if (CuriosCompat.hasCurio(player, ModItems.HEAT_RESIST_MODULE.getId())) continue;
            if (!level.canSeeSky(player.blockPosition())) continue;
            player.igniteForSeconds(3f); // 持续重燃：着火不立刻灭（1.21.1 API）
        }
    }

    // ------------------------------------------------------------------
    // 环境威胁
    // ------------------------------------------------------------------

    private static void applyEnvironment(ServerLevel level, PlanetEnvs env, ServerPlayer player, long time) {
        if (player.isCreative() || player.isSpectator()) return;

        // 进入新星球时提示一次环境威胁
        PlanetEnvs last = LAST_ENV.get(player.getUUID());
        if (last != env) {
            LAST_ENV.put(player.getUUID(), env);
            String key = envHintKey(env);
            if (key != null) {
                player.displayClientMessage(Component.translatable(key), true);
            }
        }

        switch (env.tempType()) {
            case FREEZE -> {
                // 寒涡星 -220°C：冻伤 + 缓慢。
                // 豁免线（V7.1 §14.6 双线独立）：抗寒环境调节模块 或 合格庇护所
                // （四面合格遮挡 + 方块光照≥8，与风推结算互不干扰）
                if (!CuriosCompat.hasCurio(player, ModItems.ENV_MODULE.getId())
                        && !CryoraShelter.coldSafe(level, player.blockPosition())) {
                    player.hurt(player.damageSources().freeze(), 1.0f);
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, 0);
                } else {
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, null);
                }
            }
            case SCORCH -> {
                // 灼焰星 260°C：持续点燃（点燃节拍单独处理），无抗热模块额外火焰伤害
                if (!CuriosCompat.hasCurio(player, ModItems.HEAT_RESIST_MODULE.getId())) {
                    player.hurt(player.damageSources().hotFloor(), 1.0f);
                }
            }
            case CORROSIVE -> {
                // 毒蚀星：未佩戴外星防毒面具 → 持续剧毒 II + 缓慢 II + 护甲耐久腐蚀；
                // 佩戴则免疫该星球环境的全部常驻负面（地面毒蚀植被的接触毒独立结算，不受豁免）
                if (!CuriosCompat.hasCurio(player, ModItems.ALIEN_MASK.getId())) {
                    applyOrRemove(player, MobEffects.POISON, 1);              // 剧毒 II
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, 1);   // 缓慢 II
                    corrodeArmor(player);
                } else {
                    applyOrRemove(player, MobEffects.POISON, null);
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, null);
                }
            }
            case STICKY -> {
                // 蜜渊星：糖浆黏滞（缓慢 I，焦糖海加倍）；环境调节模块豁免
                if (!CuriosCompat.hasCurio(player, ModItems.ENV_MODULE.getId())) {
                    int amp = player.isInWater() ? 1 : 0;
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, amp);
                } else {
                    applyOrRemove(player, MobEffects.MOVEMENT_SLOWDOWN, null);
                }
            }
            case PRESSURE, NONE -> {
                // 萨莱娅由 SaleiaEnvHandler 结算；霜原星无威胁
            }
        }
    }

    private static void corrodeArmor(ServerPlayer player) {
        for (ItemStack armor : player.getArmorSlots()) {
            if (armor.isEmpty() || !armor.isDamageableItem()) continue;
            int next = armor.getDamageValue() + 1;
            if (next < armor.getMaxDamage()) {
                armor.setDamageValue(next);
            }
        }
    }

    @Nullable
    private static String envHintKey(PlanetEnvs env) {
        return switch (env.tempType()) {
            case FREEZE -> "msg.etbw4_core.env.cryora_cold";
            case SCORCH -> "msg.etbw4_core.env.kausia_heat";
            case CORROSIVE -> "msg.etbw4_core.env.brotia_acid";
            case STICKY -> "msg.etbw4_core.env.melabyss_sticky";
            default -> null;
        };
    }

    /**
     * 应用或解除效果（与 SaleiaEnvHandler 同规则）：
     * amplifier 为 null 表示解除；仅覆盖本系统施加的短时效果（duration ≤ 100），
     * 不干扰药水等其他来源。
     *
     * <p>1.21.1 起效果 API 全部为 {@link Holder}{@code <MobEffect>}。
     */
    private static void applyOrRemove(ServerPlayer player, Holder<MobEffect> effect,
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
}

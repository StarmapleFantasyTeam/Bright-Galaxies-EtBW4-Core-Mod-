package sfmod.etbw4.core.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.client.UiStyleHandoff;

/**
 * 网络注册与 S2C 处理器（NeoForge 1.21 CustomPacketPayload 标准 API）。
 *
 * <p>demo37.0（Unbound 重制版）：自研飞船终端与跃迁链路已整体移除
 * （WarpRequest / WarpPhase / WarpCam / WormholeUi 载荷随航系统取消），
 * 跨维度航行由 Unbound 的火箭 / 深空航线承担。保留的载荷：
 * <ul>
 *   <li>{@link ProgressToastPayload}：抵达星球 / 进度全息 toast（环境系统随行）。</li>
 *   <li>{@link BossMusicPayload}：BOSS 战斗音乐开关（V7.3，服务端交战判定）。</li>
 *   <li>{@link StormMusicPayload}：寒涡星风暴 BGM 开关（14075，服务端天气判定）。</li>
 *   <li>{@link SilverFallMusicPayload}：萨莱娅银树飘落 BGM 开关（服务端天气判定）。</li>
 * </ul></p>
 */
public final class Etbw4Network {

    private Etbw4Network() {
    }

    /**
     * 抵达星球提示（Unbound 版）：由 {@code Etbw4UnboundAddon} 监听
     * Unbound TravelEvents.LANDING 触发，复用原有全息抵达横幅。
     *
     * @param player       降落玩家（服务端）
     * @param planetPath   星球维度路径（如 saleia），作为横幅翻译键参数
     */
    public static void sendArrival(net.minecraft.server.level.ServerPlayer player, String planetPath) {
        PacketDistributor.sendToPlayer(player,
                new ProgressToastPayload("msg.etbw4_core.warp.arrived", planetPath));
    }

    /** 在 mod 事件总线上注册（主类监听 RegisterPayloadHandlersEvent）。 */
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(ProgressToastPayload.TYPE, ProgressToastPayload.STREAM_CODEC,
                Etbw4Network::handleProgressToast);
        registrar.playToClient(BossMusicPayload.TYPE, BossMusicPayload.STREAM_CODEC,
                Etbw4Network::handleBossMusic);
        registrar.playToClient(StormMusicPayload.TYPE, StormMusicPayload.STREAM_CODEC,
                Etbw4Network::handleStormMusic);
        registrar.playToClient(SilverFallMusicPayload.TYPE, SilverFallMusicPayload.STREAM_CODEC,
                Etbw4Network::handleSilverFallMusic);
        registrar.playToClient(StellarCoinSyncPayload.TYPE, StellarCoinSyncPayload.STREAM_CODEC,
                Etbw4Network::handleStellarCoinSync);
        registrar.playToClient(OpenAdvancedCommPayload.TYPE, OpenAdvancedCommPayload.STREAM_CODEC,
                Etbw4Network::handleOpenAdvancedComm);
        registrar.playToServer(AdvancedCommActionPayload.TYPE, AdvancedCommActionPayload.STREAM_CODEC,
                (payload, ctx) -> ctx.enqueueWork(() -> {
                    if (ctx.player() instanceof net.minecraft.server.level.ServerPlayer sp) {
                        sfmod.etbw4.core.comm.AdvancedCommServer.handleAction(payload, sp);
                    }
                }));
        registrar.playToClient(AdvancedCommSyncPayload.TYPE, AdvancedCommSyncPayload.STREAM_CODEC,
                Etbw4Network::handleAdvancedCommSync);
        registrar.playToClient(VirtualTradeOffersPayload.TYPE, VirtualTradeOffersPayload.STREAM_CODEC,
                Etbw4Network::handleVirtualTradeOffers);
        // ===== 星体唱片机（14081）=====
        registrar.playToServer(JukeboxOpenPayload.TYPE, JukeboxOpenPayload.STREAM_CODEC,
                (payload, ctx) -> ctx.enqueueWork(() -> {
                    if (ctx.player() instanceof net.minecraft.server.level.ServerPlayer sp) {
                        if (payload.mode() == JukeboxOpenPayload.SHIP) {
                            sfmod.etbw4.core.jukebox.JukeboxServerManager.openShip(sp);
                        } else {
                            sfmod.etbw4.core.jukebox.JukeboxServerManager.openBlock(sp, payload.pos());
                        }
                    }
                }));
        registrar.playToServer(JukeboxControlPayload.TYPE, JukeboxControlPayload.STREAM_CODEC,
                (payload, ctx) -> ctx.enqueueWork(() -> {
                    if (ctx.player() instanceof net.minecraft.server.level.ServerPlayer sp) {
                        sfmod.etbw4.core.jukebox.JukeboxServerManager.handleControl(sp, payload);
                    }
                }));
        registrar.playToClient(JukeboxPanelPayload.TYPE, JukeboxPanelPayload.STREAM_CODEC,
                Etbw4Network::handleJukeboxPanel);
        registrar.playToClient(JukeboxAudioPayload.TYPE, JukeboxAudioPayload.STREAM_CODEC,
                Etbw4Network::handleJukeboxAudio);
        // §186：小游戏邀请弹窗载荷已迁至 etbw4-minigame（功能归属附属模组）。
        // 核心不再注册该 payload、不再反射 uistyle；邀请状态机/命令仍留核心。
    }

    /** 星体唱片机面板数据 → 客户端 Screen（反射进入，dist 安全）。 */
    private static void handleJukeboxPanel(JukeboxPanelPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.jukebox.StarJukeboxClient")
                        .getMethod("onPanel", JukeboxPanelPayload.class)
                        .invoke(null, payload);
            } catch (Throwable ignored) {
                // 客户端类缺席：静默（服务端 dist 不会加载）
            }
        });
    }

    /** 星体唱片机音频指令 → 客户端音乐处理器（反射进入，dist 安全）。 */
    private static void handleJukeboxAudio(JukeboxAudioPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.jukebox.StarJukeboxClient")
                        .getMethod("onAudio", JukeboxAudioPayload.class)
                        .invoke(null, payload);
            } catch (Throwable ignored) {
            }
        });
    }

    /**
     * 打开进阶通信终端 GUI（§84）：{@code /etbw4 comm}（G 键）检测到进阶模块后，
     * 服务端收集通信页文本行并下发 → 客户端打开 {@code AdvancedCommScreen} 双子页。
     */
    public static void sendOpenAdvanced(net.minecraft.server.level.ServerPlayer player,
                                        java.util.List<String> commLines) {
        PacketDistributor.sendToPlayer(player, new OpenAdvancedCommPayload(commLines));
    }

    private static void handleOpenAdvancedComm(OpenAdvancedCommPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.AdvancedCommScreen")
                        .getMethod("open", java.util.List.class)
                        .invoke(null, payload.commLines());
            } catch (Throwable ignored) {
                // 客户端类缺席 / 反射失败：静默回落聊天终端（不影响游戏）
            }
        });
    }

    /** 数据舱快照下发（服务端，{@code AdvancedCommServer.sync} 调用）。 */
    public static void sendAdvancedCommSync(net.minecraft.server.level.ServerPlayer player,
                                            java.util.List<String> entries, long coins, String notice) {
        PacketDistributor.sendToPlayer(player, new AdvancedCommSyncPayload(entries, coins, notice));
    }

    private static void handleAdvancedCommSync(AdvancedCommSyncPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.AdvancedCommClientState")
                        .getMethod("acceptSync", java.util.List.class, long.class, String.class)
                        .invoke(null, payload.entries(), payload.coins(), payload.notice());
            } catch (Throwable ignored) {}
        });
    }

    /** 虚拟交易面板数据下发（服务端，{@code VirtualTradeServer.open} 调用）。 */
    public static void sendVirtualTradeOffers(net.minecraft.server.level.ServerPlayer player,
                                              java.util.List<String> offers, String title,
                                              String sub, String tint, String people, String job) {
        PacketDistributor.sendToPlayer(player,
                new VirtualTradeOffersPayload(offers, title, sub, tint, people, job));
    }

    private static void handleVirtualTradeOffers(VirtualTradeOffersPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.VirtualTradeScreen")
                        .getMethod("open", java.util.List.class, String.class, String.class,
                                String.class, String.class, String.class)
                        .invoke(null, payload.offers(), payload.title(), payload.sub(),
                                payload.tint(), payload.people(), payload.job());
            } catch (Throwable ignored) {}
        });
    }

    /** SC 余额同步（服务端）：余额变动 / 玩家登录时推送最新值到该玩家客户端。 */
    public static void sendStellarCoin(net.minecraft.server.level.ServerPlayer player, long balance) {
        PacketDistributor.sendToPlayer(player, new StellarCoinSyncPayload(balance));
    }

    private static void handleStellarCoinSync(StellarCoinSyncPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.StellarCoinHud")
                        .getMethod("acceptBalance", long.class)
                        .invoke(null, payload.balance());
            } catch (Throwable ignored) {
                // 客户端类缺席 / 反射失败：静默（不影响游戏）
            }
        });
    }

    private static void handleProgressToast(ProgressToastPayload payload, IPayloadContext context) {
        // 全部在主线程执行（与原 showArrival 语义一致），避免网络线程触碰客户端 UI 状态
        context.enqueueWork(() -> {
            // 扩展模组 etbw4_uistyle 在场时，抵达 / 进度弹窗反射转发给扩展，
            // 由扩展自行判断其 arrival_toast_enabled 开关；转发失败则回落内置面板。
            if (UiStyleHandoff.active()
                    && UiStyleHandoff.forwardArrival(payload.titleKey(), payload.arg())) {
                return;
            }
            // 抵达星球弹窗：走专属通道（etbw4 成就音效 + 10 秒展示）。
            // Unbound 版：抵达事件由 Unbound 航行流程自然触发，
            // 此 toast 保留给环境系统 / 进度系统的其他抵达提示来源。
            if ("msg.etbw4_core.warp.arrived".equals(payload.titleKey())
                    && !sfmod.etbw4.core.config.Etbw4ClientConfig.arrivalToastEnabled()) {
                return;
            }
            sfmod.etbw4.core.progress.ProgressToastManager.showArrival(payload.titleKey(), payload.arg());
        });
    }

    /**
     * BOSS 战斗音乐开关（V7.3）：由 {@code BossMusicTracker} 服务端交战判定下发。
     * 处理器 {@code BossMusicHandler} 含客户端专属引用，经反射进入以保证
     * 服务端 dist 安全加载（与 {@link UiStyleHandoff} 同款软桥接思路）。
     */
    private static void handleBossMusic(BossMusicPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.BossMusicHandler")
                        .getMethod("handle", BossMusicPayload.class)
                        .invoke(null, payload);
            } catch (Throwable ignored) {
                // 客户端类缺席 / 反射失败：静默（不影响游戏）
            }
        });
    }

    /**
     * 寒涡星风暴 BGM 开关（14075）：由 {@code StormMusicTracker} 服务端天气判定下发。
     * 客户端处理器经反射进入以保证服务端 dist 安全加载（同 BOSS 音乐链路）。
     */
    private static void handleStormMusic(StormMusicPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.CryoraStormMusicHandler")
                        .getMethod("handle", StormMusicPayload.class)
                        .invoke(null, payload);
            } catch (Throwable ignored) {
                // 客户端类缺席 / 反射失败：静默（不影响游戏）
            }
        });
    }

    /**
     * 萨莱娅银树飘落 BGM 开关：由 {@code SilverFallMusicTracker} 服务端天气判定下发。
     * 客户端处理器经反射进入以保证服务端 dist 安全加载（同 BOSS / 风暴音乐链路）。
     */
    private static void handleSilverFallMusic(SilverFallMusicPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            try {
                Class.forName("sfmod.etbw4.core.client.SilverFallMusicHandler")
                        .getMethod("handle", SilverFallMusicPayload.class)
                        .invoke(null, payload);
            } catch (Throwable ignored) {
                // 客户端类缺席 / 反射失败：静默（不影响游戏）
            }
        });
    }
}

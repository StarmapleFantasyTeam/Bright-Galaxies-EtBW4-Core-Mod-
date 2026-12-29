package sfmod.etbw4.core.jukebox;

import me.moltea.unbound.space.ShipEntity;
import me.moltea.unbound.space.aboard.Aboard;
import me.moltea.unbound.space.aboard.Decks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.items.IItemHandler;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import sfmod.etbw4.core.network.JukeboxAudioPayload;
import sfmod.etbw4.core.network.JukeboxControlPayload;
import sfmod.etbw4.core.network.JukeboxOpenPayload;
import sfmod.etbw4.core.network.JukeboxPanelPayload;
import sfmod.etbw4.core.network.JukeboxTrack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * 星体唱片机服务端中枢（14081）。
 *
 * <p>职责：</p>
 * <ul>
 *   <li>维护播放会话（单方块 / 飞船聚合），会话键 b:坐标 或 s:uuid；</li>
 *   <li>从唱片 ItemStack 解析 {@link JukeboxSong}，聚合成曲目列表；</li>
 *   <li>权威播放状态机（播放/暂停/选曲/单曲循环/自动续播），每 tick 推进曲末切歌；</li>
 *   <li>飞船面板按所乘飞船 UUID → Unbound {@code Decks} 甲板 AABB → 扫描 Aboard 维度内所有唱片机。</li>
 * </ul>
 *
 * <p>音频走 {@link JukeboxAudioPayload} 下发到会话 listeners；关闭面板不停止音乐（边驾驶边听），
 * 暂停/曲目结束才停。会话仅存在内存（重启后停止，曲目从方块实体实时重建）。</p>
 */
public final class JukeboxServerManager {

    /** 播放模式：0=顺序自动续播，1=单曲循环。 */
    public static final int MODE_SEQUENTIAL = 0;
    public static final int MODE_REPEAT_ONE = 1;

    private static final Map<String, Session> SESSIONS = new HashMap<>();
    /** 最近一次 tick / 打开面板时记录的服务器实例（替代已移除的 MinecraftServer.getServer()）。 */
    private static MinecraftServer SERVER;

    private JukeboxServerManager() {
    }

    /** 一个播放会话。 */
    private static final class Session {
        final String key;
        final String title;
        final List<BlockPos> sources;
        final ResourceKey<Level> levelKey;
        final boolean shipPanel;
        List<JukeboxTrack> tracks = new ArrayList<>();
        int current = -1;
        boolean playing = false;
        int mode = MODE_SEQUENTIAL;
        long startGameTime = 0L;
        /** 收听音频的玩家（关闭面板不移除）。 */
        final Set<UUID> listeners = new HashSet<>();
        /** 正在查看面板的玩家（接收面板数据刷新）。 */
        final Set<UUID> viewers = new HashSet<>();

        Session(String key, String title, List<BlockPos> sources, ResourceKey<Level> levelKey,
                boolean shipPanel) {
            this.key = key;
            this.title = title;
            this.sources = sources;
            this.levelKey = levelKey;
            this.shipPanel = shipPanel;
        }
    }

    // ==================== 打开面板 ====================

    /** 单方块面板：右键唱片机（14083 起为容器式物品栏）。 */
    public static void openBlock(ServerPlayer player, BlockPos pos) {
        SERVER = player.server;
        ServerLevel level = player.serverLevel();
        if (!(level.getBlockEntity(pos) instanceof StarJukeboxBlockEntity juke)) return;
        String key = "b:" + pos.getX() + "," + pos.getY() + "," + pos.getZ();
        Session s = SESSIONS.computeIfAbsent(key, k -> new Session(k,
                "gui.etbw4_core.star_jukebox.title", List.of(pos.immutable()), level.dimension(), false));
        attach(s, player, "gui.etbw4_core.star_jukebox.title", List.of(juke.getDiscs()));
    }

    /** 飞船聚合面板：驾驶飞船时 Ctrl+Y（14083 起为容器式物品栏）。 */
    public static void openShip(ServerPlayer player) {
        MinecraftServer server = player.server;
        SERVER = server;
        UUID shipId = null;
        if (player.getVehicle() instanceof ShipEntity ship) {
            shipId = ship.getUUID();
        }
        // 兜底：玩家已站在自己甲板内部时，按 zone 反查
        if (shipId == null && Aboard.is(player.level())) {
            int zone = Aboard.zoneOf(player.blockPosition());
            for (Decks.Deck d : Decks.of(server).all()) {
                if (d.zone() == zone) {
                    shipId = d.ship();
                    break;
                }
            }
        }
        if (shipId == null) {
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable(
                    "msg.etbw4_core.jukebox.ship_required"), true);
            return;
        }
        Decks.Deck deck = Decks.of(server).of(shipId);
        String key = "s:" + shipId;
        if (deck == null || deck.gone()) {
            // 飞船尚未生成甲板：空列表面板，提示先入舱放置唱片机
            attach(new Session(key, "gui.etbw4_core.ship_jukebox.title",
                    List.of(), Aboard.DIMENSION, true), player, "gui.etbw4_core.ship_jukebox.title", List.of());
            return;
        }
        ServerLevel deckLevel = server.getLevel(Aboard.DIMENSION);
        List<BlockPos> jukeboxes = deckLevel == null ? List.of() : scanDeck(deckLevel, deck.box());
        Session s = SESSIONS.computeIfAbsent(key, k -> new Session(k,
                "gui.etbw4_core.ship_jukebox.title", jukeboxes, Aboard.DIMENSION, true));
        // 甲板内容可能变化（新放置唱片机）：每次打开刷新 sources
        s.sources.clear();
        s.sources.addAll(jukeboxes);
        rebuildTracks(s, player.serverLevel());
        // 收集所有唱片机的真实 handler 供容器式菜单使用
        List<IItemHandler> handlers = new ArrayList<>();
        if (deckLevel != null) {
            for (BlockPos p : jukeboxes) {
                if (deckLevel.getBlockEntity(p) instanceof StarJukeboxBlockEntity juke) {
                    handlers.add(juke.getDiscs());
                }
            }
        }
        attach(s, player, "gui.etbw4_core.ship_jukebox.title", handlers);
    }

    /** 扫描甲板 AABB 内所有星体唱片机方块实体坐标。 */
    private static List<BlockPos> scanDeck(ServerLevel deckLevel, AABB box) {
        List<BlockPos> out = new ArrayList<>();
        int x0 = (int) Math.floor(box.minX);
        int x1 = (int) Math.ceil(box.maxX);
        int y0 = (int) Math.floor(box.minY);
        int y1 = (int) Math.ceil(box.maxY);
        int z0 = (int) Math.floor(box.minZ);
        int z1 = (int) Math.ceil(box.maxZ);
        // 甲板体积有限（通常十几格见方），限制上限防止异常数据导致卡死
        int budget = 4096;
        for (int x = x0; x <= x1 && budget > 0; x++) {
            for (int y = y0; y <= y1 && budget > 0; y++) {
                for (int z = z0; z <= z1 && budget > 0; z++) {
                    budget--;
                    BlockPos p = new BlockPos(x, y, z);
                    BlockEntity be = deckLevel.getBlockEntity(p);
                    if (be instanceof StarJukeboxBlockEntity) out.add(p);
                }
            }
        }
        return out;
    }

    /**
     * 把玩家挂到会话上并以容器式菜单打开面板（14083）。
     *
     * <p>唱片槽由 {@link StarJukeboxMenu} 通过真实 ItemStackHandler 暴露为标准物品格；
     * 面板仍额外下发一次 panel 快照，供客户端音频/标题驱动的兼容路径使用。</p>
     */
    private static void attach(Session s, ServerPlayer player, String titleKey,
                               List<IItemHandler> handlers) {
        s.viewers.add(player.getUUID());
        s.listeners.add(player.getUUID());
        rebuildTracks(s, player.serverLevel());
        JukeboxAggregateHandler discs = new JukeboxAggregateHandler(handlers);
        Component title = Component.translatable(titleKey);
        int flags = flagsOf(s);
        player.openMenu(new SimpleMenuProvider(
                (id, inv, p) -> new StarJukeboxMenu(id, inv, discs, s.key,
                        s.current, flags, s.shipPanel),
                title),
                buf -> StarJukeboxMenu.writeSnapshot(buf, s.key, discs.getSlots(),
                        s.current, flags, s.shipPanel));
        sendPanel(s, titleKey);
    }

    /** 计算会话状态位（bit0=playing，bit1=单曲循环，bit2=飞船面板）。 */
    private static int flagsOf(Session s) {
        int flags = 0;
        if (s.playing) flags |= JukeboxPanelPayload.FLAG_PLAYING;
        if (s.mode == MODE_REPEAT_ONE) flags |= JukeboxPanelPayload.FLAG_REPEAT_ONE;
        if (s.shipPanel) flags |= JukeboxPanelPayload.FLAG_SHIP_PANEL;
        return flags;
    }

    /** 关闭面板：移出 viewers，但保留 listeners（音乐继续）。 */
    public static void close(ServerPlayer player, String key) {
        Session s = SESSIONS.get(key);
        if (s != null) {
            s.viewers.remove(player.getUUID());
            sendPanelTo(s, player);
        }
    }

    // ==================== 曲目重建 ====================

    /** 从 sources 的所有唱片机槽重建曲目列表（空槽也占位，soundId 为空串）。 */
    private static void rebuildTracks(Session s, ServerLevel level) {
        List<JukeboxTrack> tracks = new ArrayList<>();
        for (BlockPos pos : s.sources) {
            BlockEntity be = level.getBlockEntity(pos);
            if (!(be instanceof StarJukeboxBlockEntity juke)) continue;
            for (int slot = 0; slot < juke.slotCount(); slot++) {
                ItemStack stack = juke.getDiscs().getStackInSlot(slot);
                JukeboxTrack t = resolveTrack(level, pos, slot, stack);
                tracks.add(t);
            }
        }
        s.tracks = tracks;
        if (s.current >= tracks.size()) {
            s.current = -1;
            s.playing = false;
        }
    }

    private static JukeboxTrack resolveTrack(ServerLevel level, BlockPos pos, int slot, ItemStack stack) {
        if (stack.isEmpty()) return new JukeboxTrack(pos, slot, "", "", 0);
        Optional<net.minecraft.core.Holder<JukeboxSong>> opt =
                JukeboxSong.fromStack(level.registryAccess(), stack);
        if (opt.isEmpty()) return new JukeboxTrack(pos, slot, "", "", 0);
        JukeboxSong song = opt.get().value();
        String soundId = song.soundEvent().value().getLocation().toString();
        String display = song.description().getString();
        return new JukeboxTrack(pos, slot, soundId, display, song.lengthInTicks());
    }

    /** 方块唱片槽变动回调：重建所有引用该方块的会话并刷新面板。 */
    public static void onDiscsChanged(StarJukeboxBlockEntity be) {
        BlockPos pos = be.getBlockPos();
        for (Session s : SESSIONS.values()) {
            if (s.sources.stream().noneMatch(p -> p.equals(pos))) continue;
            ServerLevel level = be.getLevel() instanceof ServerLevel sl ? sl : null;
            if (level == null) continue;
            rebuildTracks(s, level);
            for (UUID viewer : s.viewers) {
                ServerPlayer p = level.getServer().getPlayerList().getPlayer(viewer);
                if (p != null) sendPanelTo(s, p);
            }
        }
    }

    // ==================== 控制指令 ====================

    public static void handleControl(ServerPlayer player, JukeboxControlPayload payload) {
        Session s = SESSIONS.get(payload.sessionKey());
        if (s == null) return;
        MinecraftServer server = player.server;
        ServerLevel level = server.getLevel(s.levelKey);
        if (level == null) level = player.serverLevel();

        int action = payload.action();
        switch (action) {
            case JukeboxControlPayload.CLOSE -> close(player, s.key);
            case JukeboxControlPayload.SELECT_PLAY -> {
                rebuildTracks(s, level);
                int idx = payload.index();
                if (idx >= 0 && idx < s.tracks.size() && !s.tracks.get(idx).soundId().isEmpty()) {
                    s.current = idx;
                    s.playing = true;
                    s.startGameTime = level.getGameTime();
                    s.listeners.add(player.getUUID());
                    playCurrent(s, level);
                }
            }
            case JukeboxControlPayload.PLAY -> {
                if (s.current < 0 || s.current >= s.tracks.size()) {
                    // 未选曲：选第一首有效曲目
                    int first = firstValid(s);
                    if (first < 0) break;
                    s.current = first;
                }
                s.playing = true;
                s.listeners.add(player.getUUID());
                s.startGameTime = level.getGameTime();
                playCurrent(s, level);
            }
            case JukeboxControlPayload.PAUSE -> {
                s.playing = false;
                sendAudioStop(s);
            }
            case JukeboxControlPayload.NEXT -> {
                int next = nextValid(s, s.current, 1);
                if (next >= 0) {
                    s.current = next;
                    s.playing = true;
                    s.listeners.add(player.getUUID());
                    s.startGameTime = level.getGameTime();
                    playCurrent(s, level);
                }
            }
            case JukeboxControlPayload.PREV -> {
                int prev = nextValid(s, s.current, -1);
                if (prev >= 0) {
                    s.current = prev;
                    s.playing = true;
                    s.listeners.add(player.getUUID());
                    s.startGameTime = level.getGameTime();
                    playCurrent(s, level);
                }
            }
            case JukeboxControlPayload.TOGGLE_MODE -> {
                s.mode = s.mode == MODE_REPEAT_ONE ? MODE_SEQUENTIAL : MODE_REPEAT_ONE;
            }
            case JukeboxControlPayload.INSERT -> insertDisc(s, level, player, payload.index());
            case JukeboxControlPayload.EXTRACT -> extractDisc(s, level, player, payload.index());
            default -> { }
        }
        refreshAll(s, level);
    }

    private static int firstValid(Session s) {
        for (int i = 0; i < s.tracks.size(); i++) {
            if (!s.tracks.get(i).soundId().isEmpty()) return i;
        }
        return -1;
    }

    /** 从 from 起按 step 方向找下一首有效曲目；顺序模式到末尾返回 -1（停止）。 */
    private static int nextValid(Session s, int from, int step) {
        if (s.tracks.isEmpty()) return -1;
        int n = s.tracks.size();
        int idx = from;
        for (int guard = 0; guard <= n; guard++) {
            idx += step;
            if (idx < 0 || idx >= n) return -1;
            if (!s.tracks.get(idx).soundId().isEmpty()) return idx;
        }
        return -1;
    }

    private static void insertDisc(Session s, ServerLevel level, ServerPlayer player, int index) {
        if (index < 0 || index >= s.tracks.size()) return;
        JukeboxTrack t = s.tracks.get(index);
        BlockEntity be = level.getBlockEntity(t.pos());
        if (!(be instanceof StarJukeboxBlockEntity juke)) return;
        ItemStack held = player.getMainHandItem();
        if (held.isEmpty() || JukeboxSong.fromStack(level.registryAccess(), held).isEmpty()) return;
        ItemStack one = held.copy();
        one.setCount(1);
        ItemStack leftover = juke.getDiscs().insertItem(t.slot(), one, false);
        if (leftover.isEmpty()) held.shrink(1);
    }

    private static void extractDisc(Session s, ServerLevel level, ServerPlayer player, int index) {
        if (index < 0 || index >= s.tracks.size()) return;
        JukeboxTrack t = s.tracks.get(index);
        BlockEntity be = level.getBlockEntity(t.pos());
        if (!(be instanceof StarJukeboxBlockEntity juke)) return;
        ItemStack stack = juke.getDiscs().extractItem(t.slot(), 1, false);
        if (stack.isEmpty()) return;
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }

    // ==================== 播放推进 / 音频 / 面板刷新 ====================

    /** 每 tick 检查曲末：单曲循环重播，顺序模式切下一首（到末尾停止）。 */
    public static void serverTick(MinecraftServer server) {
        SERVER = server;
        if (SESSIONS.isEmpty()) return;
        long now = server.overworld().getGameTime();
        for (Session s : SESSIONS.values()) {
            if (!s.playing || s.current < 0 || s.current >= s.tracks.size()) continue;
            JukeboxTrack t = s.tracks.get(s.current);
            if (t.lengthTicks() <= 0) continue;
            if (now - s.startGameTime < t.lengthTicks() + 20L) continue;
            if (s.mode == MODE_REPEAT_ONE) {
                s.startGameTime = now;
                playCurrent(s, server.getLevel(s.levelKey));
            } else {
                int next = nextValid(s, s.current, 1);
                if (next >= 0) {
                    s.current = next;
                    s.startGameTime = now;
                    playCurrent(s, server.getLevel(s.levelKey));
                } else {
                    s.playing = false;
                    sendAudioStop(s);
                }
            }
            refreshAll(s, server.getLevel(s.levelKey));
        }
    }

    private static void playCurrent(Session s, ServerLevel level) {
        if (s.current < 0 || s.current >= s.tracks.size()) return;
        JukeboxTrack t = s.tracks.get(s.current);
        if (t.soundId().isEmpty()) return;
        JukeboxAudioPayload audio = new JukeboxAudioPayload(s.key, t.soundId(), t.display(), true);
        for (UUID id : s.listeners) {
            ServerPlayer p = level == null ? null : level.getServer().getPlayerList().getPlayer(id);
            if (p != null) PacketDistributor.sendToPlayer(p, audio);
        }
    }

    private static void sendAudioStop(Session s) {
        JukeboxAudioPayload audio = new JukeboxAudioPayload(s.key, "", "", false);
        MinecraftServer server = SERVER;
        if (server == null) return;
        for (UUID id : s.listeners) {
            ServerPlayer p = server.getPlayerList().getPlayer(id);
            if (p != null) PacketDistributor.sendToPlayer(p, audio);
        }
    }

    private static void refreshAll(Session s, ServerLevel level) {
        MinecraftServer server = level == null ? SERVER : level.getServer();
        if (server == null) return;
        int flags = flagsOf(s);
        for (UUID id : s.viewers) {
            ServerPlayer p = server.getPlayerList().getPlayer(id);
            if (p == null) continue;
            sendPanelTo(s, p);
            // 同步容器菜单的播放状态（当前曲目索引 + 状态位），供金色高亮/按钮标签
            if (p.containerMenu instanceof StarJukeboxMenu menu
                    && s.key.equals(menu.sessionKey())) {
                menu.syncState(s.current, flags);
            }
        }
    }

    private static void sendPanel(Session s, String titleKey) {
        MinecraftServer server = SERVER;
        if (server == null) return;
        for (UUID id : s.viewers) {
            ServerPlayer p = server.getPlayerList().getPlayer(id);
            if (p != null) sendPanelTo(s, p);
        }
    }

    private static void sendPanelTo(Session s, ServerPlayer player) {
        int flags = 0;
        if (s.playing) flags |= JukeboxPanelPayload.FLAG_PLAYING;
        if (s.mode == MODE_REPEAT_ONE) flags |= JukeboxPanelPayload.FLAG_REPEAT_ONE;
        if (s.shipPanel) flags |= JukeboxPanelPayload.FLAG_SHIP_PANEL;
        JukeboxPanelPayload payload = new JukeboxPanelPayload(
                s.key, s.title, List.copyOf(s.tracks), s.current, flags);
        PacketDistributor.sendToPlayer(player, payload);
    }

    /** 玩家退出：清理其 listener / viewer，避免向离线玩家发包。 */
    public static void onPlayerLogout(ServerPlayer player) {
        UUID id = player.getUUID();
        for (Session s : SESSIONS.values()) {
            s.listeners.remove(id);
            s.viewers.remove(id);
        }
    }
}

package sfmod.etbw4.core.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import me.moltea.unbound.machine.DeviceBlockEntity;
import me.moltea.unbound.machine.Mark;
import sfmod.etbw4.core.config.Etbw4Config;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * §195 Create Energy Compat（2026-12-08）：Unbound ↔ 机械动力(Create)生态能量互通。
 *
 * <p><b>背景</b>：Unbound 0.17.0 自带一条 NeoForge FE 直通桥
 * （{@code me.moltea.unbound.neoforge.energy.NeoForgeEnergy$Handler}，1 FE = 1 Unbound
 * 单位无差别直通；转换器 {@code ConverterBlockEntity} 经 {@code Services.ENERGY.push}
 * 对外推能同样 1:1）。本类把它升级成<b>带换算率的受控兼容层</b>，逻辑全部落在核心模组：</p>
 *
 * <ul>
 *   <li><b>换算口径</b>：机械动力(Create)能量单位 = {@code create_energy_ratio}（默认 0.8）
 *       倍 Unbound 能量单位。即 1 Create 单位充入 0.8 Unbound 单位；反向 1 Unbound 单位
 *       输出 1/ratio = 1.25 Create 单位。两套单位<b>各用各的、同时累加</b>——例：Unbound
 *       每秒供 20、Create 每秒供 50，机器实际充能 = 20 + 50×0.8 = 60 Unbound/秒；</li>
 *   <li><b>不丢能量</b>：换算产生的分数部分按设备逐 tick 进位累加（carry 累加器，
 *       弱引用挂设备/位置，随方块卸载自动回收），永远不会凭空蒸发；</li>
 *   <li><b>总开关</b>：{@code compat.create_energy_compat}（默认 true）。false = 完全隔离——
 *       Unbound 设备拒绝接收/输出 Create 侧能量、转换器不再外推，两套能量互不往来
 *       （原生 1:1 直通也一并屏蔽）；</li>
 *   <li><b>覆盖面</b>（经 mixin 挂进 Unbound 的 FE 桥，见
 *       {@code mixin.compat.CreateEnergyCompatHandlerMixin} / {@code ...PushMixin}）：
 *       <ol>
 *         <li>所有带电设备（SINK/STORE 角色）的 FE 收口——Create 柴油发电机、
 *             createendertransmission 电缆、tfmg 电网等推来的 FE 按比率换算；</li>
 *         <li>所有带电设备的 FE 出口——Create 生态机器/电缆从 Unbound 设备抽能按比率换算；</li>
 *         <li>转换器（Converter）外推方向——Unbound 单位 → Create FE 按 1/ratio 放大；</li>
 *         <li>FE 侧读数（getEnergyStored / getMaxEnergyStored）同步按 FE 口径显示。</li>
 *       </ol></li>
 * </ul>
 *
 * <p>Unbound 的 Unbound 内部电网（Grid/Grids：SOURCE→SINK→STORE 结算）不动，
 * Create 侧推入的能量与 Unbound 自身源的能量在设备内部储能上天然汇合——
 * 即用户要的「两个单位可同时累加提供能源」。</p>
 */
public final class CreateEnergyCompat {

    private CreateEnergyCompat() {
    }

    // ===== 配置读取（防御式，配置未加载时回落默认值）=====

    /** 兼容层是否启用（false = 完全隔离）。 */
    public static boolean enabled() {
        return Etbw4Config.createEnergyCompat();
    }

    /** 机械动力能量单位 = N 倍 Unbound 能量单位（默认 0.8，夹取 0.05~20）。 */
    public static double ratio() {
        return Etbw4Config.createEnergyRatio();
    }

    // ===== 分数进位累加器 =====
    // Handler 侧：按设备实例弱引用（下标 0 = FE 收口进位 / 下标 1 = FE 出口进位，单位均为 Unbound 单位）。
    private static final Map<DeviceBlockEntity, double[]> HANDLER_CARRY = new WeakHashMap<>();

    private static double handlerCarry(DeviceBlockEntity device, int slot) {
        double[] c = HANDLER_CARRY.get(device);
        return c == null ? 0.0D : c[slot];
    }

    private static void setHandlerCarry(DeviceBlockEntity device, int slot, double v) {
        HANDLER_CARRY.computeIfAbsent(device, k -> new double[2])[slot] = v;
    }

    /** 转换器外推进位：按 (维度弱引用, 目标位置) 记账——push 的调用方是静态方法，拿不到设备实例。 */
    private static final Map<ServerLevel, Map<Long, double[]>> PUSH_CARRY = new WeakHashMap<>();

    private static double pushCarry(ServerLevel level, BlockPos pos) {
        Map<Long, double[]> m = PUSH_CARRY.get(level);
        double[] c = m == null ? null : m.get(pos.asLong());
        return c == null ? 0.0D : c[0];
    }

    private static void setPushCarry(ServerLevel level, BlockPos pos, double v) {
        PUSH_CARRY.computeIfAbsent(level, k -> new HashMap<>())
                .computeIfAbsent(pos.asLong(), k -> new double[1])[0] = v;
    }

    // ===== 兼容层主逻辑（由 mixin 调用；方法语义对齐 Unbound 原桥）=====

    /**
     * FE → Unbound（原 Handler.receiveEnergy 换算版）。
     *
     * <p>消费 {@code consumedFe} 点机械动力能量，充入
     * {@code consumedFe × ratio} 个 Unbound 单位（分数进位累加）。
     * 设备满/受 rate 限制时只吃到 {@code floor(可用单位 / ratio)} 点 FE，余量留给网络下轮再试。</p>
     *
     * @return 实际接收的 FE（0 = 拒绝）
     */
    public static int receiveForeign(DeviceBlockEntity device, Direction side, int fe, boolean simulate) {
        if (fe <= 0 || !device.takesForeign(side)) return 0;
        int avail = Math.min(device.rate(), device.capacity() - device.stored());
        if (avail <= 0) return 0;
        double r = ratio();
        double unitsFromFe = fe * r;
        int consumedFe = unitsFromFe <= avail ? fe : (int) (avail / r);
        if (consumedFe <= 0) return 0;      // 可用单位不足 1 点 FE，等下轮
        if (!simulate) {
            double carry = handlerCarry(device, 0) + consumedFe * r;
            int whole = (int) carry;
            if (whole > 0) device.store(device.stored() + whole);
            setHandlerCarry(device, 0, carry - whole);
        }
        return consumedFe;
    }

    /**
     * Unbound → FE（原 Handler.extractEnergy 换算版）。
     *
     * <p>给出 {@code feOut} 点机械动力能量，消耗
     * {@code feOut × ratio} 个 Unbound 单位（分数进位累扣）。创造模式（CREATIVE）照原桥口径
     * 不扣储能、只受 rate 约束。</p>
     *
     * @return 实际给出的 FE（0 = 无可给能量）
     */
    public static int extractForeign(DeviceBlockEntity device, Direction side, int fe, boolean simulate) {
        if (fe <= 0 || !device.givesForeign(side)) return 0;
        boolean creative = device.mark() == Mark.CREATIVE;
        int availUnits = creative ? device.rate() : Math.min(device.rate(), device.stored());
        if (availUnits <= 0) return 0;
        double r = ratio();
        int feOut = Math.min(fe, (int) (availUnits / r));
        if (feOut <= 0) return 0;
        if (!simulate && !creative) {
            double carry = handlerCarry(device, 1) + feOut * r;
            int whole = (int) carry;
            if (whole > 0) device.store(device.stored() - whole);
            setHandlerCarry(device, 1, carry - whole);
        }
        return feOut;
    }

    /**
     * Unbound 转换器外推（原 NeoForgeEnergy.push 换算版）。
     *
     * <p>原桥入参/返回值均为 Unbound 单位（调用方 {@code ConverterBlockEntity.work} 用返回值
     * 直接扣设备储能）：本方法把 {@code units} 个 Unbound 单位放大为 {@code units / ratio} 点 FE
     * 推入目标 FE 存储，按实际推入的 FE 折回 Unbound 单位（分数进位）作为返回值。</p>
     *
     * @return 实际消耗的 Unbound 单位（0 = 目标不可推）
     */
    public static int pushForeign(ServerLevel level, BlockPos pos, Direction side, int units) {
        IEnergyStorage target = level.getCapability(Capabilities.EnergyStorage.BLOCK, pos, side);
        if (target == null) return 0;
        double r = ratio();
        int feToPush = (int) (units / r);
        if (feToPush <= 0) return 0;
        int received = target.receiveEnergy(feToPush, false);
        if (received <= 0) return 0;
        double carry = pushCarry(level, pos) + received * r;
        int whole = (int) carry;
        setPushCarry(level, pos, carry - whole);
        return whole;
    }
}

package sfmod.etbw4.core.planet.env;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 寒涡星庇护所结算（V7.1 §14.6）：冷与风为<b>两条完全独立的结算线</b>，
 * 各自判定、互不干扰，玩家必须同时满足两套条件才算真正安全。
 *
 * <h2>一、寒冷免疫（冻伤 debuff 解除）——三条件同时满足</h2>
 * <ol>
 *   <li><b>四面围好庇护所</b>：东/南/西/北四个水平方向均有遮挡（不是只看头顶）；</li>
 *   <li><b>遮挡材质合格</b>：冰/雪/沙/泥土/植物 = 冷源/松散材质，永不计入
 *       （光照补正也无效）；半砖/楼梯等非完整方块 = 不算完整遮挡，
 *       但方块光照 ≥8 可补正；完整稳定方块 = 实体屏障；</li>
 *   <li><b>方块光照 ≥ 8</b>：仅方块光层（{@link LightLayer#BLOCK}），
 *       天光（skyLight）不计入——玩家放置的火把/灯笼/熔炉/发光方块
 *       才代表"庇护所内生火/加热"。</li>
 * </ol>
 *
 * <h2>二、风推结算——完全不看光照，仅按迎风面遮挡打折</h2>
 * <ul>
 *   <li>完整稳定方块（火山岩/深岩/合金板等）：<b>100% 减免</b>（完全免疫）；</li>
 *   <li>半砖（上半/下半）：50% 减免；</li>
 *   <li><b>楼梯：68% 减免</b>（14034 修订：光照照常可防 debuff，与挡风互不影响）；</li>
 *   <li>栅栏/铁栏杆：15% 减免；</li>
 *   <li>其他不完整碰撞箱：30% 减免；</li>
 *   <li>雪/冰/沙/泥土/植物（或无遮挡）：0% 减免——风直接穿透（伪安全陷阱）。</li>
 * </ul>
 *
 * <p><b>实现定案</b>（6 项待确认事项的落地选择）：</p>
 * <ol>
 *   <li>光照 = {@code level.getBrightness(LightLayer.BLOCK, pos)}——方块光层
 *       天然不含天光，且能反映"点灯"（比单方块 getLightEmission 更准，
 *       无需自建热源 tile entity）；</li>
 *   <li>半砖推力 = 固定 50%（不做 AABB 动态比例，确定性可预期）；</li>
 *   <li>四面检测 = 每方向步进射线，1 格步长 × 4 格距离
 *       （{@link #RAY_DIST}），取首个带碰撞方块判材质；</li>
 *   <li>风向同步 = 保持服务端权威（STORM_ROUNDS 状态机），
 *       客户端经斜雪粒子方向感知，不做额外同步包；</li>
 *   <li>楼梯/栅栏折算 = 按方块类型硬编码表（见上表），不按 collision shape 动态算；
 *       风的迎风面采样沿<b>实际风向的反向单位向量</b>步进（0.5 格步长 × 4 格），
 *       斜向风也能正确命中斜放墙体；</li>
 *   <li>文档 §四 旧描述"四面遮挡且非雪/冰类且光照≥8"已拆成本类两条独立规则。</li>
 * </ol>
 */
public final class CryoraShelter {

    private CryoraShelter() {
    }

    /** 遮挡采样距离（格）：四面/迎风射线的最大搜索距离。 */
    public static final int RAY_DIST = 4;
    /** 寒冷免疫所需的最低方块光照。 */
    public static final int COLD_SAFE_LIGHT = 8;
    /** 迎风面采样步长（格）：斜向风向的细步进。 */
    private static final double WIND_STEP = 0.5;

    /** 遮挡分类（冷/风共用的材质分级）。 */
    public enum Occlusion {
        /** 无遮挡（射线内无碰撞方块）。 */
        NONE(0.0, false),
        /** 冷源/松散材质：冰/雪/沙/泥土/植物——隔冷无效、风推 0% 减免（伪安全陷阱）。 */
        INVALID(0.0, false),
        /** 栅栏/铁栏杆类：缝隙为主。 */
        LATTICE(0.15, true),
        /** 楼梯：碰撞箱不规则（14034 修订：挡风 68%，光照照常防 debuff）。 */
        STAIRS(0.68, true),
        /** 半砖（上半/下半）：碰撞箱半格。 */
        SLAB(0.50, true),
        /** 其他不完整碰撞箱（不在冷源名单内）。 */
        PARTIAL(0.30, true),
        /** 完整稳定方块（火山岩/深岩/合金板等）：实心+稳定材质。 */
        FULL(1.0, true);

        /** 风推力减免比例（0-1）。 */
        private final double windReduction;
        /** 是否可作为合格隔冷材质（配合光照条件）。 */
        private final boolean insulating;

        Occlusion(double windReduction, boolean insulating) {
            this.windReduction = windReduction;
            this.insulating = insulating;
        }

        public double windReduction() {
            return windReduction;
        }

        public boolean insulating() {
            return insulating;
        }
    }

    // ------------------------------------------------------------------
    // 一、寒冷免疫（冻伤解除）
    // ------------------------------------------------------------------

    /**
     * 寒冷免疫判定：四面合格遮挡 + 方块光照 ≥8（材质/光照规则全部内含）。
     * 与风推互不干扰；抗寒环境调节模块的豁免在调用方另行判定（叠加关系：任一满足即安全）。
     */
    public static boolean coldSafe(ServerLevel level, BlockPos pos) {
        // ③ 方块光照 ≥8（仅方块光层，天光不计入）
        if (level.getBrightness(LightLayer.BLOCK, pos) < COLD_SAFE_LIGHT) {
            return false;
        }
        // ①+② 四面均有遮挡且材质合格
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            Occlusion occ = rayOcclusion(level, pos, dir.getStepX(), dir.getStepZ());
            if (!occ.insulating()) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------
    // 二、风推结算（独立于光照）
    // ------------------------------------------------------------------

    /**
     * 迎风面风推减免（0-1）：沿上风方向（风向的反向）采样首个遮挡方块的减免比例。
     *
     * @param windX 风推方向 X 分量（= 玩家被推向的方向）
     * @param windZ 风推方向 Z 分量
     */
    public static double windReduction(ServerLevel level, BlockPos pos, double windX, double windZ) {
        double len = Math.sqrt(windX * windX + windZ * windZ);
        if (len < 1.0E-4) {
            return 0.0;
        }
        // 上风方向 = 风推方向的反向（墙要挡在风来的那一侧）
        Occlusion occ = rayOcclusionFine(level, pos, -windX / len, -windZ / len);
        return occ.windReduction();
    }

    // ------------------------------------------------------------------
    // 遮挡射线采样与材质分级
    // ------------------------------------------------------------------

    /** 整格步进射线（四面遮挡检测）：1 格步长 × RAY_DIST 格。 */
    private static Occlusion rayOcclusion(ServerLevel level, BlockPos pos, double dirX, double dirZ) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int i = 1; i <= RAY_DIST; i++) {
            cursor.set(pos.getX() + (int) Math.round(dirX * i),
                    pos.getY(), pos.getZ() + (int) Math.round(dirZ * i));
            BlockState state = level.getBlockState(cursor);
            if (passesThrough(state, level, cursor)) {
                continue;
            }
            return classify(state, level, cursor);
        }
        return Occlusion.NONE;
    }

    /** 细步进射线（迎风面检测）：0.5 格步长 × RAY_DIST 格，支持斜向风。 */
    private static Occlusion rayOcclusionFine(ServerLevel level, BlockPos pos, double dirX, double dirZ) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (double d = WIND_STEP; d <= RAY_DIST + 1.0E-4; d += WIND_STEP) {
            cursor.set(pos.getX() + (int) Math.floor(dirX * d + 0.5),
                    pos.getY(), pos.getZ() + (int) Math.floor(dirZ * d + 0.5));
            BlockState state = level.getBlockState(cursor);
            if (passesThrough(state, level, cursor)) {
                continue;
            }
            return classify(state, level, cursor);
        }
        return Occlusion.NONE;
    }

    /** 风与冷都可穿透的方块：空气、无碰撞（火把/花草/雪片等）。 */
    private static boolean passesThrough(BlockState state, ServerLevel level, BlockPos pos) {
        return state.isAir() || !state.blocksMotion();
    }

    /** 材质分级：冷源名单 → 完整方块 → 半砖/楼梯/栅栏 → 其他不完整。 */
    private static Occlusion classify(BlockState state, ServerLevel level, BlockPos pos) {
        Block block = state.getBlock();
        // —— 冷源/松散材质名单（永不计入，光照补正无效）——
        // 走原版标签：覆盖全部原版变种（含 packed_ice/blue_ice/red_sand/powder_snow 等）；
        // 模组自定义土/沙/冰/雪方块，只要作者打进了对应原版标签即被正确判定。
        if (state.is(BlockTags.ICE) || state.is(BlockTags.SNOW)
                || state.is(BlockTags.SAND) || state.is(BlockTags.DIRT)
                || state.is(BlockTags.LEAVES) || state.is(BlockTags.SAPLINGS)
                || state.is(BlockTags.FLOWERS)) {
            return Occlusion.INVALID;
        }
        // —— 完整稳定方块（实心+稳定材质）——
        if (state.isCollisionShapeFullBlock(level, pos)) {
            return Occlusion.FULL;
        }
        // —— 非完整碰撞箱分级 ——
        if (block instanceof SlabBlock) {
            return Occlusion.SLAB;
        }
        if (block instanceof StairBlock) {
            return Occlusion.STAIRS;
        }
        if (block instanceof CrossCollisionBlock) {
            return Occlusion.LATTICE; // 栅栏/铁栏杆/栏杆类
        }
        return Occlusion.PARTIAL;
    }
}

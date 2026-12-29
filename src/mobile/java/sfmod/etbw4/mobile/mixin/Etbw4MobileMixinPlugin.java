package sfmod.etbw4.mobile.mixin;

import net.neoforged.fml.loading.FMLLoader;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.objectweb.asm.tree.ClassNode;

import java.util.List;
import java.util.Set;

/**
 * Mixin 配置插件：按目标类归属分别判定是否应用注入——
 * <ul>
 *   <li>{@code MixinPlanetShaderHandler} 目标类在主模组 {@code etbw4_core} 内，
 *       主模组缺席时跳过，否则 target 类解析失败崩溃；</li>
 *   <li>{@code MixinRapier3D} 目标类在 {@code sable}（Sable 物理）内，
 *       Sable 缺席时跳过（避免 target 类缺失）。</li>
 * </ul>
 * 全部防御式：任何异常按"不应用"处理，宁可少注入不可崩溃。
 */
public final class Etbw4MobileMixinPlugin implements IMixinConfigPlugin {

    private static volatile Boolean coreLoaded;
    private static volatile Boolean sableLoaded;

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null; // 注入目标为模组自有类（非 MC 类），无需 refmap
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.endsWith("MixinPlanetShaderHandler")) return isCoreLoaded();
        if (mixinClassName.endsWith("MixinRapier3D")) return isSableLoaded();
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, org.objectweb.asm.tree.ClassNode targetClass,
                         String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, org.objectweb.asm.tree.ClassNode targetClass,
                          String mixinClassName, IMixinInfo mixinInfo) {
    }

    /** 主模组加载判定（防御式：任何异常按未加载处理，宁可少注入不可崩溃）。 */
    static boolean isCoreLoaded() {
        Boolean cached = coreLoaded;
        if (cached != null) return cached;
        boolean loaded;
        try {
            loaded = FMLLoader.getLoadingModList().getModFileById("etbw4_core") != null;
        } catch (Throwable t) {
            loaded = false;
        }
        coreLoaded = loaded;
        return loaded;
    }

    /** Sable 物理模组加载判定。 */
    static boolean isSableLoaded() {
        Boolean cached = sableLoaded;
        if (cached != null) return cached;
        boolean loaded;
        try {
            loaded = FMLLoader.getLoadingModList().getModFileById("sable") != null;
        } catch (Throwable t) {
            loaded = false;
        }
        sableLoaded = loaded;
        return loaded;
    }
}

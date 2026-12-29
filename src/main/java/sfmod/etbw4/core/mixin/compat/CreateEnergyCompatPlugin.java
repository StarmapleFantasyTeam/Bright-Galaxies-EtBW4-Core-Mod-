package sfmod.etbw4.core.mixin.compat;

import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import net.neoforged.fml.ModList;

import java.util.List;
import java.util.Set;

/**
 * §195 Create Energy Compat 的 mixin 守卫：核心模组指向 Unbound 类的能量兼容 mixin
 * 只在 Unbound 真实在场上时才挂载，避免无 unbound 环境（单独分发 core 等）
 * 因目标类缺失而启动失败。其余 mixin（原版目标）一律放行。
 */
public class CreateEnergyCompatPlugin implements IMixinConfigPlugin {

    /** 本模组内指向 unbound 类的 mixin 包前缀（目标类缺 O 就必须跳过）。 */
    private static final String COMPAT_PREFIX = "sfmod.etbw4.core.mixin.compat.";

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName != null && mixinClassName.startsWith(COMPAT_PREFIX)) {
            try {
                return ModList.get().isLoaded("unbound");
            } catch (Throwable t) {
                // ModList 尚不可用的极端时序：保守放行（缺 unbound 时由 mixin 失败策略兜底）
                return true;
            }
        }
        return true;
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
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
}

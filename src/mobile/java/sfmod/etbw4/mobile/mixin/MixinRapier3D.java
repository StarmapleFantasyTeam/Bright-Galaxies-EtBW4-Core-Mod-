package sfmod.etbw4.mobile.mixin;

import net.neoforged.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sfmod.etbw4.mobile.Etbw4Mobile;
import sfmod.etbw4.mobile.env.MobileEnv;
import sfmod.etbw4.mobile.sable.SableNativeProvider;

import java.util.Locale;

/**
 * 接管 Sable 物理原生加载点（替代 SableBridge 的 MixinRapier3D）：
 *
 * <p>拦截 {@code dev.ryanhcode.sable.physics.impl.rapier.Rapier3D#loadLibrary}
 * （HEAD，可取消）。仅<b>安卓端且未安装 SableBridge</b>时生效：从
 * {@link SableNativeProvider} 取得已内置解压到 {@code <游戏目录>/.sable/natives/}
 * 的安卓版 {@code .so} 并 {@code System.load}，随后取消 Sable 原本的加载逻辑
 * （避免其落到被系统清理的 FCL 缓存目录）。</p>
 *
 * <p>若 {@code sablebridge} 仍加载，则本 Mixin 主动让位（不取消），由 SableBridge
 * 继续处理，二者安全共存。桌面端（非安卓）不取消，交还 Sable 桌面原生加载。</p>
 */
@Mixin(targets = "dev.ryanhcode.sable.physics.impl.rapier.Rapier3D")
public abstract class MixinRapier3D {

    @Inject(method = "loadLibrary", at = @At("HEAD"), cancellable = true)
    private static void etbw4mobile$loadAndroidRapier(CallbackInfo ci) {
        if (!MobileEnv.isAndroid()) return;        // 桌面端：交还 Sable 自身加载
        if (isSableBridgePresent()) return;        // SableBridge 在场：让位

        String path = SableNativeProvider.ensureNative();
        if (path != null) {
            try {
                System.load(path);
                Etbw4Mobile.LOGGER.info("[EtBW4 Mobile] 已从内置桥加载 Rapier 安卓原生: {}", path);
                ci.cancel();
                return;
            } catch (Throwable t) {
                Etbw4Mobile.LOGGER.warn(
                        "[EtBW4 Mobile] 内置 Rapier 安卓原生加载失败: {} [{}] —— 自动尝试应用私有目录降级",
                        path, diagnose(t));
            }
        }
        // 运行时降级：主路径不可 dlopen（实例在公共存储等）→ 应用私有目录再试一次
        String priv = SableNativeProvider.ensurePrivateNative();
        if (priv != null && !priv.equals(path)) {
            try {
                System.load(priv);
                Etbw4Mobile.LOGGER.info(
                        "[EtBW4 Mobile] 已从应用私有目录加载 Rapier 安卓原生（运行时降级成功）: {}", priv);
                ci.cancel();
                return;
            } catch (Throwable t) {
                Etbw4Mobile.LOGGER.error(
                        "[EtBW4 Mobile] 应用私有目录降级加载仍失败（已交还 Sable 原生逻辑）: {} [{}]",
                        priv, diagnose(t), t);
            }
        }
        // 两级都失败：不取消，交还 Sable 原生逻辑（其报错即为最终诊断）
    }

    /** 按安卓版本给出加载失败的最可能原因（诊断提示，不影响流程）。 */
    private static String diagnose(Throwable t) {
        int sdk = MobileEnv.androidSdk();
        if (t instanceof UnsatisfiedLinkError) {
            String m = String.valueOf(t.getMessage()).toLowerCase(Locale.ROOT);
            if (m.contains("alignment") || m.contains("pagesize") || m.contains("load segment")) {
                return "疑似 16KB 页对齐问题 (sdk=" + sdk + "，Android 15+ 部分设备启用 16KB 页；"
                        + "此 .so 为 SableBridge 原构建，可能为 4KB 对齐)";
            }
            if (sdk >= 29) {
                return "疑似路径不可 dlopen (sdk=" + sdk + "：命名空间限制，"
                        + "请把实例目录放应用私有/内部存储)";
            }
        }
        return "sdk=" + sdk + " launcher=" + MobileEnv.launcherType();
    }

    private static boolean isSableBridgePresent() {
        try {
            return ModList.get().isLoaded("sablebridge");
        } catch (Throwable t) {
            return false;
        }
    }
}

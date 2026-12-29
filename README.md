# EtBW4 · 群星征途（etbw4_demo17 / build 14017）

Minecraft **1.21.1 NeoForge** · 技术栈：**Create 6 + Create:Aeronautics（Simulated）+ Stellaris + Curios**

## 本版本（demo10）已实现

- **飞船逻辑绑定**：`ShipStructureScanner` 从终端 BFS 连通扫描整个结构，判定
  "核心设备齐全（终端+储能舱+充能方块）/ 密封性（§3.2 规则）/ 舱门全关 / 玩家在结构内部"，
  权限判定树（§3.1）逐步提示（多语言）。Aeronautics 负责把结构真正变成可飞物理单位，
  本模组不硬依赖其内部 contraption API（编译稳健）。
- **飞船终端 UI**：深蓝科技风面板骨架（星图导航 / 能量状态 / 链接区预留），
  能量经 Menu DataSlot 同步。
- **星图数据源 = Stellaris**：直接读取 Stellaris datapack `data/<ns>/planets/*.json`
  （官方文档格式），不依赖 Stellaris 运行时 API。
- **能量系统**：账本在储能舱 BE（电池槽×4，每 10 tick 充 5%）；
  按距离消耗（萨莱娅 75% 固定 / 土卫六·冥王星 8% / 其余 15% 档，上限 75%）；
  手持星能电池右击飞船充能 25%（按实际填充量扣减返还余量，满/不足均有提示）。
- **进度弹窗**：模组内置 HUD 弹窗（右下角滑入/滑出，方向已修正），
  配置开关 `custom_progress_toast`（默认开，关=原版成就弹窗），CG 期间始终隐藏。
- **跃迁过场 CG 骨架**：黑幕→星门闭合→光球光速消失→星门打开→光球穿出→淡出，
  字幕挂右下角 5 秒隐藏；后续接入真实 contraption 跟踪运镜。
- **萨莱娅星移植**：Stellaris planet JSON + 维度/群系 JSON（1.21.1 格式闭环）+
  30 小时昼夜 + 大气压/重力 Debuff（Curios 环境调节器/引力稳定装置豁免）+
  深邃靛蓝天空气氛（DimensionSpecialEffects）。
- **8 语翻译**：en/zh_cn/zh_tw/ja/el/ko/th/lzh（文言文）随包附带。

## 本地编译

```bash
# 需要 JDK 21（NeoForge 1.21.1 要求）
./gradlew build          # 或 gradle build
./gradlew releaseJar     # 产出 build/release/etbw4_demo10.jar
```

> ⚠️ **网络要求**：编译需可访问 `maven.neoforged.net`（NeoForge 本体与 moddev 插件源）。
> 本项目开发环境（沙箱）因 DNS 污染无法访问该域名，因此本仓库交付的是
> **未在沙箱内编译验证过的源码**。依赖坐标（moddev 插件版本、Aeronautics 的
> Curse maven 坐标等）若与本地可解析版本不符，请按注释微调。
> Maven Central 已预置阿里云镜像（`maven.aliyun.com`）。

## 后续阶段（按既定规划）

1. 机械门系统（框架绑定/四向螺旋滑缩动画/关门协议）；
2. Aeronautics contraption 跨维度搬运（飞船整体传送）；
3. 首跳完整《霜原跃迁》CG 与实时运镜；
4. 萨莱娅星银树天气/光屑/荧光水/银木蝶等内容方块移植；
5. 进度弹窗按成就等级的多级配置；Curios 槽位类型注册（env_module / field_device）。

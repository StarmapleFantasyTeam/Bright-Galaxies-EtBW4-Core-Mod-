# etbw4 核心模组 更新记录

> 由主 PROGRESS.md（完整流水，含实装前计划）按模组拆分的已实装条目。
> 条目保留原 §节号，可回主文档对照上下文与规划背景。

---
## §39 demo20 修复 · 星系注册表错误 + 全息高亮 + 移动端分支（etbw4_mobile）· 2026-10-28

### 一、星系注册表错误修复（用户报告崩溃）
- 现象：进入星系维度时崩溃，`MappedRegistry.freeze` 报
  `Unbound values in registry minecraft:worldgen/configured_feature: [etbw4:brotia_plant]`；
  根因日志 `No key config in MapLike[{"type":"etbw4_core:brotia_plant"}]`。
- 根因：`data/etbw4/worldgen/configured_feature/brotia_plant.json` 缺少 `config` 字段。
  `BrotiaPlantFeature` 用 `NoneFeatureConfiguration.CODEC`，配置必须显式给 `{}`。
- 修复：补 `"config": {}`（现 56 B）。brotia_biome 第 9 层 features 引用该 configured_feature，
  注册表绑定后维度正常加载。
- 已并入主 jar `etbw4_demo20-14020.jar`（578,768 B，含 brotia 修复 + 全息类 + holo 语言键）。

### 二、准心全息高亮（无需玉 / Jade）
- 新类 `client/HolographicHighlight`：`@EventBusSubscriber` 自注册
  `RegisterGuiLayersEvent.registerAboveAll(ID, ::render)`（ID = `etbw4_core:holo_highlight`）；
  每帧读 `minecraft.hitResult`，命中方块显示「来源模组 + 注册 id」，命中实体额外显示血量。
- 新类 `client/HoloAnimPolicy`：`Tier{INSTANT,FADE,FULL}` + 静态 `setOverride(Supplier<Tier>)` +
  `resolve()`（覆写优先，否则 FULL）——动画分级原生落在主模组。
- 语言键 `etbw4.holo.source` / `etbw4.holo.health` 追加到 11 语（zh_cn：「来源：%s」/「生命值：%s」）。
- 客户端开关 `Etbw4ClientConfig.HOLO_HIGHLIGHT_ENABLED`（holoHighlightEnabled()）。

### 三、移动端分支 mod（etbw4_mobile）实装 + 构建修复
- 独立 `sourceSets.mobile`（java/resources 子目录），共享主源集 ModDevGradle 编译环境，
  产出独立 mixin jar `etbw4_mobile-14020.jar`（26,147 B）。
- 架构（原生适配在主 mod，安卓优化在新 mod）：
　· `holo/HoloPolicyBridge`：`Etbw4Mobile` 构造里 `install()`，加载时
　　`HoloAnimPolicy.setOverride(HoloPolicyBridge::resolve)` 覆写默认；移动端默认 INSTANT
　　瞬间显示（Android 显式选 FULL 时给警告）。
　· `mixin/MixinPlanetShaderHandler`：门控 PostChain（默认关高配着色，保留天空/原版光照）；
　　`Etbw4MobileMixinPlugin` 按 `etbw4_core` 是否加载决定是否应用。
　· `sable/DependencyBridgeCheck` + `env/MobileEnv`：Sable / SableBridge 适配检测与诊断。
　· `command/Etbw4MobileCommands`：`/etbw4mobile status|shaders|holo`（CommandSourceStack 泛型）。
　· 三语 `assets/etbw4_mobile/lang/{zh_cn,en_us,zh_tw}.json`（无文言）。
- 构建阻塞修复：`processMobileResources` 报
  `Entry META-INF/neoforge.mods.toml is a duplicate`——NeoForge moddev 把移动端源集
  resources 写入同一 Copy 规范两次。在 `build.gradle` 对 `processMobileResources` 与
  `mobileJar` 设 `duplicatesStrategy = DuplicatesStrategy.EXCLUDE`（保留移动端自有一份）。
- 构建环境：系统默认 `java` 为 JDK 20（Zulu），NeoForge 1.21.1 需 JDK 21，
  构建前 `export JAVA_HOME=/root/tools/amazon-corretto-21`（21.0.12）。

### 四、版本与交付
- 主模组：`/workspace/etbw4_demo20-14020.jar`（578,768 B；含 brotia 修复 + HoloAnimPolicy /
  HolographicHighlight + holo 语言键）+ 别名 `etbw4_demo20.jar`。
- 移动端分支：`/workspace/etbw4_mobile-14020.jar`（26,147 B）+ 别名 `etbw4_mobile.jar`。
- 三份文档同步：本 §39；《探光4更新总结》demo20 修复小节；《探光4开发文档V6.9》附录 E.7。

---
## §57g etbw4-devtest 开发者调试模组（2026-11-21）

- 因 Unbound 火箭/飞船升级流程对调试太繁琐（用户："为了调试我还得先彻底研究明白"），单独拆出调试模组 **`etbw4-devtest`**：创造模式快捷入口，一键生成最高级火箭、满阶飞船，简化测试；日后需要可再合并进主模组。
- 同期交付：`etbw4-devtest-1.0.0.jar` / `etbw4-devtest-src-1.0.0.zip`。
- 崩溃记录：传送萨莱娅、火箭发射 CG 中崩溃（11-21）。

---
## §79 深空贴图机制考证 + 三颗星球 SE 展开图复用（etbw4 14051，2026-11-28）

用户定案：先复用三颗已有自定义贴图的星球（蜜渊/奥森利斯/萨莱娅）的 Space Engine 展开图作深空 chart；结论与考证一并存档，避免后来人踩「成品球图当 chart」的坑。

- **两套贴图形态分工（反编译 PlanetBall / Atlases 字节码考证）**：
  - **深空球面**走 {@code textures/space/<id>.png}：128×128 **正方形展开图**（四角不透明、无预设明暗）。`AddonWorlds.chart()` 构造资源路径 → `PlanetBall.lambda$chart$2` 用 `getResourceManager().open()` 读图压成 128×128 → `shape()`（等距圆柱参数化：turn=经度/row=纬度）+ `paint()`（逐像素采样 + 5 档硬明暗 BRIGHTNESS=[0.16,0.55,0.85,1.0,1.1]）动态球面化。
  - **维度内天空**走 `textures/environment/celestial/<sprite>.png`：32×32 **圆形成品球**（透明边、自带明暗），`Atlases.reloadCelestials()` 用 `DirectoryLister("environment/celestial")` 打成 TextureAtlas，`SkyCanvas/DeepSky/WandererSky/EndSky` 等直接贴穹顶、**不做球面采样**。
  - 结论：同名不同目录各司其职；成品球图（圆边/透明/自带明暗）**不能**当深空 chart——会被二次球面化出「球中球」怪圈（HD40307_g1/kepler296e 实测翻车）。

- **三颗星球 chart 复用**：SE 贴图包（`spaceengine_textures.zip`）里 `planets/<星球>/Surface/base.png` = 256×256 正方形展开图，与 Unbound chart **同构**，LANCZOS 降至 128×128 落位：
  - `assets/etbw4_core/textures/space/melabyss.png`（蜜渊星，0 磁场）
  - `assets/etbw4_core/textures/space/orsonlis.png`（奥森利斯，3× 人造磁场）
  - `assets/etbw4_core/textures/space/saleia.png`（萨莱娅，1.8× 天然磁场，蓝海绿陆效果最好）
  - **寒涡星无 base.png**（只有 cubemap 六面 LOD 瓦片 `pos_x/neg_x/.../0_0_0.jpg`），需立方体重投影或另画展开图，本轮未动。
  - `Etbw4UnboundAddon` 深空 chart 改为：classpath 直读探测 `assets/etbw4_core/textures/space/<id>.png` 存在性（同 `PlanetRegistry.loadBuiltin` 思路，注册期早于 ResourceManager），存在则用新展开图、缺席回落旧 `planetTexture()`。**详情区/星志书观测 UI 仍走 `planetTexture()`**（方形成品球图），两路互不干扰。

- **贴图形态规则（答疑沉淀）**：正方形展开图（有海陆/明暗/极点差异的「一张世界地图」）= 正式深空行星 chart；MC 原版无缝平铺方块贴图 = 球面化出马赛克 + 平铺规律暴露 + 极点压缩，只适合整活彩蛋（如深空飘一颗「大理石球」），不作正式行星贴图。

- 编译：`gradle compileJava` 通过（Etbw4UnboundAddon.java + 3 张 png，未出包）。

---
## §80 Unbound 环境 API 磁场考证 + 磁场接入星球环境规格（etbw4 14052，2026-11-28）

用户问：Unbound 星球环境 API 能否支持自定义磁场参数？答复：**不能**，磁场只能自研；本轮把已固化的磁场倍率正式接入自研星球环境规格。

- **Unbound 环境 API 考证（反编译 `me.moltea.unbound.api.life.Environment` / `ClimateRule` / `LocalClimate`）**：环境查询只有 `airless / breathable / breathes / worldHeat / acid / localHeat / exposure / acidity / gravity / weightless`；`ClimateRule.at(ServerPlayer,float) → LocalClimate(heat, share)` 仅两维，无磁场；`Environment.addClimateRule` / `addGravityPlace` 只挂热量/重力。全 API 包唯一的 `magnetic` 是方块标签 `LifeTags`（磁力靴贴金属用），非星球维度属性。结论：Unbound 无「磁场强度」这一维度参数，磁场供能必须自研（沿用 §78 SERVER 配置路线）。
- **磁场接入环境规格**：`Etbw4Config.fieldMultiplier(ResourceLocation)` 加防御式读取（`safe()`，客户端/配置未就绪返回默认值不抛异常）；`PlanetEnvs` 新增实例方法 `fieldMultiplier()` + 静态方法 `fieldMultiplier(ResourceKey<Level>)`——实时读 SERVER 配置（不固化在枚举构造期，OP 改配置立即生效），非星球维度返回 0。后期「天然取能器」可直接按环境规格取值，不必再逐条查 config。
- **本包净改动**（14051→14052）：§78 六星球磁场倍率配置 + §79 三张深空 chart 贴图 + 本轮磁场接入环境规格，三者此前均「编译通过未出包」，本轮一并打包。
- 编译 / 构建：`gradle build -x test` 成功（4 条 deprecated bus() 警告，无错误）。产物 `/workspace/etbw4_demo37.3-14052_magnetic_field.jar`。

### 各模块现状盘点（2026-11-28 11:30 用户问「UI 和小游戏现在什么情况 / 昨天让改的开发者快捷配置怎么样了」）

- **开发者快捷配置 = §77 统一任务配置器 `npcs_goal.json`**：已落地并打包进 `etbw4-minigame` 0.4.1（`/workspace/etbw4-minigame_0.4.1_unified_quest.jar`）。代码 `quest/UnifiedQuestAddon`（NeoForge 自动发现）启动期读 `config/etbw4/npcs_goal.json`，缺席写框架级示例模板（含全部目标/奖励类型 + `//` 注释），原生+小游戏任务混配、改文件重启生效。**工作区当前无生成的 npcs_goal.json**（该文件在玩家运行时首次启动才写出，属正常）。
- **小游戏模块**：0.4.1 已打包（§76 多列表组关卡 + §77 统一配置器），源码最后改动 11-27 23:00，与 jar 一致，无未出包改动。
- **UI 模块（etbw4_uistyle）**：1.2.5 已打包（§70c~§74 全息面板底图/电路特效 + 主菜单接 Unbound 原生星空 + 真实火箭实体舰队 + 种子随机构图），源码最后改动 11-27 15:25，与 jar 一致，无未出包改动。

---
## §84 进阶通信模块经济与远程交易体系：银河币 / 凭证 / 双子页 GUI / 虚拟交易表（etbw4 demo37.3-14053，2026-11-28）

用户定案：兑换机（独立方块）取消——SC↔银河币兑换、凭证管理、远程交易全部整合进「进阶型通信模块」；升级用**两套独立物品**（同船装哪个等级就是哪个等级，覆盖安装）；凭证绑**交易表**而非实体（**虚拟交易方案③**），NPC 不在场也能交易；无效凭证（数据无法识别）放入凭证槽**拒绝插入 + 红字提示**；数据舱存玩家 persistentData（凭证 9 格 + 银河币储存槽，随人走）。

- **物品三件套（registry）**：`galaxy_coin` 银河币（复用旧货币 id 语义；贴图=原信用点 stellar_coin.png）、`trade_credential` 远程交易凭证（NBT 存 people/job，动态名「XX民族·XX职业凭证」，DataComponents.CUSTOM_DATA）、`advanced_comm_module` 进阶型通信模块。模型/贴图/lang（en+zh）齐备。
- **凭证数据层 `TradeCredentials`**（唯一入口，全防御式）：绑定（仅空白可写）/ 解析 / 状态 BLANK·VALID·STALE / **可用性三条件**（NBT 完整 + 民族·职业在册 + **交易表 JSON 可探测**——`species.trades(job,1..5)` 表 id 在 ResourceManager 探测，专用服 getResourceManager 优先、客户端 ClientResourceProbe 回落，探测环境缺席宽松放行）。`usable(stack)` = 凭证槽准入校验唯一入口。
- **凭证自动注册 `TradeCredentialAddon`**：addon register 时遍历 `NativeRoster.all()` × `Natives.jobs()`，`Natives.addTrade` 给每个 (民族, 职业) 注册「凭证交易」（银河币付款，价格走 SERVER 配置 `economy.credential_price`）；监听 `NativeEvents.TRADED` **买即绑定**（扫描买家背包第一张空白凭证写入交易方 people/job）；兜底 `TradeCredentialEvents` 手持空白凭证右键原住民绑定。
- **进阶安装 `CommModuleHandler`**：`NBT_COMM_ADVANCED` 标记；进阶右键已装基础模块的飞船**覆盖安装**（清基础标记），重复安装拒绝；`ridingAdvancedShip()` 查询。
- **打开链路**：G 键 → `/etbw4 comm` → `CommTerminal.open` 分流——进阶（或调试直连态）→ 收集 SectionProvider 文本行 → `OpenAdvancedCommPayload`（S2C）→ 客户端 `AdvancedCommScreen`；基础 → 原聊天菜单不变。
- **数据舱 `AdvancedCommData`**（玩家 persistentData `etbw4_adv_comm`）：凭证 9 格（`insertCredential` 准入校验：仅凭证物品且 `usable` 通过，无效拒绝）、银河币储存槽（long）、取出给回背包（满落地）。
- **双子页 GUI `AdvancedCommScreen`**（自绘 Screen，无容器菜单）：橱窗页（凭证槽 9 格徽记 + 通讯录列表点击远程交易 + 兑换按钮 50SC→1币/1币→SC + 储存槽取出/存入手持 + 提示区红字）；通信页（服务端文本行滚动渲染）。SC 余额右上角（复用 StellarCoinHud 缓存）。
- **服务端权威 `AdvancedCommServer`**（C2S `AdvancedCommActionPayload`，动作码通用 `AdvancedCommOps`）：存取凭证 / 双向兑换（守恒：先校验后变更，部分取出按实际数量入账；SC 走 GalaxyCoin 门面自动同步 HUD）/ 币存取 / 打开远程交易 / 购买。处理完必发 `AdvancedCommSyncPayload` 快照（通讯录条目+币余额+提示文案）。
- **虚拟交易 `VirtualTradeServer`**（方案③核心，全公开 API 零 mixin）：数据包表 `NativeSpecies.trades(job,lv)` → `Trades.add(level, player, offers, tableId)`（context=玩家，探图类按玩家位置解析）；附属交易 `AddonTrades.all()` 过滤 (people,job) → `Trades.offer` 重建；**每日补货缓存**（玩家×民族·职业×游戏日，重开不洗牌）；购买按当日缓存行重建 MerchantOffer → 库存/代价校验 → 扣款发货（`BUY_VIRTUAL_OFFER`）。
- **虚拟交易面板 `VirtualTradeScreen`**：货品行（代价→结果、售罄置灰、剩余次数）+ **NPC 模型渲染区**（`NativePortrait`：`unbound:addon_native` 实体类型 + public setPeople/setJob 构造快照实体，复用 Unbound `Portrait.entity`（对话窗口同款），缓慢自转；模型缺席回落民族徽记——**模型缺失不影响交易**）+ 点击行购买。
- **网络**：`OpenAdvancedCommPayload`(S2C)、`AdvancedCommActionPayload`(C2S)、`AdvancedCommSyncPayload`(S2C)、`VirtualTradeOffersPayload`(S2C)。客户端处理走反射守卫（专用服安全），异常静默回落。
- **编译**：`gradle build` 通过。产物 `/workspace/etbw4_demo37.3-14053_trade_terminal.jar`。
- **实机验证项**：①虚拟面板交易表解析与每日补货观感；②NativePortrait 快照模型渲染（若未在册自动回落徽记）；③兑换守恒与 HUD 同步。

---
## §108 etbw4 源码（不打包）：森勒尔贴图重绘 + 柯伊伯双星贴图/语言键补完（2026-11-30）

### 一、森勒尔（senleer）全套贴图按参考图重绘
- 用户给出参考图（128×128）：浅青绿底 + 土黄/奶油色相间条带 + 右下深橄榄色风暴斑；
  原图两侧不衔接，仅作风格参考。重绘时条带横向以 2π 周期正弦构造，保证球面贴图左右无缝。
- 生成逻辑（明确分带替代上一版被噪声打散的连续正弦场）：5 条黄/奶油波带（中心 9/20/31/42/55，
  半高 2~5、波幅 1.4~2.0）+ 底色青绿宽尺度明暗 + ±4 细噪声；风暴斑（45,47）rx8.5/ry5.0，
  三次旋涡扰动 + smoothstep 软边 + 外围晕圈。
- 覆盖 5 张：`planet/senleer.png`(64²)、`gui/sprites/observatory/body/senleer.png`(64²)、
  `environment/celestial/senleer.png`(32²，LANCZOS 缩)、`sky/planet_senleer.png`(16²)、
  `planet_bar/senleer.png`(64×16，独立条带切片 + 小风暴斑)。
- 无缝验证：x=0 与 x=63 列总色差 630/192 通道 ≈ 3.3，纯在逐像素噪声水平（条带结构零落差）。

### 二、创神星/妊神星收尾（接 §106 前被打断项，仅源码不打包）
- **反编译确认命名键**：Unbound `Space.addBody` 常量池 `space_body.<ns>.<path>`，HUD/星图附加键
  为 `.near`/`.facts`（AddonSpace.nearKey/factsKey 字节码拼接 `\u0001.near`/`\u0001.facts`）。
- **星图贴图**（仿 etbw4 自研星图俯视地表画风，128² RGB）：
  `space/quaoar.png` 红褐-灰冰混合地表+暗色撞击盆地（14 处伪环形山）；
  `space/haumea.png` 高反照率蓝白冰壳 + 22 条斜向冰脊条痕（x 周期正弦，左右无缝）。
- **环贴图**（仿 saturn_rings.png 规格：128²、纵向均匀、x=径向剖面 0→127 映射内→外倍率）：
  `quaoar_rings.png` 双环三段亮带（0.10-0.22 内带 / 0.56-0.70 Q1R 亮带）+ 0.30-0.42 主间隙 + 暗弱物质；
  `haumea_rings.png` 大部透明，0.42-0.58 一条窄亮环（白蓝，alpha 120-250）+ 0.36-0.66 微弱外晕。
- **14 语补键**：`space_body.etbw4_core.quaoar/.near/.facts` 与 `...haumea/...` 共 6 键 ×
  zh_cn/zh_tw/en_us/ja_jp/ko_kr/fr_fr/ru_ru/nl_nl/el_gr/th_th/ms_my/haw_us/lzh/bo；
  facts 为多行（\n）星图档案（距日/半径/自转/特色），haumea 注明"可登陆"（lands 关联 §59 维度）。
- **编译验证**：gradle 9.3.0 --offline `compileJava` BUILD SUCCESSFUL（强制 touch 重编 Unbound 扩展类）。
- 遵循"先扩展源码不打包"：以上变更全部只进 `etbw4/` 源码树，不重打整合包、不升版本。

---
## §121 唱片《星际航线》三连修复：jukebox_song datapack 化 + 专属贴图（etbw4 14053 修订，2026-12-01）
- 真机三症状（不出声 / 无曲目 tooltip 灰行 / 唱片机播放无字幕）同源：**1.21.1 的
  `jukebox_song` 是 datapack 注册表**，DeferredRegister 代码注册对它静默无效——
  物品侧 jukeboxPlayable 组件存在（javap 核实 show_in_tooltip=true）但 song 条目解析失败。
- 修复：
  - 新增 `data/etbw4_core/jukebox_song/star_voyage.json`（sound_event=etbw4_core:star_voyage、
    description=翻译键、length 195.81s、comparator 15）；
  - 从总线移除 ModJukeboxSongs 注册（防与 datapack 重复注册）；
  - 生成专属贴图 `textures/item/music_disc_star_voyage.png`（深空蓝黑盘+青色标签环+高光弧），
    模型 layer0 改指专属贴图（原为 minecraft:item/music_disc 通用白盘）。
- **真机确认：音乐正常播放 ✓（用户 12-01 回报）**。
- 数据包命名空间统一待办：用户提出 etbw4_core 的 data 内容统一迁 `etbw4` 命名空间
  （glow_fish 掉落表需同步实体命名空间引用，先不急）。

---
## §22 demo10（build 14010）· 1.21.1 NeoForge 重构 · 2026-10-21

### 环境限制（重要）
- 沙箱对 `maven.neoforged.net` 存在 **DNS 污染**（解析到 Meta IP 段），且内部代理不转发
  外部 maven 流量、公共 DNS/DoH 不可达 → **沙箱无法下载 NeoForge，无法完整编译**。
- 交付为**完整可编译源码工程**（已配置官方源 + 阿里云 Central/插件镜像），
  需在可访问 NeoForge 源的环境执行 `gradle build` 产出 jar；依赖坐标已尽最大努力
  对齐调研结果，个别（moddev 插件版本、Aeronautics Curse 坐标）标注需按本地微调。

### 架构决策
1. **星图数据源 = Stellaris datapack**：自读 `data/<ns>/planets/*.json`（官方文档确认格式），
   不依赖 Stellaris 运行时 API 类（编译/运行稳健）。
2. **飞船逻辑绑定 = 方块连通 BFS 扫描**：终端 → 结构全集 → 判定核心设备齐全 /
   密封（§3.2）/ 舱门全关 / 玩家在船内；Aeronautics 负责真实物理飞行，
   本模组不硬依赖其内部 contraption API。
3. **能量账本在储能舱 BE**（电池槽×4，每 10tick 充 5%），终端面板经 DataSlot 同步能量。
4. 本阶段跃迁 = **玩家**跨维度传送（安全地表落点）；contraption 整体搬运留待下阶段。

### 已实现
- 工程：NeoForge 1.21.1 / Java21 / build 14010 / archives etbw4_demo10；37 个 Java 文件。
- 方块：飞船终端（LIT+BE）、储能舱（BE）、充能方块、星光充能台、机械门框架。
- 物品：星能电池（不可堆叠，DataComponent 存能量）、星能核心、星系精华、机械门构造器、
  环境调节模块 / 场域装置（Curios 检测）。
- 权限判定树 §3.1 全链路提示（多语言）+ 手持电池充能（25%/实际量/满与不足提示）。
- 星图 UI 骨架（深蓝科技风：网格/列表点选/跃迁按钮/能量条）+ C2S 跃迁包（NeoForge payload）。
- 能量规则：萨莱娅 75% 固定 / 土卫六·冥王星 8% / 其余 15% 档，上限 75%。
- 内置进度弹窗（右下角滑入滑出，方向已修正；配置开关；CG 期间隐藏）。
- 过场 CG 骨架：黑幕→星门闭合→光球光速消失→星门打开→光球穿出→淡出 + 右下角字幕 5s。
- 萨莱娅移植：Stellaris planet JSON、dimension/dimension_type/biome（1.21.1 闭环，全部 JSON 校验通过）、
  30h 昼夜、大气/重力 Debuff（Curios 豁免）、靛蓝天空 DimensionSpecialEffects。
- 8 语翻译（含泰语非星体全译、文言文），自动补齐代码引用的 15 个新键。

### 下一步
机械门系统 / contraption 跨维度 / 首跳完整 CG / 萨莱娅内容方块（银树·光屑·荧光水·银木蝶）/
弹窗按成就等级配置 / Curios 槽位类型注册。

---
## §23 星球环境框架与机制（V5.2 §6 / §6.2 · demo10.1）

### 目标
实现全部已规划星球的环境框架与机制；生物自然生成与结构暂不加（BOSS 以刷怪蛋手动召唤测试）。

### 环境参数总表（代码 PlanetEnvs + 数据包对齐）
| 星球 | 温度 | 大气 | 重力(Stellaris) | 距离 | 环境威胁 | 豁免 |
|---|---|---|---|---|---|---|
| 霜原星 frost_star | 12°C | 可呼吸(oxygen) | 9.81 m/s² | 0 ly | 无 | — |
| 寒涡星 cryora | -220°C | 稀薄 | 10.79 | 500 ly | 冻伤+缓慢 | 环境调节模块 |
| 灼焰星 kausia | 260°C | 高氧 | 10.30 | 1200 ly | 持续点燃 | 抗热模块 |
| 毒蚀星 brotia | 90°C | 腐蚀 | 10.99 | 2400 ly | 中毒+护甲腐蚀 | 待定（耐蚀合金） |
| 蜜渊星 melabyss | 26°C | 甜润(oxygen) | 9.62 | 3600 ly | 糖浆黏滞（缓慢，入水加倍） | 环境调节模块 |
| 萨莱娅星 saleia | 21°C | 3.18 atm | 12.36 | 10000 ly | 大气/重力 Debuff + 30h 昼夜 | 环境调节+场域装置 |

### 天气事件（V5.2 §6.2 双星对称，载体=维度原生雨/晴）
- 寒涡星<b>冰雹雨</b>：晴期每 1200 刻判定，70% 概率开启，持续 28,000 刻；开启时广播提示+雷声。
- 灼焰星<b>烈焰雨</b>：40% 概率，持续 32,800 刻；**雨停后 5 秒（100 刻）余烬延迟**——
  露天无防护玩家每 20 刻被重新点燃（对抗原版淋雨/雨停灭火），表现为"着火不立刻灭"。
- 冰雹资源窗口：冰雹期间每 200 刻对每位玩家随机取玩家周边 64 格网格（不取玩家所在格），
  在网格中心地表（MOTION_BLOCKING_NO_LEAVES 顶面，需非空气+下方实心）生成**冰晶方块**。

### 新增/改动
- Java：`planet/env/PlanetEnvs`（环境规格枚举+维度键+萨莱娅键一致性校验）、
  `planet/env/PlanetEnvHandler`（统一 tick：天气状态机/冰晶网格/余烬/环境威胁/进入提示一次）、
  `ServerEvents` 改挂 PlanetEnvHandler（SaleiaEnvHandler 由其内部调用，逻辑不变）。
- 物品：**抗热模块** heat_resist_module（灼焰星高温豁免；占位配方 4 冰晶+4 铁锭+1 星系精华，
  V5.2 标注配方待定）。
- 方块：**冰晶** ice_crystal（微光 5、可挖掉落自身 + loot_table）。
- BOSS（V4.0 数值不变，均不注册自然生成，创造栏刷怪蛋手动召唤）：
  - 烈焰骑士 flame_knight：1760 血 / 二阶段 <800（移速+攻击+4+持续火焰粒子，攻击点燃 4s，火焰免疫）；
  - 腐化飞龙 corruption_dragon：2060 血 / 二阶段 <1000（毒雾脉冲：12 格内剧毒 II，攻击附毒，飞行）。
  - 渲染器占位复用原版僵尸/幻翼模型（实体 is-a 复用类型，运行安全），专属模型待换。
- 灼焰星烈焰人自然生成（唯一例外）：biome spawner
  `minecraft:blaze weight 10 / min 1 / max 2` ——
  **参考数值**：与原版绯红森林(crimson_forest)烈焰人同档（同池僵尸 95/骷髅 100 下为中等频率）。
- 数据包：5 星球 × (Stellaris planet / dimension_type / dimension / biome) = 20 JSON，
  引用闭环校验通过；dimension_type 暂用 minecraft:overworld 天空效果（后续定制）。
- 资源补齐：demo10 全部 6 方块 blockstates/block models + 15 item models
  （引用原版贴图占位，消除紫黑方块），刷怪蛋用 template_spawn_egg（原版 ItemColors 自动上色）。
- 翻译：8 语 +15 键（环境提示/天气/BOSS/物品/阶段），键集 104（泰语仍缺 planet.* 18 键=设计如此）。

### 已知限制 / 下一步
- 毒蚀星防护物（耐蚀合金）与抗热模块正式配方待定（现为占位配方）。
- dimension_type 天空效果、biome features/carvers、专属模型贴图待内容阶段补。
- 首跳解锁链（寒涡冰晶→抗热模块→灼焰星着陆资格）待跃迁权限系统接线。

---
## §24 自定义资源贴图补齐（demo10.1 · remake 打包）
- 程序生成 25 张像素贴图（此前全部引用原版贴图占位）：
  - 方块 6 张 16×16：飞船终端（深蓝发光屏+金色角铆钉）/储能舱（能量条）/充能方块（闪电）/
    星光充能台（十字星光）/机械门框架（橙铜框+铆钉）/冰晶（冰蓝晶体+裂纹）；
  - 物品 7 张 16×16：星能电池（星标）/星能核心（菱形晶体）/星系精华（漩涡瓶）/抗热模块（散热条）/
    环境模块（表盘）/场域装置（雷达）/机械门构造器（扳手）；
  - Stellaris 星球 6 张 64×64 + 星球条 6 张 64×16（六色系：蓝白/冰蓝/橙红/紫绿/焦糖/金光）。
- 全部模型 JSON 同步指向 etbw4_core 自有贴图（引用完整性校验 0 缺失）；
- 清理工程根目录散落的 8 个 lang 副本（正本在 src/.../lang/）；
- 交付包：etbw4_core_mod_mc1.21.1_remake.zip（源码+数据包+贴图+文档，186 文件）。

---
## §25 自定义维度天空系统 + 比邻星 b 更名 + 费罗尼斯卫星（V5.4 · build 14010）

### 需求映射
| 需求 | 落实 |
|---|---|
| 旧版星系 / JITL 式自定义天空渲染层，不沿用原版主世界天空 | 新增 `client/render/Etbw4SkyEffects` + `Etbw4SkyRenderer` + `Etbw4SkyProfile` + `CelestialBody`，实现 NeoForge `DimensionSpecialEffects#renderSky` 钩子（返回 true 即完全接管 vanilla `LevelRenderer.renderSky`） |
| 萨莱娅的金属人造卫星（Ferronis / Orsonlis），地表纯铁块，非必须分支星球 | 新增 `etbw4:ferronis` 全套（dimension / dimension_type / biome / noise_settings / planet）；noise_settings 的 surface_rule 改为 `bedrock 层 → minecraft:iron_block` 通配，`aquifers_enabled:false`、`sea_level:-54`（−54 以下岩浆、其余全空气，无海不淹） |
| 蜜渊星的卫星不写进去 | `melabyss` profile 只注册主恒星，无任何卫星 billboard |
| 原霜原星更名为真实天体比邻星 b | dimension/dimension_type/biome/planet/lang/贴图全部 frost_star → proxima_b；`PlanetEnvs.FROST_STAR` → `PROXIMA_B` |
| 霜原星合并为寒涡星 | 世界观层面并入寒涡星（代码注释已标注），寒涡星参数不变 |
| 还原南门二双星 | proxima_b 天空 = 1 颗红矮星（视直径 27°，最大）+ 南门二 A/B 两颗黄色恒星（4.2° / 3.4°，极小，同初相故天空永成双） |
| 其他星球不渲染月亮 | cryora / kausia / brotia / melabyss 均只渲染主恒星；saleia 只渲染 Ferronis 卫星，ferronis 只回望萨莱娅 |

### 渲染层实现要点
- **接管方式**：`RegisterDimensionSpecialEffectsEvent` 按 `dimension_type.effects` 注册 7 个 `Etbw4SkyEffects`；
  钩子内自调 `setupFog.run()`（vanilla 在钩子返回 true 时不再调用），并复用 vanilla 的
  `FogType.POWDER_SNOW/LAVA` + `BLINDNESS/DARKNESS` 早退条件。
- **天穹**：12 纬带 × 32 段的 `POSITION_COLOR` 渐变穹顶（昼顶/昼地平/夜顶/夜地平四色按 `dayFactor` 插值），
  内向缠绕避免背面剔除问题。
- **星空**：均匀球面采样 + `Quaternionf.rotateTo((0,0,-1), dir).rotateZ(roll)` 公告板，
  `POSITION_TEX_COLOR` 加法混合；按 profile 给定数量/种子/色调（蓝白·暖白·橙·暗）。
- **天体轨道**：`CelestialBody.direction()` 用「大圆匀速」模型
  `dir = Q·cos θ + W·sin θ`（Q=顶点方向、W=轨道切向，Q⊥W 且均单位长，故无 n(n·P) 项），
  `θ = (frac(dayTime/period + phase) − 0.25)·360°` → 昼 6000 刻过中天、0/18000 刻在东/西地平。
  已数值验证 az=180/el=70 时日出正东、日落正西、子夜天底。
- **天体绘制**：`mulPose(frustumMatrix) → YP(az+180°) → XP(el) → translate(0,0,−r)` 公告板，
  `half = r·tan(angularSize/2)`，地平 3° 渐显、−1° 剔除。
- **天空半径**：远裁剪面 = renderDistance×4 格，原版半径 512 的天盘在 <8 区块时本就被裁掉；
  故按帧取 `clamp(far×0.45, 24, 400)`，穹顶与星空按基础半径建模后整体缩放。
- **性能**：每帧仅重建穹顶（384 顶点）与星空公告板（≤2400 点），全部走 `Tesselator`/`BufferUploader`，
  无持久 VBO 分配。

### 数据包 / 资源
- 7 个 `dimension_type` 全部改为 `"effects": "etbw4:<同名>"`（此前 6 个指向 `minecraft:overworld`）。
- 新增 `data/etbw4/worldgen/noise_settings/ferronis.json`（原版 overworld 模板改 surface_rule）。
- 新增天空贴图 6 张：`star_dot`（星点）、`star_red_dwarf`、`star_yellow`、`star_white`、
  `moon_ferronis`（萨莱娅看费罗尼斯）、`planet_saleia`（费罗尼斯看萨莱娅，含冰晶星环与昼夜晨昏线）。
- 新增星球贴图 `proxima_b` / `ferronis` 各 2 张（planet 64×64 + planet_bar 64×16）。

### 翻译
- 11 语全部 107 键、21 个 `planet.*` 键：`frost_star.*` → `proxima_b.*`（原位替换保序），
  saleia 之后追加 `ferronis.*`；**泰语原本缺失整个星球词条块，此次整块回填**。
- 校验：7 个旧构建语言文件的非星球键逐字节一致（值与键序均未变）。

### 顺手修复的 bug
- `planets/proxima_b.json` 的 `"level"` 仍指向已删除的 `etbw4:frost_star` →
  跃迁目标维度会加载失败，已改为 `etbw4:proxima_b`。
- 删除废弃的 `SaleiaDimensionEffects`（被 `Etbw4SkyEffects` 取代）。

### 校验
- 引用闭环：7 dimension → dimension_type → effects → 代码 profile（7/7）、
  7 planet → level → dimension（7/7）、planet/bar 贴图（14/14）、天空贴图（6/6）。
- `gradle build` 通过（仅存量 deprecation 警告）；jar 内无 frost_star 残留、无 `SaleiaDimensionEffects.class`。
- 交付：`/workspace/etbw4_core-14010-sky-overhaul.jar`（351 KB）。

---

---
## §26 demo11（build 14011）· 奥森利斯正名 + 恒星观感比例 + 寒涡星视野 · 2026-10-22

### 更名：费罗尼斯 Ferronis → 奥森利斯 Orsonlis
- 8 个资源文件链路重命名：`dimension` / `dimension_type` / `biome` / `noise_settings` /
  `planets` 5 个 json + `planet` / `planet_bar` / `moon` 3 张贴图，内部引用同步替换。
- `PlanetEnvs.FERRONIS` → `ORSONLIS("orsonlis", TempType.FREEZE, WeatherKind.NONE, 0f, 0)`。
- 11 语翻译：`planet.etbw4_core.ferronis.*` 三键原位更名为 `orsonlis.*`；
  中文（zh_cn/zh_tw/lzh）用「奥森利斯/奧森利斯」，**其余 8 语统一直译为 "Orsonlis"**。
- 校验：与旧 jar 逐键 diff 确认仅上述三键 + cryora.desc 变动，其余键零改动；jar 内 ferronis 残留 = 0。

### 恒星视直径：按「相对地球看太阳」的观感比例反算（关键修正）
- 用户给定比例：寒涡星 ×0.90 / 灼焰星 ×1.238 / 蜜渊星 ×1.00 / 毒蚀星 ×1.181 / 萨莱娅 ×1.04。
- **发现**：渲染层把整张贴图映射到四边形，而自制星体贴图圆盘仅填充四边形的
  40%~61%（PIL 实测 alpha≥128 半径/半宽：star_yellow 0.438、star_orange/gas 0.453、
  star_red_dwarf 0.609）；原版 sun.png 则填满整个四边形（k=1.000）。
  直接按 17.0°×比例 填名义值会导致**观感偏小 2 倍以上**。
- **修正**：新增 `apparentSize(texture, ratio) = 2·atan(tan(17°·ratio/2)/k)`，
  解出名义视直径使**观感**精确等于比例值：
  寒涡星 33.0°→观感 15.3°、灼焰星 45.9°→21.0°、毒蚀星 44.0°→20.1°、
  蜜渊星 37.7°→17.0°、萨莱娅 37.9°→17.7°。
- 奥森利斯未给定比例，按同星系统一为 ×1.04（与萨莱娅同看 Luminae，39.1°→观感 17.7°）；
  比邻星 b  trio（红矮星 27°→观感 16.6°，南门二 A/B 4.2°/3.4°→1.8°/1.5°）维持原设计。
- 附带修正两处过期注释（R=70,300→83,000 km；距质心 635,004→710,040 km）。

### 寒涡星大气与视野（18 atm）
- 恒星贴图换为用户图2 类气态纹理 `star_gas`（保留地表，非纯气态维度）；
  alpha **0.74** = 26% 星光被 18 倍大气压挡住（`Etbw4SkyRenderer` 原有 alpha/tint 通道直接生效）。
- **新增 `Etbw4FovHandler`**（GAME 总线客户端事件，监听 `ViewportEvent.ComputeFov`）：
  寒涡星恒定 ×0.88（视野强制缩小 12%）；冰雹（维度原生雨）期间按
  `scale = 0.88 − 0.20·rainLevel(partialTick)` **加法叠加**再缩 20%，满雹合计 ×0.68，
  天气起止经 `getRainLevel` 平滑过渡。**按用户要求暂不做装备免疫机制**。
  （参考 shadow_fog 1.3.1 反编译确认其用雾色+暗角模拟视野收缩，此处按数值要求实现真 FOV 缩放。）

### 奥森利斯公转 ×1.34
- `ORSONLIS_PERIOD_TICKS = 24000×1.34 = 32160`：萨莱娅看卫星、奥森利斯看萨莱娅
  均按比一昼夜慢 34% 的节奏升落；11 语 desc 同步由「3.41 天」改为「昼夜循环的 1.34 倍」。

### 数据包 / 资源
- 新增太阳贴图 `star_orange.png`（用户图1 橙黄同心放射，128×128）与
  `star_gas.png`（用户图2 灰绿云雾带状，128×128）；有效圆盘对齐既有规格（27 texel/64）。
- 版本升级：`build.gradle` version 14011 / archivesName etbw4_demo11；
  `neoforge.mods.toml` displayName demo11。

### 校验
- 引用闭环：7 dimension ↔ dimension_type.effects ↔ sky profile（7/7）；
  7 planet → level → dimension_type（7/7）。
- 11 语 JSON 全部合法；与 14010 jar 逐键 diff 仅预期键变动。
- `gradle build` 通过（仅存量 `EventBusSubscriber.bus()` 弃用警告，与既有 4 处一致）。
- 交付：`/workspace/etbw4_core-14011.jar`（361 KB）+ `/workspace/etbw4_sky_preview_demo11.png`
  （预览脚本 `tools/sky_preview.py` 已重写为与 Java 同一套数学，直接粘贴游戏贴图并标注观感视直径）。

---
## §27 demo11 续（build 14011）· 三级层级星图 + 母行星设定 + 版本号机制 + 数据包目录修复 · 2026-10-22

### 数据包修复：biome JSON 目录迁移（用户报障「数据包还是出错了」的直接根因）
- **现象**：`@latest.log` 显示打开世界选择界面即崩溃——
  `Registry loading errors: Errors in registry minecraft:dimension`，7 个维度全部解析失败，
  根因均为 `Failed to get element ResourceKey[minecraft:worldgen/biome / etbw4:<id>_biome]`，
  最终 `Failed to load registries due to above errors`。
- **根因**：1.21.1 `RegistryDataLoader` 按 `Registries.elementsDirPath(registryKey)` 推导目录——
  生物群系列表键为 `minecraft:worldgen/biome`，故 biome JSON 必须位于
  `data/<ns>/worldgen/biome/`。本工程自 demo10 起一直误放在 `data/etbw4/biome/`，
  导致维度 JSON 的 `fixed` biome_source 引用解析失败、世界加载直接崩溃。
- **修复**：`data/etbw4/biome/*.json`（7 个）→ **`data/etbw4/worldgen/biome/`**，
  与原版 `data/minecraft/worldgen/biome/plains.json` 的目录结构与字段完全对齐
  （8 字段、11 层 features、spawners 键一致，javap 实测 `Registries.BIOME` 键佐证）。
- **验证**（三重证据链）：① 字节码目录映射推导（`elementsDirPath` 行为）；② 与原版 biome
  逐字段对比一致；③ 新 jar 内容校验——7 个 biome 全部位于 `worldgen/biome/`，
  旧目录残留 0，维度 JSON 引用 `etbw4:*_biome` 现可解析。
- **备注**：无头端到端验证（自建 `DatapackLoadTest` harness 调 `RegistryDataLoader.load`）
  因普通 JVM 缺 FML 启动环境失败（`Bootstrap.bootStrap()` → `FeatureFlagLoader` NPE，
  `LoadingModList.get()` 为 null），完整启动 modlauncher 成本过高且对本修复无额外判别力，故放弃。

### 数据模型层级化：PlanetData → 行星 / 卫星 / 气态巨行星
- `PlanetData` record 新增字段：`CelestialKind kind`（PLANET / GAS_GIANT / MOON）、
  `parent`（可空 ResourceLocation）、`visitable`、`planetTexture`（缺省回落
  `textures/planet/<id>.png`）；`parse()` 容错解析 kind 字符串。
- `PlanetRegistry` 新增三级查询：`systems()`（按 `system` 字段聚合、系内按距地球排序）、
  `planetsOfSystem(String)`、`moonsOf(ResourceLocation)`、`hasMoons(...)`、
  `companionOf(PlanetData)`（卫星→母行星；行星→首颗卫星，用于详情区伴随天体展示）。
- 8 个星球 json 全量补齐 `kind` / `visitable`。

### 寒涡星背景设定落地：母行星「霜主星 Glacia」
- 新增 `data/etbw4/planets/glacia.json`：**气态巨行星**，`kind: "gas_giant"`、
  **`visitable: false`**（不可前往）、temperature −180、gravity 24.5、distanceFromEarth 500，
  含 textures 与 description（11 语文案同步）。
- `cryora.json`：`kind: "moon"`、`parent: "etbw4:glacia"`——寒涡星设定改为
  **围绕气态巨行星霜主星公转的冰霜卫星**；`orsonlis.json`：`kind: "moon"`、
  `parent: "etbw4:saleia"`（奥森利斯为萨莱娅卫星，与 §26 公转设定一致）。
- 新贴图 `planet/glacia.png` + `planet_bar/glacia.png`（64×64 / 64×16，
  冰蓝条纹气态行星 + 风暴椭圆，风格对齐既有贴图；`tools/gen_glacia_textures.py` 生成）。
- `Etbw4SkyProfile` 注释更新：寒涡星天空中的大天体即**母行星霜主星**；
  预览脚本 `tools/sky_preview.py` 标签改为「母行星·霜主星（气态巨行星）α=0.74」。

### 终端三级星图（`ShipTerminalScreen` 完全重写，约 570 行）
- **导航模型**：恒星系（按 `system` 聚合的虚拟层）> 行星 > 卫星，对应
  `Page { MAIN, STARMAP, ECO_CODEX, COMM }` + `Layer { SYSTEMS, PLANETS, MOONS }`
  状态机；面包屑「恒星系 > 行星 > 卫星」。
- **交互**：单击选中、行内 **300ms 双击检测**（`Util.getMillis()`）进层；
  非首层左上 `<` 逐级返回（MOONS→PLANETS→SYSTEMS→MAIN）；**跃迁封锁**——
  母行星等 `visitable=false` 天体，跃迁按钮切换为「跃迁封锁」禁用态，
  点击发送 action-bar 提示并拦截。
- **详情区**：主贴图 40×40 + 伴随天体 22×22 + 类型/温度/重力/大气/距离/可前往状态；
  列表带 `>` 子层标记与天体计数；能量条保留。
- 生态图鉴 / 星际交流为占位页（eco_wip / comm_wip）。

### 版本号机制：mods.toml 绑定 + `etbw4_version.txt` 覆盖
- **版本名数据源**：`META-INF/neoforge.mods.toml` 的 `[modproperties.etbw4_core]` 节
  `etbw4_versionName="etbw4_demo11.1"`（用户指定，**唯一数据源**）。
  `Etbw4CoreMod` 构造时经 `ModContainer#getModInfo().getModProperties()` 读取并
  `Etbw4Version.bind()` 绑定——**版本名不从 Java 常量硬编码，改 mods.toml 即生效**。
- 兼容性依据（实测验证）：FML `ModInfo` 以 `getConfigElement("modproperties", modId)`
  （night-config 小写路径导航）读取该节；注意 mods.toml 的 `version` 字段有
  `^\d+.*` 校验（必须以数字开头），`etbw4_demo11.1` 不能直接写进 `version`，
  故走 `[modproperties.<modid>]` 自定义属性通道（NeoForge 官方文档语法）。
- **整合包覆盖**：`<gamedir>/etbw4_version.txt`（`FMLLoader.getGamePath()`）存在时
  以文件内容为准；缺失则写入绑定值并自动生成该文件；旧构建自动写入的过期值
  `1.1.11` 视为待迁移，自动改写为新版本名。
- 终端左下角展示 `etbw4_demo11.1`。

### 11 语 UI 文案
- 各语言 +26 键（共 **133 键**）：subtitle、layer_system/planet/moon、back `<`、close `X`、
  warp_locked、not_visitable/visitable、kind_planet/moon/gas_giant、oxygen/no_oxygen、
  origin、no_moons、select_hint、eco_wip/comm_wip、body_count、temperature_value、
  distance_value、`gui.etbw4_core.system.milky_way`、glacia 三键；
  `cryora.desc` 11 语同步改为「母行星/mother planet 淡化」表述（`tools/update_lang_demo11_starmap.py`）。

### 校验
- `gradle build` 通过（仅存量 4 处 `EventBusSubscriber.bus()` 弃用警告）。
- jar 内容核验：7 biome 位于 `worldgen/biome/` 且旧目录残留 0；`BUILD=14011`；
  glacia 贴图/JSON 在位；`Etbw4Version`/`PlanetData$CelestialKind`/`ShipTerminalScreen` 新类在位；
  mods.toml version=14011；11 语各 133 键，界面引用键齐全。
- 天空预览图重生成：`sky_preview.png`（含「母行星·霜主星」标签）。
- 交付：`/workspace/etbw4_demo11-14011.jar`（386 KB，**替换会崩溃的旧
  `etbw4_core-14011.jar`**）+ 更新预览图 + 开发文档 V5.5。

---
## §28 demo11 续（build 14012）· 机械门绑定与完整性效验实装 · 2026-10-23

用户报障：「手持右键门框架没效果，绑定不了机械门」。定位：§4.1 的绑定交互自 demo10
起即为占位（`MechanicalDoorConstructorItem`/`MechanicalDoorFrameBlock` 空壳，lang 键
预埋但无实现），右击自然无任何效果。本期实装完整绑定链路。

### 实现：MechanicalDoorBinder（新增，`core.ship`）
- **交互**：`MechanicalDoorConstructorItem.useOn` 右击任一门框 → 服务端执行
  `tryBind(player, level, clicked)`；客户端仅预测挥臂。**不依赖 Create: Aeronautics
  装配状态**——未组装的平面门框同样效验并绑定（沿用 `ShipStructureScanner` 的
  「不碰 contraption API」架构决策，与世界内方块布局为准）。
- **连通收集**：BFS 面相邻（6 方向）收集同一连通分量的全部框架，上限 4096。
- **完整性效验**（§4.1，四条全过才绑定）：
  1. 单层：恰有一个轴厚度为 1（否则 `door.not_flat`）；
  2. 尺寸：门面两轴 2×2 ~ 16×16（`door.too_small` / `door.too_large`）；
  3. 闭合矩形：门面包围盒四周必须是框架（缺口 → `door.incomplete`）；
  4. 内部留空：包围盒内部不得再放框架（填充 → `door.incomplete`）。
- **绑定**：连通分量全部写入新方块状态 `bound`（`BooleanProperty`），贴图切换为
  青色能量纹（新贴图 `mechanical_door_frame_bound.png` + blockstates 双 variant），
  提示 `door.bound`。
- **解绑联动**：`MechanicalDoorFrameBlock.onRemove` 检测到已绑定框架被挖掉/替换时，
  `unbindConnected` 解除其余相连已绑定框架并通知 16 格内玩家（`door.unbound`），
  保证绑定状态始终与实物一致。

### 校验
- `gradle build` 通过（仅存量弃用警告）；jar 内 `MechanicalDoorBinder`、
  更新后两容器类、blockstates 双 variant、bound 模型/贴图齐全。
- 绑定算法几何逻辑 12 项边界测试全过（3×3/4×4 环、2×2 下限、1×5 过小、
  缺角/实心填充/悬浮内部框 → incomplete、5×5 双层 → not_flat、17×3 超限、
  XY 竖直门、L 形非矩形、单框）。
- 11 语各 +3 键（136 键）：`door.incomplete` / `door.not_flat` / `door.unbound`。
- 交付：`/workspace/etbw4_demo11-14012.jar`（392 KB）。

---
## §29 demo11 续（build 14013）· 跨维度跃迁序列 + 智能着陆 + 本地化全量补齐 · 2026-10-23

### 一、跃迁机制升级（§5.1 / §5.2）
瞬时传送改为**世界内星门序列**（`core.ship.WarpSequence`，服务端状态机，
`ServerEvents` 挂 `ServerTickEvent.Post` 驱动）：
1. **起飞**（50t）：橙色船体 `Display.BlockDisplay`（5×2×7 缩放 + 发光轮廓，
   teleport_duration=2 插值平滑）从飞船结构顶部升空；**摄像机固定机位**
   （船尾后上方 camPos），服务端逐 tick `teleportTo` 锁定机组位置并朝向飞船
   （跟踪镜头），速度清零防漂移；
2. **星门展开**（30t）：船首方向 24 格悬浮星门，环形门粒子（PORTAL+END_ROD，
   24 点）渐次展开，机组收 actionbar 提示；
3. **穿越星门**（30t）：smoothstep 加速穿越，穿门后船体 discard、星门收起
   （REVERSE_PORTAL 散逸）；
4. **渐隐 + 传送**（20t）：S2C `WarpPhasePayload`（新 payload，0=黑边 1=渐隐
   2=渐显 3=结束）令客户端进入黑边 letterbox + 渐隐；随后**服务端跨维度传送**
   ——走原版加载画面（无白屏）；
5. **到达**（50t）：飞船从星门降下停靠平台，环形粒子，渐显后黑边移除镜头交还。

**智能着陆**（新 `LandingSites` + `LandingPlatform`）：
- 螺旋搜索出发点 100 格内（步距 4，~2000 列高度图查询）「非流体固态地面 + 2 格
  净空」；找到 → 着陆该处（保持相对位置语义，不再绝对固定同 x/z）；
- 找不到 → 回退**相对坐标 (0,0)**（出发点同 x/z）；
- 两种情况都铺设 **20×20 铁块停机平台**（恰 400 列 [-10,9]）：平台上方 6 格只清
  空气/流体（不动地形），悬空处自动向下打桩（≤12 格），铁块延伸门外一圈供玩家
  落脚；飞船停靠平台中央，玩家落位平台边缘 2 格净空处面朝飞船。
- 机组：结构包围盒 ±4 格内同维度玩家一并携带；能量校验/扣费沿用 `EnergyRules`
  （出发前一次性扣）。
- 客户端 `JumpCinematic` 重写为阶段驱动（letterbox/渐隐/渐显），保留 `isActive()`
  供进度 toast 隐藏；新增 `PlayerArrival`/`platform_fallback`/`platform_built` 等提示。
- 技术：1.21.1 Display setter 均私有，样式经 **NBT 通道**写入（`Entity.load` +
  `Display.TAG_TRANSFORMATION`(matrix 16 floats 行主序) / `BlockDisplay.TAG_BLOCK_STATE`
  / `TAG_POS_ROT_INTERPOLATION_DURATION`），发光用 `Entity.setGlowingTag`。
- 验证：gradle build 通过；jar 内 4 新类齐全；螺旋搜索/平台几何 Python 复刻
  边界测试全过（就近命中、海洋回退 (0,0)、5×5 岛屿必命中、采样最坏偏差 2 格、
  平台恰 400 列、玩家落位在平台内）。
- 待后续：Aeronautics 真实 contraption 跨维度搬运（当前为可视化演出 + 玩家传送 +
  停靠船体展示）。

### 二、本地化全量补齐（用户报障：物品/道具很多本地化没生效）
根因一：**注册名与语言键不匹配**（demo10 时代改名未同步 lang）——
`energy_storage`/`charge_pad`/`starlight_charger`/`mechanical_door_constructor`
四个注册名在 lang 里写的是旧名（storage_bay/charging_unit/
starlight_charging_station/mechanical_door_builder），导致方块/物品显示原始键名；
根因二：代码引用的 10 个 msg/tooltip 键从未写入 lang 文件。
修复：审计脚本（源码 translatable 全提取 + 17 注册标准键复核）→ 11 语各补
23 键（136→159），含 `itemGroup.etbw4_core.main`（创造模式标签）、电池 tooltip、
跃迁序列全部提示；修正 nl/ms 笔误；AUDIT PASS（代码引用键 100% 覆盖）。

---
## §30 demo11 续（build 14014）· 天空渲染改用 SkyAesthetics 数据驱动方案 · 2026-10-25
用户上传 stellaris-1.21-neoforge-1.4.25.jar 并指出 `/assets/stellaris/sky_aesthetics/`
有天空渲染数据，要求「直接沿用这个模组的方案」。

### 调研结论（关键）
- stellaris 的天空并非自研：它依赖独立库 **SkyAesthetics（fr.tathan，modid `sky_aesthetics`
  v2.0.13-beta）**，stellaris 把该库 jar 放进自身 `META-INF/jars/`（库内再嵌套 exoconfig），
  并在 mods.toml 声明 `[[dependencies.stellaris]] modId="sky_aesthetics"`。
- SkyAesthetics 机制（反编译确认）：
  - `SkiesRegistry extends SimpleJsonResourceReloadListener`，目录名 `sky_aesthetics`，
    扫描 `assets/*/sky_aesthetics/*.json`，用 `SkyProperties.CODEC`（Mojang codec）解析；
  - 按 JSON 的 `world`（维度键 `ResourceKey<Level>`）动态绑定，Mixin 在
    `LevelRenderer.renderSky` 头部（priority 900，cancellable）按 `level.dimension()` 匹配
    并接管渲染，无需改维度类型或注册表；
  - 完整 schema：`world / id / cloud_settings / fog_settings / weather / sun / moon /
    stars / sky_color / sky_objects / condition / sky_box / light_settings`。
- **etbw4 已 `dependencies` Stellaris([1.4,))**，故 SkyAesthetics 运行时必然已加载。
  接入 = 纯数据：在 etbw4 命名空间下放 `sky_aesthetics/*.json` 即可，无需改 mods.toml /
  构建 / 代码（旧 Etbw4SkyEffects 留作 dimension_type "effects" 注册与兜底）。

### 实装
- 新增 `assets/etbw4_core/sky_aesthetics/` 七份 JSON（cryora / kausia / brotia / melabyss /
  saleia / proxima_b / orsonlis；glacia 为气态巨行星母星、无独立维度，不建）：
  - `world` 取各星球维度键（`etbw4:<planet>`），`id` 取 `etbw4_core:<planet>_sky` 唯一标识；
  - 天体视直径沿用 Etbw4SkyProfile 的 apparentSize 口径（含 discFill 填充率反算）转成
    SkyAesthetics 公告板 quad 边长（height=100，size=2·100·tan(θ/2)）：霜主星 59.3、
    灼焰星 84.8、毒蚀星 80.8、蜜渊星 68.2、萨莱娅橙阳 68.7、比邻星红矮星 48.0、奥森利斯
    回望萨莱娅 4.5、比邻星南门二三 7.3/5.9、萨莱娅回望奥森利斯 20.1；
  - 太阳走 `sun` 字段（随昼夜），母行星 / 卫星 / 远距伴星走 `sky_objects` 的 STATIC 定位
    （rotation=[仰角,方位角,0]），雾色取自各星球大气基调，星空数量 / 色调沿用 Etbw4SkyProfile；
  - 天穹色 `sky_color` 取各星球昼天顶色（flat tinted dome），云关闭、weather=false。
- 天空贴图复用既有 `assets/etbw4_core/textures/sky/*`（star_yellow/star_orange/star_gas/
  star_red_dwarf/moon_orsonlis/planet_saleia），**不复制 Stellaris 贴图**（规避版权）。
- build 14013→14014；`gradle build` 通过；jar 内 7 份 JSON 齐全，Python 复刻 codec 字段校验全过
  （必填 world/id/weather/sky_objects + 各可选字段名与类型对齐）。
- 开发文档 V5.5：§7.0 新增 §7.0.1 数据驱动层说明、§7.5 补数据清单、实装清单与修订说明 item 6
  同步；head 版本行仍为 demo11.1。
- 注意：flat 天穹色为初版稳妥方案（无昼夜渐变），后续可加 `sky_box` 星云全景或调 `sky_color`
  做昼夜过渡；此属美术微调，不影响功能。

---
## §31 demo15（build 14015）· 版本号定义规范 + 版本推进至 demo15 · 2026-10-25

用户指令：确立「版本名 demoN ↔ 版本号 140+主序号」规范（demo12.1 这类小型测试版本
仍排序 14012，小数位忽略），当前版本推进为 demo15。

### 一、规范落地（开发文档新增「开发版本号定义规范」节）
- 版本名（展示名）：`demo<主序号>[.<小版本号>]`，唯一数据源仍为 mods.toml 的
  `[modproperties.etbw4_core].etbw4_versionName`；终端左下角 + 启动日志展示。
- 版本号（build）：`140 + demo 主序号`（四位字符串），与版本名一一对应；
  小型测试版本不占新序号（demo12.1 → 14012，小数位仅展示区分）。
- build 落点：`build.gradle` version（决定 jar 名 `<archives>-<version>.jar`）、
  `Etbw4Core.BUILD`、`Etbw4CoreMod` 启动日志。

### 二、版本推进 demo11.1 → demo15
- mods.toml：`etbw4_versionName="demo15"`、displayName (demo15)（注释同步规范说明）；
- `Etbw4Core.BUILD` 14014 → 14015；`build.gradle` version '14015'、
  archivesName etbw4_demo11 → etbw4_demo15（jar `etbw4_demo15-14015.jar`，
  releaseJar 回退名 etbw4_demo15.jar）；
- README 头 / Etbw4CoreMod javadoc / Etbw4Version javadoc 同步。

### 三、旧版本名残留自动迁移（Etbw4Version）
- `etbw4_version.txt` 内容命中过期残留值（`etbw4_demo11.1` / `1.1.11`）时视为待迁移：
  改用 mods.toml 绑定值并重写文件——老用户升级 14015 后不会残留旧版本名；
  整合包方自定义值仍受尊重（优先级语义不变）。
- 逻辑 7 项边界测试全过（无文件 / 空文件 / 两种残留值 → 迁移为 demo15；
  自定义值 / 当前值 / 带首尾空白 → 原样采用）。

### 四、校验与交付
- `gradle build` 通过；jar 内 mods.toml `version="14015"`、
  `etbw4_versionName="demo15"`，Etbw4Version 常量池含 demo15 + 两个迁移标记。
- 交付：`/workspace/etbw4_demo15-14015.jar`（416 KB，替换 14014 即可，
  版本名 demo15，旧 14014 jar 已从交付目录移除）。
- 开发文档 V5.5：head 版本行 / 整理日期、整合包版本号机制段、当前版本与工程规模行、
  实装清单、新增「开发版本号定义规范」节、修订说明 item 7（并修复尾部重号 6/7→8/9/10）、
  归档状态均已同步。

---

---
## §32 demo16（build 14016）· 进度弹窗全息面板化 · 2026-10-26

### 一、需求（用户三次修正定稿）
1. 全息面板式 UI 风格及动画，屏幕正上方显示，跃迁 CG 期间必须隐藏；
2. 80% 透明度；
3. 精致风格 + 扫描线 + 关闭时全息面板信号中断抖动 + Steam 成就框式倒计时进度条
   （倒走 = 面板剩余显示时长，倒完收缩）+ UI 配置可关闭自定义面板（关闭后恢复原版模式）。

### 二、架构改版：零 Mixin（调研结论）
- ModDevGradle 2.0.92 主链路不跑 Mixin AP、不生成 refmap（插件 jar 实测，仅
  legacyforge/dsl/MixinExtension 涉及 mixin）；neoforge userdev jar 无 mixin AP 条目；
  `SystemToast.SystemToastId` 仅预定义常量无公开构造器；`AdvancementToast.advancement`
  字段 private（需 @Accessor）→ **放弃「Mixin 拦截原版 toast」方案**。
- 改为：模组自有进度事件（S2C payload）+ 配置分流（true=全息面板 / false=自实现
  vanilla 风格 Toast 走原版 ToastComponent）。

### 三、实装内容
- 新建 `network/ProgressToastPayload.java`（record：titleKey + arg，arg 空串=无参）；
  `Etbw4Network` 注册 `etbw4:progress_toast` 与客户端 handler（enqueueWork →
  ProgressToastManager.show，惰性类加载模式不变）。
- `config/Etbw4Config.java`：新增 TOAST_GLITCH_TICKS（默认 8，范围 2..30）；
  既有 TOAST_STAY_TICKS（100）/ TOAST_ANIM_TICKS（10）。
- `progress/ProgressToastManager.java` 完全重写（全息面板）：
  - 几何：240×46 切角八边形（CUT=10），屏幕正上方居中（TOP=12），80% alpha 色系
    （0xCC 前缀 ARGB 乘算）；
  - 构成：顶亮条 + 内外双描边 + 四角 L 括号（drawBracket 按 sx/sy 修正臂方向）+
    中央菱形/两侧刻度 + 扫描线（三线渐隐拖尾，相位按 partialTick 累加，约 3 秒一轮）；
  - 时序状态机：入场滑入（ease-out cubic）→ 停留 → 信号中断（flicker 三档亮度 +
    jitter ±1 + 撕裂线）→ 收缩（ease-in cubic，自中线收拢）；
  - 倒计时进度条：52 段 ×4px，remaining=ceil(52*remain)，剩余段靠右从右向左倒走；
  - CG 隐藏：JumpCinematic.isActive() 直接 return；
  - 原版模式：内部类 VanillaProgressToast 实现 Toast（200×32、0xF0500000 底 /
    0xF5005000 边 + 唯一 token 防去重 + 5000ms）。
- 触发源接线（修复 show() 自 demo10 起无调用方的存量缺口）：
  `MechanicalDoorBinder`（door.bound 绑定成功）、`WarpSequence`（warp.arrived 抵达，
  随船成员广播）→ PacketDistributor.sendToPlayer。

### 四、编译排障
- `RenderGuiEvent#getPartialTick()` 在 1.21.1 返回 `DeltaTracker`（非 float）→ 改
  `event.getPartialTick().getGameTimeDeltaPartialTick(false)`（javap 实测 API）；
- 收缩分支 `y = TOP + (H - visH) / 2` float→long 精度丢失 → `Math.round(...)`；
- drawBracket sx/sy 分支曾写成相同代码（右侧/底部括号臂方向错误）→ 修正为按方向延伸，
  右侧角点由 x+W-16 改为 x+W-5。

### 五、版本推进（配对 demo16 ↔ 14016）
- mods.toml `etbw4_versionName="demo16"` / displayName (demo16)、`Etbw4Core.BUILD=14016`、
  build.gradle version 14016 / archivesName etbw4_demo16 / releaseJar 回退名
  etbw4_demo16.jar、README 头 / Etbw4CoreMod javadoc 同步；
- `Etbw4Version.FALLBACK_VERSION="demo16"`，LEGACY_FALLBACK_VERSION 单值改 Set
  （新增 demo15）——升级用户 etbw4_version.txt 旧名自动改写。

### 六、校验与交付
- `gradle build --offline` 通过（0 error，仅既有 EventBusSubscriber deprecation 警告）；
- jar 三重验证：ProgressToastManager/$VanillaProgressToast/ProgressToastPayload 新类在位；
  mods.toml version=14016 / versionName=demo16；Etbw4Version 常量池含 demo16 +
  两个迁移标记（etbw4_demo11.1 / demo15 / 1.1.11）；Etbw4Config 含 TOAST_GLITCH_TICKS；
  MechanicalDoorBinder / WarpSequence / Etbw4Network 引用链完整。
- 交付：`/workspace/etbw4_demo16-14016.jar`（422,535 B，md5
  eb9948238e622ca2b7c8c394b0c8f343；旧 14015 jar 已移除）。
- 三份文档同步（维护约定）：开发文档升版 V5.6（§8 进度弹窗重写 + 修订说明 item 8 +
  实装清单/工程规模 53 文件/归档状态）；《探光4更新总结.md》总览行 + demo16 明细；
  本 PROGRESS §32。

---

---
## §33 demo17（build 14017）· 格栅门效验 + 天气节奏 + 天空修复 + 冰晶自发光 · 2026-10-27

### 一、用户报障清单
1. 门框"填满还说不完整"（此前搭建田/井字格栅门被拒）；
2. 绑定成物理单位后构造器右击无效；
3. 天空异常（白色天空 + 巨大绿色天体铺满天穹）；
4. 冰雹雨近乎连续不断；
5. 冰晶需要 6 级蓝色光照（独立冷蓝着色）。

### 二、逐项定位与修复
1. **门框效验升级（MechanicalDoorBinder）**：
   - 根因：旧规则要求内部完全留空——格栅门的中部横梁命中"内部未留空"被拒；
     完全填实（无开口）也会因边界/内部检查给出误导提示。
   - 修复：外框四周封闭保留；内部允许框架横梁——对非框架格做连通域划分，
     每个空洞必须为矩形（count == bbox 面积），且至少一个空洞。
     新增 checkOpenings + axisOf/axisValue 辅助；新增 `msg.etbw4_core.door.no_opening`
     （11 语全量），`door.incomplete` 措辞改为"外框四周存在缺口"。
   - 6 种门型模拟测试全过：回形 / 田字 / 九宫 → 绑定成功；实心墙 → 无开口；
     L 形空洞 → 拒绝；真外框缺口 → incomplete。
2. **装配后绑定（已知限制，本版不改代码）**：Aeronautics contraption 装配后门框
   方块已进入物理单位内部坐标，世界侧 BFS 摸不到——文档明确"装配前绑定"，
   contraption 内交互留待后续接 API。
3. **天空渲染（反编译 SkyAesthetics 2.0.13 定位）**：
   - SkyColorSettings.setSkyColor 把 `sky_color` 四分量直喂 RenderSystem.setShaderColor
     （0~1 区间）——我们按 0~255 填 [64,86,120] 被钳成 (1,1,1,1) → 天空全白；
   - SkyObject 顶点为 (±size*f5, height*f5-1, ±size*f5)——size 是**半宽**，
     原按全宽反算 → 天体视直径全部翻倍（霜主星 61°→33°）；
   - fog_color 为 Vector3i 按 /255 使用，0~255 填法正确无需改；
   - 修复：7 份 sky_aesthetics/*.json 的 sky_color 归一化 + size 减半。
4. **天气保底晴期（PlanetEnvHandler）**：雨停时写入 CLEAR_UNTIL = time+12,000 刻；
   保底期内压住转雨判定（setClearWeatherTime 兜住原版随机天气），到期后按星球概率
   正常判定——冰雹雨循环变为 ~23 分钟雨 + ≥10 分钟晴。
5. **冰晶**：lightLevel 5→6；模型 ice_crystal.json 改为 elements + 全面
   `block_light=15`/`sky_light=15`（NeoForge ExtraFaceData，javap 实测支持），
   贴图自发光不受环境光影响 = 独立冷蓝辉光。

### 三、版本推进（配对 demo17 ↔ 14017）
- mods.toml versionName="demo17" / displayName (demo17)；Etbw4Core.BUILD=14017；
  build.gradle version/archivesName/releaseJar 回退名；README / Etbw4CoreMod javadoc；
- Etbw4Version.FALLBACK_VERSION="demo17"，LEGACY_FALLBACK_VERSIONS 增补 demo16
  （Set.of("etbw4_demo11.1","demo15","demo16")）。

### 四、校验与交付
- gradle build --offline 通过（0 error）；
- jar 验证：mods.toml 14017/demo17；cryora.json sky [0.251,0.3373,0.4706,1.0] +
  star_gas size 29.65；ice_crystal 自发光模型在位；Etbw4Version 常量池含
  demo17/demo16/demo15 迁移标记；11 语 no_opening 键在位。
- 交付：`/workspace/etbw4_demo17-14017.jar`（424,711 B，md5 见交付记录）。
- 三份文档同步：开发文档升版 V5.7（§4.1/§6.2/修订说明 item 9/归档状态）；
  《探光4更新总结.md》demo17 行 + 明细；本 PROGRESS §33。

---

---
## §34 demo18.1（build 14018）· 7 星球专属地形 + 天空实装 + 毒蚀星剧毒生态 + 外星防毒面具 · 2026-10-27

### 一、本版范围（承接《探光4开发文档V6.4》，用户追加口径）
1. 每个星球拥有专属地形方块（基底岩）；
2. 寒涡星：不生成地面河流；地下海洋群系（地表约 10 层以下至负 30 层之间全部为水源，
   参考木卫二"岩壳 + 地下海"结构，但地表为岩石而非草地）；母行星霜主星潮汐锁定恒挂空中，
   太阳昼夜更替保持不变；
3. 灼焰星：新增火山岩（挖掘掉落火山碎片 volcanic_fragment）；
4. 毒蚀星：天穹深紫、白昼透出 34% 稀疏星空、夜晚完整星空；微量剧毒植被
   （紫色居多 + 少量毒绿色，部分带毒部分安全）；有普通水源；地面灰色轻微偏绿；
   植被与水源保留被腐化飞龙腐蚀的中毒机制；**未佩戴外星防毒面具饰品时被持续施加
   剧毒 II + 缓慢 II，佩戴则免疫该星球环境常驻负面（强制依赖 Curios API）**；
5. 萨莱娅：白天大气无星（与地球一致）但可见卫星奥森利斯，夜晚正常星空。

### 二、地形实装（7 星球专属 noise_settings）
- 以 orsonlis 噪声设置为模板，为 brotia / cryora / kausia / melabyss / proxima_b / saleia
  生成 `worldgen/noise_settings/<name>.json`：default_block = 本星专属岩石
  （etbw4_core:cryora_rock 等 7 种，ModBlocks 全部注册 + 贴图/模型/loot/11 语）；
  surface_rule：基岩底 + 表层本星岩石（灼焰星表层为 volcanic_rock）；
- 7 份 `dimension/<name>.json` 的 `generator.settings` 由 `minecraft:overworld` 改为
  `etbw4:<name>`——地形生成全面脱离原版地表；
- 寒涡星地下海洋：cryora 噪声 sea_level = -10 + aquifers_enabled = true，配合地表约
  y≈70 的岩壳，形成"表层 10 余格岩石壳 → 其下大范围含水层（地下海洋）"结构；
- 寒涡星无地表河流：自定义 noise_settings 不含 river 噪声通道、群系无 carvers——
  结构性排除河流生成。

### 三、天空实装（EtBW4 自研天空代码，非死文件 sky_aesthetics）
- **CelestialBody 潮汐锁定**：新增 `tidallyLocked` 语义——锁定天体忽略时间恒定悬挂于
  顶点方位/高度角；兼容构造保持旧行为；
- **寒涡星**：霜主星（STAR_GAS）标记潮汐锁定 → 恒挂空中；太阳仍按 24000 tick 正常
  昼夜升落，互不干扰；
- **毒蚀星**：Etbw4SkyProfile 增加第 8 参 `dayStarBrightness`（全部 6 星注册点同步）；
  brotia = 0.34（白昼透出 34% 稀疏星空）；渲染器 drawStars 改为
  `starBrightness × (night + dayStar×(1−night))`——夜晚 = 完整星空，白天 = 34% 透感；
  天穹基色改深紫（day 0x2A103C / night 0x12061E），biome effects sky/fog 同步深紫；
- **萨莱娅**：dayStarBrightness = 0 → 白昼无星（与地球一致），Orsonlis 卫星照常可见，
  夜晚 starBrightness 正常完整星空；
- 其余星球 dayStarBrightness = 0，行为与旧版完全一致。

### 四、毒蚀星剧毒生态
- **ToxicPlantBlock**（BushBlock 子类）：构造带 `poisonous`；带毒植株在实体穿行时施加
  与腐化飞龙同源 `MobEffects.POISON` II（80 刻，创造/旁观豁免）；
  codec = RecordCodecBuilder(properties + poisonous)；canSurvive(LevelReader) 恒 true
  （地表稳定留存）；
- **三种植被**：brotia_tendril（紫色藤蔓·安全）/ brotia_spore（紫色孢簇·带毒）/
  brotia_blight（绿色疫蔓·带毒）——紫多绿少、部分带毒，符合设定；
- **BrotiaPlantFeature**（自定义 Feature）：configured/placed feature 驱动，
  in_square + heightmap(MOTION_BLOCKING)，落在实心地表之上，40% 藤蔓 / 35% 孢簇 /
  25% 疫蔓；ModFeatures 注册表（Registries.FEATURE）挂入 mod bus；
- **水源**：毒蚀星有普通水源（default_fluid = water，含水层开启）；巨龙腐蚀机制与
  植株同源（MobEffects.POISON），本版沿用既有 CorruptionDragonEntity 逻辑。

### 五、外星防毒面具（alien_mask）· Curios 强制依赖
- **AlienMaskItem implements ICurioItem**（Curios 9.4.2 API，本地 API jar compileOnly；
  mods.toml curios type="required" 强制依赖保留）——可装备进任意 Curios 饰品槽位；
- **PlanetEnvHandler CORROSIVE 分支重写**：
  - 未佩戴面具 → 每 2 秒结算：`applyOrRemove(POISON, 1)`（剧毒 II）+
    `applyOrRemove(MOVEMENT_SLOWDOWN, 1)`（缓慢 II）+ 护甲耐久腐蚀；
  - 佩戴面具 → 免疫全部环境常驻负面（剧毒/缓慢主动解除）；
  - 地面毒蚀植被的**接触毒为独立机制，不受面具豁免**（环境本身 ≠ 植株触碰）；
- 资源：alien_mask.png（面罩双目镜 + 双滤毒罐贴图）/ item 模型 / 11 语译名 + tooltip /
  创造栏。

### 六、构建修复记录
- ToxicPlantBlock 三处 1.21.1 API 报错：BushBlock.codec() 抽象未实现（补 MapCodec）、
  LivingEntity 无 isCreative（改 Player instanceof 判定）、canSurvive 签名
  Level → LevelReader；
- ModFeatures：ForgeRegistries.FEATURES 不存在于 NeoForge 1.21.1 →
  DeferredRegister.create(Registries.FEATURE, MODID) + DeferredHolder 泛型。

### 七、版本推进（demo18.1 ↔ 14018，小数位忽略不占新序号）
- mods.toml versionName/displayName → demo18.1；Etbw4Core.BUILD = 14018；
  build.gradle version 14018 / archivesName `etbw4_demo18.1` / releaseJar 回退名；
- Etbw4Version.FALLBACK_VERSION = "demo18.1"；LEGACY_FALLBACK_VERSIONS 增补
  demo17 / demo18。

### 八、校验与交付
- gradle build --offline 通过（0 error）；
- jar 验证：mods.toml 14018 / demo18.1；alien_mask 贴图/模型在 jar 内；
  7 份 noise_settings + dimension settings 引用 + brotia_plant feature 在位；
- 交付：`/workspace/etbw4_demo18.1-14018.jar`（472,701 B，md5
  a215b3b495c7a8a9e70382fd24e1928c；旧 demo17 jar 已移除）。
- 三份文档同步：开发文档升版 V6.5（V6.4 全文 + V6.5 实装增补附录）；
  《探光4更新总结.md》总览行 + demo18.1 明细；本 PROGRESS §34。

---

---
## §35 demo18.2（build 14018）· AeroWarptics 跃迁联动（必须依赖）· 2026-10-27

### 一、需求（用户口径）
- 跃迁改由 **Create: AeroWarptics**（CurseForge，1.21.1 NeoForge）驱动，**新增为必须依赖**；
- 按阶段解锁：单位（飞船）内存在该模组的跃迁必须道具（Rift Drive）才解锁后续星球；
- 跃迁功能绑定飞船终端界面，终端不再自己处理跃迁逻辑；
- 电影级跃迁过场 CG 保留，可在模组配置中关闭（默认开启）。

### 二、模组逆向结论（aerowarptics-1.3.0.jar 反编译）
- modid `aerowarptics`；依赖 Create 6.0.10+ / Sable 2.x / simulated / Aeronautics / GeckoLib；
- **Rift Drive 四档**：Mk I / Mk II / Mk III / Singularity（另有 Creative），
  `RiftDriveTier` 携带 minimumRpm / optimalRpm / maximumRange / chargeTicks 等档位参数
  ——正好承载"阶段解锁"；
- **官方跨维度扩展点**：`CrossDimensionWarp.setHandler(Handler)`——AW 注释明确
  "Sable sub-level 绑定单一 ServerLevel、官方无跨维度搬运 API，扩展须自行注册
  handler"；`isSupported() = handler != null && AWConfig.ALLOW_CROSS_DIMENSION_WARP`
  （后者默认 false）；`WarpValidator.validateFix/validateAnchor` 门控同一开关；
- AW 自身飞行时间线不调用 `transfer(...)`——跨维度搬运完全由扩展执行。

### 三、EtBW4 联动实现
1. **依赖**：mods.toml 增 `aerowarptics` required `[1.3,)`（ordering AFTER）；
   build.gradle `compileOnly files('libs/aerowarptics-1.3.0.jar')`（本地完整 jar）。
2. **AeroWarpGate（core/ship）**——跃迁联动门（WarpLogic 在结构扫描后调用）：
   - **必须道具**：结构方块扫描 `aerowarptics:rift_drive_*` → 定位
     `RiftDriveBlockEntity`（类名反射比对）；无驱动器 → 拒绝（`warp.no_drive`）；
   - **阶段解锁**：档位 → 可达阶段上限（Mk I→3 比邻星b / Mk II→6 毒蚀星 /
     Mk III→8 萨莱娅 / Singularity·Creative→∞）；星球阶段按 V6.4 流程顺序
     （proxima_b 3 / cryora 4 / kausia 5 / brotia 6 / melabyss 7 / saleia·orsonlis 8，
     谷神星 1 / 土卫六 2 占位）；不足 → 拒绝（`warp.drive_stage_locked`）；
   - **能量门**：反射 `isRunningFastEnough()`——转速不足拒绝（`warp.drive_not_spinning`，
     需 Create 动力）；**冷却**：`cooldownTicks()` 未归零拒绝（`warp.drive_cooling`）；
   - 创造模式豁免全部 AW 门（与能量豁免口径一致）；反射失败放行（AW 飞行阶段兜底）。
3. **AwCrossDimBridge（core/ship）**——实现 `CrossDimensionWarp.Handler`（官方扩展点）：
   机组 = 飞船中心 24 格内玩家 → `LandingSites` 选址 + `LandingPlatform` 20×20 平台 →
   机组跨维度传送（原版加载画面）→ `WarpSequence.spawnDockedReplica` 停靠船体复现 →
   抵达提示 + 全息进度弹窗；返回 `WarpFailure.NONE` / 异常 `AIRSHIP_LOST`。
   构造期注册（`AeroWarpGate.registerCrossDimBridge()`，依赖 ordering AFTER）。
4. **服务器启动**：`ServerStartingEvent` → `ensureCrossDimEnabled()`——检测
   `AWConfig.ALLOW_CROSS_DIMENSION_WARP` 为 false 时自动置 true 并记录日志
   （星球跃迁依赖官方跨维度扩展点）。
5. **终端不再自建跃迁逻辑**：`WarpLogic.jump` 重构为编排器——能量（保留，船载系统）→
   结构扫描 → `AeroWarpGate.check`（AW 驱动判定）→ `WarpSequence.begin`（演出）；
   可行性判定与执行授权全部经 AW 驱动与官方扩展点。
6. **CG 保留 + 配置开关**：`Etbw4Config.warp_cinematic`（默认 true）——关闭时
   `WarpSequence.begin` 跳过起飞/星门/镜头/黑边全部演出，直接到达（平台+传送+船体）。

### 四、构建修复与资源
- `WarpSequence.applyShipStyle` 静态化（spawnDockedReplica 静态上下文引用）；
- `yawTo` → 公开 `yawBetween`（AwCrossDimBridge 复用）；
- 4 条提示键 × 11 语（no_drive / drive_stage_locked / drive_not_spinning / drive_cooling）。

### 五、版本与交付
- 版本 demo18.2 / 14018（小数位忽略）；迁移集增补 demo18.1；
- 交付 `/workspace/etbw4_demo18.2-14018.jar`（483,883 B，md5
  6ec96086a1f443ceaa430850f1742e9c；旧 demo18.1 jar 已移除）。
- 三份文档同步：开发文档 V6.6（V6.5 全文 + 附录 B）；更新总结 demo18.2 行 + 明细；本 §35。

---

---
## §36 demo19（build 14019）· 阶段解锁按升级模块 + 全息进度弹窗修复 · 2026-10-27

### 一、需求（用户口径）
1. 其余星球按玩家当前进度（**升级模块**）限制：跃迁从比邻星 b 开始打造——比邻星 b 免模块；
   **一阶**跃迁模块 → 太阳系前置（占位）+ 寒涡星、灼焰星；**二阶** → 毒蚀星、蜜渊星；
   **三阶** → 萨莱娅、卫星奥森利斯；
2. **灼焰星必须安装抗热模块**，否则哪怕跃迁条件全部满足也无法前往；
3. 整体作为 demo19（build 14019）——19 版本 = 基于新模组（AeroWarptics）重做的跃迁体系；
4. **全息进度弹窗修复**：仍看到原版进度提示（未改配置），且不再需要 fancy toast 回退。

### 二、阶段解锁重构（AeroWarpGate）
- **模块取代档位成为阶段门**：Rift Drive 仍为必须道具（任意档位 + 转速/冷却门保留），
  但可达星球改由**已安装升级模块**决定——跃迁模块三档（warp_module_mk1/mk2/mk3）
  + 抗热模块（heat_resist_module）；
- **模块安装**：手持模块物品**右击飞船终端**安装（消耗物品），登记于终端 BE
  （`installedModules` NBT 持久化，`hasModule`/`installModule` API）；
  重复安装提示"该模块已安装"；
- **门禁顺序**（`AeroWarpGate.check(level, structure, target, player, terminal)`）：
  必须道具（Rift Drive）→ 阶段模块 → 灼焰星抗热模块 → AW 转速门 → AW 冷却门；
  创造模式全豁免；模块缺失提示附模块名（`warp.module_missing` / `warp.heat_module_missing`）；
- **对照表**：proxima_b 免模块 / cryora+kausia → mk1（kausia 另需 heat_resist_module）/
  brotia+melabyss → mk2 / saleia+orsonlis → mk3；太阳系（谷神星/土卫六）未实装占位 mk1 阶。

### 三、全息进度弹窗修复（ProgressToastManager）
- **根因判定**：payload 链路完整（S2C → show() → HUD 渲染），原版 toast 只可能来自
  `custom_progress_toast=false` 分支——玩家端 COMMON 配置文件为早期版本写入的残留值，
  用户未改过配置却被长期命中原版分支；
- **修复（按用户口径"不需要 fancy toast 了"）**：删除原版 `VanillaProgressToast` 分支
  与 `custom_progress_toast` 配置项——**全息面板为唯一呈现方式**；`show()`/渲染不再读
  该配置；其余三项时序配置读取加 try/catch 防御（未加载/异常回退默认 100/10/8，
  不再可能抛异常中断触发链）。

### 四、新增内容
- 物品 ×3：warp_module_mk1（青）/ mk2（紫）/ mk3（金）——芯片像素贴图 + 模型 +
  译名/tooltip ×11 + 创造栏；终端安装反馈词条 ×11（installed / already）+
  门禁词条 ×11（module_missing / heat_module_missing）。

### 五、版本与交付
- demo19 / **14019**（整数序号，build 同步 +1）；Etbw4Core.BUILD=14019；
  迁移集增补 demo18.2；
- 构建：2 处 1.21.1 API 修正（CompoundTag.getList 需 TAG_STRING 类型位）；
- 交付 `/workspace/etbw4_demo19-14019.jar`（488,862 B，md5
  858d77fb1319f36f53108afeb49f3036；旧 demo18.2 jar 已移除）。
- 三份文档同步：开发文档 V6.7（附录 C）；更新总结 demo19 行 + 明细；本 §36。

---

---
## §37 demo19.1（build 14019）· 太阳系注册 + 星球着色器 + 作弊指令 + 能量重做 · 2026-10-27

> 版本口径（用户指定）：本批全部为 demo19 的小版本（19.x），**不改 14019 版本号**；
> 完整太阳系维度（谷神星/土卫六/冥王星）与 demo20 待后续轮次。

### 一、全息进度弹窗 → Holographic Fancy Toast 配置 + 指令
- 新客户端配置 `holographic_fancy_toast`（默认 true）：true=自研全息面板、
  false=原版 vanilla 风格 toast（右击旧残留 `custom_progress_toast` 键不再生效）；
- `/etbw4 fancy_toast <true|false>`（客户端指令，无需作弊）快速切换并同步写回配置；
- ProgressToastManager 恢复双模式（全息面板 / 原版 toast），配置读取全部防御式。

### 二、星球自定义着色器（7 星实装，兼容性优先）
- **实现路径**：1.21.1 已移除 `GameRenderer#loadEffect` → `accesstransformer.cfg`
  开放 `postEffect` 字段，客户端 tick 直接驱动原版 `PostChain` 管线（core GLSL 150）；
- **兼容性**：仅走原版 PostChain/PostPass 注入，不注册额外 RenderSystem 状态；
  **不抢占**任何已激活的后处理效果（原版爬行者/幻翼着色、其他模组效果一律让位）；
  加载失败的星球自动写回配置关闭（不再重试刷日志）；
- 自研程序 `etbw4_core:planet_grade`（调色 Grade + 饱和度 Saturation，顶点复用原版
  blit.vsh）+ 7 份 post 链：cryora 冷蓝 / kausia 炽红 / brotia 毒紫 / melabyss 琥珀 /
  saleia 净蓝 / proxima_b 红辉 / orsonlis 金属冷光；
- 开关：客户端配置 `shader_enabled`（全局）+ `shader_<星球>`（逐星），
  `/etbw4 shader <all|etbw4:维度> true|false`（无需作弊）同步写配置。

### 三、太阳系天体注册（数据层，维度待 demo20）
- 谷神星（Ceres，可前往占位）/ 土星（Saturn，**不可前往**，仅星图观测）/
  土卫六（Titan，土星卫星，可前往占位）/ 冥王星（Pluto，可前往占位）；
- planets JSON ×4 + 64×64 星球圆盘贴图 / 64×16 bar ×4 + 名称/描述词条 ×11。

### 四、作弊指令 /etbw4cheat（OP 权限 2，视觉类 /etbw4 不需要）
- `/etbw4cheat debug` 查询 / `/etbw4cheat debug <true|false>` 启用调试模式：
  **无需任何前置条件即可跃迁**（与创造模式同权：能量/储能舱/机械门/升级模块/
  Rift Drive 全部豁免），且完全不消耗能量；状态不持久化（重启自动关闭）；
- WarpLogic 重构：`CheatMode.bypassAll(player)` → 跳过能量/结构/AW 门；
  WarpSequence 支持无结构回退包围盒（以玩家为中心 ±6）。

### 五、能量系统重做
- **自然恢复 bug 修复**：审计确认现版账本无任何被动回充路径——能量只经
  电池抽取（储能舱每 10t 从 4 电池槽抽 5%）与跃迁消耗变动，文档固化该口径；
- **电池容量 100 → 1000**（StarBatteryItem.MAX_CHARGE，DataComponent 兼容旧值）；
- **储能舱 UI**：新增 EnergyStorageMenu（4 电池槽，仅星能电池可入）+ 
  EnergyStorageScreen（能量条/100）+ 菜单/屏幕注册；右击储能舱打开；
- **星光充能台分档**（新增 BE，单电池槽，放入/取出交互）：
  一阶（原方块）20t 充 5 / 二阶 20t 充 10 / 三阶 10t 充 25 /
  **创造级瞬间充满且无视夜晚**；夜晚判定 = **当前星球真正的夜晚**
  （露天 + `getSkyDarken() >= 4` 按维度天球计算，非原版 24000 tick 固定分段）。

### 六、版本与交付
- demo19.1 / **14019**（小版本不占新序号）；迁移集增补 demo19；
- 构建：AT 接入（ModDevGradle accessTransformers）一次通过；
- 交付 `/workspace/etbw4_demo19.1-14019.jar`（551,344 B，md5
  e1b23cbbb07292211d9bfcb611441fcd；旧 demo19-14019 jar 已移除）。
- 三份文档同步：开发文档 V6.8（附录 D）；更新总结 demo19.1 行 + 明细；本 §37。

---

---
## §38 demo20（build 14020）· 剩余星球维度实装 + 小行星骷髅 BOSS 框架 · 2026-10-27

> 版本口径（用户指定）：demo19.x 为小版本不占新序号；本轮推进到 **demo20 / 14020**。
> 仅做「已有框架」：3 星球维度四件套 + 天空 + 着色器 + 地形块 + 小行星骷髅 BOSS 框架；
> 其余生态、相关道具合成、完整 BOSS 技能组（T9/T10）待后续轮次。

### 一、剩余三星球维度框架（ceres / titan / pluto）
- 维度四件套：`dimension` + `dimension_type`（effects=`etbw4:<id>`，min_y -64 / height 384 / ambient_light 0.15）
  + `worldgen/noise_settings`（基底岩 `etbw4_core:<id>_rock`、关 aquifer、sea_level -64）
  + `worldgen/biome`（无降水、各主题配色）；
- 配色：谷神星 灰褐（sky 8092780）/ 土卫六 橙褐（sky 11232028）/ 冥王星 灰蓝（sky 7040872）；
- 土星仍仅星图观测（不可前往，无维度）；谷神星/冥王星太阳视直径缩小（远端 0.6/0.4×），
  土卫六悬挂母行星土星（复用气态巨行星纹理，周期 ×30）。

### 二、三星球地形块 + 11 语
- 新增 `ceres_rock` / `titan_rock` / `pluto_rock`（cube_all 模型 + 16×16 贴图 + blockstate
  + 模型 + 物品 + loot_table + 11 语词条）；ModBlocks / ModItems 注册。

### 三、天空与着色器映射补全
- `Etbw4SkyProfile` 新增三套天空 profile（register 三键）；
- 着色器开关三处补齐：客户端配置 `shader_ceres / shader_titan / shader_pluto`（默认开）
  + `PlanetShaderHandler.CHAINS` 三键 + `/etbw4 shader` 分支（ceres/titan/pluto）。

### 四、跃迁阶段门补全
- `AeroWarpGate.requiredModule` 新增 `ceres / titan / pluto -> warp_module_mk1`
  （一阶升级模块，与寒涡/灼焰同档）。

### 五、小行星骷髅 BOSS（谷神星必战·框架）
- 新实体 `AsteroidSkullEntity`（继承 Zombie 占位 humanoid 模型）：**830 血**、移速约 0.6× 玩家、
  无护甲抗性、无日光燃烧、远离不消失；
- `ServerBossEvent` 血条（半径 96 格内玩家）；框架级技能「陨石袭击」：每 150 tick 朝目标落点
  投陨石撞击（半径 2.0 不破坏地形爆炸 + LAVA 粒子预警 + 雷暴音效）；
- 注册点：ModEntities + EntityAttributeCreationEvent + EntityRenderersEvent（复用 ZombieRenderer）
  + 刷怪蛋（ASTEROID_SKULL_SPAWN_EGG，11 语）；
- 不自然生成（与烈焰骑士/腐化飞龙一致）；完整技能组（TNT 级爆炸 / 潮汐之力 / 能量回血+星体之箭
  / 固定掉落池）列为 T9/T10 待定项。

### 六、版本与交付
- demo20 / **14020**；迁移集增补 demo19.1；
- 构建：3 处 1.21.1 API 修正（AsteroidSkullEntity：`knockback` 需 `LivingEntity`、
  `Level.ExplosionInteraction.NONE` 为 `Level` 嵌套枚举、`GENERIC_EXPLODE` 是 `Holder.Reference`
  改用 `LIGHTNING_BOLT_THUNDER`）；
- 交付 `/workspace/etbw4_demo20-14020.jar`（571,313 B；旧 demo19.1 jar 已移除）。
- 三份文档同步：开发文档 V6.9（附录 E）；更新总结 demo20 行 + 明细；本 §38。

---
## §40 demo20 修复 · 内置 Rapier 安卓原生桥（接管 SableBridge）· 2026-10-28

### 背景（用户日志 `latest.log` 卡死根因复盘）
- 卡在 Loading 并非星系/本模组问题：SableBridge 2.2.1 的 `SableBridgeLoader.loadDefaultNative`
  把安卓版 Rapier 原生**临时解压到 `java.io.tmpdir`**（FCL 上即
  `/data/user/0/com.tungsten.fcl/cache/fclauncher/`），再 `System.load`。
- Android 系统会**自动清理 app 内部缓存目录**（用户荣耀 Magic8 实测，关键文件也会丢），
  该目录被清掉后 `Files.createTempFile` 抛 `NoSuchFileException`
  → `[SableAndroid] Failed to load Default Android Rapier native`，被误判为
  "资源包加载错误" → 移除资源包二次重载 → 启动回调链中断 → 永久卡在 Loading。

### 根治：把原生内置进 etbw4_mobile，解压目录改到实例目录（不再用 FCL 缓存）
- **内置原生**：把 SableBridge jar 内的 4 个 ABI 安卓原生
  `natives/sablebridge/SableRapier_Android_{arm64-v8a,armeabi-v7a,x86_64,x86}.so`
  直接拷进 `src/mobile/resources/natives/sablebridge/`（随移动端 jar 发布，共约 8.6 MB）。
- **解压位置**：`SableNativeProvider.ensureNative()` 按设备 ABI 选库，按需解压到
  **`<游戏/实例目录>/.sable/natives/`**（Sable 原生的标准约定位置），仅当文件缺失或
  字节数不符才解压——即"缺才获取，不手动删则永不重取"，彻底脱离被系统清理的 FCL 缓存。
- **接管加载点**：新增 `mixin/MixinRapier3D`，`@Inject` 进
  `dev.ryanhcode.sable.physics.impl.rapier.Rapier3D#loadLibrary`（HEAD, cancellable），
  安卓端且未装 SableBridge 时 `System.load` 内置原生并 `ci.cancel()`，
  完全复刻 SableBridge 已验证的"加载后整方法取消"模式。
- **安全共存**：若用户仍保留 SableBridge，`MixinRapier3D` 检测 `sablebridge` 加载后
  **主动让位**（不取消），由 SableBridge 继续处理；移除 SableBridge 即由本模组接管。
- **插件按目标分流**：`Etbw4MobileMixinPlugin.shouldApplyMixin` 改为逐 mixin 判定——
  `MixinPlanetShaderHandler` 需 `etbw4_core` 加载；`MixinRapier3D` 需 `sable` 加载
  （Sable 缺席时跳过，避免 target 类缺失崩溃）。
- `DependencyBridgeCheck` 不再提示"缺 SableBridge"，改为日志说明本模组已接管/让位。

### 验证
- `mobileReleaseJar` 成功，`etbw4_mobile-14020.jar` 3,811,052 B，内含 4 个 .so +
  `SableNativeProvider`/`MixinRapier3D`/`Etbw4MobileMixinPlugin` 类 + 唯一 `neoforge.mods.toml`。
- 构建需 JDK 21（`export JAVA_HOME=/root/tools/amazon-corretto-21`）。

### 交付与建议
- 交付：`/workspace/etbw4_mobile-14020.jar`（+ 别名 `etbw4_mobile.jar`）。
- 用户侧：可**移除 sablebridge-2.2.1.jar**（本模组已完全接管）；如保留也可共存。
- 风险点：`.sable/natives` 需位于可 dlopen 的路径。FCL/Pojav 实例目录默认在
  内部存储（可 dlopen）；若实例设在外部存储且 dlopen 失败，日志会明确报错，
  届时把实例目录改为内部存储即可。

---
## §41 demo20 · Rapier 原生按安卓版本自适应 + Boat 适配确认 · 2026-10-28

### 版本自适应策略（SableNativeProvider）
- 主路径（全版本通用）：解压到 `<游戏目录>/.sable/natives/`（实例/内部存储，
  API 29+ 命名空间允许 dlopen，且非"缓存"不被系统清理）。
- 兜底（仅 API < 29）：主路径失败时退回 `java.io.tmpdir`（Android 9 及以下
  无链接器命名空间限制，任意路径可 dlopen）；API ≥ 29 或级别未知时不做
  无意义兜底，直接输出明确诊断（实例目录需在内部存储）。
- 按需解压逻辑不变：按设备 ABI 只解压对应架构那一个，其余 3 个 .so 留在
  jar 内不解压；缺/大小不符才写，不删不重取。
- 失败诊断分级（MixinRapier3D.diagnose）：alignment/pagesize → 疑似 16KB 页
  对齐（Android 15+ 部分设备）；sdk>=29 → 疑似路径不可 dlopen。

### 环境探测增强（MobileEnv）
- `androidSdk()`：启动器注入属性 → /system/build.prop → os.version 内核串
  `androidNN` 映射（10=29…16=36，<10=19+N），全防御式，0=未知。
- `launcherType()`：FCL / Pojav / Boat（Zalith）/ unknown（属性 + tmpdir
  包名启发式）；诊断日志与状态输出补充 sdk 与 launcher。

### Boat 后端结论
- 无需单独代码路径：原生加载方案为启动器无关（游戏目录解压，不依赖 FCL
  私有缓存），Boat/Zalith 自动受益；仅做识别用于诊断输出。
- 交付：/workspace/etbw4_mobile-14020.jar（3,814,073 B）重建。

---
## §42 demo20 · 昼夜观感修复 + 门绑定反馈 + 语言文件修复 · 2026-10-28

### 一、语言文件全量损坏（本地化没对上的根因）
- 11 语 lang JSON 全部在第 220 行解析失败：上轮追加 `etbw4.holo.*` 键时
  前一行（tooltip.etbw4_core.battery.energy）缺尾逗号 → 整个文件解析失败 →
  该语言全部键失效，游戏直接显示原始键名（用户看到 "doors_open"/"no_opening" 字样）。
- 修复：11 语补逗号；对账后补缺失键 `msg.etbw4_core.terminal.doors_open`（原代码引用但从未入 lang）
  与新键 `msg.etbw4_core.door.no_interior`（2×2 门框专门提示），各 11 语。
- 门框 tooltip 全 11 语更正为「3×3~16×16（需围出矩形开口）」——原文案"2×2"与开口规则矛盾误导用户。

### 二、门绑定
- MechanicalDoorBinder：失败原因从动作栏改为聊天栏（醒目可见）；
  门面无内部格（如 2×2）时给 no_interior 专门提示。
- ShipStructureScanner：doorOpen 为死变量的旧账修掉——BFS 邻接处真实计数
  原版门/活板门/栅栏门的开启状态（BlockStateProperties.OPEN），allDoorsClosed 判定生效。

### 三、昼夜观感（太阳挂空但光照黑夜）
- 根因：寒涡星 cryora 天体列表里只有潮汐锁定的母行星霜主星（glow=true 附加混合，
  恒挂空中，夜里亮如太阳），且根本没有主恒星天体——光照昼夜循环却在走，观感割裂。
- 修复：cryora 补主恒星（24000 tick 升落，与原版光照同锚点 dayTime 6000=顶点）；
  母行星与土卫六的土星 glow=false（行星反射光，夜间随天幕变暗）。

### 交付
- /workspace/etbw4_demo20-14020.jar（579,948 B，含 brotia 修复 + 全部本轮修复）。
- 注意：build 任务不会自动产出 build/release（旧文件陷阱），fresh jar 在 build/libs/。

---
## §43 demo20 · Rapier 运行时降级 + 成就全息化 + 面板自定义 · 2026-10-28

### 一、移动端 Rapier 崩溃根因（crash-2026-10-28_12.32.42，FCL/Android 14/MT6835）
- 实例目录在 /storage/emulated/0（公共存储）→ Android 10+ W^X/链接器命名空间
  (clns-4) 拒绝 dlopen 公共存储上的 .so → 主路径"游戏目录解压"必然失败崩溃。
- 修复（SableNativeProvider.ensurePrivateNative + MixinRapier3D）：
  System.load 失败后**运行时自动降级**——从应用私有目录
  （/data/user/0/com.tungsten.fcl/cache 等候选，tmpdir 若在私有路径则优先）
  再解压再加载；两级都失败才交还 Sable。不预设 API 级别，按实际报错降级。

### 二、成就 UI 全息化（桌面"成就UI没变"的根因：从未拦截原版成就 toast）
- 主模组新增 Mixin 基础设施（etbw4_core.mixins.json + mods.toml 注册）：
  ToastComponentMixin 拦截 ToastComponent.addToast——原版 AdvancementToast
  在 holographic_fancy_toast=true 时改由全息面板呈现（标题=成就名，
  副标题=原版类型文案 任务/目标/挑战，展示 7s），关闭时原样交还。
- ProgressToastManager 增加副标题行与 showAdvancement 入口。

### 三、全息面板自定义（demo20.1，进度弹窗 + 准心高亮通用）
- 新客户端配置（etbw4_core-client.toml）：holo_panel_x_percent（0-100，
  面板中心点水平位置，默认 50 居中）、holo_panel_y_percent（-1=各面板默认）、
  holo_panel_scale（0.5-2.0，默认 1.0）。
- 新指令：/etbw4 holopanel x|y|scale <值>（免作弊、立即生效、写回配置）。

### 四、移动端 AUTO 动画分级按安卓版本自适应
- 旧 AUTO：移动端一律 INSTANT（用户删配置后仍无展开/收缩，即本问题）。
- 新 AUTO：Android API ≥ 31 → FADE（滑入+淡入+收缩，去掉抖动/撕裂）；
  API < 31 或未知 → INSTANT；桌面套用本分支 → FADE；桌面无本分支 → FULL。
- FADE 级也带滑入展开（ProgressToastManager：滑入仅坐标计算，开销可忽略）。

### 桌面端"没有效果"的可能解释（待下次日志确认）
- 删配置若在游戏运行中做，已加载的配置对象保持旧值并回写；
  或 holographic_fancy_toast 之前被 /etbw4 fancy_toast false 关闭持久化 →
  走 vanilla toast（无动画、成就也是原版样式）。下次先跑 /etbw4 fancy_toast true。

### 交付
- /workspace/etbw4_demo20-14020.jar（585,947 B）
- /workspace/etbw4_mobile-14020.jar（3,815,180 B）

### §43.1 补充 · 面板自定义范围收窄 · 2026-10-28
- 位置/缩放自定义仅作用于**准心高亮信息面板**（用户本意）；
  成就/进度弹窗回退固定顶部居中，收缩逻辑不变。
- 高亮面板加画面 clamp：含缩放的整体矩形永不超出画面，
  顶到上边即锁在画面内最高点（x/y 同理双向 clamp）。
- 默认位置不变：屏幕上方居中（TOP=66，弹窗之下）。

---
## §44 demo20 · 比邻星太阳口径修正 + 门绑定容错 + 缓存目录改 files · 2026-10-28

### 一、比邻星 b 太阳过大（用户要求：保持原版正方形贴图、直接裸值、不映射）
- 红矮星原裸值 27.0F → 名义口径换算观感 ≈ 16.6°（≈地球太阳），偏大且与
  apparentSize 体系不一致。已改为直接裸值 18.0F（观感 ≈ 地球太阳 0.65 倍）。
- 按用户要求：不引入圆形映射/discFill 换算，沿用原版正方形贴图风格；
  尺寸即"公告板四边形名义口径(度)"，用户以后直接改这个裸值即可。

### 二、移动端缓存被管家清理（Rapier 原生 .so 丢失风险）
- 旧 privateCandidates 把降级目录放在 /data/user/0/<启动器>/cache —— 正是
  缓存目录，存储紧张时会被系统/管家清理，导致 .so 丢失、下次被迫重解压。
- 修复：优先改用同包 files 目录（应用私有持久存储，不被缓存清理命中）；
  cache 仅作最后兜底。主路径(实例目录 .sable/natives)本就非缓存，实例放
  内部存储时最稳。

### 三、右键链接机械门报 No linked door frame found（no_frame）
- 根因：no_frame 仅当"被点方块不是门框"触发；最可能是点偏到相邻方块，或门框
  已被装配成飞船实体(getBlockState 返回飞船方块而非门框)。
- 修复：tryBind 增加 findFrameNear——被点方块非门框时，在 6 邻域内自动吸附
  到最近门框；no_frame 提示补全用法与"已装配成飞船需先解装配"的坑（11 语）。

### 交付
- /workspace/etbw4_demo20-14020.jar（586,176 B）
- /workspace/etbw4_mobile-14020.jar（3,815,237 B）

---
## §45 demo20 · 萨莱娅 6 大群系骨架（V2.5 §3） · 2026-10-28

### 范围（用户选定：仅群系骨架 + 程序化散布）
- 比邻星不稳定昼夜机制：经核查**不存在**（仅 SaleiaEnvHandler 做萨莱娅 30h 昼夜，PROXIMA_B 走原版），本轮不动，待用户具体规划。
- 5 套交互机制（光屑堆/银木蝶/飘落天气/荧光水/琉璃蘑菇 5s 水源）本轮只预留群系归属，下轮实现。

### 本轮回落地
- 维度 saleia.json：群系源 `fixed` → `multi_noise`（首个引入多群系源），6 入口按 temperature 轴 -1.0/-0.6/-0.2/0.2/0.6/1.0 排布。
- 新增 6 群系 biome JSON（蓝影山/金琥珀平原/银树森林/繁花密林/萤火花海/琉璃蘑菇林），各自 fog/sky/water 色，features[7]=本群系散布。
- 新增 SaleiaEcologyFeature（NoneFeatureConfiguration）：读放置点 biome 程序化生成签名资源
  （树=原木+树叶团块；地面=晶岩/草/花/蘑菇）；ModFeatures 注册 saleia_ecology（单特性）。
- 配置：configured_feature/saleia_ecology + 6 个 placed_feature（密度不同）。
- 新增方块：蓝影晶岩(发光)/蓝影草/琥珀树(原木+叶)/金琥珀草/银树(原木+叶)/致密树(原木+叶)/稀有草药/萤火花(发光)/琉璃蘑菇+茎。
- 新增资源物品：琥珀树脂/银木/致密木材/萤光花粉/发光酶/琉璃蘑菇孢子（loot 副产物）。
- 资源：PIL 生成占位贴图 + cube_all/cross 模型 + blockstate + item 模型；13 个 loot_table。
- 语言：6 群系名 + 19 方块/物品名，11 语全量写入（275 键）。

### 验证
- gradle build -x test 通过；jar 内 data JSON 0 异常；新类与资源齐备。
- 注意：多群系真实分布/贴图观感需真机测试；本环境无法跑 MC 渲染。

### 待下轮（已预留群系）
- 光屑堆（silver 群系）、银木蝶实体 AI（30s/亲手击杀/掉落）、银树飘落天气（夜间/天亮结束/3 层上限）、
  荧光水流体（firefly 群系，light8/饮用效果/非无限）、琉璃蘑菇 5s 临时水源（glass 群系）、
  双饰品 Curios 槽位强化（ENV_MODULE/FIELD_DEVICE 已是 plain Item、豁免逻辑就绪）。

---

---
## §46 demo21（build 14021）· 用户贴图包整合 + 方块改名/新增 + 全量待办任务化 · 2026-10-28

> 用户资源包「贴图1.zip」为正式整理版（非旧构建 jar 内资源）。本节记录整合结果与
> 用户 10-28 晚口头细化的全部未实装内容（均已拆为任务 #49–#59，后续逐项分开做）。

### 一、贴图包整合（本节已落地）
- **改名**（贴图+注册 id+模型+掉落表+noise_settings 默认方块+11 语键同步）：
  - `ceres_rock` → `ceres_surface_rock`（谷神星表岩）
  - `kausia_rock` → `kausia_stone`（灼焰星石）
  - `pluto_rock` → `pluto_brown_rock`（冥王星褐岩，地底固定基底）
- **新增方块**：`ceres_deepground_rock`（谷神星深岩）/ `kausia_flame_plain_rock`（熔原岩）/
  `kausia_deepground_rock`（灼焰星深岩）/ `pluto_icy_rock`（冥王星冰岩）/
  `pluto_red_rock`（冥王星赤岩，24×24）/ `brotia_grass`（毒蚀星草甸，top=毒蚀草皮+侧底=毒蚀岩）。
- **新恒星/天体贴图入库**：`star_pulai`(K8V)、`star_talos`(G6 IV)、`star_proxima`、
  `star_alpha_cen_a/b`、`star_luminae`、`sky/saleia`（萨莱娅日面 256²）、`star_proletes`、
  `sky/planet_kausia`、`sky/planet_senleer`；行星图 `planet/senleer`。
- 版本号升级 demo21 / build 14021（build.gradle、Etbw4Version（demo20 入 legacy 迁移表）、
  主/移动端 mods.toml）。

### 二、用户细化设定记录（未实装，按任务分开做）
1. **双合星系**（#50）：pulai=K8V 主序星 + talos=G6 IV 亚巨星；毒蚀绕 pulai、蜜渊绕 talos。
   观感视直径：蜜渊见主星 talos=1.4×地球太阳、见伴星 pulai=0.34×；毒蚀见主星 pulai=2.06×、
   见伴星 talos=0.94×。
2. **deepground 深岩**（#52）：类深板岩；y<10 区域整层替换，本轮仅谷神星/灼焰星（其余星球暂不做）。
3. **四星地底禁岩浆→浮冰**（#53）：谷神星/土卫六/冥王星/寒涡星地底岩浆用浮冰取代。
4. **寒涡星地下海洋**（#54）：-30~+24 层地下海洋群系，恒为地球水源；海水中自上而下冰刺堆
   （类冰刺之地但矮）；少量预生成冰晶，自然再生只等冰雹天气；**修复冰雹不产冰晶 bug**（#55 一并）。
5. **寒涡星双天气**（#55）：① 冰晶雨=地表产冰晶+缓慢 I+挖掘疲劳 II+冰晶需精准采集&钻石镐以上；
   ② 寒涡风暴=缓慢 II+挖掘疲劳 II+虚弱 III+露天缓冻（细雪冻伤机制）；解除=四面遮挡 且 遮挡
   非雪/冰类 且 光照≥8。
6. **冥王星三色分布**（#51）：red/icy 各占一个地表群系（icy 群系预留氮晶石晶体簇，本轮不做）；
   地底固定 brown。
7. **比邻星霜冻林地**（#56）：冰原地形+地表雪+冰蓝色枯树（结冰树群感）；其余等后续规划。
8. **灼焰星火山群系**（#57）：火山岩+熔原岩。
9. **天气指令**（#58）：`/etbw4cheat planet_weather <天气名> <时长>`；适配原版 /weather——
   时间段选取仍按本模组星球概率，持续时间按原版随机逻辑但最少 3000 刻。
10. **预留**（#59）：Senleer 星球+Proletes 恒星（贴图已入库，玩法待规划）；
    brotia_grass 方块已注册（毒蚀草甸群系未规划）。

### 三、多语言
- 9 个新/改方块键 11 语全量写入；el_gr/th_th/ms_my/nl_nl/bo 暂用英文名占位（其余 6 语已本地化）。

---

---
## §47 免航空学调试构建 + 萨莱娅群系 features 修复 · 2026-10-31

> 用户需求：不安装 Create:Aeronautics / AeroWarptics 也能快捷测试跃迁动画；附 latest.log
> 显示大量 Stellaris/OpenGL 着色器报错（手机端 GPU 兼容性，已确认可忽略）。

### 一、免航空学调试构建方案（核心交付）
- **依赖柔性化**：`src/main/resources/META-INF/neoforge.mods.toml` 中 `aeronautics_bundled`
　与 `aerowarptics` 由 `type="required"` 改为 `type="optional"`。模组现在**不装航空学/
　跃迁库也能加载运行**（移动端 mods.toml 本就不声明这两项，已天然可选）。
- **AW 类引用安全**：`AeroWarpGate`/`AwCrossDimBridge` 对 AeroWarptics 的引用全部位于
　`AeroWarpGate.available()` 守卫内，且仅在 AW 在位时才加载 Handler 类 → 缺 AW 不崩。
- **一键调试跃迁指令**：新增 `/etbw4cheat warp <planet> [player]`（OP 权限 2）。
　· 直接调用 `WarpLogic.debugJump()` —— **强制免全部前置**（能量/储能舱/机械门/升级模块/
　　Rift Drive/结构/AeroWarptics 全跳过），仅播放电影级过场（起飞→星门→镜头→黑边）+
　　原版传送（`WarpSequence` 自研动画，本就不依赖外部搬运）。
　· 结构为 null 时以玩家为中心构造替代包围盒，无需造飞船。
　· planet 取星球 id 路径（`saleia`/`proxima_b` 等）；可选 target 指定远端玩家。
　· 新增提示键 `warp.no_target`/`warp.same_dimension`（11 语全量写入）。
- **用法**：进游戏后直接 `/etbw4cheat warp saleia` 即可看完整跃迁动画，无需任何前置准备。

### 二、萨莱娅群系 features 修复（真实阻断 bug，同轮发现并修复）
- **根因**：demo21 生成脚本把 6 个萨莱娅群系（`saleia_azure`/`amber`/`silver`/`verdant`/
　`firefly`/`glass`）的 `features[7]` 槽位写成了**群系颜色参数字符串**
　（如 `"etbw4:{'t': -0.4, 'd': 0.3, 'sky': ...}"`）而非生态特征引用 → 维度加载报
　`Features: Not a JSON object`、群系/生态全失效。
- **修复**：6 个群系 `features` 统一重置为 13 槽数组，第 8 槽（index 7）指向
　`etbw4:saleia_ecology`（已校验）。
- **掉落表**：源码里 8 个萨莱娅方块掉落表本就是正确数组格式，日志报错属旧构建残留，无需改。

### 三、构建验证
- 主模组 + 移动端分支均 BUILD SUCCESSFUL；主 jar 校验：biome features 修复 ✓、
　mods.toml 两项 optional ✓、调试指令类在位 ✓、新 lang 键在位 ✓。
- 已部署 `/workspace/etbw4_demo21-14021.jar` + `etbw4_mobile-14021.jar`（含别名副本），
　清理 demo20 旧 jar。
- 移动端 jar 为薄壳（不含 biome/lang 资源，仅 Sable native + 移动端类），核心资源来自主 jar。

### 四、附：新 Sable jar（sable-neoforge-1.21.1-2.0.6）
- 用户附带 `sable-neoforge-1.21.1-2.0.6.jar`（完整 Sable 模组，含 Veil/Flywheel/Rapier 桌面端）。
- 与移动端当前自带的 `sablebridge` Android native 体系不同；用户已说明手机端 OpenGL 报错可忽略，
　故本次未强行并入。如需以新 Sable 替代/升级移动端渲染依赖，单列一轮处理。

---

---
## §48 移动端 VirGL 兼容：航空学创造标签页黑屏修复 · 2026-11-01

> 用户环境：FCL + VirGLRenderer（OpenGL 4.3 上报）。创造模式打开航空学创造标签页
> 整个画面黑掉；其余场景（含大量 Stellaris/OpenGL 空报错）已确认可正常游玩。

### 根因
- 启动日志：`Failed to create shader aeronautics:levitite/levitite: Failed to compile tesselation_control shader`
  （配合 `GL_INVALID_ENUM in glCreateShader(GL_TESS_CONTROL_SHADER)`）。
- levitite（浮空矿）方块/物品用 aeronautics 自研 Veil **曲面细分着色器**渲染
  （`program/levitite/levitite.tcsh + .tesh`）；VirGL 未实现曲面细分阶段 → 编译失败。
- 创造标签页里 levitite 物品图标走该着色器 → 着色器程序无效 → 整帧渲染破坏 → 黑屏。

### 修复（仅移动端分支，桌面端不受影响）
- 新增 `AeroLevititeRenderMixin`（target `AeroRenderTypes`）：安卓端把
  `levitite()`/`levititeGhosts()` 回退为原版 `solid()`/`translucent()`
  （顶点格式同为 NEW_ENTITY，兼容），仅损失果冻抖动/幽灵层特效。
- 新增 `AeroLevititeShaderGuardMixin`（target `LevititeShaderManager`）：安卓端短路
  `prepareShaderForWorld`/`prepareShaderForSublevel`/`setMaterialProperties`，
  防止对原版着色器灌 levitite uniform（time/onSublevel/layerIndex 等）NPE。
- `Etbw4MobileMixinPlugin` 新增 `isAeronauticsLoaded()` 判定（目标类归属 aeronautics，
  未装航空学时跳过注入）；两个 mixin 注册进 `etbw4_mobile.mixins.json`。
- 版本号 14021 → 14022（build.gradle、主/移动端 mods.toml、Etbw4Version 注释）。

### 备注
- 分析用 aeronautics 内层 jar 从 Modrinth 取得（create-aeronautics-bundled 1.3.2，
  与用户实例同版本），未入仓库、未打包。
- 已部署 /workspace/etbw4_demo21-14022.jar + etbw4_mobile-14022.jar（含别名）。

---

---
## §49 修复 14022 启动崩溃：levitite 改资源级着色器覆盖 · 2026-11-02

> 14022 的 RenderType 回退方案崩溃：aeronautics 在
> `RenderLevelStageEvent$RegisterStageEvent` 中以自己的 levitite RenderType 注册
> 渲染阶段，替换为原版 solid() 后与已有阶段撞 RenderType →
> `IllegalArgumentException: Attempted to replace an existing RenderLevelStageEvent.Stage`
> 启动即崩。结论：RenderType 身份不能动，只能让着色器本身可编译。

### 新方案（资源级覆盖，仅移动端 jar）
- **删除** `AeroLevititeRenderMixin` / `AeroLevititeShaderGuardMixin`（含插件判定还原）。
- 移动端 jar 内新增 `assets/aeronautics/pinwheel/shaders/program/levitite/`：
  · `levitite.json` —— 去掉 tesselation_control/evaluation 引用，仅 vertex/fragment；
  · `levitite.vsh` —— 补上原 tesh 才有的 `ProjMat*ModelViewMat` 变换与 `gl_Position.z-=1e-5`，
    逐顶点近似 `ghostLayerFullness`（同 tesh 公式）、`depth=gl_Position.z`、
    `ghostNoiseMagnitude=0`（fsh 中 exp(0)=1 等效关闭轻微去饱和）；保留 onSublevel 位移。
  · fsh 无需覆盖（与阶段无关，原样可用）。
- aeronautics 侧 `LevititeShaderManager` 用 `safeGetUniform`（缺失 uniform 返回哑元），
  故 vsh 未引用的 uniform 被优化掉也安全，uniform 灌注逻辑不动。
- mobile mods.toml 追加 aeronautics optional AFTER（CLIENT）依赖，确保资源覆盖排序。
- 版本号 14022 → 14023；双 jar 构建通过；已部署 /workspace（14022 已清理）。

### 预期
- 移动端：levitite 着色器在 VirGL 上编译成功 → 不再黑屏、不再启动崩溃；
  仅损失逐像素果冻抖动/幽灵层噪声特效（保留幽灵层透明淡出）。
- 桌面端：无移动 jar → 完整曲面细分特效不受影响。
- 若资源包排序未生效（覆盖不命中），症状退化为 14021 的"打开标签页黑屏"（不会崩溃），
  据此可判别并换用 Veil 官方 replacement 机制。

---

---
## §50 萨莱娅 placed_feature 未绑定修复 + 资源物品贴图补齐 · 2026-11-02

> 启动报错：`Unbound values in registry worldgen/placed_feature: [etbw4:saleia_ecology]`。

### 根因
§47 修群系 features[7] 时，6 个萨莱娅群系统一引用了 `etbw4:saleia_ecology` ——
但该 ID 是 **configured_feature**；实际 placed_feature 是按群系分文件的 6 个
（`etbw4:saleia_azure/amber/silver/verdant/firefly/glass`），不存在名为
`saleia_ecology` 的 placed_feature → 群系持有未注册的 RegistryEntry → 注册表冻结失败。

### 修复
- 6 个群系 biome JSON `features[7]` 改为各自对应的 placed ID
  （saleia_azure → etbw4:saleia_azure，依此类推）；placed→configured 引用链不变
  （各 placed 文件 feature 字段本就正确指向 etbw4:saleia_ecology）。
- 顺带补齐日志中缺失的物品资源：amber_resin / silver_wood / dense_wood /
  firefly_pollen / glow_enzyme / glass_mushroom_spore（PIL 占位贴图 + item/generated 模型），
  以及 asteroid_skull_spawn_egg（template_spawn_egg 模型）。
- 版本号 14023 → 14024；双 jar 构建通过；jar 校验通过；已部署 /workspace（14023 清理）。

### 备注
- 用户实例出现核心 14022 + 移动端 14023 混装，提醒成对更新。

---

---
## §51 冥王星双群系 + 卡戎天空渲染 + deepground 深岩实装 · 2026-11-02

> 用户定稿：icy_rock 在「氮晶石冰原」（且仅此群系新增地表氮晶石生成），
> red_rock 在「冥王星红岩地」；冥王星天空渲染卡戎卫星（星图不加本体）；
> deepground 为深层岩石（类深板岩），无 deepground 方块的星球沿用原石头。

### 一、冥王星双群系（任务 #51 完成）
- `dimension/pluto.json`：fixed → multi_noise（temperature 轴：
  pluto_biome=0.3 红岩地 / pluto_icy_biome=-0.5 氮晶石冰原，约 6:4）。
- `pluto_icy_biome.json` 新建：temperature=-1.9，冰蓝天空/雾；features[7]=氮晶石。
- `noise_settings/pluto.json` surface_rule：基岩渐变 → 冰原群系冰岩(3 层 stone_depth)
  → 红岩地群系赤岩(3 层) → 无条件褐岩兜底（地底固定 pluto_brown_rock）。
- **新方块 pluto_nitrogen_crystal（氮晶石）**：发光 7、脆（1.2f）、AMETHYST 声；
  PIL 生成 16×16 冰蓝晶体贴图；blockstate/cube_all/物品模型/掉落表齐全；
  configured=random_patch(tries64, replaceable 过滤) + placed(count8, MOTION_BLOCKING
  heightmap + biome 过滤)，仅引用于冰原群系 features[7]。
- 创造页签补齐：ceres 表/深岩、kausia 熔原/深岩、pluto 褐/冰/赤/氮晶石。
- 语言键 11 语：氮晶石方块 + biome.etbw4_core.pluto_biome（冥王星红岩地）+
  biome.etbw4_core.pluto_icy_biome（氮晶石冰原）。

### 二、卡戎卫星天空渲染（星图无本体）
- `Etbw4SkyProfile`：新增 `MOON_CHARON`（sky/moon_charon.png，PIL 生成 16×16 灰褐冰面）。
  冥王星天体列表追加：名义口径 7.0F（裸值可直接改）、方位 60°/仰角 38°、
  周期 = 24000×6.39 刻（潮汐锁定双星系统）、tint 0xFFC9CDD4、无 glow。
- 仅天空层渲染；planets/ 目录不加 charon.json（星图不显示本体）。

### 三、deepground 深岩（任务 #52 完成）
- ceres.json / kausia.json surface_rule 在基岩渐变后插入 vertical_gradient 硬切条件
  （true_at_and_below absolute 9 / false_at_and_above absolute 10）→
  y≤9 全层替换为 ceres_deepground_rock / kausia_deepground_rock。
- 其余星球无 deepground 方块 → 维持原石头（无需改动，符合用户定稿）。

### 四、构建与部署
- 版本号 14024 → 14025；双 jar BUILD SUCCESSFUL；jar 校验：multi_noise 双群系 ✓、
  surface_rule 岩序 ✓、deepground 条件 ✓、氮晶石 7 项资源 ✓、moon_charon ✓、
  pluto_icy_biome ✓、version=14025 ✓。已部署 /workspace（14024 清理）。

---

---
## §52 跃迁 CG 重做（分离运镜+UI隐藏+白屏）+ 虫洞机制 + 成就接管修复 + 配置体系重构 · 2026-11-02

> 用户反馈：① CG 是"持续 tp"式第一人称（手/UI 未隐藏、视角被反复拉回）；
> ② 原版成就完成提示未被全息面板接管；③ 固态地面也铺 20×20 铁平台；
> ④ 新增虫洞机制（沿用 AeroWarptics 原生裂隙特效 + 喉长耗时，创造豁免，
>   /etbw4cheat 与 server 配置可开关，默认开）；⑤ 配置体系按"机制=server 配置 +
> 作弊指令 / 视觉=全局配置 + 非作弊指令"规律重构。配套《探光4跃迁与超光速设定V0.1》。

### 一、跃迁 CG 重做（核心）
- **分离式电影运镜**：新增 S2C `WarpCamPayload`（机位+注视点，每 tick 下发）；
  客户端 `JumpCinematic` 经 `ViewportEvent.ComputeCameraAngles`（setYaw/setPitch/setRoll）
  + `CameraAccessor`（@Invoker 打开 protected setPosition）接管镜头，指数平滑趋近
  （CAM_SMOOTH=9）——玩家本体不再被搬动，视角完全锁定。
- **过场 UI/手隐藏**：`RenderGuiEvent.Pre` 取消全部 HUD + `RenderHandEvent` 取消手部。
- **白屏过渡**（V0.1 ③）：渐隐/渐显由黑色改纯白（掩盖维度加载），黑边 letterbox 保留。
- 机位编排：出发=船尾后上方缓慢抬升 2 格追踪；到达=停机点侧前方俯瞰降落。

### 二、虫洞机制（AW 原生特效复用）
- 新增 `RiftGateFX`：运行时查找 `aerowarptics:rift_gate_frame`（门框环）+
  `aerowarptics:rift_portal`（AXIS/STAGE=opening/open/closing，原生 animateTick 粒子）
  搭建真虫洞；只写空气/可替换方块；无编译期依赖，AW 缺席回退原粒子环。
- 新增 `WarpSequenceThroat`（喉长阶段）：时长 = `wormhole_throat_seconds`（默认 10s），
  **创造/调试模式豁免等待（特效保留）**；星流粒子（REVERSE_PORTAL/END_ROD）。
- 阶段流扩展为：起飞→虫洞展开(OPENING→OPEN)→飞船冲入→喉长→白屏+传送
  （门盘 CLOSING→拆除）→出口虫洞张开→飞船穿门盘降下停靠→CLOSING→收尾拆除。
- 修复旧 bug：到达阶段 moveShip 默认 fromLevelOnly 导致停靠动画从未生效。

### 三、成就接管修复（真实根因）
- 反编译 1.21.1 运行时 jar 实锤：`AdvancementToast` 字段名为 **advancement**，
  原 `@Accessor("holder")` 目标不存在 → 全息接管从未生效。
  已改为 `@Accessor("advancement")`（跃迁提示本就走 ProgressToastPayload，保持不变）。

### 四、平台按需铺设
- `arrive()` 仅在 `landing.fallback() || 落点复检不安全` 时铺 20×20 铁平台；
  固态地表直接停靠 + 螺旋 ≤4 格找 2 格空气立足位（groundArrival）。
- 平台提示消息仅在实际铺设时发送。

### 五、配置体系重构（V0.1 §5 规律）
- `Etbw4Config` 注册类型 COMMON → **SERVER**；新增 `wormhole_enabled`（默认 true）、
  `wormhole_throat_seconds`（默认 10，0-60）；`warp_cinematic` 保留。
- TOAST_* 三项（视觉/客户端）迁入 `Etbw4ClientConfig`（ProgressToastManager 引用同步）。
- `/etbw4cheat` 新增机制级子命令：`warp_cg <bool>` / `wormhole <bool>` /
  `throat <0-60 秒>`（写入 SERVER 配置持久化；反馈键 cmd.set）。
- 视觉类维持 `/etbw4`（fancy_toast/holopanel/shader，CLIENT 全局配置）不变。

### 六、构建与部署
- 版本号 14025 → 14026；双 jar BUILD SUCCESSFUL；jar 校验：4 个新类 + CameraAccessor
  mixin 注册 ✓、version=14026 ✓。已部署 /workspace（14025 清理）。

---
## §53 荧光水 + 荧光鱼（demo21 · build 14027 · 任务 #60/#61/#62）

### 需求
荧光鱼只能在荧光水中钓到，普通水源不掉（用户 2026-11-03 指定）。

### 荧光水流体（V7.0 §六.3-4 实装）
- `ModFluids`：FluidType（光照 8、密度/粘度同水、桶音效）+ `glow_water`（源）+ `glow_water_flowing`；
  客户端 `initializeClient` 指定 still/flow 贴图 + 半透明青绿 tint（alpha≈0.78）。
- `GlowWaterFluid`（仿 WaterFluid）：**canConvertToSource=false → 非无限**（不自然造源，源只能桶采集）；
  荧光微尘 END_ROD 粒子；湖面 animateTick 沿用水声。
- LiquidBlock `glow_water`（发光 8 级、可替换、无掉落表）；ClientSetup 挂 RenderType.translucent。
- **泡入效果**（ServerEvents·EntityTickEvent.Pre）：眼浸荧光水每 2s 刷 夜视 15s + 生命恢复II 4s，离水自然消退。
- 流体标签 `etbw4:glow_water`（source+flowing）+ 并入 `minecraft:water` 标签（鱼类 AI/溺水/桶交互正常）。

### 荧光鱼实体
- `GlowFishEntity extends AbstractSchoolingFish`（WATER_AMBIENT，0.5×0.3，群游上限 8）；
  鱼桶=荧光水桶（MobBucketItem：装鱼时桶内液体为荧光水，可整湖搬运）。
- 模型：`GlowFishModel extends CodModel<GlowFishEntity>`（复用原版鳕鱼骨架，泛型直换）；
  层定义 `Etbw4ModelLayers.GLOW_FISH` = CodModel.createBodyLayer()；贴图=原版 cod.png hue-shift 青绿（UV 完全匹配）。
- 生成规则：RegisterSpawnPlacementsEvent → IN_WATER + WaterAnimal.checkSurfaceWaterAnimalSpawnRules；
  saleia_firefly.json water_ambient 挂 glow_fish(weight10, 2-5只)。

### 钓鱼门槛（核心机制）
- 自定义战利品条件 `etbw4_core:in_glow_water`（ModLootConditions/InGlowWaterCondition）：
  判定 LootContext ORIGIN（钓鱼=浮漂落点）本体格与下方格流体是否属 etbw4:glow_water 标签。
- **覆盖原版 `data/minecraft/loot_table/gameplay/fishing/fish.json`**：
  新增 etbw4_core:glow_fish（weight 20，条件 in_glow_water）；原版 cod60/鲑25/河豚13/热带2 不变 →
  荧光水湖 = 荧光鱼+普通鱼，普通水源 = 无荧光鱼。
- 实体掉落 `etbw4_core:loot_table/entities/glow_fish.json`：本体×1 + 15% 发光酶。

### 荧光湖生成
- configured_feature `etbw4:glow_lake`（minecraft:lake：fluid=荧光水源，barrier=saleia_rock）
  + placed_feature（rarity 12 ≈ 1/3 量级、WORLD_SURFACE_WG、biome 过滤）；
  saleia_firefly.json features[1]（lakes 层）挂载。

### 资源
- 贴图：glow_water_still/flow（青绿波纹）、glow_fish（entity+item，cod hue-shift）、
  glow_water_bucket / glow_fish_bucket（桶+荧光液体带）。
- 物品模型 ×4（generated×3 + template_spawn_egg）；创造标签页追加桶/鱼/鱼桶/刷怪蛋。
- 11 语语键（block/fluid/fluid_type/item/entity 共 8 键）：荧光水/荧光水桶/荧光鱼/荧光鱼桶/荧光鱼刷怪蛋。

### 版本
14026 → **14027**（build.gradle、主/移动端 neoforge.mods.toml、Etbw4Version 注释）。
交付：`etbw4_demo21-14027.jar` + `etbw4_mobile-14027.jar`（**成对替换**，移动端为薄壳）。

### 待真机验证
- 荧光湖在地形中实际生成频率（rarity 12）与湖边萤火花分布观感。
- 钓鱼门槛：普通水源多次钓鱼不应出荧光鱼；荧光湖应有约 20/(20+100) 概率。
- 泡入 buff、鱼群游动、桶装鱼释放（释放后桶留空水桶?——MobBucketItem 释放后返还空桶）。

---
## §54 灼焰星岩浆湖/火山 + 天气特效 + 寒涡风暴轮次（demo21 · build 14028）

### 需求（用户 2026-11-03）
① 灼焰星全地形岩浆湖（最大 80 格）② 火山地形（火山岩，挖掉火山碎片，顶恒为岩浆）
③ 烈焰雨露天持续灼烧（已有，补特效）④ 所有天气有原版级特效
⑤ 寒涡星风暴=高倾斜定向落雪，轮次制（每轮随机固定一个风向、≤2000 tick），露天玩家被风持续推

### 灼焰星地形（细胞级确定性跨区块生成）
- 难点：FEATURES 阶段写入半径=±1 区块（ChunkStep.blockStateWriteRadius=1，反编译实锤），
  >16 格的湖/火山无法单特性一次画完。
- 方案：世界按细胞划分（湖 128 格/火山 160 格），细胞种子确定性决定"是否生成/中心/尺寸"；
  特性每区块只画「当前区块∩形体」的一份，相邻区块生成时同种子画出各自部分 → 接缝天然对齐。
- `KausiaLavaLakeFeature`：75% 细胞成湖；半径加权 70% 4-10 / 25% 11-20 / **5% 21-40（直径最大 80）**；
  岩浆源按柱下挖 1-6 格（中心深），盆底火山岩衬底，外缘火山岩围堤防岩浆外溢。
- `KausiaVolcanoFeature`：55% 细胞成火山；底半径 12-20 / 锥高 16-28（1.4 次幂坡度）；
  火山口=底半径×0.3，**口内顶部 2 层恒为岩浆源**，口沿抬升环；火山岩挖掘掉火山碎片（既有 loot_table 已含）。
- worldgen JSON：configured/placed ×2（in_square + WORLD_SURFACE_WG + biome）；kausia_biome features[1] 挂载。

### 天气系统（PlanetEnvHandler / PlanetEnvs）
- **烈焰雨特效**：雨期每 2 刻/玩家 10 颗 FLAME 粒子自高空（+9~+17 格）以 -0.45~-0.65 速度坠落，±16 格散布。
- **寒涡风暴轮次制**：雨期自动开轮——每轮 600-2000 刻（≤2000 ✓）、随机一个方位（角度制 0-2π），
  **本轮风向固定不变**，雨持续则轮次滚动开新轮（新风向）。
  - 特效：每 2 刻/玩家 14 颗 SNOWFLAKE，横向速度=风向 ×0.75-1.05（高倾斜度）、纵向 -0.35~-0.5；
  - 风推：露天（canSeeSky）非旁观玩家每 tick push(windX*0.03, 0, windZ*0.03)，站着不动会被持续吹向本轮风向。
- 群系 has_precipitation=false（kausia/cryora）：关闭原版雨/雪渲染与音效，特效全走本模组粒子。
- 雨停即清轮次状态；冰晶 64 格网格资源窗口保留（复用原 HAILSTORM→STORM 枚举更名）。

### /etbw4cheat planet_weather（R9 实装）
- `/etbw4cheat planet_weather <clear|rain|thunder> [秒]`（默认 600 秒）：切换**执行者当前维度**原生天气；
  rain=星球天气载体（灼焰星→烈焰雨、寒涡星→风暴），晴期保底状态机照常接管。
- 语键 msg.etbw4_core.cmd.weather ×11 语。

### 版本
14027 → **14028**。交付：`etbw4_demo21-14028.jar` + `etbw4_mobile-14028.jar`（成对替换）。

### 待真机验证
- 巨湖（直径 80）/火山跨区块接缝是否严丝合缝（细胞确定性核心验证点）。
- 火山口岩浆池是否保持不外流（口沿环兜底）；岩浆湖围堤是否有效。
- 风推力度（0.03/tick）与斜雪观感；烈焰雨粒子密度（10/2刻/玩家）对性能的影响。

---
## §55 无 AW 环境启动崩溃修复（demo21 · build 14029）

### 现场（用户 crash-2026-11-03_07.47.14-fml.txt，手机端 FCL 实例）
`NoClassDefFoundError: uk/co/iceconchy/aerowarptics/warp/CrossDimensionWarp$Handler`
@ Etbw4CoreMod.<init>:54（registerCrossDimBridge）。直接诱因：用户把 aerowarptics-1.3.0.jar
改成 .zip 后缀（为了传给我），FML 不加载 → AW 缺失。

### 暴露的真实 bug
AW 在 mods.toml 已是 optional，但代码在 AW 缺失时会崩：
JVM 校验 registerCrossDimBridge 方法体时需验证 `new AwCrossDimBridge()` 可赋值性 →
加载其父接口 CrossDimensionWarp$Handler → NoClassDefFoundError。
**方法体内的 if (available()) 运行时守卫挡不住类验证阶段的类型解析。**

### 修复（类型隔离）
- AeroWarpGate 内新增私有嵌套类 `AwHooks`：所有直接引用 AW 类型的语句
  （CrossDimensionWarp.setHandler / AWConfig 读写）全部收进去；
  嵌套类 = 独立 class 文件，仅在 available() 为真后才被加载/验证，AW 缺失时永不触碰。
- registerCrossDimBridge / ensureCrossDimEnabled 改为 available() 守卫 + 委托 AwHooks。
- Etbw4CoreMod 调用处再加 LinkageError 兜底 catch（缺 AW 仅记 warn 不崩）。
- 其余 AW 引用只有 AwCrossDimBridge（实现 AW 接口，本身永不主动加载，安全）。

### 版本
14028 → **14029**。交付：`etbw4_demo21-14029.jar` + `etbw4_mobile-14029.jar`（成对替换）。
注意：装 AW 正常实例中行为不变；无 AW 实例可启动，跃迁走 /etbw4cheat warp 调试指令。

---
## §56 岩浆湖 JSON 三连修（demo21 · build 14030）

### 现场（用户 latest.log 07:54，实例仍为 14028 双 jar）
进世界时 RegistryDataLoader 报三类错（均为数据/资源层，非 Java 崩溃）：

### 修复
1. **configured_feature type 命名空间错**（kausia_lava_lake / kausia_volcano）：
   `"type": "etbw4:..."` → `"type": "etbw4_core:..."`。
   根因：Feature 注册走 DeferredRegister(Etbw4Core.MODID=etbw4_core)，而 data 目录
   惯用旧命名空间 etbw4/ —— 写 JSON 时照抄了目录命名空间。 saleia_ecology/brotia_plant
   均为 etbw4_core:，已对齐。
2. **pluto.json surface_rule biome 条件格式错**（14025 遗留，用户首次进新世界才触发）：
   `"biome": "etbw4:pluto_biome"` → `"biome_is": ["etbw4:pluto_biome"]`（1.21.1 需数组键名 biome_is）。
3. **缺 blockstates/glow_water.json**（14027 遗留，仅警告）：新增 blockstate
   （level 0-15 全映射）+ models/block/glow_water.json（translucent、particle=glow_water_still）。

### 版本
14029（AW 类型隔离修复，未分发）→ **14030**（含 §55+§56 全部修复）。
交付：`etbw4_demo21-14030.jar` + `etbw4_mobile-14030.jar`（成对替换；14029 已从 workspace 清除）。

### 教训
- data/ 目录命名空间（etbw4）≠ 注册命名空间（etbw4_core），JSON 里引用 mod 内容一律 etbw4_core:。
- 1.21.1 surface_rule biome 条件：键名 biome_is + 数组。

---
## §57 跃迁 CG ClassCastException 修复 + mixin 从未生效的系统性根因（demo21 · build 14031）

### 现场（crash-2026-11-03_08.07.49，14030）
跃迁 CG 激活即崩：`ClassCastException: Camera cannot be cast to CameraAccessor`
@ JumpCinematic.onComputeCameraAngles:99。

### 系统性根因（实锤）
日志中所有其他 mod 的 mixins.json 都有加载记录，**唯独 etbw4 连读取记录都没有**：
- 主 jar `mixins="etbw4_core.mixins.json"` 写成**字符串标量**——NeoForge 21.1 要求
  `[[mods]]` 条目内的**列表** `mixins=["..."]`，标量被静默忽略；
- mobile jar 用 Forge 老式顶层 `[[mixins]] config=...` 表——NeoForge 已不支持，同样静默失败。
**结论：本模组全部 mixin（CameraAccessor / AdvancementToastAccessor / ToastComponentMixin /
mobile 两个）自始从未被应用过。** 这同时解释了 14026 修完 AdvancementToast 字段名
（holder→advancement）成就接管仍不生效——不是字段错，是 mixin 根本没加载。

### 修复
- 主/mobile neoforge.mods.toml 统一改为 `mixins=["xxx.mixins.json"]` 列表声明；
- JumpCinematic 强转改 `instanceof CameraAccessor` 防御：mixin 万一未应用时退化为
  仅接管朝向（机位=玩家眼睛），绝不再 ClassCastException 整帧崩。

### 版本
14030 → **14031**。交付：`etbw4_demo21-14031.jar` + `etbw4_mobile-14031.jar`（成对替换）。
**真机验证重点**：① 跃迁 CG 分离机位是否真正生效（此前"视角被立刻转回来"正是
setPosition 从未生效的表征）② 成就全息面板接管（ToastComponentMixin + AdvancementToastAccessor）
③ 进世界时日志应出现 etbw4_core.mixins.json 的 mixin 加载记录。

> **时间线补记说明（2026-11-27）**：§57（11-03，build 14031）到 §58（11-26）之间近三周的事件此前缺失，以下 §57a～§57i 按当时原始对话与上传记录补齐起点与决策过程。补记只还原"当时做了什么/定了什么"，后续迭代仍以 §58～§73 为准。编号用字母后缀，避免打乱后面章节的交叉引用。

---
## §57a 全息面板实体扫描与成就弹窗连播机制（2026-11-09～11-12）

> 用户原话定位："把全息UI从方块信息面板进化成战术扫描系统"。本阶段为设计与实现起点，具体 UI 分离到 §57c。

### 一、实体扫描（战术扫描系统）
- 准星指向**实体**（非方块）时，全息面板自动切换实体扫描模式：显示生命值、护甲值等基础信息，并按实体类型自动识别面板颜色。
- 基础配色：**敌对＝红色、和平生物＝绿色、中立（僵尸猪灵/铁傀儡等）＝棕色**；颜色允许自定义，允许通过配置或非作弊指令关闭。
- 用户后续收敛："按默认基础行为就行，手动加分类回头再说"——先做默认分类，不开放逐类自定义。

### 二、成就进度弹窗连播
- 多个成就同时完成：进度条收缩、成就信息渐隐，但 **UI 不收起**，依次显示完剩余成就后才正式折叠隐藏；最后一个显示完后若无新成就，再走完整收起动画。

### 三、成就分级时长/音效（11-10～11-12 收敛）
- **task/goal 级普通成就**：弹窗 6 秒 + 新提示音；进度条走动速度按显示时长动态换算；**去掉右上角百分比数字**（"这是信息面板不是加载界面，百分比无意义"）。
- **挑战级 / 抵达星球**：保持原音效、弹窗 10 秒。
- 允许个性化配置修改时长。同期灼焰星 BGM 定为 1.5s 渐变交叉、无缝循环。

---
## §57b 冥王星天空渲染诊断与自渲染/光影分层方案（2026-11-12～11-13）

### 现场
传送冥王星后天空贴图错乱：出现大量紫黑贴图、地形全黑；关 shader、开 mipmap 均无效；寒涡星/灼焰星恒星贴图正常，唯冥王星异常。前置还出现 `dimension_sable` 崩溃。诊断截图留档：`pluto_render_diagnosis_full.png` / `pluto_render_diagnosis_grid.png`。

### 定案（按光影模式分层）
- 玩家**自己的天空**用 shaders full 模式自渲染（冥王星自渲染光影效果更好）；
- 光影为**关闭 / 仅光照**时，改用现成的 sky aesthetics 模式；
- 每个星球保留一份 sky aesthetics 版本配置，按需要切换。
> 该分层思路是后面 §72「主菜单星空接入 Unbound 原生渲染管线」与星景自绘避坑的伏笔。

---
## §57d 虫洞穿梭加载界面定案（2026-11-16）

- 原版加载界面改为**虫洞穿梭循环动画动态背景**；
- **跃迁喉长等待与地形加载共用同一个界面**：喉长过去后紧接着在该界面衔接加载地形，再直接进入降落 CG，最后恢复——消除两段割裂。

---
## §57e cinematic_subtitles 字幕模组移植 1.0.0（2026-11-17～11-21）

- 用户上传 1.20.1 字幕 API 模组，要求移植到 **1.21.1 NeoForge**："正好之后要做演出也可以用到"。
- 命令：`/cinematic_subtitle play multiple_lines {字幕文件或注册id} {样式} [目标玩家] [入场动画] [出场动画]`；`/cinematic_subtitle play one_sentence {字符串} {样式} [...]`。
- 后因启动出错，命令简化为 **`/subtitles`**（`play multiple_lines` / `play one_sentence` 两种用法保留）。
- 新增 `/cinematic_subtitles dev_mode true|false`（2 级作弊权限）：开启后 Ctrl+T 打开字幕菜单，可运行/导出配置/改指定字幕样式与动画。开发者模式与客户端配置文件共存——指令仅对当前存档有效，配置文件为全局默认（开启后所有存档默认 DevMode）。
- 11-21 构建 1.21.1 NeoForge **1.0.0** 交付。该模组即后面 1.0.2「credits 多子条目同行多列」的基础（见 §66 后段）。

---
## §57f Unbound 重做决策与迁移（0.15.4，2026-11-18～11-21）

> **口径说明（用户 2026-11-27 明确）**：请求重做时（11-18）**0.15.4 就是官方最新版**——用户并非没料到会有新版本（迭代是必然的），真正的盲点是**当时以为 0.15.4 的 API 已经够全**：从外部看已经能创建星体、注册航线/天空渲染，计划里该有的基础能力当时看着基本都有了，所以没有第一时间去通读附属开发文档。用户当时根本没想到「NPC 这类能力还扩展不了 / API 还没完善」——否则当场就会去翻记录了。`api.natives`（原住民/NPC）等能力是 0.16.2（API 1.4.0）才补齐的，属后续迭代节点，另记于 §57i。此处只还原当时的判断依据，不以后见之明套当时的决策。

### 一、11-18 提议与源码快照
- 用户上传 `unbound-neoforge-1.21.1-0.15.4.jar.zip`："这个模组也挺厉害，要不用这个模组来做，但保留 etbw4 现有的天体数据，航空学的跃迁附属就取消好了"。
- 反编译核实 0.15.4：`UnboundAddon.register(AddonContext)` 附属接口，由 NeoForgePlatform 扫描实现该接口的类自动发现；子系统齐备——travel（DestinationSpec/Road=SPACE|RIFT|VENT）、sky（body/constellation/sight）、gate、journal、worldevent、life（气候/重力/氧气）。
- 交付改动前完整快照 **`etbw4-mods-src-20261118.zip`**（约 7.2 MB / 898 文件 / 207 Java）：etbw4 核心 demo36.3（build 14036）、etbw4_uistyle 1.0.7、cinematic_subtitles 1.21.1 移植中间版（3 处编译错误未修）。

### 二、11-21 正式重做令
- **核心模组重写为 Unbound 版**，其余自研飞船及跃迁系统取消；使用 Unbound 星球、星球维度及环境设定保留，天体注册改用 Unbound 注册方式，适配深空航行（星际航线）；**旧版源码先备份好**（`etbw4_pre_unbound_backup_20261121.zip` / `etbw4_backup_pre_unbound/`）。
- 环境层：保留现有参数与天气系统、属性不变，但全部改用 Unbound 识别；**Stellaris 在第四部暂时不再需要**，备份仅为日后回归测试用——主工作区以 Unbound 重制版为主。
- **航空学跃迁飞船取消**，不再需要机械动力 / 机械动力航空学前置；自研饰品系统暂留，保留 curios API 道具。
- 距离体系重设：**寒涡/灼焰 500 光年、蜜渊/毒蚀 800 光年、萨莱娅/奥森莱斯 10000 光年**。
- 天体设定澄清（用户纠正误解）：**霜原星 glacio、森勒尔 senleer、寒涡星 cryora 是三个不同天体**——霜原星取代比邻星 b（参考 1.20.1 ad astra 再扩展，后复用比邻星环境）；森勒尔是 500 光年外独立气态恒星系统；寒涡星是环绕森勒尔的卫星。森勒尔配色＝青绿+浅黄相间纹路，纹路密度 13%。

---
## §57i NPC/天体/剧情演出规划与 Unbound API 升级预热（2026-11-25）

### 一、NPC 与天体
- 研究 Unbound NPC 扩展接口：AI 分五级、按 NPC 绑定，等级越高结算奖励越豪华、奖励可自行配置；`NativeCreative` 等内置类型能否绑定自定义实体待后续确认（本轮只调研不实现）。
- 冥王星/土卫六/谷神星为 Unbound 原生天体——不新建重复天体，改为把 etbw4 定制内容合并进原生维度（环境层最多用 mixin），新增塞德娜星（90377 Sedna）；另查土卫五（带星环卫星）。
- 比邻星系确认为打造跃迁引擎站点；霜原星＝比邻星 b，剧情中跃迁本就设在比邻星。

### 二、剧情演出（先记录、本轮不实现）
- 霜原跃迁 CG 触发定为**方案 A**：玩家打造并安装第一套跃迁引擎、登上飞船即触发；后续联动机械动力魔改安装过程时，触发点同步到"玩家主动激活设备给飞船安装模块"的一瞬间（契合剧中插曲《霜原跃迁》歌词中的工厂安装段落）。本轮 **CG 触发不做、OST 先预留**。
- OST 五首（四首歌＋一首纯音乐，含同曲中英两版），ED 结构：主题曲段→致谢名单→中断切彩蛋运镜→纯音乐 OST。文件命名：一万光年之外 `10000ly_away`、霜原跃迁 `Glacio Warps`。
- 核心模组 UI 全部并入 etbw4_uistyle，核心不做 UI 美化。

### 三、Unbound API 升级预热（承接 §57f 口径）
- 用户查到官方开发文档（`moltea.github.io/unbound-wiki`），发现 `api.natives`（原住民任务/话题/交易、关系查询、事件）与 `api.ringwright`（谜题/战斗试炼）：`Natives.addPeople/addQuest/addTopic/addTrade/spawn/advance/trust`、`Ringwrights.pass/passed/read`。
- 用户说明："两天前刚更新的 0.16.2，当时开工（11-18）api 确实还没那么完整"——据此把三工程依赖由 **0.15.4 升到 0.16.2** 预热构建（`UnboundApi.VERSION` 1.1.0→1.4.0）；后续 §68/§69 的反编译核实均基于 0.16.2。
- 天空追加母行星贴图评估：寒涡星是 senleer（森勒尔）的卫星，询问能否向天穹追加母行星星体贴图；反编译确认观测表与天穹表隔离、附属不能向天穹注册天体，最终自绘天空实现（见 §58 相关星体代码与 §68 补充 2）。

---
## §58 三语新增 + 星球日志介绍 + 比邻星/毒蚀星昼夜机制（2026-11-26）

### 一、新增三种语言翻译
- lang 目录新增 `ru_ru.json`（俄语）、`fr_fr.json`（法语）、`haw_us.json`（夏威夷语），连同原有 11 种，共 14 种语言各 327 键，键集合完全一致（校验 0 缺失 / 0 多余）。
- 同步为原有 11 语补全 `planet.etbw4_core.proxima_b.name/desc` 两键，并更新 brotia/kausia/melabyss/saleia 的日志介绍文案。

### 二、星球日志介绍（planet.*.desc）
- 比邻星 b 补齐 name + desc：明确"已知距太阳系最近的系外行星，4.24 光年，绕红矮星比邻星（M5.5Ve）公转"。
- 寒涡星系各星球 desc 由短占位扩写为完整日志介绍：cryora / kausia / brotia / melabyss / saleia（含距离/温度/大气/危险/Boss/剧情定位）。

### 三、比邻星昼夜机制调整（回应 §45 遗留规划）
- **昼长不稳定但不完全潮汐锁定**：红矮星周期 24000 → **23680 tick**（≈0.987 MC 日，昼夜缓慢漂移）；刻意不做完全潮汐锁定——保留昼夜交替，从而保留昼夜温差（完全锁定会一面永昼、一面永夜，温差机制失效）。
- `timeline/proxima_b.json` period_ticks 同步 23680，全部 keyframes 按比例缩放；`Etbw4SkyProfile` 红矮星周期同步，注释写明设定。

### 四、毒蚀星近日点/远日点昼夜机制
- 昼长 **43000 tick**：`timeline/brotia.json` period_ticks 24000 → 43000，全部 keyframes 按比例（×1.7917）缩放。
- **近日点 / 远日点**（周期同昼长 43000）：
  - 近日点（t=0）：恒星视大小 **2.06 倍**太阳、平均温度 **80°C**
  - 远日点（t=21500）：恒星视大小 **0.73 倍**太阳、平均温度 **30°C**
- 视大小动态：`Etbw4SkyProfile` 新增可选 `sizeScaleFn`（rawDayTicks → 倍率），毒蚀星注册点按余弦 `1.395+0.665·cos(2πt/43000)` 平滑变化；`Etbw4SkyRenderer.drawBodies` 将倍率乘入视直径（默认 1，其余星球不受影响）。
- 温度数值写入 14 语日志介绍与 `PlanetEnvs.BROTIA` 注释（叙事/UI 数值；环境威胁机制仍为 CORROSIVE 中毒+护甲腐蚀）。

### 交付
- 语言文件 14 种 × 327 键；`Etbw4SkyProfile.java` / `Etbw4SkyRenderer.java` / `PlanetEnvs.java`；`timeline/brotia.json` / `timeline/proxima_b.json`。

---
## §59 妊神星可登陆空维度框架（2026-11-26）

> 承接 §58。Unbound 内置天体核查：`space.unbound.body.*` 已含谷神星/冥王星/土卫六/土星/卡戎等整套太阳系天体；**唯独妊神星系（Haumea + Hiʻiaka + Namaka）与塞德娜/奥尔特云/矮新星 Unbound 未内置**。其中塞德娜是 V7.3 星际引擎前置材料星、奥尔特云/矮新星是星图 sight，均承载 etbw4 自研流程链，暂保留；妊神星系是纯观测天体，本轮先把主星做成可登陆空维度。

### 一、可登陆空维度
- `planets/haumea.json`：`visitable` false → true；UnboundAddon 按 `isVisitable()` 自动注册为深空目的地（DEEP_SPACE_ROCKET / Road.SPACE / 重力 0.0408G）。
- **两颗卫星（Hiʻiaka / Namaka）维度待定**，本轮不动（仍为无维度的望远镜观测天体）。

### 二、基础地形方块 + 群系框架（"空维度"内容边界：仅地表 + 单群系，无生态/Boss/流程）
- 新方块 `haumea_rock`（妊神星冰岩，晶白色，基于 cryora 冰岩调亮）：ModBlocks/ModItems 注册 + blockstates/models/loot + 16×16 贴图。
- 维度链全套：`noise_settings/haumea`（default_block/surface_rule=haumea_rock）、`dimension/haumea`、`dimension_type/haumea`、`environment/dimension/haumea`（重力 0.4/9.81≈0.0408、无大气、-241℃ 归一化 -1.0、深蓝天幕）、`timeline/haumea`（照 sedna）、`worldgen/biome/haumea_biome`（空群系，无 spawner/feature）。
- 天空：`Etbw4SkyProfile` 注册 haumea——43 AU 外小亮白点太阳（0.52 倍视半径）+ 纯净深空星空；星环/卫星天象未渲染（待卫星维度）。

### 三、语言与交付
- 14 语各 +2 键（`block.etbw4_core.haumea_rock` / `biome.etbw4_core.haumea_biome`），达 329 键，键集合一致。
- 更新 haumea 的 name/desc/_comment 文案（14 语新键用各语译名）。
- 版本号 14045 → **14046**，构建 0 错误；jar 校验含全部 haumea 资源。

### 遗留（用户已提出、本轮未执行）
- **清理 Unbound 重做前旧翻译 + 自研跃迁/航空学飞船残骸（连注册一起移除）**：范围＝与 Unbound 重复的太阳系天体（谷神星/冥王星/土卫六/土星，Unbound 已内置）+ 自研跃迁/能量系统（star_battery/starlight_charger/energy_storage 等方块物品及 terminal/warp/battery 等 lang 键）；保留霜原跃迁 CG（`cg.etbw4_core.frost_jump.*`，本整合包独立）。此改动破坏性强（删维度/方块会影响旧存档），待用户确认后单独执行。

---
## §60 清理弃用翻译键（2026-11-26）

> 承接 §59 遗留项第一步。用户确认：本轮**只清语言文件里的弃用翻译键**，维度数据/方块/物品注册（残留但无调用）暂不删，接受删键后调用链回退（显示原始键名）。

### 判定方法
以「代码零引用 + 非注册项 + 非程序化拼接」为客观标准，交叉验证：代码字面量 translatable、注册名（ModBlocks/ModItems）、planets/*.json 的 name 引用、拼接前缀（paya.stage.）、Unbound 侧标准后缀（research.*.story/gives）。逐组人工甄别边界项。

### 删除清单（14 语各 329 → 220 键，共删 109 键）
| 类别 | 数量 | 说明 |
|---|---|---|
| 星图终端 UI | 30 | `gui.etbw4_core.terminal.*`（代码已删，仅剩空 terminal/ 目录） |
| 跃迁/终端/门/充能 msg | 33 | `msg.warp.*`(除 arrived)/`msg.terminal.*`/`msg.door.*`/`msg.battery.*`/`charging_station` |
| 自研方块 | 6 | `charging_unit`/`starlight_charging_station`/`storage_bay`（未注册）的 name+tooltip |
| Unbound 内置太阳系天体 | 21 | 谷神星/冥王星/土卫六/土星的 `planet.*.name/desc`、`sky_body.*`、`block.*`(ceres/pluto/titan 专属方块)、`biome.*`(pluto) |
| 其他死键 | 19 | 漏网补删（实体名为通用词易误判），经逐键零引用确认 |

### 保留（明确排除删除）
- **霜原跃迁 CG**：`cg.etbw4_core.frost_jump.*`（本整合包独立，用户明确保留）
- **仍在运行的能量系统反馈键**：`starlight.inserted/occupied/taken/insert`、`warp.arrived`、`gui.energy_storage.title`、`tooltip.battery.energy`——对应仍在注册的 StarBatteryItem/StarlightChargerBlock/EnergyStorageBlockEntity
- **矮新星研究**：`research.etbw4_core.dwarf_nova_monitor.*`（Unbound 侧按标准后缀读取）
- **原创天体**：寒涡星系（cryora/kausia/brotia/melabyss/saleia/orsonlis）、比邻星 b、塞德娜、妊神星系、奥尔特云/矮新星
- **程序化拼接键**：`companion.etbw4_core.paya.stage.*`（CompanionStage 拼接）

### 交付
- 14 语语言文件各 220 键，键集合完全一致、JSON 合法；改动前 lang 目录已备份 /tmp/lang_backup。
- 版本号 14046 → **14047**，构建 0 错误；jar 内 en_us 校验 220 键、弃用键已清、原创天体键保留。
- 维度数据、方块/物品注册（谷神星/冥王星/土卫六方块等）本轮**未删**，按用户要求保留。

---
## §67 后续规划备忘：fancyUI 模组界面动画与全息弹窗（2026-11-26 记录，未开工）

- **新模组设想 fancyUI**：通过 **mixin** 改善部分界面的**打开动画**（Screen 打开时的过渡/展开演出）；具体 mixin 挂点（Screen.init/render 变换、渐入缩放等）届时再定。
- **游戏内弹窗**：小游戏/终端的弹窗类界面加**全息显示屏展开效果**（展开/扫描线/投影感演出，贴合星际 UI 主题）。
- **原版物品栏也在改造范围**：原版物品栏界面同样可用 mixin 纳入 fancyUI 的动画/重绘范围。
- **暂停 UI 整体重做**：暂停菜单（pause screen）作为整体重做对象。
- **参考 Slate UI（仅参考，整体完全自研）**：https://www.curseforge.com/minecraft/mc-mods/slate-ui
  - 参考价值：对原版菜单的全面重绘思路——标题/存档/暂停/死亡/加载/统计/创造背包/Tab 列表等，含「Custom 平面布局」与「Overhaul 实景+运镜」两种模式；暂停菜单保留世界视图（脚下实景）、加载场景演出、世界卡片/服务器实时 ping 等交互设计；NeoForge 1.21.1 + Java 21 与本项目同版本，mixin 注入原版 Screen 的做法可直接借鉴。
  - **定案**：仅作设计参考，**代码整体完全自研**（不引入其代码/依赖）——确保能适配原有 UI，且将来更新核心模组的 UI 兼容层时更容易直接联动适配。
- **网页端暂不改**：本条仅模组侧规划，网页试玩端保持现状。
- **主菜单专项构想另见 §68**（封面动态星空/布局/齿轮动画，先不急）。

---
## §68 fancyUI 主菜单设计构想（2026-11-26 记录，先不急、未开工）

### 封面：四代专属虚构天体「全家福」动态星空
- 主菜单背景用**星空 + 四代专属虚构天体同框**（寒涡星、萨莱娅星等非真实改编的四代专属天体），科幻感「全家福」封面。
- 技术路线定案：**纯代码动态渲染**，不走「space 出图 → MC 像素风 P 图 → 转无缝循环动态图」的旧方案，也不贴 gif/视频文件：
  - 动态渲染可直接实现**无缝循环**，无循环接缝问题；
  - **节省包体体积**——视频/gif 本质多帧绑定必然更大，纯代码零素材零体积；
  - 代码随时可调（构图/节奏/天体配置都能改），比成品图/视频灵活。
- **场景复用 Unbound 星际空间场景**作为底，不另起炉灶。
- **「虚构系统同框」专用渲染构图**：单独整一种把整个虚构星系直接同框的构图/天体排布——**仅在主菜单画面作渲染用，不作为真实注册的天体**；真实注册的天体实际坐标仍按正式设定注册，两者互不影响（主菜单专用展示层 vs 正式星图数据）。
- **随机飞船航行效果**：每次进主菜单**随机选一个飞船模型**，在这些天体之间航行（动态运镜/飞行轨迹），让封面有「航行中」的叙事感。
- 天体/飞船渲染可复用主模组星空管线（Etbw4SkyProfile/Renderer 的 sizeScaleFn 等已有能力）与 Unbound 场景，主菜单只做构图+运镜调度即可出效果。

### 主菜单布局
- **按钮全部位于左侧**（竖排主入口）；
- **上方**：整合包 logo；
- **右下角**：设置等次要入口单独做成**小图标按钮**（不占主按钮列）。

### 设置按钮齿轮动画（无缝衔接定案）
- 图标：齿轮 ⚙️（科技感 + 设置通用图标约定）。
- 悬停动画：以**固定角速度**平滑旋转约 20–30°；鼠标移开时以同样固定角速度**平滑转回**。
- **无缝衔接规则**：动画进行中无论悬停/移开，都**只按固定速度转完剩余角度**（目标角度变了就沿当前进度继续转到新目标）——不瞬切回原位再重播动画。这种方式比「顺切原位重新播放」更精美，贴合第四部科幻主题；该规则可泛化为 fancyUI 所有过渡动画的通用原则（固定速度/时长插值到最新目标，中断衔接不重播）。

### §68 补充：Unbound 适配性评估（2026-11-26 反编译核实——主菜单最大难点确认）

**结论先行：Unbound 星际空间场景（SpaceSky）不可直接在主菜单复用，也不可跨模组 mixin 其内部类；走「视觉风格复用 + 布局层完全自研」路线。**

- `SpaceSky.prepare(ClientLevel)` / `draw(DrawPass, ClientLevel)` **硬绑世界上下文**：天体球体（Globe）烘焙源在 Unbound 私有 `SpaceMap$Body`（chart/night/light 程序纹理 + boil 颗粒动画，代码生成非外部贴图）；星空 backdrop 取 TextureAtlas sprite；mesh 缓存 keyed on level+eye+ResourceKey。伪造 ClientLevel 传入极脆，Unbound 更新随时崩。
- `AddonSpaceSky` 为包私有且同样要求 ClientLevel——是「addon 星空在世界内」的扩展点，主菜单用不上。
- Unbound 自身的 `SkyRendererMixin` 也是打进原版 SkyRenderer（DimensionSpecialEffects 层）跑在 world 渲染上下文里——整个天空系统都假设「有世界」。
- **可用复用点**：`client/gui/Starfield`（public，GuiGraphics 直绘星点+云，无 world 依赖）——Unbound 在星图/日志等 GUI 场景自己就在用它，可作为主菜单星空底的低成本组件。
- **主模组管线抽取**：`Etbw4SkyRenderer.render(ClientLevel,…)` 仅消费 level 的时间/天气三参（getTimeOfDay/getRainLevel/getDayTime），绘制主体（穹顶/星点/天体/sizeScaleFn）与 world 无关——抽「纯绘制核心 + 薄 world 适配层」即可供主菜单复用。
- **天体布局重拍**：主菜单专用构图表（天体相对位置/尺寸/配色/航线），与正式注册坐标（PlanetRegistry / Unbound Destination）解耦——展示层 ≠ 注册数据，技术上是一张独立配置，难点不在此而在渲染层来源（上述已解）。
- **落位**：全部渲染工作归 fancyUI（etbw4_uistyle）模组；对 Unbound 仅依赖 public API，杜绝跨模组 mixin 第三方内部类——与「完全自研、核心模组 UI 兼容层联动适配」定案一致。

### §68 补充 2：深空装饰复用定案（2026-11-26 反编译核实——用户要求保留 Unbound 星云/银河装饰）

**用户定案**：星空效果要复用 Unbound 的——自研渲染器的星点贴图过亮不可接受；保留 Unbound 星际空间的深空装饰元素（星云渲染/银河等）；星空底色改为昂星团式亮蓝浩瀚星空（蓝色主调、稍暗）。

**反编译核实**：
- 整个 unbound jar 仅 1 张 PNG（icon）——深空装饰**全部程序生成**：`SpaceSky.buildBackdrop/buildBand/buildLive` 烘进自有天体图集。
- **突破口**：`me.moltea.unbound.mc.render.Atlases` 为 public final，`celestials()` public static 返回 `unbound$celestialAtlas`（图集 id CELESTIALS，sprite 源目录 `environment/celestial`，含 `space_sky` / `space_sky_glow` 等 sprite）。`SkyRendererMixin` 内确认其图集字段 `unbound$celestialAtlas`。

**方案（破坏性最小 → 高）**：
1. ⭐ **public 图集直取 + 自研编排（首发）**：fancyUI 经 `Atlases.celestials()` 拿 `space_sky`/glow sprite，在大天球内壁贴片（等效 buildBackdrop 手法）或全屏 billboard 绘制星云/银河/辉光——**同一张运行时纹理，装饰保真 100%**；银河带（band）单独一层。零 mixin、零拷贝、零资产侵入；sprite id 变更时降级纯蓝渐变（低风险）。
2. **星空底**：自研昂星团蓝渐变（深蓝主调稍暗）+ 暗星点——星点弃用自研过亮贴图，亮度/尺寸/色温按 Unbound Starfield 的 TINTS/BRIGHTNESS 调校思路重做（其 `client/gui/Starfield` 为 public 可直接参考或调用）。
3. **二期可选**：隐形维度方案（保持真实 world 让 SpaceSky 原装编排）——装饰编排 100% 原装，代价是主菜单常驻世界 tick，非必要不启用。

**配套修正**：`Etbw4SkyRenderer` 的 STAR_DOT 星点贴图列入待修（过亮），随 fancyUI 星景层统一重做。
- **用户已确认（2026-11-26 22:30）**：深空装饰复用按「方案 1：public 图集直取 + 自研编排」定案——`Atlases.celestials()` 直取 `space_sky`/`space_sky_glow` sprite（100% 原装装饰），星空底自研昴星团蓝渐变，星点按 Unbound Starfield 调校思路重做，立体天体走 Globe 手法自研复刻 + 主模组管线抽取。二期隐形维度方案仅作备选，非必要不启用。

### §68 补充 3：主菜单随机飞船定案（2026-11-26 核实——样式按 Unbound 注册飞船随机抽取，低频率刷新）

**用户定案**：主菜单飞船随机，**低频率刷新**，样式按 **Unbound 模组已注册的飞船样式**随机抽取一种。

**核实结果（反编译 + 资源包解包）**：
- 注册面：`me.moltea.unbound.api.space.Ships`（public final）——`forms()` 返回全部已注册形态 id，`stack(formId)` 取展示物品；配套数据资产 `assets/unbound/ships.json`（26 形态：space/rift/vent 三路 × scout/hauler/explorer/fighter/exotic 五角色，含 width/height/engine 颜色/nozzles/lights/性能参数）。
- 视觉面：飞船模型为 **Unbound 代码内程序生成**（GeoFrame 体系，资源包无 .geo.json）；`textures/ship/<form>.png` 是 3D 模型的 UV 纹理集（含 `_glowmask` 自发光层），**不能当侧视精灵直接用**。`ShipModel` 虽 public 但绑定其自定义 GeoFrame/entity 渲染管线，脱实体驱动未公开支持。

**方案定案**：
1. ⭐ 首发用「**样式参数驱动自绘**」：运行时经 `Ships.forms()` 抽取形态，样式参数（road/role/长宽比/引擎色/喷口数）读 ships.json，菜单内生成风格化剪影——引擎辉光/尾焰/尾迹颜色与长宽比严格对齐原船，达成「按已注册飞船随机抽取」语义；零高风险耦合。
2. 高保真原装渲染（真 3D 原装 ShipModel/ShipRenderer）归二期「隐形维度」方案（与 §68 补充 2 二期方案合并评估）。
3. **低频率刷新**：抽取结果 + 时间戳持久化（实装：客户端配置/本地存档；概念稿：localStorage），低于刷新周期沿用同一艘——默认每次游戏会话抽取一次，进主菜单期间固定不换；刷新周期可配置。手动重摇仅作演示入口。

**概念稿已更新**：`etbw4_uistyle/ui_concept_draft.html` 飞船池替换为 space 系 10 种真实注册样式（swift/bumblebee/albatross/hornet/lens/crown_sail/wayfarer/trophy×3），尾焰多喷口+颜色/船体长宽比按 ships.json 数据驱动，含低频率刷新演示（30 分钟周期 + localStorage）。

### §68 补充 4：暂停 UI 实时玩家模型 + 科幻背景层（2026-11-26 补充定案）

- **用户补充**：暂停 UI 重做可参考 Slate——画面中**实时渲染玩家当前模型**（皮肤/盔甲/姿势原装），并可在**模型背后叠加一层充满科幻空间感的专属背景区域**。
- **可行性核实**：原版自带 GUI 实体渲染技术 `InventoryScreen.renderEntityInInventory`（创造背包/统计界面在用）——PauseScreen 自定义 render 直接复用即可，**无需伪造世界上下文**，风险低；Slate 同款思路但完全自研实现。
- **背景层**：模型身后专属科幻背景区域（深空渐变 + 网格地平线 + 定向辉光 + 星点），与主菜单星景层**共用绘制核心**（fancyUI 统一星景渲染器的一部分）。
- **布局**：按钮侧列（返回游戏/设置/保存退出）+ 玩家模型主视觉居中，悬停/选中动画沿用 fancyUI 无缝衔接通用原则。
- **概念稿已更新**：新增「暂停界面 · 重做」演示卡——Canvas 实时绘制 2.5D 方块玩家模型（缓慢自转 + 呼吸浮动 + 脚下辉光环）+ 科幻背景层（网格地平线透视纵线漂移 + 定向辉光 + 星点 + 全息框角标），旁置侧列按钮 mock。

### §68 补充 5：按钮区域「全息棱角底图」通用样式定案（2026-11-26）

- **用户定案**：各界面按钮区域保留一块**科技感底图**——浅蓝色棱角切边 + 全息投影风格纹理的**透明底图**；主菜单与暂停 UI 都可以用。
- **样式构成（概念稿已实装为 CSS 等效）**：
  - **棱角切边**：clip-path 六边形切角（左上/右下切角，主按钮 9px、图标 7px）——浅蓝描边（rgba(127,216,255,.30)）+ 主按钮左缘 3px 加重竖条；
  - **全息纹理**：横向 1px/4px 扫描线 + 纵向 1px/6px 网格纹（低透明度浅蓝叠加）+ 135° 浅蓝→深色斜向渐变，整体透明底（不遮星空/场景）；
  - **细节**：主按钮右上角切角亮线角标；悬停反馈用**内发光**（clip-path 会裁掉外阴影）；
- **实装映射（MC GL 侧）**：透明底 = 九宫格半透明纹理（或纯色+shader 扫描线动画）；棱角 = 纹理自带切角 alpha 或逐顶点扇形描边；悬停内发光 = RenderType 光晕层。作为 fancyUI 通用按钮基类（主菜单 mm-btn / 暂停 UI / 终端行 / 弹窗按钮共用）。
- **概念稿已更新**：主菜单左侧按钮、右下图标按钮、重摇按钮、暂停界面侧列按钮全部换装全息棱角底图。

### §68 补充 6：弹窗动画统一 + 半透明面板 + 四边形全息进度条（2026-11-26）

- **用户定案**：
  1. 全部弹窗加**全息面板式打开/关闭动画**（Slate 那种弹窗动画风格）——概念稿已有 `holo-open/ holo-close`（亮度闪白 → 缩放展开 → 扫描线扫过 / 反向收拢），确立为 fancyUI **通用弹窗动画基类**，所有 Screen 弹窗复用同一套；
  2. 弹窗面板**半透明**：面板底透明度降至 ~.6 并加 backdrop 毛玻璃（blur+饱和）——背后的星空/游戏场景透出来，全息感更强；
  3. **进度条采用四边形**（平行四边形切角，与按钮棱角语言一致）；
  4. 进度条**全站复用同一款样式**——以「进度弹窗的倒计时进度条」为准：浅蓝 45° 斜纹填充 + 辉光 + 流光扫过动画 + 平行四边形外框，倒计时/任务进度/加载进度全部同款。
- **概念稿已实装**：`.pbar` 通用组件（clip-path 平行四边形 + 斜纹填充 + psheen 流光）+ `.plabel` 标签行；演示位——「多人联机」弹窗的对局邀请倒计时（42s 实时递减）、「任务·进度」弹窗的关卡目标/NPC 委托双进度条。
- **实装映射（MC GL 侧）**：进度条 = 九宫格边框 + shader 斜纹填充（UV 随进度滚动）；弹窗动画 = Screen open/close 时 PoseStack 缩放 + RenderType 亮度叠加 + 扫描线贴图动画；半透明 = 面板背景 RenderType 半透明 + 背景模糊（可选，性能允许时）。

### §68 补充 7：加载转场——主菜单场景无缝镜头演出（2026-11-23 记录定案）

**用户定案（后续目标）**：加载动画复用主菜单场景做无缝镜头转场——
1. 加载区块界面下：固定一个**飞船入镜**；
2. 镜头**无缝转移到飞船内部**（内舱视角）；
3. 缓缓开始**轻微震动**；
4. 复用 **Unbound 的跃迁动画特效**（**非真实跃迁，仅持续特效渲染**）直到加载完成；
5. 加载完成后用**独立画面直接接管原版加载界面**，**屏幕渐白**；
6. 等待加载完成后**无缝衔接到存档内部**（存档内白幕淡出）。

**可行性核实（反编译 Unbound 0.16.2）**：
- 原版加载界面 = `LevelLoadingScreen` / `ReceivingLevelScreen`（Screen 子类）——mixin 替换其 render 或经 ScreenEvent.Opening 换成 fancyUI 自绘 overlay，标准做法、低风险。
- **跃迁特效两条通道**：
  - ⭐ 值得验证：`StarJump`（public class）的 **`demo(StarPlace, StarPlace, boolean, float, boolean)` / `stopDemo()` 为 public static**，且 `StarPlace` 是 **public record**（公开构造器）——跃迁演出（SKY_MARKS/ZOOM/RETICLE/READOUTS）可能可经 demo 模式脱离真实航行驱动；需验证 `overlay(GuiGraphics, Ui$View)` 上下文与参数可构造性。
  - 保底：**自研星轨拉伸**（star streak，纯代码径向线段加速 + 中心辉光，零耦合）——概念稿演示卡即此实现；另可自写 post_effect JSON 引用 unbound flight_jump 的 shader 文件（其 Params uniform 绑定 unbound:flight 数据源，直接复用 JSON 不可行）。
- 镜头转移/震动全在 fancyUI 自有虚拟相机内（主菜单星景层同一套）：推近 = 相机参数插值（无缝衔接原则），震动 = 相机偏移噪声。
- **时序要点**：加载期间世界尚未就绪，全程用主菜单虚拟场景渲染（正是「复用主菜单场景」的本意）；接管原版加载界面 → 渐白 → 进入存档后白幕淡出（客户端 level join 事件触发）。

**概念稿已实装**：「加载转场」演示卡——点击「▶ 播放加载转场」播放五阶段时间轴：飞船入镜 → 镜头推入内舱（暗角收敛）→ 内舱 HUD + 星轨跃迁加速 + 轻微震动 → 渐白 → 「世界加载完成 · 无缝衔接存档」（10 秒自动复位，可重复播放）。

### §68 补充 8：加载收尾细化——存档内 UI 显出 + 成就框式加载条（2026-11-27）

- **用户定案**：
  1. 白幕在存档内**淡出完毕后，存档内 UI 显示出来**（准星/快捷栏/HUD 随白幕淡出同步显现）；
  2. 加载条改用**成就框倒计时同款进度条样式**——深色框底 + 双层描边（外亮内暗 bevel，成就 toast 框语言）+ 内部全息斜纹填充；
  3. 加载条位置：**正中心的底部**（底部 HUD 条带中央）；
  4. 进度条**伸缩过渡动画**：界面显示/隐藏时**左右两侧拉长/收缩**（scaleX 中心缩放）——作为所有进度条显示/隐藏的额外过渡动画，与位移/透明度动画叠加使用。
- **概念稿已实装**：
  - 加载转场时间轴更新：③ 跃迁段底部中央出现成就框式加载条（0.5s 左右拉长入，百分比实时增长）→ ④ 渐白 → ⑤ 白幕 0.8s 淡出透出存档场景（地形剪影 + 准星 + 快捷栏 + 经验条），加载条 0.4s 左右收缩消失，最终「已进入存档 · 界面 UI 显示」。
  - 通用 `.pbar` 组件加 `scaleX(0)→show→scaleX(1)` 伸缩过渡（0.55s 缓动，中心缩放）；弹窗打开时进度条依次错峰拉长（140ms + 180ms/条）。
- **实装映射（MC GL 侧）**：伸缩 = PoseStack scale 插值（X 轴中心缩放）或顶点位移动画；成就框 = 九宫格贴图（深色框底 + bevel 描边），填充层 = shader 斜纹 + 辉光端点；存档内 UI 显出 = HUD 元素随白幕 alpha 依次 fade-in（可加轻微上移）。

### §68 补充 9：入档 CG 锁操作——白幕完全渐隐后才解锁/显示 UI（2026-11-27）

- **用户定案**：进入存档后，**白幕完全渐隐之后才解锁操作/显示 UI**——类 CG 画面的短暂操作锁定（约 1 秒白幕渐隐期间），完全渐隐后恢复操作并显示游戏 UI。
- **时间轴细化**：白幕 0.8s 渐隐期间——世界画面透出但**不显示任何游戏 UI（准星/快捷栏/HUD 全部隐藏）**、输入锁定（类 CG）；完全渐隐后 → 操作解锁 + UI 快速淡入（0.25s）。
- **概念稿已实装**：加载转场阶段 ⑤ 拆为「⑤ 白幕渐隐 · 操作锁定（类 CG）」与「⑥ 操作解锁 · UI 显示」——渐隐期间仅世界画面 + 状态提示「· CG 演出 — 操作锁定中 ·」（白幕之上可见），9.3s 后准星/快捷栏/经验条整体淡入 +「✔ 操作已解锁 · UI 已显示」。
- **实装映射（MC 侧）**：锁定 = 客户端入档后短窗口屏蔽输入（KeyMapping/鼠标事件拦截或 InputEvent 拦截 + 关闭 HUD overlay 渲染开关）；解锁触发 = 白幕 overlay alpha 归零事件回调（而非固定时长，防帧率波动导致半截 UI）；可选加「点击跳过」快速结束锁定。

### §68 补充 10：主菜单按钮回归原版 + 退出确认弹窗（2026-11-27）

- **用户定案**：
  1. 整合包主菜单按钮 = **原版入口**（单人游戏/多人联机/模组列表/退出游戏）——小游戏系统是**存档内**提供的，与主菜单无关联，主菜单不放小游戏/任务入口；
  2. **保留退出确认弹窗**（删除世界/退出时确认）——Slate 类似风格，**复用同一套全息展开/收拢动画**；
  3. **按钮纹理默认全部复用**透明平行四边形 + 网格纹路的科幻全息样式（主菜单/暂停 UI/弹窗按钮统一）；
  4. **删除世界/退出确认按钮每次打开时初始禁用 1 秒**（防误触），倒计时结束后恢复可点。
- **概念稿已实装**：主菜单按钮组改为原版四项；「退出游戏」打开退出确认弹窗——全息展开动画 + 确认按钮禁用 1 秒倒计时（「确认退出 (1.0s)」逐 0.1s 递减后恢复）；新增 `.qbtn` 弹窗按钮样式（复用全息底图，danger 红色变体，disabled 半透明+禁用光标）；存档内系统进度条预览移入「单人游戏」弹窗。
- **实装映射（MC 侧）**：确认禁用 = 弹窗 open 时 `active=false` 计时 1s（20 tick）恢复，每次打开重置；退出确认/删除世界确认共用同一弹窗基类与按钮样式；接原版 QuitButton / ConfirmScreen 逻辑替换。

### §68 补充 11：主菜单「继续游戏」入口（2026-11-27）

- **用户定案**：主菜单额外保留**继续游戏**按钮——直接继续上一次游玩的存档（快速入档入口），置于按钮列首位。
- **行为**：有存档记录时显示上次存档摘要（存档名/游玩时长/上次退出位置），点击后走**同一套加载转场演出**（飞船入镜→内舱跃迁→渐白→入档锁定→解锁）；**无存档记录时按钮置灰**（首次启动）。
- **实装映射（MC 侧）**：上次存档记录 = 客户端本地 `latest_save`（level.dat 最后退出时间/名称/维度摘要）；置灰 = 记录为空时 active=false + 原因 tooltip；进入路径复用 `LevelStorageSource.loadLevel` 直连 + fancyUI 加载转场接管。
- **概念稿已实装**：按钮列首位「01 继续游戏」+ 弹窗展示上次存档摘要 mock。

### §68 补充 12：继续游戏置灰规则 + 右下角快捷链接组（2026-11-27）

- **继续游戏置灰规则补全**：上次存档记录中的**原存档被删除后 → 立即清空记录并置灰**（不激活、不可点击 + 原因 Tooltip「原存档已删除」）；首次启动无记录 → 同样置灰（Tooltip「暂无游玩记录」）。检测时机 = 主菜单每次初始化时校验记录指向的存档目录是否仍存在（`LevelStorageSource` 列表比对），不存在即清 `latest_save` 并刷新按钮态。
- **设置齿轮悬停**：除无缝旋转动画外，Tooltip 显示**原版选项按钮文本**（「选项…」/ Options…）——齿轮即原版选项入口。
- **右下角快捷链接组（预留）**：与齿轮/帮助同处一组，全部复用全息棱角底图 + Tooltip：
  1. **QQ 官方群**：MC寻光勇士们的集结地（官方讨论群）—— https://qm.qq.com/q/2RGBtlZPjW（已就位）；
  2. **哔哩哔哩**：MC星辰之枫233 的个人空间 —— https://bili2233.cn/vPIbeeI（已就位）；
  3. **MC百科资料发布页**：暂无四代发布页——按钮预留置灰态（Tooltip「筹备中，链接待补」），发布后填链接即激活。
- **概念稿已实装**：右下角新增三枚快捷图标（QQ 气泡 / B站 TV / 百科书本，百科态置灰），悬停 Tooltip；齿轮 Tooltip 改为原版「选项…」文本 + 保留动画说明；「继续游戏」弹窗补全置灰规则说明。
- **实装映射（MC 侧）**：快捷链接 = ClickEvent OPEN_URL 的按钮（外链浏览器打开）；置灰 = disabled + Tooltip 组件；存档删除监听可加 `LevelStorageSource` 目录校验 + 文件系统监听（可选）。

### §68 补充 13：创建世界/添加服务器 = 飞船终端画面（跃迁特效仅在加载时）（2026-11-27）

- **用户定案**：创建世界 / 添加服务器 / 单人·多人加入世界等界面**通用复用**同一种背景画面——镜头过渡到**飞船驾驶舱内**，过程如同**玩家在操纵飞船终端**填写表单；世界加载过程 = **开始跃迁**。多人单人加入世界时的背景画面同理。
- **关键细化**：平常镜头只过渡到飞船驾驶舱空间，**不放跃迁特效**（舷窗星点缓慢漂移的常态）；**只有世界正式开始加载时**（点确认创建/加入）才有**持续跃迁特效**。
- **统一视觉链**：主菜单星景 →（点单人/多人/创建/添加服务器）镜头推入驾驶舱 → 终端画面（常态）→（确认）跃迁特效 + 成就框加载条 → 渐白 → 入档锁定 → 解锁 UI。主菜单与各界面共用同一虚拟相机与星景层，界面切换 = 相机状态机转移。
- **概念稿已实装**：「飞船终端画面」演示卡——常态：舷窗星点漂移 + 创建世界表单 mock（世界名称/游戏模式/难度），无任何跃迁特效；点「▶ 创建世界（确认 → 开始跃迁）」→ 星轨拉伸加速 + 轻微震动 + 底部成就框加载条（伸缩入）→ 渐白 →「已进入存档」复位（约 7 秒，可重复）。
- **实装映射（MC 侧）**：CreateWorldScreen / AddServerScreen(编辑服务器) / JoinServer 等 Screen 的背景渲染层替换为 fancyUI 驾驶舱画面（mixin render 背景 / ScreenEvent）；确认按钮触发时切换虚拟相机状态机至跃迁态并接管加载 overlay；跃迁态复用 §68 补充 7 的跃迁通道（StarJump.demo 验证或自研星轨拉伸）。

### §68 实装 1：fancyUI 主菜单 + 过渡动画基础架构（etbw4_uistyle 1.0.7 → 1.1.0，2026-11-27）

**备份**：旧版整体备份至 `etbw4-mods/etbw4_uistyle_backup_20261127/`（1.0.7 全量）。

**新增包 `sfmod.etbw4.fancyuistyle.menu`（主菜单星景架构）**：
- `MenuLayouts`：星景构图表——五天体（寒涡/萨莱娅/森勒尔/比邻星b/毒蚀星）相对位置/尺寸/三段配色/环带/辉光、Catmull-Rom 航线、Unbound space 航道 10 飞船样式池（id/引擎色/宽度权重）、昴星团蓝深空底三色、星云斑表。展示层 ≠ 注册数据。
- `MenuSceneRenderer`：纯 GL 绘制核心（零 world 依赖）——深空渐变 → 星云辉光（TRIANGLE_FAN 径向渐变）→ 230 星点闪烁 → 天体（同心环球体+弦宽精确裁剪条纹+晨昏暗弧楔形+环带前后半）→ 巡航飞船（billboard 贴片+引擎色尾焰渐变+尾迹）。API 已对齐 1.21.1：`Tesselator.begin()` 直返 BufferBuilder、`addVertex(Matrix4f,…)`、`setColor(ARGB)`、`BufferUploader.drawWithShader(build())`。
- `ShipCruiser`：随机飞船低频刷新——抽取结果+时间戳持久化（`config/etbw4_uistyle_menu_ship.json`），低于刷新周期（配置分钟数）沿用同一艘；Catmull-Rom 航线采样（帧率无关参数化 u）。
- `VirtualCamera`：相机状态机（MENU/COCKPIT/WARP）+「无缝衔接」approach 插值（固定速率逼近最新目标，不瞬切不重播）；主菜单当前消费 pan/zoom/shake，COCKPIT/WARP 后续接线。

**新增包 `…transition`（界面过渡动画架构）**：
- `ScreenTransitionManager`：NeoForge `ScreenEvent.Opening` 登记打开时刻 → 全息展开动画（缩放 0.72→1 easeOutQuad + 亮度闪白叠层衰减）；WeakHashMap 状态 + 定期清扫；关闭动画留待接线（需拦截 Screen 移除时机）。

**Mixin（客户端 2 个，均带降级安全网）**：
- `TitleScreenMixin`：`renderPanorama` HEAD 拦截 → MenuSceneRenderer 替换原版全景图（logo/按钮/标语原版元素全保留）；异常/开关关闭时放行原版（绝不让主菜单黑屏）。
- `ScreenMixin`：通用 `Screen.render` HEAD 推栈缩放 / RETURN 弹栈+闪白——所有 Screen 生效，异常时立即弹栈防 PoseStack 失衡。

**配置新增（UIStyleClientConfig）**：`menu_scene_enabled` / `menu_ship_refresh_minutes`(30) / `menu_ship_trail_enabled` / `screen_transition_anim` / `screen_transition_open_ticks`(9)。

**构建**：build.gradle 版本 1.1.0 + 补仓库重定向块（首次在线解析依赖图，aliyun/forgecdn 镜像可达）；mods.toml 描述更新；mixins.json 注册 2 个新 mixin。`gradle compileJava`/`jar`/`releaseJar` 全通过，产物 `etbw4_uistyle-1.1.0.jar`。

**后续接线（按 §68 规划推进）**：① 主菜单布局重排（按钮左侧/右下图标组/自定义 logo 绘制）；② Unbound Atlases.celestials() 装饰直取；③ 齿轮无缝动画 UI 化；④ 驾驶舱/跃迁状态机接线（创建世界/加载转场）；⑤ 关闭动画拦截。

---
## §69 崩溃修复：mixins.json 子包路径错误（14048 → 14049，2026-11-27）

- **现象**：玩家端启动即崩。FML 报「Mod etbw4_core requires unbound 0.15 or above; Currently, unbound is not installed」——但 latest.log 显示 Unbound 0.16.2 实际已加载，该依赖提示是误导（模组初始化失败后依赖上下文被连坐）。
- **真实根因**：`Mixin prepare for mod etbw4_core failed: The specified mixin 'sfmod.etbw4.core.mixin.UnboundSkiesAccessor' was not found`——`etbw4_core.mixins.json` 的 client 列表写了裸名 `UnboundSkiesAccessor`，而类实际在子包 `sfmod/etbw4/core/mixin/client/` 下，Mixin 按配置包根解析为 `mixin.UnboundSkiesAccessor` → ClassNotFoundException → Mixin prepare 阶段 FATAL → 模组加载崩。
- **修复**：json 条目改为 `"client.UnboundSkiesAccessor"`（子包相对路径），版本 14048 → **14049**，重新打包验证（jar 内 mixins.json 已确认写入正确）。
- **教训**：mixins.json 子包条目必须带子包前缀（`client.X`），裸名只解析配置包根。

---
## §78 磁场机制设定基线：六颗虚构星球天然磁场倍率（server 配置，2026-11-28）

用户定案：磁场供能机制**后期再做**，本轮只把六颗虚构星球的磁场设定固化成数据；机器/配方/配方解锁一律不动工。

- **通道选择（答疑结论）**：磁场倍率属“作弊级/机制级配置”，走 **NeoForge SERVER 配置**（`Etbw4Config.SPEC`，`ModConfig.Type.SERVER`，产物 `config/etbw4_core-server.toml`）——沿用 §37 既定规律“机制=server 配置 + 作弊指令 / 视觉=全局配置 + 非作弊指令”。**不走数据包**：Unbound 附属 JSON 目录文档明言不支持数据包、且无“磁场”目录；原版 `data/` 只管维度/配方/战利品表等固定槽位、无通用数值表。**不走自研 config/etbw4/*.json**（那是关卡/任务配置）。
- **数据源**：`Etbw4Config` 新增 6 个 `DoubleValue`（`planet_fields.<path>`，范围 0–128），按维度完整 id `etbw4:<path>` 由 `fieldMultiplier(ResourceLocation)` 查询；**未列维度（含主世界/霜原星/木卫六等）一律 0 = 无磁场、不产电**。倍率用连续 Double 而非离散等级（3.8/1.8 装不进等级枚举）。
- **六颗星球倍率（用户给定）**：

| 星球 | 维度 id | 倍率 | 来源设定 |
|---|---|---|---|
| 寒涡星 | `etbw4:cryora` | 3.8× | 自身无原生磁场，蹭森勒尔（Senleer，**冰巨星**，近天王星/海王星一档）天然磁层，轨道距离适中；木星更热、质量达 ~8 倍即近褐矮星门槛，故母星改冰巨星、倍率由 6.5× 下调至 3.8× |
| 灼焰星 | `etbw4:kausia` | 0 | 无 |
| 毒蚀星 | `etbw4:brotia` | 4× | 天然磁场 |
| 蜜渊星 | `etbw4:melabyss` | 0 | 无 |
| 萨莱娅 | `etbw4:saleia` | 1.8× | 天然磁场 |
| 奥森利斯 | `etbw4:orsonlis` | 3× | 人造卫星自带磁场发生器 = 人造级磁场，非星球原生 |

- **物理依据（答疑）**：静态磁场不发电，须导体切割磁感线/磁通变化；磁场是能量转换中介而非能源。真实“天然磁生电”（木卫一被木星感应出百万安培、地球极光）能量来自木星自转/太阳风。无磁场星球照样可用光伏/核电池（毅力号在火星即如此）。Unbound 原版无磁场供电机制，磁力护盾只是用磁场当干扰源。
- **后期机器草案（未实施）**：新增“天然取能器”后期机器，仅磁场倍率 >0 的维度产电，功率随倍率线性放大（1.8×→3.8×）；原“磁场发生器”保留科学供电路线（恒星/风力/燃煤），与蹭天然磁场互补。设定文本用“提取行星自转/恒星风能量，磁场为耦合介质”保证能量守恒自洽。
- 编译：`gradle compileJava` 通过（仅 Etbw4Config.java 改动，未出包）。

---
## §81 NPC 任务注册主体迁 core + 统一任务类型注册表框架（2026-11-28）

用户定案（本轮）：NPC 任务表/注册主体归 core（「npc 任务表是主模组实现」），minigame 只提供 minigame 任务类型、作为 core 整体注册表的附加类型；配置即类型下的接口、参数挂在注册类型中、与其他任务共用一套逻辑（对标 FTB Quests 的 task type 追加逻辑，差异=绑 Unbound NPC + 对话分支）。用户三条收敛：①quest_goals.json 保留、minigame 目标按 id 调用，现有快捷方式不动，调试稳定后再彻底内联迁移；②NPC 对话分支后做，本轮只搭注册表留接口；③core 磁场机制仍不动工。用户给 minigame 定位：**既是附属模组，又是四代核心的 API 开发库**（core-api.jar 即此意义的产物）。

- **架构（依赖方向 minigame → core 单向）**：
  - core 新增 `sfmod.etbw4.core.quest` 包：
    - `QuestGoalType` / `QuestRewardType`：目标/奖励类型注册表，各暴露 `Factory` 函数式接口（JSON + AddonContext → NativeQuestGoal/Reward，返回 null=跳过）。`registerBuiltins()` 注册内置类型——目标：bring/have/slay/key/counted/deliver；奖励：item/xp/learn/discount/goods + 自研 stellar_coin（SC 存档余额，走 GalaxyCoin.grant）。`create(json,ctx)` 按 type 分发、容错。
    - `QuestTypeProvider`：SPI 接口，附属模组实现它追加类型（`provide()`）。
    - `NpcQuestRegistry`：注册主体（从 minigame 的 UnifiedQuestAddon 迁入）——读 `config/etbw4/npcs_goal.json`（缺席写示例模板）、逐条解析 goals/rewards 交注册表构造、经 `Natives.addQuest(ctx,...)` 注册；单条失败跳过+日志汇总。启动顺序：bootstrap 内置类型 → 反射加载已知 provider → 解析注册。
    - `QuestAddon implements UnboundAddon`：core 的注册入口，与 Etbw4UnboundAddon 并列；反编译确认 `Addons.load()` 对每个 addon 实例都构造 ctx 调 register（namespace 去重只在后续 AddonData 阶段），故多 addon 共存安全。
    - `QuestJsonUtils`：包内 JSON 防御式取值工具。
  - minigame：删除 `UnifiedQuestAddon`（不再自持注册主体），新增 `MinigameQuestTypes implements QuestTypeProvider`——只注册 `minigame` 目标类型，内部按 goal id 调 `QuestGoalConfig.asUnboundGoal`（quest_goals.json 保留、id 调用）。core 注册主体用字符串反射 `Class.forName("sfmod.etbw4.minigames.quest.MinigameQuestTypes")` 软依赖加载（core 不编译期依赖 minigame，未安装静默跳过）。
  - **时序约束**（反编译 `Addons.open(ctx)` / `Natives.addQuest` 认定）：`Natives.addQuest` 只能在 addon 自己的 register(ctx) 内同步调用（open 强制校验 current==传入 ctx）；addon register 顺序不可控 → 故由 core 主体主动 bootstrap+拉 provider，不依赖 minigame addon 先跑。
- **core-api.jar 重打包**：从 14052 编译产物重打包 `quest` + `economy` + `comm` 三包（26 class，含新的 quest 框架），覆盖 `etbw4-minigame/libs/etbw4-core-api.jar`，供 minigame 编译期实现 SPI。
- **编译**：core / minigame 双侧 `gradle compileJava` 均通过；本轮**未出包**（用户要求先记录+搭框架）。
- **待续（明确不做）**：NPC 对话分支（quest_done/quest 条件对话）留接口、后期做；quest_goals.json 参数内联进 npcs_goal.json 的彻底迁移、core 磁场机器——均待用户后续定案。

---
## §85 Unbound 环境数据格式补录进开发文档（2026-11-28）

> 承接天空双轨（§57b/§57f/§72）与维度链（§59）讨论：用户问"unbound 的天空在 data/id/environment 配置"这条在官方文档哪里；核实官方附属开发文档（`zh/docs/addons/`）与官方维基均**不含**此格式（维基为玩家向），GitHub 仓库需认证无法直取。故按用户示定把已知功能补进文档。

- **结论链**：地表星球天空 = Unbound `environment/dimension/<id>.json`（静态属性）+ `timeline/<id>.json`（随时间轨道），属**本体数据格式**（`ResourceManager` 读取，可用数据包，无需 API）；`api.sky`（文档§99）是望远镜观测表、与地表天穹隔离；默认 `legacy_sky_profiles=false` 走此轨，自研 `Etbw4SkyProfile` 为 legacy 第二轨。
- **反编译 0.16.2 核实**（`me.moltea.unbound.mc.env.EnvData`/`Env`/`registry.ModAttributes`）：
  - 三目录 `environment/dimension`、`environment/biome`、`timeline`；dimension record = `attributes`+`timelines`，timeline record = `period_ticks`+`tracks`。
  - track = `keyframes`(`ticks` 绝对时刻 + `value`，按 `floorMod(t,period)` 取模定位)/`modifier`/`ease`；modifier 全集 `override|multiply|add|subtract|maximum|minimum`；ease=`cubic_bezier[x1,y1,x2,y2]`。
  - 属性 key 共 26：`minecraft:visual/*`17 + `minecraft:gameplay/*`2 + `unbound:gameplay/*`4 + `unbound:weather/*`3；值 kind = NUMBER/FLAG/RGB/ARGB。
  - 本地文件里的 `clock`/`default_clock`/`_comment`/`_hint` 不在 record 组件中、运行时不参与采样（无害冗余字段）。
- **落地**：`/workspace/Unbound附属开发文档.md` 新增「环境数据表：environment / timeline（官方未收录·实测补录）」节（§613 之后），并同步副本 `/workspace/Unbound维基本地版/附属开发-Unbound附属API文档.md`，两份 diff 一致。

---
## §86 GitHub issue #50 官方回复 + 深空星图轨道参数考证（2026-11-29）

> 承接 §78/§80 磁场发电建议的来源 issue：用户在 `moltea/unbound_issues#50`（标题「(2026-11-28) New content ideas」，发起人 StarmapleFantasyTeam）提的新天体（妊神星/塞德娜/南门二）与「发电设备按磁场环境判定可用性」建议，**官方回复「我会记下来的」**（用户 11-29 转述；GitHub 评论区动态渲染，工具未抓到原文，按用户转述记录）。结论：磁场发电属官方 backlog 建议，Unbound 本体短期不会落地，etbw4 自研磁场方案无需等官方。

- **深空星图 `api.space` 轨道参数全表**（反编译 0.16.2 `SpaceBodySpec`/`SpaceMap`/`SpaceSky` 实证）：
  - 位置/轨道 setter：`orbit(radius, angle)`、`around(host, distance, angle, rise)`、`at(Vec3)`；外观 `size/radius`、`look(tilt,day,haze,glint)`、`chart`、`rings(inner,outer,chart,opacity)`；交互 `name/discovery/lands/passage/opensWith/kind/in`。
  - **不支持**：x/y 离心率、公转速度/周期、轨道倾角（无任何对应字段）；轨道是**正圆 + 静态摆位**，不是运行的太阳系模拟。
- **无公转**：`SpaceMap` 全天体 `static final`，`static{}` 一次性构造；`Body.center` 是 `private final Vec3` 只有 getter，无 tick/update；`onOrbit(r,angle,y)` 算一次存死。`day` 只驱动球体自转不改位置。
- **`rise` = 官方的"静态倾角替代"**：`Space.addBody` 中 `around()` 的 center = `host.center + Vec3(cos(angle)·dist, rise, sin(angle)·dist)`，rise 填进 y；`SpaceSky.buildBodies` 用完整三维 `center.subtract(eye)` 投影天球（`sphere()` 读 x/y/z），故 rise 直接决定天体在玩家天穹的仰角——视觉上就是把天体挪出黄道面，等同"倾斜轨道"的静态快照。官方太阳系冥王星/谷神星等倾斜矮行星即靠非零 rise 实现，而非倾角字段。判定：不是真轨道面旋转，但在静态摆位模型下 rise 就是唯一的离面/倾角表现手段。
- **星图 UI 与 3D 场景区分**：`SystemMapScreen.frame()` 只取 `center().x/.z`（俯视投影，丢弃 y）；游戏内 3D 星际场景（`SpaceSky`，与 §82 主菜单复用同一套 Unbound 环境管线）才用完整 y。故 rise 的视觉效果只在 3D 场景可见，2D 星图看不到。
- **边界**：以上均为反编译 0.16.2 只读考证，未改任何代码；与"只依赖 public API、不 mixin 第三方内部类"定案一致。要真加轨道动力学（离心率/公转/倾角）属 invasive 改动，放弃；倾斜观感需求走主菜单自绘 3D 星景。

---
## §87 三连崩溃修复：mixin target 校验 ×2 + addon 构造器 + 0.4.1 源码恢复（2026-11-29）

> 用户实测三次崩溃（11-27 09:28 / 11-29 10:57 / 11-29 11:16，报告均为 1.21.1 NeoForge 21.1.267/268 + PCL）。三案根因不同、全部修复。

- **crash1（11-27，etbw4_core 14048）**：`etbw4_core.mixins.json` 声明 `"UnboundSkiesAccessor"` 未带 `client.` 前缀，但类实际在 `mixin.client` 子包 → Mixin prepare `ClassNotFoundException`；fml 报告显示的 "requires unbound not installed" 是误导呈现（unbound 0.16.2 实际在 mods）。**14053 已修**（json 改 `"client.UnboundSkiesAccessor"`），无需再动。
- **crash3（11-29 10:57，etbw4_uistyle 1.2.7）**：`GenericMessageScreenMixin` 注入 `@Inject(method="render")`，但 **1.21.1 `GenericMessageScreen` 无自身 render**（继承 Screen.render）→ apply 阶段 "could not find any targets matching 'render'" 崩溃。修复：画框逻辑迁移至 `ScreenMixin`（挂 `Screen.render` RETURN + `(Object)this instanceof GenericMessageScreen` 过滤，顺带保证绘制在 endPose 弹栈之后，框自持展开动画）；`GenericMessageScreenMixin` 仅保留 `renderBackground` 接管（该方法目标类确有声明 ✓）。
- **连带排查出第四隐患**：`PauseScreenMixin` 注入 `@Inject(method="mouseClicked")`——1.21.1 **PauseScreen/Screen/AbstractContainerEventHandler 均未声明 mouseClicked**（仅 `GuiEventListener` 接口 default，ContainerEventHandler 覆写为 default）。一旦用户暂停游戏必然同型崩溃。修复：mixin 直接**向 PauseScreen 添加实例方法** `@Unique public boolean mouseClicked(...)`（覆写接口 default + 手写 children 路由复刻含 setDragging），不再依赖 target 校验。
- **crash2（11-29 11:16，unbound 0.17.0）**：`NeoForgePlatform.create` 反射实例化 addon 要求 public 无参构造器，`UnifiedQuestAddon` 构造器为 private → `IllegalAccessException` → `IllegalStateException: needs a public no-argument constructor` 崩溃。
- **0.4.1 源码恢复**：`UnifiedQuestAddon.java` 在源码精简打包时误删（quest 目录仅剩 MinigameQuestTypes）。用 CFR 0.152 自产物 jar 反编译恢复，手工清理 CFR 伪影（`CallSite` 误推断还原 `List<String>`、`Iterator` for-each 还原 `JsonElement`、删除人工桥内部类 `Natives` 改直接调用、unicode 转义还原中文），构造器 private → **public**，文件头注明恢复出处。`javap` 验证新 class 构造器 public ✓。
- **全 mixin 目标复核**（防第五次崩溃）：对 1.2.x 全部 mixin 注入目标逐一核对 1.21.1 sources——`Screen.render/renderBackground` ✓、`ConfirmScreen.render` ✓、`TitleScreen.renderPanorama` ✓、`WinScreen.renderBackground` ✓、`PauseScreen.render` ✓、`ToastComponent.addToast`/`Minecraft.setScreen`/`Camera`/`AdvancementToast` 字段 ✓。仅 GenericMessageScreen.render 与 PauseScreen.mouseClicked 两处非法，均已修。
- **产物**：`/workspace/etbw4-minigame_0.4.1_unified_quest.jar`（覆盖，构造器 public）；`/workspace/etbw4_uistyle-1.2.8_crashfix.jar`（uistyle 1.2.7→1.2.8）。etbw4 core 无改动（crash1 修复早已在 14053 内）。
- **注意事项**：用户已升 unbound **0.17.0**，本地编译依赖仍为 0.16.2——0.17 能识别 UnboundAddon 接口（crash2 崩在实例化而非接口解析），API 层面暂兼容；若 0.17 后续改 API 再跟进。测试顺序建议：装 1.2.8 + 0.4.1 覆盖版 → 主菜单创建世界（触发 GenericMessageScreen）→ 暂停游戏（验证 mouseClicked 添加）→ NPC 接任务（验证 addon 实例化）。

---
## §88 深空 chart 贴图 HTML 预览器 + 1.2.7 崩溃留档（2026-11-29）

- **星球贴图预览器**：`/workspace/planet_chart_previewer.html`（单文件、零依赖、内置三张现有 chart 作演示样本）。
  - 复刻 §79 转换链：上传 SE 展开图 → **LANCZOS 降采样压成 128×128**（JS 实现同构 LANCZOS3，含 alpha 预乘，修过一次反预乘除 255 导致全黑的 bug）→ 校验（正方形/四角不透明/水平接缝差）→ 导出可直接落位 `textures/space/<id>.png`。
  - 3D 球体预览复刻游戏观感：等距圆柱参数化（shape() 同构）+ **五档硬明暗 BRIGHTNESS=[0.16,0.55,0.85,1.0,1.1]**（paint() 复刻，阈值观感近似）+ 最近采样（128px 颗粒感）；拖动旋转/滚轮缩放/自转/上下翻转/光源方位角高度可调；**WebGL 优先、Canvas2D 逐像素光线球软件回退**（沙箱 Chromium 无 WebGL 亦可跑，已无头截图验证渲染正确）。
  - 用途：换星球贴图前先看整体球面观感（纯图片看不了整体），导出图直接进 jar。
  - **修复（用户手机实测黑球）**：原 WebGL 路径 `lookAt()` 把基向量 z 取成 target-eye 且 y 用 cross(x,z)，行列式 -1 左手系 → 背面剔除吃掉正面 → 球全黑（数学验证 det -1→+1）。修复：改标准右手系 lookAt（z=eye-target，x=cross(up,z)，y=cross(z,x)）；同时渲染器默认改为稳定的 Canvas2D 软件路径，WebGL 降为可选（URL 加 `?webgl=1`），双路径均已验证出球。
- **1.2.7 崩溃留档**：用户想保留可复现崩溃的版本投喂崩溃分析智能体（拟人化日志分析）。`/workspace/etbw4_uistyle-1.2.7_留档_含暂停崩溃BUG(勿修).jar` = 修复前原版（javap 确认含 `PauseScreenMixin.etbw4ui$rowClick`（mouseClicked 注入）与 `GenericMessageScreenMixin.etbw4ui$progressFrame`（render 注入）两个崩溃点）。正常游玩/分发仍用 1.2.8。

---
## §89 游戏内效果实时预览台（单文件 HTML）+ 设置/创建世界改造备忘（2026-11-29）

- **预览台产物**：`/workspace/etbw4_preview_hub.html`（单文件、零外部依赖、内嵌 6 张游戏实际贴图：title_logo / terminal_panel / stellar_coin + 三张深空 chart）。
  - 统一 Canvas2D 绘制引擎模拟 MC `GuiGraphics`（fill / outline / §颜色码分段文字 / 切角框 / 四角括号 / 扫描线 / 网格 / 分段进度条），8 个导航场景实时预览，**1:1 照源码坐标与 ARGB 配色**：
    1. 主菜单动态星景（§68/70/72/83）：昴星团蓝底 + 5 天体 + 航线虚线 + 巡航舰队（速度矢量转向）+ 玩家飞船固定构图 + logo + 左侧全息按钮 + 齿轮悬停定速插值；
    2. 进入世界过渡合并（§82/70c/68）：菜单运镜→独立底图+电路星流/电弧→HoloProgressBox 中心展开→驾驶舱 HUD，可重播；
    3. 暂停界面（§70）：左侧全息按钮逐行滑入 + 右侧玩家模型 0→1 渐显；
    4. 物品栏货币 HUD（§76）：terminal_panel 底图 + 9 格快捷栏 + 3 行背包 + 右上 SC 图标/千分位余额（0x7FD6FF）；
    5. 进阶通信终端双子页（§84）：橱窗页（9 格凭证槽菱形徽记 + 通讯录 + 50:1 兑换 + 储存槽 + 无效凭证红字软降级）+ 通信页滚动文本；
    6. 虚拟交易面板（§84 方案③）：货品行代价→结果/售罄置灰/剩余次数 + NPC 肖像 + 民族色条 + 点击购买；
    7. 全息成就 Toast（ProgressToastManager）：240×46 切角框 + 52 段进度条 + 队列 + 信号中断 + 锚点可调；
    8. 星球贴图预览（§79）：上传/三内置样本 → LANCZOS 128×128 → 等距圆柱球面化 + 五档硬明暗 + 拖动旋转（整合自 §88 预览器）。
  - 支持 `?scene=N` 直达；手机端（Canvas2D 软件渲染）与桌面均可跑；无头截图逐场景验证全通过。
- **用户备忘（后续再细化，本轮未开工）**：想把**设置界面**与**创建世界界面**也纳入重做（fancyUI 全面改造），但工程量很大、四代距前作内容仍有缺口，先记录规划备忘了事。将来动工时方向：沿用 §67 定案（参考 Slate UI 但代码完全自研），设置/创建世界屏走 ScreenBgRouter 星景+terminal_panel+电路底图 + 全息展开过渡；暂不影响当前预览台与已实装内容。

---
## §90 主菜单天体清单定案 + 卫星深度绑定 + 公转可行性研究（2026-11-29）

- **用户定案（六颗常规天体，主菜单同框）**：灼焰星(kausia) / 森勒尔(senleer) + 卫星寒涡星(cryora) / 毒蚀星(brotia) / 萨莱娅(saleia) + 卫星奥森利斯(orsonlis)。蜜渊星(melabyss) 移出常规，改为彩蛋天体（配置单独启用）。
  - 纠正前态：游戏内 `MenuPlanets` 原摆 saleia/cryora/brotia/melabyss/kausia/orsonlis 六颗——**缺森勒尔、蜜渊星误占常规位**；预览台更旧（5 颗，含"比邻星 b"）。两边均已对齐定案。
- **卫星深度绑定（游戏内 `MenuPlanets.Planet`）**：卫星不写死绝对坐标，改为 `hostId` 指向母行星 + 相对轨道参数（`orbitDist`/`orbitRise`/`orbitPhase`/`orbitPeriodS`）；`center(nowMs)` 每帧由母行星 `center()` 实时推算 → 母动子随、永远停在母行星旁边。寒涡星绑森勒尔（56 格）、奥森利斯绑萨莱娅（52 格），均在相机轨道核心区内。航线锚点用 `center(0)`（静态 t=0），避免飞船追着公转跑。mesh 槽位按 PLANETS 固定下标，彩蛋开关切换不错位。
- **公转可行性研究结论**：
  - **游戏内原生 `api.space`（SpaceMap/SpaceSky）做不到公转**——`SpaceMap.define` 是静态摆位，`onOrbit(r, angle, y)` 的 angle 是注册期常量、无逐帧推进钩子；`rise` 只是静态仰角替代，非真轨道倾角（§86 已证）。地表天空走 Unbound environment/timeline 亦与菜单星景无关。
  - **但本模组自绘的真 3D 天体层（`MenuPlanets.render`，自建写深度管线 + 每帧 CPU 重建 UV 球网格）可以纯渲染实现公转**：卫星中心每帧按 `nowMs/orbitPeriodS` 推进相位即可，与母行星中心叠加，成本极低。已内置 `orbitPeriodS`（主 200~240s），但**默认关闭**（`menu_planet_orbit=false`）——遵循用户"先基础重构、真实公转待定"：先把布局和绑定定死，动画开关留给用户后续启用，不抢先定死观感。
  - 预览台对应两个开关：`彩蛋·蜜渊星(menu_melabyss_easter)`、`卫星公转·实验(menu_planet_orbit)`，无头截图验证开关生效、公转位置随时间推进。
- **配置新增**（`UIStyleClientConfig`，均默认 false）：`menu_melabyss_easter`（彩蛋蜜渊星）、`menu_planet_orbit`（实验性卫星公转）。
- **产物**：`/workspace/etbw4_uistyle-1.2.9_planet_layout.jar`（1.2.8→1.2.9，本地 gradle 8.14.3 编译 BUILD SUCCESSFUL）+ 源码包 `etbw4_uistyle_src_1.2.9_planet_layout.zip`；预览台 `/workspace/etbw4_preview_hub.html` 场景 1 已同步（6 常规+卫星绑定+彩蛋开关）。core 无改动。

---
## §91 全屏互动流程预览台（手机可测）· 确认弹窗/分块设置/3D运镜（2026-11-29）

- **背景与定位**：用户云电脑时长有限、游戏内模组出错调试链条长，需要一个**手机端可完整跑通交互流程的"可运行规格演示"**——确认效果后再照此开工模组，把调试风险挡在云电脑之外。本轮**只做 HTML，不更模组**。
- **产物**：`/workspace/etbw4_fullscreen_preview.html`（单文件、零依赖、内嵌 6 张游戏贴图、全屏画面内点击、触控友好、横竖屏 letterbox 自适应）。复用原 1:1 预览台（保留不动）的贴图与绘制原语。
- **状态机（画面内点击，非选项卡）**：主菜单 → 存档选择 → 3D 运镜过场 → 驾驶舱内部视角 → 暂停 → 分块设置；`Esc` 返回/暂停、`R` 回主菜单、`空格` 跳过过场、`1~6` 快速跳屏。即时模式热区（每帧重建 + 命中检测），坐标换算已验证横竖屏手机 tap 精确命中。
- **全息按钮样式**：所有画面按钮统一自研半透明平行四边形（切角）+ 全息投影辉光 + 顶边高亮 + 扫描线 + 四角括号，替换原版矩形按钮；hover/active/禁用态齐备。
- **确认弹窗 + 防误触**（参考 Slate）：
  - 退出游戏 / 退出存档到标题：普通全息风格确认框；取消不执行。
  - 删除存档：**红色高危主题**（红框/红标题/⚠图标/红底），与常规明确区分。
  - **1 秒安全锁定**：弹窗打开后确认按钮禁用、倒计时 + 进度条显示，1 秒后才启用可点；冷却期内点击画面任意处会重置锁定（每次点击后重新等 1 秒），彻底防误触。
- **分块设置页**：左侧标签卡按钮列（画面/音频/控制/游戏/关于，与主菜单/暂停同款样式），右侧「标签标题 + 同页双组单列表」（每组一个选项列表，点击选项行循环切换值），底部返回。
- **3D 动态运镜过场**（补用户所指"原 HTML 是硬切+左上文字、看不出过场"）：4.2 秒连续运镜——轨道漂移推进 → 曲速径向星线拉伸（中段最强）→ 舱框合拢 → HUD 逐项淡入 + 阶段文字 + 进度条 + 可跳过；终点落在**驾驶舱内部视角**（六边形舷窗 + 舷窗外星景 + 底部控制台 + 准星/HUD/SC 余额）。
- **验证**：playwright 无头逐流程通过——存档进入/删除弹窗(红色+冷却生效+取消保留存档)/过场→驾驶舱/暂停/设置切标签；竖屏(390×844 letterbox)与横屏(844×390)触控 tap 坐标命中均正确；无 pageerror。截图逐屏确认视觉。
- **§90 同步**：萨莱娅坐标在两处 HTML 由 (.20,.70) 调到 (.40,.84)，避免遮挡左侧按钮列。

---
## §92 预览台文字发黑根因修复 + 交易面板并入暂停菜单（2026-11-29）

- **文字发黑根因（网页端 bug，游戏内无需改）**：全屏预览 `etbw4_fullscreen_preview.html` 的 `argb()` 按 8 位 ARGB 解析颜色，但全屏版文字色写成了 6 位 RGB（如 `0x8FF0FF`）→ `>>>24` 取到 alpha=0 → **文字本体全透明，只剩 `txt()` 先画的黑色阴影描边**，肉眼看成"黑字"。已修 `argb()`：6 位色（c≤0xFFFFFF）视为不透明 alpha=1，8 位带 alpha 照旧解析。浏览器实测 `argb(0x8FF0FF)=rgba(143,240,255,1)`、`argb(0xCC0A1A2A)=rgba(10,26,42,.8)` 均正确。游戏内字体（默认白色）一行未动。
  - 排除"跟随系统浅色模式"猜测：canvas 文字色写死在代码里、不走 CSS，且 HTML 已 `:root{color-scheme:dark}`。
- **交易/通信面板并入暂停菜单（仅预览端）**：遵循"游戏内保持 G 键 / NPC 正常触发流程，预览端无所谓"，在全屏 demo 暂停界面新增两个入口按钮「📡 星际通信终端」「🛰 远程交易面板」，复用原 1:1 预览台 §84 的 comm（双子页：橱窗页 9 凭证槽+通讯录+50:1 兑换+储存槽 / 通信页滚动日志）与 trade（货品行代价→结果+售罄置灰+剩余+经验、NPC 快照、重置库存）面板流程；均带「返回暂停」，Esc 亦可返回。暂停按钮由 4 个增至 6 个，起始高度 130→92、bh 52→46、gap 12→9 防拥挤。
- **验证**：playwright 无头通过——暂停入口→comm 切页→返回→trade 购买（uses 2→3、经验提示正确）→返回；红色删除弹窗冷却（立即 armed=false、1.2s 后 true、取消保留存档）、过场跳过到驾驶舱、Esc 返回链均正常；横屏 844×390 手机模拟无 pageerror；截图逐屏确认文字清晰浅蓝、无重叠。
- **产物**：仅 `/workspace/etbw4_fullscreen_preview.html` 更新，模组 jar 无改动。

---
## §93 面板全息展开动画 + 成就弹窗演示面板（2026-11-29）

- **全息展开过渡动画**：全屏预览 `etbw4_fullscreen_preview.html` 此前所有 UI 硬切硬显。新增统一 `revealE(t,at,dur)`（easeOutCubic）+ `revealPanel()`（中线竖向展开 clip + alpha 淡入）机制：
  - 场景切换 `go()` 记录 `enterAt`；
  - 确认弹窗 `drawDlg`（用 `openedAt` 作起点）、通信/交易面板 `panelBase`（返回 `finish()` 供调用方收尾）均接入展开；成就配置面板同样接入。
  - 验证：comm 切换 60ms 时 e≈0.50、560ms 到 1，确为渐进展开非硬切。
- **成就弹窗演示（仅预览端附加，游戏内仍走 ProgressToastManager 正常触发）**：
  - 暂停菜单新增第 4 个入口「🏆 成就弹窗演示」→ `achcfg` 场景，全息配置面板（复用选择框风格）：三个可输入项——成就标题(默认「这是成就名」)、成就描述(默认「这是成就描述」)、显示时长秒(默认 10，1~60 校验)，用隐藏 DOM `<input id="achin">` 定位到画布输入行实现**手机真实文字输入**（聚焦自动选区、回车/blur 提交、input 实时同步）；
  - 允许取消/确认：「取消」返回暂停不触发，「完成」立即 `launchAch()` 生成成就弹窗并返回暂停；
  - 成就弹窗 `drawAch`：复用原版全息成就 Toast——垂直展开/收起动画 + 切角框 + 四角括号 + 扫描线 + 52 段进度条（按显示时长倒计时）+ 右上角百分比 + 自定义标题/描述。
- **验证**：playwright 无头通过——展开动画渐进、配置面板默认值/输入同步（手机端 fill 测试）、完成生成带输入值的成就弹窗、取消路径、1 秒时长后自动收起；既有回归（红色删除弹窗冷却、过场跳过、交易购买、Esc 链）全部正常；无 pageerror。截图逐屏确认视觉。
- **产物**：仅 `/workspace/etbw4_fullscreen_preview.html` 更新，模组 jar 无改动。

---
## §94 加载界面 CG 化（跃迁特效重新定位）+ 网页端跳过（2026-11-29）

- **定位修正**：用户明确跃迁特效**不是"进入后过场"，而是加载界面本身**——单人进入世界 / 多人连接服务器时复用，取代原版单一的加载画面。加载逻辑全程按原版走，仅附加 CG 风格化演出。目前仅"从主菜单进入任意世界"启用这套。
- **网页预览端流程**（`etbw4_fullscreen_preview.html` 的 `transition` 场景重写）：
  1. 加载中：循环曲速星线（相位随 t 推进、持续循环，非一次性）+ 星景推进 + 进度条 0→100% + 阶段文字 + 「跳过加载」按钮；单人/多人模式区分文案。
  2. 跳过：网页端保留跳过（纯过程预览无需真加载），点击/空格 → 进度瞬间满，`skipLoad()` 把时间轴压到收缩阶段，后续收尾演出照常走。
  3. 收缩：进度条两端向中心收缩（`easeOutCubic`）。
  4. 渐白：星线急剧拉伸 + 全屏白光烧入（`easeOutCubic` alpha）。
  5. 纯白保持：网页端按时间 1 秒（游戏内对应「加载地形中」界面打开期间）。
  6. 渐变存档：白屏渐隐露出驾驶舱画面，HUD/物品栏 UI 恢复；渐隐期间不注册暂停热区，**完全渐隐后（done→cockpit）才恢复操作**。
  7. 结束 → cockpit。无真正跳过（跳过仅加速加载，等于瞬间完成加载）。
- **游戏内对应实现（待开工，本次不改模组）**：白屏用 mixin 接管原版「加载地形中」界面——不关闭原版加载过程，仅用自研纯白画面覆盖替换显示；加载进度驱动进度条；界面打开期间保持纯白；界面关闭（进入世界）时白屏无缝渐隐切入存档玩家画面（白屏贯通加载界面与存档画面，实现无缝转场）；完全渐隐后恢复操作与物品栏 UI。游戏内不设跳过（跳过会破坏加载流程），仅网页预览端保留。
- **验证**：playwright 无头通过——正常阶段推进 load→(跳过)→shrink→flash→hold→fade→cockpit、跳过瞬间满进度、手机横屏画面内点跳过命中、渐隐期无暂停热区而 cockpit 恢复、无 pageerror；截图逐阶段确认视觉。既有流程回归正常（红色删除弹窗冷却、成就弹窗、交易面板等）。
- **产物**：仅 `/workspace/etbw4_fullscreen_preview.html` 更新，模组 jar 无改动。

---
## §95 游戏内加载 CG 转场判定逻辑细化（界面切换驱动 + 动画完整性优先，2026-11-29）

> 本节**细化并覆盖 §94「游戏内对应实现」段**的界面关闭判定——§94 隐含"界面关闭=动画播完"，本次明确界面可能提前关闭的情形。仍**只记录规格，本次不改模组、不改网页**。

- **触发方式：按界面切换驱动**。mixin 监听原版「加载地形中」界面的 open/close：当该界面**打开**时触发这套 CG 化进入存档转场（单人进世界 / 多人连服务器，从主菜单进入任意世界时启用）。界面打开只负责"启动"动画，不参与后续进度判定。
- **核心原则：动画完整性优先**。动画播放**只由自身时间轴驱动**，与「加载地形中」界面是否仍处于打开阶段**无关**。无论动画过程中界面是开是关，都必须走完整个动画（加载循环 → 收缩 → 渐白 → 纯白 → 渐隐），界面提前关闭绝不打断、绝不跳帧。
- **统一收尾判定（双条件 AND）**：进入"渐隐无缝衔接存档"的条件 = ① 动画播放完毕（已渐白）**且** ②「加载地形中」界面已关闭。两条件都满足后，**保持全屏纯白 1 秒**，然后白屏渐隐无缝衔接存档内玩家画面。覆盖两种时序：
  - **时序 A（界面先关、动画未播完）**：不打断——动画继续播放到渐白；此时条件②早已满足，条件①一达成 → 纯白停留 1 秒 → 渐隐存档 → 恢复 UI + 解锁操作。**等同网页端现有逻辑**（网页无"加载地形界面"，纯时间轴走完全流程）。
  - **时序 B（动画先播完、界面仍开）**：动画播完渐白后保持全屏纯白，**等待界面关闭**（条件②达成）→ 再停留 1 秒 → 渐隐存档 → 恢复 UI + 解锁操作。
  - 两种时序结果一致：**白屏都停留满 1 秒、动画都完整播完**，差别只在"谁先满足"。
- **全程 UI / 操作锁定（关键）**：从转场触发到白屏完全渐隐结束的**整个动画期间**——
  - 始终**隐藏所有游戏内 UI**：背包快捷栏（hotbar）、聊天栏、小地图等一切现有 HUD/UI 全部不显示；
  - 玩家**输入操作保持锁定**（不可移动/交互）；
  - 即使世界已就绪、玩家实际已进入存档（界面已关闭），只要动画没播完，就继续隐藏 UI + 锁定操作；
  - **仅当动画完全播完、白屏完全渐隐后**，才统一恢复全部 UI 显示并解锁玩家可输入操作状态（无中途逐个恢复）。
- **游戏内不设跳过**：跳过会破坏加载流程，仅网页预览端保留跳过（等于瞬间完成加载，收尾演出照走）。
- **与网页端对照**：网页端为纯过程预览、无"加载地形界面"概念，按时间轴走完全流程（== 时序 A），本就符合本次逻辑，**无需改动**。
- **待开工模组时照此实现**：mixin 状态机持有 `animDone`（动画时间轴结束）与 `screenClosed`（界面 close 回调）两个布尔量，`animDone && screenClosed` 后计时 1s 再触发渐隐；全程用纯白覆盖层 + 隐藏 HUD（或渲染时跳过原版 HUD 层）+ 锁输入，渐隐完成统一恢复。

---
## §96 真 3D 进舱运镜预览（WebGL/Three.js）+ HTML优先决策（2026-11-29）

- **HTML vs APK 决策（用户问询后定案）**：预览用途 HTML 完胜——迭代成本（几分钟一版 vs 重构建打包）、零环境依赖（浏览器自带 WebGL vs Android SDK/构建链/签名）、3D 上限对"验证运镜观感/交互规格"足够（复刻 MC 渲染管线本来只能游戏内验证）。APK 只增加包装完整度不增加预览价值。模组仍是主体。
- **产物**：`/workspace/etbw4_3d_warp_preview.html`（单文件 1.1MB：内联 three.min.js r160 670KB + 6 张 base64 贴图 + 程序化贴图生成器；离线可用）。
- **真 3D 空间感实现（区别于 Canvas2D 假景深）**：
  - 球体为真 3D mesh：saleia/orsonlis/melabyss 用游戏贴图（TextureLoader+dataURL），kausia/senleer/cryora/brotia 程序化 CanvasTexture（极地-赤道渐变+条纹/噪斑，mulberry 种子）；光环 RingGeometry 半透明双面；
  - 光照：DirectionalLight（恒星方向固定 → 晨昏线固定在空间中）+ Ambient/Hemisphere；恒星自发光球+径向辉光 Sprite（AdditiveBlending）；
  - 星空 3600 点球壳分布（sizeAttenuation:false）；
  - 驾驶舱：六边形舷窗框（6 段 Box+发光内边）+ 底部控制台（3 块彩色屏）+ 斜支柱 + 顶梁，世界坐标固定 (0,0,5)，靠真实透视在相机贴近时占满视野边缘（无 scale hack）。
- **运镜时间轴（9.5s，Cam+Look 双 CatmullRomCurve3 弧长参数化 + easeInOut）**：深空巡航 → 曲速穿行（星球两侧贴脸掠过：森勒尔带环占左缘、毒蚀星占右缘、萨莱娅真贴图中景）→ 对接（舷窗框由透视放大）→ 座舱就位 → 系统上线；FOV 70→中段84→末段62（收窄成舷窗）；roll 轻微侧倾；HUD（准星/曲速/坐标/SC）p>0.9 淡入；DOM UI（阶段文字/进度条/跳过/重播）。
- **交互**：跳过（按钮/空格）= `startedAt-=(max(p,.86)-p)*DUR` 瞬间推进到 86% 保留落座段（修过一次反向 bug：原写法等于重置进度）；结束后拖动环视（yaw/pitch clamp）、R/按钮重播；手机竖横屏自适应。
- **测试环境坑（重要记录）**：沙箱 headless Chromium **默认用 headless_shell（无 WebGL）**，系统 chromium 亦然；必须 `xvfb-run + playwright 完整版 chrome（/root/.cache/ms-playwright/chromium-1208/chrome-linux64/chrome）+ headless:False + --enable-unsafe-swiftshader` 才能软件渲染 WebGL 截图。
- **验证**：xvfb+swiftshader 无头跑通——动画完整 done、skip 后正常落座、无 pageerror；分阶段截图确认：中段多星球同框遮挡正确、后段舱框透视逼近、落座六边形舷窗占满边缘+恒星透窗+HUD 齐；场景很轻（7 球+3600 点）手机 GPU 无压力。
- **后续可选项**：效果确认后可把该 WebGL 运镜整合进 `etbw4_fullscreen_preview.html`（替换 transition 场景背景层，保留其加载 CG 状态机与白屏衔接）。

---
## §97 全屏预览台统一 3D 世界层（场景复用 + 舰队空间化，2026-11-29）

- **需求**：用户指出游戏内那个场景本来就是空间化渲染的——主菜单/舱内/过渡是同一 3D 空间，飞船也在空间内巡航；原 2D 预览各画各的没有空间感，运镜不好预览。目标：把 WebGL 真 3D 接入主菜单那套页面切换，场景复用，飞船作为空间内实体，手机上即可预览大致效果，框架搭好后模组照此做。
- **架构（`etbw4_fullscreen_preview.html` 改造）**：
  - **双 canvas 叠加**：`#gl`（WebGL 底层，渲染 3D 世界）+ `#stage`（2D 顶层，只画 UI）。关键修复：frame 主循环原来每帧给 2D 层填不透明底色 `#03060c` 会遮死底层，改为纯 `clearRect` 保持透明。
  - **GL3D 模块**（Three.js r160 内联）：行星群以原点为中心（7 天体：3 张游戏贴图球 + 4 程序化贴图球 + 光环）、恒星光（晨昏线固定）+ 星空球壳 3400 点、驾驶舱 3D 模型（舱位=原点，六边形舷窗框+发光内边+控制台+支柱，朝 -z）、**3D 巡航舰队**（1 玩家船+2 NPC 船，Cone 机身+引擎辉光 Sprite，沿闭合 CatmullRom 3D 航线巡航、朝向速度矢量）——替代 2D drawShip。
  - **相机三态（同一坐标系）**：`orbit`（主菜单/存档/设置/通信/交易=轨道相机半径 260 绕行星群，对应游戏内 MenuSceneRenderer 轨道绕行）；`warp`（加载 CG：启动时以当前轨道相机位为首点动态构造 CatmullRom 曲线 [轨道点→穿行星群→舱位]，lookAt 曲线 [星群中心→扫星球→舷窗外]，FOV 62→78→62，进度=load+shrink+flash 时间轴归一，跳过时直接 1）；`cockpit`（舱内原点微漂移，视线缓慢扫过星空，与 warp 终点无缝衔接）。`startTrans` 时 `resetWarp()` 重建曲线保证任意轨道相位触发都平滑。
  - **9 处 2D 背景调用替换**：drawMenu（删 2D 航线+2D 飞船）、drawWorlds、drawSettings、panelBase（comm/trade 共用基座）、drawPause、drawCockpit（删 2D 舱框，HUD 保留）、drawTrans load/shrink/flash（保留 2D 跃迁星线叠加增强速度感）→ `render3D(mode)`；fade 阶段经 drawCockpit 自然走 3D 舱内。
  - **回退**：WebGL 不可用（THREE 缺失/上下文创建失败）自动回退旧 2D 星景，不影响其他功能。
- **效果验证**（xvfb+swiftshader 截图）：主菜单=真 3D 行星群+恒星辉光+3D 飞船巡航+UI 叠加；运镜中段=贴脸掠过带环森勒尔/毒蚀星/萨莱娅多层遮挡正确；舱内=3D 舷窗框+恒星透窗+准星 HUD，**fade 阶段可见 3D 巡航船从舷窗外飞过（场景复用成立）**；全流程 load→跳过→shrink→flash→hold→fade→cockpit 无错误；既有回归（暂停 7 按钮/通信切页/交易购买/成就配置+完成+取消）全部正常。
- **模组映射（待开工照此框架）**：同一空间=游戏内已有的 MenuSceneRenderer 虚拟场景；orbit≈现有主菜单相机轨道；warp≈VirtualCamera 接管（§88 已验证的写深度管线）；cockpit≈舱内视角（§75 飞船固定构图延伸）；舰队≈UnboundMenuFleet 实体。预览端框架即规格蓝本。
- **产物**：仅 `/workspace/etbw4_fullscreen_preview.html` 更新（另保留独立运镜 demo `etbw4_3d_warp_preview.html`），模组 jar 无改动。

---
## §98 UI 规划与过渡效果总览整理（2026-11-29）

- **背景**：用户反馈近期连续改动多、上下文散乱，要求把散落在 §67/§68（UI 规划 + 补充 1~13）、概念稿 `ui_concept_draft.html`、§90~§97（最新切换流程）的 UI 内容整理成一份条理清晰的开工蓝本。
- **产物**：`/workspace/ETBW4_UI规划总览_过渡效果与场景切换流程.md`（单文件）。结构：①总体设计原则（完全自研/无缝衔接插值/一个空间/场景复用/低破坏性/全息语言）；②最新场景切换流程为主线（完整链路→相机三态 orbit/warp/cockpit→3D 运镜曲线→加载 CG 七阶段→双条件 AND 判定+全程 UI/操作锁定→天体清单定案）；③保持不变的既有规划（主菜单/按钮样式/弹窗确认防误触/暂停/分块设置/成就/通信交易/货币HUD/创建世界终端/齿轮/快捷链接/深空装饰）；④状态对照表（🟢已实装🟡待开工🔵预览已验证）；⑤来源章节索引。
- **要点**：以最新切换流程为主、既有规划分类保留，每项标注游戏内/预览端状态；明确"预览端并入暂停的通信/交易/成就配置入口不代表游戏内触发方式"。模组与预览 HTML 本轮均未改动，仅新建整理文档。

---
## §99 预览网页按用户构图重写：固定越肩机位 + 天体占比定案 + 推入舱内过渡（2026-11-29）

- **需求**：用户完整讲清构图——① 玩家飞船=大的那艘，越肩机位、镜头旁约34格、中偏左下、占画面约30%、船头朝向虚构天体飞行（假移动：位置固定、尾焰脉动保航行感）；② 随机小飞船保持在天体周边穿梭、非常小（0.5~2%画面占比）、航行范围不变；③ 天体按大小固定构图、距离始终不变；④ 主菜单与其他界面切换=摄像机从外部越肩机位缓缓推入舱内视角的平滑过渡。仅重写预览网页，模组不动。
- **天体占比定案（直径占画幅高度，森勒尔30.4%为基值）**：森勒尔30.4%(气态冰巨星/最大) / 寒涡星8.7/27=9.80%(森勒尔旁偏上26°,位置角) / 灼焰星8/13=18.71%(倾角-13°) / 毒蚀星7/16=13.3%(8.7°) / 萨莱娅9.2/14=19.97%(-9.4°) / 奥森利斯5.6/15=11.35%(6.7°,绕萨莱娅) / 蜜渊星9.4/20=14.29%(12.6°,彩蛋默认关)。用户中途两次修正比例，以本条为准。MENU_BODIES(2D回退)与 GL3D B3(3D)均按此同步，r=占比/2。
- **3D 场景重构（`etbw4_fullscreen_preview.html` GL3D 模块）**：
  - 天体从"绕原点随机摆位"改为**固定屏幕占比布局**：B3 存 sx/sy(屏幕归一化中心)/rr(直径占画幅高)/tilt(自转轴倾角)；placeBodies(aspect) 每帧按 `世界半径=rr×BD×tan(fov/2)` 摆到 z=-800 平面 → 任意画幅下占比恒定；彩蛋未启用隐藏。
  - **玩家飞船重写**：盒子机身+后掠翼+尖锥船首+双引擎辉光+舷灯的完整模型，scale 2.4 占画面约30%，置于相机前下方(-13,-7,-2)、船首朝右前方天体群(rotation.y=-.42)，假移动=微抖动+尾焰脉动；4 艘随机小飞船缩到 sc=.42~.54(0.5~2%)沿原航线穿梭。
  - **相机三态重写**：`orbit`=固定越肩机位(0,5,34)看天体群、微呼吸漂移、天体固定构图（替换原半径260绕行）；`warp`=从越肩位线性推入舱内原点，越肩船随相机保持相对偏移并逐渐缩小被吞入(p>.30 fade、visible=p<.58)、后段舱框(p>=.55)靠真实透视合拢（替换原穿行星群曲线）；`cockpit`=原点舱内微漂移。resetWarp 改空函数（相机每帧公式重算）。删除旧 CatmullRom 运镜曲线。
  - 光照增强（DirectionalLight 2.4→3.0 且换向 +x 侧、Ambient 1.3→1.7、Hemisphere .55）改善天体偏暗。
- **验证**（xvfb+完整版chrome+swiftshader）：主菜单越肩构图（船中偏左下/占30%/朝天体/不挡按钮）、横屏手机画幅占比恒定、加载CG全程 load→warp推入→白屏→fade→cockpit 无错误、越肩船随推进缩小消失而舱框合拢；交互回归全通过（存档进入/跳过/Esc暂停/通信返回/交易/红色删除弹窗1秒冷却）；无 pageerror。
- **产物**：仅 `/workspace/etbw4_fullscreen_preview.html` 更新，模组 jar 无改动。比例表亦已记入 §98 总览文档。

---
## §100 预览HTML场景修整：光照自洽 + 转场重做 + 主菜单二级界面进舱不跃迁（2026-11-29）

- **背景**：用户指出三处不符预期：① 转场是"飞船缩小+中间冒出驾驶舱视角"，不自然；② 光照方向与画面恒星位置不是一回事，不真实；③ 点单人游戏/设置等应进飞船但不跃迁（终端操作未确认状态）。并强调 ETBW4 全系列基于 unbound 核心 API，流程是「先改 HTML 预览确认 → 再复用到 uistyle 模组」。
- **昼夜机制查证（本地 Unbound 文档 + uistyle 反编译实现，非网络猜测）**：Unbound 附属开发文档 `api.space` 明确「光来自太空的中心：把你的恒星放在那里」；天体可设倾角/自转周期、贴图支持 `<id>_night.png`；维度有 `sun_angle`/`sky_light_factor` 随 `period_ticks` 变化。uistyle `MenuPlanets.java` 实现：恒星方向固定世界坐标 `SUN=(-2400,500,-1800)`，贴图随球自转、`world.mul(spin).mul(tilt)`，明暗=`clamp(N·sunDir,0,1)`，`bright=0.12+0.88*pow(light,0.8)`，**晨昏线固定在空间中**。结论：官方就是「太阳不动、地表贴图自转」，昼夜交替=地表转过固定晨昏线（远处恒星=平行光）。
- **HTML 改动（仅 `etbw4_fullscreen_preview.html`，模组 jar 未动）**：
  - **光照自洽**：新增 `SUN=V(-520,250,-420)`，可见恒星球体与方向光 `dl.position` 共用该位置、`dl.target=(0,0,-800)`，光方向=太阳方向；环境光 1.7→0.36、半球光 .55→.28、方向光 3.0→2.6，晨昏线清晰（左上亮右下暗）。贴图仍 `rotation.y+=spin`，昼夜自洽。
  - **萨莱娅左上移**：3D B3 与 2D MENU_BODIES 的 saleia 从 (.45,.78)→(.30,.70)，卫星 orsonlis 随主星平移，避免被越肩船遮挡。
  - **转场重做**：废弃原 warp 的「船 scale 缩小 + 舱框 p>=.55 凭空 visible」。改用统一 `mix`(0=外景/1=舱内)：`collectMats` 收集船/舱材质并记基准 opacity，render 里相机 `ORBIT_POS.lerp(COCK_POS,m)` 真实透视推进、fov 中段轻收；船尺寸恒定 2.4、m .26→.74 交叉淡出；舱框 m .32→.82 淡入+轻微合拢。`menu→二级界面`平滑推镜入舱，`二级界面→menu`平滑退回外景，双向都顺滑。
  - **二级界面进舱不跃迁**：`drawWorlds`/`drawSettings`/`panelBase`(通信/交易) 的 `render3D('orbit')`→`render3D('cockpit')`；仅 mainmenu 主页是外景。warp(跃迁CG)改为保持舱内视角（不再退回外景重推），曲速星线+白屏照旧。
- **验证**（xvfb+chrome+swiftshader）：主菜单晨昏线方向一致/萨莱娅露出、点单人游戏与设置均为舱内背景且无跃迁CG、确认跃迁全程舱内+曲速效果、返回主菜单平滑回外景、落座舱内HUD正常；手机横屏画幅占比恒定、交互回归全通过（存档/进入/跳过/Esc/暂停/交易），无 pageerror。
- **后续**：本轮仅 HTML 预览；确认后需把①光照自洽②进舱不跃迁③推镜转场复用到 `etbw4_uistyle`（`MenuPlanets`/`Etbw4TitleScreen`/`ScreenTransitionManager`），注意模组侧光照常量 `SUN` 与 HTML 的 `SUN` 仅方向语义对应、数值不必相同（模组是世界坐标、HTML 是预览坐标）。

---
## §101 预览HTML飞船架构纠正：驾驶舱=同一飞船模型内部视角（2026-11-30）

- **用户纠正的认知（关键架构约束）**：飞船是一个**空心模型整体**（参照 Unbound `ships.json` 的 width/height/seat/camera/nozzles，以及 MC 原版船/矿车、简易飞机模组）——驾驶舱是**直接在模型内部空间（包围层内侧）绘制**的，外景与舱内是**同一实体、同一模型的不同视角**，不是两个独立场景/实体。此前 HTML 把 playerShip 与 cockpitGroup 做成两个独立 Group 靠淡入淡出切换，是错的。
- **查证**：解包 `unbound_pack.zip` → `assets/unbound/ships.json`（forms 含 width/height/seat/camera/nozzles/nodes）；Unbound 攻略《飞船与太空》确认"驾驶舱视角：仪表+前方行星"、空心模型复用内部空间。无标准 geo.json（Unbound 用方块结构 ships.json 定义，非 Bedrock geo）。
- **HTML 重构（仅 `etbw4_fullscreen_preview.html`）**：
  - 合并为单一 `shipRoot` Group：`shellGroup`（外表面：船首锥/机身/机翼/尾鳍/双引擎尾焰/舷灯）+ `interior`（内表面：六边形舷窗框+青色发光边+控制台+3屏+细结构肋）都是它的子节点。**无淡入淡出、无缩放伪造**：`shellGroup.visible=mix<.55`、`interior.visible=mix>=.55`——同一模型的内外两面切换。
  - 相机状态机：EXT_CAM(0,5,34) 越肩外景 → INT_CAM(沿船首轴从船中心前移4.4, y+0.6) 舱内座；`mix` 趋近系数 .004→.06（~1.1s 让"飞入船体"过程可见）；舱内视线沿船首方向 `fx=sin(-yaw),fz=-cos(yaw)` 正对舷窗框中心（yaw=-.42）；船首锥下移 y=-4.2 到舷窗下沿不挡视线；内舱舷窗框去掉突出支柱/T梁改细结构肋、R=2.7→2.25 避免座舱内粗斜条。
  - 尾焰脉动保留（thrusters scale 随 t 脉动）；假移动微抖保留；天体固定构图/距离不变、昼夜光照自洽均未动。
- **验证**（xvfb+chrome+swiftshader）：主菜单外景=完整船壳中偏左下占30%船首朝天体；点单人游戏/设置/交易=干净舱内视角（六边形舷窗框居中、准星在框中心标森勒尔、舷窗外星空天体）；确认跃迁 CG 全程舱内；返回主菜单平滑回外景；手机横屏画幅占比恒定；交互回归全通过（设置/菜单往返/存档进入/跳过/暂停/交易/红色删除弹窗1秒冷却）；无 pageerror。
- **后续复用注意**：落到 `etbw4_uistyle` 时，驾驶舱必须复用 Unbound 飞船**同一实体模型的内部空间**（`RocketEntity` 内部），不要另建独立 scene；`Etbw4TitleScreen`/`ScreenTransitionManager` 的推镜只驱动相机在模型内外位移，视角切换点对齐"相机穿过船壳"瞬间。

---
## §103 预览HTML：开场飞入动画 + 舱内机位实时跟踪 + 退出重播种（2026-11-29）

- **用户定案**：① 首次打开主菜单播开场动画——按钮从上到下依次渐显 + 固定飞船从画面外正向飞进画面到固定越肩位（**约 1 秒线性移动、无惯性缓动**，跃迁飞船无惯性设定）；② **舱内机位必须始终实时取自飞船模型当前位置**（相对视角恒定）——担心开场飞入未完成时直接点单人，固定舱位绑定不到飞船导致崩溃/机位固定而船体从相机背后穿模卡入；**飞入期间切舱内→飞船瞬间到位**，推镜运镜保持平滑；③ 存档内退出：保存界面保持现状固定背景图，返回主菜单后**以新随机种子刷新虚拟场景**；开场动画与按钮渐显不重播。
- **HTML 实现（仅 `etbw4_fullscreen_preview.html`）**：
  - **舱内机位实时跟踪**：删除常量 `INT_CAM`，改为 `cockpitCam()` 每帧取 `shipRoot.position + (船首轴×4.4, y+0.6)`——机位永远合法绑定（船在画面外也在场景中），相机 mix 推镜与舱内视线方向（fx0/fz0 沿 SHIP_YAW）均消费实时值。
  - **开场飞入**：`SHIP_START(-58,-34,16)`（相机视野左下外）→ `SHIP_POS` 线性插值 1s（`introP+=dt`，无缓动）；到位后恢复假移动微抖；`render` 内 `target===1 && introP<1 → introP=1` 瞬间到位。`GL3D.replayIntro()` 调试钩子可重播。
  - **按钮 stagger**：`S.staggerMenu/staggerT0`，drawMenu 每项 `globalAlpha=clamp((t-t0-i*0.13)/0.32)` 从上到下依次渐显；`go()` 里 `prev==='menu' && s!=='menu'` 时关标记（仅首次；修复过一版用 `S.screen` 判来源永远为假的 bug）。
  - **重播种**：3D 星空（3400 点）抽成 `buildStars()` 可重建、航线抽成 `buildRoute()`（基准点集±随机扰动 + 各船相位重掷）；2D 回退星空 `buildStars2D(seed)`；`reseedScene()` 双端重掷，挂在退出确认「返回主菜单」按钮上。保存/退出界面（drawQuit 固定背景）不动。
- **验证**（xvfb+chrome+swiftshader）：预热后重播飞入——飞船从画面外飞入固定位、按钮从上到下渐显、退出按钮明显滞后；**飞入中点单人→瞬间到位+推镜平滑**（存档界面舷窗框从下缘进入、无穿模）；reseed 前后主菜单像素差 3.45（星空确实更换）；二次回主菜单 stagger 关闭（不重播）；完整流程（进存档/暂停/退出/回菜单）与手机横屏回归通过，无 pageerror。注：软渲染首秒截图为黑帧属 swiftshader shader 编译延迟，非场景 bug。
- **模组复用要点（后续 uistyle）**：舱内虚拟机位取 `RocketEntity` 实时坐标（`ships.json` 的 camera/seat 字段）而非常量；开场飞入在首次 TitleScreen 渲染时启动、线性插值；飞入中打开一级界面→实体瞬间 snap 到终位；退出存档回主菜单重掷 `UnboundSpaceSkyScene` 星景种子。

---
## §105 世界选择界面重设计（框架预留，先不急——用户定案 2026-11-29）

- **基调**：直接复用现有选择存档界面的布局样式；单人/多人**各按原版读取逻辑走**（列表数据源、刷新、过滤均沿用原版 SelectWorldScreen/JoinMultiplayerScreen 管线，只换皮）。
- **布局**：选择框在现样式基础上**稍微拉长**；列表条目**最前保留存档图标**（世界图标）；**保留原版全部信息**（名称/游戏模式/版本/种子等）；**底部保留原版那一套按钮排**（进入/创建/编辑/删除/重命名/刷新等，原版逻辑）。
- **交互**：悬停存档条目时——存档图标上浮现**开始按钮**，**最右侧显示红色删除图标**（沿用防误触红系）。
- **新增功能**：① **星标收藏**（置顶/过滤）；② **上次游玩时间**，格式 `YYYY-MM-DD HH:mm:ss`。
- **实现参考（动工前必读）**：原版 `SelectWorldScreen`/`WorldSelectionList` 源码（条目数据、时间戳字段 level lastPlayed）+ **Slate 自带附加功能模块**（用户提示有现成参考）作布局/组件参考。
- **状态**：框架预留条目，本轮未动工；动工时先追加详细条目再实施。

---
## §109 真机日志复盘（latest.log 2026-11-30 13:36）：设备仍在跑修订前 1.2.9
- 关键证据：主菜单 NPE 栈 `UnboundSpaceSkyScene.initLevel(UnboundSpaceSkyScene.java:162)`——
  修订版 class 行号表里 `new ClientLevel(conn,...)` 在 **line 168-169**、line 162 是 DimensionType
  构建参数（不可能抛 registryAccess NPE）；且修订版 jar 常量池含 fakeConnection/Unsafe。
  → 设备 mods 里是**修订前的初版 1.2.9**，录屏里「跃迁特效播完不循环 + 加载地形变原版界面」
  正是 §107 已修的两项，换装 /workspace/etbw4_uistyle-1.2.9.jar（2026-11-30 修订版）即可验证。
- 设备环境备注：Unbound 实际版本 **0.17.0**（开发 libs 为 0.16.2，菜单/旅行 API 兼容、mod 正常加载）；
  ToastComponentMixin 与 core 的 typeLabel 覆写冲突为既有的良性警告（core 版生效）。
  若 Android 上 Unsafe 被拦，会打 "[EtBW4-UI] fake connection failed" 警告并回落自绘星空（菜单不崩）。

### §109 补充：旧版问题准确表述（用户 2026-11-30 澄清）
- 旧版现象不是「没有那套过渡」：CG 在加载开始就被触发，且阶段推进是**纯时间轴**（WARP→渐白→
  渐隐一次性从前往后播完），此时地形加载仍在进行 → 播完后画面回落原版加载界面。
- 正确语义（修订版已实现）：**WARP 循环态由事件驱动退出**——`tick()` 里 WARP 分支只做
  `warpProgress = (…)%1f` 循环推进、星轨用 `t%speed%1f` 持续时间驱动重生成；只有
  `onLoadingScreenOpen()`（ReceivingLevelScreen 打开）或 `onLoggedIn()`（秒进兜底）才会把
  阶段推进到 FLASH → HOLD → FADE。即「循环动画复用于整个加载过程，加载地形屏打开才渐白收尾」。

---
## §111 参考包调研（Slate 1.1.0 + Unbound 0.17.0，2026-11-30，仅参考不实装）
- 用户上传 `etbw4mods.zip`：`slate-core-1.1.0` + `slate-menu-1.1.0`（同类菜单/加载屏美化 mod）+ `unbound-0.17.0`。
  用途：参考其「按加载屏识别」与「快捷进最近存档」机制；视觉风格仍保持 etbw4 自研设计（星轨跃迁），
  不采用 Slate 的 OverhaulLoading 3D 工厂/岛屿启动场景。本轮不改代码、不打包、不升版。

### 一、按加载屏识别（验证 §110 方向，补出漏项）
Slate 对每类屏分别 mixin `render` HEAD + cancel，按屏传不同 progress：
- `LevelLoadingScreen`：真实 `progressListener.getProgress()`（单人进世界）——§110 已覆盖。
- `ReceivingLevelScreen`：progress=-1 不定态（登录/切维度，无数据）——§110 已覆盖。
- `GenericMessageScreen`：progress=-1 不定态（准备生成世界/存档提示）——§110 删了演出调用，可按需补回不定态。
- `ProgressScreen`：**真实 `progress` 字段 0-100**（存档读取/复制/删除/建世界时的进度屏）——此前漏掉，可做。
- `LoadingOverlay`：`ReloadInstance.getActualProgress()` 真进度（游戏启动资源重载，3D 场景式）——另一类，可选。
结论：按屏识别成熟可行；Slate 的不定态扫描条（progress<0，`now%1400` 相位移动高亮段）与 §110 实现一致。

### 二、快捷进最近存档（LastPlayed + ContinueCard）
- **记录 recordJoin**：`CLIENT_JOINED_SERVER` 事件时写配置——单人取
  `getSingleplayerServer().getWorldPath(ROOT)` 目录名 + levelName（lastKind=world）；多人取
  `getCurrentServer()` 的 ip+name（排除 LAN/Realm，lastKind=server），并维护 recentServers。
- **解析 resolve**：异步 `WorldActions.loadAll()` 读当前存在的 LevelSummary，过滤 disabled/locked，
  取 lastPlayed 最新；与配置的 server target 比时间戳取最新。**关键：存档被删→loadAll 无此 id→target 落空**，
  正好满足"原存档删除则置灰锁定"。
- **播放 play**：world → `mc.createWorldOpenFlows().openWorld(levelId, parent)`；
  server → `ConnectScreen.startConnecting(..., ServerAddress.parseString(ip), ServerData, ...)`。
- **置灰**：ContinueCard 里 resolve 为空则 play 按钮 hidden/inactive、改显"创建世界"；
  SlateButton 有 `active` / `isLocked()` 置灰 API。
- 接口落地：不需新找——`ClientPlayerNetworkEvent.LoggingIn`（§110 已在用）对应记录时机，
  `openWorld` / `ConnectScreen.startConnecting` 均原版 API。

### 三、待用户拍板（确认后才实装）
1. 快捷按钮位置：主菜单标题页（Slate 放 ContinueCard）还是暂停菜单？
2. 置灰表现：隐藏换"创建世界" vs 保留按钮灰掉+锁图标？
3. LoadingOverlay（启动资源重载）是否也接管（与进存档加载属两类）。

---
## §113 真机复测（2026-11-30 14:41）：加载 CG 生效，但非加载界面仍"原版+自研硬叠"
- 用户上传 四代截图3.zip（4 张静态 + 22s 录屏）+ latest.log 14:39。
- 日志确认设备跑的是**修订版 1.2.9**（`UnboundSpaceSkyScene.java:169` 行号对上修订版）；
  加载 CG（星轨循环→渐白→入档）录屏全程正常。**但主菜单/保存/确认等界面仍是原版控件 + 自研背景硬叠**。
  主菜单 Unbound 天空管线初始化失败回落内置场景（Android 缺 damage_type registry），非崩溃。
- 根因定性（**非 bug，是渲染架构问题**）：现方案只在 `ScreenBgRouterMixin.renderBackground` 换背景，
  原版 `render` 主体的按钮/文字照常绘制 → "星空背景 + 原版灰按钮"。`ScreenMixin` 在 RETURN 处
  又叠 `HoloProgressBox` → "Saving world" 文字重影。`ConfirmScreenMixin`/`PauseScreenMixin`
  也只是在 RETURN 叠装饰框，控件本体仍是原版。

---
## §114 Slate 界面改造方法调研（用户定案：改用 Slate 式控件层换皮，2026-11-30，仅方案不实装）
- 用户定案：放弃"换背景+叠贴图"补丁，改用 Slate 方式——**在控件绘制层替换原版控件**，
  风格仍保持等 bw4 自研设计（浅青绿全息），"没有的再自行修改，现有美化方案都可参考 Slate"。
- **Slate 核心机制**（反编译 slate-core 1.1.0）：
  1. `Reskin.active()` 全局判定（按 `mc.screen` 类名 + 白/黑名单 + 兼容探测，带缓存），
     所有控件换皮 mixin 统一问它"当前屏要不要换皮"。
  2. `AbstractButtonMixin`：`@WrapOperation(method="renderWidget", at=INVOKE GuiGraphics.blitSprite)`
     拦截按钮贴图绘制，`ReskinDraw.button()` 自绘；`@ModifyArg` 改 renderString 文字色。
     同类：`AbstractSliderButtonMixin`(滑条)、`CheckboxMixin`、`EditBoxMixin`(输入框)、
     `AbstractSelectionListMixin`(列表)、`GuiGraphicsMixin` 等，覆盖全部原版控件。
  3. `ReskinDraw.button/textField/sliderTrack/...` 用 Theme/Palette 自绘圆角面板+描边+hover/press。
  4. 背景与控件解耦：`MenuSlots`/布局系统单独管背景，不与控件层叠加——这是"不杂交"的关键。
- **移植到 uistyle 的路径**：
  - 需 mixin-extras（`@WrapOperation`）；NeoForge 21.1.249 自带 mixinextras-neoforge 0.5.3（缓存已验证），
    但要显式加 build.gradle 依赖 + mixins.json 注册。
  - 也可不用 WrapOperation：直接 `@Inject(renderWidget, HEAD, cancellable)` 取消原版绘制 + 自绘
    （无需 mixin-extras，但要自己处理文字/hover/focus，工作量大）。
  - 复用现有 `HoloPalette`/`HoloRenderUtil`（frame/brackets/scanline/grid）即可保持自研风格。
- 待用户确认：是否按此方案实装（控件层换皮 + 全局 Reskin 判定 + 背景解耦），范围含哪些界面。

---
## §115 Unbound 场景/Slate 运镜调研（用户问：主菜单星际场景+飞船随机种子+运镜过渡可参考点，2026-11-30，仅调研）
- **Slate 运镜系统**：确实存在一套完整 CG 运镜库（`core/stage/anim/`）：
  `SplinePath`（Catmull-Rom 样条，position/target/fov/roll 一起插值）、`OrbitPath`（环绕）、
  `LinePath`、`HoldPath`、`Timeline`（多段串接+缓动+onFinished）、`IdleMotion`（SWAY/ORBIT 闲置摇摆）、
  `Ease`（7 种：LINEAR/OUT_CUBIC/IN_OUT_CUBIC/OUT_QUINT/OUT_BACK/OUT_EXPO/SPRING）、
  `StageCamera`/`SceneCapture`/`Scene`（stage_test 场景）。**但反编译确认主菜单 `SlateTitleScreen`
  与加载 `Journey` 都没用它做 CG 运镜**——那套只在调试用 stage_test.nbt 场景里。用户"Slate 没见过
  这类运镜过渡"的观察正确；可作为**运镜算法参考**（样条/缓动/时间轴），非成品。
- **Unbound 0.17.0 运镜/场景**：`MomentCamera`/`CameraShot`(GATE/BOSS/RING/RISE)/`CameraHooks`
  是**世界内事件演出运镜**——`MomentCamera.shot()` 依赖 `ActiveMoments.cinema()` + `mc.player` +
  `mc.level` + 实体位置，**加载期/主菜单无 level/player，复用不了**。`FlightCamera`/`SpaceScene`
  属飞行游玩期。`LiveScene` 是飞船蓝图控制台 UI 非星空场景。
  `AddonSpaceSky.draw()` 依赖 `ClientLevel.getGameTime()` + `Events.find(level, event)` + 维度
  `AddonSpace.looks(resourceKey)`——我们 §83 的 fakeConnection 假 level 注册表不全（日志
  `Missing registry: damage_type`）导致这条链失败回落内置场景，**这就是主菜单简陋的根因**，
  非"杂交"问题。
- **可借鉴结论**：飞船随机种子（我们已有 `UnboundMenuFleet`/须弥舰队 seed）与星际场景是 etbw4
  自研独有的，Slate/Unbound 均无现成可搬；运镜平滑过渡可借鉴 Slate 的样条+缓动+时间轴算法，
  但要落地到我们自己的 `VirtualCamera`（与自研 `MenuSceneRenderer`/`UnboundMenuFleet` 对接），
  而非复用 Unbound 世界内运镜。

---
## §116 主菜单专属 BGM：《星海启航》（2026-11-30）
- 用户定案：ED 后半段歌曲《星海启航》(Sail the Stars，ending_sail_stars.ogg，128.77s ≈ 2分08秒，
  音源与 sounds.json 定义 core 一直有、但从未注册 SoundEvent 也未引用) 改用为**主菜单专属 BGM，
  完全替换原版菜单音乐**；**循环节奏保持原版**——直接复用 MusicManager 的随机队列机制，
  单纯替换曲目（无自管播放器、无交叉淡变，播完→原版 MENU 区间 20~600 tick 随机延迟→再播本曲，
  音量走原版「音乐」滑条）。
- **Slate 参考结论**：Slate 1.1.0 无任何 BGM 方案（无 ogg 资源、全包无 MusicManager/Music 引用，
  仅 SlateSounds 按钮音效），按"现有架构自行追加"落地。
- **core**：`ModSounds` 新增 `ENDING_SAIL_STARS` SoundEvent 注册（资源复用现有 ogg）。
- **uistyle**：
  - `client/MenuBgm`：软联动解析 `etbw4_core:ending_sail_stars` Holder（core 未注册→null→停用回落），
    以原版 MENU 参数（min 20 / max 600 tick，replaceCurrentMusic=true）构造 Music 定义并缓存。
  - `mixin/MinecraftMusicMixin`：`Minecraft.getSituationalMusic` RETURN 注入，返回值==Musics.MENU
    （player==null 主菜单语境）时替换为 MenuBgm.get()；存档内各语境与 Screen.getBackgroundMusic
    优先路径不受影响。mixins.json 注册（共 14 client mixin）。
  - 配置：`menu_bgm_enabled`（默认 true）；不设独立音量（原版音乐滑条即音量）。
- 编译：core/uistyle `gradle --offline build` 均 BUILD SUCCESSFUL；
  `/workspace/etbw4_uistyle-1.2.9.jar` 已覆盖为含 BGM 版；整合包内 core jar 同步更新（校验含注册）。

### §117 补充：BGM 职责划分调整（用户 2026-11-30 15:17 定案）
- 用户定案：曲源走核心模组（ogg 留在 core），但**SoundEvent 注册与 BGM 实现全部配套在 uistyle**
  ——本作核心的附属模组，非独立安装；core 回归"只扩展天体"职责，不碰 BGM 注册。
- 调整：
  - core `ModSounds` **撤销** §116 加的 `ENDING_SAIL_STARS` 注册（jar 内已验证不再含该注册）；
    ogg 资源 `assets/etbw4_core/sounds/ending_sail_stars.ogg` 与 core sounds.json 条目保留（曲源）。
  - uistyle `UIStyleSounds` 新增 `ENDING_SAIL_STARS` 注册（namespace=etbw4_uistyle）；
    uistyle sounds.json 加 `ending_sail_stars` 条目，`name` 跨命名空间指向 `etbw4_core:ending_sail_stars`
    （stream=true）——即注册在 uistyle、音频文件实际从 core 加载。
  - `MenuBgm` 改为直接取本 mod 注册 Holder（`UIStyleSounds.ENDING_SAIL_STARS`），去掉软联动探测。
- 循环/触发逻辑不变（仍完全复用原版 MusicManager）；core/uistyle 均编译通过，jar 已覆盖，
  整合包内 core jar 同步更新；验证：uistyle jar 含注册与跨命名空间 sounds.json，core jar 无 BGM 注册但含 ogg。

---
## §120 背景模式配置 + 2D 模式禁用运镜（2026-11-30，用户追加需求）
- 配置 `menu_bg_mode`：AUTO(默认,探测)/UNBOUND(强制深空场景)/FLAT_2D(强制自绘 2D 星景)。
- `SceneGate.virtualSceneActive()`：FLAT_2D 时返回 false → 自动禁用舱内⇆越肩机位平滑过渡（cameraRoute 依赖它），
  加载提示屏也回落自绘 PanelBgRenderer（仍属 2D 范畴）。
- `Etbw4TitleScreen.render` 背景分支按模式三选一；`ScreenTransitionManager.cameraRoute` 在 FLAT_2D 时
  强制 `VirtualCamera.resetToMenu()`（防 COCKPIT/WARP 的 zoom/pan 残留让 2D 星景一直放大）。
- 编译通过，jar 已覆盖 `/workspace/etbw4_uistyle-1.3.0.jar`。
- 待真机验证：①所有原版界面按钮/滑条/输入框/复选框/列表是否变全息（不再灰按钮硬叠）；
  ②FLAT_2D 模式下切界面无机位推拉、背景为自绘星景；③UNBOUND/AUTO 模式运镜过渡保持原样。

---
## §124 唱片多语言音源答疑（2026-12-01，纯答疑不实装）
- 结论：**纯 data（datapack）做不到按语言切音源**——sounds.json 是静态资源，
  jukebox_song 引用的 sound_event 与客户端语言无关；sounds.json 内多条音源是随机播放。
- 可行方案（需要客户端代码）：中/英文版各注册一个 SoundEvent（各绑自己的 ogg），
  客户端 mixin JukeboxSong 播放路径（或 jukebox_song 的 sound_event 解析处），按
  `Minecraft.getInstance().getLanguageManager().getSelected()` 选对应 holder。
  工作量小（一个 mixin + 两个声音事件）；待用户确认后再排期。

---
*共 83 条；最新在前（按 PROGRESS 节号自然排序）。主流水见 ../etbw4/PROGRESS.md（etbw4 项目内）。*
### §143 唱片播放修复 + 比较器输出 6 级（2026-12-02，etbw4_core 14054）
- **唱片播不了 · 根因**：JukeboxSong 数据文件误放在 `data/etbw4/jukebox_song/`，
  而资源键命名空间是 `etbw4_core`（ModItems jukeboxPlayable / ModJukeboxSongs
  DeferredRegister 均为 etbw4_core）→ 数据包加载器按 `etbw4_core` 找数据，从未
  加载到曲目定义，唱片《星际航线》一直无法播放。修复：数据文件移至
  `data/etbw4_core/jukebox_song/star_voyage.json`（jar 内路径已核验）。
- **比较器输出 15 → 6**（用户定案）：代码注册（ModJukeboxSongs 第 4 参）与数据
  JSON（comparator_output）同步改为 6。
- jar `etbw4_demo37.3-14054.jar`；并入更新包 `唱片修复与扫光渐变.zip`。

## §165 深空球面贴图卡通化 + 写实贴图资源包（核心模组 14055，2026-12-03）
- 用户定案：Unbound 星图里 5 颗星球球体的深空球面 chart（assets/etbw4_core/textures/space/，
  128×128 等距柱状展开）由写实纹理改为 Unbound 同款简约卡通风格（有限调色板+大色块+圆润斑块+
  64px 颗粒感）。模组内置统一走卡通风格。
- 保留各星球样貌：haumea 浅蓝冰层理、melabyss 黄褐粉青斑、orsonlis 灰网格青点、
  quaoar 棕岩暗坑、saleia 蓝海绿陆橙极边。
- 约束：经度无缝（draw_blob 用环绕距离，平铺×3 验证无断裂）、无透明、无预设明暗；
  rings 贴图与详情区方图（planet/planet_bar/observatory-body）未动。
- 可复现脚本 tools/gen_celestial_cartoon.py（numpy+PIL，固定随机种子）。
- 写实原图单独打包资源包「etbw4_core_写实深空贴图资源包.zip」（pack_format 34，
  同路径覆盖，可选启用恢复写实观感）。
- 交付：/workspace/etbw4_core_14055_深空贴图卡通化.zip（jar+更新说明）、
  etbw4_demo37.3-14055.jar、写实资源包 zip。校验 jar 内 5 图为 875~1785B（写实版 25~41KB）。

## §176 小游戏邀请全息弹窗 + 提示语改造（etbw4 core 14061，2026-12-07）
- **聊天栏入口引导**：invite 邀请时被邀请方聊天提示改为纯引导文案（含游戏名/关卡名、
  「请乘上飞船并通过通信模块查看详情」「60 秒内有效、按 G 打开通信终端响应」），
  不再提供聊天栏 [✔接受]/[✘拒绝] 按钮。
- **全息邀请弹窗**：邀请有效期内打开通信模块（按 G / /etbw4 comm）→ 服务端检测到待处理
  邀请即下发新载荷 InvitePopupPayload（邀请方/游戏名/关卡名/剩余秒），客户端反射转发给
  etbw4_uistyle 的 HoloInviteScreen 弹出独立全息确认弹窗（不弹终端菜单）；uistyle 缺席时
  回落聊天命令响应。弹窗内选择 接受 | 拒绝；本地倒计时到 0 自动执行拒绝。
- **超时提示（用户定案）**：邀请超时自动拒绝时，邀请方 actionbar 显示「小游戏邀请已超时」。
- **拒绝提示（用户定案）**：被邀请方拒绝后，邀请方仅以 actionbar 提示「对方拒绝参与小游戏
  对战」，不再追加聊天系统消息（最近结果仍记录，房主面板可见）。
- **CommInviteBridge**：新增 default `roomDetail(roomId)`（[游戏名, 关卡名]），供邀请文案与
  弹窗展示；未升级的扩展实现安全回落。

## §186 邀请功能归属回归附属模组 + 通信扩展点（etbw4 core 14062，2026-12-07）
- **架构原则（用户三轮定案）**：core 是主模组，只做通信面板框架 + 扩展点 + 邀请状态机
  + 货币/信用点；所有小游戏功能（含邀请弹窗）由 etbw4-minigame 作为**附属模组单向追加**。
  core 不识别 minigame/uistyle、不反射美化层、不硬编码任何弹窗逻辑，避免「不加 uistyle
  就没有邀请弹窗」的功能缺位。
- **新增通用扩展点** `CommSectionProvider.onCommOpen(ServerPlayer)`（default false）：
  附属模组可重写它接管「打开通信终端」事件（如弹自带邀请窗），返回 true 即短路常规面板。
  `CommTerminal.open()` 改为遍历已注册 provider 询问接管，未注册时行为与旧版一致。
- **移除**：core 的 `InvitePopupPayload` 类、`Etbw4Network` 的注册/`sendInvitePopup`/
  `handleInvitePopup`（原反射 uistyle HoloInviteScreen 的逻辑）。
- **保留在 core**：`CommInviteManager` 邀请状态机（发起/接受/拒绝/超时/倒计时）、
  `/etbw4 invite|accept|deny` 命令、`CommInviteBridge` 房间语义扩展点、房主面板邀请状态区。
  弹窗载体迁到 minigame，但邀请的业务生命周期仍是核心通信能力。
- 交付：/workspace/etbw4_core_14062_邀请扩展点.zip。

## §195 Create Energy Compat：Unbound ↔ 机械动力能量互通（etbw4 core 14067，2026-12-08）

- **需求（用户定案）**：让 Unbound 的能量体系与机械动力（Create，含柴油发电机 /
  createendertransmission / tfmg 等 FE 生态）能量互相兼容；兼容功能落在核心模组、
  可通过配置「Create Energy Compat」关闭取消兼容模式；两套能量单位各用各的，
  **默认机械动力能量单位 = 0.8 倍 Unbound 能量单位**；两路能量可同时累加供能
  （例：Unbound 每秒供 20 + 机械动力每秒供 50 → 机器实际充能 20 + 50×0.8 = 60 Unbound/秒）。
- **调研**：Unbound 0.17.0 自带 NeoForge FE 直通桥
  （`neoforge.energy.NeoForgeEnergy$Handler`，所有带电设备 SINK/STORE 角色的 FE 收/放口，
  1 FE = 1 Unbound 单位无差别直通；转换器 `ConverterBlockEntity` 经 `Services.ENERGY.push`
  外推同样 1:1）。本次在核心模组把它升级为**带换算率的受控兼容层**。
- **实装**（新类 4 个，约 420 行）：
  - `compat/CreateEnergyCompat`：换算主逻辑 + 分数进位累加器（弱引用挂设备实例 /
    push 目标位置，随方块卸载自动回收，永不丢能量）；
  - `mixin/compat/CreateEnergyCompatHandlerMixin`：拦截 FE 收/放四方法
    （receiveEnergy / extractEnergy 按 ratio 双向换算；canReceive / canExtract 兼容关闭时
    返回 false；getEnergyStored / getMaxEnergyStored 按 1/ratio 折算 FE 口径显示）；
  - `mixin/compat/CreateEnergyCompatPushMixin`：拦截转换器外推 `NeoForgeEnergy.push`，
    Unbound 单位按 1/ratio 放大成 FE 推出、按实际推入量折回单位返回（调用方直接扣储能）；
  - `mixin/compat/CreateEnergyCompatPlugin`：mixin 插件守卫——unbound 缺席时跳过全部
    能量兼容 mixin，保证核心模组可单独分发。
- **配置**（`Etbw4Config`，server 权威）：
  - `compat.create_energy_compat`（默认 true）：false = **完全隔离**——Unbound 设备
    拒绝收/放机械动力侧能量、转换器不再外推，原生 1:1 直通也一并屏蔽，两套能量互不往来；
  - `compat.create_energy_ratio`（默认 0.8，范围 0.05~20）：机械动力能量单位 = N 倍
    Unbound 能量单位；设 1.0 即恢复 Unbound 原生直通口径。
  - Unbound 内部电网（Grid/Grids 结算）不动：Create 侧推入能量与 Unbound 自身源的能量
    在设备内部储能上天然汇合（即「两个单位可同时累加提供能源」）。
- **源码树修复**：发现 14065/14066 的灼焰星资源（blockstates / 模型 / 战利品表 / 群系 /
  15 语言键等 45 项）当时直接打进 jar 未合并回源码树——本次全部从 14066 jar 同步回
  `src/main/resources`，源码树与交付 jar 恢复同源。
- 校验：与 14066 逐条目 diff = 仅 4 个新兼容类 + 版本号 + mixins.json + Etbw4Config.class；
  mixin 目标/影子字段与 unbound 0.17.0 运行时 jar javap 比对一致。离线编译通过。

## §197 崩溃修复：灼焰星世界生成 JSON 注册错误（etbw4 core 14068，2026-12-09）
- **事故**：demo2 整合包进世界时崩（crash-2026-12-09_11.51.18-client.txt），报
  `Failed to load registries due to above errors`。日志定位为 RegistryDataLoader 解析
  etbw4 世界生成数据失败——与 Create Energy Compat / 全息地图无关，是 14065 灼焰星
  3 群系拆分时埋下、14066/14067 沿袭的 JSON 错误，此前未实机进世界才暴露。
- **3 类 6 处错误**（全部修复）：
  1. `configured_feature/kausia_ash_ecology.json`、`kausia_small_lava_lake.json` 的
     `type` 写成 `etbw4:kausia_*`（Feature 注册在 `etbw4_core` 命名空间）→ 改
     `etbw4_core:kausia_*`；连带消除 "Unbound values in configured_feature" 报错；
  2. `noise_settings/kausia.json` 地表规则基岩块名 `etbw4_core:minecraft:bedrock`
     非法（冒号两段）→ 改 `minecraft:bedrock`；
  3. 同文件 3 处群系条件用旧字段 `"biome": "etbw4:xxx"` → 1.21.1 的
     `"biome_is": ["etbw4:xxx"]`（反编译 SurfaceRules$BiomeConditionSource 确认
     CODEC 为 `ResourceKey.codec(BIOME).listOf().fieldOf("biome_is")`，必须列表）。
- 校验：与 14067 逐条目 diff 仅 4 项（mods.toml 版本号 + 上述 3 个 JSON）；6 处修复
  全部核对到位，全部 worldgen JSON 可解析、无残留错误前缀。

## §198 崩溃修复：创造物品栏 The stack count must be 1（etbw4 core 14069，2026-12-10）
- **事故**：打开物品栏（含创造模式）即崩 `IllegalArgumentException: The stack count must be 1`，
  崩在 `ModCreativeTabs.lambda$static$1:40`（= KAUSIA_SURFACE_ROCK 的 accept）→ NeoForge
  `EventHooks.onCreativeModeTabBuildContents` 检查展示 stack 无效抛出。
- **根因**：14065 灼焰星 3 群系拆分新增的 5 个方块（kausia_surface_rock / kausia_ash_stone /
  kausia_ash_forest_grass / kausia_ash_wood / kausia_ash_planks）**漏注册 BlockItem**
  （ModItems 静态块 registerSimpleBlockItem 清单未同步），`asItem()` 返回 AIR，
  创造栏 `accept(new ItemStack(AIR))` 触发 NeoForge 无效 stack 检查 → 必崩。
  日志中同期报错 "Unknown registry key in minecraft:item: etbw4_core:kausia_*" 即为佐证
  （5 个方块战利品表解析失败也是同一根因）。
- **修复**：ModItems 补 5 行 registerSimpleBlockItem；程序化核对 ModBlocks 全部 51 个方块
  与 BlockItem 清单（仅 glow_water 液体方块合理无物品）确认无其他遗漏；
  补 kausia_ash_stone 缺失的 item 模型（其余 4 个已有）。
- **顺带修复**：9 个战利品表条件字段格式错误（`"type": "minecraft:random_chance"` →
  `"condition"`，1.21 LootItemConditions 字段名变更）：amber_leaves/amber_log/dense_leaves/
  dense_log/firefly_flower/glass_mushroom/silver_leaves/silver_log（萨莱娅生态掉落）
  + glow_fish（entities）；此前这些表静默解析失败、掉落不生效。
- 校验：与 14068 逐条目 diff = +1 item 模型 + 9 loot 表 + ModItems.class + 版本号；
  编译通过，5 个 BlockItem 常量引用在位。

## §199 14070 — 创造栏防御性加固
- ModCreativeTabs 新增 acceptBlock(Output, Block)：未注册 BlockItem 的方块静默跳过，杜绝 accept(AIR) 触发 "The stack count must be 1" 崩溃。
- 33 处方块创造栏注册全部改走安全路径。
- 包含 14069 全部修复（5 个灼焰星 BlockItem、item 模型、9 个 loot 表 condition 字段）。

---
## §207 灼焰星岩浆湖群系边界完整化 + 小岩浆湖改替换地表层（etbw4 14072，2026-12-11）

### 一、主群系湖 / 火山跨群系截断修复（用户报告：火山切群系后被截断）
- **根因**：细胞型湖（192 格）与火山（160 格）的 placed_feature 带 `biome` 过滤、只挂
  `kausia_biome`——细胞中心靠近群系边界时，跨进烈焰平原 / 灰烬森林区块的那部分
  永远没人画 → 交界处直接截断。
- **修复**：
  1) `KausiaLavaLakeFeature` / `KausiaVolcanoFeature` 加群系判定——细胞中心必须位于
     `kausia_biome` 才"播种"（纯位置函数、跨区块一致，接缝仍对齐）；邻群系不产生新的
     湖 / 火山（用户口径：外面不会再生产新的）。
  2) `kausia_flame_plain` / `kausia_ash_forest` 群系 JSON 补挂 `kausia_lava_lake` +
     `kausia_volcano`（features 第 1 步）——跨界湖 / 火山由邻群系区块补画自己那份，
     交界处先生成完整、不再截断。
- **边界安全**：湖心距当前区块最远 ~121 格（≤8 区块，在 FEATURES 阶段
  `addRequirement(STRUCTURE_STARTS, 8)` 可达半径内）；火山加「底面包围盒与当前区块
  相交才判定群系」的前置距离检查（火山 margin 24 时邻区块距中心最远可达 9 区块，
  超出可达半径），`getBiome` 走 `getUncachedNoiseBiome` 纯噪声函数，无越界崩溃风险。
- 主群系湖的湖体/岩浆河绘制逻辑、火山锥体逻辑均保持现状不动。

### 二、小岩浆湖改「主世界式替换地表层」（用户报告：不规则岩浆湖往上加很奇怪）
- **根因**：旧版 `getHeight(WORLD_SURFACE_WG)` 未减 1，岩浆放在地表上方一格 →
  「抬高的盆座」观感。
- **改版**（KausiaSmallLavaLakeFeature 重写）：
  - 基准面取 `getHeight(...) - 1`（地表实体层），岩浆**替换**地表层向下挖渐浅碗形
    （1~3 层），盆底 kausia_stone 衬砌；池缘一圈基底岩**替换**地表块收边（与原版湖
    石头围堤同构），不再向上堆叠；
  - 落点约束在区块内部（局部 5~10，余量 5 > 池体最大外延 4）→ 池体含收边完整落在
    本区块内，不依赖对邻区块的跨界写入（FEATURES 阶段写入半径仅 1 区块），彻底杜绝
    跨区块 / 跨群系截断；
  - 尺寸口径不变（岩浆面约 18~34 格、rx/rz 2~3 + 0.78~1.22 扰动参差边缘），
    逐列取 min(中心基准, 该列地表) 避免岩浆悬空，池面上方饰层清空。
- 编译坑：重写文件时漏 `FeaturePlaceContext` import。
- 交付：/workspace/etbw4_demo37.3-14072.jar（MD5 028cb582…）。

---
## §208 熔原群系新增「熔雾间歇泉」方块（etbw4 14073，2026-12-11）

### 新方块 kausia_geyser（MagmaMistGeyserBlock）
- **外观**：顶面 = 用户手绘 16×16 气孔贴图（kausia_geyser_top），侧面/底面原样沿用
  熔原岩贴图（cube_bottom_top 模型）；创造栏在熔原岩之后可拿。
- **喷发节律**（用户口径：每格 9~20 秒不等间隔、每轮 5 秒）：计划刻驱动——
  onPlace（特征/玩家放置）排定首次喷发 180~400 gt；tick 内闲置→erupting=true
  排 100 gt（5s）、喷发→erupting=false 再排 180~400 gt，随区块存盘持久化；
  randomTicks 仅作刻丢失自愈（重复排程只影响单轮时长，无副作用）。
- **喷发表现**：客户端 animateTick 喷发期间持续喷 2~3 条 FLAME 主束 + LARGE_SMOKE
  熔雾罩顶 + 1/6 概率 LAVA 火星。
- **灼烧**（用户追加口径：喷射时踩到上面短暂着火 3 秒）：stepOn 喷发态对站顶
  LivingEntity setRemainingFireTicks≥60gt——站立期间每刻刷新、离开后余烬烧满
  3 秒；fireImmune 生物免疫；客户端直接 return 防双端执行。
- **世界生成**：KausiaGeyserFeature 仅挂 kausia_flame_plain（features step1 追加
  etbw4:kausia_geyser，count 3/in_square/biome）——其他群系不生成（用户口径）。
  落点全部在本区块 0~15（无跨界写入），地表必须是熔原岩+上方为空气（避开岩浆湖/
  火山锥），50% 概率向邻块扩 1~2 格气孔小簇。
- 资产：blockstate（erupting 双态同模型）/block+item model/顶面贴图/15 语言/
  loot_table（data/etbw4_core/loot_table/blocks——注意旧方块 loot 全在 etbw4
  命名空间下疑似从未生效，新方块直接放正确命名空间，未动旧文件）。
- 命名空间惯例：worldgen JSON 在 data/etbw4/（biome 引用 etbw4:xxx），代码注册
  在 etbw4_core（configured feature 的 type 写 etbw4_core:kausia_geyser）。
- 交付：/workspace/etbw4_demo37.3-14073.jar。

---
## §209 间歇泉掉落规则 + 生效环境条件（etbw4 14074，2026-12-11）

### 一、掉落规则（用户口径：精准采集镐 + ≥铁镐才掉本体，否则掉普通地表岩）
- 新自定义 loot 条件 `etbw4_core:geyser_proper_tool`（GeyserProperToolCondition，
  注册进 ModLootConditions）：TOOL 参数须为 PickaxeItem 且 Tier≥铁
  （判定法：Tier.getIncorrectBlocksForDrops() 标签不含钻石矿——钻石矿属
  needs_iron_tool，木/石/金镐 incorrect 表均包含，铁+不包含，模组材料同级兼容）
  且 SILK_TOUCH 附魔 >0（1.21.1 Enchantments.SILK_TOUCH 是 ResourceKey，
  经 registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow 取 Holder）。
- loot 表双条目：本体（挂自定义条件）→ 不满足时回退熔原岩
  kausia_flame_plain_rock；survives_explosion 池级条件。爆炸（无 TOOL 参数）只掉熔原岩。

### 二、生效环境条件（用户口径：可当燃烧陷阱布置）
- canErupt 校验（仅在计划刻状态切换时调用，每 9~20s 一次，无逐刻开销）：
  1) 方块下方 20 层内正下方列存在岩浆格作种子，BFS 6 邻接扩散（仅纵向限 ≤
     pos.y-1 ≥ pos.y-20、水平不限），连通岩浆 ≥9 格；
  2) 上方至世界顶无任何 isCollisionShapeFullBlock 完整方块（喷发通道）；
  3) **下界维度（minecraft:the_nether）与灼焰星维度（etbw4:kausia）豁免**，
     直接有效（用户口径）。
- 不满足时保持休眠（tick 里 else 分支继续按 9~20s 间歇重试）——岩浆池/上方通道
  在世界演化中满足后自动激活，形成「布置陷阱」玩法。
- 编译注意：PickaxeItem→DiggerItem→TieredItem.getTier() 可用；
  Tier 1.21.1 已无 getLevel()，等级判定走 incorrect_blocks_for_drops 标签。
- 交付：/workspace/etbw4_demo37.3-14074.jar。

---
## §210 寒涡星风暴天气 BGM（etbw4 14075，2026-12-11）
- 用户提供曲源 `doom_star_battle_music.ogg`（实测 136.2s / 2'16.2"）——按用户口径用作
  **寒涡星风暴天气 BGM**，资源落 `assets/etbw4_core/sounds/cryora_storm_music.ogg`，
  sounds.json 增 `cryora_storm_music`（stream=true）；`ModSounds.CRYORA_STORM_MUSIC` 注册。
- **服务端驱动**：`StormMusicTracker` 每 20 刻扫描在线玩家，位于 `etbw4:cryora` 且
  `PlanetWeatherState.current == STORM` 时 S2C 下发 `StormMusicPayload(true)`，
  风暴结束 / 离开维度下发 false；仅在状态变化时发包（风暴一轮 28000 刻，开销可忽略）。
  PlanetWeatherState 是服务端运行时态，重连 / 跨维度后一个扫描周期内重新同步。
- **客户端播放**：`CryoraStormMusicHandler` 仿 KausiaMusicHandler / BossMusicHandler
  的淡变方案——风暴起播 1.5s 淡入、结束淡出、曲末前 1.5s 交叉淡变无缝循环（136.2s）；
  配置 `cryora_storm_music_enabled`（默认 true）/ `cryora_storm_music_volume`（默认 0.7）。
- 网络反射桥接：Etbw4Network 注册 StormMusicPayload，处理器含客户端专属引用经反射进入，
  保证服务端 dist 安全（同 Boss 音乐链路）。
- 编译坑：`PlanetEnvs.dimension` 是私有字段，须走 `dimension()` 访问器。
- 交付：/workspace/etbw4_demo37.3-14075.jar（MD5 0624c365…）。

## §210 补充：曲源资源改名（14076，2026-12-11）
- 应用户口径，寒涡星风暴 BGM 的曲源资源名由 `cryora_storm_music` 改为
  `cryora_vortex_storm`（ogg / sounds.json / SoundEvent 注册名与 Java 常量同步，
  音频字节不变）；配置键 `cryora_storm_music_enabled` / `_volume` 保持不动。
- 交付：/workspace/etbw4_demo37.3-14076.jar（MD5 见交付记录）。

---
## §211 天气持久化 + 双天气注册 + Windrite 风晶资源链（etbw4 14077，2026-12-11）

### 一、天气按注册 ID 定名 + 双天气
- `WeatherKind` 改带注册 ID：`none` / `vortex_storm`（寒涡风暴，基础极端天气）/
  `windrite_hail`（风晶冰雹，核心资源天气）/ `flame_rain`；旧枚举 `STORM` 更名 `VORTEX_STORM`。
- 寒涡星两种天气自然轮替（合计 70% 概率 / 28,000 刻，各 50%）；风推/斜雪特效两种天气共用
  （冰雹视为风暴的伴随天气）；风晶冰晶生成只在 `windrite_hail` 期间触发（速率保持原样：每 200 刻
  按 64 格网格）；风暴 BGM 仍只绑 `vortex_storm`。
- `/etbw4cheat planet_weather` 字面量节点增 `vortex_storm` / `windrite_hail`（保留 `storm`
  兼容别名）；查询/回显改用注册 ID；提示键新增 `weather.vortex_storm` / `weather.windrite_hail`（15 语言）。

### 二、天气随存档持久化（与主世界天气同理）
- 新建 `PlanetWeatherSavedData`（每维度一份 SavedData，文件 `etbw4_planet_weather.nbt`），
  存 `kind`（注册 ID）+ `until`（绝对 gameTime）；退出重进 / 重启后按剩余时间继续，不再回晴。
- `PlanetWeatherState` 保留静态 API，内部全部转发 SavedData；到期惰性返回 NONE（同原版）。
- 经验：NeoForge 1.21.1 `SavedData.Factory(Supplier, BiFunction<CompoundTag,HolderLookup.Provider,T>)`，
  由 `level.getDataStorage().computeIfAbsent(factory, name)` 挂载。

### 三、Windrite 风晶资源链（官方术语 windrite=风晶）
- 新物品 `windrite_shards`（风晶碎片，主线关键资源）、`windrite_gem`（风晶石）；
  新方块 `windrite_block`（风晶块，9 碎片 / 9 宝石合成，光照 5）；创造栏可拿；程序化 16×16 贴图、
  模型/Blockstate/15 语言齐全。
- 冰晶块 loot 表迁到**正确命名空间** `data/etbw4_core/loot_table/blocks/ice_crystal.json`
  （旧 `data/etbw4/` 路径无效、保留未动）：精准采集→冰晶块自身；徒手/普通工具→碎片 1~3
  （`minecraft:bonus_count` fortune factor=0.38）；爆炸→原版 `survives_explosion` 自然削减，
  不另写规则（用户口径）。
- 配方（均走 data 可配置）：4 碎片→宝石、9 碎片→风晶块、9 宝石→风晶块（上一轮口径保留），
  逆向：风晶块→9 碎片、宝石→4 碎片（无损回收）。
- 交付：/workspace/etbw4_demo37.3-14077.jar（MD5 ffbae7ac…）。

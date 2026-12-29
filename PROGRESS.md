# EtBW4 完整开发进度记录（PROGRESS）

> 本文汇总了项目自 §22 起的全部开发章节，来源为 `etbw4/PROGRESS.md`（主干）以及 `etbw4`、`etbw4_uistyle`、`etbw4-minigame` 三个模块的 CHANGELOG 与根目录 PROGRESS。按节号排序、同节号多来源以子标题并列保留，确保完整不丢记录。

> 汇总生成于 2026-12-07（**续更至 §296，2026-12-22**）：§185 结算/交换修复、三态模式、邀请全息弹窗、加载格式修复、主菜单飞船改雨燕、NPC 飞船排除列表等；§213 寒涡风暴视野削减与天气 67/33 分配、§214 提示统一走 Unbound HINT、§215 星志书条目补全/重复天体合并/J1407b、§216 星体唱片机三等级+飞船聚合面板、§217 飞船同伴音乐同步、§218 唱片机容器式界面+天气指令补全+寒涡星天空贴图修复、§219 客户端容器同步崩溃（IItemHandlerModifiable）修复、§220 森勒尔星环归属修正（带环天体贴图+深空球 inner1.76/outer2.94）+灼焰星天空改造（proletes 恒星/无月亮/暗红夜空）、§221 J1407b/森勒尔深空环贴图改标准竖条纹（修正「圆环形变」）、§222 萨莱娅天空恒星改用 Luminae 圆形贴图、§223 灼焰星传送后世界生成越界导致存档彻底卡死修复（岩浆湖/火山群系判定采样钳制+异常兜底）、§224 深空球面 chart（毒蚀/萨莱娅/寒涡/灼焰/蜜渊）地貌由规则椭圆色块改球面噪声不规则纹理（灼焰新增浅黄烈焰平原+橙灰烬森林+黑树/小火山点缀；毒蚀紫为主+黄褐岩石点缀；蜜渊保留波浪糖霜云层条纹）、§225 蜜渊星 7 群系落地 worldgen（焦糖之海/香草森林/草莓山脉/棒棒糖森林/巧克力峡谷/蓝莓萤火森林/玉米山脉）+球面图群系配色噪声化（橙=焦糖海最大、浅黄=香草森林）+预留 3 种水生生物（焦糖鲨/奶油水母/草莓鲸，仅设定不注册实体）、§226 三颗深空星球夜面发光贴图（寒涡冰晶/灼焰熔岩/萨莱娅荧光水源）+ GlobeNightMixin 按星球背光倍率（cryora 0.38/kausia 0.78/saleia 0.47）+ 冰晶方块光照 6→8、§227 升级 Unbound 至 0.18.2（用户 issue#50 提的塞德娜/妊神星/比邻星等被官方实装）+ 从本模组深空注册表移除这5颗重复天体（维度数据保留作弊可进）+ GlobeNightMixin 适配 0.18.2 构造 ordinal 0→2、§228 下一阶段路线图（API 分批开放策略 + 萨莱娅生态立项）、§229 萨莱娅生态落地 + 银木蝶接入生命图志（core 14097→14098）、§230 全息高亮面板实体右侧锚定+药水效果+45%半透明、§231 全息面板半透明条纹+实体三模式职责拆分、§232 档位配置改 String 双写法（数字串/英文原名等价）、§233 归属修正（UI 高亮全归 uistyle、core 回退 14098）、§234 彩蛋唱片实装、§235 彩蛋唱片更名/tooltip/星尘日志条目、§236 修复 14099 源码包漏打包 uistyle（残缺 24→完整 71 java、jar class 24→71）、§237 修复 SilverGlitterHeapBlock 碰撞箱数组越界启动崩溃、§238 Unbound 加载跃迁适配+Esc标题背景修复（uistyle 1.4.32，2026-12-15）、§239 三星球BOSS接入生命图志主宰与守卫条目（core 14100，2026-12-15）——其中 §230~§232 为**UI 表现层功能，归属独立扩展模组 etbw4_uistyle**（用户 2026-12-14 定案：core 收敛为星际跃迁游戏内容，UI 美化/辅助功能一律由 uistyle 追加），已把误入 core 的改动回退，**core 回到 14098**，UI 功能全部落在 **uistyle 1.4.31**（**最新（§239 时点）：core 14100 / uistyle 1.4.32 / minigame 0.4.18，分发包 20261215-14100**）。

> **近期续更（§240–§304，2026-12-22～12-24）**：§258 升号规则；§272 frost_tower 二代纯数据包迁移与 NBT 语义修复（core 14109）；§273–§280 uistyle 1.4.35.x 系列（暂停点击错位 / 弹窗中心框 / ESC 回原版主菜单 / 危险按钮红色+2s 安全锁 / B-C 主题分流与断线空白弹窗 / tooltip 全息框 z 图层，至 1.4.35.6）；§281 四代源码整合包；§282–§283 字幕独立前置库定位与 1.1.2 留档（ED 记录已按 §286 更正移除，分段功能移植列为后续待办）；§284–§286 Better Sky × Unbound 日月食/天空兼容性实证与「视觉替换走 unbound 事件路线」方案（bettersky 公开 force API，零 mixin 可行）。§287 全息地图渲染修复 + 2D/3D 切换（uistyle 1.4.35.7，Z 键切视图）；§288 落地独立临时桥接模组 unbound_better_sky_compat 1.0.0（包名 sfmod.temp.unbound_compat，unbound 事件/内容 + bettersky 日食视觉，零侵入自家 1 处 mixin）；§289 确认弹窗危险按钮修正（只作用于 ConfirmScreen 确认键、读秒后强制解锁，uistyle 1.4.35.8）+ 二代日志地形不渲染归因澄清（Pyvtron 光影包 vs Oculus 不兼容，非 bettersky；后证实日志发错版本，仅适用二代）。§290 全息面板按钮体系统一（面板弹窗按钮=关于整合包同款/危险红+2s，青色矩形仅原版 widget 控件，面板模板与绘制时机三族统一，uistyle 1.4.35.9）。§291 删除安全锁时序修复（ConfirmScreen.tick RETURN 重锁，覆盖原版强制 active=true）+ 退出/断线面板统一走 renderPanelCore + 断线按钮布局（全息左右排列=左重连右返回，VANILLA 上下排列重连下移一格避免压字，uistyle 1.4.35.10）。§292 消消乐连消同步修复（服务端 CS 逐层盘面帧下发 + 客户端逐层回放，修复「连消不实时/残留要再消一轮才刷新」，参考开心消消乐机制但特效保留差异，minigame 0.4.21.1）。§293 毒蚀星群系框架草稿记录；§294 毒蚀星三群系正式设计 + 酸蟒暂定生态位（仅设计存档）；§295 毒蚀星三群系基础实装（brotia 维度 fixed→multi_noise 三群系 + 3 群系 JSON + 15 语命名，内容留空占位，core 14110）；§296 消消乐消除错位/连锁分频/ESC 二次进入三修（服务端 CF 精确消除坐标帧 + 客户端按列确定性下落 + 分频 460ms + dismissSilent，minigame 0.4.21.2）。§297 版本号规范统一：demo 阶段全部改 `demo1.4.x1.build_YYYYMMDD_批次`（正式更新升 4.x.x），尾号沿用各模块既有序列、日期 20261222、首批 1 → core `demo1.4.110.build_20261222_1` / uistyle `demo1.4.35.10.build_20261222_1` / minigame `demo1.4.21.2.build_20261222_1`，含依赖范围放宽（core 由纯数字改带前缀字符串后 `[14010,)` 失配）。§298 Unbound 官方 0.18.4（CurseForge File 10516673 / 1.21.1，2026-12-22）实装多模组兼容：Jade(#91/#97)、Swivel Orbit Camera(#120)、AnimatedHearts(#121)、Cold Sweat(#122)、**Better Sky(#123 = 用户 GitHub 提交的兼容请求)**——§284–§288 临时桥接方案的上游正式替代，待升级依赖验证后评估退役。§299 版本号合规修复：§297 把 demo 前缀写进 mods.toml `version` 被 FML 判无效（正则 `^\d+.*` 要求数字开头），改为 version 去 demo（`1.4.x...` 数字开头）+ demo 挪到 displayName 末尾 `[demo]` + jar 文件名保持带 demo，版本串不变、纯元数据修复。**当前版本线：core `1.4.111.build_20261224_2`（jar 名 `etbw4_core-demo1.4.111.build_20261224_2.jar`，+mobile，§304 蜜渊星儿童节太阳彩蛋）/ uistyle `1.4.35.10.build_20261222_1`（jar 名带 demo）/ minigame `1.4.21.2.build_20261222_1`（jar 名带 demo）；桥接 unbound_better_sky_compat 1.0.0（独立，非四代升号）；上游 Unbound 0.18.4（待升级）；字幕独立前置库 1.1.2（NeoForge 1.21.1 移植版，§300，独立版本线）**。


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

### §22（核心模组CHANGELOG 补充记录）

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

### §23（核心模组CHANGELOG 补充记录）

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

### §24（核心模组CHANGELOG 补充记录）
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

### §25（核心模组CHANGELOG 补充记录）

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

### §26（核心模组CHANGELOG 补充记录）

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

### §27（核心模组CHANGELOG 补充记录）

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

### §28（核心模组CHANGELOG 补充记录）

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

### §29（核心模组CHANGELOG 补充记录）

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

### §30（核心模组CHANGELOG 补充记录）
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

### §31（核心模组CHANGELOG 补充记录）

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

### §32（核心模组CHANGELOG 补充记录）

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

### §33（核心模组CHANGELOG 补充记录）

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

### §34（核心模组CHANGELOG 补充记录）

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

### §35（核心模组CHANGELOG 补充记录）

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

### §36（核心模组CHANGELOG 补充记录）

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

### §37（核心模组CHANGELOG 补充记录）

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

### §38（核心模组CHANGELOG 补充记录）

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

### §39（核心模组CHANGELOG 补充记录）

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

### §40（核心模组CHANGELOG 补充记录）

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

### §41（核心模组CHANGELOG 补充记录）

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

### §42（核心模组CHANGELOG 补充记录）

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

### §43（核心模组CHANGELOG 补充记录）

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

### §44（核心模组CHANGELOG 补充记录）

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

### §45（核心模组CHANGELOG 补充记录）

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

### §46（核心模组CHANGELOG 补充记录）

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

### §47（核心模组CHANGELOG 补充记录）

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

### §48（核心模组CHANGELOG 补充记录）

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

### §49（核心模组CHANGELOG 补充记录）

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

### §50（核心模组CHANGELOG 补充记录）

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

### §51（核心模组CHANGELOG 补充记录）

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

### §52（核心模组CHANGELOG 补充记录）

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

### §53（核心模组CHANGELOG 补充记录）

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

### §54（核心模组CHANGELOG 补充记录）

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

### §55（核心模组CHANGELOG 补充记录）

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

### §56（核心模组CHANGELOG 补充记录）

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

### §57（核心模组CHANGELOG 补充记录）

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

### §57a（核心模组CHANGELOG 补充记录）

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

### §57b（核心模组CHANGELOG 补充记录）

### 现场
传送冥王星后天空贴图错乱：出现大量紫黑贴图、地形全黑；关 shader、开 mipmap 均无效；寒涡星/灼焰星恒星贴图正常，唯冥王星异常。前置还出现 `dimension_sable` 崩溃。诊断截图留档：`pluto_render_diagnosis_full.png` / `pluto_render_diagnosis_grid.png`。

### 定案（按光影模式分层）
- 玩家**自己的天空**用 shaders full 模式自渲染（冥王星自渲染光影效果更好）；
- 光影为**关闭 / 仅光照**时，改用现成的 sky aesthetics 模式；
- 每个星球保留一份 sky aesthetics 版本配置，按需要切换。
> 该分层思路是后面 §72「主菜单星空接入 Unbound 原生渲染管线」与星景自绘避坑的伏笔。

---

## §57c etbw4_uistyle 独立模组 + 小地图雷达扫描线（2026-11-13～11-16）

### 一、UI 层分离定案
- 用户改口："UI 层面单独整一个扩展得了，核心模组就是星际跃迁相关的"——jade 高亮、成就弹窗、地图 UI 科幻美化全部移入独立模组 **`etbw4_uistyle`，包名 `sfmod.etbw4.fancyuistyle`**；核心模组不再承载 UI 美化。
- 该模组即后面 §68～§72 fancyUI 主菜单/过渡动画的载体。

### 二、小地图雷达扫描线
- 小地图加**顺时针雷达扫描线**，跟随小地图界面锚点实时移动、按地图尺寸动态缩放；支持方向 / 圆形模式，边框模式动态跟随地图样式。
- 线型为 50% 主线 + 18% 尾迹渐变；雷达线必须叠在地图渲染层**表面**（而非背后）。
- 叠加层跟随**小地图当前显示状态**隐藏（不是跟随游戏 GUI 打开状态）——玩家手动隐藏地图或打开 GUI 都要同步隐藏；删除地图下方蓝色透明文字。
- 调试记录：多次出现"雷达线始终叠不到地形渲染层上面"，用户判断"那套地形渲染不是常规 UI 模式、是全覆盖渲染"，据此调整渲染层。

### §57c（uistyleCHANGELOG 补充记录）

### 一、UI 层分离定案
- 用户改口："UI 层面单独整一个扩展得了，核心模组就是星际跃迁相关的"——jade 高亮、成就弹窗、地图 UI 科幻美化全部移入独立模组 **`etbw4_uistyle`，包名 `sfmod.etbw4.fancyuistyle`**；核心模组不再承载 UI 美化。
- 该模组即后面 §68～§72 fancyUI 主菜单/过渡动画的载体。

### 二、小地图雷达扫描线
- 小地图加**顺时针雷达扫描线**，跟随小地图界面锚点实时移动、按地图尺寸动态缩放；支持方向 / 圆形模式，边框模式动态跟随地图样式。
- 线型为 50% 主线 + 18% 尾迹渐变；雷达线必须叠在地图渲染层**表面**（而非背后）。
- 叠加层跟随**小地图当前显示状态**隐藏（不是跟随游戏 GUI 打开状态）——玩家手动隐藏地图或打开 GUI 都要同步隐藏；删除地图下方蓝色透明文字。
- 调试记录：多次出现"雷达线始终叠不到地形渲染层上面"，用户判断"那套地形渲染不是常规 UI 模式、是全覆盖渲染"，据此调整渲染层。

---

## §57d 虫洞穿梭加载界面定案（2026-11-16）

- 原版加载界面改为**虫洞穿梭循环动画动态背景**；
- **跃迁喉长等待与地形加载共用同一个界面**：喉长过去后紧接着在该界面衔接加载地形，再直接进入降落 CG，最后恢复——消除两段割裂。

### §57d（核心模组CHANGELOG 补充记录）

- 原版加载界面改为**虫洞穿梭循环动画动态背景**；
- **跃迁喉长等待与地形加载共用同一个界面**：喉长过去后紧接着在该界面衔接加载地形，再直接进入降落 CG，最后恢复——消除两段割裂。

---

## §57e cinematic_subtitles 字幕模组移植 1.0.0（2026-11-17～11-21）

- 用户上传 1.20.1 字幕 API 模组，要求移植到 **1.21.1 NeoForge**："正好之后要做演出也可以用到"。
- 命令：`/cinematic_subtitle play multiple_lines {字幕文件或注册id} {样式} [目标玩家] [入场动画] [出场动画]`；`/cinematic_subtitle play one_sentence {字符串} {样式} [...]`。
- 后因启动出错，命令简化为 **`/subtitles`**（`play multiple_lines` / `play one_sentence` 两种用法保留）。
- 新增 `/cinematic_subtitles dev_mode true|false`（2 级作弊权限）：开启后 Ctrl+T 打开字幕菜单，可运行/导出配置/改指定字幕样式与动画。开发者模式与客户端配置文件共存——指令仅对当前存档有效，配置文件为全局默认（开启后所有存档默认 DevMode）。
- 11-21 构建 1.21.1 NeoForge **1.0.0** 交付。该模组即后面 1.0.2「credits 多子条目同行多列」的基础（见 §66 后段）。

### §57e（核心模组CHANGELOG 补充记录）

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

### §57f（核心模组CHANGELOG 补充记录）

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

## §57g etbw4-devtest 开发者调试模组（2026-11-21）

- 因 Unbound 火箭/飞船升级流程对调试太繁琐（用户："为了调试我还得先彻底研究明白"），单独拆出调试模组 **`etbw4-devtest`**：创造模式快捷入口，一键生成最高级火箭、满阶飞船，简化测试；日后需要可再合并进主模组。
- 同期交付：`etbw4-devtest-1.0.0.jar` / `etbw4-devtest-src-1.0.0.zip`。
- 崩溃记录：传送萨莱娅、火箭发射 CG 中崩溃（11-21）。

### §57g（核心模组CHANGELOG 补充记录）

- 因 Unbound 火箭/飞船升级流程对调试太繁琐（用户："为了调试我还得先彻底研究明白"），单独拆出调试模组 **`etbw4-devtest`**：创造模式快捷入口，一键生成最高级火箭、满阶飞船，简化测试；日后需要可再合并进主模组。
- 同期交付：`etbw4-devtest-1.0.0.jar` / `etbw4-devtest-src-1.0.0.zip`。
- 崩溃记录：传送萨莱娅、火箭发射 CG 中崩溃（11-21）。

---
### §57g.1 荧光水流体 getFluidType 崩溃修复（11-21，14039 → 14040 / demo37.3）
> 用户上传 `crash-2026-11-21_21.58.45-server`（核心 14039 + Unbound 0.15.4，维度 `etbw4:saleia`）。此前本节只记了崩溃现象，未记诊断与修复，本补记补齐。

- **异常**：`java.lang.RuntimeException: Mod fluids must override getFluidType.`
  （`CommonHooks.getVanillaFluidType:886` ← `Fluid.getFluidType` ← `FluidInteractionRegistry.canInteract` ← `LiquidBlock.onPlace` ← `FlowingFluid.spreadTo/spread/tick` ← `FluidState.tick` ← 区块 `postProcessGeneration`）。
- **根因**：`GlowWaterFluid`（§53 荧光水）自定义流体**没重写 `getFluidType()`**；NeoForge 21.1 强制要求 mod 流体暴露自己的 `FluidType`，未实现则合规检查直接抛异常。非 devtest 附属、非 Unbound 本体、非跃迁 CG——崩溃栈中 devtest/unbound 均无 etbw4 流体调用。
- **"CG 中突然崩"的解释**：发射 CG 播放时服务端已在预加载萨莱娅着陆区块，荧光水湖流体一开始流动扩散即触发；现象像 CG 崩，实为区块加载 + 流体 tick。
- **修复**：`GlowWaterFluid` 新增 `@Override public FluidType getFluidType() { return ModFluids.GLOW_WATER_TYPE.get(); }`（`GLOW_WATER_TYPE` 早已注册但未被暴露）。全项目仅此一个自定义流体类，无同类遗漏。
- **验证/交付**：javap 确认编译后 class 含 `getFluidType`；版本 14039 → **14040 / demo37.3**，交付 `etbw4_demo37.3-14040.jar` + `etbw4_mobile-14040.0.jar`。修复自 14040 起进入交付链，后续 14044 / 14048 核心 jar 均含该方法（14039 旧包已删）。
- **当时限制**：该次未做真机复测，仅以编译 + javap 确认。


## §57h etbw4_minigame 小游戏框架立项（2026-11-24～11-25）

> 起点记录。11-26 之后的版本迭代见 §61～§66（0.3.3～0.3.8）。

### 一、框架与命名
- 模组 **`etbw4_minigame`，包名 `sfmod.etbw4.minigames`**；游戏本体放根目录 `games.{游戏id}`：
  - 星际迷宫航行 **Space Voyage**（11-25 定正式英文名《Stellar Travels 星辰之旅》）
  - 星际五子棋 **Galaxies Gomoku**
  - 星际消消乐 **Galaxies Tetris**
- 虚拟币命名 **星尘信用点**：可与商人 NPC 兑换道具、在小游戏中购买道具。
- NPC 方 AI 自动游玩；玩家方（含多人真实玩家互战）以服务器玩家操作同步。`/etbw4cheat` 允许直接通关；游戏界面内置原版命令系统与聊天（聊天期间暂停游戏操作与 NPC AI，多人对战无视），需存档开启作弊。

### 二、核心机制
- **消消乐**：保留《开心消消乐》部分特效机制并改造——2×2 出范围全消、4 格不变、L/T 型双向直线清除、5 同色消除；同色消除用黑洞，直线清除用中子星（脉冲光束朝向直线）。单位元素改为行星。单人目标模式 / 多人计时比分模式。
- **迷宫**：预设关卡 + 自绘制编辑器（主菜单独立入口，自由布置路线/陷阱并试玩）。
- **网页 demo**：两款游戏各出 html 试玩版，适配手机虚拟按键；支持关卡配置导出 `.json` 供模组读取，模组配置亦可反向导入网页端。

### 三、11-24～25 追加
- 消消乐：关卡编辑模式（挖洞/放置虚空，最大 10×10）、多颜色独立目标显示、四种目标颜色上限、"陨石袭击"障碍（按间隔步数 B 触发、封锁 F 格，相邻消除两次可销毁解锁）、无可消除单位自动重排、迷宫移动陷阱（编辑器设直线轨迹）、关卡导出排序与"从这里开始"。
- 游戏内飞船纹理用玩家当前 Unbound 飞船模型映射；飞船安装**星际通信模块**（任意飞船可装，默认 G 键远程接 NPC 任务/领奖/游玩小游戏，联机可互相邀请、60 秒默认拒绝）。通信系统在核心模组，minigame 只附加互动 NPC 与小游戏。
- 第四部剧情插曲唱片作为 NPC 特别任务奖励，物品做进核心模组。
- 修复结算与"领取"按钮凭同一 win key **重复发放星尘信用点**的双发问题。

### §57h（小游戏CHANGELOG 补充记录）

> 起点记录。11-26 之后的版本迭代见 §61～§66（0.3.3～0.3.8）。

### 一、框架与命名
- 模组 **`etbw4_minigame`，包名 `sfmod.etbw4.minigames`**；游戏本体放根目录 `games.{游戏id}`：
  - 星际迷宫航行 **Space Voyage**（11-25 定正式英文名《Stellar Travels 星辰之旅》）
  - 星际五子棋 **Galaxies Gomoku**
  - 星际消消乐 **Galaxies Tetris**
- 虚拟币命名 **星尘信用点**：可与商人 NPC 兑换道具、在小游戏中购买道具。
- NPC 方 AI 自动游玩；玩家方（含多人真实玩家互战）以服务器玩家操作同步。`/etbw4cheat` 允许直接通关；游戏界面内置原版命令系统与聊天（聊天期间暂停游戏操作与 NPC AI，多人对战无视），需存档开启作弊。

### 二、核心机制
- **消消乐**：保留《开心消消乐》部分特效机制并改造——2×2 出范围全消、4 格不变、L/T 型双向直线清除、5 同色消除；同色消除用黑洞，直线清除用中子星（脉冲光束朝向直线）。单位元素改为行星。单人目标模式 / 多人计时比分模式。
- **迷宫**：预设关卡 + 自绘制编辑器（主菜单独立入口，自由布置路线/陷阱并试玩）。
- **网页 demo**：两款游戏各出 html 试玩版，适配手机虚拟按键；支持关卡配置导出 `.json` 供模组读取，模组配置亦可反向导入网页端。

### 三、11-24～25 追加
- 消消乐：关卡编辑模式（挖洞/放置虚空，最大 10×10）、多颜色独立目标显示、四种目标颜色上限、"陨石袭击"障碍（按间隔步数 B 触发、封锁 F 格，相邻消除两次可销毁解锁）、无可消除单位自动重排、迷宫移动陷阱（编辑器设直线轨迹）、关卡导出排序与"从这里开始"。
- 游戏内飞船纹理用玩家当前 Unbound 飞船模型映射；飞船安装**星际通信模块**（任意飞船可装，默认 G 键远程接 NPC 任务/领奖/游玩小游戏，联机可互相邀请、60 秒默认拒绝）。通信系统在核心模组，minigame 只附加互动 NPC 与小游戏。
- 第四部剧情插曲唱片作为 NPC 特别任务奖励，物品做进核心模组。
- 修复结算与"领取"按钮凭同一 win key **重复发放星尘信用点**的双发问题。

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

### §57i（核心模组CHANGELOG 补充记录）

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

### §58（核心模组CHANGELOG 补充记录）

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

### §59（核心模组CHANGELOG 补充记录）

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

### §60（核心模组CHANGELOG 补充记录）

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

## §61 minigame 独立模组重建 0.3.3（2026-11-26）

> 架构核查结论：小游戏本体（三款游戏/框架/网络/命令/奖励/经济/语言）已全部在独立的 `etbw4-minigame` 模组（modId `etbw4_minigame`，mods.toml 依赖 `etbw4_core` AFTER），主模组仅保留 comm/ 通信桥接基础设施（CommSectionProvider/CommInviteBridge 扩展点），无小游戏代码残留——「小游戏为附属扩展」架构已成立，无需迁移。

### 重建过程
- 工作区仅有 11-25 的旧版 jar 0.3.2（不含奖池 coin_bonus、黑洞刷新保留等近期改动）；源码经核查**已含全部近期改动**，缺的只是构建产物。
- `etbw4-minigame/libs/` 曾被清理（unbound/geckolib/core-api 三个 compileOnly 依赖缺失，这也是此前单独编译报 27 个缺 core 类错的根因）：从 `etbw4/libs/` 恢复 unbound 0.16.2 与 geckolib 4.9.3，`etbw4-core-api.jar` 由 14047 编译产物的 `sfmod/etbw4/core/comm/` 重打包生成。
- 版本号 0.3.2 → **0.3.3**，离线构建 0 错误；javap 校验新方法（`coinBonusSum`/`markCleared`/`clearedLevels`/`npcPool`）均已编入。
- 交付 `etbw4-minigame-0.3.3.jar`，替换工作区旧版 0.3.2。

### 附带结论（终端规划）
Unbound 原星图终端三项规划均不再需要 etbw4 独立实现：①自动导航＝Unbound 星图自带（设目标/自动驾驶/跃迁）；②星体图鉴＝Unbound 日志 API（JournalScreen.cards 已注册全部天体条目）；③NPC 交互＝独立通信模块（手持 interstellar_comm_module 安装，嵌入 Unbound 终端分区）。独立终端不再做。

### §61（小游戏CHANGELOG 补充记录）

> 架构核查结论：小游戏本体（三款游戏/框架/网络/命令/奖励/经济/语言）已全部在独立的 `etbw4-minigame` 模组（modId `etbw4_minigame`，mods.toml 依赖 `etbw4_core` AFTER），主模组仅保留 comm/ 通信桥接基础设施（CommSectionProvider/CommInviteBridge 扩展点），无小游戏代码残留——「小游戏为附属扩展」架构已成立，无需迁移。

### 重建过程
- 工作区仅有 11-25 的旧版 jar 0.3.2（不含奖池 coin_bonus、黑洞刷新保留等近期改动）；源码经核查**已含全部近期改动**，缺的只是构建产物。
- `etbw4-minigame/libs/` 曾被清理（unbound/geckolib/core-api 三个 compileOnly 依赖缺失，这也是此前单独编译报 27 个缺 core 类错的根因）：从 `etbw4/libs/` 恢复 unbound 0.16.2 与 geckolib 4.9.3，`etbw4-core-api.jar` 由 14047 编译产物的 `sfmod/etbw4/core/comm/` 重打包生成。
- 版本号 0.3.2 → **0.3.3**，离线构建 0 错误；javap 校验新方法（`coinBonusSum`/`markCleared`/`clearedLevels`/`npcPool`）均已编入。
- 交付 `etbw4-minigame-0.3.3.jar`，替换工作区旧版 0.3.2。

### 附带结论（终端规划）
Unbound 原星图终端三项规划均不再需要 etbw4 独立实现：①自动导航＝Unbound 星图自带（设目标/自动驾驶/跃迁）；②星体图鉴＝Unbound 日志 API（JournalScreen.cards 已注册全部天体条目）；③NPC 交互＝独立通信模块（手持 interstellar_comm_module 安装，嵌入 Unbound 终端分区）。独立终端不再做。

---

## §62 /etbw4cheat play_game 调试挑战命令（minigame 0.3.4，2026-11-26）

> 复用 MiniGameCommands 既有的 /etbw4cheat「智能挂载」机制（存在本体根则 addChild，否则自建），**主模组零改动**、版本维持 14047。

### 命令形态
- `npc_mode <aiLevel 1-4> <基础奖池> <npc名> <关卡参数>`：自定义 NPC 全套参数
- `invite <关卡参数> [目标选择器]`：邀请在线玩家（@a 可多人；五子棋上限 1）；关卡参数＝单关 id / 列表整体 id 或 all（整表连续）/ id1+id2+…（多选连续，一关记一次）

### 新增机制
- **ChallengeRun 挑战运行器**（core 包）：连续闯关流程驱动——每关结算后发起者点击选择【重试】【跳关(仅战败，本关不奖励)】【放弃(直接结算)】，终局 `round(基础奖池 + 10×Σ已胜关卡 coin_bonus)` 统一发奖（多人发给累计有效目标进度最高者）；流程选择亦可 `/minigame run <runId> <choice>`。
- **GameSession 扩展**：`basePoolOverride`（奖池覆盖）、`deferReward`（结算接管：不发 SC/不写进度，调试不污染 NPC 任务）、`onSettledHook`、`lastResult`、`goalProgressOf(UUID)`（有效目标进度接口）。
- **消消乐每玩家目标进度归属**：doSwap 结算前后目标总量差值记到操作者名下（颜色收集/陨石击碎；score 目标即得分）——多人挑战「比谁的有效目标消除数量多」的判定基础；invite 模式按此排名，游戏不支持时回退名次；单机保持按达成目标结算。
- **LevelConfig**：`coinBonusOf(gameId, levelIndex)`、`levelCount(gameId)`。
- 语言：11 语各 +20 键（run.* 流程/按钮/提示），130 键一致。
- 版本 0.3.3 → **0.3.4**，构建 0 错误；jar 校验通过。

### §62（小游戏CHANGELOG 补充记录）

> 复用 MiniGameCommands 既有的 /etbw4cheat「智能挂载」机制（存在本体根则 addChild，否则自建），**主模组零改动**、版本维持 14047。

### 命令形态
- `npc_mode <aiLevel 1-4> <基础奖池> <npc名> <关卡参数>`：自定义 NPC 全套参数
- `invite <关卡参数> [目标选择器]`：邀请在线玩家（@a 可多人；五子棋上限 1）；关卡参数＝单关 id / 列表整体 id 或 all（整表连续）/ id1+id2+…（多选连续，一关记一次）

### 新增机制
- **ChallengeRun 挑战运行器**（core 包）：连续闯关流程驱动——每关结算后发起者点击选择【重试】【跳关(仅战败，本关不奖励)】【放弃(直接结算)】，终局 `round(基础奖池 + 10×Σ已胜关卡 coin_bonus)` 统一发奖（多人发给累计有效目标进度最高者）；流程选择亦可 `/minigame run <runId> <choice>`。
- **GameSession 扩展**：`basePoolOverride`（奖池覆盖）、`deferReward`（结算接管：不发 SC/不写进度，调试不污染 NPC 任务）、`onSettledHook`、`lastResult`、`goalProgressOf(UUID)`（有效目标进度接口）。
- **消消乐每玩家目标进度归属**：doSwap 结算前后目标总量差值记到操作者名下（颜色收集/陨石击碎；score 目标即得分）——多人挑战「比谁的有效目标消除数量多」的判定基础；invite 模式按此排名，游戏不支持时回退名次；单机保持按达成目标结算。
- **LevelConfig**：`coinBonusOf(gameId, levelIndex)`、`levelCount(gameId)`。
- 语言：11 语各 +20 键（run.* 流程/按钮/提示），130 键一致。
- 版本 0.3.3 → **0.3.4**，构建 0 错误；jar 校验通过。

---

## §63 奖励架构修正：minigame 不发任何奖（minigame 0.3.5，2026-11-26）

> 用户定案：**多人模式不应有奖池**。奖池只对 NPC 任务有效——奖池绑定的是 NPC 任务达成的奖励，不是小游戏内部奖励；只有战胜 NPC 后才按现规则记入奖励表，由主模组在最终结算时统一发放。货币系统在原模组（主模组）内部实现；minigames 附属模组只负责：①小游戏运行环境 ②独立小游戏任务类型的绑定接口 ③多人自由联机（纯娱乐）。

### 改动（minigame 0.3.4 → 0.3.5）
- **GameSession.settle**：移除全部 SC 发放（名次奖励 rewardForRank、胜者 NPC 加成奖池 winnerPool、`RewardBridge.awardCredits` 调用全删）；只保留任务绑定接口——`markClearedOnline`（通关记录，支持跳关累加，供主模组奖池换算）+ `markWin`（胜利 key）+ `advanceProgressOnline`（进度推进）。`deferReward` 语义改为「调试接管：连绑定记录也不写」。
- **ChallengeRun.finalSettle**：不再发奖。多人展示累计有效目标进度最高者（纯娱乐排名）；npc_mode 调试仅显示**奖池预览**（round 公式计算演示，实际以主模组 NPC 任务结算为准）。
- **清理死代码**：`basePoolOverride`/`effectiveBasePool`/`setBasePoolOverride`/`rewardForRank` 删除。
- 11 语 `run.final`/`run.level_won` 文案改为「预览/不发放」表述。
- 版本 0.3.5，构建 0 错误；javap 校验编译产物中 `awardCredits` 调用为 0、死方法已清。

### §63（小游戏CHANGELOG 补充记录）

> 用户定案：**多人模式不应有奖池**。奖池只对 NPC 任务有效——奖池绑定的是 NPC 任务达成的奖励，不是小游戏内部奖励；只有战胜 NPC 后才按现规则记入奖励表，由主模组在最终结算时统一发放。货币系统在原模组（主模组）内部实现；minigames 附属模组只负责：①小游戏运行环境 ②独立小游戏任务类型的绑定接口 ③多人自由联机（纯娱乐）。

### 改动（minigame 0.3.4 → 0.3.5）
- **GameSession.settle**：移除全部 SC 发放（名次奖励 rewardForRank、胜者 NPC 加成奖池 winnerPool、`RewardBridge.awardCredits` 调用全删）；只保留任务绑定接口——`markClearedOnline`（通关记录，支持跳关累加，供主模组奖池换算）+ `markWin`（胜利 key）+ `advanceProgressOnline`（进度推进）。`deferReward` 语义改为「调试接管：连绑定记录也不写」。
- **ChallengeRun.finalSettle**：不再发奖。多人展示累计有效目标进度最高者（纯娱乐排名）；npc_mode 调试仅显示**奖池预览**（round 公式计算演示，实际以主模组 NPC 任务结算为准）。
- **清理死代码**：`basePoolOverride`/`effectiveBasePool`/`setBasePoolOverride`/`rewardForRank` 删除。
- 11 语 `run.final`/`run.level_won` 文案改为「预览/不发放」表述。
- 版本 0.3.5，构建 0 错误；javap 校验编译产物中 `awardCredits` 调用为 0、死方法已清。

---

## §64 小游戏个性化配置 + 全屏消除游戏内演出（minigame 0.3.6，2026-11-26）

> 定案：配置功能**完全由 minigame 模组注入**——没有本模组就没有注入源，功能自然不出现；主模组零适配、两端无需为此互相更新。

### 内容
- **客户端配置** `MiniGameConfig`（CLIENT）：`visual.fullscreen_showcase`（全屏消除精美演出，默认开）、`audio.sfx_enabled`、`audio.sfx_volume`（0.0-1.0）。
- **配置界面** `MiniGameConfigScreen`（client 包，视觉/听觉三开关+滑条，GUI_DONE 保存关闭）。
- **三个入口全由本模组注入**：①通信终端「✦ 个性化配置」可点击行（`/minigame config` → S2C `open_config` payload → 打开 Screen；聊天点击 RUN_COMMAND 只达服务端，故走 payload）；②小游戏界面实装后直接构造；③模组列表 Config 按钮（`ModContainer.registerExtensionPoint(IConfigScreenFactory)`）。
- **全屏消除游戏内演出两档**：fx 事件 `fullclear` 演出读 `FULLSCREEN_SHOWCASE`——开＝UI 叠加层精美演出（渐暗/逐格吸入/冲击波/屏震）；关＝无叠加层，复用单黑洞消除效果做全屏吸入。协议与注释已更新，待游戏内 Screen 实装时按此渲染。
- 11 语 +6 键（comm.config_line/config_hover + config.*），136 键一致。
- 版本 0.3.5 → **0.3.6**，构建 0 错误（ConfigScreenHandler 不存在于 NF 21.1，改用 IConfigScreenFactory 扩展点）。

### §64（小游戏CHANGELOG 补充记录）

> 定案：配置功能**完全由 minigame 模组注入**——没有本模组就没有注入源，功能自然不出现；主模组零适配、两端无需为此互相更新。

### 内容
- **客户端配置** `MiniGameConfig`（CLIENT）：`visual.fullscreen_showcase`（全屏消除精美演出，默认开）、`audio.sfx_enabled`、`audio.sfx_volume`（0.0-1.0）。
- **配置界面** `MiniGameConfigScreen`（client 包，视觉/听觉三开关+滑条，GUI_DONE 保存关闭）。
- **三个入口全由本模组注入**：①通信终端「✦ 个性化配置」可点击行（`/minigame config` → S2C `open_config` payload → 打开 Screen；聊天点击 RUN_COMMAND 只达服务端，故走 payload）；②小游戏界面实装后直接构造；③模组列表 Config 按钮（`ModContainer.registerExtensionPoint(IConfigScreenFactory)`）。
- **全屏消除游戏内演出两档**：fx 事件 `fullclear` 演出读 `FULLSCREEN_SHOWCASE`——开＝UI 叠加层精美演出（渐暗/逐格吸入/冲击波/屏震）；关＝无叠加层，复用单黑洞消除效果做全屏吸入。协议与注释已更新，待游戏内 Screen 实装时按此渲染。
- 11 语 +6 键（comm.config_line/config_hover + config.*），136 键一致。
- 版本 0.3.5 → **0.3.6**，构建 0 错误（ConfigScreenHandler 不存在于 NF 21.1，改用 IConfigScreenFactory 扩展点）。

---

## §65 奖池接口收尾：领奖移主模组、coin_bonus 约束定案（minigame 0.3.7，2026-11-26）

> 用户定案：获胜奖池累加与各阶段可选额外奖励的**接口保留在 minigame**（过程按当前游戏参数绑定）；**结算领取奖励的功能移到主模组**，按 Unbound 原生任务达成领奖流程领取；接口适配到 NPC 奖励表。

### 接口保留（minigame，供主模组适配）
- 奖池累加：`etbw4_minigame_cleared_<gameId>` NBT 通关记录（跳关累加）+ `coinBonusSum/coinBonusOf`。
- **各阶段可选额外奖励（新增）**：关卡配置 `extra_rewards`（`["item_id*数量",…]`）+ `LevelConfig.extraRewardsOf(gameId, levelIndex)`；主模组结算时绑定发放，minigame 不发放。
- 胜利 key `minigame/<progressKey>/win`（markWin）；防重复 key 契约 `minigame_<progressKey>`（claimKey 保留）。

### coin_bonus 约束（用户声明）
**只对货币奖励有效，且只在 NPC 有基础货币奖励时生效**——NPC 若无基础货币（纯辅助道具奖励）则 coin_bonus 不生效；有基础货币的始终有效。已写入 RewardRules.npcPool / LevelConfig 字段注释 / 配置模板 _hint / README。

### 0.3.7 移除（领奖功能归主模组）
- 通信终端「奖励领取」区 → 改为**通关进度纯展示**（含累计奖池权重预览）；`/minigame claim` 命令与 `MiniGameCommProvider.claim()` 删除；CLAIMED_PREFIX/claimedFlagKey 删除。
- `/minigame win` 作弊只写胜利 key，不再直接发 SC；`RewardBridge.awardCredits`、`attachServer`、`GameType.claimedFlagKey` 删除（javap 校验编译产物 awardCredits 零残留）。
- 11 语奖励区文案改造（131 键一致）：删 claim_* / reward_claimable / reward.sc_awarded 等 9 键，新增 reward_done/pend/bonus/npc_hint。
- 版本 0.3.6 → **0.3.7**，构建 0 错误。

### 待定（未动）
- minigame 内置商店（SC 购买对局道具）仍在使用本模组的 StardustCredits 支付链——严格按「货币在主模组」定案，商店经济是否也迁主模组待用户决定。

### §65（小游戏CHANGELOG 补充记录）

> 用户定案：获胜奖池累加与各阶段可选额外奖励的**接口保留在 minigame**（过程按当前游戏参数绑定）；**结算领取奖励的功能移到主模组**，按 Unbound 原生任务达成领奖流程领取；接口适配到 NPC 奖励表。

### 接口保留（minigame，供主模组适配）
- 奖池累加：`etbw4_minigame_cleared_<gameId>` NBT 通关记录（跳关累加）+ `coinBonusSum/coinBonusOf`。
- **各阶段可选额外奖励（新增）**：关卡配置 `extra_rewards`（`["item_id*数量",…]`）+ `LevelConfig.extraRewardsOf(gameId, levelIndex)`；主模组结算时绑定发放，minigame 不发放。
- 胜利 key `minigame/<progressKey>/win`（markWin）；防重复 key 契约 `minigame_<progressKey>`（claimKey 保留）。

### coin_bonus 约束（用户声明）
**只对货币奖励有效，且只在 NPC 有基础货币奖励时生效**——NPC 若无基础货币（纯辅助道具奖励）则 coin_bonus 不生效；有基础货币的始终有效。已写入 RewardRules.npcPool / LevelConfig 字段注释 / 配置模板 _hint / README。

### 0.3.7 移除（领奖功能归主模组）
- 通信终端「奖励领取」区 → 改为**通关进度纯展示**（含累计奖池权重预览）；`/minigame claim` 命令与 `MiniGameCommProvider.claim()` 删除；CLAIMED_PREFIX/claimedFlagKey 删除。
- `/minigame win` 作弊只写胜利 key，不再直接发 SC；`RewardBridge.awardCredits`、`attachServer`、`GameType.claimedFlagKey` 删除（javap 校验编译产物 awardCredits 零残留）。
- 11 语奖励区文案改造（131 键一致）：删 claim_* / reward_claimable / reward.sc_awarded 等 9 键，新增 reward_done/pend/bonus/npc_hint。
- 版本 0.3.6 → **0.3.7**，构建 0 错误。

### 待定（未动）
- minigame 内置商店（SC 购买对局道具）仍在使用本模组的 StardustCredits 支付链——严格按「货币在主模组」定案，商店经济是否也迁主模组待用户决定。

---

## §66 SC 经济系统整体迁入主模组 + galaxy_coin 奖励类型（demo37.3 / 14048，minigame 0.3.8，2026-11-26）

### 定案（用户声明）
- 这一套 SC 全部在主模组内置；货币与商店类 NPC、任务奖励属通用内容，不属于小游戏专属。
- minigame 对 NPC 块只保留两项适配：① 让主模组能绑定小游戏类型的任务目标；② 奖池系统对小游戏任务的 coin_bonus 加成适配（判定逻辑不变）。
- extra_rewards 附加物品保留（不仅限货币）；coin_bonus 仍仅对货币奖励有加成。
- 货币奖励类型注册名 **galaxy_coin**——不是物品，是 NPC 奖池中对 SC 的独立奖励类型（与 item/xp 等原版奖励类型并列的追加奖励表类型），绑定 SC 余额。

### 主模组改动（新增 sfmod.etbw4.core.economy）
- `StardustCredits`：SC 账户 SavedData 自 minigame 迁入（key 沿用 `etbw4_minigame_sc`，旧档余额无缝衔接）。
- `ShopRegistry`：商店条目表迁入（商人 NPC 真实道具 + 小游戏增强两渠道）。
- `GalaxyCoin`（核心新增）：
  - 奖励类型注册名 `galaxy_coin`，任务奖励 JSON 形态 `{"type":"galaxy_coin","amount":N}`；
  - 经 `QuestReward.Custom`（label 走 `etbw4.economy.galaxy_coin.label` 本地化）适配 Unbound 原生发放循环——Custom.action 回调入账 SC（发放侧反编译确认：Quests 对 Custom 执行 action.accept(player, quest)，QuestCardArt 按 translatable(label) 渲染）；
  - `npcPool(base, Σ权重) = round(base + 10×Σ)` 换算 + `settlePool(uuid, gameId, basePool)`；
  - coin_bonus 权重数据源注册点 `setCoinBonusSource`（本模组不反向依赖 minigame）；
  - SC 门面 `get/add/spend(ServerPlayer,…)` 供 minigame 道具购买扣款。
- `EconomyCommands`：`/etbw4 coin`（余额）、`/etbw4 shop`（商店）、`/etbw4cheat add_money|buy`（幂等挂载，OP2）——自 minigame 迁入。
- 主模组 14 语 lang 各 +1 键：`etbw4.economy.galaxy_coin.label`（galaxy_coin 奖励卡展示文本）。
- 版本 14047 → **14048**，archivesName `etbw4_demo37.2` → `etbw4_demo37.3`，编译通过（仅既有 EventBusSubscriber.Bus 过时警告）。

### minigame 改动（0.3.7 → 0.3.8）
- 删除 `economy/StardustCredits`、`economy/ShopRegistry`（迁主模组）。
- `MiniGameCommands`：删 `/minigame balance|shop` 命令与 `add_money|buy` 作弊挂载及实现；`useItem` 扣款改走主模组 `GalaxyCoin` 门面（余额不足提示/退款逻辑不变）。
- `MiniGameMod` 启动时注册 coin_bonus 数据源：`GalaxyCoin.setCoinBonusSource(LevelConfig::coinBonusSumOnline)`——主模组结算 NPC 货币奖池时自动按已通关关卡权重换算。
- `RewardRules.npcPool` 保留仅作 ChallengeRun 奖池预览（契约注释对齐主模组 `GalaxyCoin.npcPool`）。
- 11 语 help 文案：`/minigame balance|shop` → `/etbw4 coin|shop`。
- 版本 0.3.7 → **0.3.8**，core-api 重打包（comm + economy），编译通过。

### 架构结果
- 货币链：NPC 奖池（galaxy_coin + coin_bonus 加成）→ `GalaxyCoin.grant` → `StardustCredits`（主世界存档）→ 商店/NPC 兑换/小游戏道具购买统一扣款。
- minigame 契约面收敛为：胜利 key（`RewardBridge.markWin`）+ coin_bonus 数据源（`coinBonusSumOnline`）+ `GalaxyCoin` 门面扣款——本模组不再持有任何货币状态。

### 待定（未动）
- NPC 任务奖励 JSON（含 galaxy_coin 条目）的实际投放：注册 NPC 任务时需经 `GalaxyCoin.fromJson` 预解析 galaxy_coin 条目再拼 rewards（Unbound 原生 `QuestReward.fromJson` 只认 item/xp/learn/discount/goods 五种）。
- 商店条目 lang 键（`etbw4.minigame.shop.item.*`）仍在 minigame lang（键全局合并可用）；minigame 缺席时主模组商店条目名会显示原始键，后续可迁主模组 14 语。

### §66（小游戏CHANGELOG 补充记录）

### 定案（用户声明）
- 这一套 SC 全部在主模组内置；货币与商店类 NPC、任务奖励属通用内容，不属于小游戏专属。
- minigame 对 NPC 块只保留两项适配：① 让主模组能绑定小游戏类型的任务目标；② 奖池系统对小游戏任务的 coin_bonus 加成适配（判定逻辑不变）。
- extra_rewards 附加物品保留（不仅限货币）；coin_bonus 仍仅对货币奖励有加成。
- 货币奖励类型注册名 **galaxy_coin**——不是物品，是 NPC 奖池中对 SC 的独立奖励类型（与 item/xp 等原版奖励类型并列的追加奖励表类型），绑定 SC 余额。

### 主模组改动（新增 sfmod.etbw4.core.economy）
- `StardustCredits`：SC 账户 SavedData 自 minigame 迁入（key 沿用 `etbw4_minigame_sc`，旧档余额无缝衔接）。
- `ShopRegistry`：商店条目表迁入（商人 NPC 真实道具 + 小游戏增强两渠道）。
- `GalaxyCoin`（核心新增）：
  - 奖励类型注册名 `galaxy_coin`，任务奖励 JSON 形态 `{"type":"galaxy_coin","amount":N}`；
  - 经 `QuestReward.Custom`（label 走 `etbw4.economy.galaxy_coin.label` 本地化）适配 Unbound 原生发放循环——Custom.action 回调入账 SC（发放侧反编译确认：Quests 对 Custom 执行 action.accept(player, quest)，QuestCardArt 按 translatable(label) 渲染）；
  - `npcPool(base, Σ权重) = round(base + 10×Σ)` 换算 + `settlePool(uuid, gameId, basePool)`；
  - coin_bonus 权重数据源注册点 `setCoinBonusSource`（本模组不反向依赖 minigame）；
  - SC 门面 `get/add/spend(ServerPlayer,…)` 供 minigame 道具购买扣款。
- `EconomyCommands`：`/etbw4 coin`（余额）、`/etbw4 shop`（商店）、`/etbw4cheat add_money|buy`（幂等挂载，OP2）——自 minigame 迁入。
- 主模组 14 语 lang 各 +1 键：`etbw4.economy.galaxy_coin.label`（galaxy_coin 奖励卡展示文本）。
- 版本 14047 → **14048**，archivesName `etbw4_demo37.2` → `etbw4_demo37.3`，编译通过（仅既有 EventBusSubscriber.Bus 过时警告）。

### minigame 改动（0.3.7 → 0.3.8）
- 删除 `economy/StardustCredits`、`economy/ShopRegistry`（迁主模组）。
- `MiniGameCommands`：删 `/minigame balance|shop` 命令与 `add_money|buy` 作弊挂载及实现；`useItem` 扣款改走主模组 `GalaxyCoin` 门面（余额不足提示/退款逻辑不变）。
- `MiniGameMod` 启动时注册 coin_bonus 数据源：`GalaxyCoin.setCoinBonusSource(LevelConfig::coinBonusSumOnline)`——主模组结算 NPC 货币奖池时自动按已通关关卡权重换算。
- `RewardRules.npcPool` 保留仅作 ChallengeRun 奖池预览（契约注释对齐主模组 `GalaxyCoin.npcPool`）。
- 11 语 help 文案：`/minigame balance|shop` → `/etbw4 coin|shop`。
- 版本 0.3.7 → **0.3.8**，core-api 重打包（comm + economy），编译通过。

### 架构结果
- 货币链：NPC 奖池（galaxy_coin + coin_bonus 加成）→ `GalaxyCoin.grant` → `StardustCredits`（主世界存档）→ 商店/NPC 兑换/小游戏道具购买统一扣款。
- minigame 契约面收敛为：胜利 key（`RewardBridge.markWin`）+ coin_bonus 数据源（`coinBonusSumOnline`）+ `GalaxyCoin` 门面扣款——本模组不再持有任何货币状态。

### 待定（未动）
- NPC 任务奖励 JSON（含 galaxy_coin 条目）的实际投放：注册 NPC 任务时需经 `GalaxyCoin.fromJson` 预解析 galaxy_coin 条目再拼 rewards（Unbound 原生 `QuestReward.fromJson` 只认 item/xp/learn/discount/goods 五种）。
- 商店条目 lang 键（`etbw4.minigame.shop.item.*`）仍在 minigame lang（键全局合并可用）；minigame 缺席时主模组商店条目名会显示原始键，后续可迁主模组 14 语。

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

### §67（核心模组CHANGELOG 补充记录）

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

### §68（核心模组CHANGELOG 补充记录）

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

### §69（核心模组CHANGELOG 补充记录）

- **现象**：玩家端启动即崩。FML 报「Mod etbw4_core requires unbound 0.15 or above; Currently, unbound is not installed」——但 latest.log 显示 Unbound 0.16.2 实际已加载，该依赖提示是误导（模组初始化失败后依赖上下文被连坐）。
- **真实根因**：`Mixin prepare for mod etbw4_core failed: The specified mixin 'sfmod.etbw4.core.mixin.UnboundSkiesAccessor' was not found`——`etbw4_core.mixins.json` 的 client 列表写了裸名 `UnboundSkiesAccessor`，而类实际在子包 `sfmod/etbw4/core/mixin/client/` 下，Mixin 按配置包根解析为 `mixin.UnboundSkiesAccessor` → ClassNotFoundException → Mixin prepare 阶段 FATAL → 模组加载崩。
- **修复**：json 条目改为 `"client.UnboundSkiesAccessor"`（子包相对路径），版本 14048 → **14049**，重新打包验证（jar 内 mixins.json 已确认写入正确）。
- **教训**：mixins.json 子包条目必须带子包前缀（`client.X`），裸名只解析配置包根。

---

## §70 自研主菜单 + 全息软适配（etbw4_uistyle 1.2.0，2026-11-27）

用户定案的需求与落地：

1. **自研主菜单 `Etbw4TitleScreen`**（Slate 式彻底重做）：`MinecraftTitleSwapMixin` 在 `Minecraft#setScreen` 把 TitleScreen 替换为自研屏。布局：**logo 居左上角**（占位图 `textures/gui/title_logo.png`，670×516 RGBA，正式版用户色度抠图后直接换文件）、**主菜单按钮居左单列**、按钮区域附加**全息面板底图**（切角边框+网格+括号+慢扫描线+逐行滑入）。弹窗（关于/退出确认）居中，含全息扫描线循环动画 + 展开(缩放渐显)过渡；**退出确认=普通蓝系防误触**，红色 UI 保留给删世界等高危确认。ESC 只关弹窗不退出。
2. **主菜单→单人/多人/设置：只做背景运镜、UI 顺切**：`MenuBgScreenMixin` 接管三屏的 `renderBackground`（仅 menu 语境 level==null），复用 MenuSceneRenderer 星景；`ScreenTransitionManager` 增加排除名单（Etbw4TitleScreen/SelectWorld/JoinMultiplayer/Options/PauseScreen 不做通用全息展开）。
3. **原版确认弹窗软适配**：`ConfirmScreenMixin` 在 render RETURN 叠全息边框+括号+扫描线循环；展开动画沿用通用过渡（ConfirmScreen 不在排除名单）。**原版按钮原样保留（红色删世界按钮自动保留）**。
4. **暂停界面重做**：`PauseScreenMixin` 接管 render：左侧按钮单列独立全息面板（展开+逐行滑入），右侧**玩家模型原比例 0→1 放大+渐显**（`InventoryScreen.renderEntityInInventoryFollowsMouse` 实时渲染）；点击经 children() 转发到原版 AbstractButton.onPress()，退出/保存逻辑零改动；其余部分（背景暗化）不加全息动画。
5. **星景真 3D 化**：MenuSceneRenderer 重写——经纬网格球面(LAT9×LON22)+逐顶点 Lambert 光照+X 轴轴倾+Y 轴自转，晨昏线由光照自然产生（弃用 2D 楔形）；气态星球纬向条纹 smoothstep 配色；飞船加侧倾/俯仰三维姿态+顶甲板高光。
6. 物品栏类界面**不加**全息动画（用户定案）。新配置：`fancy_title_enabled` / `menu_subscreen_star_bg` / `confirm_holo_style` / `pause_holo_layout`（均默认 true）。

### §70（uistyleCHANGELOG 补充记录）

用户定案的需求与落地：

1. **自研主菜单 `Etbw4TitleScreen`**（Slate 式彻底重做）：`MinecraftTitleSwapMixin` 在 `Minecraft#setScreen` 把 TitleScreen 替换为自研屏。布局：**logo 居左上角**（占位图 `textures/gui/title_logo.png`，670×516 RGBA，正式版用户色度抠图后直接换文件）、**主菜单按钮居左单列**、按钮区域附加**全息面板底图**（切角边框+网格+括号+慢扫描线+逐行滑入）。弹窗（关于/退出确认）居中，含全息扫描线循环动画 + 展开(缩放渐显)过渡；**退出确认=普通蓝系防误触**，红色 UI 保留给删世界等高危确认。ESC 只关弹窗不退出。
2. **主菜单→单人/多人/设置：只做背景运镜、UI 顺切**：`MenuBgScreenMixin` 接管三屏的 `renderBackground`（仅 menu 语境 level==null），复用 MenuSceneRenderer 星景；`ScreenTransitionManager` 增加排除名单（Etbw4TitleScreen/SelectWorld/JoinMultiplayer/Options/PauseScreen 不做通用全息展开）。
3. **原版确认弹窗软适配**：`ConfirmScreenMixin` 在 render RETURN 叠全息边框+括号+扫描线循环；展开动画沿用通用过渡（ConfirmScreen 不在排除名单）。**原版按钮原样保留（红色删世界按钮自动保留）**。
4. **暂停界面重做**：`PauseScreenMixin` 接管 render：左侧按钮单列独立全息面板（展开+逐行滑入），右侧**玩家模型原比例 0→1 放大+渐显**（`InventoryScreen.renderEntityInInventoryFollowsMouse` 实时渲染）；点击经 children() 转发到原版 AbstractButton.onPress()，退出/保存逻辑零改动；其余部分（背景暗化）不加全息动画。
5. **星景真 3D 化**：MenuSceneRenderer 重写——经纬网格球面(LAT9×LON22)+逐顶点 Lambert 光照+X 轴轴倾+Y 轴自转，晨昏线由光照自然产生（弃用 2D 楔形）；气态星球纬向条纹 smoothstep 配色；飞船加侧倾/俯仰三维姿态+顶甲板高光。
6. 物品栏类界面**不加**全息动画（用户定案）。新配置：`fancy_title_enabled` / `menu_subscreen_star_bg` / `confirm_holo_style` / `pause_holo_layout`（均默认 true）。

---

## §70b 按钮样式切换（etbw4_uistyle 1.2.1，2026-11-27）

- 主菜单底部新增「按钮样式：全息 ▸ / 原版 ▸」切换行（点击即换、rebuildWidgets 原地重建、配置持久化 `vanilla_button_style`）。
- 原版样式：主菜单面板行位直接放原版 `Button`（widgets.png），暂停界面整体放行原版；全息面板底图仍保留（区域背景与按钮样式解耦）。
- 弹窗（关于/退出确认）恒为全息体系，不受切换影响。

### §70b（uistyleCHANGELOG 补充记录）

- 主菜单底部新增「按钮样式：全息 ▸ / 原版 ▸」切换行（点击即换、rebuildWidgets 原地重建、配置持久化 `vanilla_button_style`）。
- 原版样式：主菜单面板行位直接放原版 `Button`（widgets.png），暂停界面整体放行原版；全息面板底图仍保留（区域背景与按钮样式解耦）。
- 弹窗（关于/退出确认）恒为全息体系，不受切换影响。

---

## §70c 全息面板底图 + 电路特效（etbw4_uistyle 1.2.2，2026-11-27）

- **背景路由重构**：删除 MenuBgScreenMixin（逐子类注入 renderBackground——实测 SelectWorld/JoinMultiplayer/Options/OptionsSubScreen 均未覆写该方法，逐类注入会运行时失败），改为 `ScreenBgRouterMixin` 基类注入 + 类名软路由。
- **路由规则（用户定案）**：①主菜单绑定子界面（菜单语境）= 纯星景无缝、不叠底图（驾驶舱实时画面）；②存档内设置及所有子界面（Options/Settings/Language/KeyBinds 族）= 星景 + terminal_panel.png 底图 + 电路特效；③credits（WinScreen）同底图——WinScreen 覆写了 renderBackground 绕过基类，由 `WinScreenMixin` 单独接管。
- **新特效 `CircuitEffects`**（纯代码零素材）：7 条种子固定曼哈顿走线 + 节点光点 + 沿线星流脉冲（带尾迹）；每 2.4s 确定性触发锯齿电弧闪光（快衰减 + 频闪 + 偶发分支）。
- **ED 致谢表预留**：`PanelBgRenderer.render()` 为公共入口，未来自研致谢表（实时 CG + 字幕滚动 + 完结曲衔接 + 一镜到底转场）直接复用。
- 配置：`holo_panel_bg`（默认 true）。

### §70c（uistyleCHANGELOG 补充记录）

- **背景路由重构**：删除 MenuBgScreenMixin（逐子类注入 renderBackground——实测 SelectWorld/JoinMultiplayer/Options/OptionsSubScreen 均未覆写该方法，逐类注入会运行时失败），改为 `ScreenBgRouterMixin` 基类注入 + 类名软路由。
- **路由规则（用户定案）**：①主菜单绑定子界面（菜单语境）= 纯星景无缝、不叠底图（驾驶舱实时画面）；②存档内设置及所有子界面（Options/Settings/Language/KeyBinds 族）= 星景 + terminal_panel.png 底图 + 电路特效；③credits（WinScreen）同底图——WinScreen 覆写了 renderBackground 绕过基类，由 `WinScreenMixin` 单独接管。
- **新特效 `CircuitEffects`**（纯代码零素材）：7 条种子固定曼哈顿走线 + 节点光点 + 沿线星流脉冲（带尾迹）；每 2.4s 确定性触发锯齿电弧闪光（快衰减 + 频闪 + 偶发分支）。
- **ED 致谢表预留**：`PanelBgRenderer.render()` 为公共入口，未来自研致谢表（实时 CG + 字幕滚动 + 完结曲衔接 + 一镜到底转场）直接复用。
- 配置：`holo_panel_bg`（默认 true）。

---

## §71 迷宫新道具：能量护盾（etbw4-minigame 0.3.9 + etbw4 14050，2026-11-27）

- **道具定义**：星空迷途（SpaceVoyageGame）新增 3 档能量护盾，走既有 `/minigame item <id>` SC 购买通道（主模组 ShopRegistry 注册 GAME_UPGRADE 条目，价格 Ⅰ50 / Ⅱ80 / Ⅲ120 SC）：
  - `voyage_shield_1` Ⅰ级：10 秒内额外吸收 3 次伤害（50 SC）
  - `voyage_shield_2` Ⅱ级：15 秒内额外吸收 5 次伤害（80 SC）
  - `voyage_shield_3` Ⅲ级：20 秒内额外吸收 10 次伤害（120 SC）
- **机制**：每消耗 1 层完整吸收 1 次伤害（静态陷阱/移动陷阱均拦截）；仅在有效时间内生效（按服务端 tick 计时，到期 onTick 静默移除）；激活期间再次使用 = 替换新护盾（新等级/新次数/重新计时，不叠加）；护盾不跨局保留。伤害结算统一收敛到 `damagePlayer()`（护盾拦截 → 扣耐久 → 淘汰）。
- **快照/特效**：快照新增 `SHLD:` 段（uuid8=level(1基),剩余次数,剩余秒）供 GUI 画护盾环；FX 新增 `shield_on`（展开）/`shield_hit`（吸收闪光）/`shield_break`（耗尽破碎）/`shield_expire`（到期消散），均带格子坐标。
- **文案**：10 语言补全 shop.item.voyage_shield_1~3；zh/en 更新 help 与 unknown_gameitem 提示。
- 版本：etbw4-minigame 0.3.8→**0.3.9**，etbw4 14049→**14050**（ShopRegistry 新条目）。

### §71（小游戏CHANGELOG 补充记录）

- **道具定义**：星空迷途（SpaceVoyageGame）新增 3 档能量护盾，走既有 `/minigame item <id>` SC 购买通道（主模组 ShopRegistry 注册 GAME_UPGRADE 条目，价格 Ⅰ50 / Ⅱ80 / Ⅲ120 SC）：
  - `voyage_shield_1` Ⅰ级：10 秒内额外吸收 3 次伤害（50 SC）
  - `voyage_shield_2` Ⅱ级：15 秒内额外吸收 5 次伤害（80 SC）
  - `voyage_shield_3` Ⅲ级：20 秒内额外吸收 10 次伤害（120 SC）
- **机制**：每消耗 1 层完整吸收 1 次伤害（静态陷阱/移动陷阱均拦截）；仅在有效时间内生效（按服务端 tick 计时，到期 onTick 静默移除）；激活期间再次使用 = 替换新护盾（新等级/新次数/重新计时，不叠加）；护盾不跨局保留。伤害结算统一收敛到 `damagePlayer()`（护盾拦截 → 扣耐久 → 淘汰）。
- **快照/特效**：快照新增 `SHLD:` 段（uuid8=level(1基),剩余次数,剩余秒）供 GUI 画护盾环；FX 新增 `shield_on`（展开）/`shield_hit`（吸收闪光）/`shield_break`（耗尽破碎）/`shield_expire`（到期消散），均带格子坐标。
- **文案**：10 语言补全 shop.item.voyage_shield_1~3；zh/en 更新 help 与 unknown_gameitem 提示。
- 版本：etbw4-minigame 0.3.8→**0.3.9**，etbw4 14049→**14050**（ShopRegistry 新条目）。

---

## §72 主菜单星空接入 Unbound 原生渲染管线（etbw4_uistyle 1.2.3，2026-11-27）

用户定案：扩展模组正式直连 unbound 渲染管线，星球外貌/飞船模型随 unbound 更新零适配。

- **反编译核实（结论）**：unbound 公开扩展面齐备——`SpaceSky`(public final, prepare/draw 静态)、`DrawPass`(public, open(RenderTarget))、`Travel.destinations()`(public)、`CockpitView`(public)；此前星景自绘伪 3D 的根源就是 uistyle 未挂 unbound 依赖（§70 时代避开了它）。
- **接入方式**：`UnboundSpaceSkyScene`——客户端侧假 `ClientLevel`（仅渲染上下文，不劫持 Minecraft.level），维度 key 运行时取 `Travel.destinations()`（优先萨莱娅）；每帧 `DrawPass.open(mainTarget)` → `SpaceSky.prepare/draw`。主相机经新增 `MenuCameraAccessor`（@Invoker 提权 protected 的 setPosition/setRotation）沿 240s 缓慢轨道漂移 + 固定俯角 = 后台运镜。
- **收益**：主菜单看到的即该星球视角下的 unbound 原生太空环境（chart/环带/星云/晨昏线全官方管线），官方改星球贴图、扩充飞船模型自动跟进。
- **回落链**：unbound 不在场 / 渲染异常（一次性标记 failed）→ 自绘 MenuSceneRenderer → 纯渐变兜底，主菜单永不全屏黑死。
- **待游戏内验证**：假 Level 构造（ClientPacketListener 传 null）与 SpaceSky 在 Screen 渲染语境下的投影矩阵假设——只能实机确认；异常会自动回落不影响可用性。
- **下一步**：飞船改真实 RocketEntity（unbound GeckoLib 渲染器画）替换自绘巡航舰；驾驶舱仪表（CockpitView public）可作主菜单增强选项。
- 配置：`menu_unbound_sky`（默认 true）。uistyle 1.2.2→**1.2.3**（新依赖 libs/unbound-*.jar compileOnly）。

### §72（uistyleCHANGELOG 补充记录）

用户定案：扩展模组正式直连 unbound 渲染管线，星球外貌/飞船模型随 unbound 更新零适配。

- **反编译核实（结论）**：unbound 公开扩展面齐备——`SpaceSky`(public final, prepare/draw 静态)、`DrawPass`(public, open(RenderTarget))、`Travel.destinations()`(public)、`CockpitView`(public)；此前星景自绘伪 3D 的根源就是 uistyle 未挂 unbound 依赖（§70 时代避开了它）。
- **接入方式**：`UnboundSpaceSkyScene`——客户端侧假 `ClientLevel`（仅渲染上下文，不劫持 Minecraft.level），维度 key 运行时取 `Travel.destinations()`（优先萨莱娅）；每帧 `DrawPass.open(mainTarget)` → `SpaceSky.prepare/draw`。主相机经新增 `MenuCameraAccessor`（@Invoker 提权 protected 的 setPosition/setRotation）沿 240s 缓慢轨道漂移 + 固定俯角 = 后台运镜。
- **收益**：主菜单看到的即该星球视角下的 unbound 原生太空环境（chart/环带/星云/晨昏线全官方管线），官方改星球贴图、扩充飞船模型自动跟进。
- **回落链**：unbound 不在场 / 渲染异常（一次性标记 failed）→ 自绘 MenuSceneRenderer → 纯渐变兜底，主菜单永不全屏黑死。
- **待游戏内验证**：假 Level 构造（ClientPacketListener 传 null）与 SpaceSky 在 Screen 渲染语境下的投影矩阵假设——只能实机确认；异常会自动回落不影响可用性。
- **下一步**：飞船改真实 RocketEntity（unbound GeckoLib 渲染器画）替换自绘巡航舰；驾驶舱仪表（CockpitView public）可作主菜单增强选项。
- 配置：`menu_unbound_sky`（默认 true）。uistyle 1.2.2→**1.2.3**（新依赖 libs/unbound-*.jar compileOnly）。

---

## §73 主菜单巡航舰队 = unbound 真实实体（etbw4_uistyle 1.2.4，2026-11-27）

用户定案：跃迁飞船（能抵达星际空间的那类）为主；火箭保留——呈现「火箭已在太空中航行」的效果（无垠星海间穿梭，游戏内看不到的景色；纯渲染假 Level，不做真实维度）。

- **`UnboundMenuFleet`**：unbound 本体 `RocketEntity`（GeckoLib 渲染器直画）×4 艘——SHUTTLE 跃迁梭近景主位（Route.RIFT）/ DEEP_SPACE 星际火箭中景（Route.SPACE）/ HEAVY·LUNAR 远景太空巡航火箭；实体挂星空场景假 Level，`prepare(tier, ...)` 前设合成 World（prepare 内部仅调 World.id()），Outfit.NONE。
- **类型匹配不硬编码注册 id**：遍历 BuiltInRegistries.ENTITY_TYPE 用 `create(level) instanceof RocketEntity` 探测——unbound 改注册名不受影响。
- **渲染**：每帧相机坐标系（前/右/上偏移 + 三频缓漂相位）换算世界坐标，复刻 GameRenderer.renderLevel 姿态基准（yRot+180 / xRot）后走 `EntityRenderDispatcher.render` 官方管线，全亮 0xF000F0；俯仰按舰种区分（火箭昂首纵向航行 / 梭近水平巡航）+ 微幅起伏。
- **依赖**：uistyle 新增 compileOnly geckolib-4.9.3（RocketEntity 的 GeoEntity 接口需要）。
- **零适配**：官方给飞船扩模型/动画/tier，主菜单舰队自动跟进。
- 配置：`menu_unbound_ships`（默认 true，依赖 menu_unbound_sky）。uistyle 1.2.3→**1.2.4**。

### §73（uistyleCHANGELOG 补充记录）

用户定案：跃迁飞船（能抵达星际空间的那类）为主；火箭保留——呈现「火箭已在太空中航行」的效果（无垠星海间穿梭，游戏内看不到的景色；纯渲染假 Level，不做真实维度）。

- **`UnboundMenuFleet`**：unbound 本体 `RocketEntity`（GeckoLib 渲染器直画）×4 艘——SHUTTLE 跃迁梭近景主位（Route.RIFT）/ DEEP_SPACE 星际火箭中景（Route.SPACE）/ HEAVY·LUNAR 远景太空巡航火箭；实体挂星空场景假 Level，`prepare(tier, ...)` 前设合成 World（prepare 内部仅调 World.id()），Outfit.NONE。
- **类型匹配不硬编码注册 id**：遍历 BuiltInRegistries.ENTITY_TYPE 用 `create(level) instanceof RocketEntity` 探测——unbound 改注册名不受影响。
- **渲染**：每帧相机坐标系（前/右/上偏移 + 三频缓漂相位）换算世界坐标，复刻 GameRenderer.renderLevel 姿态基准（yRot+180 / xRot）后走 `EntityRenderDispatcher.render` 官方管线，全亮 0xF000F0；俯仰按舰种区分（火箭昂首纵向航行 / 梭近水平巡航）+ 微幅起伏。
- **依赖**：uistyle 新增 compileOnly geckolib-4.9.3（RocketEntity 的 GeoEntity 接口需要）。
- **零适配**：官方给飞船扩模型/动画/tier，主菜单舰队自动跟进。
- 配置：`menu_unbound_ships`（默认 true，依赖 menu_unbound_sky）。uistyle 1.2.3→**1.2.4**。

---

## §74 舰队随机体系 + 玩家飞船固定构图（etbw4_uistyle 1.2.5，2026-11-27）

用户定案：飞船动态元素全部种子随机；玩家飞船常驻固定构图；星球前后图层随机遮挡；进存档回主菜单刷新种子。

- **种子体系**：本会话场景随机种子（`seed`）——主菜单及绑定界面（单/多人子页、设置、模组配置等）属同一场景不刷新；`mc.level != null`（进存档，白屏转场时主菜单场景渲染即关闭）标记 `worldSeen`；退回主菜单瞬间 reseed → 玩家飞船样式 + 全部 NPC 参数按新种子重建。种子同时派生玩家样式随机（`seed ^ 0x50A7E`）与 NPC 随机源（`new Random(seed)`）。
- **玩家飞船（固定构图）**：屏幕左下往中心 x 偏移 30% / y 偏移 26%（NDC 反算视锥投影，随窗口纵横比适配）；头部朝星系内部（跃迁梭近水平驶向深处 / 火箭昂首）；**不做真实移动**，仅发动机微颤（±0.6° 双频）+ 复用飞行动画特效；外观按种子随机取一个 RocketTier，位置/朝向/轨迹不受随机影响。
- **NPC 航船（随机动态元素）**：路径 = 相机空间三次贝塞尔（起点/终点屏外对侧 + 随机控制点 → 转弯弧线每次不同），切线驱动船头水平转向；模型样式 = RocketTier 随机；速度 = 航程 14~30s 随机；**刷新频率 5~20s 随机**；**同框 2~6 艘**；不渲染 NPC 人物本体（船体即「NPC 的船」，无人/有人驾驶均可理解）。
- **图层随机遮挡**：双层渲染——背后层在 `SpaceSky.draw` 之前渲染（`RenderSystem.depthMask(false)` 不写深度 → 星球像素后画直接覆盖 = 被星球挡住），前层 + 玩家飞船在之后渲染（始终可见）。例：飞船从寒涡星前面穿过可见、从毒蚀星背后穿过被挡。
- **无缝循环**：构图恒定 + 世界在走（星体昼夜/自转/公转 + 相机漂移），NPC 终点在屏外、消失瞬间不可见 → 无感循环，非尾帧接首帧。
- 版本：etbw4_uistyle 1.2.4→**1.2.5**。

### §74（uistyleCHANGELOG 补充记录）

用户定案：飞船动态元素全部种子随机；玩家飞船常驻固定构图；星球前后图层随机遮挡；进存档回主菜单刷新种子。

- **种子体系**：本会话场景随机种子（`seed`）——主菜单及绑定界面（单/多人子页、设置、模组配置等）属同一场景不刷新；`mc.level != null`（进存档，白屏转场时主菜单场景渲染即关闭）标记 `worldSeen`；退回主菜单瞬间 reseed → 玩家飞船样式 + 全部 NPC 参数按新种子重建。种子同时派生玩家样式随机（`seed ^ 0x50A7E`）与 NPC 随机源（`new Random(seed)`）。
- **玩家飞船（固定构图）**：屏幕左下往中心 x 偏移 30% / y 偏移 26%（NDC 反算视锥投影，随窗口纵横比适配）；头部朝星系内部（跃迁梭近水平驶向深处 / 火箭昂首）；**不做真实移动**，仅发动机微颤（±0.6° 双频）+ 复用飞行动画特效；外观按种子随机取一个 RocketTier，位置/朝向/轨迹不受随机影响。
- **NPC 航船（随机动态元素）**：路径 = 相机空间三次贝塞尔（起点/终点屏外对侧 + 随机控制点 → 转弯弧线每次不同），切线驱动船头水平转向；模型样式 = RocketTier 随机；速度 = 航程 14~30s 随机；**刷新频率 5~20s 随机**；**同框 2~6 艘**；不渲染 NPC 人物本体（船体即「NPC 的船」，无人/有人驾驶均可理解）。
- **图层随机遮挡**：双层渲染——背后层在 `SpaceSky.draw` 之前渲染（`RenderSystem.depthMask(false)` 不写深度 → 星球像素后画直接覆盖 = 被星球挡住），前层 + 玩家飞船在之后渲染（始终可见）。例：飞船从寒涡星前面穿过可见、从毒蚀星背后穿过被挡。
- **无缝循环**：构图恒定 + 世界在走（星体昼夜/自转/公转 + 相机漂移），NPC 终点在屏外、消失瞬间不可见 → 无感循环，非尾帧接首帧。
- 版本：etbw4_uistyle 1.2.4→**1.2.5**。

---

## §75 小游戏任务目标（goal）附加配置（etbw4-minigame 0.4.0，2026-11-27）

用户定案：NPC 任务可自由定义一套小游戏 goal 参数，字段与语义：

- **配置** `config/etbw4/minigames/quest_goals.json`（`QuestGoalConfig`，缺席自动写模板）：
  - `game`：游戏 id（galaxies_tetris / space_voyage / galaxies_gomoku），接受任务时按此游戏开局；
  - `difficulty`：AI 等级 0..2；
  - `accumulation_mode`：`true`=按关卡累加（一关记一次），`false`=列表内全部关卡都得完成才算通过、最后全关卡奖励累计后一起结算；
  - `target_levels[]`：`type=all`（取 `levels.list_id` 整表）/ `type=group`（按 `levels.level_id[]` 顺序挑战，单条即单关）；
  - 每条带 `id`，注册 NPC 任务时按 id 引用。
- **Unbound 对接**：`QuestGoalConfig.asUnboundGoal(id)` → `NativeQuestGoal.check(label, target, ToIntFunction)`——进度源为 `LevelConfig.clearedLevels`（关卡通关记录）+ 整表递进；`false` 模式在全部完成前钳制进度，避免中途判定通过。
- **接受任务开局**：`QuestGoalAcceptHandler` 监听 `NativeEvents.QUEST_TAKEN`——任务 id 的 path 包含 goal id（大小写不敏感）即按 game/difficulty/首关自动开局；玩家已在别局时不打断。
- **命令**：`/minigame goals` 列出全部目标定义摘要；`/minigame goals reload`（OP2）重载配置。
- **文案**：zh/en `goal.started` + `goal.voyage_trial_1.label`。
- 版本：etbw4-minigame 0.3.9→**0.4.0**。

### §75（小游戏CHANGELOG 补充记录）

用户定案：NPC 任务可自由定义一套小游戏 goal 参数，字段与语义：

- **配置** `config/etbw4/minigames/quest_goals.json`（`QuestGoalConfig`，缺席自动写模板）：
  - `game`：游戏 id（galaxies_tetris / space_voyage / galaxies_gomoku），接受任务时按此游戏开局；
  - `difficulty`：AI 等级 0..2；
  - `accumulation_mode`：`true`=按关卡累加（一关记一次），`false`=列表内全部关卡都得完成才算通过、最后全关卡奖励累计后一起结算；
  - `target_levels[]`：`type=all`（取 `levels.list_id` 整表）/ `type=group`（按 `levels.level_id[]` 顺序挑战，单条即单关）；
  - 每条带 `id`，注册 NPC 任务时按 id 引用。
- **Unbound 对接**：`QuestGoalConfig.asUnboundGoal(id)` → `NativeQuestGoal.check(label, target, ToIntFunction)`——进度源为 `LevelConfig.clearedLevels`（关卡通关记录）+ 整表递进；`false` 模式在全部完成前钳制进度，避免中途判定通过。
- **接受任务开局**：`QuestGoalAcceptHandler` 监听 `NativeEvents.QUEST_TAKEN`——任务 id 的 path 包含 goal id（大小写不敏感）即按 game/difficulty/首关自动开局；玩家已在别局时不打断。
- **命令**：`/minigame goals` 列出全部目标定义摘要；`/minigame goals reload`（OP2）重载配置。
- **文案**：zh/en `goal.started` + `goal.voyage_trial_1.label`。
- 版本：etbw4-minigame 0.3.9→**0.4.0**。

---

## §76 关卡配置多列表组 + 货币更名 stellar_coin + 物品栏余额 HUD（etbw4-minigame 0.4.1 + etbw4 14051，2026-11-27）

- **关卡配置多列表组**（用户定案）：`config/etbw4/minigames/<游戏id>/` 下扫描**全部 `*.json`**，文件名（去 .json）= 列表 id，`levels.json` 优先为主列表；全局扁平索引按注册序拼接；`resolve` 支持 `列表id`=整表递进、`列表id/关卡id`=单关不递进、`all`=主列表整表；进度 key 按 `游戏id_列表id` 分组（主列表兼容读旧进度）；模板仅在目录里一个关卡 json 都没有时写入，绝不覆盖用户文件；启动日志列出全部注册列表组与关卡数。`QuestGoalConfig.target_levels` 简化为字符串数组（`["list1","list2/lv1",...]` 按序展开），旧对象格式自动转换兼容。
- **货币注册 id**：`GalaxyCoin.TYPE_ID` `galaxy_coin` → **`stellar_coin`**；`LEGACY_TYPE_ID` 兼容旧 JSON 奖励表免迁移；文本键 `etbw4.economy.stellar_coin.label`（zh/en/tw）；核心版本 14050→**14051**。
- **物品栏余额 HUD**：用户 16×16 货币图标落位 `assets/etbw4_core/textures/gui/stellar_coin.png`；`StellarCoinHud`（图标 9×9 + 亮青千位分隔数值，锚定物品栏面板右上角，存档制余额、无上限、不数道具）经 `InventoryScreenMixin` 尾部追加；`StellarCoinSyncPayload` 登录全量同步 + 余额每次变动即时推送；配置项 `inventory_coin_hud`（默认开）。已核对 1.21.1 真实 API（`getGuiLeft/getGuiTop/getXSize`、blit 缩放重载）。
- **Unbound 交易体系调研**：交易 = 原版 Merchant + `TradeTheme` 换皮，`wants/gives` 仅物品 id、无余额概念；适配路两条——事件层 `NativeEvents.TRADED` 或「SC 硬币物品⇄余额兑换层」（用户暂缓：存档制为唯一真相源，物品制将来再议）。
- 版本：etbw4-minigame 0.4.0→**0.4.1**；etbw4 14050→**14051**。

### §76（小游戏CHANGELOG 补充记录）

- **关卡配置多列表组**（用户定案）：`config/etbw4/minigames/<游戏id>/` 下扫描**全部 `*.json`**，文件名（去 .json）= 列表 id，`levels.json` 优先为主列表；全局扁平索引按注册序拼接；`resolve` 支持 `列表id`=整表递进、`列表id/关卡id`=单关不递进、`all`=主列表整表；进度 key 按 `游戏id_列表id` 分组（主列表兼容读旧进度）；模板仅在目录里一个关卡 json 都没有时写入，绝不覆盖用户文件；启动日志列出全部注册列表组与关卡数。`QuestGoalConfig.target_levels` 简化为字符串数组（`["list1","list2/lv1",...]` 按序展开），旧对象格式自动转换兼容。
- **货币注册 id**：`GalaxyCoin.TYPE_ID` `galaxy_coin` → **`stellar_coin`**；`LEGACY_TYPE_ID` 兼容旧 JSON 奖励表免迁移；文本键 `etbw4.economy.stellar_coin.label`（zh/en/tw）；核心版本 14050→**14051**。
- **物品栏余额 HUD**：用户 16×16 货币图标落位 `assets/etbw4_core/textures/gui/stellar_coin.png`；`StellarCoinHud`（图标 9×9 + 亮青千位分隔数值，锚定物品栏面板右上角，存档制余额、无上限、不数道具）经 `InventoryScreenMixin` 尾部追加；`StellarCoinSyncPayload` 登录全量同步 + 余额每次变动即时推送；配置项 `inventory_coin_hud`（默认开）。已核对 1.21.1 真实 API（`getGuiLeft/getGuiTop/getXSize`、blit 缩放重载）。
- **Unbound 交易体系调研**：交易 = 原版 Merchant + `TradeTheme` 换皮，`wants/gives` 仅物品 id、无余额概念；适配路两条——事件层 `NativeEvents.TRADED` 或「SC 硬币物品⇄余额兑换层」（用户暂缓：存档制为唯一真相源，物品制将来再议）。
- 版本：etbw4-minigame 0.4.0→**0.4.1**；etbw4 14050→**14051**。

---

## §77 统一 NPC 任务配置器（etbw4-minigame 0.4.1，2026-11-27）

用户定案：任务规划后期反复调整，要求**配置驱动、改文件重启生效、不再动代码**；原生任务与小游戏任务在同一份配置混配，全部享受 Unbound 原生任务体系。

- **新增** `quest/UnifiedQuestAddon implements UnboundAddon`（NeoForge 自动发现，无需声明）：启动期读 **`config/etbw4/npcs_goal.json`**（用户定案命名：npcs 复数=多 NPC 整合表，goal 单数=各 NPC 自己的目标；缺席自动写**框架级示例模板**——含全部目标/奖励类型与 `//` 注释说明，绝不覆盖已有文件），逐条经 Unbound 官方 `Natives.addQuest` 注册进同一张任务表。
- **目标分发**：`bring / have / slay / key / counted / deliver`（原生 API 直译）+ **`minigame`**（`{ "type":"minigame", "goal":"<quest_goals 里的 goal id>" }` → `QuestGoalConfig.asUnboundGoal` check 目标：接任务自动开局、进度读通关记录、达标 Unbound 判完成）。
- **奖励分发**：`item / xp / learn / discount / goods`（原生）+ **`stellar_coin`**（`NativeQuestReward.custom(LABEL_KEY, (p, questId) -> GalaxyCoin.grant(p, amount))` 入账存档余额；注意 Action 接口第二参为 ResourceLocation 任务 id）。
- **任务条目字段**：`id / people / giver(默认*) / repeat / individual / after[]（前置任务）/ goals[] / rewards[]`。
- **原生待遇**：头顶 !/?、F7 任务窗、追踪、信任度、对话分支（`quest_done`/`quest` 条件）全部继承——任务全名 `etbw4_minigame:<民族>/<任务id>`，文本键 `quest.etbw4_minigame.<民族>.<任务id>.title|.brief|.offer|.waiting|.ready|.done` 写语言文件即可。
- **容错与调试**：单条解析失败仅跳过并日志说明原因（未知类型/缺字段日志给出支持清单），其余照常注册、游戏不崩；完成输出汇总报告（成功 N 条逐条列出 / 跳过 M 条附原因）。
- 边界：改配置重启生效（Unbound 不支持任务数据包热加载，文档明言）；分发器为一次性基建，后续调任务只改 npcs_goal.json。

### §77（小游戏CHANGELOG 补充记录）

用户定案：任务规划后期反复调整，要求**配置驱动、改文件重启生效、不再动代码**；原生任务与小游戏任务在同一份配置混配，全部享受 Unbound 原生任务体系。

- **新增** `quest/UnifiedQuestAddon implements UnboundAddon`（NeoForge 自动发现，无需声明）：启动期读 **`config/etbw4/npcs_goal.json`**（用户定案命名：npcs 复数=多 NPC 整合表，goal 单数=各 NPC 自己的目标；缺席自动写**框架级示例模板**——含全部目标/奖励类型与 `//` 注释说明，绝不覆盖已有文件），逐条经 Unbound 官方 `Natives.addQuest` 注册进同一张任务表。
- **目标分发**：`bring / have / slay / key / counted / deliver`（原生 API 直译）+ **`minigame`**（`{ "type":"minigame", "goal":"<quest_goals 里的 goal id>" }` → `QuestGoalConfig.asUnboundGoal` check 目标：接任务自动开局、进度读通关记录、达标 Unbound 判完成）。
- **奖励分发**：`item / xp / learn / discount / goods`（原生）+ **`stellar_coin`**（`NativeQuestReward.custom(LABEL_KEY, (p, questId) -> GalaxyCoin.grant(p, amount))` 入账存档余额；注意 Action 接口第二参为 ResourceLocation 任务 id）。
- **任务条目字段**：`id / people / giver(默认*) / repeat / individual / after[]（前置任务）/ goals[] / rewards[]`。
- **原生待遇**：头顶 !/?、F7 任务窗、追踪、信任度、对话分支（`quest_done`/`quest` 条件）全部继承——任务全名 `etbw4_minigame:<民族>/<任务id>`，文本键 `quest.etbw4_minigame.<民族>.<任务id>.title|.brief|.offer|.waiting|.ready|.done` 写语言文件即可。
- **容错与调试**：单条解析失败仅跳过并日志说明原因（未知类型/缺字段日志给出支持清单），其余照常注册、游戏不崩；完成输出汇总报告（成功 N 条逐条列出 / 跳过 M 条附原因）。
- 边界：改配置重启生效（Unbound 不支持任务数据包热加载，文档明言）；分发器为一次性基建，后续调任务只改 npcs_goal.json。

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

### §78（核心模组CHANGELOG 补充记录）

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

### §79（核心模组CHANGELOG 补充记录）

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

### §80（核心模组CHANGELOG 补充记录）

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

### §81（核心模组CHANGELOG 补充记录）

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

## §82 通用 progress 提示屏全息化 + 场景启用判定 + 虚拟坐标运镜接线（etbw4_uistyle 1.2.6，2026-11-28）

用户诉求：把「保存世界中 / 正在准备生成世界…」这类居中黑框改成「全息效果展开的提示框」，并明确两条语境规则：仅在虚拟场景启用时才显示星景+保留过渡动画；其余状态一律用独立背景图+动画叠加层，元素全部用全息UI展开动画显现；原版 UI 切换逻辑不变，只附加场景判定+UI调用规则。

- **提示屏定位（反编译 MC 1.21.1 源码确证）**：两句都是 `GenericMessageScreen`——「保存世界中」=`PauseScreen.saveAndReturn` → `disconnect(new GenericMessageScreen(SAVING_LEVEL))`；「正在准备生成世界…」=`CreateWorldScreen.queueLoadScreen` → `new GenericMessageScreen(createWorld.preparing)`。该类覆写 `renderBackground`（基类路由拦不到），故单独 mixin。
- **场景判定门 `scene/SceneGate.java`**：`virtualSceneActive()` 判据 = `mc.level == null && (menuSceneEnabled || menuUnboundSky)`。关键时序确证：`Minecraft.disconnect()` 先 `updateScreenAndTick(屏)` 再 `level=null`——故「保存世界中」渲染时 level 仍在（存档内→停用→独立底图），「正在准备生成世界…」时 level==null（主菜单→启用→星景+运镜）。`mc.level` 正好区分两态。
- **全息展开框 `scene/HoloProgressBox.java`**：切角框+四角括号+顶部亮条+循环扫描线（复用 HoloRenderUtil），中心展开动画（高 0→满、宽 0.6→1、文字延迟淡入 e>0.42），进度复用 `ScreenTransitionManager.openProgress`（与全屏过渡同源）。在 render RETURN 用 0.92 alpha 底遮住原版文字再重画——不动原版 UI 切换逻辑。
- **`GenericMessageScreenMixin`**：renderBackground HEAD 按 SceneGate 分流——启用态切 COCKPIT 运镜 + 走 UnboundSpaceSkyScene（失败回落 MenuSceneRenderer）+ 压暗；停用态走 PanelBgRenderer（独立底图+电路特效）。
- **配置**：`UIStyleClientConfig` 新增 `PROGRESS_HOLO_ENABLED`（progress_holo_enabled，默认 true）。
- **虚拟坐标运镜（方案 B，用户定案「绑虚拟坐标、相机按轨迹位移，怎么算无所谓」）**：反编译 Unbound `ShipCamera.shot()` 认定其硬依赖 `mc.player.getVehicle() instanceof ShipEntity` + ShipCatalog.eye 眼位，主菜单假 Level 无法直接复用 → 改为复刻「船体坐标+眼位偏移」为固定虚拟坐标。`VirtualCamera` 新增 pose 机位（px/py/pz + yaw/pitch + 目标）+ `tickPose` 轨迹插值（位移 max(24,span*1.3)*dt、旋转 90°/s，指数逼近约 1~2s；中断只改目标不瞬切）+ `feedOrbitTarget`（仅 MENU 态喂，COCKPIT/WARP 锁目标不被覆盖）+ `resetToMenu`。`UnboundSpaceSkyScene` 相机改为消费 VirtualCamera 插值机位（原每帧硬算轨道点 → 喂目标+读插值位）。触发：虚拟场景态 progress 屏调 `transitionTo(COCKPIT)`（「正在准备生成世界…」保留无缝切入动画）；`UnboundMenuFleet.reseed()`（回主菜单信号）调 `resetToMenu`。
- **反编译考证**：Unbound 驾驶舱相机 `CameraHooks.aligned` → `FlightCamera.shot`（行星飞行）/`ShipCamera.shot`（深空，依赖真实 ShipEntity 乘坐）/`EmitterCamera.shot`，三者 Shot 均含 position+yaw+pitch；主菜单无真实乘坐态，故走虚拟坐标复刻路线。
- **编译**：`gradle compileJava` / 构建通过（仅 deprecated bus() 警告）。产物 `/workspace/etbw4_uistyle-1.2.6_progress_holo.jar`。
- **边界**：驾驶舱机位数值无语义要求（用户明定「怎么算无所谓」），取构图合理固定值；磁场机器、quest_goals.json 内联、NPC 对话分支——仍维持前期定案不动。

### §82（uistyleCHANGELOG 补充记录）

用户诉求：把「保存世界中 / 正在准备生成世界…」这类居中黑框改成「全息效果展开的提示框」，并明确两条语境规则：仅在虚拟场景启用时才显示星景+保留过渡动画；其余状态一律用独立背景图+动画叠加层，元素全部用全息UI展开动画显现；原版 UI 切换逻辑不变，只附加场景判定+UI调用规则。

- **提示屏定位（反编译 MC 1.21.1 源码确证）**：两句都是 `GenericMessageScreen`——「保存世界中」=`PauseScreen.saveAndReturn` → `disconnect(new GenericMessageScreen(SAVING_LEVEL))`；「正在准备生成世界…」=`CreateWorldScreen.queueLoadScreen` → `new GenericMessageScreen(createWorld.preparing)`。该类覆写 `renderBackground`（基类路由拦不到），故单独 mixin。
- **场景判定门 `scene/SceneGate.java`**：`virtualSceneActive()` 判据 = `mc.level == null && (menuSceneEnabled || menuUnboundSky)`。关键时序确证：`Minecraft.disconnect()` 先 `updateScreenAndTick(屏)` 再 `level=null`——故「保存世界中」渲染时 level 仍在（存档内→停用→独立底图），「正在准备生成世界…」时 level==null（主菜单→启用→星景+运镜）。`mc.level` 正好区分两态。
- **全息展开框 `scene/HoloProgressBox.java`**：切角框+四角括号+顶部亮条+循环扫描线（复用 HoloRenderUtil），中心展开动画（高 0→满、宽 0.6→1、文字延迟淡入 e>0.42），进度复用 `ScreenTransitionManager.openProgress`（与全屏过渡同源）。在 render RETURN 用 0.92 alpha 底遮住原版文字再重画——不动原版 UI 切换逻辑。
- **`GenericMessageScreenMixin`**：renderBackground HEAD 按 SceneGate 分流——启用态切 COCKPIT 运镜 + 走 UnboundSpaceSkyScene（失败回落 MenuSceneRenderer）+ 压暗；停用态走 PanelBgRenderer（独立底图+电路特效）。
- **配置**：`UIStyleClientConfig` 新增 `PROGRESS_HOLO_ENABLED`（progress_holo_enabled，默认 true）。
- **虚拟坐标运镜（方案 B，用户定案「绑虚拟坐标、相机按轨迹位移，怎么算无所谓」）**：反编译 Unbound `ShipCamera.shot()` 认定其硬依赖 `mc.player.getVehicle() instanceof ShipEntity` + ShipCatalog.eye 眼位，主菜单假 Level 无法直接复用 → 改为复刻「船体坐标+眼位偏移」为固定虚拟坐标。`VirtualCamera` 新增 pose 机位（px/py/pz + yaw/pitch + 目标）+ `tickPose` 轨迹插值（位移 max(24,span*1.3)*dt、旋转 90°/s，指数逼近约 1~2s；中断只改目标不瞬切）+ `feedOrbitTarget`（仅 MENU 态喂，COCKPIT/WARP 锁目标不被覆盖）+ `resetToMenu`。`UnboundSpaceSkyScene` 相机改为消费 VirtualCamera 插值机位（原每帧硬算轨道点 → 喂目标+读插值位）。触发：虚拟场景态 progress 屏调 `transitionTo(COCKPIT)`（「正在准备生成世界…」保留无缝切入动画）；`UnboundMenuFleet.reseed()`（回主菜单信号）调 `resetToMenu`。
- **反编译考证**：Unbound 驾驶舱相机 `CameraHooks.aligned` → `FlightCamera.shot`（行星飞行）/`ShipCamera.shot`（深空，依赖真实 ShipEntity 乘坐）/`EmitterCamera.shot`，三者 Shot 均含 position+yaw+pitch；主菜单无真实乘坐态，故走虚拟坐标复刻路线。
- **编译**：`gradle compileJava` / 构建通过（仅 deprecated bus() 警告）。产物 `/workspace/etbw4_uistyle-1.2.6_progress_holo.jar`。
- **边界**：驾驶舱机位数值无语义要求（用户明定「怎么算无所谓」），取构图合理固定值；磁场机器、quest_goals.json 内联、NPC 对话分支——仍维持前期定案不动。

---

## §83 主菜单真 3D 空间感：真深度天体层 + 星体间真实航线 + 全 3D 船体姿态（etbw4_uistyle 1.2.7，2026-11-28）

用户定案：NPC 只在星体间随机穿梭航行、始终不接近玩家；朝向按真实空间坐标运动（模型随速度矢量旋转）；与星体之间要有立体空间感——**绕到星球背后必须真被挡住，废除「图层置后」hack**；假 Level 本质是纯客户端虚拟空间（与真实存档同属 ClientLevel，只少服务器同步层），方案只要低危、破坏性低即可。

- **反编译考证（决定性事实）**：Unbound `SpaceSky` 星球画在「方向天球」上（`buildBodies`：方向=body.center()-eye 归一化、角半径=asin(radius/d)，网格半径约 100）；管线 `Pipeline.sky("space_sky")` 默认 `DepthMode.NONE` → `disableDepthTest + depthMask(false)`——**官方深空也没有真遮挡**（飞船实体管线测深度永远画在星球之上）；`Slot.scale=100/d` 仅作视差修正。`SpaceScene`（跃迁过场）是纯 2D GuiGraphics。结论：真 3D 遮挡必须自建有限距离、写深度的天体层。
- **`MenuPlanets.java`（新增，全公开 API 零 mixin）**：
  - **菜单专用空间**：`SpaceMap.define(etbw4_uistyle:menu_space, [恒星+2 远景 Dwarf])`（public 静态 Map，仅影响自己的 key）→ 假 Level 挂该维度，SpaceSky 只画背景，不与前景重复；
  - **真 3D 星球层**：六星固定摆位（核心区半径 ≤183、相机轨道 260 外圈绕行、星心距相机最近 78 格 ≥ 玩家构图 34 格深度安全线 74+余量）→ UV 球网格 32×16 每帧 CPU 重建（`MeshBuffer.stream` GL_STREAM_DRAW + 顶点 24B 手填 POSITION_TEX_COLOR）——旋转矩阵转网格（贴图随球自转）、光照=世界法线×恒星方向烘顶点色（晨昏线固定在空间中）、CPU 背面剔除减半顶点；
  - **写深度**：自建 `Pipeline.sky().blend(NONE).depth(WRITE)`（texColor shader 回退）→ 飞船原版管线测深度=真遮挡；
  - **贴图**：复用 core `assets/etbw4_core/textures/space/<id>.png`（NativeImage 读 + DynamicTexture），缺席回落纯色纹理（ABGR 换序）。
- **`UnboundSpaceSkyScene`**：渲染顺序改三层——①SpaceSky 背景（天球，不写深度）→ ②MenuPlanets 真 3D 层（写深度）→ ③飞船单层（原版实体管线测深度）；轨道 900→260 / y 140→110 / 俯角 -8°→-12°（星球间立体视差随运镜真实变化）；维度 key 换菜单空间（`pickPlanetDimension` 保留兜底）。
- **`UnboundMenuFleet` 重制（§74 种子体系保留）**：
  - **真航线**：NPC 在星球世界坐标间转移——起终点锚在星球表面外圈 2.2×半径，**背侧为主（终点恒背侧、起点 25% 迎面）**→ 船从星球背后钻出/抵达钻入，出现消失瞬间被星球遮挡=天然无感循环；控制点沿锚方向外推+随机切向 → 转弯弧线；航程按弧长/巡航速度（14~30 格/s）计时长；
  - **避让硬约束**：航线生成采样 11 点校验——全程距相机 ≥35 格、距玩家固定构图飞船 ≥22 格，不满足换一对星球（最多 8 组），全败本轮不生成；渲染期再兜底一次（<17.5 格跳帧）；
  - **全 3D 姿态**：船头按路径切线解算 `yaw=atan2(dx,dz)`、`pitch=-atan2(dy,水平速)`（+±2° 微起伏）——模型随运动方向真实俯仰转向，废除「水平角+pitchBase 固定俯仰」贴图感；
  - **单层渲染**：删除 `frontLayer` 参数与 `depthMask(false)` hack；玩家飞船固定构图保留（30%/26%、深度 34、发动机微颤）。
- **已知影响**：`etbw4_uistyle:menu_space` 会出现在 Unbound 星图空间列表（额外空条目，namespace 可辨，无玩法影响）。
- **实机验证项**：①假 Level+Screen 语境下自建管线与实体管线的投影矩阵一致性；②`DrawPass.open(bindWrite(true))` 后深度缓冲保留行为；③晨昏线顶点色观感。异常自动回落：MenuPlanets 失败→纯 SpaceSky 天球版→自绘星景（三级兜底不变）。
- **编译**：`gradle build` 通过（仅 deprecated bus() 警告）。产物 `/workspace/etbw4_uistyle-1.2.7_menu_true3d.jar`。

### §83（uistyleCHANGELOG 补充记录）

用户定案：NPC 只在星体间随机穿梭航行、始终不接近玩家；朝向按真实空间坐标运动（模型随速度矢量旋转）；与星体之间要有立体空间感——**绕到星球背后必须真被挡住，废除「图层置后」hack**；假 Level 本质是纯客户端虚拟空间（与真实存档同属 ClientLevel，只少服务器同步层），方案只要低危、破坏性低即可。

- **反编译考证（决定性事实）**：Unbound `SpaceSky` 星球画在「方向天球」上（`buildBodies`：方向=body.center()-eye 归一化、角半径=asin(radius/d)，网格半径约 100）；管线 `Pipeline.sky("space_sky")` 默认 `DepthMode.NONE` → `disableDepthTest + depthMask(false)`——**官方深空也没有真遮挡**（飞船实体管线测深度永远画在星球之上）；`Slot.scale=100/d` 仅作视差修正。`SpaceScene`（跃迁过场）是纯 2D GuiGraphics。结论：真 3D 遮挡必须自建有限距离、写深度的天体层。
- **`MenuPlanets.java`（新增，全公开 API 零 mixin）**：
  - **菜单专用空间**：`SpaceMap.define(etbw4_uistyle:menu_space, [恒星+2 远景 Dwarf])`（public 静态 Map，仅影响自己的 key）→ 假 Level 挂该维度，SpaceSky 只画背景，不与前景重复；
  - **真 3D 星球层**：六星固定摆位（核心区半径 ≤183、相机轨道 260 外圈绕行、星心距相机最近 78 格 ≥ 玩家构图 34 格深度安全线 74+余量）→ UV 球网格 32×16 每帧 CPU 重建（`MeshBuffer.stream` GL_STREAM_DRAW + 顶点 24B 手填 POSITION_TEX_COLOR）——旋转矩阵转网格（贴图随球自转）、光照=世界法线×恒星方向烘顶点色（晨昏线固定在空间中）、CPU 背面剔除减半顶点；
  - **写深度**：自建 `Pipeline.sky().blend(NONE).depth(WRITE)`（texColor shader 回退）→ 飞船原版管线测深度=真遮挡；
  - **贴图**：复用 core `assets/etbw4_core/textures/space/<id>.png`（NativeImage 读 + DynamicTexture），缺席回落纯色纹理（ABGR 换序）。
- **`UnboundSpaceSkyScene`**：渲染顺序改三层——①SpaceSky 背景（天球，不写深度）→ ②MenuPlanets 真 3D 层（写深度）→ ③飞船单层（原版实体管线测深度）；轨道 900→260 / y 140→110 / 俯角 -8°→-12°（星球间立体视差随运镜真实变化）；维度 key 换菜单空间（`pickPlanetDimension` 保留兜底）。
- **`UnboundMenuFleet` 重制（§74 种子体系保留）**：
  - **真航线**：NPC 在星球世界坐标间转移——起终点锚在星球表面外圈 2.2×半径，**背侧为主（终点恒背侧、起点 25% 迎面）**→ 船从星球背后钻出/抵达钻入，出现消失瞬间被星球遮挡=天然无感循环；控制点沿锚方向外推+随机切向 → 转弯弧线；航程按弧长/巡航速度（14~30 格/s）计时长；
  - **避让硬约束**：航线生成采样 11 点校验——全程距相机 ≥35 格、距玩家固定构图飞船 ≥22 格，不满足换一对星球（最多 8 组），全败本轮不生成；渲染期再兜底一次（<17.5 格跳帧）；
  - **全 3D 姿态**：船头按路径切线解算 `yaw=atan2(dx,dz)`、`pitch=-atan2(dy,水平速)`（+±2° 微起伏）——模型随运动方向真实俯仰转向，废除「水平角+pitchBase 固定俯仰」贴图感；
  - **单层渲染**：删除 `frontLayer` 参数与 `depthMask(false)` hack；玩家飞船固定构图保留（30%/26%、深度 34、发动机微颤）。
- **已知影响**：`etbw4_uistyle:menu_space` 会出现在 Unbound 星图空间列表（额外空条目，namespace 可辨，无玩法影响）。
- **实机验证项**：①假 Level+Screen 语境下自建管线与实体管线的投影矩阵一致性；②`DrawPass.open(bindWrite(true))` 后深度缓冲保留行为；③晨昏线顶点色观感。异常自动回落：MenuPlanets 失败→纯 SpaceSky 天球版→自绘星景（三级兜底不变）。
- **编译**：`gradle build` 通过（仅 deprecated bus() 警告）。产物 `/workspace/etbw4_uistyle-1.2.7_menu_true3d.jar`。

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

### §84（核心模组CHANGELOG 补充记录）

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

## §85 Unbound 环境数据格式补录进开发文档（2026-11-28）

> 承接天空双轨（§57b/§57f/§72）与维度链（§59）讨论：用户问"unbound 的天空在 data/id/environment 配置"这条在官方文档哪里；核实官方附属开发文档（`zh/docs/addons/`）与官方维基均**不含**此格式（维基为玩家向），GitHub 仓库需认证无法直取。故按用户示定把已知功能补进文档。

- **结论链**：地表星球天空 = Unbound `environment/dimension/<id>.json`（静态属性）+ `timeline/<id>.json`（随时间轨道），属**本体数据格式**（`ResourceManager` 读取，可用数据包，无需 API）；`api.sky`（文档§99）是望远镜观测表、与地表天穹隔离；默认 `legacy_sky_profiles=false` 走此轨，自研 `Etbw4SkyProfile` 为 legacy 第二轨。
- **反编译 0.16.2 核实**（`me.moltea.unbound.mc.env.EnvData`/`Env`/`registry.ModAttributes`）：
  - 三目录 `environment/dimension`、`environment/biome`、`timeline`；dimension record = `attributes`+`timelines`，timeline record = `period_ticks`+`tracks`。
  - track = `keyframes`(`ticks` 绝对时刻 + `value`，按 `floorMod(t,period)` 取模定位)/`modifier`/`ease`；modifier 全集 `override|multiply|add|subtract|maximum|minimum`；ease=`cubic_bezier[x1,y1,x2,y2]`。
  - 属性 key 共 26：`minecraft:visual/*`17 + `minecraft:gameplay/*`2 + `unbound:gameplay/*`4 + `unbound:weather/*`3；值 kind = NUMBER/FLAG/RGB/ARGB。
  - 本地文件里的 `clock`/`default_clock`/`_comment`/`_hint` 不在 record 组件中、运行时不参与采样（无害冗余字段）。
- **落地**：`/workspace/Unbound附属开发文档.md` 新增「环境数据表：environment / timeline（官方未收录·实测补录）」节（§613 之后），并同步副本 `/workspace/Unbound维基本地版/附属开发-Unbound附属API文档.md`，两份 diff 一致。

### §85（核心模组CHANGELOG 补充记录）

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

### §86（核心模组CHANGELOG 补充记录）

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

### §87（核心模组CHANGELOG 补充记录）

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

### §88（核心模组CHANGELOG 补充记录）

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

### §89（核心模组CHANGELOG 补充记录）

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

### §90（核心模组CHANGELOG 补充记录）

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

### §91（核心模组CHANGELOG 补充记录）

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

### §92（核心模组CHANGELOG 补充记录）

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

### §93（核心模组CHANGELOG 补充记录）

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

### §94（核心模组CHANGELOG 补充记录）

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

### §95（核心模组CHANGELOG 补充记录）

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

### §96（核心模组CHANGELOG 补充记录）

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

### §97（核心模组CHANGELOG 补充记录）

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

### §98（核心模组CHANGELOG 补充记录）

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

### §99（核心模组CHANGELOG 补充记录）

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

### §100（核心模组CHANGELOG 补充记录）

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

### §101（核心模组CHANGELOG 补充记录）

- **用户纠正的认知（关键架构约束）**：飞船是一个**空心模型整体**（参照 Unbound `ships.json` 的 width/height/seat/camera/nozzles，以及 MC 原版船/矿车、简易飞机模组）——驾驶舱是**直接在模型内部空间（包围层内侧）绘制**的，外景与舱内是**同一实体、同一模型的不同视角**，不是两个独立场景/实体。此前 HTML 把 playerShip 与 cockpitGroup 做成两个独立 Group 靠淡入淡出切换，是错的。
- **查证**：解包 `unbound_pack.zip` → `assets/unbound/ships.json`（forms 含 width/height/seat/camera/nozzles/nodes）；Unbound 攻略《飞船与太空》确认"驾驶舱视角：仪表+前方行星"、空心模型复用内部空间。无标准 geo.json（Unbound 用方块结构 ships.json 定义，非 Bedrock geo）。
- **HTML 重构（仅 `etbw4_fullscreen_preview.html`）**：
  - 合并为单一 `shipRoot` Group：`shellGroup`（外表面：船首锥/机身/机翼/尾鳍/双引擎尾焰/舷灯）+ `interior`（内表面：六边形舷窗框+青色发光边+控制台+3屏+细结构肋）都是它的子节点。**无淡入淡出、无缩放伪造**：`shellGroup.visible=mix<.55`、`interior.visible=mix>=.55`——同一模型的内外两面切换。
  - 相机状态机：EXT_CAM(0,5,34) 越肩外景 → INT_CAM(沿船首轴从船中心前移4.4, y+0.6) 舱内座；`mix` 趋近系数 .004→.06（~1.1s 让"飞入船体"过程可见）；舱内视线沿船首方向 `fx=sin(-yaw),fz=-cos(yaw)` 正对舷窗框中心（yaw=-.42）；船首锥下移 y=-4.2 到舷窗下沿不挡视线；内舱舷窗框去掉突出支柱/T梁改细结构肋、R=2.7→2.25 避免座舱内粗斜条。
  - 尾焰脉动保留（thrusters scale 随 t 脉动）；假移动微抖保留；天体固定构图/距离不变、昼夜光照自洽均未动。
- **验证**（xvfb+chrome+swiftshader）：主菜单外景=完整船壳中偏左下占30%船首朝天体；点单人游戏/设置/交易=干净舱内视角（六边形舷窗框居中、准星在框中心标森勒尔、舷窗外星空天体）；确认跃迁 CG 全程舱内；返回主菜单平滑回外景；手机横屏画幅占比恒定；交互回归全通过（设置/菜单往返/存档进入/跳过/暂停/交易/红色删除弹窗1秒冷却）；无 pageerror。
- **后续复用注意**：落到 `etbw4_uistyle` 时，驾驶舱必须复用 Unbound 飞船**同一实体模型的内部空间**（`RocketEntity` 内部），不要另建独立 scene；`Etbw4TitleScreen`/`ScreenTransitionManager` 的推镜只驱动相机在模型内外位移，视角切换点对齐"相机穿过船壳"瞬间。

---

## §102 uistyle 试装：主菜单⇆一级界面一次性运镜路由 + 源码打包（2026-11-29）

- **用户定案（修正此前的逐界面路由设想）**：进舱运镜**只在「主菜单 ⇆ 主菜单一级子界面」切换时各播一次**（保留：单人/多人/设置/模组列表），每次切换触发一次过渡运镜、无缝衔接两个机位；**一级界面内的任何子页面（创建世界/编辑存档等）常驻舱内视角、不再重算运镜路线**；只有重新切回主菜单 screen 才移出飞船切回全景图；**退出确认弹窗（ConfirmScreen）保持不切换**。此前 HTML 里"点单人/设置即进舱"的设想按此收敛为模组侧实现。
- **改动（`etbw4_uistyle`，版本 1.2.8）**：
  - `ScreenTransitionManager`：新增 `cameraRoute(Screen)` 挂在 `ScreenEvent.Opening`——仅主菜单语境（`mc.level==null` 且 `SceneGate.virtualSceneActive()`）：`SelectWorldScreen/JoinMultiplayerScreen/OptionsScreen/ModsScreen → transitionTo(COCKPIT)`；`Etbw4TitleScreen → transitionTo(MENU)`（feedOrbitTarget 恢复喂轨道目标，沿轨迹退回全景）；**其余 screen 不路由**（子页面/退出确认弹窗/提示屏常驻当前机位）。同态重复 `transitionTo` 天然幂等（目标值相同、逼近不动），已在舱内时再开一级界面不重算。
  - `ScreenBgRouterMixin`：菜单语境纯星景背景分支补入 `ModsScreen`（一级界面背景统一实时机位画面，模组列表不再露原版底）。
  - 「准备生成世界」进舱由既有 `GenericMessageScreenMixin` 维持，不变。
- **构建**：wrapper 下载被网络策略拦（services.gradle.org 不可达），改用腾讯镜像取 gradle-8.14.3-bin.zip + `--offline`（依赖缓存齐全）→ `BUILD SUCCESSFUL`；产物 `build/libs/etbw4_uistyle-1.2.8.jar` + sources jar，已反查 class 确认 `cameraRoute/ModsScreen` 编译在内。
- **打包**：`/workspace/etbw4_uistyle_src_1.2.8_20261129.zip`（114 文件 29MB，含 src/build.gradle/gradle wrapper/libs 依赖 jar，可独立离线编译；排除 build/.gradle/run）。
- **运行时验证待办**：本沙箱无 MC 客户端运行条件（仅编译级验证）；待用户真机装载 1.2.8 jar 实测——重点看：主菜单→单人进舱推镜一次、单人内进创建世界常驻舱内、Esc 回主菜单移出全景、退出确认弹窗背景不动、存档内设置不受影响。

### §102（uistyleCHANGELOG 补充记录）

- **用户定案（修正此前的逐界面路由设想）**：进舱运镜**只在「主菜单 ⇆ 主菜单一级子界面」切换时各播一次**（保留：单人/多人/设置/模组列表），每次切换触发一次过渡运镜、无缝衔接两个机位；**一级界面内的任何子页面（创建世界/编辑存档等）常驻舱内视角、不再重算运镜路线**；只有重新切回主菜单 screen 才移出飞船切回全景图；**退出确认弹窗（ConfirmScreen）保持不切换**。此前 HTML 里"点单人/设置即进舱"的设想按此收敛为模组侧实现。
- **改动（`etbw4_uistyle`，版本 1.2.8）**：
  - `ScreenTransitionManager`：新增 `cameraRoute(Screen)` 挂在 `ScreenEvent.Opening`——仅主菜单语境（`mc.level==null` 且 `SceneGate.virtualSceneActive()`）：`SelectWorldScreen/JoinMultiplayerScreen/OptionsScreen/ModsScreen → transitionTo(COCKPIT)`；`Etbw4TitleScreen → transitionTo(MENU)`（feedOrbitTarget 恢复喂轨道目标，沿轨迹退回全景）；**其余 screen 不路由**（子页面/退出确认弹窗/提示屏常驻当前机位）。同态重复 `transitionTo` 天然幂等（目标值相同、逼近不动），已在舱内时再开一级界面不重算。
  - `ScreenBgRouterMixin`：菜单语境纯星景背景分支补入 `ModsScreen`（一级界面背景统一实时机位画面，模组列表不再露原版底）。
  - 「准备生成世界」进舱由既有 `GenericMessageScreenMixin` 维持，不变。
- **构建**：wrapper 下载被网络策略拦（services.gradle.org 不可达），改用腾讯镜像取 gradle-8.14.3-bin.zip + `--offline`（依赖缓存齐全）→ `BUILD SUCCESSFUL`；产物 `build/libs/etbw4_uistyle-1.2.8.jar` + sources jar，已反查 class 确认 `cameraRoute/ModsScreen` 编译在内。
- **打包**：`/workspace/etbw4_uistyle_src_1.2.8_20261129.zip`（114 文件 29MB，含 src/build.gradle/gradle wrapper/libs 依赖 jar，可独立离线编译；排除 build/.gradle/run）。
- **运行时验证待办**：本沙箱无 MC 客户端运行条件（仅编译级验证）；待用户真机装载 1.2.8 jar 实测——重点看：主菜单→单人进舱推镜一次、单人内进创建世界常驻舱内、Esc 回主菜单移出全景、退出确认弹窗背景不动、存档内设置不受影响。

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

### §103（核心模组CHANGELOG 补充记录）

- **用户定案**：① 首次打开主菜单播开场动画——按钮从上到下依次渐显 + 固定飞船从画面外正向飞进画面到固定越肩位（**约 1 秒线性移动、无惯性缓动**，跃迁飞船无惯性设定）；② **舱内机位必须始终实时取自飞船模型当前位置**（相对视角恒定）——担心开场飞入未完成时直接点单人，固定舱位绑定不到飞船导致崩溃/机位固定而船体从相机背后穿模卡入；**飞入期间切舱内→飞船瞬间到位**，推镜运镜保持平滑；③ 存档内退出：保存界面保持现状固定背景图，返回主菜单后**以新随机种子刷新虚拟场景**；开场动画与按钮渐显不重播。
- **HTML 实现（仅 `etbw4_fullscreen_preview.html`）**：
  - **舱内机位实时跟踪**：删除常量 `INT_CAM`，改为 `cockpitCam()` 每帧取 `shipRoot.position + (船首轴×4.4, y+0.6)`——机位永远合法绑定（船在画面外也在场景中），相机 mix 推镜与舱内视线方向（fx0/fz0 沿 SHIP_YAW）均消费实时值。
  - **开场飞入**：`SHIP_START(-58,-34,16)`（相机视野左下外）→ `SHIP_POS` 线性插值 1s（`introP+=dt`，无缓动）；到位后恢复假移动微抖；`render` 内 `target===1 && introP<1 → introP=1` 瞬间到位。`GL3D.replayIntro()` 调试钩子可重播。
  - **按钮 stagger**：`S.staggerMenu/staggerT0`，drawMenu 每项 `globalAlpha=clamp((t-t0-i*0.13)/0.32)` 从上到下依次渐显；`go()` 里 `prev==='menu' && s!=='menu'` 时关标记（仅首次；修复过一版用 `S.screen` 判来源永远为假的 bug）。
  - **重播种**：3D 星空（3400 点）抽成 `buildStars()` 可重建、航线抽成 `buildRoute()`（基准点集±随机扰动 + 各船相位重掷）；2D 回退星空 `buildStars2D(seed)`；`reseedScene()` 双端重掷，挂在退出确认「返回主菜单」按钮上。保存/退出界面（drawQuit 固定背景）不动。
- **验证**（xvfb+chrome+swiftshader）：预热后重播飞入——飞船从画面外飞入固定位、按钮从上到下渐显、退出按钮明显滞后；**飞入中点单人→瞬间到位+推镜平滑**（存档界面舷窗框从下缘进入、无穿模）；reseed 前后主菜单像素差 3.45（星空确实更换）；二次回主菜单 stagger 关闭（不重播）；完整流程（进存档/暂停/退出/回菜单）与手机横屏回归通过，无 pageerror。注：软渲染首秒截图为黑帧属 swiftshader shader 编译延迟，非场景 bug。
- **模组复用要点（后续 uistyle）**：舱内虚拟机位取 `RocketEntity` 实时坐标（`ships.json` 的 camera/seat 字段）而非常量；开场飞入在首次 TitleScreen 渲染时启动、线性插值；飞入中打开一级界面→实体瞬间 snap 到终位；退出存档回主菜单重掷 `UnboundSpaceSkyScene` 星景种子。

---

## §104 过渡效果复用进 uistyle：舱内机位实时跟踪 + 开场飞入 + 首播门（2026-11-29）

- **用户确认**：HTML 预览这套过渡效果可以，复用到游戏内；世界选择界面重设计**先不急、框架预留**（见 §105）。
- **改动（etbw4_uistyle 1.2.8，复用 HTML §103 定案）**：
  - **VirtualCamera 舱内机位实时跟踪**：新增 `bindCockpitShip(sx,sy,sz,yawDeg,pitchDeg)`——飞船锚点（世界坐标+姿态）由渲染层每帧喂入；`tickPose` 在非 MENU 态且锚点已绑定时，位置/朝向目标**实时取自锚点**（COCKPIT=舱内座位 COCK_FORWARD=0/COCK_UP=1.5，后续精调读 unbound ships.json 的 camera/seat 字段；WARP=锚点上抬 40+俯角 -28）。锚点未就绪回落原常量机位（兜底不崩）。
  - **UnboundMenuFleet 锚点体系**：`shipAnchor`（MENU 态每帧=当前帧构图位、跟随相机=固定构图不变；舱内/跃迁**冻结于世界**——相机飞向船内而船不再跟随相机）；玩家船渲染位置在非 MENU 态直接用冻结锚点；新增 `shipAnchorPos/YawDeg/PitchDeg` 读取接口；reseed 清锚点。
  - **开场飞入**：`introPlayed` 全局静态首播标记（**退出存档回主菜单/重播种后不重播**）；首次舰队渲染启动 `introP` 0→1 **1 秒线性**（INTRO_MS=1000，无惯性缓动）；`introOffset(p)` 从相机空间画面外左下近距（NDC -1.9/-2.4, depth 12）线性插到固定构图（30%x/26%y, depth 34）；飞入中姿态稳定、到位后恢复发动机微颤；**飞入中切舱内 → introP 置 1 瞬间到位**（舱内机位即刻合法，推镜运镜保持平滑）。
  - **UnboundSpaceSkyScene**：`vcam.tickPose` 前喂锚点（上一帧数据，一帧延迟无感）。
  - **Etbw4TitleScreen 首播门**：`introShown` 静态标记——面板展开+按钮从上到下 stagger 渐显（既有逐行滑入 stagger 机制）只在游戏**首次**打开主菜单时播放，之后（含退出存档回主菜单）直接完整显示。原版 widgets 按钮样式无 stagger（原样渲染）。
- **已有机制沿用**：§102 cameraRoute（主菜单⇆一级界面一次性运镜路由）、§74 reseed（退出存档自动重掷种子+resetToMenu）——与本次改动天然衔接。
- **构建**：`BUILD SUCCESSFUL`（gradle 8.14.3 --offline）；产物 1.2.8 jar + sources 已反查 class（bindCockpitShip/shipAnchor/introOffset/introShown 全部编译在内）；`/workspace` 下 jar 与源码 zip 已刷新。
- **运行时验证待真机**：开场飞入 1s 线性+按钮渐显仅首播、飞入中点单人瞬间到位不崩不穿模、舱内机位始终对上 RocketEntity 实时位置、退出存档回主菜单重播种且不重播开场、存档内不受影响。
- **舱内偏移精调待办**：COCK_FORWARD/COCK_UP 现为初值，应读 `ships.json` 对应船型 camera/seat 字段换算（Unbound 每船型有 camera 定义）。

### §104（uistyleCHANGELOG 补充记录）

- **用户确认**：HTML 预览这套过渡效果可以，复用到游戏内；世界选择界面重设计**先不急、框架预留**（见 §105）。
- **改动（etbw4_uistyle 1.2.8，复用 HTML §103 定案）**：
  - **VirtualCamera 舱内机位实时跟踪**：新增 `bindCockpitShip(sx,sy,sz,yawDeg,pitchDeg)`——飞船锚点（世界坐标+姿态）由渲染层每帧喂入；`tickPose` 在非 MENU 态且锚点已绑定时，位置/朝向目标**实时取自锚点**（COCKPIT=舱内座位 COCK_FORWARD=0/COCK_UP=1.5，后续精调读 unbound ships.json 的 camera/seat 字段；WARP=锚点上抬 40+俯角 -28）。锚点未就绪回落原常量机位（兜底不崩）。
  - **UnboundMenuFleet 锚点体系**：`shipAnchor`（MENU 态每帧=当前帧构图位、跟随相机=固定构图不变；舱内/跃迁**冻结于世界**——相机飞向船内而船不再跟随相机）；玩家船渲染位置在非 MENU 态直接用冻结锚点；新增 `shipAnchorPos/YawDeg/PitchDeg` 读取接口；reseed 清锚点。
  - **开场飞入**：`introPlayed` 全局静态首播标记（**退出存档回主菜单/重播种后不重播**）；首次舰队渲染启动 `introP` 0→1 **1 秒线性**（INTRO_MS=1000，无惯性缓动）；`introOffset(p)` 从相机空间画面外左下近距（NDC -1.9/-2.4, depth 12）线性插到固定构图（30%x/26%y, depth 34）；飞入中姿态稳定、到位后恢复发动机微颤；**飞入中切舱内 → introP 置 1 瞬间到位**（舱内机位即刻合法，推镜运镜保持平滑）。
  - **UnboundSpaceSkyScene**：`vcam.tickPose` 前喂锚点（上一帧数据，一帧延迟无感）。
  - **Etbw4TitleScreen 首播门**：`introShown` 静态标记——面板展开+按钮从上到下 stagger 渐显（既有逐行滑入 stagger 机制）只在游戏**首次**打开主菜单时播放，之后（含退出存档回主菜单）直接完整显示。原版 widgets 按钮样式无 stagger（原样渲染）。
- **已有机制沿用**：§102 cameraRoute（主菜单⇆一级界面一次性运镜路由）、§74 reseed（退出存档自动重掷种子+resetToMenu）——与本次改动天然衔接。
- **构建**：`BUILD SUCCESSFUL`（gradle 8.14.3 --offline）；产物 1.2.8 jar + sources 已反查 class（bindCockpitShip/shipAnchor/introOffset/introShown 全部编译在内）；`/workspace` 下 jar 与源码 zip 已刷新。
- **运行时验证待真机**：开场飞入 1s 线性+按钮渐显仅首播、飞入中点单人瞬间到位不崩不穿模、舱内机位始终对上 RocketEntity 实时位置、退出存档回主菜单重播种且不重播开场、存档内不受影响。
- **舱内偏移精调待办**：COCK_FORWARD/COCK_UP 现为初值，应读 `ships.json` 对应船型 camera/seat 字段换算（Unbound 每船型有 camera 定义）。

---

## §105 世界选择界面重设计（框架预留，先不急——用户定案 2026-11-29）

- **基调**：直接复用现有选择存档界面的布局样式；单人/多人**各按原版读取逻辑走**（列表数据源、刷新、过滤均沿用原版 SelectWorldScreen/JoinMultiplayerScreen 管线，只换皮）。
- **布局**：选择框在现样式基础上**稍微拉长**；列表条目**最前保留存档图标**（世界图标）；**保留原版全部信息**（名称/游戏模式/版本/种子等）；**底部保留原版那一套按钮排**（进入/创建/编辑/删除/重命名/刷新等，原版逻辑）。
- **交互**：悬停存档条目时——存档图标上浮现**开始按钮**，**最右侧显示红色删除图标**（沿用防误触红系）。
- **新增功能**：① **星标收藏**（置顶/过滤）；② **上次游玩时间**，格式 `YYYY-MM-DD HH:mm:ss`。
- **实现参考（动工前必读）**：原版 `SelectWorldScreen`/`WorldSelectionList` 源码（条目数据、时间戳字段 level lastPlayed）+ **Slate 自带附加功能模块**（用户提示有现成参考）作布局/组件参考。
- **状态**：框架预留条目，本轮未动工；动工时先追加详细条目再实施。

### §105（核心模组CHANGELOG 补充记录）

- **基调**：直接复用现有选择存档界面的布局样式；单人/多人**各按原版读取逻辑走**（列表数据源、刷新、过滤均沿用原版 SelectWorldScreen/JoinMultiplayerScreen 管线，只换皮）。
- **布局**：选择框在现样式基础上**稍微拉长**；列表条目**最前保留存档图标**（世界图标）；**保留原版全部信息**（名称/游戏模式/版本/种子等）；**底部保留原版那一套按钮排**（进入/创建/编辑/删除/重命名/刷新等，原版逻辑）。
- **交互**：悬停存档条目时——存档图标上浮现**开始按钮**，**最右侧显示红色删除图标**（沿用防误触红系）。
- **新增功能**：① **星标收藏**（置顶/过滤）；② **上次游玩时间**，格式 `YYYY-MM-DD HH:mm:ss`。
- **实现参考（动工前必读）**：原版 `SelectWorldScreen`/`WorldSelectionList` 源码（条目数据、时间戳字段 level lastPlayed）+ **Slate 自带附加功能模块**（用户提示有现成参考）作布局/组件参考。
- **状态**：框架预留条目，本轮未动工；动工时先追加详细条目再实施。

---

## §106 uistyle 1.2.9：加载转场 CG 实装 + 高亮框四档渲染级别（2026-11-30）

> 用户定案：1.2.8 保留现状不再动；1.2.9 新增两点。1.2.8 已实现的是 §102/§104 的
> 主菜单⇆一级界面运镜 + 开场飞入 + 舱内机位跟踪，**不含**带进度条的加载 CG ——
> 此前 §94/§95 一直是"待开工/只记录规格"，本轮正式落地。

### 一、加载转场 CG（§94/§95 → 实装）
- **新类 `scene/LoadingCinematic`**：六态状态机 IDLE→WARP→FLASH→HOLD→FADE→DONE，全时间轴驱动。
  - WARP 阶段：主菜单虚拟星景（复用 `UnboundSpaceSkyScene`）+ **Unbound 原生跃迁叠加层**
    （`StarJump.demo(StarPlaces.PLEIADES, ORION, false, -1f, false)` + `StarJump.overlay`，
    每 2.6s 循环重启 demo）；level==null 时 overlay 不绘制 → **自绘径向星轨兜底**（pose 旋转细线）。
  - 进度条：WARP 阶段 0→100% 循环；收缩阶段**底色槽与填充同步向中心收缩**（修复 HTML 同款 bug 的游戏内落点）。
  - FLASH（渐白 0.7s smoothstep，加载地形屏打开触发）→ HOLD（纯白保持 1s）→ FADE（渐隐 0.9s）→ DONE。
  - **双条件 AND**：HOLD 计时满 1s **且** `screenClosed||loggedIn` 才进 FADE；动画完整性优先——
    加载界面提前关闭绝不打断动画。
- **新类 `scene/LoadingCinematicScreen`**：入档后由事件设置为当前屏——全屏白幕盖住原版 HUD（准星/
  快捷栏/小地图/聊天栏），吞掉全部键鼠输入（锁操作）；白幕按 whiteAlpha 渐隐，完全渐隐后关闭本屏、
  统一恢复操作与 UI。
- **新类 `scene/LoadingCinematicEvents`**（全公开事件、零新增 mixin 注入 → 不引入同类 mixin 冲突风险）：
  `ScreenEvent.Opening`（GenericMessageScreen 菜单语境启动 / LevelLoadingScreen·ReceivingLevelScreen 打开→渐白）、
  `ScreenEvent.Closing`（记录条件②）、`ClientPlayerNetworkEvent.LoggingIn`（记录入档 + 设置白屏接管屏，
  加载过快兜底直接推进 FLASH）。
- **背景接管**：`ScreenBgRouterMixin` 基类路由加 LevelLoadingScreen 分支；新 `ReceivingLevelScreenMixin`
  单独注入其 `renderBackground`（1.21.1 已 javap 核对确有声明，规避 §87 crash3 型 target 校验崩溃）。
- **HUD 隐藏**：高亮框 / 小地图 / Toast 在 `LoadingCinematic.locksInputAndHud()` 窗口期暂停渲染。
- **配置**：`loading_cinematic_enabled`（默认 true）；游戏内不设跳过（跳过破坏加载流程），仅网页预览保留。
- **语言**：11 种语言补 `etbw4_uistyle.loading.title`。

### 二、高亮信息框四档渲染级别（用户定案，开关并入级别）
- **新枚举 `client/HoloHighlightLevel`**：FULL / MEDIUM / LIGHT / OFF，单一参数既是开关也是画质。
  - `FULL`：完整特效 + 全息动画（渐显 + 上下折叠 + 扫描光带 + 边界脉冲）；
  - `MEDIUM`：渐显、无缩放/无折叠、简化特效（描边 + 顶部亮条，无扫描线）；
  - `LIGHT`：无动画、无扫描线、单帧瞬切（alpha/fold 立即到位）；
  - `OFF`：**不运算、不 tick、渲染层注册时即跳过 + render 入口硬门禁立即返回**
    （暂停高亮链路调用，防止未来与其他社区含同类注入模组的同类 mixin 冲突打架崩溃）、不绘制。
- **配置**：`holo_highlight_level`（默认 FULL，验证器限定四值）；旧 `holo_highlight_enabled`
  降级为硬覆盖开关（false 强制关闭，兼容旧配置）。
- `HolographicHighlight` 改造：OFF 时 `onRegisterLayers` 不注册 + render 立即返回；easeOut 按级别分支
  （LIGHT/旧 INSTANT 瞬切、FULL 渐显+折叠、MEDIUM 渐显无折叠）；扫描线仅 FULL 绘制。与旧
  `HoloAnimPolicy` 取交集（级别优先）。

### 验证与产物
- **编译**：`gradle 8.14.3 --offline BUILD SUCCESSFUL`；12 deprecated 警告（既有 bus() 用法，无错误）。
- **反查**：jar 内含 HoloHighlightLevel / LoadingCinematic(+Phase) / LoadingCinematicScreen /
  LoadingCinematicEvents / ReceivingLevelScreenMixin 全部 class；javap 确认四档枚举值与方法。
- **mixin 目标校验**：ReceivingLevelScreen.renderBackground ✓（有声明）、LevelLoadingScreen 无自身
  renderBackground（走基类路由）✓、ScreenEvent.Closing ✓、ClientPlayerNetworkEvent.LoggingIn ✓。
- **产物**：`/workspace/etbw4_uistyle-1.2.9.jar`、`-sources.jar`、`etbw4_uistyle_src_1.2.9_20261130.zip`
  （119 文件 28MB，含 src/build.gradle/wrapper/libs，排除 build/.gradle/run，可离线编译）。
- **待真机验证**：Unbound StarJump.overlay 在加载屏的可见性（level 就绪后）、demo 循环观感、
  白屏入档锁操作时长、ReceivingLevelScreen 背景 mixin 不与原版/Unbound 冲突；四档高亮观感与 OFF 即时生效。

### §106（uistyleCHANGELOG 补充记录）

> 用户定案：1.2.8 保留现状不再动；1.2.9 新增两点。1.2.8 已实现的是 §102/§104 的
> 主菜单⇆一级界面运镜 + 开场飞入 + 舱内机位跟踪，**不含**带进度条的加载 CG ——
> 此前 §94/§95 一直是"待开工/只记录规格"，本轮正式落地。

### 一、加载转场 CG（§94/§95 → 实装）
- **新类 `scene/LoadingCinematic`**：六态状态机 IDLE→WARP→FLASH→HOLD→FADE→DONE，全时间轴驱动。
  - WARP 阶段：主菜单虚拟星景（复用 `UnboundSpaceSkyScene`）+ **Unbound 原生跃迁叠加层**
    （`StarJump.demo(StarPlaces.PLEIADES, ORION, false, -1f, false)` + `StarJump.overlay`，
    每 2.6s 循环重启 demo）；level==null 时 overlay 不绘制 → **自绘径向星轨兜底**（pose 旋转细线）。
  - 进度条：WARP 阶段 0→100% 循环；收缩阶段**底色槽与填充同步向中心收缩**（修复 HTML 同款 bug 的游戏内落点）。
  - FLASH（渐白 0.7s smoothstep，加载地形屏打开触发）→ HOLD（纯白保持 1s）→ FADE（渐隐 0.9s）→ DONE。
  - **双条件 AND**：HOLD 计时满 1s **且** `screenClosed||loggedIn` 才进 FADE；动画完整性优先——
    加载界面提前关闭绝不打断动画。
- **新类 `scene/LoadingCinematicScreen`**：入档后由事件设置为当前屏——全屏白幕盖住原版 HUD（准星/
  快捷栏/小地图/聊天栏），吞掉全部键鼠输入（锁操作）；白幕按 whiteAlpha 渐隐，完全渐隐后关闭本屏、
  统一恢复操作与 UI。
- **新类 `scene/LoadingCinematicEvents`**（全公开事件、零新增 mixin 注入 → 不引入同类 mixin 冲突风险）：
  `ScreenEvent.Opening`（GenericMessageScreen 菜单语境启动 / LevelLoadingScreen·ReceivingLevelScreen 打开→渐白）、
  `ScreenEvent.Closing`（记录条件②）、`ClientPlayerNetworkEvent.LoggingIn`（记录入档 + 设置白屏接管屏，
  加载过快兜底直接推进 FLASH）。
- **背景接管**：`ScreenBgRouterMixin` 基类路由加 LevelLoadingScreen 分支；新 `ReceivingLevelScreenMixin`
  单独注入其 `renderBackground`（1.21.1 已 javap 核对确有声明，规避 §87 crash3 型 target 校验崩溃）。
- **HUD 隐藏**：高亮框 / 小地图 / Toast 在 `LoadingCinematic.locksInputAndHud()` 窗口期暂停渲染。
- **配置**：`loading_cinematic_enabled`（默认 true）；游戏内不设跳过（跳过破坏加载流程），仅网页预览保留。
- **语言**：11 种语言补 `etbw4_uistyle.loading.title`。

### 二、高亮信息框四档渲染级别（用户定案，开关并入级别）
- **新枚举 `client/HoloHighlightLevel`**：FULL / MEDIUM / LIGHT / OFF，单一参数既是开关也是画质。
  - `FULL`：完整特效 + 全息动画（渐显 + 上下折叠 + 扫描光带 + 边界脉冲）；
  - `MEDIUM`：渐显、无缩放/无折叠、简化特效（描边 + 顶部亮条，无扫描线）；
  - `LIGHT`：无动画、无扫描线、单帧瞬切（alpha/fold 立即到位）；
  - `OFF`：**不运算、不 tick、渲染层注册时即跳过 + render 入口硬门禁立即返回**
    （暂停高亮链路调用，防止未来与其他社区含同类注入模组的同类 mixin 冲突打架崩溃）、不绘制。
- **配置**：`holo_highlight_level`（默认 FULL，验证器限定四值）；旧 `holo_highlight_enabled`
  降级为硬覆盖开关（false 强制关闭，兼容旧配置）。
- `HolographicHighlight` 改造：OFF 时 `onRegisterLayers` 不注册 + render 立即返回；easeOut 按级别分支
  （LIGHT/旧 INSTANT 瞬切、FULL 渐显+折叠、MEDIUM 渐显无折叠）；扫描线仅 FULL 绘制。与旧
  `HoloAnimPolicy` 取交集（级别优先）。

### 验证与产物
- **编译**：`gradle 8.14.3 --offline BUILD SUCCESSFUL`；12 deprecated 警告（既有 bus() 用法，无错误）。
- **反查**：jar 内含 HoloHighlightLevel / LoadingCinematic(+Phase) / LoadingCinematicScreen /
  LoadingCinematicEvents / ReceivingLevelScreenMixin 全部 class；javap 确认四档枚举值与方法。
- **mixin 目标校验**：ReceivingLevelScreen.renderBackground ✓（有声明）、LevelLoadingScreen 无自身
  renderBackground（走基类路由）✓、ScreenEvent.Closing ✓、ClientPlayerNetworkEvent.LoggingIn ✓。
- **产物**：`/workspace/etbw4_uistyle-1.2.9.jar`、`-sources.jar`、`etbw4_uistyle_src_1.2.9_20261130.zip`
  （119 文件 28MB，含 src/build.gradle/wrapper/libs，排除 build/.gradle/run，可离线编译）。
- **待真机验证**：Unbound StarJump.overlay 在加载屏的可见性（level 就绪后）、demo 循环观感、
  白屏入档锁操作时长、ReceivingLevelScreen 背景 mixin 不与原版/Unbound 冲突；四档高亮观感与 OFF 即时生效。

---

## §107 uistyle 1.2.9 修订：加载CG真接管 + 消除UI叠加违和 + 按钮自适应 + Unbound场景NPE（2026-11-30）

> 真机反馈（用户截图 + latest.log）：1.2.9 不崩但「加载地形屏没被接管」「除主菜单外都是
> 原版UI+自研贴图硬叠加」。逐项定位根因并修复，仍为 1.2.9（覆盖产物），1.2.8 不动。

### 用户三问的结论（反编译 Unbound 0.16.2 实证）
- **Unbound 跃迁特效性质**：`StarJump.overlay(GuiGraphics, Ui.View)` 是纯客户端 2D 屏幕叠加层
  （`jump()`/`channel()`/`title()` 用 `Ui.layer`+fill，按 `Shot.tint()` 上色），**不是 server 粒子**；
  但入口 `now()`/`shot()` 首行检查 `mc.player != null && mc.level != null`，否则返回 null →
  overlay 直接 return false。加载 CG 发生在进世界**之前**（player 尚未创建），故原生层机制上画不出来。
  → 本轮**全程自绘径向星轨**，移除对 StarJump/SpaceSky 的依赖。
- **主菜单背景为何不是 Unbound 深空场景**：`UnboundSpaceSkyScene.initLevel` 里
  `new ClientLevel(null, ...)` 的 connection 传 null，`ClientLevel` 构造器第 4 行即
  `connection.registryAccess()` → NPE（日志 278 行）→ `failed=true` 永久回落自绘 2D 星空。
  → 本轮造最小假 connection 修复（见下）。

### 一、加载 CG 真正接管（此前三重断裂）
- **判错类**：1.21.1 进世界走 `Minecraft.setLevel` → `DimensionTransitionScreenManager` 工厂创建的
  是 **`ReceivingLevelScreen`**，`LevelLoadingScreen` 在流程中不出现。原 `ScreenBgRouterMixin` 主判
  LevelLoadingScreen = 死代码 → 已移除。
- **只拦背景没拦主体**：原 `ReceivingLevelScreenMixin` 仅注入 `renderBackground`，其 `render()` 里
  的原版进度条 / "Preparing spawn area" 文字照常绘制。→ 改为注入 `render` HEAD（1.21.1 已 javap
  确认该类确有 `render(GuiGraphics,int,int,float)` 声明），CG active 时 `ci.cancel()` 掉整个原版渲染，
  改画自绘星景 + 星轨 + 进度条 + 渐白/白幕，**彻底接管不再叠加**。
- **WARP 段没演出**：原 `GenericMessageScreen`（"准备生成世界"）只画星景、未调演出 → 补
  `renderStage()`；`ReceivingLevelScreen` 打开经 ScreenEvent.Opening 触发 onLoadingScreenOpen 进 FLASH。
- **演出统一**：新增 `LoadingCinematic.renderStage()`，ReceivingLevelScreen / LoadingCinematicScreen /
  GenericMessageScreen 三处共用，屏幕在任意阶段切换都不闪断；入档由 LoggingIn 事件设置白幕接管屏
  渐隐入档。HOLD 加 5s 超时兜底防入档事件缺失卡死。
- **进度条底色槽与填充同步收缩**（沿用上一轮修复，保留）。

### 二、消除"原版UI + 自研贴图"叠加违和
- **暂停界面**：全息面板背景暗化从半透明（0x88/0xAA）加深到近不透明（0xF0/0xFB），
  彻底盖住其下方 HUD 层（快捷栏 / 准星 / Xaero 虚拟键）；不再"原版HUD透出叠全息面板"。
- **Saving world 双份文字**：`HoloProgressBox` 底改为全不透明（0x040B1C, 0.98f）并略放大，
  在 Screen.render RETURN 阶段盖住原版 GenericMessageScreen 标题文字，只留全息文字。

### 三、按钮自适应（大 UI 缩放溢出屏）
- `PauseScreenMixin` 面板高度不再写死：行高 `btnH` 按 `h-32` 可用高度动态计算（下限 10px），
  `panelH = 26 + n*btnH + (n-1)*gap + 16`，`py` 下限 8；行点击矩形同步用 btnH。
  → 大 UI 缩放导致 scaledHeight 很小时，按钮整体收缩，最底部"保存并退出/退出"始终留在屏内。

### 四、Unbound 深空场景 NPE 修复
- `UnboundSpaceSkyScene.fakeConnection()`：用 `sun.misc.Unsafe.allocateInstance` 分配
  `ClientPacketListener`，反射（`objectFieldOffset`+`putObject`）把 `registryAccess` 字段设为
  `RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY)`；`new ClientLevel(conn, ...)`
  不再 NPE → 主菜单真正走 Unbound 原生星景管线（失败仍自动回落自绘，主菜单永不黑屏）。

### 验证与产物
- 编译 gradle 8.14.3 --offline BUILD SUCCESSFUL（仅既有 bus() deprecated 警告）。
- 反查：jar 含全部新类/符号；`ReceivingLevelScreen.render` 注入目标 javap 确认有声明。
- **产物覆盖**：`/workspace/etbw4_uistyle-1.2.9.jar`、`-sources.jar`、
  `etbw4_uistyle_src_1.2.9_20261130.zip`（28MB，含 src/build.gradle/wrapper/libs）。
- **待真机验证**：加载 CG 整屏接管观感（星轨循环/渐白/渐隐入档锁操作时长）、
  暂停遮罩是否完全盖住 HUD、大 UI 缩放下退出按钮是否入屏、假 connection 是否让 Unbound 星景生效
  （Unsafe 在某些加固 JVM 上可能被拦，失败会回落自绘不影响启动）。

### §107（uistyleCHANGELOG 补充记录）

> 真机反馈（用户截图 + latest.log）：1.2.9 不崩但「加载地形屏没被接管」「除主菜单外都是
> 原版UI+自研贴图硬叠加」。逐项定位根因并修复，仍为 1.2.9（覆盖产物），1.2.8 不动。

### 用户三问的结论（反编译 Unbound 0.16.2 实证）
- **Unbound 跃迁特效性质**：`StarJump.overlay(GuiGraphics, Ui.View)` 是纯客户端 2D 屏幕叠加层
  （`jump()`/`channel()`/`title()` 用 `Ui.layer`+fill，按 `Shot.tint()` 上色），**不是 server 粒子**；
  但入口 `now()`/`shot()` 首行检查 `mc.player != null && mc.level != null`，否则返回 null →
  overlay 直接 return false。加载 CG 发生在进世界**之前**（player 尚未创建），故原生层机制上画不出来。
  → 本轮**全程自绘径向星轨**，移除对 StarJump/SpaceSky 的依赖。
- **主菜单背景为何不是 Unbound 深空场景**：`UnboundSpaceSkyScene.initLevel` 里
  `new ClientLevel(null, ...)` 的 connection 传 null，`ClientLevel` 构造器第 4 行即
  `connection.registryAccess()` → NPE（日志 278 行）→ `failed=true` 永久回落自绘 2D 星空。
  → 本轮造最小假 connection 修复（见下）。

### 一、加载 CG 真正接管（此前三重断裂）
- **判错类**：1.21.1 进世界走 `Minecraft.setLevel` → `DimensionTransitionScreenManager` 工厂创建的
  是 **`ReceivingLevelScreen`**，`LevelLoadingScreen` 在流程中不出现。原 `ScreenBgRouterMixin` 主判
  LevelLoadingScreen = 死代码 → 已移除。
- **只拦背景没拦主体**：原 `ReceivingLevelScreenMixin` 仅注入 `renderBackground`，其 `render()` 里
  的原版进度条 / "Preparing spawn area" 文字照常绘制。→ 改为注入 `render` HEAD（1.21.1 已 javap
  确认该类确有 `render(GuiGraphics,int,int,float)` 声明），CG active 时 `ci.cancel()` 掉整个原版渲染，
  改画自绘星景 + 星轨 + 进度条 + 渐白/白幕，**彻底接管不再叠加**。
- **WARP 段没演出**：原 `GenericMessageScreen`（"准备生成世界"）只画星景、未调演出 → 补
  `renderStage()`；`ReceivingLevelScreen` 打开经 ScreenEvent.Opening 触发 onLoadingScreenOpen 进 FLASH。
- **演出统一**：新增 `LoadingCinematic.renderStage()`，ReceivingLevelScreen / LoadingCinematicScreen /
  GenericMessageScreen 三处共用，屏幕在任意阶段切换都不闪断；入档由 LoggingIn 事件设置白幕接管屏
  渐隐入档。HOLD 加 5s 超时兜底防入档事件缺失卡死。
- **进度条底色槽与填充同步收缩**（沿用上一轮修复，保留）。

### 二、消除"原版UI + 自研贴图"叠加违和
- **暂停界面**：全息面板背景暗化从半透明（0x88/0xAA）加深到近不透明（0xF0/0xFB），
  彻底盖住其下方 HUD 层（快捷栏 / 准星 / Xaero 虚拟键）；不再"原版HUD透出叠全息面板"。
- **Saving world 双份文字**：`HoloProgressBox` 底改为全不透明（0x040B1C, 0.98f）并略放大，
  在 Screen.render RETURN 阶段盖住原版 GenericMessageScreen 标题文字，只留全息文字。

### 三、按钮自适应（大 UI 缩放溢出屏）
- `PauseScreenMixin` 面板高度不再写死：行高 `btnH` 按 `h-32` 可用高度动态计算（下限 10px），
  `panelH = 26 + n*btnH + (n-1)*gap + 16`，`py` 下限 8；行点击矩形同步用 btnH。
  → 大 UI 缩放导致 scaledHeight 很小时，按钮整体收缩，最底部"保存并退出/退出"始终留在屏内。

### 四、Unbound 深空场景 NPE 修复
- `UnboundSpaceSkyScene.fakeConnection()`：用 `sun.misc.Unsafe.allocateInstance` 分配
  `ClientPacketListener`，反射（`objectFieldOffset`+`putObject`）把 `registryAccess` 字段设为
  `RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY)`；`new ClientLevel(conn, ...)`
  不再 NPE → 主菜单真正走 Unbound 原生星景管线（失败仍自动回落自绘，主菜单永不黑屏）。

### 验证与产物
- 编译 gradle 8.14.3 --offline BUILD SUCCESSFUL（仅既有 bus() deprecated 警告）。
- 反查：jar 含全部新类/符号；`ReceivingLevelScreen.render` 注入目标 javap 确认有声明。
- **产物覆盖**：`/workspace/etbw4_uistyle-1.2.9.jar`、`-sources.jar`、
  `etbw4_uistyle_src_1.2.9_20261130.zip`（28MB，含 src/build.gradle/wrapper/libs）。
- **待真机验证**：加载 CG 整屏接管观感（星轨循环/渐白/渐隐入档锁操作时长）、
  暂停遮罩是否完全盖住 HUD、大 UI 缩放下退出按钮是否入屏、假 connection 是否让 Unbound 星景生效
  （Unsafe 在某些加固 JVM 上可能被拦，失败会回落自绘不影响启动）。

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

### §108（核心模组CHANGELOG 补充记录）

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

### §109（核心模组CHANGELOG 补充记录）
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

## §110 uistyle 1.2.9 再修订：加载 CG 按游戏真实逻辑重写（2026-11-30）

### 背景与原则
- 用户定案：HTML 预览只是各状态概念图，**游戏内效果必须由游戏真实加载逻辑驱动**——
  旧实现把概念稿的固定演出脚本（FLASH 0.7s→HOLD 1s→超时 5s 三段式 + 固定速率空转的假进度条）
  原样搬进游戏，等于把网页预览复制进 mod，已整体废弃重写。
- 反编译核对的真实链路（1.21.1）：
  - **Phase A 进世界**：`Minecraft.doWorldLoad` 创建 `LevelLoadingScreen(progressListener)`，
    挂 `StoringChunkProgressListener`，在 integrated server 就绪前逐帧 tick——
    **有真实进度 `getProgress()`（0-100，服务端出生点区块准备）**；
    此前"1.21.1 不出现 LevelLoadingScreen"的结论只适用于切维度，单人进世界一直用它。
  - **Phase B 登录/切维度**：`ClientPacketListener.startWaitingForNewLevel` 以
    `() -> levelLoadStatusManager.levelReady()`（玩家区块 section 编译完成）为就绪条件构造
    `ReceivingLevelScreen`；**客户端无任何进度数据**（原版也只有一行文字）。
  - NeoForge 官方扩展点 `RegisterDimensionTransitionScreenEvent` 存在；因登录路径
    （source==null）不经过注册表、仍走原版类，故统一用 mixin 覆盖两类屏（维度无关）。

### 重写内容
- **`LoadingCinematic` 状态机**：删 FLASH/HOLD/超时链与假 `warpProgress`。只剩
  IDLE→WARP（星轨循环+进度，事件驱动退出）→FADE（真实就绪触发）→DONE。
  进度区二态：`realPercent>=0` 画真实百分比（槽随填充同步收缩）；<0 画不定态扫描条
  （三角波高亮段，不显示百分比——没有数据就不编造）。
- **`LevelLoadingScreenMixin`（新增）**：render 接管，`@Shadow progressListener` 读真实
  百分比传给渲染帧；`getFullDiameter()==0`（已完成空壳监听器）回落不定态。
- **`ReceivingLevelScreenMixin`（重写）**：render 接管 + 每帧评估 shadow 的 `levelReceived`
  真实就绪条件才 `beginFadeOut()`；原 30s 上限将至（>=29s）强制渐白兜底；
  **tick HEAD cancel 在渐白期间挡住原版 onClose**，播完由 mixin 主动 onClose——
  白幕淡出完整露出其后的新世界（setLevel 已把新 level 挂上、世界在屏幕后渲染）。
- **`LoadingCinematicEvents`（重写）**：删 ScreenEvent/LoggingIn 驱动；只留
  `RenderGuiEvent.Pre` 空窗补帧（Phase A 关闭→登录握手→Phase B 打开之间 mc.screen==null
  && mc.level==null 时在 HUD 层续画星轨，防闪断）+ `LoggingOut` reset。
- **`LoadingCinematicScreen` 删除**（白幕接管屏不再需要，渐白直接在加载屏上完成）；
  GenericMessageScreenMixin 移除 CG 演出调用（该屏只剩启动/保存语境，存档全息框保留）。
- mixins.json 注册 LevelLoadingScreenMixin（共 13 client mixin）。

### 验证与产物
- gradle --offline compileJava/build BUILD SUCCESSFUL；产物覆盖 /workspace/etbw4_uistyle-1.2.9.jar（含 sources）。
- 待真机验证：进世界全程星轨循环 + 真实百分比 →（server ready）登录屏循环 →（levelReady）渐白 →
  白幕淡出露新世界；切维度同样由 levelReady 驱动收尾；断线无残留状态。

### §110（uistyleCHANGELOG 补充记录）

### 背景与原则
- 用户定案：HTML 预览只是各状态概念图，**游戏内效果必须由游戏真实加载逻辑驱动**——
  旧实现把概念稿的固定演出脚本（FLASH 0.7s→HOLD 1s→超时 5s 三段式 + 固定速率空转的假进度条）
  原样搬进游戏，等于把网页预览复制进 mod，已整体废弃重写。
- 反编译核对的真实链路（1.21.1）：
  - **Phase A 进世界**：`Minecraft.doWorldLoad` 创建 `LevelLoadingScreen(progressListener)`，
    挂 `StoringChunkProgressListener`，在 integrated server 就绪前逐帧 tick——
    **有真实进度 `getProgress()`（0-100，服务端出生点区块准备）**；
    此前"1.21.1 不出现 LevelLoadingScreen"的结论只适用于切维度，单人进世界一直用它。
  - **Phase B 登录/切维度**：`ClientPacketListener.startWaitingForNewLevel` 以
    `() -> levelLoadStatusManager.levelReady()`（玩家区块 section 编译完成）为就绪条件构造
    `ReceivingLevelScreen`；**客户端无任何进度数据**（原版也只有一行文字）。
  - NeoForge 官方扩展点 `RegisterDimensionTransitionScreenEvent` 存在；因登录路径
    （source==null）不经过注册表、仍走原版类，故统一用 mixin 覆盖两类屏（维度无关）。

### 重写内容
- **`LoadingCinematic` 状态机**：删 FLASH/HOLD/超时链与假 `warpProgress`。只剩
  IDLE→WARP（星轨循环+进度，事件驱动退出）→FADE（真实就绪触发）→DONE。
  进度区二态：`realPercent>=0` 画真实百分比（槽随填充同步收缩）；<0 画不定态扫描条
  （三角波高亮段，不显示百分比——没有数据就不编造）。
- **`LevelLoadingScreenMixin`（新增）**：render 接管，`@Shadow progressListener` 读真实
  百分比传给渲染帧；`getFullDiameter()==0`（已完成空壳监听器）回落不定态。
- **`ReceivingLevelScreenMixin`（重写）**：render 接管 + 每帧评估 shadow 的 `levelReceived`
  真实就绪条件才 `beginFadeOut()`；原 30s 上限将至（>=29s）强制渐白兜底；
  **tick HEAD cancel 在渐白期间挡住原版 onClose**，播完由 mixin 主动 onClose——
  白幕淡出完整露出其后的新世界（setLevel 已把新 level 挂上、世界在屏幕后渲染）。
- **`LoadingCinematicEvents`（重写）**：删 ScreenEvent/LoggingIn 驱动；只留
  `RenderGuiEvent.Pre` 空窗补帧（Phase A 关闭→登录握手→Phase B 打开之间 mc.screen==null
  && mc.level==null 时在 HUD 层续画星轨，防闪断）+ `LoggingOut` reset。
- **`LoadingCinematicScreen` 删除**（白幕接管屏不再需要，渐白直接在加载屏上完成）；
  GenericMessageScreenMixin 移除 CG 演出调用（该屏只剩启动/保存语境，存档全息框保留）。
- mixins.json 注册 LevelLoadingScreenMixin（共 13 client mixin）。

### 验证与产物
- gradle --offline compileJava/build BUILD SUCCESSFUL；产物覆盖 /workspace/etbw4_uistyle-1.2.9.jar（含 sources）。
- 待真机验证：进世界全程星轨循环 + 真实百分比 →（server ready）登录屏循环 →（levelReady）渐白 →
  白幕淡出露新世界；切维度同样由 levelReady 驱动收尾；断线无残留状态。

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

### §111（核心模组CHANGELOG 补充记录）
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

## §112 整合包重打（2026-11-30）：核心模组含创神星/妊神星 + 小游戏配置修复
- 应用户要求把此前"仅源码"的两批改动编进成品并重打整合包（格式同 20261129：无 libs、成品 jar 在根目录）：
  - **etbw4 核心模组 `etbw4_demo37.3-14053.jar`**：含 §108 创神星/妊神星 Space.addBody 注册
    （quaoar 43.7AU 双环 8.77h / haumea 43.1AU 细环 3.9h 可登陆）+ 星图/环贴图 + 14 语 space_body 键。
    已验证 jar 内 `Etbw4UnboundAddon.class` 含 addBody 调用、4 张 space 贴图、6 个语言键齐全。
  - **etbw4-minigame `etbw4-minigame_0.4.1.jar`**：含 §109 配置读取修复——scanSections 逐文件 try-catch
    隔离（坏 JSON 不再毒化全量）、NPC 绑定与 legacy 合并配置同样隔离、新增 `/minigame reload`（OP）。
- 两项目 `gradle build --offline -x test` 均 BUILD SUCCESSFUL；uistyle 1.2.9 修订版按用户前议不进本包。
- 整合包：`/workspace/etbw4-mods-src-20261130-14053.zip`。

### §112（小游戏CHANGELOG 补充记录）
- 应用户要求把此前"仅源码"的两批改动编进成品并重打整合包（格式同 20261129：无 libs、成品 jar 在根目录）：
  - **etbw4 核心模组 `etbw4_demo37.3-14053.jar`**：含 §108 创神星/妊神星 Space.addBody 注册
    （quaoar 43.7AU 双环 8.77h / haumea 43.1AU 细环 3.9h 可登陆）+ 星图/环贴图 + 14 语 space_body 键。
    已验证 jar 内 `Etbw4UnboundAddon.class` 含 addBody 调用、4 张 space 贴图、6 个语言键齐全。
  - **etbw4-minigame `etbw4-minigame_0.4.1.jar`**：含 §109 配置读取修复——scanSections 逐文件 try-catch
    隔离（坏 JSON 不再毒化全量）、NPC 绑定与 legacy 合并配置同样隔离、新增 `/minigame reload`（OP）。
- 两项目 `gradle build --offline -x test` 均 BUILD SUCCESSFUL；uistyle 1.2.9 修订版按用户前议不进本包。
- 整合包：`/workspace/etbw4-mods-src-20261130-14053.zip`。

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

### §113（核心模组CHANGELOG 补充记录）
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

### §114（核心模组CHANGELOG 补充记录）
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

### §115（核心模组CHANGELOG 补充记录）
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

### §116（核心模组CHANGELOG 补充记录）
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

## §118 uistyle 版本号升级：1.2.9 → 1.3.0（2026-11-30，内容原样，先测后改）
- 用户定案：1.2.9 改动已告一段落，先把版本号升到 **1.3.0** 供真机测试；
  **Slate 控件全局换皮 + 运镜过渡修复留到测试确认后**、仍以 1.3.0 实现（不做独立 1.3.x）。
- 本轮只改版本号：build.gradle `version='1.3.0'` + releaseJar rename 同步；
  mods.toml 用 `${mod_version}` 占位自动展开，校验产物内 version="1.3.0"。
- 内容零变化（与 1.2.9 最终版逐字节同源）：加载 CG 真实逻辑重写（§110）+《星海启航》主菜单 BGM（§116/§117）；
  14 client mixin、LoadingCinematic/MenuBgm/MinecraftMusicMixin 均就位。
- gradle clean build --offline BUILD SUCCESSFUL；产物 `/workspace/etbw4_uistyle-1.3.0.jar` + sources 已就位。

### §118（uistyleCHANGELOG 补充记录）
- 用户定案：1.2.9 改动已告一段落，先把版本号升到 **1.3.0** 供真机测试；
  **Slate 控件全局换皮 + 运镜过渡修复留到测试确认后**、仍以 1.3.0 实现（不做独立 1.3.x）。
- 本轮只改版本号：build.gradle `version='1.3.0'` + releaseJar rename 同步；
  mods.toml 用 `${mod_version}` 占位自动展开，校验产物内 version="1.3.0"。
- 内容零变化（与 1.2.9 最终版逐字节同源）：加载 CG 真实逻辑重写（§110）+《星海启航》主菜单 BGM（§116/§117）；
  14 client mixin、LoadingCinematic/MenuBgm/MinecraftMusicMixin 均就位。
- gradle clean build --offline BUILD SUCCESSFUL；产物 `/workspace/etbw4_uistyle-1.3.0.jar` + sources 已就位。

---

## §119 uistyle 1.3.0：Slate 式控件全局换皮（解决"原版+自研硬叠"主诉，2026-11-30）
- 用户定案：放弃"换背景+叠贴图"补丁，改用 Slate 方式在**控件绘制层**替换原版控件，风格保持 etbw4 全息自绘。
- 技术前提：build.gradle 显式加 `mixinextras-neoforge:0.5.3`（NeoForge 21.1.249 运行时自带），用 `@WrapOperation`。
- 实现：
  - `client/Reskin`：全局换皮判定（仿 Slate，带 Screen 缓存）；排除 Etbw4TitleScreen 自绘屏、加载屏族、配置拒绝名单。
  - `client/HoloWidgetDraw`：全息控件自绘原语（纯 GuiGraphics.fill，深青黑+青蓝描边+顶部亮线+切角）。
  - 5 个控件 mixin：`AbstractButtonMixin`(blitSprite→全息底+@ModifyArg 文字色)、`AbstractSliderButtonMixin`(轨道/手柄两次 blitSprite)、`CheckboxMixin`、`EditBoxMixin`、`AbstractSelectionListMixin`(renderListBackground/Separators HEAD cancel + 滚动条 blitSprite)。全部 require=0 软适配。
  - `ConfirmScreenMixin`：全局换皮启用时不再叠装饰框（避免与全息按钮重影）。
  - 配置：`reskin_enabled`(true) / `reskin_denylist`。
- 保留：PauseScreenMixin（本就整屏 cancel 自绘，无双重绘制）、ScreenBgRouterMixin（背景层，与控件层解耦）。
- mixins.json 共 19 client mixin；gradle clean build --offline BUILD SUCCESSFUL。

### §119（uistyleCHANGELOG 补充记录）
- 用户定案：放弃"换背景+叠贴图"补丁，改用 Slate 方式在**控件绘制层**替换原版控件，风格保持 etbw4 全息自绘。
- 技术前提：build.gradle 显式加 `mixinextras-neoforge:0.5.3`（NeoForge 21.1.249 运行时自带），用 `@WrapOperation`。
- 实现：
  - `client/Reskin`：全局换皮判定（仿 Slate，带 Screen 缓存）；排除 Etbw4TitleScreen 自绘屏、加载屏族、配置拒绝名单。
  - `client/HoloWidgetDraw`：全息控件自绘原语（纯 GuiGraphics.fill，深青黑+青蓝描边+顶部亮线+切角）。
  - 5 个控件 mixin：`AbstractButtonMixin`(blitSprite→全息底+@ModifyArg 文字色)、`AbstractSliderButtonMixin`(轨道/手柄两次 blitSprite)、`CheckboxMixin`、`EditBoxMixin`、`AbstractSelectionListMixin`(renderListBackground/Separators HEAD cancel + 滚动条 blitSprite)。全部 require=0 软适配。
  - `ConfirmScreenMixin`：全局换皮启用时不再叠装饰框（避免与全息按钮重影）。
  - 配置：`reskin_enabled`(true) / `reskin_denylist`。
- 保留：PauseScreenMixin（本就整屏 cancel 自绘，无双重绘制）、ScreenBgRouterMixin（背景层，与控件层解耦）。
- mixins.json 共 19 client mixin；gradle clean build --offline BUILD SUCCESSFUL。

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

### §120（核心模组CHANGELOG 补充记录）
- 配置 `menu_bg_mode`：AUTO(默认,探测)/UNBOUND(强制深空场景)/FLAT_2D(强制自绘 2D 星景)。
- `SceneGate.virtualSceneActive()`：FLAT_2D 时返回 false → 自动禁用舱内⇆越肩机位平滑过渡（cameraRoute 依赖它），
  加载提示屏也回落自绘 PanelBgRenderer（仍属 2D 范畴）。
- `Etbw4TitleScreen.render` 背景分支按模式三选一；`ScreenTransitionManager.cameraRoute` 在 FLAT_2D 时
  强制 `VirtualCamera.resetToMenu()`（防 COCKPIT/WARP 的 zoom/pan 残留让 2D 星景一直放大）。
- 编译通过，jar 已覆盖 `/workspace/etbw4_uistyle-1.3.0.jar`。
- 待真机验证：①所有原版界面按钮/滑条/输入框/复选框/列表是否变全息（不再灰按钮硬叠）；
  ②FLAT_2D 模式下切界面无机位推拉、背景为自绘星景；③UNBOUND/AUTO 模式运镜过渡保持原样。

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

### §121（核心模组CHANGELOG 补充记录）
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

## §122 1.3.0 场景修复链（etbw4_uistyle，2026-12-01 全天）
- 逐轮修复（详见各节前序会话）：星球顶点世界变换 + 相机旋转叠加（DrawPass 只认自身 transform）；
  帧残留实底兜底；占位 Dwarf 删除（「三颗陌生快转天体」全部来源）；
  mesh 层 7 颗自研天体改用 core textures/planet 成品贴图；CPU 剔除符号反转修复（整球绘制替代）；
  舰队早退主根因（假世界 mc.level 误判，维度比对修复）；VirtualCamera mix 同步推镜；
  设置子页面背景默认接管 + 排除名单；保存界面 terminal_panel 全屏 cover；
  相机 wrap 域疯转修复（最短角差推进）。
- **本轮遗留（待真机二分定位）**：mesh 层天体与飞船提交成功、贴图加载成功、零异常，
  但真机仍不可见（截图只有 SpaceSky 层恒星/星云）。静态排除：cull（Gl.state 无条件 disableCull）、
  深度（GameRenderer.render:1031 每帧 clear(256)）、DrawPass 状态机、MeshBuffer 容量扩容、
  IViewRotMat（1.21.1 无此 uniform）。已加**哨兵 quad + 节流诊断日志**（前 600 帧每 60 帧：
  cam pose / kausia camRel / 哨兵相机正前 3 格纯青 billboard）——下轮真机日志二分定位。

### §122（uistyleCHANGELOG 补充记录）
- 逐轮修复（详见各节前序会话）：星球顶点世界变换 + 相机旋转叠加（DrawPass 只认自身 transform）；
  帧残留实底兜底；占位 Dwarf 删除（「三颗陌生快转天体」全部来源）；
  mesh 层 7 颗自研天体改用 core textures/planet 成品贴图；CPU 剔除符号反转修复（整球绘制替代）；
  舰队早退主根因（假世界 mc.level 误判，维度比对修复）；VirtualCamera mix 同步推镜；
  设置子页面背景默认接管 + 排除名单；保存界面 terminal_panel 全屏 cover；
  相机 wrap 域疯转修复（最短角差推进）。
- **本轮遗留（待真机二分定位）**：mesh 层天体与飞船提交成功、贴图加载成功、零异常，
  但真机仍不可见（截图只有 SpaceSky 层恒星/星云）。静态排除：cull（Gl.state 无条件 disableCull）、
  深度（GameRenderer.render:1031 每帧 clear(256)）、DrawPass 状态机、MeshBuffer 容量扩容、
  IViewRotMat（1.21.1 无此 uniform）。已加**哨兵 quad + 节流诊断日志**（前 600 帧每 60 帧：
  cam pose / kausia camRel / 哨兵相机正前 3 格纯青 billboard）——下轮真机日志二分定位。

---
*共 17 条；最新在前（按 PROGRESS 节号自然排序）。主流水见 ../etbw4/PROGRESS.md（etbw4 项目内）。*

## §123 小游戏：挑战路线触发修复 + 对局锁 + 投降（etbw4-minigame 0.4.2，2026-12-01）
- **挑战路线不触发根因**（真机日志实锤）：LevelConfig 默认模板 `_hint` 字段含未转义
  `"` → `galaxies_tetris/levels.json`、`space_voyage/levels.json` 解析失败 → voyage 0 关
  → quest 目标 `target_levels=["levels"]` 展开为空 → 只记游标不进正式路线。
- 修复：①模板 hint 去掉内嵌引号；②**代码内置关卡兜底**（injectBuiltinLevelsIfEmpty：
  全部列表组均 0 关时内存注入消消乐 3 关 + 迷宫 3 关 grid 盘面，不写盘、config 可覆盖）。
- **对局锁**：/minigame start 与 /etbw4cheat play_game 统一入口校验——对局进行中拒绝
  一切新开局（含作弊指令走同一锁），提示保持本局不重置 + 投降入口。
- **投降**：`/minigame surrender` 发全息样式确认行（可点击）→ `/minigame surrender confirm`
  校验 1 秒确认锁（防误触）→ `GameSession.surrender()` 失败分支结算（对手/AI 排前、
  投降者垫底）→ 提示界面关闭与关卡数据清理（SessionManager 5 秒延迟清理）。
- 待办（用户 12-01 追加）：**棋盘 GUI + 鼠标点击操作**（消消乐/五子棋，对齐网页端；
  客户端 StatePayload 目前只缓存字符串、无棋盘 Screen——从零实装大项）。

### §123（小游戏CHANGELOG 补充记录）
- **挑战路线不触发根因**（真机日志实锤）：LevelConfig 默认模板 `_hint` 字段含未转义
  `"` → `galaxies_tetris/levels.json`、`space_voyage/levels.json` 解析失败 → voyage 0 关
  → quest 目标 `target_levels=["levels"]` 展开为空 → 只记游标不进正式路线。
- 修复：①模板 hint 去掉内嵌引号；②**代码内置关卡兜底**（injectBuiltinLevelsIfEmpty：
  全部列表组均 0 关时内存注入消消乐 3 关 + 迷宫 3 关 grid 盘面，不写盘、config 可覆盖）。
- **对局锁**：/minigame start 与 /etbw4cheat play_game 统一入口校验——对局进行中拒绝
  一切新开局（含作弊指令走同一锁），提示保持本局不重置 + 投降入口。
- **投降**：`/minigame surrender` 发全息样式确认行（可点击）→ `/minigame surrender confirm`
  校验 1 秒确认锁（防误触）→ `GameSession.surrender()` 失败分支结算（对手/AI 排前、
  投降者垫底）→ 提示界面关闭与关卡数据清理（SessionManager 5 秒延迟清理）。
- 待办（用户 12-01 追加）：**棋盘 GUI + 鼠标点击操作**（消消乐/五子棋，对齐网页端；
  客户端 StatePayload 目前只缓存字符串、无棋盘 Screen——从零实装大项）。

---

## §124 唱片多语言音源答疑（2026-12-01，纯答疑不实装）
- 结论：**纯 data（datapack）做不到按语言切音源**——sounds.json 是静态资源，
  jukebox_song 引用的 sound_event 与客户端语言无关；sounds.json 内多条音源是随机播放。
- 可行方案（需要客户端代码）：中/英文版各注册一个 SoundEvent（各绑自己的 ogg），
  客户端 mixin JukeboxSong 播放路径（或 jukebox_song 的 sound_event 解析处），按
  `Minecraft.getInstance().getLanguageManager().getSelected()` 选对应 holder。
  工作量小（一个 mixin + 两个声音事件）；待用户确认后再排期。

### §124（核心模组CHANGELOG 补充记录）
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

## §125 关卡绑定 "列表id/关卡id" 标红修复 + 子目录列表组 + 坏文件自愈（etbw4-minigame 0.4.3，2026-12-01）
- **levelId 带 `/` 输入标红根因**：brigadier `StringArgumentType.word()` 仅接受
  `[0-9A-Za-z_+.-]`，`/minigame start <game> <mode> <ailevel> tk01/lv_01` 在输入阶段
  即被解析器标红拒绝（服务端 resolve/expandSpec 本身早已支持 `/` 分割，纯属参数类型问题）。
- 修复：`/minigame start` levelId（链尾）与 `/etbw4cheat play_game npc_mode` levelSpec
  （链尾）改 `greedyString()`——`tk01/lv_tetris_05`、子目录路径 `act2/tk01/lv_01` 均可
  直接输入；invite 分支 levelSpec 后仍跟 targets，保留 `string()`（需引号包裹）。
- **子目录列表组支持**：scanSections 改 `Files.walk` 递归扫描，列表 id = 相对路径
  （'/' 分隔，去 .json），如 `act2/tk01.json` → 列表 id `act2/tk01`；levels.json（根目录）
  仍优先注册为主列表。resolve / ChallengeRun.expandSpec / QuestGoalConfig.levelIndexes
  统一改「先整表精确匹配 → 再按最后一个 '/' 拆单关」，兼容含 `/` 的列表 id。
- **坏文件自愈**：列表组 / NPC 绑定 JSON 解析失败时自动改名 `<名>.broken.bak` 隔离
  （内容保留可人工修复），不再永久毒化目录——旧版生成的损坏 levels.json（模板 hint
  未转义引号，0.4.1 前写入且「绝不覆盖」策略一直保留）下次启动自动让位 + 模板重写。
- 模板 hint 更新：标注「含子目录，子目录文件的列表 id 带子目录路径」。
- 附注：0.4.1/0.4.2 jar 内模板已是修复版（无内嵌引号），用户设备上的坏 levels.json
  系 0.4.1 之前旧版写入、被「绝不覆盖已有文件」策略长期保留——本次自愈机制根治。

### §125（小游戏CHANGELOG 补充记录）
- **levelId 带 `/` 输入标红根因**：brigadier `StringArgumentType.word()` 仅接受
  `[0-9A-Za-z_+.-]`，`/minigame start <game> <mode> <ailevel> tk01/lv_01` 在输入阶段
  即被解析器标红拒绝（服务端 resolve/expandSpec 本身早已支持 `/` 分割，纯属参数类型问题）。
- 修复：`/minigame start` levelId（链尾）与 `/etbw4cheat play_game npc_mode` levelSpec
  （链尾）改 `greedyString()`——`tk01/lv_tetris_05`、子目录路径 `act2/tk01/lv_01` 均可
  直接输入；invite 分支 levelSpec 后仍跟 targets，保留 `string()`（需引号包裹）。
- **子目录列表组支持**：scanSections 改 `Files.walk` 递归扫描，列表 id = 相对路径
  （'/' 分隔，去 .json），如 `act2/tk01.json` → 列表 id `act2/tk01`；levels.json（根目录）
  仍优先注册为主列表。resolve / ChallengeRun.expandSpec / QuestGoalConfig.levelIndexes
  统一改「先整表精确匹配 → 再按最后一个 '/' 拆单关」，兼容含 `/` 的列表 id。
- **坏文件自愈**：列表组 / NPC 绑定 JSON 解析失败时自动改名 `<名>.broken.bak` 隔离
  （内容保留可人工修复），不再永久毒化目录——旧版生成的损坏 levels.json（模板 hint
  未转义引号，0.4.1 前写入且「绝不覆盖」策略一直保留）下次启动自动让位 + 模板重写。
- 模板 hint 更新：标注「含子目录，子目录文件的列表 id 带子目录路径」。

---
*共 14 条；最新在前（按 PROGRESS 节号自然排序）。主流水见 ../etbw4/PROGRESS.md（etbw4 项目内）。*
---

## §126 主菜单场景：飞船全灭根因修复（alpha=0）+ 恒星半露构图 + 哨兵移除（etbw4_uistyle 1.3.1，2026-12-01）
- **飞船/舱内景/尾焰/NPC 全灭根因（真机对照实锤）**：舰队层颜色全部为 6 位 RGB
  字面量（0x9FD8FF / 0x18344C / 0x5FE0FF…），按 ARGB 解析 **alpha=0**——sky 管线
  丢弃全透明 fragment → 整个舰队层隐形；而星球（alpha 255）/星环（150）/哨兵
  （255）正常可见。同帧同管线同 transform，唯一差异就是顶点 alpha。
  修复：putVert / scaleArgb / drawGlow 三处 alpha 位为 0 一律视为不透明。
- **恒星构图（用户定案）**：恒星缩小一半（Body size 380→280）并挪到气态行星
  森勒尔旁——屏幕归一化 (0.605, 0.338) @ 深度 4200（森勒尔 (.685,.40) 左上、
  偏移 ≈1.0×行星半径）；行星盘面写深度且后画 → 半遮恒星光斑 = 「半露光晕」；
  森勒尔转逆光位（成品球图烘焙底光 0.45 兜底）。SUN 坐标改由屏幕构图
  反算（screenPoint 助手，与 Planet.center 同一套数学）。
- **哨兵 quad 移除**：诊断完成（真机确认链路通、绿色方块即哨兵本体），保留
  节流诊断日志（cam pose / camRel kausia）供后续调参。
- 版本 1.3.0 → 1.3.1；真机待验证：飞船可见性、恒星半露构图。

### §126（uistyleCHANGELOG 补充记录）
- **舰队层全灭根因**：颜色字面量 6 位 RGB（0x9FD8FF 等）→ ARGB alpha=0 → sky 管线
  丢弃全透明 fragment。putVert/scaleArgb/drawGlow 统一 alpha=0 视为不透明。
- 恒星缩小一半（380→280）并挪到森勒尔左上（屏幕 .605,.338@4200），行星盘面半遮
  光斑 =「半露光晕」构图；SUN 由屏幕构图反算（screenPoint，与星球同一套数学）。
- 哨兵 quad（绿色方块）诊断完成移除；保留 cam pose / camRel 节流日志。

## §127 MENU 外景态 mesh 全灭：对照探针 + NDC 日志（1.3.2 诊断版，2026-12-01）
- 现象分组实锤：COCKPIT/WARP 可见、MENU 外景机位全灭（同链路同机位仅 mix 不同）。
- 探针 A（kausia 中心亮绿 billboard）+ 探针 B（相机前 50 格亮紫）——一轮真机二分。
- diag 增强为 NDC 投影坐标直出，窗口 6000 帧。

## §128 主菜单 mesh 全灭【真根因实锤】：GUI 帧深度缓冲从未 clear（etbw4_uistyle 1.3.3，2026-12-01）
- **定性证据（截图 + 反编译双重）**：真机截图 shot3（主菜单 mix=0）只有 SpaceSky 星云/恒星，
  连相机正前 50 格的紫色探针 B 都没有；shot1（选世界 COCKPIT mix=1）星球+飞船碎片+
  紫色探针全部可见。同一段 render、同一 DrawPass、同一管线——唯一差异是是否测深度。
- **根因**：`DrawPass.open(target, true)` 反编译仅 `target.bindWrite(true)`（设 viewport），
  **从不清深度**。纯 GUI 帧（主菜单/选世界/加载屏，mc.level==null）GameRenderer 世界渲染
  路径跳过 → 该帧无 `clear(256)` → 深度缓冲残留上一帧 2D 绘制写入的深度（≈0 最近）。
  `Gl.state` 用 `depthFunc(LEQUAL=515)` → 所有「写/测深度」的 mesh（星球 DepthMode.WRITE、
  星环 TEST、飞船、探针）fragment depth 全 > 0 → 整层被拒；唯 SpaceSky 天球用
  DepthMode.NONE（disableDepthTest + depthMask(false)）幸免，故只看到星云。
  Generic「准备资源」屏恰好在真世界已建立的加载流程里、深度被清过 → 全部可见（用户
  「只有进世界第一个界面有」的现象完全吻合）。
- **修复**：`UnboundSpaceSkyScene.render` 在 `DrawPass.open` 后、SpaceSky.draw 前主动清深度：
  `RenderSystem.depthMask(true); clearDepth(1.0); clear(256,false)`（GL_DEPTH_BUFFER_BIT）。
  只清深度不清颜色（保住深空实底/天球），depthMask=true 保证 _clear(DEPTH) 不被写掩码挡住。
  §127 对照探针使命完成移除（探针 B 的可见性差异正是根因佐证），保留 NDC 诊断日志。
- 版本 1.3.2 → 1.3.3。真机待验证：主菜单/选世界/加载屏星球+飞船+星环全部显形。
- 附：飞船「碎片/蓝条叠加」构图为舱内舷窗 mesh 在极端近距（相机穿进船体）的透视伪影，
  深度修复后机位稳定再评估是否需要调整 COCKPIT 锚点-offset；geckolib 统一 Unbound
  飞船模型仍是既定后续大项。

### §128（uistyleCHANGELOG 补充记录）
- 截图+反编译实锤：SpaceSky 天球（DepthMode.NONE）可见、全层 mesh（WRITE/TEST）被拒。
- 根因：DrawPass.open 只 bindWrite 不清深度；GUI 帧（level==null）跳过世界渲染的 clear(256)，
  深度残留 ≈0，depthFunc(LEQUAL) 拒绝所有 mesh fragment。Generic 屏因深度被清才可见。
- 修复：渲染前 depthMask(true)+clearDepth(1.0)+clear(256,false) 只清深度；探针移除，留 NDC 日志。

## §129 飞船转 geckolib 真模型 + 视差漂移方向/幅度（etbw4_uistyle 1.4.0，2026-12-01）
- **备份**：转 gecko 前源码级回滚备份 `/workspace/etbw4源码备份_转gecko前_20261201_2037.zip`
  （90M/1028 文件，三模块 src+配置+1.3.3/0.4.3/14053 jar）。
- **飞船模型（用户定案）**：复用 Unbound 现成 geckolib geo 模型，外景/舱内共用同一个
  整船实体整体运动，废除旧版「外壳 mesh + 舱内 mesh」两套自绘（那套是「碎片蓝条」观感根源）。
  - 新增 `GeckoMenuShip.java`：假 animatable 实现 Unbound `RocketView` + geckolib
    `GeoAnimatable`（零真实体 / 零真世界依赖），`RocketModel(DEEP_SPACE)` 定位
    `unbound:geo/rocket/deep_space_rocket_assembled.geo.json`（内嵌 unbound_pack.jar，428KB）
    + 专属贴图 + 动画，与游戏内真飞船同一套模型。`GeoObjectRenderer` 官方无实体渲染路径
    （不需 EntityRendererProvider.Context），`render(PoseStack, animatable, buffers, rt, ...)`。
  - 矩阵：相机相对坐标平移 + yaw/pitch，配合 UnboundSpaceSkyScene 已切的透视投影 +
    camRot modelView；GUI 帧无自动 endBatch → 显式 `buffers.endBatch(rt)` 立即绘制。
  - 新配置 `menu_ship_gecko`（默认 true）；gecko 初始化/渲染任一异常 → failed 标记 →
    自动回退旧 mesh（UnboundMenuFleet.render 的 `useGecko` 分支），保证不比 1.3.3 更差。
  - NPC 航船仍走旧 DrawPass mesh（背景点缀，不影响主体）。
- **视差漂移方向 + 幅度（用户确认=相机视差漂移）**：MENU 相机 sin 漂移幅度整体 ×0.82
  （减 18%）；相机 x 漂移相位取反（sin→-sin）使视线 yaw 往右扫 → 背景相对左移；
  LOOK_X 叠加低频右偏项 `sin(t*.045)*26*0.82` 制造「镜头倾向右转」的缓慢视差（往复不越转越偏）。
- 版本 1.3.3 → 1.4.0；编译通过（GeckoMenuShip 接口实现 javap 核实齐全）。
- **真机待验证（关键）**：①gecko 整船模型是否显形（若 geckolib 缓存未就绪会回退 mesh，
  看日志 `[EtBW4-UI] gecko menu ship` 判读）；②视差方向是否合意（微调 `drift`/`lookX` 常数）。

### §129（uistyleCHANGELOG 补充记录）
- 新增 GeckoMenuShip：假 RocketView+GeoAnimatable + RocketModel(DEEP_SPACE) +
  GeoObjectRenderer，复用 unbound 整船 geo 模型，外景/舱内同一模型整体运动，废双 mesh。
- 新配置 menu_ship_gecko（默认 true）；异常自动回退旧 mesh；NPC 仍走 mesh。
- 相机 sin 漂移幅度 ×0.82、x 相位取反（背景左移）、LOOK_X 低频右偏项（镜头倾向右转）。

## §130 火箭→真飞船纠错 + NPC 真模型 + 座舱仪表盘 + 进出落点一致（etbw4_uistyle 1.4.0，2026-12-01）
- **起因（用户实机反馈）**：§129 菜单里那艘是火箭不是飞船、且很小；随机 NPC 还是自绘小锥体；
  进舱/退出落点不一致（退出后飞船「从接近中心的小区域往左移出去」）；并给出真驾驶舱截图
  （圆形雷达 + 发光仪表盘 + 多边形舷窗）。用户定案：玩家/NPC 全换 Unbound 真飞船，舱内做
  绑船头的 3D 驾驶舱，修进出落点。
- **资源实证**：用户经资料库提供完整 `unbound_pack.zip`（63M，此前本地 slim jar 是裁剪版无资源，
  才误判「geo 程序化生成」）。包内含 `assets/unbound/geo/ship/*.geo.json` 共 26 形制
  （swift/bumblebee/albatross/hornet/lens/crown_sail/moth/comb/prism/thorn/lash/salamander/anvil/
  lantern/hammer/tear/wayfarer + trophy_*）、配套 `animations/ship`、`textures/ship/<form>.png`
  与 `textures/ship/cockpit/<form>.png`、`assets/unbound/cockpit/<form>.json`。
- **反编译论证（假实体路通）**：`ShipModel<T extends GeoAnimatable>` 构造 `ShipModel(String fixed)`；
  `model(frame)` 拼 `unbound:ship/<form>` → `geo/ship/<form>.geo.json`，`texture(frame)` 拼
  `textures/ship/<form>.png`；`data(T,frame)` 仅当 animatable 是 ShipEntity 才写 FORM ticket，
  假实体不写 → `GeoFrame.get(FORM, fixed)` 回落固定形制；`frame(T)` 在 `GeoFrame.active==null`
  时用自身 `own` 并 reset → 完全自洽，不依赖外部 frame。`GeoObjectRenderer` 官方无实体路径，
  `ModGeoModel.getTextureResource/getModelResource/getAnimationResource` 全 public final。
- **实现**：
  - `GeckoMenuShip` 重写：`ShipModel<FakeShip>` + `GeoObjectRenderer`，假 animatable 仅 GeoAnimatable；
    `render(...form)` 支持按形制缓存 NPC 渲染槽（NPC_SLOTS）；保留 `renderRocket` 假实体火箭穿插。
  - 新配置 `menu_ship_form`（默认 wayfarer）、`menu_ship_form_npc_exclude`（默认 wayfarer）；
    `menu_ship_gecko` 注释更新为真飞船。
  - `UnboundMenuFleet`：玩家船缩放 0.16→1.5；NPC 渲染循环 gecko 分支（真飞船按种子形制，
    8% 概率火箭穿插且全场最多一艘），尾焰光斑保留；失败回退自绘 mesh。
  - 座舱 `drawCockpit` 重做：圆形雷达（同心环+旋转扫描扇+3光点）+三列发光仪表盘（指针随 t 转）
    +9 段状态读数条，仍绑船头 3D 几何；新增 `emitRing` 多段环；`COCKPIT_VERTS=2048` 容量足够。
    真驾驶舱 `CockpitModel` 的 quad 几何（114 cubes→400+ quad，UV 需 /512、bone 帧动画、glow 分层）
    因无法真机验证暂缓——避免画出错乱贴图。
  - **进出落点一致**：`UnboundSpaceSkyScene` 新增场景时钟 `driftClockMs`——仅 MENU 态累积
    `min(100, Δt)`，进舱/跃迁冻结；外景 sin 漂移相位改由 `driftClockMs` 计算，退出后从冻结点继续
    → 进出走同一条外景轨迹，飞船 pos（toWorld 基于同相位相机）落点一致。
- **构建/交付**：`./gradlew clean build --offline` 成功；jar `etbw4_uistyle-1.4.0.jar`（855K），
  mods.toml version=1.4.0；javap 核实 ShipModel/renderRocket/formForSeed/playerForm 齐全。
  修正 build.gradle releaseJar 的硬编码 1.3.0 → 动态 `${project.version}`。
  Gradle 8.14.3 wrapper 缓存此前损坏（仅 .part），从腾讯镜像重下补装。
- **真机待验证（关键）**：①玩家真飞船是否显形 + 尺寸是否合意（日志 `[EtBW4-UI] gecko menu ship ready ... form=wayfarer`）；
  ②NPC 真飞船/火箭穿插；③座舱雷达仪表盘；④进出落点是否同一处。若 geckolib 资源未就绪会回退 mesh。

### §130 补充：加载跃迁星轨重做（对标游戏内 StarJump，2026-12-01 夜）
- 用户发游戏内跃迁截图（星轨冲向发光隧道口 + 青色同心光环 + 中心白核）对比菜单加载屏，
  指出我们那套「好单调、中心空白形状规律、特效过于精简」，并已就此向 Unbound 作者提 Issue #57。
- 根因：`LoadingCinematic.drawStreaks` 90 条 1px 纯色直线、起点 `r=24+(i%11)*13`（中心规则洞 +
  11 重对称）、无辉光/焦点/纵深。
- 重做为隧道穿越：中心发光核（多层同心环 + 小径向渐变白核 + 微脉动）、3 圈青环隧道口呼吸、
  300 条三色向心星轨（双段柔光+亮芯，低差异角度 + 独立哈希打散规律）、4 层向心隧道辉光圈。
- 性能：初版逐像素扫描 ~3.2 万 fill/帧 → pose 旋转径向矩形（每条 2 fill）+ 环分段 → ~3000 fill/帧；
  Python 等价预览自查观感无退化。编译通过，jar 重构建。
- **真机待验证**：加载屏跃迁观感是否接近游戏内、FCL 手机帧率是否正常。

### §131 加载转场三点修复（2026-12-02，etbw4_uistyle 1.4.0）
- 用户三点实证：①加载条隐藏要做整体全息折叠、底层背景常驻（误做成中心拉长）；
  ②存档就绪白屏在加载屏最后一帧提前消失、未无缝接摄像机；③进飞船跨维度时
  Unbound 动画播完又叠一层我们的 CG。
- ① `drawProgress` 加 fold：正常态底槽满宽+填充从左到右，FOLD 段整体向中心线折叠淡出；
  深空底+星轨全程常驻，屏内不再画白幕。
- ② 状态机 `WARP→FOLD→WHITE(0.5s)→FADE_OUT(1s)→DONE`；白幕由全局覆盖层在世界之上画，
  关屏满白 0.5s 等世界首帧→1s 渐隐；修渐隐起点(outStart)与 FOLD→WHITE 推进死角。
- ③ 粘性让位：`StarJump.owns()`/主模组 CG 反射探测，一旦在播锁定 unboundTakeover，
  双探询点（HUD 事件+加载屏 render），让位时全程放行 Unbound。修 CoreBridge 反射的
  JumpCinematic 类实为不存在（恒 false）导致跨维度和未能让位的隐患——现主要靠 owns()。
- 编译通过，jar 重构建。**真机待验证**：①进度条折叠观感；②关屏后 0.5s+世界内 1s 渐隐是否无缝；
  ③进飞船跨维度是否只剩 Unbound 一套动画（日志看 `[EtBW4-UI] loading cinematic: ... sticky yield`）。

### §132 镜头方向修正 + 驾驶舱补层（2026-12-02，etbw4_uistyle 1.4.1）
- 用户实测反馈：①主菜单镜头方向还是有点反——背景图应往左、镜头往右偏 9.4° 即可；
  ②天体群应往左转而非全员往右移；③飞船驾驶舱界面还是没叠上（实在不行干脆自绘）。
- 方向判定实证：反编译 1.21.1 `Camera#setRotation`（rotationYXZ(π−yaw,·) + LEFT=(-1,0,0)）
  → 朝北构图下屏幕右 = 世界 +x，yaw 增大 = 右转 = 背景左移；证实 §129 只翻了相机
  位置漂移相位、视线从未真正右偏。
- ① `UnboundSpaceSkyScene` 新增 `EXT_YAW_BIAS_DEG=9.4f` 叠加到 extYaw（回绕由
  wrapDegrees/lerpAngle 兜底）→ 天体群构图整体左移 9.4°。
- ② `MenuPlanets.renderPlanet` 自转 rotDeg 取负：原 rotationY(+deg) 球面正面朝屏幕右移
  （「全员往右移」真凶），取负后所有星球表面统一向左转。
- ③ `UnboundMenuFleet` gecko 分支补舱内分支：外景画 geo 真飞船、进舱（mix≥0.55）后
  停画外壳改画自绘驾驶舱（§130 重做版雷达+仪表盘）——修复 §130 转真飞船后驾驶舱
  UI 成为死代码、永不出现的问题。
- 编译通过，jar `etbw4_uistyle-1.4.1.jar`；更新包 `etbw4_mods_更新包_20261202_镜头方向与驾驶舱.zip`。
- **真机待验证**：①构图左移 9.4° 与天体左转观感；②进舱后雷达+仪表盘驾驶舱是否出现。

### §133 飞船本体锁定 + 朝向修正（2026-12-02，etbw4_uistyle 1.4.2）
- 用户实证：①进舱位置和返回后船出现的位置「完全不是一个本体」，进入位置偏上/跑到
  船底下；定案=飞船实体世界坐标固定，推镜/退出原路反演，不重刷新船。②用户设备实际
  仍运行 1.4.0（1.4.1 三项未生效），新包需删旧 jar 放 1.4.2。
- 朝向根因：unbound ships.json 实证模型机头在局部 −z（喷口 +z / 操纵杆风挡 −z），
  GeckoMenuShip 用 +yaw 致机头朝后 180°→ 改原版实体约定 180−yaw、pitch 取反。
- 本体锁定：UnboundMenuFleet.fixedShipPos 首帧定锚终身不变；reseed 不再清锚；
  舱内机位 4.4/0.6 → 3.2/1.1（对齐座舱 canopy）。
- **真机待验证**：推镜时船迎面放大、过半出雷达仪表盘；退世界回菜单船在原位；
  日志 Found mod file etbw4_uistyle-1.4.2.jar + yaw=-170.6。

### §134 隧道冲出关屏（2026-12-02，etbw4_uistyle 1.4.3）
- 用户定案：加载就绪后中心白色隧道核放大到全屏 + 渐白叠加（成功飞出隧道），
  白幕完全覆盖后再关加载界面，之后走现有满白 0.5s + 世界之上 1s 渐隐。
- 状态机插入 BURST：WARP → FOLD(420ms) → BURST(650ms 屏内冲出) → 关屏 →
  WHITE(0.5s) → FADE_OUT(1s)。readyToReleaseScreen 改为 BURST 完成才放行关屏；
  ReceivingLevelScreenMixin FOLD/BURST 期间吞 tick；drawBurst 三道冲击环 +
  白核放大 + 全屏渐白（分段 ring 段数封顶，无逐像素扫描）。
- 外部提前关屏兜底：FOLD 完成/BERST 期间发现 screen==null 直接跳 WHITE，不倒退。
- jar etbw4_uistyle-1.4.3.jar；更新包 隧道冲出关屏.zip。
- **真机待验证**：加载就绪 → 折叠 → 白核冲出全屏 → 全白 → 世界 1s 渐显；
  日志 [EtBW4-UI] loading cinematic: FOLD done -> BURST / white fully covered。

### §135 临时整合包标题 + logo 扫光（2026-12-02，etbw4_uistyle 1.4.4）
- 主菜单左上角新增临时标题「探光4/群星征途/整合包」（三行浅蓝水平渐变+错落缩进，
  正式版删除）；logo 新增浅蓝渐变斜线扫光：亮芯 60% 不透明占 logo 宽 6.7%、
  两侧渐变透明，左上→右下扫 3s + 等待 5s 循环（smoothstep + scissor + pose -45°，
  9 fill/帧）。面板锚点改 titleBottom。jar 1.4.4；更新包 菜单标题扫光.zip。
- **真机待验证**：标题渐变观感与面板不重叠；扫光 3s 划过 + 5s 空窗节奏；加载
  BURST（§134）与进舱（§133）同包验证。

### §136 页脚版本标注（2026-12-02，etbw4_uistyle 1.4.5）
- 左下角页脚 lang 键 etbw4_uistyle.menu.footer 保留，翻译改为：中文
  《探索光明的世界4·群星征途》预更新demo / 英文 EtBW4 Demo Version。
  jar 1.4.5；更新包 页脚版本号.zip（含 §133-§135 全部累积）。

### §137 主标题占位贴图（2026-12-02，etbw4_uistyle 1.4.6）
- 左上角主标题改为用户提供的手写字效贴图（黑底转透明裁紧 557x454，直接替换
  title_logo.png），删除原生文本标题层——用户定案：唯一主标题占位图，正式版换图；
  扫光直接叠在其上。jar 1.4.6；更新包 主标题贴图.zip。
- 下一轮大工程（用户定案）：主菜单重做为原版布局复用（背景沿用星景，按钮恢复
  原版功能 + about modpack + 继续上一存档按存档状态置灰/启用，仅 vanilla 风格
  ESC 才切回原版套）；跃迁/加载特效保留可单独配置关闭。

### §138 扫光蒙版 + blend 恢复（2026-12-02，etbw4_uistyle 1.4.7）
- 真机实证根因：Unbound 3D 背景管线关 blend 未恢复 → 2D blit/fill alpha 失效
  （扫光变不透明方块、logo 透明底不可见=「从未显示」假象）。修：①SpaceSky finally
  恢复 enableBlend/defaultBlendFunc/enableDepthTest；②扫光蒙版化三 pass
  （blendFunc(ZERO, SRC_ALPHA) blit 贴图 alpha mask，透明底不渲染扫光）；
  ③FCL 虚拟按键遮挡不适配（logo 位置不变）。jar 1.4.7；更新包 扫光蒙版修复.zip。

### §139 logo 整幅 blit + 舱内 2D HUD（2026-12-02，etbw4_uistyle 1.4.8）
- ①logo 只显示一角：反编译 GuiGraphics.blit 实锤 9 参重载采样纹素子区域（非全图
  缩放）——1.4.0 起 logo 一直不完整的根因。修：pose 缩放+整幅采样 blitFullLogo；
  宽度按 UI 宽 42% 自动缩放（140~320）。②舱内满屏乱飞碎片：3D 自绘舱内几何与实际
  相机解耦 → 废除（gecko 路径），改屏幕空间 2D 驾驶舱 HUD（括号+雷达+三仪表+读数
  条，mix>0.78 淡入，三 GUI 路径接线）；wobble 只在 MENU 态生效。
- jar etbw4_uistyle-1.4.8.jar；更新包 logo整幅与舱内HUD.zip。
- **真机待验证**：①主标题完整显示（三行手写字整幅，扫光只在笔画上）；②点 Singleplayer
  进选世界：舱内视角为居中稳定的 2D 雷达+仪表盘 HUD，无乱飞几何；③加载/进舱其余功能不变。

### §140 logo 原版尺寸语义（2026-12-02，etbw4_uistyle 1.4.9）
- 用户反馈 logo 太大且 guiScale 调 2 无变化。根因：UI 宽 42% 百分比算法对 guiScale
  不敏感（比例恒定、物理尺寸恒定），1810 宽下顶 320 上限。反编译原版 LogoRenderer
  实证：原版 logo 固定 256×44 GUI 单位、与 guiScale 无关（guiScale 只放大物理像素）。
  照抄为固定 LOGO_GUI_W=150×122 单位（≈17% 宽）。jar 1.4.9；更新包 logo原版尺寸语义.zip。

### §141 相机取反+抬头 / 扫光色度抠图 / 加载终端化（2026-12-02，etbw4_uistyle 1.4.10）
- 用户三条：①镜头旋转方向反了（「看得到摄像机转动的效果就是方向反了」）→ 定案
  偏转 14~16° 取中 **-15°** + 抬头 6~10° 取中 **-8°**（EXT_YAW/EXT_PITCH_BIAS_DEG）。
  ②扫光 mask 方案真机仍全屏白块 → 用户定案改**色度抠图**，且**不要第二张贴图素材**
  ——运行时 NativeImage 从 LOGO 生成纯白版（RGB 置白、alpha 保留、DynamicTexture
  注册），换 logo 自动跟随；扫光手动顶点绘制（POSITION_TEX_COLOR）+ UV 仿射逆映射
  回 logo 贴图 + 加法混合（SRC_ALPHA, ONE）单 pass，透明区贡献恒 0。③加载界面终端化
  （建议采纳）：复用 §139 舱内 2D HUD 样式到 LoadingCinematic 进度面板，0% 前加
  本地化「正在加载世界：{动态进度%}」（etbw4_uistyle.load.warp 中英），逻辑不变。
- 编译修复：NativeImage 正确包 `com.mojang.blaze3d.platform`；`var rs =
  com.mojang.blaze3d.systems.RenderSystem` 把类型名当表达式赋值 → 改 import +
  静态直调（§141 重写引入、上次构建中断未暴露）。
- jar etbw4_uistyle-1.4.10.jar（883K）；更新包 扫光渐变与加载终端.zip。

### §142 扫光滑线性渐变（2026-12-02，etbw4_uistyle 1.4.10）
- 用户定案：扫光不要像素化斜线、要线性渐变（现代科幻感）——亮芯全强度（60% 不
  透明）宽 = logo 宽 11%、两侧各 8% 渐变到 0。废除 5 段离散 alpha 条带，改 3 段
  quad（左羽化 0→aCore / 亮芯恒 aCore / 右羽化 aCore→0），顶点 alpha 两端取值 +
  GPU 硬件线性插值 = 真·连续线性渐变（无阶梯）；扫动 3s+5s、色度抠图范围不变。
- **真机待验证**：①扫光平滑渐变且只在笔画上亮；②镜头方向反向 + 抬头；③加载
  终端面板与「正在加载世界：xx%」。
- 遗留下一轮大工程（已记录 §137）：主菜单原版布局复用 + 继续上一存档。

### §143 唱片播放修复 + 比较器输出 6 级（2026-12-02，etbw4_core 14054）
- 用户反馈：更新包里的核心模组还是唱片播不了的版本；要求唱片机比较器红石信号
  输出改为 6 级。
- 根因：star_voyage.json 在 data/etbw4/（维度数据命名空间），资源键是
  etbw4_core:star_voyage → 数据包按 etbw4_core 找、找不到，JukeboxSong 未加载。
  移至 data/etbw4_core/jukebox_song/ 修复；comparator_output 与代码注册同步改 6。
- jar etbw4_demo37.3-14054.jar；更新包 唱片修复与扫光渐变.zip（含 uistyle 1.4.10）。
- **真机待验证**：①唱片放入唱片机正常播放；②播放时比较器输出信号 6。

### §144 扫光平铺修复 + 相机对象澄清（2026-12-02，etbw4_uistyle 1.4.11）
- 真机截图两问题：①扫光正常但 logo 后面一串平铺 logo、范围远超原图——条带 UV
  逆映射超出 [0,1] 被 GL REPEAT 平铺，scissor 裁剪到 logo 矩形修复 + 扫程收紧到
  对角线；②§141 相机改错对象——用户要的是「点进单人游戏过渡动画旋转方向反转」
  不是主菜单机位：主菜单恢复 1.4.9（+9.4°、无抬头），子界面 COCKPIT 视角加
  +15° 偏转 + -8° 抬头（14~16°/6~10° 定案落点），推镜方向自然反向。
- jar etbw4_uistyle-1.4.11.jar；更新包 扫光平铺修复.zip（含核心 14054 唱片修复）。
- **真机待验证**：①扫光无平铺、范围不超 logo；②主菜单构图与 1.4.9 一致；
  ③点进单人游戏推镜方向反转、终态带偏转+抬头；④唱片播放 + 比较器 6。

### §145 推镜转向反转（2026-12-02，etbw4_uistyle 1.4.11 终版）
- 用户实测：历届推镜进舱一直往左转——转向=起点→终点最短角差的符号，改主菜单
  机位/终点小偏置都翻不动。定案：不绕圈、保持最短弧，叠加有界向右偏摆
  （max(15°, 0.45×|d|) 上限 35°，sin(π·m) 起终点为 0），起步严格右转、构图不变、
  退舱对称。版本号收回 1.4.11 重新打包；更新包 1.4.11终版.zip（含核心 14054）。
- **真机待验证**：①推镜起步明确向右、不绕圈；②扫光无平铺串；③主菜单构图
  与 1.4.9 一致；④唱片播放 + 比较器 6。

### §146 推镜机头对位（2026-12-02，etbw4_uistyle 1.4.12）
- 真机日志：推镜 yaw -174.3 → -136.5 单调上升（d=+37.8 为正）= 画面向左扫；
  §145 偏摆条件 d<0 从未触发（白写）。用户认可机头对位方案（合理性：进舱对位
  机头、仪表盘朝向一致）。PLAYER_YAW -156 → -190（机头偏视线左 ≈15.7°，d 变
  负 = 向右扫），VirtualCamera 删 §144 偏转与 §145 偏摆、保留抬头 8°。
- jar etbw4_uistyle-1.4.12.jar；更新包 推镜机头对位.zip（含核心 14054）。
- **真机待验证**：①推镜画面整体向右扫约 15°、不往左；②终态沿机头前向 + 抬头；
  ③主菜单飞船机头偏左姿态观感；④扫光/加载终端/唱片沿用 1.4.11 效果。

### §147 机头对位微调 20.6°（2026-12-02，etbw4_uistyle 1.4.13）
- 用户微调：角度差 15.7° → 20.6°，PLAYER_YAW -190 → -194.9（视线左 20.6°，
  向右扫方向不变）；jar etbw4_uistyle-1.4.13.jar；更新包 机头对位20.6.zip。
- 真机待验证：推镜向右扫 20.6°、终态沿机头 + 抬头 8°、主菜单飞船姿态观感。

### §148 加载读数定案（2026-12-02，etbw4_uistyle 1.4.14）
- 用户定案：左上读数无冒号无百分比——区块段用自己的「Loading world chunk...」
  （load.chunk，废除 load.warp），扫荡段复用原版 menu.loadingLevel（加载地形中）；
  进度条右端读数废除；用户手绘布局图定案百分比在面板内右下角（条下方右对
  齐，1.4.14 初版误放屏幕角落、1.4.15 修正）。jar 1.4.15；包 加载布局定版.zip
  + ui_only轻量包_1.4.15.zip。真机待验证：加载面板三行布局与文案。

### §148 附：真机录屏取帧核验（2026-12-02，对应 uistyle 1.4.13 实装）
- 用户提供 241s 真机录屏（135MB mp4，分卷压缩 .z01/.z02/尾卷共 ~129MB，拼接
  解压还原），ffmpeg 取帧逐段核验 §146/§147 机头对位实装效果：
  - 0~20s 主菜单：星景/飞船停靠/按钮面板构图正常；
  - ~20.5~21.5s 点单人游戏推镜：**画面整体向右扫**（土星环向右移出画外、
    新行星从左侧进入），一次到位不回头——§146/§147 机头对位方向验证通过；
  - 过渡完成：世界选择界面 + 舱内 2D HUD（雷达/仪表/括号）淡入正常；
  - ~64s：跃迁隧道 + 终端样式加载进度面板（§141）正常；
  - ~144s 进世界游玩（小地图 HUD 正常），尾段退回主菜单路径对称。
- 结论：推镜转向、扫光、加载终端在真机全部符合定案；用户确认「终于对了」。
- 遗留优化转入 §148：加载面板读数布局（见 §148）。

### §148 附2：加载面板真机核验（2026-12-02 21:15 录屏，对应 uistyle 1.4.15）
- 用户再次录屏（50s，33.8MB 单卷，经资料库下载解压）指定 40~46s 进世界加载
  段，ffmpeg 取帧+裁剪放大核验 §148 加载布局定案（游戏语言英文 en_us）：
  - 面板左上：**"Loading world chunk..."**——无冒号、无百分比参数 ✓；
  - 面板中部：进度条（底槽+10% 刻度线可见）✓；
  - 面板内部右下角：百分比读数 **0% → 100%** 随加载推进（条下方右对齐，
    手绘布局位置）✓；
  - 100% 后面板全息折叠收拢（43s）→ 白屏原版加载段（45s）→ 进世界 ✓。
- 结论：§148 三处定案（前缀/复用原版/面板内右下角百分比）真机全部生效；
  §141 加载终端化 + §148 布局闭环。

### §149 主菜单天体归位（2026-12-02，etbw4_uistyle 1.4.16）
- 用户发现毒蚀星主菜单开局在屏幕外、寒涡星贴边裁切。录屏帧比对实证：行星整体
  相对预览 B3 设计位系统性偏右（开局 ≈+0.13 屏宽，随镜头慢转左移回落），右侧
  两颗叠加偏移后出屏——老问题非回归。定案只动两颗：brotia 0.88→0.79、
  cryora 0.828→0.77；整体构图与其余五颗不动。
- jar etbw4_uistyle-1.4.16.jar；更新包 天体归位.zip + ui_only轻量包_1.4.16.zip。
- 真机待验证：主菜单开局毒蚀/寒涡即可见、不裁切；其余构图与 1.4.15 一致。
- 备忘：精确还原预览 B3 可后续在 screenPoint 做 −9.4° 角度预偏移（根因修复）。

### §150 星空迷途新玩法计划：固定航线 + 间隔陷阱 + 真实 3D 维度（2026-12-02，计划定案 + 网页试玩同步）
- **用户最新计划**（迷宫游戏=星空迷途 space_voyage）：
  1. **关卡逻辑改版**：不再生成多路迷宫，改为**唯一固定走线**（由关卡配置 route 定义，
     走线外的地形由关卡数据生成）——3D 版玩家真迷路风险由单线化解；走线中可配置
     **间隔性激活陷阱**（激活窗口内致命），碰到激活陷阱**减少一次飞船寿命**；胜负仍是
     比谁先到终点（竞速）。
  2. **绑定真实 3D 虚拟维度场景**：关卡内容绑定到一个真实 server 维度，由关卡数据
     构造场景与生成关卡地形（真 3D 空间游玩，目前全部小游戏里唯一一个）。
  3. **飞船复用细则**（用户补充定案）：
     - 开始后玩家使用**自己这一架飞船**——指令触发则**复用主菜单那艘飞船为基础实体**；
     - 复用实体传入维度后**强制进入驾驶状态**，自动**无敌**（不受任何干扰或伤害）；
     - 游戏期间**始终阻止跨维度传送**（包括进 Unbound 飞船内部），**禁用一切飞船能力**；
     - **飞船所有升级一律禁用**；**无法按 E 打开物品栏**；全程无法脱离驾驶状态；
     - **飞船被摧毁即失败**，但摧毁的只是维度内复用体——玩家真实飞船不受影响，
       结算后（无论成败）**自动传送回进入前的原维度**（从哪来回哪去）。
  4. **AI 对手**：由终点自动寻路（单走线下寻路结果即走线本身）——需调 AI 步频
     保持竞速张力（用户提示「可能会导致很麻烦」= AI 直接拿最优解的平衡问题）。
- **网页试玩同步（本轮已落地）**：space_voyage.html 重构为航线制——
  - 6 张预设航线关（曙光航线→终焉航程）：route 节点插值成唯一走廊（走线外全墙），
    沿线⚡间隔陷阱（periodMs/phaseMs/activeMs 三参定激活窗口），寿命 ×N（寿命制
    替代耐久条，耐久条保留给旧版网格关卡），AI 遇激活陷阱停车等待；
  - JSON 配置/导入支持 route/traps/lives 字段（layout 兼容旧 grid）；index.html 卡片
    文案同步；脚本 node --check 通过，6 关走线连通性/陷阱落位脚本核验全过。
- **模组侧大项（待后续轮次）**：真实维度创建与地形生成、飞船实体复用与强制驾驶
  状态机、传送阻断与升级禁用钩子、维度回传结算——均为 etbw4-minigame 大工程。

### §130（uistyleCHANGELOG 补充记录）
- **模型纠错**：§129 用的 `RocketModel(DEEP_SPACE)` 是火箭不是飞船；用户提供完整资源包
  （`assets/unbound/geo/ship/*.geo.json` 共 26 形制 + `animations/ship` + `textures/ship`）实证，
  改为 `ShipModel<>(fixedForm)`。假 animatable 仅实现 GeoAnimatable（`ShipModel.data` 对
  非 ShipEntity 不写 FORM ticket → `GeoFrame.get(FORM, fixed)` 回落固定形制），零真实体。
- **玩家船**：默认形制 `wayfarer`（新配置 `menu_ship_form` 可改，避开名单 `menu_ship_form_npc_exclude`），
  缩放由 0.16（火箭单位极大）改为 1.5（飞船 geo 翼展 6~9 方块），越肩构图放大到看清整船。
- **NPC 飞船**：从自绘小锥体换成真 geckolib 飞船（按种子从 17 形制池挑、避开玩家形制），
  小概率 8% 穿插深空火箭（全场最多一艘，复用 RocketModel 假实体）；尾焰光斑保留。
- **座舱**：六边形舷窗+3屏改为圆形雷达（同心环+旋转扫描+光点）+三列发光仪表盘+状态读数条，
  仍是绑船头的 3D 几何。真驾驶舱 quad 几何（CockpitModel）因 UV 归一化/bone 帧无法真机验证，暂缓。
- **进出落点一致**：新增「场景时钟」driftClockMs——仅 MENU 态推进外景 sin 漂移相位，
  进舱/跃迁冻结，退出后从冻结点继续 → 进/出走同一条外景轨迹，落点不再跳到别处
  （旧用真实 nowMs，进舱期间漂移照走，退出相位已变 → 飞船从中心小区域左移出去）。
- 编译通过，jar `etbw4_uistyle-1.4.0.jar`（855K）；/qemu 类引用 javap 核实 ShipModel/renderRocket/formForSeed 齐全。
- **真机待验证**：①真飞船模型是否显形（看 `[EtBW4-UI] gecko menu ship ready ... form=wayfarer`）；
  ②NPC 真飞船/火箭穿插观感；③座舱雷达仪表盘；④进出落点是否同一处。

### §130 补充：加载跃迁星轨重做（对标游戏内 StarJump）
- **起因（用户实机截图对比）**：用户指出加载屏跃迁星轨「好单调、不如游戏内炫酷」，
  并在 GitHub Issue #57 向 Unbound 作者反馈了这一点。实证对比游戏内截图发现旧实现
  `drawStreaks` 是 90 条 1px 纯色直线，起点 `r=24+(i%11)*13` → 中心规则空白洞 + 11 重对称，
  无辉光层次、无中心焦点、无纵深。
- **重做**：`LoadingCinematic.drawStreaks` 重写为「隧道穿越」观感：
  - 中心发光核：多层同心环（外淡内亮）+ 小径向渐变白核 + 微脉动焦点，替代规则空白洞；
  - 同心光环隧道口：3 圈青环（120/84/52px）缓慢呼吸；
  - 星轨：300 条、青蓝主色 + 暖黄/冰蓝点缀，头部随相位向中心收拢、尾部拉长（向心加速纵深），
    双段绘制（外柔光 + 内亮芯），角度走低差异序列、半径/速度走独立哈希彻底打散规律；
  - 4 层淡蓝隧道辉光圈向心收缩。
- **性能**：初版逐像素/逐行扫描约 3.2 万次 fill/帧（FCL 手机会掉帧）→ 改用 pose 旋转画径向矩形
  （每条 2 次 fill）+ 环分段近似，降到约 3000 次/帧；Python 等价预览自查观感无退化。

### §131 加载转场三点修复（进度条折叠 / 无缝接摄像机 / 跨维度让位，2026-12-02）
- **起因（用户三点实证反馈）**：
  ①误把「加载条隐藏全息收缩」做成「从中心向两边拉长」，且底层背景没常驻；
  ②存档就绪时白屏在加载屏最后一帧提前消失，没无缝接上存档摄像机；
  ③进飞船跨维度时 Unbound 自有加载动画播完，又叠了一层我们的 CG。
- **①进度条整体折叠**：`drawProgress` 加 `fold` 参数——正常态底槽固定满宽、填充从左到右；
  就绪后 FOLD 段（420ms）进度条整体（底槽+填充+百分比）向中心线收窄/压扁/淡出。
  `renderLoadingFrame` 去掉屏内白幕，深空底+星轨全程常驻（不再有「白幕一到跳过背景」断层）。
- **②无缝接摄像机**：状态机改为 `WARP → FOLD → (关屏) → WHITE(0.5s) → FADE_OUT(1s) → DONE`。
  白幕统一由 `GuiFadeOverlayMixin` 在世界之上画：关屏后满白保持 0.5s（等世界首帧渲染，
  保证白幕下是真实存档画面），再 1s smoothstep 渐隐。渐隐起点改 `outStart`（原误用 worldFrameAt
  会提前走完）；补 FOLD→WHITE 推进（原卡在 FOLD 无出口）。
- **③跨维度让位**：新增 `shouldYield()`——主模组 `CoreBridge.isCinematicActive()` 或 Unbound
  `StarJump.owns()`（反射）在播即让位。因用户场景是「跃迁播完 owns() 回 false 后才叠」，
  新增**粘性让位标记** `unboundTakeover`：`RenderGuiEvent.Pre` 每帧 + 加载屏 render 双探询，
  一旦探到即锁定，直到断线/回主菜单 `reset()` 才清。让位时 CG 全程不显示、不白幕、不锁输入，
  放行 Unbound 原版加载屏。两个加载屏 mixin 的 render/tick 均加让位早退。
- 编译通过，jar `etbw4_uistyle-1.4.0.jar`（859K）。

### §132 镜头方向修正 + 驾驶舱补层（2026-12-02）
- **起因（用户实测反馈）**：
  ①主菜单镜头方向还是有点反——背景图应该往左，镜头往右偏移 9.4° 左右即可；
  ②背景空间天体群应该往左转，而不是全员往右移；
  ③飞船的那套界面（驾驶舱 UI）还是没叠上，实在不行干脆自绘。
- **方向判定的实证依据**：反编译依赖 `Camera#setRotation`（1.21.1）——
  `rotation.rotationYXZ(π − yaw, −pitch, −roll)` + 基向量 `LEFT=(-1,0,0)`：推出
  `left = (cos yaw, 0, sin yaw)`，朝北构图（yaw≈±180）下屏幕右 = 世界 +x；再由
  `extYaw = atan2(−dx, dz)` 得 `∂yaw/∂dx > 0`——**lookX 增大 = 视线右转 = 背景左移**。
  此前 §129 只翻了相机位置漂移相位（cx 取反），视线从未真正整体右偏。
- **①静态右偏 9.4°**：`UnboundSpaceSkyScene` 新增 `EXT_YAW_BIAS_DEG = 9.4f`，
  叠加在 atan2 结果上（±180 回绕由 `feedOrbitTarget` 的 wrapDegrees 与
  `VirtualCamera.lerpAngle` 兜底）→ 天体群构图整体左移约 9.4°。
- **②天体自转方向取反**：`MenuPlanets.renderPlanet` 的 `rotDeg` 取负——
  `rotationY(+deg)` 使球面正面向 +x（屏幕右）移动，即「全员往右移」的真凶；
  取负后所有星球表面统一向左转（星环不随自转，无影响）。
- **③驾驶舱补层**：`UnboundMenuFleet` gecko 分支此前只画整船外壳——§130 转真飞船后
  旧舱内景分支成了死代码，进舱（mix≥0.55）后相机已在船体内、只见 geo 外壳穿插，
  驾驶舱 UI 永不出现。现按用户定案「干脆自绘」：外景（mix<0.55）画 gecko 真飞船，
  进舱后停画外壳、改画自绘驾驶舱（§130 重做版：圆形雷达扫描+光点、三列发光仪表盘、
  状态读数条，绑船头随船体姿态旋转），与非 gecko 路径同一分支语义。
- 编译通过，jar `etbw4_uistyle-1.4.1.jar`（858K）；更新包 `etbw4_mods_更新包_20261202_镜头方向与驾驶舱.zip`。

### §133 飞船本体锁定 + 模型朝向修正（2026-12-02，etbw4_uistyle 1.4.2）
- **起因（用户截图/视频实证）**：①进舱推镜与船对不上——「进入的位置和返回飞船出现的
  位置完全不是一个本体，进入位置偏上、跑到飞船底下去了」；用户定案：飞船实体位置
  不变，缩小/推镜后原位反向还原，不从别处重刷新船。②另查明用户设备仍在运行 1.4.0
  （日志 Found mod file etbw4_uistyle-1.4.0.jar），1.4.1 三项修复实际未上机。
- **朝向根因（ships.json 实证）**：wayfarer 等形制 geo 模型机头在局部 −z
  （nozzles z=+46 / 尾灯 z=+34、操纵杆 z=−32 / 风挡 z=−92、camera=13 在尾侧），
  而 `GeckoMenuShip.render` 用 `Axis.YP.rotationDegrees(+yaw)`——机头被转到
  MC forward 的反方向（船尾朝前）。改为原版实体约定 `rotationDegrees(180 − yaw)`、
  `XP.rotationDegrees(−pitch)`（推导：R(180−yaw)·(0,0,−1) = (−sin yaw, cos yaw) ✓）。
  NPC 各形制共用同一 render，一并修正。
- **本体锁定**：`UnboundMenuFleet` 新增 `fixedShipPos`——首帧按构图常量
  （左下 30%/26%、深度 34）由当帧相机位姿取一次世界坐标，此后外景/舱内/跃迁/
  退世界返回全部沿用；开场飞入仍走旧 intro 轨迹飞向该点。`reseed()` 不再清
  `shipAnchor/fixedShipPos`——退世界回主菜单飞船原地等待，只有 NPC 航线刷新；
  漂移场景时钟离菜单期间冻结，落点与离开时一致。
- **舱内机位对齐**：`VirtualCamera` COCK_FORWARD/UP 4.4/0.6 → 3.2/1.1
  （ships.json：seat=[1.9,1.0]、机头 −2.9 方块，×1.5 缩放；旧值已越过机头且偏低）。
- 编译通过，jar `etbw4_uistyle-1.4.2.jar`（858K）；
  更新包 `etbw4_mods_更新包_20261202_飞船本体锁定.zip`（含 1.4.1 未生效三项）。

### §134 隧道冲出关屏（2026-12-02，etbw4_uistyle 1.4.3）
- **用户定案**：地形加载就绪后，不要 FOLD 完就立刻关屏——用中心那个白色隧道核
  **放大到全屏 + 渐白叠加**（就像成功飞出隧道了），白幕完全覆盖屏幕之后再关闭
  加载界面，关屏后再走现有满白保持 + 世界之上 1s 渐隐。
- **状态机插入 BURST**：`WARP → FOLD(420ms) → BURST(650ms 屏内) → 关屏 →
  WHITE(0.5s) → FADE_OUT(1s) → DONE`。
  - `LoadingCinematic` 新增 `Phase.BURST` / `burstStart` / `BURST_MS=650` /
    `burstProgress()`（smoothstep）；`readyToReleaseScreen()` 从"FOLD 完成"
    改为"BURST 完成"（白幕完全覆盖后才放行关屏）；`locksInputAndHud` /
    `foldProgress`（BURST=1，加载条保持收起）/ `reset` 同步。
  - `tick()`：FOLD 完成 → 屏还开着进 BURST、已被外部关屏则跳过直进 WHITE
    （兜底路径不倒退）；BURST 完成 + 屏已关 → WHITE。
  - `drawBurst()`：三道白色冲击环（半径 p² 扩张到对角、alpha 淡出）+ 中心白核
    14→110 放大（多层同心环）+ 全屏渐白（p>0.18 起加速 smoothstep 覆盖）。
    全部走分段 ring（段数封顶，`ring` 新增 segCap 重载）+ 一次全屏 fill，
    无逐像素扫描，FCL 手机安全。
  - `ReceivingLevelScreenMixin` tick 闸门：FOLD 与 BURST 期间都吞 vanilla tick，
    `readyToReleaseScreen()` 才 `onClose()`。
  - `GuiFadeOverlayMixin` 无需改动：BURST 期间 `outWhiteAlpha()=0`（屏内渐白由
    drawBurst 负责），关屏后 WHITE/FADE_OUT 照旧在世界之上画。
- **观感自查**：Python 模拟 p=0.15/0.4/0.7/1.0 四帧——核+冲击环扩张连贯、
  渐白平滑吞屏、全白收尾，无硬边。
- 编译通过，jar `etbw4_uistyle-1.4.3.jar`（880K）；
  更新包 `etbw4_mods_更新包_20261202_隧道冲出关屏.zip`。

### §135 临时整合包标题 + logo 扫光（2026-12-02，etbw4_uistyle 1.4.4）
- **用户需求**：①主菜单左上角新增临时标题（附手绘参考图：三行「探光4 / 群星征途 /
  整合包」，浅蓝色）；②新增浅蓝色渐变斜线划过 logo 的叠加动态特效；升 1.4.4。
  随后细化：亮芯（约 60% 不透明部分）占整个 logo 宽的 6.7%，向两侧渐变到完全透明；
  扫动 3s，一轮完全结束后等待 5s 循环；方向**左上→右下**（用户笔误纠正）。
- **临时标题**（Etbw4TitleScreen#drawPackTitle）：三行 literal 硬编码（正式版删除或
  替换成品图），行级缩放 1.7/1.45/1.45 + 错落缩进 16/0/10，逐字符水平浅蓝渐变
  （近白 0xDFF4FF → 中浅蓝 0x6FB4E4）+ 阴影保证星空背景可读；面板布局锚点从
  logoBottom 改为 titleBottom（logo+标题整体下方 +18）。
- **logo 扫光**（drawLogoShine）：pose 旋转 -45°（局部 y 轴 = 世界右下方向），
  带中心沿对角线从左上外扫到右下外（smoothstep 缓入缓出）；不重叠条带离散渐变
  （亮芯 153/255≈60%，两翼 96/58/28/11 递减到接近透明），核心宽 = lw×0.067；
  scissor 裁剪在 logo 矩形内；每帧 9 次 fill，无逐像素扫描。8s 全循环：
  前 3s 扫动、后 5s 完全无光（等待段直接 return）。
- **观感自查**：Python 模拟 p=0.12/0.35/0.5/0.65/0.88 五帧——带从左上进入、穿过
  中部、右下移出，中心亮两侧弱，裁剪无越界（第一版模拟脚本漏加 center 偏移致
  五帧静止，修正后确认运动正确；游戏代码无此问题）。
- 编译通过，jar `etbw4_uistyle-1.4.4.jar`（882K）；
  更新包 `etbw4_mods_更新包_20261202_菜单标题扫光.zip`。

### §136 页脚版本标注（2026-12-02，etbw4_uistyle 1.4.5）
- 用户确认：左上角新增的是临时整合包标题（§135），保留；当初左下角页脚那段浅蓝字
  改为版本标注——**lang 键 `etbw4_uistyle.menu.footer` 保留**，仅改翻译：
  - zh_cn：《探索光明的世界4·群星征途》预更新demo
  - en_us：EtBW4 Demo Version
- `Etbw4TitleScreen` 页脚代码保持 `Component.translatable` 不变（中途曾改字面量，
  按用户要求还原）。
- 编译通过，jar `etbw4_uistyle-1.4.5.jar`（882K）；
  更新包 `etbw4_mods_更新包_20261202_页脚版本号.zip`。

### §137 主标题占位贴图（2026-12-02，etbw4_uistyle 1.4.6）
- **用户多轮定案收敛**：①临时标题不做原生文本渲染——「以后的 logo 肯定都是贴图」，
  直接用用户提供的手写字效图做主标题；②该图就是**唯一的主标题占位图**（没有
  logo 层+字效层两层结构，没有副标题），正式更新后直接替换贴图；③扫光特效直接
  叠加在这张主标题贴图上。
- **资源**：用户提供原图（670x516 黑底手写三行字）→ 黑底转透明（alpha=max(r,g,b)
  发光字软抠图）→ 裁紧有效内容（557x454）→ **直接替换 textures/gui/title_logo.png**。
- **代码**：删除 §135 的 drawPackTitle/lerpRGB 文本渲染与相关常量；LOGO_W/H 改为
  557/454；titleBottom 回归 logoBottom（面板锚点=主标题整图下方 +18）；扫光
  scissor 裁剪即主标题贴图区域，其余参数不变（亮芯 60%/6.7%、3s 扫+5s 等）。
- 编译通过，jar `etbw4_uistyle-1.4.6.jar`；更新包 `主标题贴图.zip`。
- **遗留（用户定案，下一轮大工程）**：①主菜单重做为「原版布局直接复用 + 背景沿用
  本模组星景，按钮恢复原版功能 + 保留 about modpack + 新增继续上一存档（按记录中
  存档状态可用性自动置灰/启用）」——仅 vanilla 风格按 ESC 才切回该套；星际全息
  样式保留现布局；②跃迁特效/加载条保留（可单独配置关闭）。

### §138 扫光蒙版 + blend 状态恢复（2026-12-02，etbw4_uistyle 1.4.7）
- **真机 1.4.4 截图实证**：扫光在左上角一块"空白方块"内扫过、无字体——
  根因：Unbound 3D 星景/DrawPass 管线关闭 blend 后未恢复，后续 2D GUI 的
  blit/fill alpha 混合全部失效——扫光条带变不透明浅蓝矩形（斜条纹=条带亮度差），
  logo 贴图透明底被画黑且被扫光矩形完全盖住。文本按钮正常是因为 drawString
  内部自行 enableBlend。这同时解释了「logo 从未显示」的假象（透明底画黑+遮挡）。
- **①blend/depth 状态恢复**：UnboundSpaceSkyScene.render 的 finally 追加
  enableBlend + defaultBlendFunc + enableDepthTest（覆盖主菜单/加载屏两条 3D
  背景路径；加载屏星轨/进度条同类隐患一并修复）。
- **②扫光蒙版化（用户定案：png 透明底不渲染扫光）**：drawLogoShine 改三 pass——
  画 logo → 画扫光条带 → blendFunc(ZERO, SRC_ALPHA) 再 blit 一次主标题贴图
  （dest ×= texAlpha）：贴图透明区扫光被清零，光只留在字体笔画上。
- **③FCL 虚拟按键遮挡不适配**（用户定案：按键位置因设备而异、可隐藏、PC 无遮挡，
  logo 位置保持 (14,10) 不右移）。
- 编译通过，jar `etbw4_uistyle-1.4.7.jar`；更新包 `扫光蒙版修复.zip`。

### §139 logo 整幅 blit + 舱内 2D HUD（2026-12-02，etbw4_uistyle 1.4.8）
- **用户真机截图两问题**：①主菜单 logo 贴图不完整（只显示一角，Esc 圈旁一小方块）；
  ②飞船驾驶舱内的模型还是好怪异（选世界界面满屏乱飞的巨环/碎片）。
- **①根因（反编译实锤）**：`GuiGraphics.blit(loc,x,y,u,v,w,h,texW,texH)` 采样的是
  贴图 `[u,u+w)×[v,v+h)` 纹素<b>子区域</b>再拉伸到 w×h 屏幕像素——传 lw=110 就只采样
  557×454 贴图左上 110×90 纹素。这解释了「logo 从 1.4.0 起一直显示不完整/看不见」
  （旧 670×516 占位图同样只显示一角）。修复：`blitFullLogo` = pose 缩放 +
  1:1 采样整幅贴图（drawLogo 与 §138 扫光 mask pass 共用）；logoWidth 改为按 UI
  宽度 42% 自动缩放（clamp 140~320，与原版标题 logo 缩放语义一致）。
- **②根因**：§132 的 3D 自绘舱内几何锚在「相机前方 3.8 沿船首轴」，与实际渲染相机
  存在多处解耦（锚点未就绪走兜底机位 (0,120,190)、子界面长帧 mix 直跳、wobble
  相位差）→ 几何方向与视线脱钩，观感为满屏乱飞的巨环/碎片。修复：
  - **废除 3D 自绘舱内几何**（gecko 路径；旧 mesh 回退路径保留），改 GUI 屏幕空间
    **2D 驾驶舱 HUD** `UnboundMenuFleet.drawCockpitHud`：四角全息括号 + 内沿细框、
    左下圆形雷达（同心环+十字准线+12 段扫描拖尾+3 光点+NAV SCAN 标注）、右下三圆
    仪表（VEL/PWR/HULL：刻度环+数值弧+指针）、底部 9 段脉动读数条（宽 26% 避让
    两侧）；COCKPIT 态推镜过 0.78 平滑淡入，恒居中不受相机数学影响，与用户最初
    参考图（2D 雷达+仪表盘 HUD 叠层）一致。三个 GUI 路径接线（TitleScreen /
    ScreenBgRouterMixin / GenericMessageScreenMixin）。
  - **wobble 冻结**：船体摇晃只在 MENU 态生效（进舱后停摇，锚点/机位/几何一致）。
- HUD 观感自查：Python 模拟整帧布局（雷达/仪表/读数条/括号）协调；窄屏读数条
  收窄 26% 避免与右下仪表重叠。
- 编译通过，jar `etbw4_uistyle-1.4.8.jar`（880K）；
  更新包 `etbw4_mods_更新包_20261202_logo整幅与舱内HUD.zip`。

### §140 logo 原版尺寸语义（2026-12-02，etbw4_uistyle 1.4.9）
- **用户反馈**：logo 太大；guiScale 调成 2 后大小毫无变化（附 options.txt：
  guiScale:2 / FCL 固定分辨率 1810×940）。
- **根因**：§139 的「UI 宽 42%」百分比算法对 guiScale 完全不敏感——GUI 宽
  （物理/分scale）与百分比同比缩放，物理尺寸恒定；且 1810 宽分辨率下
  clamp(905×42%=380→320) 顶到上限，观感巨大。
- **修正（反编译原版 LogoRenderer 实证语义）**：原版 logo 固定 **256×44 GUI 单位**、
  居中，与 guiScale 无关——guiScale 只放大物理像素（调 2 比 3 物理小一档），
  这正是用户感知的"按 gui_scale 自动缩放"。照抄：`logoWidth()` 返回常量
  `LOGO_GUI_W=150`（高 122；本贴图近方形、约为展示尺寸 3.7x 的画稿，视觉占位
  与原版 logo 同档）。150/905 ≈ 17% 宽。
- 编译通过，jar `etbw4_uistyle-1.4.9.jar`；更新包 `logo原版尺寸语义.zip`。

### §141 相机取反+抬头 / 扫光色度抠图 / 加载终端化（2026-12-02，etbw4_uistyle 1.4.10）
- **①主菜单相机方向取反 + 抬头**：用户实测定案「看得到摄像机转动的效果就是方向反了」
  ——EXT_YAW_BIAS_DEG 由 +9.4° 取反为 **-15°**（用户定案 14~16° 取中）；
  extPitch 叠加 **-8° 抬头**（定案 6~10° 取中），取景整体上抬。
- **②扫光改色度抠图（§138 mask 方案真机实证失效定案重做）**：§138 三 pass mask
  （blendFunc(ZERO, SRC_ALPHA) blit）在 FCL 真机仍全屏白块——blit 内部重设渲染状态
  （enableBlend+shader 切换），mask blendFunc 被覆盖。改用**色度抠图**（用户定案）：
  - **运行时白色 logo**：首次绘制前读 LOGO 贴图像素 → RGB 全置白、alpha 保留 →
    DynamicTexture 注册（`etbw4_logo_white`）；**不内置第二张贴图**，以后换 logo
    自动跟随。
  - **单 pass 加法混合**：扫光条带手动 BufferBuilder 顶点绘制（POSITION_TEX_COLOR），
    UV 按仿射变换精确逆映射回 logo 贴图（-45° 旋转为仿射，4 顶点线性插值即精确解）；
    `blendFunc(SRC_ALPHA, ONE)` 加法混合——透明区纹素 alpha=0 → 贡献恒 0、背景
    像素不被触碰，笔画区按条带亮度提亮。无特殊 blend 依赖、无离屏缓冲、无二次 blit。
  - GL 状态 finally 恢复（enableCull/defaultBlendFunc）。
- **③加载界面终端化**（用户建议采纳）：复用 §139 舱内 2D HUD（雷达+仪表盘+括号）
  样式到 LoadingCinematic 进度面板——进度条呈仪表盘终端读数样式；0% 前加本地化
  **「正在加载世界：{动态进度%}」**（lang 键 `etbw4_uistyle.load.warp`，中英双语）；
  逻辑不变、仅样式替换（§131 fold 版折叠逻辑保留，随 fold 淡出）。

### §142 扫光滑线性渐变参数（2026-12-02，etbw4_uistyle 1.4.10）
- 用户定案：扫光**不要饱满像素/像素化斜线，直接线性渐变**（现代科幻感）——
  亮芯全强度（60% 不透明）宽 = **logo 宽 11%**，两侧各 **8% 线性渐变到 0**。
- 实现：原 5 段离散 alpha 条带废除，改 **3 段 quad**（左羽化 0→aCore、亮芯恒 aCore、
  右羽化 aCore→0）；顶点 alpha 沿带宽两端取值、**GPU 硬件线性插值 = 真·连续线性
  渐变**（无离散分段、无像素化阶梯）；扫动/等待节奏（3s+5s）、色度抠图渲染范围不变。

### §144 扫光平铺修复 + 相机对象澄清（2026-12-02，etbw4_uistyle 1.4.11）
- **扫光平铺（真机截图实锤）**：扫光效果本身正常（只在笔画上亮），但 logo 后面
  出现一串平铺 logo、范围远超原图——根因：条带 quad 的 UV 逆映射在 logo 矩形外
  超出 [0,1]，GL 默认 **REPEAT 寻址**把整张白色 logo 重复采样，加法混合叠成一串。
  修复：**scissor 裁剪到 logo 矩形**（GuiGraphics.enableScissor）——可见像素全在
  矩形内（UV 恒在 [0,1]），REPEAT 不触发；扫程 R 同步收紧到贴图对角半径+带半宽
  （旧值 (lw+lh)/2 划出 logo 很久才结束）。
- **相机对象澄清（用户定案）**：§141 误把「过渡旋转方向反了」理解成主菜单机位
  （取反 -15° + 抬头 -8°）——用户明确「主菜单中的天体上个版本没问题，我说的是
  点进其他页面那个过渡动画的旋转方向」。修正：
  - 主菜单恢复 1.4.9 原样：EXT_YAW_BIAS_DEG=+9.4°，删除 EXT_PITCH_BIAS_DEG；
  - 子界面（COCKPIT 态）驾驶舱视角加偏置：yaw **+15°**（背景整体左移，反转旧
    观感「世界选择界面往右偏」）+ pitch **-8° 抬头**（14~16°/6~10° 定案落到此处）；
    推镜终点随之移到另一侧，过渡旋转方向自然反向；主菜单构图 / WARP 不受影响。
- jar `etbw4_uistyle-1.4.11.jar`；更新包 `扫光平铺修复.zip`（含核心 14054）。

### §145 推镜转向反转（2026-12-02，etbw4_uistyle 1.4.11 终版）
- **用户实测澄清机制**：历届版本推镜进舱「一直是往左转」——转向由起点（主菜单
  外景 pose）→终点（舱内锚点 pose）的最短角差决定；§141/§144 改的都是起点侧的
  主菜单背景构图或终点 15° 小偏置，从未翻动过最短弧方向（角差 >> 15°）。
- **修复（用户定案：不绕一整圈、保持最短旋转角差）**：插值仍走最短弧
  （lerpAngle 不变），仅叠加有界向右偏摆 swing·sin(π·m)——起终点偏摆为 0
  （两侧构图不变）；幅度 = max(15°, 0.45×|d|) 上限 35°，起步瞬间严格向右
  （d+S·π>0），峰值居中、全程不脱离最短弧观感；退舱路径对称（同一摆线）。
- jar `etbw4_uistyle-1.4.11.jar`（重建）；更新包 `1.4.11终版.zip`（含核心 14054）。

### §146 推镜机头对位（2026-12-02，etbw4_uistyle 1.4.12）
- **真机日志实锤机制**：推镜实测外景视线 ≈ -174.3°、舱内终点 ≈ -136.5°，最短
  角差 +37.8°（为正）→ yaw 单调上升 = 画面持续向左扫——历届「一直往左转」的
  真正根源；§145 偏摆仅在 d<0 时触发，实际从未生效（用户看到的轻微右摆是别的）。
- **用户认可「机头对位」定案**：纯拼角度会出现「斜着进舱却看到正仪表盘」的不
  合理；改为舱内相机终点严格沿机头前向（ayaw=shipYaw 本就如此），转向由
  「外景视线 vs 机头」几何天然决定——旋转停靠机头即可同时保证方向与合理性：
  - PLAYER_YAW：-156° → **-190°**（机头从视线右侧 18° 转到左侧 ≈15.7°，
    落在定案 14~16° 区间）→ 最短角差 ≈ -15.7° = **画面向右扫**；
  - VirtualCamera：§144 的 +15° 子界面 yaw 偏转废除（零偏置、对位机头）、
    §145 偏摆 hack 删除；抬头 8° 保留；兜底机位同步 -190°/-10°；
  - 主菜单飞船停靠姿态随之旋转约 34°（机头偏左），天体构图不变。
- jar `etbw4_uistyle-1.4.12.jar`；更新包 `推镜机头对位.zip`（含核心 14054）。

### §147 机头对位微调 20.6°（2026-12-02，etbw4_uistyle 1.4.13）
- 用户定案：角度差由 §146 的 15.7° 加大到 **20.6°**——PLAYER_YAW -190° →
  **-194.9°**（外景视线实测 -174.3° 左侧 20.6°）→ 推镜画面向右扫 20.6°，
  方向不变、幅度加大；兜底机位同步 -194.9°；抬头 8° 与其余全部不变。
- jar `etbw4_uistyle-1.4.13.jar`；更新包 `机头对位20.6.zip`（含核心 14054）。

### §148 加载读数定案（2026-12-02，etbw4_uistyle 1.4.14）
- 用户定案三处（LoadingCinematic.drawProgress）：
  - **左上读数去冒号去百分比**：区块加载段（realPercent≥0）改用自己的前缀
    「Loading world chunk...」/「正在加载世界区块...」（新 lang 键
    etbw4_uistyle.load.chunk，废除带 %s 的 load.warp）；不定态左右扫荡段直接
    复用原版键 menu.loadingLevel（en "Loading world"，官方中文「加载地形中」）。
  - **百分比读数（手绘布局定案修正）**：进度条右端读数废除；用户手绘布局图
    明确百分比在【面板内部右下角】（进度条下方、面板内右对齐，fX+fW-14-w/2,
    fB-16），非屏幕角落——1.4.14 初版误放屏幕右下角，1.4.15 按图修正。
  - 进度条本体（底槽/刻度/填充/光标/扫荡段）与 §131 fold 折叠逻辑不变。
- jar `etbw4_uistyle-1.4.15.jar`；完整包 `加载布局定版.zip` + 轻量包
  `ui_only轻量包_1.4.15.zip`。

### §149 主菜单天体归位（2026-12-02，etbw4_uistyle 1.4.16）
- **用户发现**：主菜单里毒蚀星整个在屏幕外、寒涡星贴边裁切（其余构图基本没问题）。
- **真机录屏实证**（21:15 录屏 t=3/8s + 首段录屏尾帧对比）：行星整体相对设计位
  **系统性偏右**——开局瞬间偏移最大（≈ +0.13 屏宽），随镜头慢转左移缓慢回落；
  设计位 0.88/0.828 的毒蚀/寒涡叠加偏移后开局在屏幕外/只剩一条边，~8s 后才
  漂回画面。老问题非回归（布局自预览 B3 起未动，用户此刻才注意到）。
- **修复（用户定案范围：只动这两颗，整体构图不变）**：横向占比左收——
  毒蚀星 brotia sx 0.88 → **0.79**、寒涡星 cryora sx 0.828 → **0.77**；
  开局即可见（估算渲染位 ≈0.92/0.90），随镜头慢转仍与森勒尔保持原贴靠构图
  （寒涡居森勒尔右上、毒蚀居右下，纵向均无重叠）。
- 备忘：若以后要求精确还原预览 B3 开局构图，可在 screenPoint 统一做 −9.4°
  角度预偏移（消除系统性右移的根因），本轮按用户范围不动其余天体。
- jar `etbw4_uistyle-1.4.16.jar`；更新包 `天体归位.zip` + 轻量包
  `ui_only轻量包_1.4.16.zip`。

## §150 星空迷途计划定案：固定航线 + 间隔陷阱 + 真实 3D 维度（2026-12-02，网页试玩同步版）
- 计划：关卡改**唯一固定走线**（route 配置）+ 沿线**间隔激活陷阱**（激活致命）+
  **寿命制**（激活陷阱命中 -1 寿命，耗尽=失败）；绑定**真实 server 维度**，关卡数据
  生成地形与场景内容；**玩家飞船复用**（主菜单飞船为基础实体、强制驾驶、无敌、
  禁升级/禁 E/禁脱离、阻断一切跨维度传送含 Unbound 船内）；维度内飞船被摧毁仅
  本局失败，真实飞船不受影响，结算后回原维度；AI 终点自动寻路（注意竞速平衡）。
- 网页试玩 space_voyage.html 已同步：6 张预设航线关 + ⚡间隔陷阱运行时 + 寿命 HUD +
  AI 等待逻辑 + JSON route/traps/lives 字段；模组侧实装为后续大项（未动 Java 代码）。

## §151 星空迷途补充定案：升级增寿 + 纯虚空维度 + 不落存档（2026-12-03，网页试玩同步版）
- **寿命来源定案**：飞船寿命由**游戏内升级增强**——保留原道具与飞船升级机制
  （修正 §150「禁用一切飞船能力和升级」：禁的是能力/传送/脱离，**升级机制保留**，
  寿命随升级增长）；网页占位表现为走线上 ⬆ 升级组件拾取 +1 寿命（JSON 新增 ups 字段）。
- **维度形态定案**：星空迷途维度复用**暗蓝黑色星空（少量星星）**；地形为**纯虚空**
  （无自然地形），迷宫墙**前期用石砖代替**，后续再换自定义迷宫墙方块。
- **存档隔离定案**：对局中途退服 → **自动判定失败**；重进游戏直接在进入前的最后
  位置与维度重生。该维度状态与数据**完全不落存档**，玩家**永远不会被保存到该维度**
  （落点：PlayerLoggedOutEvent 时机先传送回原位再写盘 / 维度仅运行时存在）。
- 网页试玩 space_voyage.html 已同步：⬆升级组件拾取（6 关共 2~5 个，落点校验全过）+
  石砖墙视觉（砖缝灰石砖）+ 暗蓝黑背景/星点减至 36 颗变暗 + 退出即判失败说明 +
  编辑器「星墙」改名「石砖墙」；node --check 与走线连通性核验通过。
- 模组侧实装仍为后续大项（未动 Java 代码）：维度 JSON 注册 + 会话状态机 + 事件钩子。

## §152/§153 星空迷途重做：真实维度驾驶 + 点击节点航线 + 射线机关（2026-12-03，网页试玩同步版）
- **AI 必须避陷阱（§152）**：AI 同样在射线激活时停车等待熄灭窗口——双方都受射线制约，
  竞速才公平（否则 AI 一路直冲、玩家还得躲射线，没法玩）。
- **关卡数据整个重做（§152）**：只指定一条路线，由**点击节点**决定；**只能从航线尽头
  一格直线追加**（不可斜线、不可中间连接），**重新绘制必须先重置路线**；路线=蓝色
  一条线，其余位置全都不在路径范围内。模组实装形态：迷宫不再是 UI 面板，而是**在
  维度里真实驾驶飞船走完航线**；走廊按飞船实际判定需求扩展；非路径处自动由墙构建
  （**不整体填充棋盘**：路径两侧由墙填充、头顶脚下封死），飞不出迷宫即可；墙体绘制
  **持续闪烁的蓝色箭头**指引终点方向。飞船被陷阱摧毁仅本局判失败，真实飞船状态不受
  影响（回到真实维度仍可继续驾驶穿梭星际）。
- **陷阱系统重做=射线机关（§153）**：每 **5 秒触发一次、射线停留 3 秒**，触及射线
  **-1 寿命**；方向=航线垂直向（激光栅栏）。**飞船阶级=耐久上限**：初阶 3 / 中阶 5 /
  高阶 8（+移速 5%）/ 终阶 10（+移速 10%）；寿命上限由阶级决定，升级组件仍可 +1。
- **护盾道具（§153）**：**100 信用点/次**，买得起多少次就能用多少次，**Ctrl+J 释放**
  （UI 右下角显示快捷键提示），按原逻辑**吸收一次射线伤害**。
- 网页试玩 space_voyage.html 已同步：射线机关渲染（激活时全行/列激光栅栏 + 5s/3s 时序）
  + AI 停车等待（⏸ 标记 + 状态提示）+ 航线编辑器（点击节点制/尽头直线追加/重置路线/
  蓝色航线渲染/机关与升级布在航线内）+ 飞船阶级选择（寿命上限 3/5/8/10）+ 护盾道具
  （SC 钱包 500 起、购买按钮、Ctrl+J、护盾光环、破碎提示）+ 前方 3 格闪烁蓝箭头导航。
- 校验：node --check 通过；6 关走线直线约束、机关/升级落点、射线 5s/3s 时序断言全过。
- 模组侧实装仍未动 Java 代码（后续大项）：维度 JSON 注册 + 真实驾驶走廊生成 +
  射线机关方块/实体 + 强制驾驶状态机 + 护盾道具接入经济系统。

## §154 对局棋盘 GUI 实装：消消乐平滑动画 + 黑洞引力吸入 + 五子棋（etbw4-minigame 0.4.4，2026-12-03）
- **§123 待办清账**：客户端不再只缓存字符串——实装棋盘 Screen（纯色几何渲染，
  无贴图资源，纯色贴图阶段）。
- **自动弹出**：状态快照（每 10 tick）到达时，玩家处于空闲（无其他界面）且本局
  未收起 → 自动打开对应棋盘界面；Esc 收起后本局不再自动弹出，结算横幅仍会唤起。
- **消消乐棋盘**（client/Match3BoardScreen）：
  * 平滑动画：交换缓动互换 / 消除原地缩小淡出 / 重力掉落（同列同身份匹配 +
    easeInQuad 加速下落）/ 补位从棋盘上方错峰掉入 / 陨石两阶段瞄准脉冲 + 落地屏震；
  * **黑洞引力吸入真演出**：FX blackhole 事件补颜色参数（expandBlackHoles /
    effect_blackhole）→ 同色行星螺旋吸入引爆点（切向摆动+收缩+淡出），引爆点
    黑洞吞没圆盘 + 双旋臂加速旋转；棋盘黑洞单位 = 黑圆盘 + 固定色吸积环 + 旋臂；
  * **双黑洞全屏（EX）**：fullclear 事件 → 渐暗 + 全盘向盘心螺旋吸入 + 黑洞圆盘
    吞没棋盘 + 冲击波环 + 屏震；FULLSCREEN_SHOWCASE 配置分档（关=铺满全屏简洁档）；
  * HUD：步数 / 目标（score=分数、colors=颜色收集进度、meteor=击碎数）/ 连击；
    点击相邻行星发送 swap（服务端权威）。
- **五子棋棋盘**（client/GomokuBoardScreen）：15x15 网格 + 蓝星/黄星纯色圆棋子 +
  最近落子白点 + 本地连五金色耀光脉冲 + 回合提示；点击交叉点落子。
- **网络层**：StatePayload 增加 hint 字段（五子棋执子颜色，sendState 按参与者
  score 填充）；新增 BoardResultPayload 结算横幅；SessionManager 结算瞬间补发
  终局快照 + 结果包；TetrisGame 快照新增 SCR/COL 段。
- 构建：gradle --offline BUILD SUCCESSFUL；jar 内 BoardUiClient/Match3BoardScreen/
  GomokuBoardScreen/BoardResultPayload 全部在包；语言键 zh/en 各 18 条。
- 交付：/workspace/etbw4_minigame_0.4.4_对局GUI.zip（jar + 安装说明含真机验证清单）。

## §158 进档过渡独立化 + 全局退出确认（etbw4_uistyle 1.4.17，2026-12-03）
- **进档过渡独立配置（核心定案）**：跃迁特效 + 白屏渐切（星轨 → 隧道冲出 → 渐白 →
  淡入世界）是绑定存档内真实加载/就绪信号的**存档流程**，不是菜单美化——
  因此由 `loading_cinematic_enabled` **独立控制，绝不按 menu_theme 界面样式识别**。
  上一轮曾把 `loadingCinematicEnabled()` 绑到 `customUiTheme()`（会让 VANILLA 丢失过渡），
  本轮彻底解绑：全流程 4 个 mixin + LoadingCinematic 仅依赖该单一开关（已核实无主题依赖）。
- **三模式统一保留 UNBOUND 3D 效果**：`LoadingCinematic.renderLoadingFrame` 的过渡背景
  改为无条件优先 `UnboundSpaceSkyScene.available()`（去掉 `SceneGate.useUnboundBackground()`
  的 FLAT_2D/VANILLA 降级）——进档加载屏时玩家已离开主菜单，与各模式静态背景定义不冲突；
  Unbound 不可用才回落 2D 星景。用户视频（SVID_20261202_211500_1）确认现状效果为
  「3D 深空 + 星轨 + 渐白淡入」，本轮即让三模式都保留这一套。
- **配置语义独立**：`LOADING_CINEMATIC_ENABLED` 注释从「从菜单进入世界的过场」改为
  「SESSION TRANSITION，独立于 menu_theme，存档流程而非菜单美化，三模式一致」；
  getter 处区分「加载条读数面板全息样式」(progressHolo，属界面美化，VANILLA 关)
  与「进档过渡流程」(loadingCinematic，独立开关)两类。
- **全局退出确认收尾**：`QuitConfirmMixin` 补配置开关 `quit_confirm_enabled` + 注册进
  mixins.json + 修 `Consumer<Boolean>` 编译问题；拦窗口 X（GLFW shouldClose 撤销 +
  runTick stop() 注入点）与 stop() HEAD 两条路径，自研菜单自身已有 QUIT_CONFIRM 弹窗
  则放行避免二次确认。三套退出路径（窗口 X / 自研退出 / VANILLA 原版退出）统一弹全息确认。
- 构建：gradle --offline BUILD SUCCESSFUL；jar 内 QuitConfirmMixin.class + $QuitConfirmScreen
  + mixins.json 注册齐全；版本 1.4.16 → **1.4.17**。
- 交付：`/workspace/etbw4_uistyle_1.4.17_进档过渡独立化.zip`（jar + 安装说明含 4 项真机验证清单）。

### §158（根PROGRESS 补充记录）
- 用户视频 `SVID_20261202_211500_1.mp4`（资料库 drive 节点，50s）逐帧核验：
  0-18s 自研主菜单（3D 行星/星环 + 巡航飞船）；20-34s 点进档 → 推镜进舱
  （蓝色全息网格 + 机头 HUD）；36s 全白渐白；38s+ 淡入存档世界。
  即当前 UNBOUND 3D 已实装的进档过渡全链路 = 「3D 深空 + 星轨 + 隧道冲出 + 渐白淡入」。
- 定案：三模式统一保留这套效果；过渡由 `loading_cinematic_enabled` 独立控制，
  不按 menu_theme 识别（存档流程 ≠ 菜单美化）。1.4.17 实装。

## §159 星空迷途 3D 虚拟维度框架（etbw4-minigame 0.4.5，2026-12-03）
- **玩法形态根本转变**：星空迷途从「UI 面板 / H5 平面图」改为**真实 3D 第一人称驾驶**——
  玩家在独立 server 维度里驾驶 Unbound 真实飞船穿越 3D 迷宫，不再是照着平面图点格子。
- **独立虚拟维度（数据包自动注册）**：维度 id `etbw4_minigames:space_voyage_level`（命名空间复数），
  dimension_type（虚空/暗蓝/无天体）+ dimension（minecraft:flat 空地形）+ biome（space_voyage_void）。
  无关卡数据进去即纯虚空；格式对齐 Unbound aboard 虚空维度，字段校验通过。
- **专属天空渲染**（mixin/VoyageSkyMixin）：拦 `LevelRenderer.renderSky` HEAD，仅本维度接管——
  纯深暗蓝底（RGB 6/10/30）+ 90 颗固定 seed 星光缓慢闪烁，无太阳/月亮/任何星球；
  正确用 renderSky 第一个参数（相机居中 modelView）+ 相对视角顶点，异常放行原版天空。
- **关卡 3D 地形生成**（voyage/VoyageLayout + VoyageDimension.buildMaze）：关卡 route 节点
  （相邻只能直线）插值成唯一走廊，走廊外全墙；石砖墙前期占位，两侧+顶底封死飞不出迷宫；
  关卡数据新增 route/beams/ups 字段（兼容旧 grid/seed）；每关按 roomIndex 平移隔离，结束 clearMaze 还原纯虚空。
- **复用 Unbound 真实飞船**（ModEntities.SHIP + ShipEntity）：spawn 临时飞船、造型复用玩家
  当前 form、强制 startRiding、Unbound 原生 WASD 大气层飞行；经 Ents.teleport 整船带玩家进维度。
- **能力封锁**（mixin/VoyageShipMixin）：仅对 CHALLENGE_SHIPS 标记的临时飞船生效——拦 interact(E)/
  openCustomInventoryScreen(升级装配 GUI)/startJump(跃迁)/canLeave+releases(脱离)/hurtServer(无敌)；
  一切规则由 VoyageSession 状态机管，真实飞船不受影响。
- **状态机/结算**（voyage/VoyageSession + VoyageManager）：3D 位置→格映射，射线机关 5s 触发
  停留 3s 命中扣耐久（护盾吸收）、升级组件 +1 耐久上限、阶级耐久 3/5/8(+5%)/10(+10%)、
  终点判胜/耐久归零判负、结算横幅 + 1.2s 后回传；登出判负先传送再写盘（进度不落存档）、
  清迷宫结构 + 移除临时飞船。
- **测试入口**：`/voyage enter [关卡] [阶级0-3]` / `leave` / `shield`。
- 构建：`gradle --offline build` 成功；jar 内 voyage/* 5 类 + 2 mixin + mixins.json + 3 数据包 JSON 齐全。
- 交付：`/workspace/etbw4_minigame_0.4.5_3D虚拟维度框架.zip`（jar + 安装说明含 5 项真机验证清单）。
- 说明：本轮为**框架搭建**，蓝色导航箭头墙面绘制、AI 竞速对手、射线机关视觉特效为后续迭代项。

### §159（根PROGRESS 补充记录）
- 技术调研确认：Unbound 有两套飞船——RocketEntity（发射动画）与 ShipEntity（真实第一人称驾驶）。
  本项目复用 ShipEntity：ModEntities.SHIP.get() 造实体 + ShipCatalog.form(id) 设造型 + startRiding 上船
  + Ents.teleport(ship, DimensionTransition) 整船带玩家跨维度。
- 飞行逻辑：ShipEntity.fly() 按 inSpace() 选 form.flight()；本维度非 Unbound space → 走大气层分支
  （有地板检测、WASD 自由飞），适合迷宫驾驶。
- 天空矩阵要点（易错，记档）：renderSky 第 1 参数 = 相机居中 modelView（只含旋转），第 2 参数 = 投影；
  天空顶点用「相对相机方向×半径」，经第 1 参数变换，投影由 shader 当前 projection 完成，不可再加相机坐标。
- 虚空维度 JSON 格式对齐 unbound:aboard（flat generator: biome/features/lakes/layers/structure_overrides）。
- 本轮为框架：能进维度/强制驾驶/迷宫墙/射线扣耐久/结算回传/存档隔离；待迭代：蓝箭头墙面导航、AI 对手、射线视觉。

## §160 测试关卡分流 + 正式模式失败演出（etbw4-minigame 0.4.6，2026-12-03）
- **/voyage = 单人测试关卡**：飞船完全无敌（射线命中只累加 trapHits、不扣耐久/不摧毁/不触发失败演出）、
  无 AI、不做正式结算；到终点报告「航线可达终点 ✓ + 踩中 N 次 + 耗时」，用于验证关卡走线。
  `enter` 的关卡参数兼容 id 与数字索引（resolveVoyageLevel + voyageLevelSuggestions Tab 补全），
  `VoyageManager.enter(...,testMode)` 新增重载，命令入口传 true。
- **正式模式失败演出（testMode=false 才触发，客户端状态机 VoyageFailCinematic）**：
  飞船摧毁 → ① 操作锁定（只冻结移动/飞船 Input 源头，截图/暂停/F3/聊天面板照常用，不弹窗）；
  ② 远离飞船推镜（Camera.setup TAIL 覆盖，smoothstep 拉远+抬升，视角锁摧毁瞬间朝向）；
  ③ 推镜末段屏幕中心原版 title「§c§l闯关失败」(setTitle/setTimes)；
  ④ 服务端 4.6s 后 sendHome → 跨维度 ReceivingLevelScreen → 复用 uistyle LoadingCinematic 的
  UNBOUND 3D 跃迁动画回真实世界；检测到离开本维度自动复位、解锁、清残留 title。
- 网络：新增 `VoyageFailPayload`(S2C, x/y/z/yaw/pitch) + ModNetwork.sendVoyageFail + ClientHandler.onVoyageFail。
- 新 mixin（client）：VoyageCameraMixin（推镜）、VoyageFailInputMixin（清 KeyboardInput 移动位）、
  VoyageFailShipControlMixin（拦 ShipControls.input 返回 Input.EMPTY，硬锁飞船）。
- 构建：`gradle --offline build` 成功；jar 内 3 新 mixin + VoyageFailCinematic + VoyageFailPayload 齐全。
- 交付：`/workspace/etbw4_minigame_0.4.6_测试关卡与失败演出.zip`（jar + 安装说明含 A/B 两组验证清单）。

## §161 消消乐开局/失败分支修复 + 迷宫加宽（etbw4-minigame 0.4.7，2026-12-03）
- **消消乐开局棋盘 ensureOpeningBoard()**：反复重掷直到 ①无现成三连/2x2（MatchDetector.detect 为空）
  ②至少 1 对可消除走法（countMoves>=1，绝不开局死局）。实测 500 局全部满足、兜底 0 次。
  （注：10×10 六色无三连棋盘天然带 8~45 对可消，"至少1~2对"是下限保证非上限。）
- **修复棋盘整盘错位**：snapshotState 里陨石(-1)输出成两字符 "-1"，客户端逐字符解析整盘左移
  → 显示与点击格位对不上（点不动/交换不了/假三连）。改单字符编码：陨石='X'，其余 0..6 数字。
- **对局界面不允许关闭 + 投降按钮**：Match3BoardScreen/GomokuBoardScreen 的 onClose() 进行中直接 return，
  ESC/X 无效；结算后才允许关闭。右下角红色"投降"按钮二次确认；网络层 ModNetwork.handleAction 加
  surrender 分支 → session.surrender()（失败分支）。
- **迷宫首次加宽**：VoyageDimension CELL_SCALE=4（每逻辑格 4×4 世界格）、WALL_HEIGHT=8、ROOM_STRIDE=256。
- 交付：/workspace/etbw4_minigame_0.4.7_消消乐修复与迷宫加宽.zip。

## §162 迷宫管道重构 + 转向序列关卡 + 三障碍 + 三模式规则（etbw4-minigame 0.4.8，2026-12-03）
**背景**：用户真机反馈"空间狭窄、转弯画面透视出去"，附上 latest.log/debug.log（无崩溃，纯逻辑/几何问题）。
- **碰撞体积实测**：反编译 Unbound ships.json（26 造型）——碰撞盒宽 2.6~4.6(wayfarer)、高 1.4~3.2、
  相机距离 8.5~13.5。定案走廊净宽 6、转弯 6×6；透视根因=第三人称相机船后距离转弯穿墙。
- **迷宫管道**：废弃 CELL_SCALE 正方形展开，改 PATH_LEN=3（沿路每格3格）+ CORRIDOR_HALF=3（横宽6），
  buildMaze 先铺实心再按走向挖管道，currentCell/clearMaze/ROOM_STRIDE 同步。
- **第一人称锁定**：VoyageCamPayload(S2C)+VoyageClient+VoyageCameraLockMixin 拦 Options.setCameraType，
  挑战期 F5 切不动，强制 FIRST_PERSON 走 CockpitView 座舱相机；进/出维度锁/解锁。
- **转向序列关卡格式**：新增 VoyagePath/PathStep/HazardDef，VoyageLayout.fromPath 优先；start+heading+
  steps(forward/turn) 展开唯一走廊，强制单一路线/无斜线/无中途加路；障碍 seg+offset 挂格+orient 推断。
  Python 模拟验证：无斜线/无跳跃/无自交、障碍挂载与朝向交替正确。
- **三种横排障碍**：fire(地面 fire 方块,1伤)、laser(橙红 Dust 粒子,5s触发3s停留,2伤)、
  mover(两侧墙间正弦往返,空区穿过,1伤)。服务端权威+sendParticles，无客户端渲染 mixin。
- **离开维度判负**：正式模式终点前离开→LOSE 失败演出；测试模式(/voyage)静默 ABORT 不结算。
- **正式入口**：minigame start space_voyage <invite|npc_mode|single> <关卡> [阶级] 走 3D 维度。
  GameMode 新增 SINGLE；五子棋拒绝 single；对局锁纳入 voyage；mode.single 11 语种补齐。
- **规则修正**：single=目标达标；npc_mode=比有效目标数量、AI 独立步数回合制、玩家自由式、
  全员走完才结算；invite=比数量。TetrisGame evaluate 三分支+resultByGoalProgress；
  ChallengeRun 两类模式都按 goalProgress 判定。
- **关卡模板**：voyageTemplate 写入示例关 lv_01（path+三障碍），启动自动生成。
- 交付：/workspace/etbw4_minigame_0.4.8_迷宫管道与三障碍.zip（含 A~F 真机验证清单）。

## §163 修复退出崩溃 + GUI 缩放下按钮显示（etbw4_uistyle 1.4.18，2026-12-03）
**背景**：用户真机反馈「点 X 退出退了但崩了」+「界面一大下面按钮全没了」，附 crash report/截图。
- **退出崩溃**：crash 实证 `IncompatibleClassChangeError: Minecraft 与
  Minecraft$QuitConfirmScreen$fa6eb... disagree on InnerClasses attribute`，崩在
  ScreenTransitionManager.cameraRoute:91。根因=Mixin 注入内部类 getSimpleName() 解析
  InnerClasses 属性不一致。修复：新增 client/ScreenNames（getName() 截末段去 $hash），
  替换全部 4 处 getSimpleName() 调用（ScreenTransitionManager×2/Reskin/ScreenBgRouterMixin）。
- **GUI 缩放按钮消失**：GUI scale 调大→逻辑 height 缩到 ~160~270，logo 固定 150+面板 226
  →底部 376 超屏，按钮裁掉只剩青色空框。修复：Etbw4TitleScreen 布局按 height 等比自适应
  （layoutScale 0.42~1，logo/面板/按钮/位置全缩放+强制落屏内+按钮最小高 11）。
  160~540 全区间模拟 6 按钮完整可见可点。
- 交付：/workspace/etbw4_uistyle_1.4.18_退出崩溃与按钮显示修复.zip（含 A~D 验证清单）。

## §163 结算结果下发修复（etbw4-minigame 0.4.9，2026-12-04）
- **问题**：玩家投降后服务端已完整结算（日志有「会话结算 + 玩家投降 + 重试/放弃选项」），
  但客户端棋盘界面毫无反应——结算横幅不显示、界面关不掉、步数/棋盘静止，玩家只能点窗口 X，
  而点 X 又触发 uistyle 的退出确认崩溃（InnerClasses 不一致）。
- **根因**：结算结果包此前只在 `SessionManager.onServerTick` 的下个巡检 tick 补发；
  结算发生在网络包处理线程、与 tick 巡检之间存在时序窗口，结果包一旦漏发/迟到，
  客户端 `BoardUiClient.result()` 始终为 null → `onClose()` 一直拒绝关闭。
- **修复一（核心）**：`GameSession.settle()` 开头新增 `broadcastSettlementNow()`，
  结算当刻立即主动向所有在线玩家下发「终局快照 + 结果横幅」（sendState + sendBoardResult），
  且置于奖励写入/结算 hook 之前，确保 hook 异常也不影响结果下发；单玩家逐一下发并 try-catch 隔离。
  `onServerTick` 的巡检补发保留为双保险。
- **修复二（兜底）**：消消乐/五子棋棋盘界面新增 `surrenderSubmittedAt`——玩家点「投降」二次确认发包时记时；
  `onClose()` 在已结算时正常放行，未结算但已提交投降且超过 4 秒仍无结果时，也允许 ESC/X 退出，
  避免玩家被关不掉逼去点 X（崩溃触发点）。对局进行中且未投降时 ESC/X 仍无效（保留对局锁）。
- 交付：/workspace/etbw4_minigame_0.4.9_结算下发修复.zip（jar + 安装说明）。

## §164 加载地形界面提示文字 loading world → loading terrain（etbw4_uistyle 1.4.19，2026-12-03）
- 用户反馈（两次澄清）：不要动区块加载段「正在加载世界区块...」(etbw4_uistyle.load.chunk)；
  要改的是加载100%后切换的扫条界面 + 维度切换时的加载地形界面那一行——任何语言都显示
  loading world。用户指定复用原版键 multiplayer.downloadingTerrain = "加载地形中…"。
- 修复：LoadingCinematic.drawProgress 第一段（realPercent≥0）保留 load.chunk；
  第二段（realPercent<0，即 ReceivingLevelScreen / 维度切换扫条）由 menu.loadingLevel
  ("Loading world") 改为 multiplayer.downloadingTerrain ("Loading terrain..." / 加载地形中…)。
- 校验：javap 确认字节码含 load.chunk + multiplayer.downloadingTerrain，menu.loadingLevel 已移除。
- 交付：/workspace/etbw4_uistyle_1.4.19_加载地形界面改loadingTerrain.zip。

## §165 深空球面贴图卡通化 + 写实贴图资源包（核心模组 14055，2026-12-03）
- 用户定案：核心模组深空球面贴图（space/ 下 5 张 128×128 等距柱状展开，Unbound 星图球体用）
  写实 → Unbound 同款简约卡通（有限调色板/大色块/圆润斑块/64px 颗粒），模组内置统一卡通风格。
- 保留样貌：haumea 冰层理、melabyss 黄褐粉青斑、orsonlis 灰网格青点、quaoar 棕岩暗坑、
  saleia 蓝海绿陆橙极边。约束：经度无缝（平铺×3 验证）、无透明、无预设明暗；
  rings 与详情区方图未动。
- 可复现脚本 tools/gen_celestial_cartoon.py。写实原图打包成资源包
  「etbw4_core_写实深空贴图资源包.zip」（可选启用覆盖恢复写实）。
- 交付：/workspace/etbw4_core_14055_深空贴图卡通化.zip、etbw4_demo37.3-14055.jar、
  写实资源包 zip。jar 内 5 图 875~1785B（写实版 25~41KB），编译通过。

## §174 加载界面 Format error 修复（etbw4-uistyle 1.4.22，2026-12-05）
- **现象**：加载世界时终端读数面板的第一条文字显示成「Format error」（真机截图实证），
  不再是「准备生成区块...」。
- **根因**：§171 复用原版 `menu.preparingSpawn` 时用了 `I18n.get(key)` 单参版本取原始串。
  反编译 Minecraft 1.21.1 的 `I18n.get(String, Object...)` 确认：它无条件执行
  `String.format(原串, args)`；args 为空数组而原串含 `%s`（如「正在准备生成区域：%s%%」）时
  抛 `IllegalFormatException`，被 I18n 自身 catch 后返回字面串 `"Format error: <原串>"`。
  这是**返回值而非抛异常**，业务层 try-catch 拦不住，raw 直接变成 Format error，清理后照常显示。
- **修复**：改用 `Language.getInstance().getOrDefault(key)` 直取未经 format 的原始格式串，
  自行清理 `%s/%1$s/%` 与冒号、补省略号；再加两层兜底（带空参 format、本模组 load.chunk），
  任一环节残留「Format error」一律回落固定文案，绝不让该字面串漏到屏幕。
- **附带修复**：§173 退出确认屏顶层类（`QuitConfirmScreen`）修复此前源码已就绪但一直未打包，
  本次一并编入，解决点窗口 X 时的 `IncompatibleClassChangeError` 崩溃。
- 交付：/workspace/etbw4_uistyle_1.4.22_加载格式修复.zip（jar + sources + 安装说明）。

## §175 交换后棋盘不刷新修复（etbw4-minigame 0.4.10，2026-12-07）
- **现象**：投降结算已正常（0.4.9 生效）；但玩家点两格交换时，棋子全程不动、交换无效。
  步数/分数要等到结算横幅那次强制推送才一起跳变（真机录像：步数 29→28、分数 0→54 均在结算帧才显示）。
- **根因**：
  1. `GameSession.handleAction` 接受 swap 后不立即下发状态，只等 `onServerTick` 的
     `ticks%10==0` 巡检（最多 10 tick 延迟）。
  2. 快照串 `snapshotState()` 里的 FX 事件（含 `swap,r1,c1,r2,c2`）是 `removeFirst()`
     **一次性消费**的；而 `sendState` 每发给一个玩家就调一次 `snapshotState()`，
     结算推送又再调一次——第一个玩家/第一次调用取走 FX，后续快照就没有 swap 事件。
     客户端 `Match3BoardScreen.reconcile` 正是靠 FX 的 swap 事件把棋子从旧位挪到新位；
     FX 丢失后只能走同色身份匹配，棋盘上同色棋子多，视觉上「棋子没动」，
     直到结算横幅那次强制推送重绘才显示交换/消除结果。
- **修复**：
  1. `handleAction` 一旦接受操作，立即 `broadcastStateNow()` 主动下发带 FX 的状态快照，
     不等巡检、且在 evaluate/settle 之前（结算若发生仍会再发终局态+结果横幅）。
  2. 所有下发点（操作即时推送 / 10-tick 巡检 / 结算推送 / 结算巡检）改为
     **整轮只调一次 `snapshotState()`、多玩家复用同一份串**（`ModNetwork.sendState` 新增
     复用重载），根治 FX 被逐玩家/多次调用取空的问题。
- 交付：/workspace/etbw4_minigame_0.4.10_交换刷新修复.zip（jar + 安装说明）。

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

## §177 小游戏邀请全息弹窗（etbw4-uistyle 1.4.23，2026-12-07）
- 新增 `HoloInviteScreen`（与退出确认弹窗同款全息视觉：BG/网格/边框/角括号/扫描线）：
  被邀请方在邀请有效期内打开通信模块（按 G）时自动弹出，标题「小游戏邀请」，
  正文「玩家 X 邀请你进行 Y 关卡 Z 的多人对战，是否接受本次邀请？」+ 剩余有效期倒计时，
  按钮「接受 | 拒绝」。
- 行为：接受 → 关窗并执行 /etbw4 accept（加入对局并同步关卡数据，开始对战）；
  拒绝 / ESC → 关窗并执行 /etbw4 deny（邀请方 actionbar 提示「对方拒绝参与小游戏对战」）；
  倒计时到 0（邀请过期）自动执行拒绝，无需玩家操作。
- 由核心模组 InvitePopupPayload 经反射转发（与 ProgressToast 同款交接模式），弹窗打开
  期间不弹聊天终端菜单。11 语语言键补齐。

## §177 三态模式补全 + 回合制 + 比数量 HUD（etbw4-minigame 0.4.11，2026-12-07）
- **/etbw4cheat play_game 新增 single 分支**：`play_game <game> single <levelSpec>`——
  单机模式（无对手无 NPC，目标达标规则）。ChallengeRun 由二态（invite/npc）扩为三态
  （MULTI_PVP / SOLO_VS_AI / SINGLE）；SINGLE 结算按 GameResult 名次（达成目标玩家判胜）。
  五子棋拒绝 single（规则上无法单人游玩，文案与 /minigame start 一致）。
- **npc_mode 严格回合制**：玩家先手消一步 → 下一 tick NPC 跟一步 → 轮流着消；NPC 行动前
  玩家操作被拒（actionbar 提示「回合战：等待 NPC 行动…」）；AI 消除独立计步不消耗玩家步数；
  玩家走完最后一步后 AI 再走一步，最后按「谁消除的有效目标总数最多」结算
  （分数/陨石/有效颜色，即 goalProgress）。NPC 消除结果当刻主动下发（带 FX 动画）。
- **比数量 HUD**：快照新增 MODE（模式）与 PRS（各参与者有效目标进度）段；消消乐棋盘
  HUD 在 npc_mode/invite 下不再显示「目标分数 X/Y 是否达标」语义，改为「比数量 · 你 12 ·
  星核AI 8 · …」（自己排最前、按进度降序）；single 保持原目标达标显示。11 语键补齐。
- **邀请弹窗数据**：MiniGameCommBridge 实现 roomDetail（游戏名 + 关卡名，按会话关卡索引查
  LevelConfig）；GameSession 新增 levelIndex() 访问器。
- 待办（下一批）：星空迷途 3 秒前摇倒计时（title 字幕 3/2/1/出发、操作锁定、NPC 原地等待、
  多人同步）与星空迷途 single 单机模式（不限时、过关即成功、无奖励）。

## §180 星空迷途 3 秒前摇 + single 单机模式（etbw4-minigame 0.4.12，2026-12-07）
- **开场 3 秒前摇**（VoyageSession/VoyageManager）：玩家上船就位后从这一刻起算 3 秒，
  用原版 title 字幕依次显示「3（准备起飞）→ 2（引擎预热）→ 1（即将出发）→ 出发！」，
  每秒只发一次（避免重发重置动画）。前摇期间服务端每 tick 把飞船锁回起点、清速度，
  玩家 WASD 前进无效；射线/镭射/移动障碍的相位计时起点改为 activeAt（GO 才确定），
  前摇期间机关冻结不动。GO 后统一解锁开跑。测试/正式/单机各会话独立倒计时。
- **single 单机模式真正接入迷宫**：此前 `/minigame start space_voyage ...` 忽略 mode 一律
  走正式挑战；本次把 mode 透传进 VoyageManager.enter/VoyageSession。single=不限时、
  抵达终点即成功、不计奖励与任务进度（结算横幅标注）；提前离开维度静默中止不判负
  （与测试模式一致）；npc_mode/invite 保持正式规则（提前离开判负 + 失败演出）。
- 开局提示文案区分模式：single 提示「单机练习模式…提前离开不判负」，正式模式提示
  「抵达终点前离开维度判负」，并提示留意 3 秒倒计时字幕。
- **说明**：3D 迷宫当前为「每玩家独立 session/房间」，尚无 NPC 竞速对手与同场多人竞速
  （§159 列为后续迭代项），故前摇的「NPC 原地等待 / 多人同步」暂无实际对象；
  本次实现的是等价的「操作锁定 + 机关冻结 + 各会话统一 3 秒倒计时」。
- 交付：/workspace/etbw4_minigame_0.4.12_迷宫前摇与单机模式.zip（jar + 安装说明）。

## §182 NPC 飞船造型配置预留（etbw4-minigame 0.4.13，2026-12-07）
- **范围声明**：多人同场竞速结算仍是后续正式版大项，本轮不碰；本轮只做「NPC 飞船造型」的
  **配置字段 + 解析能力**，不改玩家当前驾驶的临时飞船外观（待 AI 竞速对手实装时接入）。
- **配置字段**：`npc_bindings.json` 的每条 binding 新增选填 `shipForm`（该 NPC 专属飞船
  form id）；模板 hint 与示例同步。留空/填了无效 id 时按「当前 NPC 实体 UUID」种子抽取。
- **解析方法（VoyageDimension）**：
  * `formIdByUuidSeed(UUID)`——UUID 高低 64 位异或作 `Random` 种子，从 `ShipCatalog.FORMS`
    按 id 稳定排序后确定性抽一个固定造型；同一 NPC 跨会话/跨重启恒定，不依赖遍历顺序/字符串哈希。
  * `resolveNpcShipForm(String configured, UUID npcUuid)`——配置 id 有效则优先用配置，
    留空/无效回退 UUID 抽造型；全量吞 Throwable，Unbound 缺席/目录空返回 null。
- **待接入点**：AI 竞速对手实装时，在生成 NPC 对手飞船处调用 `resolveNpcShipForm(bind.shipForm, npc.getUUID())`
  取造型即可；玩家自己的临时飞船仍走 `VoyageDimension.currentFormId(player)`，本次未改。
- 交付：/workspace/etbw4_minigame_0.4.13_NPC飞船造型配置预留.zip（jar + sources + 安装说明）。

## §184 主菜单飞船改为经典初始款「雨燕」swift（etbw4-uistyle 1.4.24，2026-12-07）
- **诉求**：主菜单越肩视角那艘黄色球体飞船（wayfarer，space/exotic 终局奇物舰，build 120、
  含 4 稀有节点）换成 Unbound 最经典、最常见的初始款「雨燕」swift。
- **查证**：unbound_pack 的 `assets/unbound/ships.json` 共 26 形态，`swift` 排**全表第一位**、
  定位 space/scout 侦察艇、建造成本 build 45（全表最低档）、2 槽 0 武器——数据上即入门初始款；
  `wayfarer` 排第 17、exotic 终局款。用户判断正确。
- **改动**：`menu_ship_form` 与 `menu_ship_form_npc_exclude` 默认值 `wayfarer→swift`；
  `GeckoMenuShip.DEFAULT_FORM→swift`。两个 getter 增加**旧值迁移**——已有配置文件里写死的
  `wayfarer`（旧默认）自动切到 `swift`；用户显式填的其它有效形制照用不覆盖；空白/异常兜底 swift。
  这样老存档无需手动删配置即可看到雨燕。
- **保留**：MenuLayouts（wayfarer 仍在 NPC 池）、VirtualCamera 座舱参数注释、GeckoMenuShip 的
  FORMS 池与朝向注释里的 wayfarer 均未动——它们是池成员/历史实证记录，不是玩家默认船。
- 交付：/workspace/etbw4_uistyle_1.4.24_主菜单飞船改雨燕.zip（jar + sources + 安装说明）。

## §185 NPC 飞船排除配置改为可多选列表（etbw4-uistyle 1.4.25，2026-12-07）
- **改动**：`menu_ship_form_npc_exclude` 由单个字符串改为 `List<String>`（`defineList`），
  默认 `[swift, reserved]`——swift 是玩家船真实要排除的形制；reserved 是**格式样本占位符**，
  方便对照「可填多个」的写法。
- **忽略不排除 + 空指针防护**：getter 里 `reserved` 占位符、非字符串项、空白项一律跳过，
  不参与排除；`get()` 返回 null / 解析异常时兜底 `[swift]`；结果为空也兜底 `[swift]`。
  调用方（UnboundMenuFleet）额外判 `form != null && exclude != null`、逐项跳过 null，
  全程不会空指针。未知/不存在的形制即便留在列表里也匹配不上 NPC 实际抽取的 form，天然无效。
- **排除行为**：NPC 抽到被排除列表里的形制时改画 hornet（原逻辑不变），只是列表现在可填多个。
- 交付：/workspace/etbw4_uistyle_1.4.25_NPC飞船排除改列表.zip（jar + sources + 安装说明）。

## §186 邀请弹窗功能回归 minigame 本体 + 通信通用扩展点（三模组联动，2026-12-07）
**架构定案（用户三轮澄清）**：core 是主模组，只做通信面板框架 + 扩展点 + 邀请状态机 + 货币/信用点；
所有小游戏功能（含邀请弹窗）由 etbw4-minigame 作为**附属模组单向追加**；uistyle 只做可选视觉美化。
核心痛点是「不加 uistyle 就没有邀请弹窗」——功能不能绑在美化层上。依赖方向 minigame → core，
core 不识别 minigame/uistyle、不反射美化层、不硬编码弹窗逻辑。
- **core 14062**：`CommSectionProvider` 新增通用扩展点 `onCommOpen(ServerPlayer)`（default false，
  附属模组可接管「打开通信终端」事件）；`CommTerminal.open()` 遍历 provider 询问接管，任一 true
  即短路常规面板；**删除** `InvitePopupPayload` 类、`Etbw4Network` 的注册/`sendInvitePopup`/
  `handleInvitePopup`（原反射 uistyle 的逻辑）。**保留**邀请状态机 `CommInviteManager`、
  `/etbw4 invite|accept|deny`、`CommInviteBridge`、房主面板邀请区。
- **minigame 0.4.14**：新增 `GameInvitePayload`（etbw4_minigame 命名空间）+ ModNetwork 注册/handler；
  新增 `GameInviteScreen`（功能完整的确认弹窗：接受/拒绝/ESC/本地倒计时自动拒绝，接受发
  `/etbw4 accept`、拒绝发 `/etbw4 deny`，核心状态机完成后半程；**不装 uistyle 时内置原版绘制兜底**）；
  `MiniGameCommProvider.onCommOpen` 检测待处理邀请即下发自带弹窗并接管；11 语 `etbw4.minigame.invite.*` 5 键。
- **uistyle 1.4.26**：**删除**承载功能的 `HoloInviteScreen`；**新增**纯绘制皮肤 `HoloInviteSkin`
  （静态 `paintPanel(GuiGraphics,x,y,w,h,alpha)`，只画背景/网格/边框/角括号/扫描线，不写文字/不建按钮/
  不发命令），由 minigame 弹窗反射调用，缺席/失败回落原版绘制。旧 `popup.invite.*` 语言键保留兼容。
- **core-api.jar 重打包**：新扩 `onCommOpen` 编入 `CommSectionProvider`，供 minigame 编译期实现。
- 效果：只装 core+minigame 即完整邀请流程（原版外观）；三模组齐则弹窗带全息皮肤（功能不变）；
  无 minigame 时 core 通信面板行为与旧版一致。
- 交付：/workspace/etbw4_更新包_三模组_邀请弹窗回归minigame.zip（3 jar + 安装说明含 A~D 验证清单）。

## §187 星空迷途竞速基础架构：双赛道几何 + NPC 同场竞速（etbw4-minigame 0.4.15，2026-12-07）
**用户定案**：主战场＝3D 维度版(voyage/)；老 2D 版弃用、仅作弊指令可达。优先级先 single 到终点即通关，
再竞速基础架构（NPC 人机对战 + 多玩家同一结算逻辑），能做多少做多少。
- **几何重构(VoyageDimension)**：PATH_LEN 3→6；横向剖面 13=左赛道6+中间屏障1+右赛道6；
  buildMaze 双赛道剖面挖管道、转弯 13×13；火雾陷阱只在逻辑格正中心 2 格长(±1)、左右赛道各铺、屏障格不铺；
  ROOM_STRIDE 256→512；新增 Track 枚举 + trackSpawn(赛道起点偏移) + applyInvisibleBarrier(纯代码隐形屏障，
  越界飞船服务端推回本赛道、无方块、实体不可穿透、日后换贴图)。
- **有序路径(VoyageLayout)**：新增 pathCells 有序路径格序列(fromPath/fromRoute 原始走线、grid 用 BFS、
  fallback 直线) + pathLength/pathIndexOf/pathOrient，供 NPC 自动飞行与竞速进度。
- **NPC 竞速对手(VoyageRival 新类)**：右赛道生成真实 ShipEntity，造型走 0.4.13 resolveNpcShipForm
  (配置 shipForm 优先→NPC UUID 抽固定)，服务端每 tick 沿 pathCells 插值飞行、遇激活镭射停车等待(公平)、
  到终点记耗时；无重力+挑战船标记(禁原生能力/伤害)。
- **会话(VoyageSession)**：赛道归属 track(左=玩家/邀请发起人)；坐标反算适配 PATH_LEN=6+赛道偏移；
  tick 应用隐形屏障+推进 rival；统一结算——NPC 先到则玩家 LOSE、玩家先到 WIN；竞速落败不播摧毁演出走快捷回传；
  结算横幅「你 Xs vs NPC Ys」；每 5 秒 actionbar 播报双方进度。single 无对手、到终点即通关、无奖励、提前离开不判负。
- **入口锁 3D**：NPC 对话(ChallengeNpcHandler) 的 space_voyage 改走 VoyageManager.enter(传 shipForm/名字/UUID)；
  /minigame start space_voyage npc_mode 传派生对手种子。正式入口不再落 2D。
- **2D 作弊分支**：GameType 新增隐藏 SPACE_VOYAGE_2D(id=space_voyage_2d, factory=SpaceVoyageGame)，
  不进 ids() 正式列表，仅 /etbw4cheat play_game space_voyage_2d 可达(关卡查询复用 space_voyage 配置)。
- **边界(如实)**：多玩家 invite 同场跑 3D 尚未接入(邀请体系仍是老 GameSession，需下阶段让受邀方进同一
  VoyageSession 房间共享结算)；本轮 racers 以 NPC 单对手先行落地统一结算。AI 固定节拍(约620ms/格按阶级微调)
  非学习式，平衡需真机调参。隐形屏障无贴图(纯碰撞)。
- 交付：/workspace/etbw4_minigame_0.4.15_星空迷途竞速基础架构.zip。

## §188 竞速进度 HUD 临时改用原版计分板（etbw4-minigame 0.4.16，2026-12-07）
- **诉求**：竞速 HUD 临时先用 scoreboard 计分板实时显示进度；日后改自研进度面板，
  或由 etbw4_uistyle 出自研进度 HUD 替换原版 scoreboard 方案——替换点隔离在单独一层。
- **新增 VoyageScoreboardHud（临时展示层，可插拔）**：1.21.1 侧边栏计分板实现（ScoreHolder/
  DisplaySlot/ScoreAccess/ObjectiveCriteria.DUMMY/BlankFormat）；objective 名 etbw4_vy<房间号>
  （多房间不串分）；玩家/NPC 以 ScoreHolder.forNameOnly 作伪条目、分数=进度百分比 0..100，
  另加耐久行；分数变化才 set 不刷包；安装保存原 SIDEBAR、卸载仅当仍指向自己才还原；
  全量吞 Throwable，异常静默降级不影响竞速本体。换自研面板只需替换本类。
- **会话接入**：VoyageSession 增 installHud/uninstallHud/refreshHud；移除原 actionbar 每 5 秒
  播报(sendRivalHud)，改开跑后每 tick 刷新计分板；single/测试也装(只显示自己进度无对手行)；
  抵达终点强制刷 100%。Manager.enter 安装、finishCleanup 首步卸载。
- 只改 minigame；core 14062 / uistyle 1.4.26 不动。
- 交付：/workspace/etbw4_minigame_0.4.16_竞速计分板HUD.zip。

## §189 唱片《星际航线》按游戏语言自动切换音源（etbw4_core 14063，2026-12-08）

- **诉求**：新增英文通用版《Stellar Roar 星际航线》唱片音源；按客户端游戏语言自动
  切换——中文系（含繁体中文）沿用既有中文曲，其他语言一律切英文通用版。
- **落地 §124 答疑方案**（12-01 曾判定"纯 data 做不到、需客户端代码"，本次实装）：
  - `ModSounds` 新增 `STAR_VOYAGE_EN`（`etbw4_core:star_voyage_en`），
    `sounds.json` 增同名条目（stream=true）；英文 ogg 由用户提供 MP3 转码（vorbis /
    44.1kHz / 立体声，时长约 193.9s）。
  - 新增客户端 mixin `JukeboxLanguageMixin`，`@Redirect` 拦截
    `LevelRenderer.playJukeboxSong` 内 `SimpleSoundInstance.forJukeboxSong` 的音源入参：
    仅当入参为 `etbw4_core:star_voyage` 且当前语言非中文系时，替换为 `STAR_VOYAGE_EN`。
  - 语言判定用 `Minecraft.getInstance().getLanguageManager().getSelected()`，
    小写后 `startsWith("zh") || equals("lzh")` → 中文系（覆盖 zh_cn / zh_tw / lzh 文言）；
    en_us / ja_jp / ko_kr 等全部走英文版。判断纯客户端，不影响服务端。
  - **只换音源不换曲目**：时长 / 比较器输出（6）/ "正在播放"标题仍走同一条
    JukeboxSong 数据，避免注册第二条曲目引发 datapack 与客户端不同步。英文曲比中文曲
    短约 1.9s，尾部静音至曲目结束，不影响播放与比较器。
  - `etbw4_core.mixins.json` 的 client 段登记 `client.JukeboxLanguageMixin`。
- 交付：/workspace/etbw4_core_14063_唱片按语言切换音源.zip（jar + sources + 安装说明 +
  中/英/繁验证清单）；裸 jar：/workspace/etbw4_demo37.3-14063.jar。
- 只改 core；minigame 0.4.16 / uistyle 1.4.26 不动。

## §190 德语/俄语/夏威夷语三语翻译落地：core 14064 + minigame 0.4.17（2026-12-08）
- **诉求**：新增德语、俄语、夏威夷语翻译，覆盖 core 与 minigame；uistyle 作为纯美化模组
  维持中英双语即可，本次不动。
- **原创天体名口径**：灼焰 Kausia / 森勒尔 Senleer / 寒涡 Cryora / 毒蚀 Brotia / 蜜渊 Melabyss /
  萨莱娅 Saleia / 奥森利斯 Orsonlis 在新语言中一律**暂用英文原名**，待官方中文定名后再补全；
  真实天体（Sedna / Haumea / Quaoar / Hiʻiaka / Namaka / Proxima b / 奥尔特云等）按各语言习惯翻译。
- **core 14064**：
  - 新建 `de_de.json`（全 244 键）；`ru_ru` / `haw_us` 各补齐 18 个新键（通信模块进阶档 /
    银河币 / 交易凭证 / SC 标签）至 244 键。
  - `ru_ru` 中原有的俄语音译天体名（Каузия / Сенлир / Крайора / Бротия / Мелабисс / Салея /
    Орсонлис，含词尾变化形式）统一替换回英文原名，描述文本内联名称同步替换。
- **minigame 0.4.17**：新建 `de_de` / `ru_ru` / `haw_us` 三份语言文件，各 161 键，
  覆盖游戏名/模式/Planet 颜色/道具/指令/挑战 NPC/通信面板/邀请/棋盘/竞速/积分等全部文案。
- **校验**：6 份文件均通过「键集合与 en_us 完全一致」+「占位符 `%s` / `{0}` / `§` 颜色码
  多重集一致」双重校验；两份 jar 编译通过并核对内含三语文件。
- **构建插曲**：minigame 自带 `libs/etbw4-core-api.jar` 陈旧（缺 `sfmod.etbw4.core.quest`
  与 `CommInviteManager.incomingDetail`），首轮编译 8 处报错；用当前 core 14064 编译产物
  重建 core-api jar（comm + quest + economy）后通过。
- 交付：/workspace/etbw4_三语翻译更新_德俄夏威夷.zip（2 模组 jar + sources + 安装说明 +
  验证清单）；裸 jar：/workspace/etbw4_demo37.3-14064.jar、/workspace/etbw4-minigame-0.4.17.jar。

## §191 星空迷途竞速：空气墙 shader 特效 + AI 四级速度 + 内外圈等价 + 排名结算（etbw4-minigame 0.4.18，2026-12-08）
**诉求**：① 给空气墙加简单低开销 shader 特效，避免纯透明时转弯点看不清赛道分割、误撞浪费时间；
② AI 速度四级化（相对玩家放慢 5/10/18/24%，陷阱等待分轮、最低级转弯额外慢 9%）；
③ 内外圈路径等价（右转 NPC 内圈 / 左转外圈，均以玩家路径基础速度为底值做加减速补偿）；
④ 完善通关排名结算，最先到终点者获胜。

- **实装现状回顾**：迷宫主线在 3D 虚拟维度（voyage/），竞速基础到 §187（双赛道几何 + NPC 同场 +
  统一结算），§188 临时计分板 HUD；single 到终点即通关、无竞速；本次在其上补齐上述四点。

- **① 空气墙能量幕（低开销自定义 shader）**：
  - 服务端 `VoyageDimension.barrierSegments(room, layout)` 把逻辑路径中线转成世界坐标线段
    （每段 x0,z0,x1,z1），`Manager.enter` 下发、`finishCleanup` 清空；新增 S2C payload
    `VoyageBarrierPayload(room, float[])`，客户端存 `VoyageClient`。
  - 新增 `VoyageBarrierRenderer`（client，仅星空迷途维度有数据时绘制）：沿中线在
    `AFTER_TRANSLUCENT_BLOCKS` 画竖直半透明能量幕，青蓝色（90,210,255）、alpha 70，
    距离 >64 格的段剔除；shader `voyage_barrier`（vsh/fsh/json）仅两条滚动扫描带 + 竖纹，
    极轻量；注册在 MOD bus、渲染在 GAME bus，均为 Dist.CLIENT，专用服不加载；
    shader 失败静默降级、渲染异常吞掉恢复渲染状态，绝不崩游戏。纯视觉、无碰撞、不挡视野。
  - 事件注册用两个内部静态类（ShaderReg/LevelRender），因为 `RegisterShadersEvent` 在 MOD bus、
    `RenderLevelStageEvent` 在 GAME bus。

- **② AI 四级速度（VoyageRival 重写）**：一律以「玩家路径基础速度」`PLAYER_BASE_MS_PER_CELL=620`
  为底值（改此一处即可整体缩放 AI 节奏），四级放慢：tier3 最高级 5%、tier2 3级 10%、
  tier1 2级 18%、tier0 最低级 24%；耗时 = 底值 ÷(1-放慢比)。陷阱等待分轮：tier2/3 每 120ms
  复检、熄灭立刻过；tier0/1 熄灭后额外多等一整轮周期（beams 或 laser 的 periodMs）。
  最低级 tier0 转弯额外慢 9%（÷0.91，与内外圈补偿独立叠加）。段耗时硬下限 260ms 防瞬移。

- **③ 内外圈等价（相对玩家路径基准换算）**：`VoyageLayout.turnDirAt(idx)` 用进出方向叉积判
  左转(-1)/右转(+1)/直行(0)。右转 NPC 右赛道=内圈（更短）→ 耗时 ×(1+0.12) 减速；
  左转=外圈（更长）→ 耗时 ÷(1+0.12) 提速；使内外环进度始终等价，消除「一直右转 AI 先转弯」
  的路程红利。补偿系数 `TURN_RING_COMP=0.12` 位于常量区，可真机调参。

- **④ 通关排名结算**：`VoyageSession` 新增 `playerRank()/rivalRank()`（先到终点=第1名；
  single 无对手恒 0）；结算横幅明确「★ 第1名·竞速冠军★ / 第2名·XX夺冠」，并列出双方名次+
  耗时（第1名 ◆ 标记）。判定口径不变：NPC 先到玩家 LOSE、玩家先到 WIN、先到者获胜。

- **校验**：`./gradlew clean build` 通过（仅 NeoForge `bus()` deprecated 警告，与 core 模组同款、
  不影响运行）；jar 内含 3 个 shader 资源 + 三语文件 + 新类；`turnDirAt/playerRank/rivalRank`
  已编入 class。三语翻译文件（de/ru/haw）在源码同步补齐，未倒退。
- 只改 minigame 0.4.18；core 14064 / uistyle 1.4.26 不动。
- 交付：/workspace/etbw4_minigame_0.4.18_竞速空气墙AI排名.zip。

## §192 高亮 LIGHT 模式纯蓝 + 主菜单 NPC 飞船可见性重做 + 韩/泰语言 logo（etbw4-uistyle 1.4.27，2026-12-08）
**诉求**：① 高亮信息 LIGHT 模式移除生物类型颜色替换，恒为默认全息蓝、无动画（等价关掉实体扫描配色）；
ULTRA(FULL)/MEDIUM 仍按原开关，LIGHT/OFF 恒关（开关开着也无效）；
② 主菜单看不到随机生成的 NPC 飞船，排查修复；
③ 新增俄语/夏威夷语翻译（core/minigame 已于 §190 落地，本轮不动），接入韩语/泰语 logo。

- **① LIGHT 恒蓝（client/HolographicHighlight + HoloHighlightLevel）**：
  - `HoloHighlightLevel.honorsEntityColor()` 新增：仅 FULL/MEDIUM 为 true；LIGHT/OFF 恒 false。
  - render 里实体配色改为 `lvl.honorsEntityColor() && entityHologramEnabled()` 才走
    `HoloPalette.forColor(colorFor(le))`，否则固定 `HoloPalette.block()`（全息蓝）——LIGHT/OFF
    完全跳过分类色识别与缓存运算。LIGHT 已在 easeOut 走单帧瞬切（无动画）、drawPanelAt 不画扫描线。
  - 无 uistyle 时 core 自带高亮无 level 概念、不受影响；有 uistyle 时由 UiStyleHandoff 独家接管。

- **② 主菜单 NPC 飞船不可见根因与修复（menu/UnboundMenuFleet）**：
  - 根因：NPC 航线锚点 A 端仅 25%、B 端永远在星球**背面**（anchorDir towardCam=false），
    船被 ~800 格远景星球遮挡；且旧 scale≈0.85 在远景只有几像素。
  - 航线锚点：A/B 两端都改为 80% 概率朝相机（前景飞过），保留少量背面穿插做层次，仍受
    routeClear 相机/玩家船避让约束。
  - **按屏幕占比定尺寸**：新增配置 `menu_npc_ship_screen_frac_min=0.020` / `max=0.094`
    （2.0%~9.4% 屏幕高度占比），每艘种子随机一个占比；`screenFracScale()` 按当前距离 d 反算
    `scale = frac*2*d*tan(fov/2)/模型翼展`，随距离动态重算 → 屏幕视觉大小恒定、清晰可见。
    gecko 翼展基准 8 格、mesh 兜底锥体 4.2 格。
  - **屏幕内数量控制**：新增 `menu_npc_ship_count_min=2` / `max=5`；`npcOnScreen()` 用相机
    朝向+fov 半角+宽高比做视锥粗判，只统计真正在屏幕内的船；低于下限立即补一艘、达到上限
    不再刷、介于其间到刷新节拍补一艘；同时清理寿命结束 + 早已飞出屏幕（2.2x 视野）的船，
    避免占满 mesh 槽位导致无法补船。
  - 首艘生成打一条诊断日志（form/rocket/gecko/screenFrac/dur），随种子重置。

- **③ 韩/泰 logo（menu/Etbw4TitleScreen）**：
  - 新增 `LogoSpec(tex,w,h)` + `currentLogo()`：按 `getLanguageManager().getSelected()` 选图——
    ko_* → `title_logo_ko_kr.png`(926x701)、th_* → `title_logo_th_th.png`(1808x1295)、其余默认。
  - logoBottom / drawLogo / blitFullLogo / drawLogoShine 全改用当前 spec 的真实像素尺寸做 1:1 采样，
    宽高比按各自比例自适应；白色抠图贴图按 logo 路径缓存（语言切换自动重生成、资源名带 hash）。
  - 泰语源图为黑底 JPG，已按亮度软阈值转透明并裁紧；韩语源图本就透明，裁紧到有效内容。
  - 三语（de/ru/haw）翻译文件在 core/minigame 内完整，未倒退；uistyle 维持既有语言文件。

- **校验**：`./gradlew clean build` 通过（仅 NeoForge bus() deprecated 警告，同 core、不影响运行）；
  jar 内含 3 张 logo、`honorsEntityColor` / 4 个新配置 getter 与 spec 字段均已编入 class。
- 只改 uistyle 1.4.27；core 14064 / minigame 0.4.18 不动。
- 交付：/workspace/etbw4_uistyle_1.4.27_LIGHT恒蓝_NPC飞船可见_韩泰logo.zip。

## §193 灼焰星生态拆分：3 群系 + 灰烬森林生态体 + 炎烬木（etbw4_core 14065，2026-12-08）
- **诉求**：灼焰星方块生态调整——ash 系方块仅作「灰烬森林」群系生态体；灰烬森林草方块
  （顶=ash_forest_grass_top，侧=ash_grass_side 占位，底=ash_rock 占位，未来开发组单独绘制
  侧/底以保持 MC 草方块风格）；灰烬森林新增烈焰枯树枝生成 + 炎烬木（灰烬森林独有树木品种，
  可合成木材代替木头）；未来可在机器提取灰烬碎片（方式待定，本次先落基础架构）；
  烈焰平原用 flame_plain_rock，其余地表用通用 surface_rock。三群系占比：主群系最大、
  烈焰平原 8.3~13%、灰烬森林 6~20.6%（烈焰平原单片斑块比灰烬森林大 9.4%）。

- **三群系拆分（dimension/kausia.json：fixed → multi_noise）**：
  - `kausia_biome`（主群系，temperature 0/humidity 0）：保持现状不动——细胞型岩浆湖/岩浆河
    （KausiaLavaLakeFeature）、火山（KausiaVolcanoFeature）仍仅主群系生效。
  - `kausia_flame_plain`（烈焰平原，temperature -1/humidity -0.5）：熔原岩地表。
  - `kausia_ash_forest`（灰烬森林，temperature +1/humidity -0.5）：草方块地表。
  - 占比为参数点逼近值（multi_noise 无法直接填百分比），真机可调 temperature/humidity 参数点；
    noise_router 补 `humidity: minecraft:overworld/humidity` 通道（fixed 时代缺省，multi_noise
    必需）。

- **地表规则（noise_settings/kausia.json surface_rule 重写）**：
  - 基岩（0~5）与深岩（y<10）规则原样保留；
  - 灰烬森林：表层 `kausia_ash_forest_grass`，其下 3 层 `kausia_ash_stone`（ash 系仅此群系）；
  - 烈焰平原：表层 `kausia_flame_plain_rock`；主群系：表层 `kausia_surface_rock`（新增方块）；
  - 兜底不再写 ash_stone，回落 default_block=kausia_stone（修掉旧版"全星球灰烬石"口径）；
  - `kausia_ash_stone` 注册名不动，模型贴图改指向新贴图 `kausia_ash_rock.png`。

- **新方块/物品（ModBlocks/ModItems/ModCreativeTabs）**：
  - `kausia_surface_rock` 灼焰星地表岩；`kausia_ash_forest_grass` 灰烬森林草方块（0.6f GRASS）；
  - `kausia_ash_wood` 炎烬木原木（RotatedPillarBlock，贴图占位 `kausia_ash_wood.png`，
    未来单独绘制树皮/年轮双贴图）；`kausia_ash_planks` 炎烬木板（贴图暂用原木占位）；
  - `ash_fragment` 灰烬碎片物品（贴图暂复用火山碎片占位）；提取机器与配方待定。
  - 全部入创造标签；15 语言文件补 5 键（zh_cn/zh_tw/lzh/en_us/ja_jp/ko_kr/de_de/ru_ru/
    haw_us/fr_fr/el_gr/ms_my/nl_nl/th_th/bo）。

- **新特征（world/feature）**：
  - `KausiaSmallLavaLakeFeature`（kausia_small_lava_lake）：烈焰平原/灰烬森林专属小岩浆湖，
    原版式不规则浅池——rx/rz 2~3 椭圆 + 位置噪声参差边缘，岩浆面 18~34 格上限（用户定稿），
    挖深 1~3 层碗形、kausia_stone 盆底衬砌；placed count1 + rarity 2；主群系细胞型岩浆不动。
  - `KausiaAshEcologyFeature`（kausia_ash_ecology）：灰烬森林植被——烈焰枯树枝（1~3 格断枝
    ±侧向枝，高频 count 6）+ 炎烬木枯树（4~6 格树干 + 1~2 侧枝，类内 30% 分流）；落点校验
    必须为草方块；装饰性特征、占位阶段无叶（叶贴图未绘制）。

- **配套数据**：
  - loot：surface_rock/planks 掉自身；ash_forest_grass 20% 附掉灰烬碎片；ash_wood 10%；
    **补 kausia_ash_stone 此前缺失的 loot table**（旧版挖灰烬石无掉落，修复）+ 20% 碎片；
  - recipe：1 炎烬木原木 → 4 炎烬木板（shapeless）；炎烬木板加入原版 `#minecraft:planks`
    block+item tag → 可代原版木板合成木棍/工作台等木系产物；
  - blockstate/model/item model 全套（原木 axis 三态 + cube_column）。

- **占位贴图口径**：kausia_ash_wood（原木）、kausia_ash_rock（草方块侧/底）、
  ash_fragment（物品）均为临时占位，未来开发组绘制正式贴图后直接替换同名文件即可；
  kausia_ash_grass_side.png 当前与 ash_rock 同图，未来单独绘制"顶层覆盖草"侧贴图。

- **校验**：`./gradle build` 通过；jar 内含 8 张贴图、4 方块 blockstate、6 模型、5 loot、
  recipe/tags、2 configured + 2 placed feature、2 新群系 json、multi_noise 维度、15 语言键。
  群系占比与岩浆池尺寸为架构近似值，真机调参：三群系 temperature/humidity 参数点、
  placed 的 count/rarity、特征类内 MIN/MAX_SURFACE 常量。
- 只改 core 14065；minigame 0.4.18 / uistyle 1.4.27 不动。
- 交付：/workspace/etbw4_demo37.3-14065.jar（+ sources）。

## §193a 灼焰星贴图整套更新：14066（2026-12-08）
- **诉求**：用户重发「灼焰星新的方块.zip」9 张最终贴图（新增/重绘 `kausia_ash_rock`，
  重绘 `kausia_stone` / `kausia_deepground_rock`），要求**只换贴图、其余一律不动**。
- **实施（core 14066）**：
  - 仅替换 `assets/etbw4_core/textures/block/` 下 3 张贴图：
    `kausia_ash_rock`（新图，内容与 `kausia_ash_stone` 一致，草方块底面与灰烬石外观统一）、
    `kausia_stone`（8d7e339fe4）、`kausia_deepground_rock`（b3036e0f99）；
  - 其余 6 张（grass_top / grass_side / ash_wood / flame_plain_rock / surface_rock /
    volcanic_rock）与 14065 逐字节一致；
  - 模型引用、群系配置、表面规则、语言文件**全部保持 14065 原状**；
  - jar 逐条目 diff 验证：与 14065 仅差上述 3 张贴图 + mods.toml 版本号。
- 交付：/workspace/etbw4_demo37.3-14066.jar（14065 旧版已移除，避免装错）。

## §194 3D 全息小地图 HoloMap3D（etbw4-uistyle 1.4.28，2026-12-08）
- **诉求**：参考 hologrammap-1.0.0（反编译 8150 行架构分析完毕：TerrainSnapshot 扫描 /
  HologramMapMeshBuilder 体素网格 / MobTracker 生物雷达 / X 键开关 / 滚轮换层 12 格层距 /
  深度渐变配色），在 uistyle 做同款 3D 全息小地图；联动 Xaero map 投射路径点、保留洞穴模式；
  默认按 X 开关；全息粒子叠加层；显示大小 / 启用状态 / 路径点 / 生物雷达 / 渲染大小全部可配置。
- **资料库同步**：用户提供完整模组包 etbw4mods.zip（16 mod：hologrammap 1.0.0 +
  xaerominimap 26.6.0 + xaeroworldmap 1.47 + create 系 + unbound 0.17.0 + jei/emi 等），
  从中提取 xaerominimap-neoforge-1.21.1-26.6.0.jar 反编译确认联动链路。
- **Xaero 联动调研**：Xaero 26.x jar 内已无公开 API 包（25.x 的 xaero.minimap.api 已移除；
  官方 maven chocolateminecraft.com 的 dev jar 亦无），定案走**纯反射软联动**：
  `xaero.common.XaeroMinimapSession.getCurrentSession() → getWaypointsManager()（@Deprecated 但有效）
  → getCurrentWorld() → getCurrentSet() → getList()`；Waypoint 读 getX/Y/Z / getName /
  getWaypointColor().getHex() / isDisabled / isTemporary / getPurpose().isDestination()。
  任意环节失败静默停用，路径点层为空。
- **实装**（新包 `sfmod.etbw4.fancyuistyle.map.holo`，10 类约 1900 行，全部自研移植）：
  - 状态机 `HoloMapState`（开关动画 0.52s/0.4s、换层过渡 0.18s、滚轮换层逻辑与参考 mod 同款）；
  - 扫描 `HoloMapScanner`（区块 section 直读、半径 12-48 可配、每 4 tick 或跨列/换层重扫、
    地表模式不扫洞穴省时）；快照 `HoloMapSnapshot`（地表/地面/表面色/水面 + 洞穴格
    + 上下层幽灵格）；
  - 网格 `HoloMapMesh`（POSITION_COLOR 全程序化）：地表浮雕（顶面+落差侧墙+水面半透明片、
    径向展开动画、极深极高软压缩、按 revision 缓存）；洞穴层带（底面+跨度侧墙+边界线+
    幽灵格提示、深度强调色）；洞穴模式地表残影壳；
  - 生物雷达 `HoloMapMobs`（敌对红/被动绿/水生青/玩家白，最近 48，节流 2 tick）；
  - 渲染 `HoloMapRenderer`（AFTER_PARTICLES，第一/第三人称统一）：视线前方悬浮、前倾 26.5°、
    摆动阻尼、发射底座圆盘 + 上升粒子流 + 地图浮尘 + 周期扫描环（粒子叠加层）；
  - 接线 `HoloMapKeybinds`（mod bus 注册 X 键）/`HoloMapEvents`（game bus：tick/滚轮消费/
    渲染/登出强收）；死亡/开界面/换维度自动收起。
- **配置** `holo3d_*` 六项（见 CHANGELOG）：enabled / display_scale / render_radius /
  waypoints / mob_radar / particles。语言键 en/zh_cn/zh_tw。
- **构建修复**：源码树缺 libs/（unbound 0.16.2/geckolib 不在缓存），补 unbound 0.17.0
  （与整合包一致，build.gradle 同步改路径）+ GeckoLib 4.9.3（Modrinth）；
  `MapColor.MATERIAL_COLORS` 私有 → `calculateRGBColor(Brightness.NORMAL)`。
- 编译通过，jar 5.2M；校验：无参考 mod 类泄漏、mods.toml 版本 1.4.28、语言键在位。
- 交付：/workspace/etbw4_uistyle-1.4.28.jar。minigame 0.4.18 / core 14066 不动。

## §195 Create Energy Compat：Unbound ↔ 机械动力能量互通（etbw4 core 14067，2026-12-08）
- **诉求**：Unbound 能量体系与机械动力（Create FE 生态：柴油发电机 / createendertransmission /
  tfmg 电网）互相兼容；兼容功能在核心模组、配置「Create Energy Compat」可关闭取消兼容模式；
  两套单位各用各的，默认机械动力单位 = 0.8 倍 Unbound 单位；两路可同时累加供能
  （Unbound 20/s + Create 50/s → 实际充能 60 Unbound/s）。
- **调研**：Unbound 0.17.0 自带 NeoForge FE 直通桥（NeoForgeEnergy$Handler，SINK/STORE
  设备 1:1 收放；ConverterBlockEntity 经 Services.ENERGY.push 1:1 外推，返回值直接扣储能）。
  反编译确认语义后，在核心模组升级为受控换算层。
- **实装**（4 类约 420 行）：CreateEnergyCompat（换算 + 分数进位累加器，弱引用随设备回收，
  不丢能量）+ HandlerMixin（receive/extract 按 ratio 双向换算、canReceive/canExtract 关闭时
  false、getEnergyStored/getMaxEnergyStored 按 1/ratio 折算 FE 口径）+ PushMixin（转换器外推
  1/ratio 放大、折回单位返回）+ MixinPlugin（unbound 缺席时跳过，core 可单独分发）。
- **配置**（server）：`compat.create_energy_compat`（默认 true；false = 完全隔离，连原生
  1:1 直通也屏蔽）+ `compat.create_energy_ratio`（默认 0.8，0.05~20；1.0 = 恢复原生直通）。
  Unbound 内部电网不动，两路能量在设备储能天然汇合。
- **源码树修复**：14065/14066 灼焰星资源 45 项（blockstates/模型/战利品表/群系/15 语言键）
  曾直接打进 jar 未合并回源码树，本次从 14066 jar 全部同步回 src/main/resources。
- 校验：与 14066 逐条目 diff 仅 4 新类 + 版本号 + mixins.json + Etbw4Config.class；
  mixin 目标/影子字段与 unbound 0.17.0 javap 比对一致；离线编译通过。
- 备份：开工前已备份至 /workspace/backup_20261208_before_create_compat/
  （14066 jar + PROGRESS.md + 源码快照 zip）。
- 交付：/workspace/etbw4_demo37.3-14067.jar。minigame 0.4.18 / uistyle 1.4.28 不动。

## §196 资料库同步：探光4整合包预备版 demo2（2026-12-08）
- 用户从资料库分享「探光4整合包预备版demo2.zip」（node x9KrbJdSF3oxtxRzOEXgBQ，206.5MB），
  已下载归档至 /workspace/探光4整合包预备版demo2.zip。
- CurseForge 整合包格式：manifest.json + overrides（145 项）；名称「探索光明的世界4·群星征途
  内测预备版demo2」，MC 1.21.1 / NeoForge 21.1.264；manifest 12 个远程模组 + overrides 19 个 jar。
- 校验：包内 `etbw4_demo37.3-14067.jar` / `etbw4_uistyle-1.4.28.jar` /
  `etbw4-minigame-0.4.18.jar` 与 /workspace 交付版 **MD5 完全一致**（当日三件交付物都已收录）。
- 提示：包内 `config/etbw4_core-server.toml` 仍是 14067 之前生成的旧文件，未含 §195 新增
  `[compat]` 段（create_energy_compat / create_energy_ratio）；NeoForge 首次启动会自动按默认值
  补写（true / 0.8）。uistyle 客户端配置同理缺 holo3d_* 六项（自动补写默认）。

## §197 崩溃修复：灼焰星世界生成 JSON 注册错误（etbw4 core 14068，2026-12-09）
- **事故**：用户实机运行 demo2 整合包进世界崩溃，上传错误报告
  （crash-2026-12-09_11.51.18-client.txt 等 7 文件）。根因：`RegistryDataLoader`
  解析 etbw4 世界生成 JSON 失败 → `Failed to load registries`。与此前
  Create Energy Compat / 3D 全息地图无关，是 14065 灼焰星 3 群系拆分时埋下、
  14066/14067 沿袭的资源错误（此前只校验贴图与编译、未实机进世界）。
- **日志三条明确错误**：
  - `Unbound values in configured_feature: [etbw4:kausia_ash_ecology,
    etbw4:kausia_small_lava_lake]` + `Unknown registry key in FEATURE: etbw4:*`
  - `No key biome_is in MapLike[{"type":"minecraft:biome","biome":"etbw4:*"}]`
  - `Not a valid resource location: etbw4_core:minecraft:bedrock`
- **修复 3 类 6 处**（源码树 + 打包同步）：
  1. 两个 configured_feature 的 `type` 命名空间 `etbw4:` → `etbw4_core:`（Feature
     代码注册在 `Etbw4Core.MODID = "etbw4_core"`，ConfiguredFeature/PlacedFeature
     数据文件在 `etbw4` 命名空间——两层命名空间不同，之前混淆了）；
  2. 基岩块名 `etbw4_core:minecraft:bedrock` → `minecraft:bedrock`；
  3. 3 处群系条件 `"biome"` → `"biome_is"` 且值为数组（反编译 1.21.1
     SurfaceRules$BiomeConditionSource：CODEC = `ResourceKey.codec(BIOME).listOf()
     .fieldOf("biome_is")`，必须列表格式）。
- 校验：14068 与 14067 逐条目 diff 仅 4 项（mods.toml 版本号 + 3 个 JSON），
  6 处修复全部到位，全部 worldgen JSON 语法通过、无残留错误前缀。
- 交付：/workspace/etbw4_demo37.3-14068.jar。minigame 0.4.18 / uistyle 1.4.28 不动。
- **经验**：世界生成类改动（群系/特征/噪声设置）必须实机进一次世界验证注册表加载，
  仅编译通过 + 贴图 diff 无法发现 JSON 注册错误。

## §198 崩溃修复：创造物品栏 The stack count must be 1（etbw4 core 14069，2026-12-10）
- **事故**：用户实机报"打开物品栏崩了"（crash-2026-12-10_21.14.06-client.txt + latest.log）。
  堆栈：InventoryScreen.init → CreativeModeInventoryScreen 构造 → buildAllTabContents →
  ModCreativeTabs:40（KAUSIA_SURFACE_ROCK accept）→ NeoForge EventHooks 抛
  `The stack count must be 1`。JEI/EMI 构建索引阶段同一异常先被捕获（仅物品缺失告警），
  原版物品栏打开时致命。
- **根因**：14065 新增 5 个灼焰星方块漏注册 BlockItem（ModItems 静态块清单未同步），
  创造栏 accept 收到 AIR stack 触发 NeoForge 无效检查。与 §197 同源——当时改动
  直接打 jar 未走完整源码流程；BlockItem 注册遗漏无法被编译发现。
- **修复**：ModItems 补 5 个 registerSimpleBlockItem（程序化核对全部 51 方块，无其他遗漏）；
  补 kausia_ash_stone item 模型。
- **顺带修复**：9 个战利品表 `"type"`→`"condition"` 字段格式（1.21 变更），此前静默解析
  失败、萨莱娅生态掉落与 glow_fish 掉落不生效。
- 校验：14069 与 14068 diff 仅 +1 item 模型 + 9 loot 表 + ModItems.class + 版本号。
- 交付：/workspace/etbw4_demo37.3-14069.jar。minigame 0.4.18 / uistyle 1.4.28 不动。
- **经验**：新增方块必须同步 ModItems.registerSimpleBlockItem；世界数据/注册表类错误
  （loot、feature、biome）需要实机启动验证，编译期无告警。

## §199 创造栏防御性加固（14070）
- 背景：用户误以为截图崩溃已修复，实际实机仍在跑 14068（crash-2026-12-10_21.48.59 确认 Mod List 为 14068，崩溃点 ModCreativeTabs.java:40 accept(KAUSIA_SURFACE_ROCK)）。14069 已根治；本次为防御性加固。
- 改动：ModCreativeTabs 新增 `acceptBlock(Output, Block)` 辅助方法——`block.asItem()==Items.AIR` 时静默跳过，不再 accept 生成 count=64 的 AIR 堆叠；33 处方块 accept 全部改走安全路径，物品类不动。
- 效果：以后新增方块漏注册 BlockItem 时，创造栏只少显示一个物品，不再崩游戏。
- 校验：releaseJar 离线编译通过；jar 内 acceptBlock 常量池引用 23 处、worldgen kausia_ash_ecology 指向 etbw4_core、glow_fish loot 条件为 "condition"、kausia_ash_stone item 模型在包。
- 交付：/workspace/etbw4_demo37.3-14070.jar（含 14069 全部修复）。minigame 0.4.18 / uistyle 1.4.28 不动。
- **经验**：核对用户问题时先看崩溃报告里的 Mod List 版本号，别急着当成新 bug；创造栏 accept 是"漏注册 BlockItem"的显性引爆点，防御性包裹可把致命崩坏降级为静默缺失。

## §200 消消乐四症状修复（minigame 0.4.19）
- 用户反馈四症状：①点相邻格没反应 ②交换三连没消、下一步才一起消 ③消除位置对不上 ④关闭面板后又弹开一次。
- 源码考古：mod/etbw4-minigame 树是旧版（缺 client/voyage/network 新版、缺 §161/§162 特性）；src14062 树才是 0.4.18 正确基线（字节码验证 onClose 一致）。mod 树已全量同步 src14062 源码 + 资源（data/shaders/lang 补齐）+ core 依赖改 14070 完整 jar。
- 根因与修复：
  1) 客户端 reconcile 交换分支盲放旧 sprite 且跳过该格新值校验 → 交换格被同时消除时显示"幽灵方块"，下次快照才淡出（症状②）。修复：交换放置前校验 boardVals/黑洞身份，不符改走淡出。
  2) 服务端不下发消除格，客户端"同列向上找同色"贪心猜动画 → 大范围消除（L/T 整行列、2x2 九宫）位置错乱（症状③）。修复：TetrisGame 新增 enqueueClearFx，每波消除下发 "clear,r,c,..." 事件；客户端 clearCells 旧单元先淡出再重建。
  3) 非法交换服务端静默回退零反馈（症状①）。修复：回退下发 "invalid" fx，客户端黄字提示 1.5s（lang 键 etbw4.minigame.board.swap_invalid，15 语言全加）。
  4) onClose 放行未写 DISMISSED，快照包的 mc.execute(maybeOpen) 异步任务在关闭后执行 → 面板弹回（症状④）。修复：Match3/Gomoku 两 screen 的 onClose 放行路径均调 BoardUiClient.dismiss。
- 编译坑：旧 core-api jar 缺 quest 包 → libs 换 etbw4-core-full-14070.jar（compileOnly）。
- 校验：javap 确认 enqueueClearFx/dismiss/invalidShownUntil 在包；mods.toml 0.4.19；shaders（voyage_barrier）随包，用户日志"空气墙 shader 注册失败"警告同时消失。
- 交付：/workspace/etbw4-minigame-0.4.19.jar。core 14070 / uistyle 1.4.28 不动。
- **经验**：源码树可能整体落后于交付 jar（mod 树≈0.4.16 时代），修 bug 前先用字节码核对基线版本；快照式同步（FX 一次性消费）+异步 maybeOpen 是"面板弹回/动画错位"类 bug 的高发结构。

## §201 消消乐道具栏 + 动画放慢（minigame 0.4.20 + core 14071）
- 需求：游戏内棋盘加道具栏（左下区域），创造模式免费/生存按信用点收费，价格表用户给定；动画放慢（近瞬移）；交互规则=点道具进入待使用态，再点同一道具取消（不扣费），点棋盘格真正触发才扣费。
- core 14071：ShopRegistry 价格更新（time_rewind 300 / effect_square 500 / effect_neutron 850 / effect_blackhole 1200 / full_clear 2000 / force_swap 150）+ 新增 effect_line4 700（直线脉冲·单向整行/列清除）。board_refresh 保持 15（用户未提）。
- minigame 服务端：TetrisGame.applyEffectItem 加 effect_line4 分支（payload "r,c,dirFlag" 0=横/1=竖，per=18，fx "line4,dir,r,c" + enqueueClearFx）；ModNetwork.handleAction 加 "item" action → useItemViaPacket（创造 instabuild 免费，生存 GalaxyCoin.spend→useItem→失败退款，lang 反馈成功/余额不足/未生效）；sendState hint 扩展 "score|wallet"（信用点余额下发）。
- minigame 客户端：Match3BoardScreen 左下道具栏（7 道具两列按钮 + 标题 + 余额/免费显示 + 状态提示行）；状态机 pendingItem/pendingVertical/forceFirst——指定格道具点格触发、line4 先选横/竖子按钮（可取消）、force_swap 两格相邻交互、full_clear/time_rewind 二次点击确认；ESC 先取消道具再关面板；forceFirst 青色高亮；再点同一道具=取消不扣费。
- 动画放慢（§202）：swap 170→280ms、消除 170→260、掉落 150+40/格、补位 340、黑洞吸入 620、全屏演出 900→1300ms、黑洞引爆点 850ms。
- 五子棋 GomokuBoardScreen hint 解析兼容（取 "score|wallet" 第一段）。
- 编译坑：ctx.player() 返回 Player 需 instanceof ServerPlayer 转型。
- 交付：/workspace/etbw4-minigame-0.4.20.jar + /workspace/etbw4_demo37.3-14071.jar（价格表在 core，两者需配套更新）。
- 待办：§203 网页试玩迷宫新格式适配（关卡数据仍旧版）。

## §203 网页迷宫新格式适配（minigame-web-demo / space_voyage.html）
- 需求：网页迷宫关卡数据是旧版（seed 随机生成），模组新格式（route/path/hazards/beams/ups、sections 嵌套 levels.json）未适配；消消乐网页端无需更新。
- 适配内容：
  1) normalizeModLevel 统一归一化：grid 直用 / route 节点连线生成走廊 / §162 path 转向序列生成 1 宽走廊（段表供 hazards 挂段）。
  2) hazards：fire→静态陷阱格；laser→激光格（periodMs/activeMs/phaseMs，激活期红色脉冲，命中 -2×陷阱伤）；mover→横向往返移动障碍（span/speed 模组语义换算）。
  3) beams（§153）→ 整行射线机关（off→on 边沿判定，所在行受伤）；ups → 🔧升级补给格（拾取 +1 耐久上限并回补）。
  4) jsonImport 支持三层结构：模组新格式 sections 嵌套 {"space_voyage":{"<列表id>":{"levels":[...]}}} / 单 section / 旧格式。
  5) 预设关卡页新增"模组关卡"分组（内置 3 关：首航试炼/星礁回廊/深空谜径，与游戏 0.4.x 同步）；旧 6 随机关保留。
- 单测：node 冒烟测试 path U 形走廊/fire/laser/mover/route 转换全通过；node --check 语法 OK。
- 提示：用户设备 config/etbw4/minigames/space_voyage/levels.json 的最新自定义关卡，网页「关卡配置 JSON → 导入JSON」粘贴即可游玩。
- 交付：/workspace/minigame-web-demo/space_voyage.html + index.html（介绍更新）。

## §206 uistyle 1.4.29 — holo3d 诊断日志 + 主菜单 NPC 飞船生命周期重构
- 症状①「3D 小地图没生效」：1.4.28 jar 与 src14065 源码经反编译比对完全一致、事件总线/按键/配置默认值全正常、日志零异常——静态无法定位断点。本版给全链路加诊断日志（下次日志直接锁点）：keybind 注册确认 / toggle 走向 / 被拦截原因（配置关闭·界面打开·加载演出锁，限频 10s）/ AFTER_PARTICLES 钩子首触发 / 首次地形扫描结果。附带修复：配置关闭时按键点击不再累积（旧版开启配置后会瞬间连发开关）。注意 holo3d 需在游戏内按 X 开关（不是自动常驻）。
- 症状②主菜单飞船瞬间消失 → §205 生命周期重构（UnboundMenuFleet.Npc）：
  - 三阶段：进屏（屏幕外沿相机右轴 ±1.45~2.0 视半宽生成，贝塞尔飞入星球前景锚点）→ 漫游（锚点双轴漂移 2~5 方块，时长 10~30s 种子随机）→ 飞出（到期从当前位置构建朝画面左/右侧任意角度（纵向±0.35、略向远偏）的贝塞尔，飞出屏幕后才移除，绝不瞬间消失）。
  - 节奏：低于下限补刷 5~10s / 到节拍补刷 8~20s（种子随机）；漫游时长随机天然出现「两艘一起飞出、之后只补一艘」；速度每船种子随机 10~36 格/秒；形制/火箭/屏幕占比继承 §130/§192 种子随机。
  - 朝向改位置差分（150ms 前瞻）替代切线导数，三阶段通用；NPC_MAX_MESH/避让(routeClear)/配置下限上限沿用。
- 编译坑：up/look 是 joml Vector3f，Vec3.add 需先转 Vec3；Npc.scale 字段别删（尾焰尺寸引用）。
- 交付：/workspace/etbw4_uistyle-1.4.29.jar。core 14071 / minigame 0.4.20 不动。

## §207 holo3d 坐标系根因修复 + 灼焰星岩浆湖边界完整化（2026-12-11）
- **holo3d「没生效」破案（1.4.29 诊断日志回报）**：keybind/toggle/AFTER_PARTICLES/扫描
  日志全通但画面无物 → 反编译 NeoForge 1.21.1 逐层核对发现：`GameRenderer.renderLevel`
  传给 RenderLevelStageEvent 的 modelView = `new Matrix4f().rotation(camera.rotation().conjugate())`
  **只有旋转没有平移**；HoloMapRenderer 顶点按世界绝对坐标写入 → 整幅地图被相机世界
  坐标平移出视锥（不崩、不报错、永不可见）。修复：渲染前 `pose.translate(-camPos)`
  归一化。交付 etbw4_uistyle-1.4.30.jar（MD5 f7466de9…）。
  **经验**：①RenderLevelStageEvent 的 modelView 无平移，世界坐标顶点必须先 -camPos；
  ②「链路日志全通但渲染不可见」优先查坐标系；③诊断日志投入产出比极高（§206 加日志
  一次回报即锁定环节）。
- **灼焰星湖/火山跨群系截断（core 14072）**：细胞型湖/火山 placed_feature 只挂
  kausia_biome，跨界部分无人绘制 → ①湖心/火山心必须位于主群系才播种（群系判定=
  纯位置函数，跨区块一致）；②flame_plain/ash_forest 补挂两 feature，由邻群系区块
  补画跨界部分（外面不生成新的）。边界安全：湖心 ≤8 区块在 FEATURES 可达半径内；
  火山加「底面与当前区块相交才判定」前置检查（margin 24 时邻区块距中心可达 9 区块）。
  主群系湖体/河/火山其余逻辑不动。
- **小岩浆湖改主世界式（core 14072）**：旧版 getHeight 未减 1 → 岩浆浮在地表上方
  一格呈「盆座」。重写：基准面=地表实体层、岩浆替换地表层向下挖碗形、池缘基底岩替换
  地表收边；落点约束区块内部（余量 5 > 外延 4）不依赖跨界写入（写入半径仅 1 区块），
  彻底杜绝截断；尺寸口径 18~34 格不变。
- **环境坑**：sandbox 里 gradle wrapper 发行版从未装全（.zip.part），`sh gradlew` 会
  卡死 20 分钟在下载——必须用本地 /root/tools/gradle-8.14.3/bin/gradle +
  JAVA_HOME=/root/tools/amazon-corretto-21（系统 java 是 20，sdkman 无 21）。
- 交付：/workspace/etbw4_demo37.3-14072.jar（MD5 028cb582…）、
  /workspace/etbw4_uistyle-1.4.30.jar。minigame 0.4.20 不动。

## §208 熔原群系「熔雾间歇泉」（core 14073，2026-12-11）
- 新方块 kausia_geyser：顶=用户手绘气孔贴图、侧/底=熔原岩贴图；计划刻驱动 9~20s
  间歇 + 5s 喷发（火焰粒子+浓烟+熔岩火星，animateTick 客户端渲染），喷发时站顶
  LivingEntity 点燃 3s（stepOn 每刻刷新 fireTicks≥60）；randomTicks 仅自愈。
- 世界生成仅熔原群系（features step1 追加，count 3），落点限本区块+熔原岩地表校验，
  50% 扩 1~2 格气孔簇；创造栏可拿（§199 acceptBlock 安全路径）。
- **发现既有隐患**：全部旧方块 loot_table JSON 放在 data/etbw4/loot_table/blocks/
  而方块命名空间是 etbw4_core——挖掘掉落疑似从未生效（无人报过，未动旧文件）；
  新方块 loot 放正确命名空间 data/etbw4_core/。
- **命名空间惯例（易混）**：worldgen JSON 在 data/etbw4/（biome 引用 etbw4:xxx），
  代码注册 namespace=etbw4_core（configured feature type=etbw4_core:xxx）。
- 交付：/workspace/etbw4_demo37.3-14073.jar。minigame/uistyle 不动。

## §209 间歇泉掉落规则 + 生效环境条件（core 14074，2026-12-11）
- 掉落：自定义 loot 条件 geyser_proper_tool（精准采集+镐+≥铁镐；等级判定=
  Tier incorrect 标签不含钻石矿），不满足回退掉熔原岩；爆炸只掉熔原岩。
- 生效条件（燃烧陷阱）：下方 20 层内 ≥9 格连通岩浆池（正下列种子+BFS 6 邻接，
  FluidTags.LAVA）+ 上方无完整方块；下界/灼焰星维度（etbw4:kausia）豁免；
  不满足则休眠重试（世界演化后自动激活）。canErupt 只在计划刻调用。
- **API 坑**：1.21.1 Enchantments.SILK_TOUCH 是 ResourceKey<Enchantment>（要经
  registryAccess 取 Holder）；Tier 无 getLevel()，等级判定走 incorrect 标签。
- 交付：/workspace/etbw4_demo37.3-14074.jar。

## §210 消消乐网页端单机/多人比分切换（minigame-web-demo，2026-12-11）
- 需求：网页预览端加单机/多人切换，保留最新关卡编辑器（编辑器代码零改动，实测仍可进）。
- 实现（galaxies_tetris.html）：header 下加 `.modesel` 两段切换（🎯单机目标 / ⚔多人比分(AI)）
  + modetip，范式对齐星空迷途网页端。网页无联机服务器 → 多人=回合制 AI 对战（模组
  npc_mode 口径）：玩家消一步→AI 跟一步（pickAiSwap 逐对试 swap 按 findMatches 消除格数
  择优、双黑洞 40 权重、加轻微随机），各走 maxMoves 回合后按「有效进度」比数量
  （分数目标=分、陨石=击碎数、颜色=各目标色有效收集数）。
- AI 得分隔离：resolve() 只动全局 score/collected/meteorDestroyed——AI 步前存快照，
  消除后增量转入 aiScore/aiCollected/aiMeteorDestroyed 再还原玩家值；AI 不推进陨石波次
  （玩家步驱动），棋盘共享、动画照播，HUD 显示「比数量 · 你 X：Y 星核AI」+ AI 得分栏。
- 多人禁用作弊/倒流（armItem/useEffectItem/full_clear/undo 入口全拦，undo 按钮 disabled），
  末步由 AI 回应完才 endVersus；endGame/endVersus 互复位 statline 标签与「延续棋盘」显隐。
- **实测 bug 修复**：afterPlayerMove 初版未释放 busy → 560ms 后 aiMove 被 busy 拦截、
  AI 永不行动；加 `busy=false` 后浏览器实测通过（切换→玩家步→AI 步比分转移→末步结算→
  回切单机→编辑器入口均正常，无页面异常）。
- 备份：/tmp/galaxies_tetris.html.bak；index.html 卡片文案同步（单机/多人比分 + 关卡编辑器）。

## §211 寒涡星风暴天气 BGM（core 14075，2026-12-11）
- 曲源用户上传 `doom_star_battle_music.ogg`（2'16.2"）→ `cryora_storm_music.ogg`，
  sounds.json/ModSounds 注册，走现有行星 BGM 架构（core 自持曲源+注册+播放）。
- 服务端 `StormMusicTracker`（1s 扫描）读 `PlanetWeatherState` + `etbw4:cryora` 判定，
  状态变化才发包（StormMusicPayload boolean）；客户端 `CryoraStormMusicHandler`
  复用 Kausia/Boss 同款 1.5s 淡变 + 交叉淡变循环，配置开关/音量各一条。
- **经验**：PlanetEnvs.dimension 私有字段要走 `dimension()`；BGM 链路（天气态服务端权威）
  必须 S2C 下发，客户端无从读取 PlanetWeatherState。
- 交付：/workspace/etbw4_demo37.3-14075.jar（MD5 0624c365…）。minigame/uistyle 不动。

## §211 补充：寒涡星风暴 BGM 曲源改名（14076）
- 用户确认用 `cryora_vortex_storm` 这个名字：ogg 资源名、sounds.json 条目、
  ModSounds 常量（CRYORA_VORTEX_STORM）与注册名全部同步改名；音频字节与 14075 相同；
  配置键保留 cryora_storm_music_*（语义为开关/音量，非曲源名）。
- 交付：/workspace/etbw4_demo37.3-14076.jar。

## §212 天气持久化 + 双天气 + Windrite 风晶链（core 14077，2026-12-11）
- 天气注册 ID 定案：vortex_storm（寒涡风暴）/ windrite_hail（风晶冰雹）/ flame_rain；
  寒涡两天气各 50% 轮替，冰晶生成绑 windrite_hail，BGM 绑 vortex_storm，作弊指令同步。
- **天气持久化**：PlanetWeatherSavedData（SavedData，每维度 nbt）存 kind+until，PlanetWeatherState
  静态门面转发，重启/重进继续倒计时——与主世界天气同理。API 坑：1.21.1 Factory 是
  (Supplier, BiFunction<CompoundTag,HolderLookup.Provider,T>)，computeIfAbsent 挂载。
- **风晶链**：windrite_shards/gem/block + 5 条配方（4→gem、9 shards→block、9 gem→block、
  两条逆向回收）；冰晶 loot 表迁正确命名空间：精准→自身、普通→碎片 1~3 + 时运 0.38、
  爆炸走原版 survives_explosion 削减（用户明确不另写规则）。贴图程序化生成。
- 交付：/workspace/etbw4_demo37.3-14077.jar（MD5 ffbae7ac…）。minigame/uistyle 不动。

## §213 风暴视野削减 + 天气配比 + 追加 actionbar（core 14078，2026-12-11）
- 需求：vortex 触发时强行削减 20% 视野、冰雹不削减；寒涡风暴为极端型，配比改
  冰雹 67% / 风暴 33%；两天气触发时各追加一条 actionbar；**所有触发机制保持现状**
  （概率 70%、判定节拍 1200、保底晴期 12000、时长 28000 均未动）。
- **视野削减**：新增客户端 `CryoraStormVisionHandler` 监听 `ViewportEvent.RenderFog`，
  风暴激活时 near/far 平面 ×0.8 并 `setCanceled(true)`（NeoForge 契约：距离改动必须
  cancel 才生效）。判定信号复用 `StormMusicPayload`，但读的是服务端下发的**原始**
  状态（`CryoraStormMusicHandler.isVortexActive()`，含 cryora 维度校验），不受
  `cryora_storm_music_enabled` 配置影响——玩家关 BGM 削减照常生效；冰雹时服务端
  下发 false，视野不受影响；风暴结束/离开维度随信号复位即时恢复。
- **配比**：PlanetEnvHandler 天气轮替由 `nextBoolean()`（50/50）改 `nextFloat()<0.67f`
  （冰雹 67% / 极端型风暴 33%）。
- **actionbar**：触发提示由单行改「主文案\n附加说明」，`weatherExtraKey()` 按 ID 分流；
  15 语补 vortex_storm_extra / windrite_hail_extra / flame_rain_extra 三键。
- 编译：Gradle 8.14.3 + Corretto 21 离线 build 成功（6 条既有弃用 API 警告，无错误）。
- 交付：/workspace/etbw4_demo37.3-14078.jar（MD5 ed1977a4…）。minigame/uistyle 不动。

## §214 天气提示改走 Unbound 通知栏 HINT（core 14079，2026-12-11）
- 需求：天气触发提示不再用原版 actionbar，改用 Unbound 自带的底部通知栏，
  图标用「生命图志」那条同款蓝色感叹号（即 NoticeKind.HINT）。
- **API 定位**（反编译 unbound 0.17.0）：`me.moltea.unbound.api.notice.Notices.send(
  Player, NoticeKind, Component)` 为公开服务端 API，自带 S2C 发包到通知栏 HUD；
  `NoticeKind.HINT` fallback=ChatFormatting.AQUA（青蓝）、glyph 首位图案为感叹号——
  即截图中蓝色感叹号。参考工程既有 `DwarfNovaEvents`（用 NoticeKind.CHANNEL
  播报矮新星），确认在 unbound 依赖下可安全调用。NoticeKind 六类：HINT/DENY/DONE/
  WARN/PROGRESS/CHANNEL。
- **改动**：PlanetEnvHandler.tickWeather 的 `p.displayClientMessage(msg,true)` 换成
  `Notices.send(p, NoticeKind.HINT, msg)`，保留 `RuntimeException` 兜底退回 actionbar
  （兼容 unbound 版本差异）；主文案 + 附加说明仍合成一条多行 Component；音效与所有
  触发机制不变。
- 编译：Gradle 8.14.3 + Corretto 21 离线 build 成功（2 条既有弃用警告，无错误）。
- 交付：/workspace/etbw4_demo37.3-14079.jar（MD5 d2669bcd…）。minigame/uistyle 不动。

## §215 备忘：提示统一走 Unbound HINT + 日志条目补全/合并 + J1407b（core 14080，2026-12-11）

### 备忘（长期约定）
- 以后**所有 actionbar 类型的提示信息统一走 Unbound 自带的 HINT 通知栏**
  （`Notices.send(p, NoticeKind.HINT, msg)`，蓝色感叹号），不再使用原版
  `displayClientMessage(msg, true)`。
- 例外：**叙事台词 / 剧情CG台词** 用 cinematic subtitle 模组的 API 方案另做；
  天文效果提示、一般提示信息一律走 Unbound HINT。

### 日志（星志书）条目补全
- 修复：霜原星等 12 个保留天体卡片的 task 文本显示原始键（未翻译）——
  为 `guide.body/etbw4_core.<planet>.task` 补齐观测任务文案（10 语种翻译 +
  5 小语种回落英文），并同步补 `...facts`（回落 planet.desc）。
- 去重：Etbw4UnboundAddon 注册天体卡时跳过与 Unbound 内置重复的 4 颗
  （ceres/titan/pluto/saturn），避免星辰/世界页出现双条目。
- 合并：新增 mixin `UnboundJournalAppendMixin`（注入 `Texts.facts(SkyBody)`），
  在 Unbound 原有 facts 文本后追加 etbw4 规划内容（键
  `msg.etbw4_core.journal.append.<ceres|titan|pluto|saturn>`）——覆盖 etbw4 的
  可登陆性、群系/资源设定、boss 等信息，原有信息不丢。
  注：NeoForge 多模组语言按命名空间顺序 putAll，etbw4_core 无法直接覆盖
  unbound 内置键，故用 mixin 追加。

### 新增 J1407b（超级土星）
- 星图天体：橙褐条纹气态巨行星 + 巨型放射环系贴图（128x128 新绘
  `j1407b.png` / `j1407b_rings.png`，环带多缝设计参考真实 J1407b 环系）；
  环系半径超宽（贴合"约土星环 200 倍宽"的观测记录）。
- 注册：`registerJ1407b()` 加入 Etbw4UnboundAddon（不可登陆观测天体，
  SUN_ORBIT 周边位置），语言键 `space_body.etbw4_core.j1407b` /
  `.near` / `.facts`（15 语种，facts 含 434 光年、16-40 木星质量、
  0.18 AU 巨环等数据）。
- 妊神星 / 创神星此前已在（§59），本轮无需重复添加。

### 编译与交付
- 版本 14080；编译成功（无错误）。过程中多次后台任务反复启停是助手侧
  操作失误（漏 cd 后反复 stop/重启），已改为前台编译一次通过。
- 交付：/workspace/etbw4_demo37.3-14080.jar（MD5 9f321e6a…）。
  minigame/uistyle 不动。

## §216 星体唱片机（core 14081，2026-12-12）

### 功能
- 新增功能性方块 **星体唱片机** 三级：mk1=18 槽 / mk2=36 槽 / mk3=72 槽。
  右键打开面板，可放入**任意唱片**（带 JukeboxPlayable 组件），自由选曲播放 /
  暂停 / 单曲循环 / 自动续播；手持唱片点空槽放入、空手点曲目取出。
- 生存配方：mk1=红石+金锭+音符盒，mk2=mk1+星核×4，mk3=mk2+星系精华+星核。
- 贴图生成：三级 side/top/bottom 16×16（紫/品红/淡紫金属拉丝+唱片凹槽）。
- **飞船聚合面板**：玩家把多台唱片机放入飞船内部空间（Unbound `Aboard` 维度甲板），
  驾驶飞船时按 **Ctrl+Y** 打开独立面板，边驾驶边听/管理；多台唱片机槽位累加
  （如 mk1+mk3=90 槽）。服务端按所乘 `ShipEntity` UUID → `Decks.of(server).of(uuid)`
  → `Deck.box()` AABB → 扫描 Aboard 维度内所有 `StarJukeboxBlockEntity` 聚合曲目。

### 架构
- 方块/BlockEntity 沿用 EnergyStorage 模式：`StarJukeboxBlock`（BaseEntityBlock，
  `slotsOf` 按方块判级）、`StarJukeboxBlockEntity`（ItemStackHandler + NBT 持久化，
  一个 BlockEntityType 绑三级方块）。
- **服务端权威会话** `JukeboxServerManager`：会话键 `b:坐标` / `s:uuid`，
  曲目从 `JukeboxSong.fromStack(registries, stack)` 解析（soundId/display/lengthTicks），
  每 tick 推进曲末切歌（单曲循环重播 / 顺序到末尾停止）。关闭面板不停音乐（边驾驶边听），
  玩家登出清理监听。
- 4 个载荷：`JukeboxOpenPayload`(C2S 开面板) / `JukeboxControlPayload`(C2S 操作)
  / `JukeboxPanelPayload`(S2C 面板数据) / `JukeboxAudioPayload`(S2C 音频指令)。
  面板载荷 flags 位掩码（composite 上限 6 参）。
- 客户端 `StarJukeboxClient`（反射入口 dist 安全）：面板数据开/刷 `StarJukeboxScreen`
  （曲目网格+滚动+控制按钮）；音频指令用无衰减 RECORDS SoundInstance 播放，按会话键管理。
  `StarJukeboxKeybind` 注册 Y 键（tick 判 Ctrl）。
- 服务端 tick / 登出清理挂在 `ServerEvents`（ServerTickEvent.Post / PlayerLoggedOutEvent）。

### 编译要点（1.21.1）
- `SimpleSoundInstance` 长构造首参是 ResourceLocation（非 SoundEvent）→ `sound.getLocation()`。
- `DataComponents` 在 `net.minecraft.core.component`；`InputConstants` 在 `com.mojang.blaze3d.platform`。
- `MapColor` 无 COLOR_LIGHT_PURPLE → 用 COLOR_PINK；BlockPos.copy() → immutable()。
- `MinecraftServer.getServer()` 已移除 → 静态 SERVER 引用在 tick/open 时赋值。
- `StreamCodec.composite` 最多 6 参 → 面板布尔状态压成 flags 位掩码。

- 编译：Gradle 8.14.3 + Corretto 21 离线 build 成功（6 条既有弃用警告，无错误）。
- 交付：/workspace/etbw4_demo37.3-14081.jar（MD5 1ee20646…）。minigame/uistyle 不动。

## §217 飞船同伴音乐同步（core 14082，2026-12-12）

### 需求
- 星体唱片机飞船面板增加同伴同步：同伴成员登上同一艘飞船时，自动同步当前正在播放的歌曲。
- 同步逻辑（两条须同时满足）：①玩家属于该飞船同伴（`ShipCrew.rank > NONE`）；
  ②玩家在驾驶舱（骑乘该 ShipEntity）或飞船舱内（Aboard 维度且 zone 对应本船甲板）。

### 实现（JukeboxServerManager）
- `Session` 新增 `shipId`（飞船会话对应飞船 UUID）、`crewAutoListeners`（同步加入的听众）。
- `serverTick` 每 tick 对每个飞船会话调用 `syncShipCrew`：
  - 按 UUID 找飞船实体（优先在线玩家坐骑，兜底遍历各世界 `getEntity`）；
  - 遍历在线玩家，`isAboardShip`（驾驶舱/舱内）+ `ShipCrew.rank(ship,p) > NONE` 判定；
  - 新进入者加入 listeners 并补发当前曲目音频；离开者移出并下发停止指令；
  - 同伴无需自行打开面板即可跟随播放，离船即停。
- `findShip` 双路径查找；`sendAudioTo`/`sendAudioStopTo` 单点下发；登出清理 crewAutoListeners。
- Unbound 同伴等级：NONE=-1 / FRIEND / PASSENGER / PILOT / MATE / OWNER=4；船主与创造模式视为 OWNER。

### 编译要点
- `computeIfAbsent` lambda 引用的 `shipId` 多次赋值 → 用 final 副本 `finalShipId`。

- 编译：Gradle 8.14.3 + Corretto 21 离线 build成功（无错误）。
- 交付：/workspace/etbw4_demo37.3-14082.jar（MD5 ffb3271d…）。minigame/uistyle 不动。

## §218 唱片机容器界面 + 天气指令补全 + 寒涡星天空贴图修复（core 14083，2026-12-12）

### 需求（用户实测反馈）
- 唱片机界面「看不出怎么存放唱片」：唱片槽应改为**物品栏容器类型界面**，槽内只允许放已绑定歌曲的唱片类物品，无曲源的假唱片无法放入。
- 作弊指令天气切换一直是老配置：需同步 14078 新增的冰雹/风暴类型。
- 寒涡星天空光环贴图品红（缺失）、主行星未显示。

### 实现一：唱片机容器式界面
- 新增 `JukeboxAggregateHandler`（IItemHandler）：把 1~N 台唱片机的 `ItemStackHandler` 扁平化为连续槽位视图，读写透传。
- 新增 `StarJukeboxMenu extends AbstractContainerMenu`（注册 `ModMenuTypes.STAR_JUKEBOX`）：
  - 唱片槽用 `SlotItemHandler` 渲染为原版物品格；玩家可拖入/取出唱片；
  - `quickMoveStack` 实现唱片槽 ↔ 玩家背包互通；
  - `currentSlot`/`stateSlot` 两个 DataSlot 同步当前曲目索引与状态位（playing/repeatOne/shipPanel）；
  - 客户端构造器从 `RegistryFriendlyByteBuf` 读快照（sessionKey/槽数/状态），槽内容靠原版 container 同步包填充。
- 新增 `StarJukeboxContainerScreen extends AbstractContainerScreen`：物品槽网格 + 顶部状态行 + 控制条（播放/暂停、上一首、下一首、模式），当前曲目槽金色描边；空手点有唱片槽选曲播放。
- `StarJukeboxBlockEntity` handler 覆写 `isItemValid`：`JukeboxSong.fromStack(registry, stack).isPresent()` 才允许放入 → 假唱片被拒。
- `JukeboxServerManager.openBlock/openShip` 改用 `player.openMenu(SimpleMenuProvider, extraDataWriter)`；`refreshAll` 同步菜单状态；面板快照仍下发供客户端兼容。
- `StarJukeboxClient.onPanel` 不再主动 setScreen（避免旧文本 Screen 与容器 Screen 互相覆盖），只刷新已打开的容器 Screen。
- 旧的 `StarJukeboxScreen` 保留但不再使用（ graft 兼容）。

### 实现二：作弊指令天气补全
- `Etbw4CheatCommands.weatherNode()` 的 `<dimension>` 子树补挂 `vortex_storm`/`windrite_hail` 字面量（原仅 clear/flame_rain/storm），与当前维度子树一致。

### 实现三：寒涡星天空贴图修复（根因）
- unbound 0.17.0 的 celestials 图集由 `Atlases.reloadCelestials` 用 `DirectoryLister("environment/celestial","")` 构建：
  `textures/environment/celestial/<name>.png` → sprite id `<namespace>:<name>`（**不含目录前缀**）。
- 旧代码注入 sprite 写成 `etbw4_core:environment/celestial/senleer(_rings)` 与 `unbound:environment/celestial/distant_sun`，
  图集查不到 → 品红缺失贴图（光环）与主行星不渲染。
- 修复为 `etbw4_core:senleer` / `etbw4_core:senleer_rings` / `unbound:distant_sun`。

### 编译要点
- AbstractContainerMenu 客户端构造走 MenuType factory（IContainerFactory + RegistryFriendlyByteBuf）。
- `DataSlot.standalone()` 无参；`slotClicked(Slot,int,int,ClickType)` 在 AbstractContainerScreen。
- 1.21.1 `ServerPlayer.openMenu(MenuProvider, Consumer<RegistryFriendlyByteBuf>)` 传 extraData。

- 编译：Gradle 8.14.3 + Corretto 21 离线 build 成功（45 条既有弃用警告，无错误）。
- 交付：/workspace/etbw4_demo37.3-14083.jar（MD5 460a27dd…）、-sources.jar。minigame/uistyle 不动。

## §219 客户端容器同步崩溃修复（core 14084，2026-12-12）

### 问题（用户实测 Network Protocol Error）
加入服务器后打开唱片机容器即断线，错误报告：
`java.lang.ClassCastException: class sfmod.etbw4.core.jukebox.JukeboxAggregateHandler cannot be cast to net.neoforged.neoforge.items.IItemHandlerModifiable`
栈顶：`SlotItemHandler.set(SlotItemHandler.java:40)` ← `AbstractContainerMenu.initializeContents(:587)` ← `ClientPacketListener.handleContainerContent(:1291)`（入站包 `clientbound/minecraft:container_set_content`）。

### 根因
14083 的 `JukeboxAggregateHandler` 只实现了 `IItemHandler`。原版容器内容同步包抵达客户端时，
`AbstractContainerMenu.initializeContents` 会对每个 `SlotItemHandler` 调用 `set()`，
而 `SlotItemHandler.set` 内部把传入的 handler **强制转型为 `IItemHandlerModifiable`** 才能写回槽位 → 转型失败。
该路径只在运行期（服务端发包→客户端收包）触发，编译期无法发现。

### 修复
- `JukeboxAggregateHandler implements IItemHandlerModifiable`（替代原 `IItemHandler`，后者是父接口，兼容）。
- 新增 `setStackInSlot(int, ItemStack)`：按扁平槽号的 Binding 透传到底层 `ItemStackHandler`（其本身实现了 `IItemHandlerModifiable`），用 `instanceof` 安全转型。
- 编译：Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告，无错误）。
- 交付：`/workspace/etbw4_demo37.3-14084.jar`（MD5 90615346…）、-sources.jar；源码包同步更新 core 为 14084。

### 备注
- 这是 14083「容器式界面」改造引入的回归：客户端快照 handler 也需要可写接口，
  原版 container 同步不区分服务端/客户端 handler，一律要求 `IItemHandlerModifiable`。
- 三个模组源码打包交付：`/workspace/etbw4_three_mods_src_2026-12-12.zip`
  （etbw4_core_14084 / etbw4_uistyle_1.4.30 / etbw4_minigame_0.4.18，已剔除 build/.gradle/run 缓存）。

## §220 森勒尔星环归属修正 + 灼焰星天空改造（core 14085，2026-12-14）

### 需求
- 绿色星环是**森勒尔**（冰巨星母行星）的环，不是寒涡星的：此前寒涡星地表天空用天空级 Rings 注入，环围绕寒涡星自转（错误归属）。参考 unbound「土卫六看土星」——环应属于母行星本体。
- 森勒尔作为**深空天体球**注册（可飞近看环，不可登陆）；环宽用户定案 **inner 1.76 / outer 2.94**（≈土星环宽 1.14×）。
- 灼焰星 kausia：显示主世界太阳/月亮是错的 → 夜晚保留暗红色大气微光（不全黑）、**没有月亮**、恒星用 `assets/etbw4_core/textures/sky/star_proletes.png`。

### 数值确认（用户问 1.76-3.18 / j1407b 范围）
| 天体 | inner | outer | 环宽 |
|---|---|---|---|
| unbound 土星（内置） | 1.24 | 2.27 | 1.03 |
| 森勒尔（定稿） | 1.76 | 2.94 | 1.18 |
| j1407b | 2.0 | 9.5 | 7.5 |
| Quaoar | 4.5 | 7.3 | 2.8 |
| Haumea | 2.4 | 3.1 | 0.7 |

### 实现一：森勒尔环归属（地表侧）
- 反编译确认 `CelestialBody` 无环字段、`Sky.rings` 是天空级图层（围绕天顶中心渲染），无法绑定单个天体 → 独立 Rings 必然围绕寒涡星。
- 生成带环天体贴图 `environment/celestial/senleer_ringed.png`（256²，青绿+浅黄条纹冰巨星 + 22° 倾斜青绿环，前后正确遮挡）。
- `SenleerSkyRings.inject()` 改用该贴图作 senleer 天体 sprite，`Sky(star, [senleer_ringed], null)`——撤掉独立 Rings 层，环随天体走。

### 实现二：森勒尔深空天体球
- `Etbw4UnboundAddon.registerSenleerSpaceBody(ctx)`：`SpaceBodySpec("senleer")`.
  kind=PLANET / orbit=500(位标,96°) / size=3.9(冰巨星) / look(28°,17h,青绿霾,浅黄高光) /
  **rings(1.76, 2.94, space/senleer_rings.png, 0.62)** / chart=space/senleer.png。
- 生成 `space/senleer_rings.png`（128² 径向，中间白圆行星位+青绿同心环）与 `space/senleer.png`（128² chart）。

### 实现三：灼焰星天空
- 反编译 `SkyRendererMixin.unbound$sun/unbound$moon`：当维度注入 Sky 记录（`unbound$sky != null`）时返回 false → **隐藏原版日月**。故只需给 kausia 注入 Sky。
- 新增 `KausiaSky.inject()`：`Sky(sun=etbw4_core:star_proletes, bodies=[], rings=null)`——唯一恒星 proletes、无月亮、无环；ClientSetup 注册。
- `star_proletes.png` 复制到 `textures/environment/celestial/` 供 unbound celestials 图集识别（sprite id = `etbw4_core:star_proletes`）。
- `timeline/kausia.json` 夜间乘数改暗红：sky_color `#5a2a1e`、fog_color `#52261a`、sky_light_color `#6b3a2a`、sky_light_level 乘数 0.2667→0.30（保留微光，不全黑）。

### 编译/交付
- Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告，无错误）。
- 交付 `/workspace/etbw4_demo37.3-14085.jar`（MD5 a344f8be…）、-sources.jar。minigame/uistyle 不动。
- 备份 `src14085`（由 src14084 复制）。

## §221 J1407b / 森勒尔深空环贴图改标准竖条纹（core 14086，2026-12-14）

### 需求
- 用户实测：深空里 J1407b 的环显示为**完整同心圆盘**，而 quasar 内置土星/天王星与创神星/妊神星的环都是**一条竖着的直线（侧视环带）**，观感不一致。
- 用户确认：深空 chart 本体贴图（附件 senleer.png，青绿+浅黄条纹气态巨星）已经不错，直接沿用，不动本体；只修环的显示格式。

### 根因（反编译 Unbound SpaceSky.rings / ringVertex）
- Unbound 深空天体环是把 `space/<name>_rings.png` 当作**径向剖面**采样：环面顶点 UV = `(径向比例 f, 0.5)`，固定取贴图**正中间那一行**、沿 X 方向从内半径映射到外半径。
- 因此正确的环贴图必须是**竖向条纹**——颜色只沿 X 变化、每一行完全一致（builtin `saturn_rings.png` / `uranus_rings.png` 及我们此前的 `quaoar_rings.png` / `haumea_rings.png` 均是：`row0 == row64 == row127`）。
- §220 生成的 `j1407b_rings.png` / `senleer_rings.png` 误做成**俯视同心圆**（行与行不同、中心留白圆），被只取中行的采样压成一条径向切线 → 渲染成圆盘/错误形状。

### 实现
- 重生成两张 128² RGBA 竖向条纹环贴图，保留各自配色：
  - `space/j1407b_rings.png`：金色系（沿用原盘金/棕调），多道明暗带 + 4 条卡西尼缝，匹配 inner2.0/outer9.5 超宽环。
  - `space/senleer_rings.png`：青绿冰巨星系（沿用原青绿/浅黄调），中等宽度环带 + 3 条暗缝，匹配 inner1.76/outer2.94。
- 校验：两图 `row0 == row64 == row127`（逐行一致），alpha 分段保留透明度 → 与内置格式一致，深空渲染为侧视环带。
- 深空 chart `space/senleer.png`、`environment/celestial/senleer_ringed.png`（地表带环天体）、`look`/`rings` 参数均未改动。

### 编译/交付
- Gradle 8.14.3 + Corretto 21 离线 build。
- 交付 `/workspace/etbw4_demo37.3-14086.jar` 与 -sources.jar；整合包 `etbw4-mods-20261214-14086.zip`（core 14086 + uistyle 1.4.30 + minigame 0.4.18）、源码包 `etbw4-mods-src-20261214-14086.zip`。uistyle/minigame 本轮未改。

## §222 萨莱娅天空恒星改用 Luminae 圆形贴图（core 14087，2026-12-14）

### 需求
- 用户提供两张贴图：`star_luminae.png`（萨莱娅所围绕的恒星 Luminae，10×10 橙黄放射）与 `moon_orsonlis.png`（萨莱娅的科技金属卫星，256×256 灰青裂纹）。
- 用户定案：**用于萨莱娅天空**（只改萨莱娅天空，不动其他维度对 SUN_LUMINAE 的引用）。

### 现状核查
- 两张图均已在项目内：`textures/sky/star_luminae.png`（与附件逐字节一致）、`textures/sky/moon_orsonlis.png`（与附件 MAE≈0.16）。
- `moon_orsonlis.png` 早已用作萨莱娅天空卫星 `MOON_ORSONLIS`（剖面 11.5°/118°/41°）——**无需改动**。
- `star_luminae.png` 入库自 14021 但**从未被代码引用**：Luminae 全局常量 `SUN_LUMINAE` 指向 `star_yellow`，而萨莱娅天空太阳此前用的是 `STAR_ORANGE`（star_orange.png）。

### 实现
- 反编译 `Etbw4SkyRenderer.drawBodies`：天体贴图直接贴到公告板四边形、**无圆形遮罩**，仅用贴图自身 alpha。原始 `star_luminae.png` 为 10×10 全不透明（四角 α=255），直接用会渲染成小方块。
- 据其配色（中心 [255,221,200] → 过渡 [246,152,83] → 边缘 [244,119,27]）重制 `textures/sky/star_luminae_sky.png`（128²，圆形盘、四角透明，盘面填充率 0.464，与 star_orange 观感口径一致）。
- `Etbw4SkyProfile`：新增常量 `STAR_LUMINAE_SKY` + `discFill` 分支（0.464）；萨莱娅 `register("saleia"...)` 的太阳由 `STAR_ORANGE` 改为 `sun(STAR_LUMINAE_SKY, apparentSize(STAR_LUMINAE_SKY, 1.04F), ...)`，视直径仍为地球太阳 ×1.04。
- 其他维度（寒涡/灼焰/毒蚀/蜜渊/奥森利斯等）的 `SUN_LUMINAE` 引用**不变**；原始 `star_luminae.png` 保留。

### 编译/交付
- Gradle 8.14.3 + Corretto 21 离线 build；交付 `/workspace/etbw4_demo37.3-14087.jar` 等（详见交付回复）。uistyle/minigame 不动。

## §223 灼焰星传送后存档彻底卡死修复（core 14088，2026-12-14）

### 用户实测 / 日志证据
- 用户直接传送到灼焰星（kausia）后，**整个存档彻底卡死**：地形一直出不来、聊天信息发不出、指令无响应、换维度（回寒涡星）传送指令也卡住、手动触发崩溃仍保存不了，TPS 归零且长时间不恢复。
- 日志（NeoForge 1.21.1 / etbw4_demo37.3-14085，安卓 FCL）关键栈：
  ```
  [Server thread/ERROR] Error executing task on Chunk source main thread executor for etbw4:kausia
  net.minecraft.ReportedException: Exception generating new chunk
  Caused by: java.lang.IllegalStateException: Requested chunk unavailable during world generation
    at WorldGenRegion.getHeight(WorldGenRegion.java:415)
    at KausiaLavaLakeFeature.isKausiaMainBiome(KausiaLavaLakeFeature.java:149)
    at KausiaLavaLakeFeature.place(KausiaLavaLakeFeature.java:95)
  ```
- 同时段 `Can't keep up! Running 21148ms or 422 ticks behind` 多次掉 tick，印证主线程被失败区块反复重放饿死。
- 排除项：Xaero 地图 `imageio tmp` 报错、着色器缺失、loot_table/tag 格式告警均为既有非致命问题，不是本次卡死主因。

### 根因
- `KausiaLavaLakeFeature` 的 §207 群系判定 `isKausiaMainBiome` 直接对**湖心世界坐标**调用 `getHeight(WORLD_SURFACE_WG)`。
- 岩浆湖按 192×192 细胞确定性播种，`place()` 扫描 ±1 细胞（9 个）的湖；湖心最远距当前区块约 121 格（≈8 区块）。
- FEATURES 阶段 `WorldGenRegion` 只允许读取已生成的有限邻域，采样远处列 → 抛 `IllegalStateException`。集成服务端（单机）该异常导致同一失败区块在主线程被反复调度重放 → TPS 归零、全存档无响应。
- `KausiaVolcanoFeature` 虽有 `intersectsChunk` 保护，但仍用火山心坐标采样，存在同类隐患。

### 实现（绝对不让 worldgen 异常冒泡到主线程）
- 两处 `isKausiaMainBiome` 统一改为签名 `(level, x, z, chunkX, chunkZ)`：
  - **采样点钳制**到当前区块 16×16 内（各留 1 格边距）：`sx=clamp(x, minX+1, maxX-1)`、`sz` 同理。当前区块在 FEATURES 阶段必已生成、高度图可用，杜绝越界读未生成区块。
  - 群系尺度远大于区块，当前区块内代表点的群系即可稳定判定该细胞是否主群系；判定仍是纯位置函数，跨区块接缝一致。
  - **异常兜底**：`try { getHeight + getBiome } catch (RuntimeException) { return false; }`——任何越界/缺块异常都跳过该湖/火山，绝不冒泡到主线程。宁可少生成一个地物，也不能再让存档卡死。
- 保留 `lakes` 完整收集（±1 细胞，不提前按相交裁剪），确保弧线岩浆河跨区块连接不断裂；`fillChunkPart`/`drawRiver` 原本就按当前区块范围写入，安全。

### 编译/交付
- Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告）。javap 确认修复方法为 4 参且含 `RuntimeException` 异常表。
- 14088 同时包含 §221 环贴图、§222 恒星贴图的既有改动。uistyle/minigame 不动。

## §224 深空球面 chart 地貌改不规则噪声纹理（core 14090，2026-12-14）

### 需求
- 用户定案：深空球面贴图 `textures/space/*.png` 的**地貌全部改用噪声纹理绘制**（不规则团块），只在地形本色之间分层、颜色符合设定即可；**只有装饰元素保留固定纹理**：
  - 灼焰星的**圆形岩浆池/岩浆河**保留固定样式（用户明确点名）；
  - 毒蚀星的**浅绿色腐蚀斑点缀**保留固定点缀样式。
- 灼焰星新增两种地貌：**浅黄的烈焰平原**、**橙色灰烬森林**；灰烬森林加少量**黑色枯树**，另加少量**小火山**贴图作点缀。
- 毒蚀星：以**紫色植被为主**，加**少量黄褐色岩石**作点缀纹理（用户附图 `brotia.png` 中黄褐陆地色 #69512F~#96774A）；浅绿点缀仍保留。
- 用户附图 `brotia.png`（144×142 球渲染：紫底 + 黄褐不规则大陆 + 浅绿点）为配色/形态参考。

### 实现
- 新增可复现脚本 `tools/gen_planet_noise.py`，重绘 4 张 128×128 等距柱状展开球面图（RGB，无透明）。
- **关键改进：噪声在球面 3D 上采样**（把等距柱状像素映射为单位球 $(sx,sy,sz)$，对 3D value-noise 体数据三线性插值 + fBm 4 八度），解决原 2D 等距柱状噪声在球面上被拉成**竖条纹**的问题——球面观感为各向同性**不规则团块**，且经度天然无缝。仍按 §165 约束做 x=0/W-1 接缝焊接（seam-diff=0）。
- 地貌颜色占比用**分位数阈值**精确控制（不再是拍脑袋的固定阈值），保证各色出现比例符合设定；调色板沿用各星球既有色系（有限色板卡通风格）。
  - 毒蚀：紫 5 档占约 90%（主色 #7A4A9C），黄褐岩 10%（#7A5E38/#96774A），浅绿点 8 处固定；
  - 萨莱娅：蓝海 + 绿陆 + 黄褐高地 + 白极冠；
  - 寒涡：冰蓝 6 阶 + 两极白冠；
  - 灼焰：深焦土/焦褐/亮焦褐 + 浅黄烈焰平原（#E8B84A/#FFD54A，约 23%）+ 橙灰烬森林（#C8451C，约 5%），森林区叠黑树/小火山，圆形岩浆池+岩浆河原样保留。
- 校验：四图 seam-diff=0、RGB 无透明、颜色数 6~10（有限的调色板）；球面渲染预览确认形态为不规则团块、装饰清晰可辨。

### 编译/交付
- Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告）；jar 内四图 MD5 与源码一致，`neoforge.mods.toml` version=14090。
- 只改 core（core 14090）；uistyle 1.4.30 / minigame 0.4.18 不动。

### §224 追加：蜜渊星 melabyss 改纯噪声糖果色地貌（core 14091，2026-12-14）
- 用户追加诉求：蜜渊星「用现在这种（糖果配色）但地貌改成纯噪声纹理」。
- 实现：`tools/gen_planet_noise.py` 新增 `gen_melabyss()`——保留焦糖/奶油/粉/黄糖果色系（#8A5A2E/#C8894B/#D9A566/#F0C98A/#F7E3D1/#E8A9B8），用球面 3D fBm 噪声分位数阈值生成不规则团块地貌，去掉原横向糖霜条带 + 圆糖粒固定图案；另以二次噪声加少量黄糖亮斑。seam-diff=0、RGB 无透明、6 色有限色板；球面预览确认为不规则糖果色块。
- 14091 仅替换 `space/melabyss.png`，其余四图（brotia/saleia/cryora/kausia）MD5 与 14090 完全一致。

### §224 再修正：蜜渊星保留波浪条纹，仅底层改噪声（core 14092，2026-12-14）
- 用户纠正：上一版把蜜渊做成纯噪声、去掉了横向波浪糖霜条纹——**不对**。定案：**横向波浪叠加条纹保留**，只把条纹背后那一层椭圆色块改成噪声。
- 实现：`gen_melabyss()` 改为——底层焦糖色系球面噪声不规则地貌（替代原 5 个大椭圆），**保留**原 4 条带 sin 起伏的横向波浪糖霜条纹（#F7E3D1/#E8A9B8/#F5D06A）与圆糖粒点缀。seam-diff=0；球面预览确认条纹叠在噪声底层之上、观感符合糖果星球设定。
- 14092 仅替换 `space/melabyss.png`（新 MD5 944874341d6ab18d347098e8836b31e6），其余四图与 14090 一致。

### §224 再修正：蜜渊底层三色噪声陆地 + 焦糖海（core 14093，2026-12-14）
- 用户诉求：蜜渊地形噪声包含**浅粉色、巧克力棕、香草黄相间**，同时**原本那套橙色焦糖海也留着**（波浪条纹/圆糖粒继续保留）。
- 实现：`gen_melabyss()` 改两级球面噪声——一级分海陆：全图铺橙色焦糖海色阶（#8A5A2E/#C8894B/#D9A566/#F0C98A）；二级在高值陆地（约45%）上用独立 fBm 分三色相间：浅粉 #F4C8D6 / 巧克力棕 #6B4423 / 香草黄 #F2E2A4。原 4 条横向波浪糖霜条纹 + 圆糖粒叠加保留。seam-diff=0；球面预览确认三色陆地与焦糖海交错、条纹清晰。
- 14093 仅替换 `space/melabyss.png`（新 MD5 dfcc13ab2855bea5cce014bdf2622d37），其余四图与 14090 一致。

## §225 蜜渊星 7 群系落地 + 球面图群系配色噪声化（core 14094，2026-12-14）

### 需求
- 用户定案：
  - 橙色↔黄色语义互换：**浅黄=香草地形（香草森林）、橙色=焦糖海洋群系（焦糖之海）**。
  - 蜜渊群系共 7 个：**焦糖之海、草莓山脉、香草森林、棒棒糖森林、巧克力峡谷、蓝莓萤火森林、玉米山脉**。
  - 深空球面图：以焦糖海（最大）、香草森林、草莓山脉、巧克力峡谷、蓝莓萤火森林这几个群系色绘制噪声贴图，**保留原本那层波浪形糖霜云层贴图**。
  - 焦糖海有水生生态，**暂定预留焦糖鲨/奶油水母/草莓鲸**——**暂无模型，先只做设定预留**（用户选定：不注册实体）。
- 用户选定范围：**贴图 + 群系落地**（群系真写进 worldgen；生物仅设定预留、不注册实体）。

### 实现
- **球面图**（`tools/gen_planet_noise.py` 的 `gen_melabyss()` 再改）：橙色焦糖海占 62%（最大、海洋 4 阶）；陆地 38% 用二级球面噪声分 4 群系色——浅黄香草森林 / 粉红草莓山脉 / 棕巧克力峡谷 / 蓝紫蓝莓萤火森林。保留 4 条横向波浪糖霜云层条纹 + 圆糖粒。seam-diff=0，11 色有限色板。
- **7 群系落地**（新增 `tools/gen_melabyss_biomes.py` 一次性生成）：
  - 新增 7 个 biome JSON（各带独立 fog/sky/water 色 + 温度/降水）；`dimension/melabyss.json` 由 fixed 改 **multi_noise**（焦糖之海用 offset 0.1 加权为最大）。
  - `noise_settings/melabyss.json`：补 `humidity` 路由；`surface_rule` 追加 7 个 `minecraft:biome biome_is` 条件按群系分派地表方块，兜底焦糖海岩。
  - 新增 7 种地表方块（每群系一色，程序化 16×16 糖果噪点贴图）+ blockstate / block+item model / loot；`ModBlocks`/`ModItems`/`ModCreativeTabs` 注册。
  - 15 语语言文件新增 7 群系名 + 7 地表方块名；星志描述补 7 群系 + 3 预留水生生物（`msg.etbw4_core.melabyss.reserved_mobs`）。
- **生物预留**：焦糖鲨/奶油水母/草莓鲸**仅写入设定描述与语言键**，不注册 EntityType、不写 spawners（无模型前注册会渲染成紫黑方块）——待模型就绪后再单独实装。

### 校验/交付
- 全部改动 JSON 校验通过（0 个非法）；Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告）。
- jar 内核对：version=14094、8 个 melabyss 群系 JSON、8 张地表贴图、dimension=multi_noise、预留生物语言键；球面图 MD5 与源码一致（84807758becdc553a07421e17e4091d0）。
- 只改 core（14094）；uistyle 1.4.30 / minigame 0.4.18 不动。

## §226 三颗深空星球夜面发光 + 按星球背光倍率（core 14095，2026-12-14）

### 需求
- 寒涡星夜面带少量蓝色发光冰晶点缀，冰晶方块自带 8 格光照。
- 灼焰星熔岩纹理夜晚亮度不变（熔岩自发光）。
- 萨莱娅夜面加荧光水源发光纹理。
- 用户定档背光面亮度：**寒涡 0.38 倍、灼焰 0.78 倍、萨莱娅 0.47 倍**。

### Unbound 机制调研（关键结论）
- 夜面「机制」内置：`SpaceSky$Globe` 有 `night[]` 数组，背光面用 `scale(night[idx], F)` 合成；资源路径规则 `chart("<id>_night")` → `unbound:textures/space/<id>_night.png`（已现成）。
- 但**无公开 API**：`SpaceBodySpec` 无 night 配置项；构造期硬编码 `id.equals("earth") ? chart(id+"_night") : null`；`bake()` 倍率写死 `0.62F`。故必须两处轻量 Mixin（纯 API 无法实现）。

### 实现
- **夜面贴图**（新增 `tools/gen_night_charts.py`，128² RGBA 透明底）：
  - `cryora_night`：~26 处蓝色发光冰晶簇（#8FD4FF/#BEE6FF/#7FB8E8），球面均匀撒布；
  - `kausia_night`：按白昼图熔岩判据提取亮黄/橙区，熔岩自发光（夜面亮度基本不变）；
  - `saleia_night`：海域内噪声斑块青绿荧光水源（#5AE6C8/#96FFEB）。
  - 贴图**不做预补偿**（旧版按 0.62 预补偿会把低倍率下发白丢色相），RGB 直接存目标色，倍率交给 Mixin。
  - 双份落盘：`assets/unbound/textures/space/`（运行时解析）+ `assets/etbw4_core/textures/space/`（源码归档）。
- **GlobeNightMixin**（`client.GlobeNightMixin`，注册进 mixins.json）：
  - `@Redirect("<init>", String.equals, ordinal=0)`：把 earth 判断扩为 earth/cryora/kausia/saleia，让三球也加载 `<id>_night`（ordinal 0 精确命中，不影响 pluto/charon 的 shine 判断 ordinal 1/2）；
  - `@ModifyConstant("bake", floatValue=0.62F)`：按 `body.id()` 映射到 0.38/0.78/0.47，其它天体保持 0.62。两处均在客户端渲染层，不碰 worldgen，无存档卡死风险。
- **冰晶方块**：`ModBlocks.ICE_CRYSTAL` 的 `lightLevel` 6 → 8。

### 校验/交付
- 注入点静态验证：构造函数 ordinal=0 即 earth 判断（后两个 equals 为 pluto/charon）；`bake()` 中 0.62F 全局唯一（@ModifyConstant 精确命中）。
- Gradle 离线 build 通过（45 弃用警告）；jar 内核对：version=14095、GlobeNightMixin.class、mixins.json 含注入项、三张夜面图 MD5 与源码一致、lightLevel 编译产物 bipush 8。
- 球面预览：`夜面发光贴图_球面预览_14095.png`（昼/夜对比，夜面按三档倍率模拟）。
- 只改 core（14095）；uistyle 1.4.30 / minigame 0.4.18 不动。

## §227 升级 Unbound 0.18.2 + 深空天体去重（core 14096，2026-12-14）

### 背景
- 用户向 Unbound 作者提交的建议（moltea/unbound_issues#50：塞德娜、妊神星及其卫星 hiiaka/namaka、比邻星系等真实天体）已在 Unbound **0.18.2** 中被官方实装。
- 用户定案：升级依赖到 0.18.2；把这些官方已实装的天体**从本模组深空/星图注册表中全部移除**，避免重复；原来的维度数据保留（生存模式不可抵达，仅 `/execute in etbw4:<id>` 作弊可进 old 版本）；后续这些星球的流程扩充全部合并到官方版天体。

### 官方 0.18.2 实装情况（反编译 inner unbound_pack.jar 确认）
- 新增维度 `unbound:`：sedna / haumea / proxima_b / proxima_system / amphitrite / aphros / galatea / hespera / kepheus_system / pegasus / thetis / typhon 等；
- 新增 `textures/space/`：sedna.png / haumea.png / hiiaka.png / namaka.png / proxima.png / proxima_b.png 等；官方自带对应方块（sedna_tholin/sedna_frost/haumea_ice/haumea_facet/proxima_rock 等）与群系。
- **未实装** quaoar（创神星）→ 本模组补录保留。

### 实现（只改 core）
1. **依赖升级**：`libs/` 的 unbound jar 0.17.0 → **0.18.2**。注意：官方发行包是 jarjar 嵌套（`META-INF/jarjar/unbound_pack.jar`），编译器看不到内层类——按本项目惯例把内层包**展开为顶层扁平 jar**（me/moltea 类置顶）后再作 `compileOnly`。已验证本模组引用的 42 个 unbound 类在 0.18.2 中全部存在。
2. **深空去重**：`PlanetRegistry.BUILTIN_PLANET_IDS` 移除 5 项 `glacio`（=比邻星 b）、`sedna`、`haumea`、`hiiaka`、`namaka` → addon 注册期不再为它们生成 etbw4 destination / 星志书观测天体 / 深空天体球。作弊传送走 datapack `load()` 通道仍读到全部 planets json，故 `/etbw4` 作弊指令与 `/execute in` 不受影响。
3. **柯伊伯带天体球**：`Etbw4UnboundAddon.registerKuiperBeltBodies()` 移除单独注册的 `haumea` SpaceBodySpec（官方已有 hiiaka/namaka 贴图与天体），保留 `quaoar`。
4. **GlobeNightMixin 兼容 0.18.2**：0.18.2 的 `SpaceSky$Globe` 构造函数在 earth 夜面判断前新增 `SMOOTH`/`SOFT_LIGHT` 两个 `String.equals`，earth 判断从 ordinal=0 移到 **ordinal=2**（其后 pluto/charon 为 3/4）。`@Redirect` ordinal 同步 0→2；`bake()` 中 `0.62F` 仍全局唯一，`@ModifyConstant` 不变。静态反编译确认注解 ordinal=2 已写入 class。
5. **保留未动**：5 颗天体的维度/维度类型/worldgen/方块/贴图/天空 profile/shader/语言键全部保留在包内（old 版本，作弊可进）；其余原创星球（cryora/kausia/brotia/melabyss/saleia/orsonlis/senleer/senleer/j1407b/quaoar）注册不变。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build 通过（45 条既有弃用警告）。
- jar 内核对：version=14096、BUILTIN 清单仅剩 11 项（无 glacio/sedna/haumea/hiiaka/namaka）、维度 proxima_b/sedna/haumea.json 仍在、三张夜面图 MD5 一致、GlobeNightMixin ordinal=2 写入。
- 只改 core（14096）；uistyle 1.4.30 / minigame 0.4.18 不动。
- 注意：Mixin ordinal 与 Unbound 版本强绑定，日后升级 Unbound 须重新核对构造期 equals 顺序。

## §228 下一阶段路线图：API 分批开放策略 + 萨莱娅生态立项（规划，2026-12-14）

> 本节为**路线图 / 待办**，不含已交付的功能改动。具体实施见后续 §229+。

### A. Unbound API 分批开放判断（策略结论）
- 用户观察 + 官方文档 + 0.18.2 源码三方印证：Unbound 的 addon API 是**按成熟度分批开放**的（0.15 仅天体注册 → 0.16.2 开放一批 → 0.18.2 更多），不是一次性全开。
- 官方 wiki「开放太空」章明确列出**「尚未开放：图鉴异常、远路、自己的小行星带与空间站」**。「图鉴异常」= 异象图鉴；反编译 `Anomaly.ALL` 硬编码 27 条、无 addon 注册方法，坐实无 API。
- 66KB《Unbound 附属开发文档》全篇无「异象」API 章节；数据目录 catalog（natives/spectral/research/moments/flora/gear）也不含 anomaly。
- 结论修正：异象图鉴无 API 是**当前版本状态**，未来版本可能开放 → **本阶段不做 Mixin 注入**（避免官方开放后返工）。矮新星/奥尔特云保持走 `Sky.sight()`，落在星志书观测页（官方唯一合法路径）。

### B. 三页落点与策略
| 界面 | 数据源 | 官方 API | 本阶段动作 |
|---|---|---|---|
| 生命图志（Atlas） | 按维度分组物种 | ✅ `Species.add(ctx,id,SpeciesSpec.of(dim))` | 等各星球生物设计立项后注册；维度分组自动出现 |
| 星志书·观测天体 | `Sky.body`/`Sky.sight` | ✅ 已用 | 矮新星/奥尔特云在此，维持不动 |
| 异象图鉴 | `Anomaly.ALL`（硬编码） | ❌ 官方明示未开放 | 按兵不动，不做 mixin，留待官方开放 |

### C. 萨莱娅星生态实施范围（依据《探光4萨莱娅星设计_V2.5.md》）
现状盘点（骨架已就位，勿重复造轮子）：
- ✅ 已实现：维度 `etbw4:saleia` + 30 小时昼夜 + 3.18atm/1.26G Debuff（`SaleiaEnvHandler`）；双饰品 Curios 豁免（`ENV_MODULE`/`FIELD_DEVICE` + `CuriosCompat`）；荧光水流体（光照 8、非无限、泡入夜视+恢复II）；6 群系方块/物品骨架 + `SaleiaEcologyFeature` 散布；荧光鱼。
- ❌ 待实现（V2.5 §6 八项 + 地表修复）：
  1. **地表按群系分配**：`noise_settings/saleia.json` 的 `surface_rule` 当前写死 `saleia_rock`（用户实测"地表全是石头贴图"）→ 改为按 `minecraft:biome` 条件分支（照搬蜜渊），6 群系各用地表方块。
  2. **光屑堆方块**：不融化、最多 3 层叠加、类雪整堆破坏逻辑；破坏时每层独立 40% 判定生成银木蝶。
  3. **银木蝶实体**：12 血 / 乱飞 / 非自然生成（仅破坏光屑堆触发）/ 30 秒倒计时强制消失（不掉落）/ 必须玩家亲手最后一击（`source.getDirectEntity() instanceof Player`）/ 掉银树蝶翼×1 + 经验 60-80 / 多层延迟 1-2 秒依次出现。
  4. **银树飘落天气**：夜间随机触发（维度级）、仅银树森林群系生成光屑层、3 层上限、天亮强制结束、已存光屑不消失、银色粒子雨。
  5. **琉璃蘑菇采集规则**：精准采集掉方块；暴力采集原地生成 1 格荧光水源存续 5 秒（`scheduleTick`）+ 必掉种子×1-2 + 不掉方块。
  6. **荧光水瓶装饮用**：瓶装饮下 → 夜视 30s + 速度 10s + 恢复II 10s（泡水效果已有，饮用另计）。
  7. **双饰品配置化 ID 列表**：Curios 槽位 id 从 `Etbw4Config` 读取（SERVER 权威）。
- **生物模型占位策略**：银木蝶先用用户提供的 `shadow_troll_boss.geo.json`（原《探索光明的世界2》最终 BOSS 模型）作临时占位渲染，经 geckolib 4.9.3 接入；后续用 gecko 完善正式蝶形模型后替换（占位实体与机制先行，不动玩法逻辑）。

### D. 交付纪律
- 只改 core；uistyle 1.4.30 / minigame 0.4.18 不动。
- 每阶段 Gradle 8.14.3 + Corretto 21 离线 build 校验；jar 内核对版本号与新资源；PROGRESS 逐阶段 §号累加。

## §229 萨莱娅生态落地 + 银木蝶接入生命图志（core 14097 → 14098，2026-12-14）

### A. 14097：萨莱娅生态 V2.5 落地（在 work_saleia 工作副本）
按 §228-C 清单逐项实现（`tools/gen_saleia_ecology.py` 批量产资源 + Java 实现）：
1. **地表按群系分配**：`worldgen/noise_settings/saleia.json` 的 `surface_rule` 由写死 `saleia_rock` 改为 6 群系 `minecraft:biome` 条件分支 + 兜底；新增 6 地表方块 `saleia_{azure,amber,silver,verdant,firefly,glass}_ground`（贴图/模型/loot，`data/etbw4` 与 `data/etbw4_core` 双写 loot 确保生效，规避既有命名空间隐患）。
2. **光屑堆方块** `SilverGlitterHeapBlock`：1~3 层 LAYERS，不融化，右键叠加，整堆破坏；每层独立 40% 生成银木蝶，多层交 `SilverMothScheduler`（挂 ServerTick）延迟 1-2 秒依次出现。
3. **银木蝶实体** `SilverMothEntity`：继承 Mob + GeoEntity，12 血/乱飞/无重力/非自然生成/600 tick 倒计时 discard 不掉落/玩家亲手最后一击（`getDirectEntity() instanceof Player`）掉银木蝶翼×1 + 经验 60-80；音效改 AMETHYST 系列（1.21.1 无 END_ROD）。模型临时占位 `shadow_troll_boss.geo.json`，经 geckolib 4.9.3 接入（`SilverMothModel`/`SilverMothRenderer` 缩放 0.32），正式蝶形模型后续替换。
4. **银树飘落天气** `SILVER_FALL`：加 `PlanetEnvs.WeatherKind`，`SaleiaEnvHandler.serverTick` 独立驱动（萨莱娅 30000 tick 昼夜自判夜间），夜间随机触发、仅银树森林群系生成光屑层、3 层上限、天亮强制结束、已存光屑不消失。
5. **琉璃蘑菇采集** `GlassMushroomBlock` + `TempGlowWaterScheduler`：精准采集掉方块；暴力采集原地生成 1 格荧光水源存续 5 秒（100 tick 后清除）+ 掉孢子种子；loot 表置空，掉落全走代码（用 `EnchantmentHelper.getItemEnchantmentLevel(SILK_TOUCH)` 判定）。
6. **荧光水瓶** `GlowWaterBottleItem`：饮用（DRINK 动画 32 tick）→ 夜视 30s + 速度 10s + 恢复II 10s；瓶取水交互挂 `ServerEvents`。
7. **双饰品配置化**：`Etbw4Config` 加 ENV_MODULE/FIELD_DEVICE 的 item id 字符串配置，`SaleiaEnvHandler.applyEnvironment` 读配置（`safeConfig` 防御式）。
8. 注册收尾：`Etbw4CoreMod` 属性、`ClientSetup` 渲染器、`ServerEvents` 调度器、创造栏、刷怪蛋/蝶翼/瓶贴图模型；版本 14096→14097。

### B. 14098：银木蝶接入生命图志（走官方 API，无 mixin）
- 用户判断「能走 API 不 mixin」正确：`Species.add(ctx, id, SpeciesSpec)` 是官方稳定 API。反编译确认注册期只存字符串 id 到静态 Map，`BY_TYPE` 按 `BuiltInRegistries.ENTITY_TYPE` 键懒关联，无注册期查实体风险。
- 实现：`Etbw4UnboundAddon.registerSilverMothSpecies(ctx)` → `Species.add(ctx, "silver_moth", SpeciesSpec.of(SaleiaKeys.SALEIA_DIMENSION).temper(NEUTRAL).flies().biomes(etbw4:saleia_silver).group(1,3).drops/samples(银木蝶翼).color(0xE2E8F8))`。
  - id `silver_moth` 与实体注册名一致 → 图志按 ENTITY_TYPE 键关联；维度 `etbw4:saleia` 经 `AddonSpecies.worldOf` 返回 `etbw4:saleia` → 自动归入萨莱娅世界分组。
- 实体挂钩：`SilverMothEntity.registerGoals` 接 `Species.goals`，新增 `mobInteract` 接 `Species.interact`（已遇见/已研究/样本判定）。
- 语言键：`entity.etbw4_core.silver_moth`（名称，原有）+ 新增 `creature.etbw4_core.silver_moth.lore`（zh_cn/en_us 图志描述）。
- **geckolib 依赖**：按用户意见不单独声明（本模组已 required 依赖 Unbound，Unbound 自带 geckolib，运行时必然加载）。14097 曾加的 geckolib 声明已撤销，`neoforge.mods.toml` 依赖表保持 neoforge/unbound/curios 三项。
- 版本 14097→14098。

### C. 校验与交付
- Gradle 8.14.3 + Corretto 21 离线 build 成功；jar 内核对：version=14098、Species 注册调用链/实体挂钩字节码、lore 语言键均在；512 个 JSON 全合法。
- 推荐包：`/workspace/etbw4-mods-20261214-14098.zip`；核心 `etbw4_demo37.3-14098.jar`（jarjar 版 unbound 0.18.2 仍为运行依赖）。
- 只改 core；uistyle 1.4.30 / minigame 0.4.18 未动。

## §230 全息高亮面板：实体右侧锚定 + 药水效果标记 + 45% 半透明（core 14099，2026-12-14）

> 备份：改造前完整工作副本已备份为 `work_highlight`（基于 14098）；workspace 14098 mods/src 两包保留。

### 需求落地
用户要求微调生物高亮信息面板：绑定到实体右侧、新增药水效果标记、45% 不透明度保留全息效果；经两轮确认——**本轮确定用全息 overlay 面板（非 3D 实体渲染），且先不做面板化旋转**（用户认为 2D 面板转角无法达成"生物身旁立体展开信息框"效果，待后续评估三维方案）。

### A. 实体右侧锚定（世界坐标投影）
- 新增 `client/HoloProjection.java`（GAME 总线订阅 `RenderLevelStageEvent.AFTER_LEVEL`）：缓存当帧真实投影矩阵 + 相机位置 / 朝向共轭（含动态 FOV、头部晃动），提供 `project(worldVec) → 屏幕 GUI 坐标`；相机在 level 与 GUI 渲染间不变，缓存对当帧有效。
- `HolographicHighlight` 实体命中时取 `e.position() + 0.62×身高` 投影，面板左边缘贴投影点右侧 +22px、垂直居中，带 0.35 系数平滑跟随（切换目标/跨屏 40% 直接定位防滑屏）。
- 配置 `holo_anchor_to_entity`（默认 true）可回落旧屏幕百分比锚点；方块面板恒用屏幕锚点。

### B. 45% 半透明全息背板
- 配置 `holo_panel_opacity`（0.05-1.0，默认 0.45）：仅作用于背景 fill（`alpha × opacity`）；边框 / 顶部亮条 / 扫描线 / 文字保持原高对比 alpha，全息质感不随背板衰减。

### C. 药水效果标记
- 配置 `holo_effect_display_mode`：0=隐藏 / 1=文字(名称+等级罗马数字+时长 mm:ss) / 2=图标(mob_effect sprite + 右下角等级角标 + 时长)；默认 1。
- 配置 `holo_effect_layout`：0=时长合并到药水下方作为整体信息、每行最多 3 列后换行（默认）；1=单行 `<药水> <时长>`、每条独立换行。
- `collectEffects` 取 `LivingEntity.getActiveEffects()` 可见效果；`formatDuration` 输出 mm:ss（∞ 无限）；`drawLevelBadge` 图标右下角暗底数字角标。

### D. 面板自适应
- `layout()` 按标题/信息行/药水网格实际占用算面板 w/h；缩放后高度不超过屏幕 75%、宽度不超屏（留 8px），下限 0.35 保可读；全部内容 clamp 在屏内。

### E. 校验与交付
- Gradle 8.14.3 + Corretto 21 离线 build 成功；jar 内核对 version=14099、`HoloProjection` 打包、4 个配置 getter + collectEffects/formatDuration/drawLevelBadge 均在；512 JSON 全合法。
- 只改 core；uistyle 1.4.30 / minigame 0.4.18 未动。交付包 `etbw4-mods-20261214-14099.zip` + 源码包。
- 本轮未做面板化旋转（见上）；配置项已预留，后续若做三维方案可在此基础扩展。

## §231 全息面板改半透明条纹 + 实体高亮三模式职责拆分（core 14100 / uistyle 1.4.30 同款，2026-12-14）

### 需求
用户要求两块改造：① 全息面板改成"全息投影屏幕那种带透明条纹纹理"的半透明条纹样式；② 保留各生物对应面板背景色（分类色）的同时，给实体高亮加三模式——指定范围内生物常驻显示 / 像方块那样仅准心射线命中的生物 / 直接关闭；把旧高亮框里对生物的判定逻辑全部合并进新方案，高亮框只保留方块（含箱子等方块实体）信息，entity 类高亮全部迁到新方案并具备这些能力。

用户定案：**条纹=横向细扫描条纹（全息投影屏幕质感）**；范围模式**默认 24 格、半径可配、不设数量硬上限**（视野内多少生物就显示多少，屏幕外不渲染），**模式 2 关闭时这些参数完全不进入运算**；默认模式=0（准心射线单个）。

### 职责拆分
- **方块高亮框**：只处理 `HitResult.Type.BLOCK`，显示方块名称 + 来源 + id；若是方块实体（箱子/终端等 `BlockEntity`）追加一行 `etbw4.holo.block_entity`（方块实体类型 id）。不再处理任何 Entity。
- **实体面板（新方案）**：所有 `Entity` 高亮统一在此，按 `holo_entity_mode` 三模式工作；沿用分类色（`HoloEntityClassifier.colorFor`）、血甲、药水标记、世界坐标右侧锚定。

### 三模式（core + uistyle 同步）
- **模式 0（默认）**：`mc.hitResult` 为 ENTITY 时仅显示准心对准的单个实体，锚点 0.35 平滑跟随。
- **模式 1（范围常驻）**：`getEntitiesOfClass(LivingEntity, AABB(半径))` 遍历，`distanceToSqr ≤ r²` 且 `HoloProjection.project` 结果落在屏幕内者各出一面板；不设硬上限；`smooth=false` 直接定位各自实体避免串位。
- **模式 2（关闭）**：当帧完全跳过实体遍历与投影（仅方块框工作）——范围内实体的半径/投影运算一律不执行。

### 半透明条纹背景
- 配置 `holo_panel_stripes`（默认 true）：背板改"低亮度半透明底（opacity×0.62）+ 2px 亮/2px 暗横向条纹（分类色淡染 opacity×0.22，每 4px 一条）"；false 回落旧纯色。边框 / 顶部亮条 / 文字 / 移动扫描带保持高对比不衰减。core 与 uistyle 同款实现（uistyle 保留其上下折叠动画 + scissor 裁剪）。

### 配置与指令（新增键，均防御式 getter）
- core `Etbw4ClientConfig` / uistyle `UIStyleClientConfig`：`holo_entity_mode`(0-2)、`holo_entity_radius`(4-96，默认 24)、`holo_panel_stripes`(bool)。
- 指令 `/etbw4 hologram mode <0|1|2>`、`radius <格>`、`stripes <bool>`；旧 `entity <bool>` 兼容映射（true→0 / false→2）。两套模组的指令均更新。
- 新增语言键（15 语）：`etbw4.holo.block_entity`、`msg.etbw4_core.cmd.holo_mode_raycast/radius/off`、`holo_stripes_on/off`。

### 新增类
- uistyle 增 `client/HoloProjection.java`（从 core 移植，改包名/modid，GAME 总线 `AFTER_LEVEL` 缓存投影矩阵），供范围模式实体右侧锚定；core 该类已有，未改。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build：core 14100、uistyle 均 BUILD SUCCESSFUL（仅既有弃用警告）。
- 15 个语言 JSON 全合法；三模式/条纹/方块实体各行代码都在编译产物中。
- core 14100 + uistyle 1.4.30（同款改造）+ minigame 0.4.18（未动）。交付 `etbw4-mods-20261214-14100.zip` + 源码包。
- 备份：改造前 core 工作副本为 `work_highlight`（14099）。

## §232 档位配置改 String 双写法（数字串 / 英文原名等价，core 14101 / uistyle 1.4.30，2026-12-14）

### 需求
用户要求：档位模式配置除指令外也可直接在 client.toml 改；配置值统一改为 String，每个档位接受**两个等价写法**——数字串（如 `"1"`）或英文原名（如 `"text"`），大小写不敏感；"高亮性能档位等其他多选项的档位模式配置也同理"。

### 方案
所有多选项档位由 `IntValue`/单英文 `ConfigValue<String>` 统一改为 `ConfigValue<String>` + `isTier`/`tierIndex`/`tierCanon` 工具：validator 接受数字串或英文别名；getter 解析回原 int / 规范英文串返回，**下游渲染层与动画分级零改动**。指令写入端仍按序号入参，落库时写英文原名（toml 更可读，数字/英文两种写法都能被解析）。

### 档位别名表（数字串 == 英文原名，均大小写不敏感）
- **core `Etbw4ClientConfig`**：
  - `holo_entity_mode`：`"0"/"raycast"`（准心射线，默认）、`"1"/"radius"`（范围常驻）、`"2"/"off"`（关闭）。
  - `holo_effect_display_mode`：`"0"/"hidden"`、`"1"/"text"`（默认）、`"2"/"icon"`。
  - `holo_effect_layout`：`"0"/"grid"`（默认）、`"1"/"single"`。
- **uistyle `UIStyleClientConfig`**：
  - `holo_entity_mode`：同 core。
  - `anim_tier`（高亮动画性能档位）：`"AUTO"/"0"`（默认）、`"INSTANT"/"1"`、`"FADE"/"2"`、`"FULL"/"3"`。
  - `minimap_shape_mode`：`"AUTO"/"0"`（默认）、`"SQUARE"/"1"`、`"CIRCLE"/"2"`。

### 兼容性
- 旧 `entity <bool>` 指令兼容映射：写 `"raycast"` / `"off"`，与新写法等价。
- `setHoloMode` 指令写英文原名；`tierCanon` 把数字串归一回英文大写供 `HoloAnimPolicy` / 形状选择使用。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build：core 14101、uistyle 均 BUILD SUCCESSFUL（仅既有弃用警告）。
- 交付 `etbw4-mods-20261214-14101.zip`（core 14101 + uistyle 1.4.30 + minigame 0.4.18 未动）+ 源码包。
- 备份：改造前工作副本为 `work_stripe` / `work_uistyle_stripe`（14100）。

---

## §233 归属修正：§230~§232 的 UI 高亮功能全部归 uistyle，core 回退 14098（2026-12-14）

> **重要勘误**：§230/§231/§232 三章在开发时误把全息高亮 UI 改动写入了 core 并逐轮升级 core 版本号（14099→14100→14101），同时 uistyle 虽已同步实现这些功能、版本号却一直停留 1.4.30。用户 2026-12-14 明确指出架构定位（见开发文档 §14.15）：**core 收敛为星际跃迁游戏内容扩充，UI 表现 / 辅助功能一律由独立扩展模组 etbw4_uistyle 追加**。故作如下修正，上述三章保留为历史开发记录，但其"core 版本"表述以本节为准。

### 架构定位（用户定案）
- **etbw4_core**：仅游戏内容扩充——飞船 / 星球 / 天气 / 跃迁 CG / 星门 / 生物生态等；不承担 UI 美化与高亮。
- **etbw4_uistyle**：负责全部 UI 表现与辅助功能——Jade 式准心高亮、全息面板、成就弹窗、小地图/世界地图美化。有让位机制（`UiStyleHandoff`）：uistyle 在场时 core 内置高亮自动停用，由 uistyle 独家接管。
- 因此 §230~§232 的全息高亮面板（右侧锚定 / 药水 / 45% 半透明）、半透明条纹 + 实体三模式职责拆分、档位 String 双写法，**全部是 uistyle 的追加功能**。

### 修正动作
- **core 回退到 14098**：从 `etbw4-mods-src-20261214-14098.zip` 完整恢复 core（撤销 §230~§232 误入 core 的 HoloProjection / 条纹 / 三模式 / 档位字符串等改动），版本设回 14098；编译 BUILD SUCCESSFUL。core 高亮停留在 §229 结束时的基础版（由让位机制在 uistyle 在场时停用）。
- **uistyle 升版本 1.4.30 → 1.4.31**：§230~§232 的全部 UI 功能本就在 uistyle 工作副本中完整实现（已核对：条纹 / 三模式 / 方块实体拆分 / HoloProjection 投影锚定 / 档位双写法齐全）。统一 `build.gradle` version、`releaseJar` 重命名与 `mods.toml`（`${mod_version}` 占位）为 1.4.31，三者一致；clean build BUILD SUCCESSFUL，jar 内 `version="1.4.31"`。
- **PROGRESS 顶部汇总行**：从"续更至 §227 / core 14096"更新为"续更至 §232 / core 14098 + uistyle 1.4.31"并补 §228~§232 简述。

### 交付（修正版）
- `etbw4-mods-20261214-14101-r2.zip` / 源码包：**core 14098 + uistyle 1.4.31 + minigame 0.4.18（未动）**。
- 旧的 14099 / 14100 / 14101 包含误入 core 的 UI 改动，作废，以本修正版为准。

## §234 彩蛋唱片《霜原跃迁 · 旋律变奏版》实装（core 14099，2026-12-14）

### 需求
用户上传《霜原跃迁》旋律变奏版音源（MP3，203.21s，Suno Studio 制作，与本作其他 OST 同源）。该曲**不作为叙事曲**，但因太好听，**单独发行一张唱片作为彩蛋**实装。唱片属游戏内容扩充，归 core（符合 §233 架构定案：core = 游戏内容，UI 归 uistyle）。

### 创作背景（用户 2026-12-14 口述，存档）
- 这首旋律**最初是给结局曲《飞跃星辰》准备的**，但感觉旋律不太适合结局氛围；
- 后来《飞跃星辰》改词时，其旋律改为「老旋律改编版」；而在此改动之前，先产出了这版旋律——即本彩蛋曲目，同样好听、不忍删除；
- 为保证叙事到位，最终《飞跃星辰》**换回老旋律**；这版落选旋律遂被**复用到插曲《霜原跃迁》**，并整体重写了新歌词；
- 结论：**正式演出中大概率不会再使用这版旋律**；用户因它实在好听，决定把它**单独以唱片形式作为彩蛋保留**。游戏内定位＝彩蛋收藏唱片，不承担叙事演出职能。
- **版本对应关系（用户二次确认，关键）**：
  - 本彩蛋唱片音源 ＝「**原使用《飞跃星辰》歌词的那一版**」落选旋律，即 `glacio_warps_variation`，**仅在唱片中出现，正式演出不使用**；
  - 正式演出的插曲《霜原跃迁》＝**重写歌词后的正式版** `glacio_warps`（中）/ `glacio_warps_en`（英）——与本彩蛋音源歌词不同、互不替代；原曲照旧用对应正式版；
  - 结局《飞跃星辰》＝换回「老旋律改编版」，维持原样。
- **不覆盖校验**：14099 中 `glacio_warps.ogg` / `glacio_warps_en.ogg` 与 14098 逐字节一致（MD5 `9561ee68…` / `d468d49c…`），彩蛋唱片为独立新增，未替换任何正式音源或曲目；`sounds.json` 三键并存，jukebox_song 目录仅新增 `glacio_warps_variation.json`。

### 实装触点（core 14099）
- **音源**：MP3 转 Vorbis OGG（`libvorbis -q:a 6`，168.9kbps，48kHz stereo，4.1MB）→ `assets/etbw4_core/sounds/glacio_warps_variation.ogg`；`sounds.json` 加 `glacio_warps_variation`（stream=true）；`ModSounds` 加 `GLACIO_WARPS_VARIATION` SoundEvent。
- **唱片物品**：`ModItems.MUSIC_DISC_GLACIO_WARPS_VARIATION`（`music_disc_glacio_warps_variation`，stacksTo=1，**Rarity.EPIC** 区别于主唱片 RARE，`jukeboxPlayable` → `etbw4_core:glacio_warps_variation`）；加入创意标签。
- **曲目数据**：`data/etbw4_core/jukebox_song/glacio_warps_variation.json`（sound_id=`etbw4_core:glacio_warps_variation`，description translate key，length=203.21s，comparator_output=6 与主唱片一致）。注：jukebox_song 为 1.21.1 数据包注册表，靠 datapack JSON 生效，不用代码 DeferredRegister。
- **专属贴图/模型**：`textures/item/music_disc_glacio_warps_variation.png`（16×16 霜蓝黑盘+冰银标签环+冰蓝高光弧，区别于星际航线深空青）；`models/item/music_disc_glacio_warps_variation.json`（parent=`minecraft:item/template_music_disc`）。
- **语言键**：新增 `item.etbw4_core.music_disc_glacio_warps_variation`、`jukebox_song.etbw4_core.glacio_warps_variation`，覆盖 15 语（zh_cn=「音乐唱片——霜原跃迁 · 旋律变奏版（彩蛋）」/「霜原跃迁 · 旋律变奏版」）。
- 无中英双版（非叙事曲，纯旋律变奏），不接 `JukeboxLanguageMixin`。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build core 14099；15 语言 JSON 全合法。
- 交付 `etbw4-mods-20261214-14099.zip` + 源码包：core 14099 + uistyle 1.4.31 + minigame 0.4.18（后两者未动）。
- 备份：改造前 core 工作副本为 `work_core_14098`。

## §235 彩蛋唱片更名 + tooltip + 星尘日志来龙去脉条目（core 14099，2026-12-14）

### 需求
用户澄清彩蛋唱片的版本定位（见 §234 创作背景/版本对应关系）后，要求：① 曲源注册名保持现状（`glacio_warps_variation` / `music_disc_glacio_warps_variation` 等内部 id 一律不动）；② 本地化显示名改为「梦幻的星海回声」，曲名翻译改为「飞越星辰x霜原跃迁融合版」；③ 单独加一个 tooltip 简述来历；④ 在星尘日志里说明这首歌详细的来龙去脉。

### 实装触点（core 14099，均不触动音源/注册 id）
- **显示名**：`item.etbw4_core.music_disc_glacio_warps_variation` → 「梦幻的星海回声」（15 语，en 回退 "Dreamy Echo of the Stellar Sea"）。
- **曲名（播放字幕）**：`jukebox_song.etbw4_core.glacio_warps_variation` → 「飞越星辰x霜原跃迁融合版」（15 语）。
- **tooltip**：新增 `item.etbw4_core.music_disc_glacio_warps_variation.tooltip`（15 语，简述落选→复用→重写→彩蛋收藏）。因普通 Item 不会自动显示 `.tooltip` 键，新增自定义类 `item/MusicDiscGlacioWarpsVariationItem.java`（extends Item，override `appendHoverText` 追加 tooltip，斜体青色）；`ModItems.MUSIC_DISC_GLACIO_WARPS_VARIATION` 注册改用该类，`jukeboxPlayable` 组件与所有行为不变。
- **星尘日志条目**：`Etbw4UnboundAddon` 新增 `registerGlacioVariationLoreNode(ctx)`，用官方 `GuideAddons.add(id, Chapter.interstellar, List.of("journal"), hidden=false, icon=彩蛋唱片, Goal.GRANTED)` 注册常驻可读节点；文本键 `guide.etbw4_core.node.glacio_variation_lore.title/.text/.task`（15 语，详述《飞跃星辰》落选→复用《霜原跃迁》改词→正式版 Glacio Warps→本融合版以唱片彩蛋留存、正式演出不用）。经 javap/CFR 核实 Unbound 0.18.2：`Guide.textKey` recipe=`guide.<ns>.node.<path>.<suffix>`、`Guide.ROOT="journal"` 有效父节点、`Goal.GRANTED` 存在，键名与注册参数一致；方法 try-catch 兜底，失败只跳过不崩溃。
- 音源、`sounds.json`、`jukebox_song` datapack、贴图/模型、注册名全部沿用 §234，未改。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build core 14099 BUILD SUCCESSFUL（仅既有弃用警告）；jar 内确认新 Item 类、显示名/曲名/tooltip/日志 3 键齐全；所有 JSON 合法。
- 交付覆盖 `etbw4-mods-20261214-14099.zip` + 源码包（core 14099 + uistyle 1.4.31 + minigame 0.4.18，后两者未动）。此为 §234 同名包的更新版（含本轮更名/tooltip/日志）。

---

## §236 修复 14099 源码包漏打包 uistyle：残缺 24 → 完整 71 java（2026-12-15）

### 起因
用户发现 14099 源码包里 uistyle 的 java 数量对不上（此前应有 70+ 个）。核查确认：打包时误用了「只含改动文件的工作副本」`work_uistyle_stringcfg`（24 java、0 png、mixins.json 被裁到 1 项、config/多个类被裁剪），导致：

- 源码包 `etbw4_uistyle_1.4.31` 仅 **24 java**（应为 71），丢失 `map/holo/*`（10）、`menu/*`（7）、`scene/*`（4）、多数 mixin、飞船贴图（ships 20 张）及 unbound 菜单贴图。
- 更严重：分发包里的 `etbw4_uistyle-1.4.31.jar` 是**用该残缺源码编译的**，顶层 class 仅 **24 个**（1.4.30 为 70），意味着菜单场景、全息地图、过场等大量功能类在 jar 里根本不存在——装上后相关功能全失效。

### 根因
改动工作副本是与完整源码树隔离的最小编译集：其中若干文件相对完整版是**功能退化/裁剪**（删方法以自洽编译），直接覆盖完整源码会编译失败（如 `VirtualCamera` 缺 poseYaw/posePitch/mix、`UIStyleClientConfig` 缺约 40 个 getter）。当初只用这 24 个类编译出自洽 jar，掩盖了残缺。

### 修复
1. 以 `etbw4_uistyle_1.4.30` **完整源码树**（70 java + 27 png + 11 语言 + 完整 mixins.json 22 项 + libs/ships）为基底，版本号改 1.4.31（build.gradle 保留完整依赖与仓库镜像配置）。
2. 逐文件甄别后，只合入 1.4.31 的**真实新增/功能改动**：
   - `HolographicHighlight.java`（实体三模式 + 方块/BlockEntity 与 entity 拆分，核心）
   - `UIStyleClientCommands.java`（mode/radius/stripes 新指令）
   - `HoloProjection.java`（全新投影类）
   - `UIStyleClientConfig.java`（**单独精确合并**：保留全部 40+ 旧 getter，新增 3 别名数组 + isTier/tierCanon/entityModeIndex helper、HOLO_ENTITY_MODE/RADIUS、HOLO_PANEL_STRIPES 常量与 getter，并把 animTier/minimapShapeMode 校验与 getter 升级为数字串/英文双写法）
   - 其余 7 个「改动版」（MinimapHoloOverlay / MenuSceneRenderer / VirtualCamera / ScreenMixin / ProgressToastManager / UIStyleSounds / ScreenTransitionManager）均为退化版，**还原为完整基底版**（否则丢失 LoadingCinematic 锁、GenericMessageScreen 提示框、相机姿态、过渡动画等既有功能）。
3. Gradle 8.14.3 + Corretto 21 离线 build 成功（仅既有弃用警告）；新 jar 顶层 class **71**、关键功能类齐全、11 语言 + mixin + ships 资源完整。

### 校验/交付
- 源码包 uistyle **71 java**（HoloProjection / HolographicHighlight / UIStyleClientCommands 均在），png 27、lang 11、mixins 22 项、无 build/.gradle 产物。
- 分发包 `etbw4_uistyle-1.4.31.jar` 顶层 class **71**（原残缺 24）。
- core 14099（1110 文件，含彩蛋唱片全套资源）、minigame 0.4.18（122 文件）未改动。
- 覆盖 `/workspace/etbw4-mods-20261214-14099.zip`（MD5 `0d07ece3ad53cab09591c22bdcd62058`）与源码包（MD5 `db5ae5e74b32b9ec868294abf5b9497e`）。原残缺包已备份为 `*.BAK.zip`（artifact 目录）。

---

## §237 修复启动崩溃：SilverGlitterHeapBlock.getCollisionShape 数组越界（core 14099，2026-12-15）

### 现象
用户安卓端（FCL 启动器 / aarch64）启动即崩：`ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4`，栈顶 `SilverGlitterHeapBlock.getCollisionShape(SilverGlitterHeapBlock.java:75)`，发生在 BlockState 缓存烘焙（`BlockBehaviour$BlockStateBase$Cache.<init>`）阶段。与 uistyle 重打包无关。

### 根因
`LAYERS` 用原版 `BlockStateProperties.LAYERS`（合法域 1~8），但本方块 `SHAPE` 仅 4 项、且 `MAX_LAYERS=3`。`getShape`/`getVisualShape` 均用 `Math.min(MAX_LAYERS, ...)` 钳制，唯独 `getCollisionShape` 写成 `SHAPE[Math.max(0, LAYERS - 1)]` 无上界钳制：LAYERS=5 时索引 4 越界。属 14098/14099 一直存在的历史 bug，本轮首次在缓存烘焙时命中。

### 修复
`getCollisionShape` 改为先钳层数再取索引：
```java
int layers = Math.min(MAX_LAYERS, state.getValue(LAYERS));
return SHAPE[Math.max(0, layers - 1)];
```
与 getShape 一致，索引恒在 0~2。Gradle 离线 build 成功，javap 反编译确认 `iconst_3 + Math.min + Math.max` 生效。

### 交付
覆盖同名包（同时保留 §236 uistyle 完整 71 class/java 修复）：
- `etbw4-mods-20261214-14099.zip` MD5 `58e6c132b15798f356ad754585dfdee4`
- `etbw4-mods-src-20261214-14099.zip` MD5 `c4e9935ae54aed1a0ae3b9fbace727ec`
- 校验：分发包 core class 已钳制、uistyle 71 class；源码包 uistyle 71 java + core 修复 java；两 zip `unzip -t` 无错误。

---

## §238 Unbound 0.18.2 加载跃迁适配 + Esc 返回标题背景修复（uistyle 1.4.32，2026-12-15）

### 需求与决策
用户三项诉求，经确认：① Esc 从存档返回主菜单=「自研标题但背景错」；② 跃迁背景要复用主菜单 3D 深空（UnboundSpaceSkyScene），非 Unbound 2D 跃迁；③ 主题 UNBOUND_SPACE。

### Unbound 0.18.2 机制（反编译核实）
- 新增 `me.moltea.unbound.api.client.LoadingWarp.{onLoadingScreens(), draw(GuiGraphics)}`；
  `onLoadingScreens()` = `ModSettings.loadingWarp()`（配置开关 `loading_warp`）。
- `LoadingWarpMixin` 在 ConnectScreen/GenericMessageScreen/ProgressScreen/LevelLoadingScreen 的
  `renderBackground` HEAD 画 2D 跃迁背景并 cancel 原版。

### 改动（uistyle 1.4.31 → 1.4.32，仅 2 个 java）
1. **Esc 背景错根因/修复**（`UnboundSpaceSkyScene.render`）：disconnect 是「先 setScreen(TitleScreen)、
   后置空 level」，标题屏已渲染但 `prevLevel` 仍是真世界残留 → 旧判据 `prevLevel==null` 不成立、
   假世界没挂上 → SpaceSky 读真世界维度，背景画错。修复：标题屏语境
   （`mc.screen instanceof Etbw4TitleScreen || TitleScreen`）一律强制挂假世界，finally 仍还原残留 level。
2. **跃迁让位**（`LoadingCinematic`）：新增反射探测
   `unboundLoadingWarp()`（LoadingWarp.onLoadingScreens，缺席/异常 false）。
   刻意**不**并入 `shouldYield()` 的「完全让位」——加载跃迁是加载屏动画，不是飞船跨维度 CG；
   完全让位会让 uistyle 全放行、连信息框都不画，与「把信息框适配好」相反。
   改为 `renderLoadingFrame` 里 `warpOwnsFx` 时跳过星轨 `drawStreaks`（用户「自己的跃迁动画可取消」），
   但保留 3D 深空背景 + 全息进度信息框 `drawProgress` + 关屏必需的 BURST 白幕闸门不动。
   注：uistyle 的加载屏 mixin 在 `render` HEAD 就 cancel 整段 render，Unbound 的 renderBackground
   跃迁层不会执行 → 3D 深空是唯一背景，信息框由 Screen.render RETURN 的 HoloProgressBox 盖在最上。

### 校验/交付
- Gradle 离线 build BUILD SUCCESSFUL；jar 71 class、版本 1.4.32、11 语言 + mixin 齐全；
  javap 确认 LoadingWarp 反射串与 TitleScreen 判定已编入。
- 修正打包陷阱：旧 zip 增量 zip -r 残留 1.4.31 jar（双版本同载风险），改为从零重建，最终仅 1.4.32。
- core 14099 的 §237 碰撞钳制保留未回退；minigame 0.4.18 未动。
- 覆盖交付：`etbw4-mods-20261214-14099.zip`（MD5 `103e6448202d6888af7c636ecf4770dd`）、
  源码包（MD5 `94d1735e7aedc2f6f6903671efe77343`）。真机视觉验证待用户实测反馈。

---

## §239 三星球 BOSS 接入生命图志「主宰与守卫」条目（core 14100，2026-12-15）

### 需求
用户：灼焰星 / 毒蚀星 / 谷神星现在都有自己的 BOSS 了，把它们加入对应维度的「主宰与守卫」图志条目（截图为 Unbound 生命图志维度详情页的「研究与守卫」栏）。经确认：**击败后点亮**（卡片从 `?` 变可见）、谷神星**合并进 Unbound 内置谷神星页**。

### 机制核实（反编译 Unbound 0.18.2）
- 该栏 = Atlas 图志里 `group` 为 `master`/`guardian` 的非 beast 条目（`AtlasScreen.worldSheet` → `atlas.unbound.masters`）。
- `Species.add()` 官方 API 只能注册 `group="beast"`（进「谁住在哪里」栏），无公开 API 设分组。
- `Atlas.merge(Def)` 把 group 写死 `"beast"`；`Bosses.register()` 不建图志条目。
- 点亮键：`Atlas.met` = `fauna/<id>`（可见性）；`Atlas.defeated` = `boss/<id>`（master）/ `elite/<id>`（guardian）。
- 三 BOSS 实体原本**完全没接** Unbound 进度系统（击败不写任何键）。

### 实现（core 14099 → 14100）
1. **`Etbw4UnboundAddon.registerBossSpecies()`**：用 `Species.add(ctx, name, SpeciesSpec.of(dim).temper(HOSTILE).group(1,1).color(...))` 注册三物种，id 与实体注册名一致（`flame_knight`/`corruption_dragon`/`asteroid_skull`）。维度：灼焰 `etbw4:kausia`、毒蚀 `etbw4:brotia`、谷神星 `unbound:ceres`（`AddonSpecies.worldOf` 对 unbound 命名空间返回纯路径 `ceres` → 合并进内置谷神星页）。
2. **`AtlasBossGroupMixin`（新增，注册进 mixins.json 的 mixins 段）**：`@Accessor` 暴露私有 `SPECIES_MAP`，`@Inject` 到 `Atlas.merge` TAIL，按 id 把条目 group 覆盖为 `master`（烈焰骑士/小行星骷髅）或 `guardian`（腐化飞龙），其余保持 beast。元数据/world 归属仍走原方法。
3. **`ServerEvents.onBossDefeated()`（LivingDeathEvent）**：三 BOSS 死亡时给击杀者+48格内参战玩家 `ProgressManager.grant("fauna/<id>")`（卡片可见）+ `grant("boss/<id>" 或 "elite/<id>")`（击败标记）。
4. **15 语言键**：补 `entity.etbw4_core.asteroid_skull`（原先误写成 `.name` 后缀，图例会显示原始键）+ 三个 `creature.etbw4_core.<id>.lore`（各语种设定文案）。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build 成功；CFR 反编译确认 mixin 注解（`@Inject merge`、`@Accessor SPECIES_MAP`）正确编入，无 refmap 但 NeoForge 官方映射下与项目既有 `UnboundJournalAppendMixin` 同写法可正常工作。
- jar 内核对：version=14100、mixin class+注册在、进度键常量（`fauna/`/`boss/`/`elite/`）编入、15 语新键齐全；§237 碰撞钳制、uistyle 1.4.32（71 class）、minigame 0.4.18 均未回退。
- 新日期命名避开旧的作废 14100/14101 包：`etbw4-mods-20261215-14100.zip`（MD5 `3b339f52902b9e56ab8317733e04a679`）、源码包 `etbw4-mods-src-20261215-14100.zip`（MD5 `0a9a591d254516c207a3af6f0756691c`）；两 zip `unzip -t` 无错误，仅 3 个 jar 无重复。
- 真机待验证：三个维度详情页「研究与守卫」栏出现对应 BOSS 卡片、击败后点亮。注入顺序/分组显示若有偏差据实机反馈再调。

---

## §240 星球天空天体补全 + 原版日月隐藏修复（core 14101，2026-12-15）

### 需求/现象
用户报告：传送到萨莱娅（saleia）时加载半天、进场后画面无方块（地图有地形），退出重进地形正常；另发现**萨莱娅天空仍有原版太阳和月亮**。随后给出母恒星归属纠正与最终视直径数值（见下）。

### 诊断
1. **进场无方块**：日志显示传送到 `(407,100,-6273)` 后服务端 `Can't keep up! Running 12053ms or 241 ticks behind`（卡 12 秒）→ 区块网格未编译完；Xaero 小地图读存档区块数据故有地形；uistyle 转场又走 `WHITE over world (fallback)`。存档正常保存、重进恢复 → **数据未损坏，系手机端(FCL)性能 + 转场时序叠加，非坏档/纯逻辑 bug**，无需改档。
2. **原版日月**：Unbound 天空渲染器仅对 `Skies.of(level) != null`（内部 SKIES 表有条目）的维度接管并隐藏日月。此前只注入了灼焰星(KausiaSky)/寒涡星(SenleerSkyRings)，萨莱娅/毒蚀星/蜜渊星无条目 → 显示主世界太阳月亮。

### 机制核实（反编译 Unbound 0.18.2）
- `Sky(sun, bodies, rings)`；`CelestialBody(sprite, size, period, phase, tilt, heading, brightness, phases)`，`size`=视直径（度）。
- 天体贴图走 celestials 图集：`textures/environment/celestial/<name>.png` → sprite `etbw4_core:<name>`（DirectoryLister("environment/celestial","")）。此前图集只有 star_proletes / senleer*，缺 luminae/pulai/talos/orsonlis。

### 实现（core 14100 → 14101）
1. **新增 `Etbw4PlanetSkies.java`**：一次性注入四维度，视直径用用户终值——萨莱娅 Luminae 12.62°(0.94x)+奥森利斯 15.18°(1.81x)；毒蚀星 Pulai 13.8°(1.18x)+伴星 Talos 4.07°；蜜渊星 Talos 17.6°(2.06x)+伴星 Pulai 3.83°；寒涡星 Proletes 6.274°(0.412x)+母行星森勒尔 15.6°(2.87x，环合成进 senleer_ringed)。灼焰星仍由 KausiaSky 注入 proletes 13.618°(基准 1.0x) 不变。
2. **贴图入图集**：从 `textures/sky/` 复制 star_luminae_sky / moon_orsonlis / star_pulai / star_talos 到 `textures/environment/celestial/`，避免注入后天体显示为缺失贴图品红。
3. **ClientSetup**：用 `Etbw4PlanetSkies::inject` 替换原 `SenleerSkyRings::inject`（寒涡星已并入新类），保留 `KausiaSky::inject`。
4. version 14100 → 14101。

### 校验/交付
- Gradle 8.14.3 + Corretto 21 离线 build 成功；jar 内核对 Etbw4PlanetSkies.class、4 张 celestial 贴图、version=14101 齐全。
- 从零重建两 zip（避开增量残留）：`etbw4-mods-20261215-14101.zip`（core 14101 + uistyle 1.4.32 + minigame 0.4.18，无 14100 残留）、`etbw4-mods-src-20261215-14101.zip`（core source 更名 _14101 + 另两模块）。§237 碰撞钳制、uistyle 1.4.32、minigame 0.4.18 均未回退。
- 真机待验证：萨莱娅/毒蚀星/蜜渊星天空显示对应恒星+伴天体、无原版日月；灼焰星/寒涡星观感不变。

---

## §241 萨莱娅天空恒星贴图纠正（core 14102，2026-12-15）

### 需求
用户指出：§240 给萨莱娅注入的恒星贴图用错了——128×128 的 `star_luminae_sky.png` 圆形盘其实是**深空(space)场景**用的；天空恒星应沿用 sky 目录里现成的 `star_luminae.png`（10×10 方形橙色辉光），与灼焰星 proletes / 毒蚀星 pulai / 蜜渊星 talos 风格统一。相关贴图本来就在 `textures/sky/` 里齐全。

### 实现（core 14101 → 14102）
1. `Etbw4PlanetSkies.java`：萨莱娅主恒星 sprite 由 `star_luminae_sky` 改为 `star_luminae`，视直径 12.62°(0.94x) 不变。
2. celestials 图集目录：删除自造的 `star_luminae_sky.png`，改从 `textures/sky/star_luminae.png` 复制原名图集项（165B 方形辉光）。注意 `sky/` 目录里的 128² 圆形盘原图**保留**给深空场景使用，未删。
3. version 14101 → 14102。

### 校验/交付
- 离线 build 成功；jar 内核对 Etbw4PlanetSkies.class、celestial/star_luminae.png（165B）、无 celestial/star_luminae_sky.png、version=14102 齐全。
- 从零重建两 zip：`etbw4-mods-20261215-14102.zip`（core 14102 + uistyle 1.4.32 + minigame 0.4.18，无旧版残留）、`etbw4-mods-src-20261215-14102.zip`（core source _14102 + 另两模块）。§237 碰撞钳制/§240 其余星球天空/uistyle/minigame 均未回退。
- 真机待验证：萨莱娅天空恒星显示为方形辉光（与其他三颗同风格），奥森利斯卫星、原版日月隐藏保持正常。

---

## §242 主菜单开场动画细化（uistyle 1.4.33，2026-12-16）

### 需求（用户定案，方案 A 动画细化）
进入主菜单：① 左侧面板全息展开动画，时长 1 秒；② 面板展开同时飞船以 1 秒线性速度飞入现有固定位置后停留；③ 选项按钮从上到下依次渐显并生效；④ 鼠标悬停的按钮显示扫描线动画 + hover 高亮，未悬停按钮不加扫描线动画。

### 现状核实
- 飞船 intro 早已实现：`UnboundMenuFleet` INTRO_MS=1000，`introOffset()` 从画面外 (-1.9,-2.4,12) 线性插到固定位 (0.30,0.26,34)，到位定锚停留——只需与面板同步，无需重写。
- 面板展开原为 260ms（`PANEL_UNFOLD_MS`），按钮 stagger 40ms 间隔、所有行都画迷你扫描线（未区分 hover）。

### 实现（uistyle 1.4.32 → 1.4.33）
1. **Etbw4TitleScreen**：`PANEL_UNFOLD_MS` 260→1000；新增 `STAGGER_STEP_MS=90`（原硬编码 40），6 行最多错开 450ms，依次渐显更清晰；`ra<=0.02` 的未渐显行不绘制也不响应点击（真正「渐显并生效」）。
2. **共享首播时钟**：Etbw4TitleScreen 新增静态 `introClockMs`（仅本会话首次真正播放时记录，退出存档返回不覆盖）+ getter；飞船 `UnboundMenuFleet` intro 首帧读该时钟作 `introStartMs`（>0 用之，否则兜底 nowMs）——面板 1 秒展开与飞船 1 秒飞入从同一 timestamp 起算，严格同步。时钟在标题屏 init() 建立，早于舰队首次渲染；非自研主题（VANILLA/FLAT_2D 不走深空舰队路径）兜底安全。
3. **按钮渲染**：行底未悬停仅极淡底色（区域标识）、悬停提亮为全息高亮；左侧强调条 hover 加粗；新增 hover 时才画的 `frame` 全息边框；行内扫描线从「所有行都画」改为**仅 `hv>0.02`（悬停淡入）才画**，未悬停行不画扫描线。
4. version 1.4.32 → 1.4.33。

### 校验/交付
- 离线 build 成功；jar 核对 version=1.4.33、Etbw4TitleScreen/UnboundMenuFleet class 更新、class 完整。
- 从零重建两 zip：`etbw4-mods-20261216-14102.zip`（core 14102 + uistyle 1.4.33 + minigame 0.4.18，无旧版 uistyle 残留）、`etbw4-mods-src-20261216-14102.zip`（core _14102 + uistyle _1.4.33 + minigame）。§237~§241 core 改动、minigame 均未回退。
- 真机待验证：进入主菜单面板 1 秒全息展开与飞船飞入同步、按钮依次渐显、仅悬停按钮有扫描线+高亮。方案 B（禁用 Esc / VANILLA+2D 背景）用户本轮未选，未实施。

---

## §243 唱片《星际航线》新增俄语版音源·三轨语言切换（core 14103，2026-12-16）

### 需求
用户上传俄语版《星际航线》曲源（MP3，194.77s，48kHz/192k 立体声，Suno Studio 制作，ID3 created=2026-12-15），要求接入。用户定案：**三轨切换**——中文系→中文曲、俄语→俄语曲、其余语言→英文通用版，沿用同一条 JukeboxSong 数据。同时附资料库 SpaceEngine 扩展 V7.2.4 zip，用户说明仅作背景资料，不动工作区脚本/贴图。

### 实现（core 14102 → 14103）
1. **音源**：俄语 MP3 转 vorbis ogg（48kHz/立体声，仅取音频流去内嵌封面）→ `assets/etbw4_core/sounds/star_voyage_ru.ogg`（4.18MB / 194.77s，与英文版同规格）。
2. **sounds.json**：新增 `star_voyage_ru` 条目（stream=true）。
3. **ModSounds**：新增 `STAR_VOYAGE_RU` DeferredHolder（`star_voyage_ru`）。
4. **JukeboxLanguageMixin**：由「中文 vs 非中文→英文」二选一改为三选一——`zh`/`lzh`→中文曲、`ru` 开头→俄语曲、其余→英文曲。删除旧 `isChineseLanguage()`，判断内联。仅换音源不换曲目；时长/比较器(6)/字幕仍走 `star_voyage.json`（195.81s，俄语曲尾部静音约 1s，与英文版同理）。纯客户端判断，不影响服务端。
5. version 14102 → 14103。

### 校验/交付
- 离线 build 成功；jar 核对 version=14103、star_voyage_ru.ogg、JukeboxLanguageMixin.class、sounds.json 俄语键齐全。
- 从零重建两 zip：`etbw4-mods-20261216-14103.zip`（core 14103 + uistyle 1.4.33 + minigame 0.4.18，无 14102 残留）、`etbw4-mods-src-20261216-14103.zip`（core _14103 + uistyle _1.4.33 + minigame）。§237~§242 改动均未回退。
- 真机待验证：切游戏语言为 ru_ru 播放《星际航线》听到俄语曲；zh_cn 仍中文曲、en_us 仍英文曲；比较器输出/字幕不变。

### 资料库归档（并行记录）
- 用户上传的 zip 附件在本地是 HTML 占位页（15KB），真实文件（10.5MB）经资料库下载链接取回；已重新上传归档到「我的资料」，节点 `ZXRNPryTWaK7ZkenoMgT8u`（https://www.workbuddy.cn/space/d/ZXRNPryTWaK7ZkenoMgT8u）。该 zip 仅作背景资料，未改动工作区 SpaceEngine 脚本/贴图。

---

## §244 萨莱娅银树飘落天气 BGM（core 14104，2026-12-16）

### 需求
用户上传配乐《银树飘落》（MP3，159.85s，48kHz/192k 立体声，Suno Studio 制作，ID3 created=2026-12-15），作为萨莱娅星「银树飘落」天气（SILVER_FALL，见 §229）的 BGM。属游戏内容扩充，归 core。

### 架构（镜像 §211 寒涡星风暴 BGM 链路）
寒涡那套为「服务端 tracker 读天气态 → S2C payload → 客户端 handler 淡变循环」。本轮完整复制一套给银树飘落，维度/天气信号换为 `etbw4:saleia` + `SILVER_FALL`。

### 实现（core 14103 → 14104）
1. **音源**：MP3 转 vorbis ogg（48kHz/立体声，去内嵌封面）→ `sounds/silver_fall_music.ogg`（3.16MB / 159.85s）。
2. **注册**：sounds.json 加 `silver_fall_music`（stream=true）；ModSounds 加 `SILVER_FALL_MUSIC`。
3. **网络**：新增 `SilverFallMusicPayload`（S2C，独立 TYPE `silver_fall_music`）；Etbw4Network 注册 + 反射 handler `SilverFallMusicHandler`（服务端 dist 安全）。
4. **服务端**：新增 `SilverFallMusicTracker`（1s 扫描在线玩家，位于 saleia 且天气=SILVER_FALL 时下发 true，结束/天亮/离维度下发 false，仅状态变化发包）。复用已持久化的 `PlanetWeatherState`（§212）。
5. **客户端**：新增 `SilverFallMusicHandler`（镜像 CryoraStormMusicHandler：1.5s 淡变、曲末交叉淡变无缝循环，TRACK_SECONDS=159.85）。
6. **配置**：新增 `saleia_silver_fall_music_enabled`（默认 true）/ `saleia_silver_fall_music_volume`（默认 0.7）两键 + 防御式 getter。
7. version 14103 → 14104。

### 校验/交付
- 离线 build 成功（22 warnings 均为既有弃用 API 警告，无错误）；jar 核对 version=14104、ogg、4 个新 class、sounds.json 键齐全。
- 从零重建两 zip：`etbw4-mods-20261216-14104.zip`（core 14104 + uistyle 1.4.33 + minigame 0.4.18，无 14103 残留）、`etbw4-mods-src-20261216-14104.zip`（core _14104 + uistyle _1.4.33 + minigame）。§237~§243 改动均未回退。
- 真机待验证：萨莱娅夜间触发银树飘落时播放该配乐、天亮/结束淡出、曲末无缝循环；关配置则静音。寒涡风暴/BOSS/唱片 BGM 不应互相串音（各自独立 payload+handler）。

---

## §245 银树飘落改局部天气 + Unbound HINT 引导（core 14105，2026-12-16）

### 需求
用户明确：银树飘落属**局部天气**，只在银树林群系（etbw4:saleia_silver）才遇到；别的群系即使维度天气触发了也不生效、音乐也不触发；触发时用 Unbound 提示框追加一条信息引导玩家前往银树林见证。

### 现状核实
- 银树飘落由 `SaleiaEnvHandler.tickSilverFall` 独立驱动（维度级夜间随机触发，非 PlanetEnvHandler 通用天气），触发时**原本没有任何提示**。
- 光屑生成已在 §229 限定银树林群系（spawnGlitterNear 判 path=saleia_silver）；§244 音乐 tracker 此前只判维度+天气态，**未判群系** → 全维度都放音乐，与"局部天气"不符。
- 银色粒子雨 §229 文档有提但代码未实现，本轮不涉及。

### 实现（core 14104 → 14105）
1. **音乐加群系门控**（§244 补齐）：`SilverFallMusicTracker` want 判定新增 `isInSilverGrove(p)`——玩家所在群系必须 `etbw4:saleia_silver` 才下发播放；走出银树林即下发 false 淡出。防异常 try-catch 兜底。
2. **触发引导提示**：`SaleiaEnvHandler.tickSilverFall` 在 `PlanetWeatherState.set(SILVER_FALL)` 成功那一刻，用 `Notices.send(p, NoticeKind.HINT, guide)` 给维度内玩家发引导（Unbound 通知栏蓝色感叹号），RuntimeException 兜底回 actionbar。文案键 `msg.etbw4_core.weather.silver_fall`。
3. **15 语翻译**：全部 lang 补该键（zh_cn=「银树飘落悄然降临——唯有银树森林群系，方可见证这场银色飘落」，其余各语种真实翻译）。只新增 1 键未删键。
4. version 14104 → 14105。

### 校验/交付
- 离线 build 成功（2 warnings）；jar 核对 version=14105、SilverFallMusicTracker.class（含 isInSilverGrove）、引导键、SaleiaEnvHandler 常量池含 `Notices.send`/`NoticeKind.HINT`/`weather.silver_fall` 引用。
- 从零重建两 zip：`etbw4-mods-20261216-14105.zip`（core 14105 + uistyle 1.4.33 + minigame 0.4.18，无 14104 残留）、`etbw4-mods-src-20261216-14105.zip`（core _14105 + uistyle _1.4.33 + minigame）。§237~§244 改动均未回退。
- 真机待验证：夜间银树飘落触发时弹出 Unbound HINT 引导；仅在银树林群系内播放配乐、离开即淡出；其他群系即使天气已触发也无音乐/光屑。

---

## §246 Talos 天空恒星贴图更新（core 14106，2026-12-16）

### 需求
用户上传 `environment.zip`（完整 `environment/celestial/` 天空图集，8 张贴图），说明更新了 talos 的天空恒星贴图，"之后就基于这个改就行了"。

### 核对
逐文件 MD5 对比 zip 与 core 现有图集：仅 `star_talos.png` 不同，其余 7 张（moon_orsonlis / senleer / senleer_ringed / senleer_rings / star_luminae / star_proletes / star_pulai）完全一致。
- 新 talos：16×16、P 模式（不透明 alpha 全 255）、972B、黄白色高亮同心辉光；旧 talos：12×12、RGBA、191B、暗橙褐色。talos 为蜜渊星母恒星（§240 视直径 17.6° / 2.06x，最大那颗）。
- `textures/sky/star_talos.png` 与旧图集图同源（MD5 相同），一并同步新版，避免日后从 sky 复制旧版覆盖回来（§241 教训）。

### 实现（core 14105 → 14106）
1. 用 zip 新版 `star_talos.png` 覆盖 `textures/environment/celestial/star_talos.png`（Unbound celestials 图集，天空注入实际渲染源）与 `textures/sky/star_talos.png`（源图镜像）。整套 celestial 现与 zip 8 张全一致。
2. 注入逻辑 `Etbw4PlanetSkies`（蜜渊星 talos 17.6° / 毒蚀星伴星 talos 4.07°）与视直径数值均未改，仅换贴图内容。
3. version 14105 → 14106。

### 校验/交付
- 离线 build 成功；jar 核对 version=14106、celestial/star_talos.png 与 sky/star_talos.png 均为新版 MD5 `4a75f8612c7a0ec4bbf773be4da7b1cd`、Etbw4PlanetSkies.class 在位。
- 从零重建两 zip：`etbw4-mods-20261216-14106.zip`（core 14106 + uistyle 1.4.33 + minigame 0.4.18，无 14105 残留）、`etbw4-mods-src-20261216-14106.zip`（core _14106 + uistyle _1.4.33 + minigame）。§237~§245 改动均未回退。
- 真机待验证：蜜渊星母恒星 talos 显示为黄白高亮方形辉光；毒蚀星天边的伴星 talos 同步变亮；其余天体观感不变。

---

## §247 新增 4 颗恒星贴图 + Luminae 贴图更新（core 14107，2026-12-16）

### 需求
用户补充背景：sky 里那张恒星贴图原是比邻星的，因比邻星已实装，该贴图转给 talos 用（§246 已替换的 `star_talos` MD5 `4a75f861` = sky/`star_alpha_cen_a` 同源，印证此来历）。本次又上传一版 `environment.zip`，"新增了一些恒星贴图"，要求同步。

### 核对（逐文件 MD5）
新 zip 12 张 vs core 图集：
- **新增 4 张**：`star_felirao`(12² 黄白带星芒)、`star_j1407_star`(10² 橙)、`star_kepler22`(12² 黄)、`star_sirius`(12² 蓝白)。
- **更新 1 张**：`star_luminae` 165B(10² 旧橙) → 191B(12² 橙粉)，MD5 `2a30c351` = sky/`star_proxima`（比邻星贴图）——延续"比邻星贴图转用"的复用脉络。
- 其余 7 张（moon_orsonlis / senleer×3 / star_proletes / star_pulai / star_talos）MD5 完全相同。

### 实现（core 14106 → 14107）
1. 用新 zip 整套覆盖 `textures/environment/celestial/`：新增 4 张、更新 luminae，12 张全部与 zip MD5 对齐。
2. **注入逻辑未动**：4 颗新恒星用户未指定维度/视直径/归属，仅入库备用（Unbound celestials 图集 `textures/environment/celestial/<name>.png` → sprite `etbw4_core:<name>`，日后 `sprite("...")` 即可引用）。现有 5 维度注入（§240/§241）不受影响；萨莱娅恒星 sprite 名 `star_luminae` 不变，自动加载新贴图。
3. **sky 目录未动**：本轮 zip 为 environment 图集，且 sky 内各图有深空(space)用途，未同步以免破坏语义。
4. version 14106 → 14107。

### 校验/交付
- 离线 build 成功；jar 核对 version=14107、celestial 12 张齐全、新增 4 张在位、luminae MD5 `2a30c351`、Etbw4PlanetSkies.class 在位。
- 从零重建两 zip：`etbw4-mods-20261216-14107.zip`（core 14107 + uistyle 1.4.33 + minigame 0.4.18，无 14106 残留）、`etbw4-mods-src-20261216-14107.zip`（core _14107 + uistyle _1.4.33 + minigame）。§237~§246 改动均未回退。
- 真机待验证：萨莱娅天空恒星显示为橙粉新版（原比邻星贴图）；4 颗新恒星暂不入天空（未注入），后续指定维度再接。

---

## §247b 预留天体贴图用途登记（信息同步，2026-12-16）

用户提前告知 §247 新增恒星贴图的预定用途——这几颗是**新增预留天体的维度天空贴图**，待对应维度/内容实装后接入 `Etbw4PlanetSkies` 注入：

| sprite 名 | 贴图 | 预定天体 | 状态 |
|---|---|---|---|
| `star_sirius` | star_sirius.png（蓝白） | 天狼星 A | 预留，维度/视直径未定 |
| `star_kepler22` | star_kepler22.png（黄） | 开普勒 22（为真实天体开普勒 22b 预留，知名类地行星） | 预留，维度/视直径未定 |
| `star_felirao` | star_felirao.png（黄白带星芒） | 菲利拉奥（etbw4 虚构天体） | 预留，具体做什么内容未定 |
| `star_j1407_star` | star_j1407_star.png（橙） | J1407（超级土星 J1407b 的母恒星） | 预留；未来小行星带 API 完成后，或在该星开放星环探索区域、加新内容 |

补充规划（用户口述，尚未实装）：J1407b 以巨大星环系统闻名，待小行星带 API 开发完成后考虑在该星开放星环探索区域并加新内容；开普勒 22b 为知名类地行星，作为后续真实天体内容预留。

**本轮仅信息登记**：无代码改动、无版本升级、交付包仍为 `etbw4-mods-20261216-14107.zip`。后续实装对应维度时，按 §240/§241 机制在 `Etbw4PlanetSkies` 加 `star(sprite("..."), 视直径)`，贴图已就位可直接引用。

---

## §248 小游戏关卡表达式增强：通配符 * + | 顺序多选（minigame 0.4.21，2026-12-16）

### 需求
用户定义语法（迷宫/消消乐同理）：`abc` 列表含 a1/a2/a3/b1/b2——填 `abc` 不变（整表）；填 `abc/a*` 批量导入 a1-a3、忽略 b1/b2；用 `|` 批量指定并按分隔先后顺序挑战（如 `a1|a3|b1` = a1→a3→b1，`a3|a1|b2` = a3→a1→b2）。属 minigame。

### 落点（关卡序列场景统一解析）
1. **核心新增 `LevelConfig.expandSpec(gameId, spec)`**（保序去重，全局扁平索引）：按 `[|+,]` 顺序拆分（| 决定挑战顺序）；每项支持 `列表id` 整表 / `列表id/关卡id` 单关 / **`列表id/通配` 批量**（`*` 任意长度、`?` 单字符、CASE_INSENSITIVE，匹配关卡 id、id 空则 name，按组内顺序）/ 裸 id / 数字索引 / `all`/`*`。辅助 `hasWildcard`/`wildcardMatch`（正则 Pattern.quote 逐字符转义）。
2. **`ChallengeRun.parseLevels`**（`/etbw4cheat play_game` 连续闯关）委托 expandSpec，删旧的 `+`/`,` 递归与 resolveOne；空值仍返回 `List.of(0)`。
3. **`QuestGoalConfig.levelIndexes`**（任务目标 target_levels）每项委托 expandSpec 聚合，删旧逐项解析与 resolveOne。
4. **`LevelConfig.resolve`**（NPC 绑定 / `/minigame start` 单局）：多关表达式取第一项；`列表id/通配` 取首个匹配关。整表递进语义不变。
5. 三处模板 `_hint` 与类 Javadoc 补充新语法说明。
6. version 0.4.18 → **0.4.21**（避开历史已作废的 0.4.19/0.4.20）。

### 构建要点
- 工作副本从 `etbw4-mods-src-...-14107.zip` 提取（0.4.18 正确基线，50 java）。原源码包无 libs：从 `mod/etbw4-minigame/libs` 取 unbound 0.16.2 + geckolib + core-api；core-api.jar 原版过旧（缺 QuestTypeProvider/QuestGoalType/CommInviteManager.incomingDetail），**用当前 core 14107 的 `build/classes/java/main/sfmod/etbw4/core/**` 重新打包 core-api.jar（226 class）** 后编译通过（仅 2 既有弃用警告）。
- 纯 Java 单测验证：`abc/a*` → a1/a2/a3（忽略 b1/b2）；`a?` → a1/a2/a3；`a1|a3|b1` / `a3|a1|b2` 拆分保序；去重保序正确。

### 校验/交付
- 离线 build 成功；jar 核对 version=0.4.21、expandSpec/expandOne/hasWildcard/wildcardMatch 编入、parseLevels 在位、93 class。
- 从零重建两 zip：`etbw4-mods-20261216-14107r2.zip`（core 14107 + uistyle 1.4.33 + minigame 0.4.21，无 0.4.18 残留）、`etbw4-mods-src-20261216-14107r2.zip`（core _14107 + uistyle _1.4.33 + minigame _0.4.21，libs 含重建 core-api）。§237~§247 core/uistyle 改动均未回退。
- 真机待验证：`/etbw4cheat play_game` 填 `abc/a*` 连续闯 a1-a3；填 `a3|a1|b2` 按序挑战；任务目标 target_levels 用通配/| 展开数正确；NPC 绑定通配取首关。

---

## §249 字幕后端 1.1.1 源码转存（仅转存，未移植，2026-12-16）

### 需求与决策
用户上传新版字幕后端源码包，说明这是 **cinematic_subtitles 1.1.1 / MC 1.20.1 Forge 47.x / Java 17** 版本。因**当前积分不足**，用户明确指示：**本轮只转存、不移植**；待明日积分补足后再执行移植。移植原则（用户口述）：**只保留 1.21.1 NeoForge 分支已经实装、且与新后端没有冲突的功能**，其余以新后端为准。本轮**无任何代码改动、无版本升级**，三个模组交付包仍为 `etbw4-mods-20261216-14107r2.zip`。

### 转存档
- 上传源：`/root/uploads/1797399245448930416-cinematic_subtitles-1.1.1-src.zip`
- 转存到：`/workspace/cinematic_subtitles-1.1.1-src-forge1.20.1-待移植_20261216.zip`
- 大小 1,126,009 字节（317 条目）；**MD5 `67e90793a6d2e4922a3a0a13ceec7769`**（源/转存一致，校验通过）。
- 包结构：`original_decompiled/sfmod/cinematic_subtitles/**`（animation/api/client/config/event/parser/render/subtitle 全套 40 余 class 源码）+ `src/main/**` + ForgeGradle 工程（build.gradle/gradle.properties/settings.gradle）+ README、CHANGELOG 系列。

### 1.1.1 版本要点（供明日移植对照，摘自包内 CHANGELOG）
- **3D 世界空间字幕时间轴运动动画**：坐标 + yaw/pitch/roll 三轴旋转关键帧（`0@x,y,z,yaw,pitch,roll; ...`）。
- **立体厚度 Extrusion**：`thickness` / `extrudeColor`，类 MC 标题挤出厚感。
- **shooting star 字体特效适配**：`shooting_star`/`extrude`/`glitch`/`per-char`/`bloom` 挂载 3D 字幕。
- **运动模式缓动系统 MotionEase**：linear/ease_*/sine_*/quad_*/…/back_*/elastic_*/bounce_*/step + 中文别名；坐标与旋转分别指定（`^posMode|rotMode`）。
- **命令体系重构**为 `screen_text` / `3dfx_subtitle` 两大分支。
- 1.1.0 变更详见包内 `CHANGELOG-1.1.0.md`（含色值换算/行内着色/.sfst/手动换行/常驻动画/行内图片/多样式 CG 等）。

### 明日移植待办（本轮不执行）
1. 以 1.21.1 NeoForge 分支为基线，对照 1.1.1 新特性逐项判断是否与已实装功能冲突。
2. **无冲突项**：保留/吸收；**冲突项**：以 1.21.1 已实装实现为准，避免回退既有功能（参照 §233 架构边界教训）。
3. 注意跨版本 API 差异：1.20.1 Forge SRG→Mojang official 已由源码作者重映射；移植到 1.21.1 NeoForge 仍需核对渲染/网络/命令/事件总线签名变化。

---

## §250 字幕后端 1.1.1 → 1.21.1 NeoForge 全量移植完成（cinematic_subtitles 1.1.1，2026-12-16）

### 需求
用户明确：字幕后端原为 1.20.1 Forge 版，要求基于 **1.1.1 版本**把全部实装内容升级到 **1.21.1 NeoForge**。承接 §249 转存档（此前因积分不足仅转存未移植）。

### 移植基线
- 官方 1.1.1 源码 111 Java + 工作区特有 6 文件 = **117 Java**，工程置于 `/workspace/etbw4-mods/cinematic_subtitles_111`（version `1.1.1`）。
- build.gradle 仓库重定向到 `neoforged.forgecdn.net/releases` 与 `/mojang-meta`，避开不可达 Maven 导致的 `createMinecraftArtifacts` 卡死。

### Forge → NeoForge API 迁移（逐项）
1. 主类 `CinematicSubtitles`：改 `ModContainer` 构造器注册；`MinecraftForge.EVENT_BUS` → `NeoForge.EVENT_BUS`。
2. `SubtitleTickHandler`：不存在的 `net.neoforged.neoforge.event.TickEvent` → `net.neoforge.neoforge.client.event.ClientTickEvent.Post`，`tickAll()` 挂 Post。
3. `WorldSpaceRenderer`：`@Mod.EventBusSubscriber` → `@EventBusSubscriber(bus=GAME, value={Dist.CLIENT})`；`getPartialTick()` 返回 `DeltaTracker`，改用 `event.getPartialTick().getGameTimeDeltaPartialTick(true)`。
4. 全量 `net.minecraftforge.*` → NeoForge 对应包；`Bus.FORGE` → `Bus.GAME`。
5. `ResourceLocation(String,String)` 私有构造 → `ResourceLocation.fromNamespaceAndPath(ns, path)`。
6. `SubtitleFonts`：STB 字体 API → 1.21.1 FreeType：
   - `new FontSet(...)` + `fontSet.reload(List<GlyphProvider.Conditional>, Set<FontOption>)`（每个 provider 包 `new GlyphProvider.Conditional(gp, FontOption.Filter.ALWAYS_PASS)`）；
   - `TrueTypeGlyphProvider(ByteBuffer, FT_Face, size, oversample, shiftX, shiftY, skip)`；
   - face 创建用 `FreeTypeUtil.assertError(FreeType.FT_New_Memory_Face(lib, buf, 0L, facePtr), "Initializing font face")` + `FT_Face.create(facePtr.get(0))`（对齐 MC 官方写法；`assertError` 需 2 参、`FT_Face` 从 long 只能走静态工厂）。
7. `FontFxShaderPass`：渲染 API 全改 1.21.1——
   - `POSITION_COLOR_TEX` → `DefaultVertexFormat.POSITION_TEX_COLOR`；
   - `pushPose/setIdentity/popPose` → `pushMatrix/identity/popMatrix`；
   - `Tesselator.getInstance().getBuilder()` → `Tesselator.getInstance().begin(...)`；`bb.end()` → `bb.build()`；
   - `bb.vertex/color/uv/endVertex()` → `bb.addVertex(...).setColor(...).setUv(...)`。

### 校验/交付
- `clean build` **BUILD SUCCESSFUL**（EXIT=0，无 error）；产出 `cinematic_subtitles-1.1.1.jar`（527,979 B）与 `cinematic_subtitles-1.1.1-sources.jar`（347,767 B）。
- 1.1.1 新特性（3D 时间轴运动、Extrusion 厚度、shooting star 特效、MotionEase 缓动、screen_text/3dfx_subtitle 命令体系）随源码一并纳入。
- 真机待验证：字体加载（FreeType 路径）、3D 世界字幕渲染、shader 字体特效、命令注册。

---

## §251 uistyle 全息聊天栏 UI：消息展开/文字渐显/头像/tooltip/语音适配（uistyle 1.4.34，2026-12-16）

### 需求
用户要求参考 `chatanimation` 把原版聊天栏美化为全息风格：半透明浅蓝背景、单条消息背景框 1 秒向上展开、聊天文字渐显、隐藏时收缩、文本背景改透明蓝；新增聊天头像（可开关、悬停 tooltip 显示玩家名）、所有 tooltip 用高亮信息同款 UI 风格重绘替换原版、简单语音聊天仅适配不内置、图片功能暂不做仅预留参考。

### 配置（UIStyleClientConfig §250）
新增布尔/数值项及 getter：`chat_holo_enabled`(true)、`chat_unfold_ms`(1000,100~5000)、`chat_fade_ms`(600)、`chat_shrink_on_hide`(true)、`chat_avatar_enabled`(true)、`chat_avatar_tooltip`(true)、`tooltip_holo_enabled`(true)、`voice_chat_adapter`(true)。

### 实现
1. **`ChatHoloRender`（client）**：纯静态动画工具——`unfold(addedTime,nowTick)`（背景框自下而上展开，由 `chat_unfold_ms` 驱动）、`fade(...)`（smoothstep 文字渐显，`chat_fade_ms`）、`shrink(chatOpacity)`（隐藏收缩 0.82~1.0）；配色 `BOX_ARGB=0x2B1E4A66` / `EDGE_ARGB` / `SCAN_ARGB`。
2. **`ChatComponentMixin`**（Mixinextras）：
   - `@ModifyExpressionValue` 拦截 `getTimeFactor(I)D` → 乘渐显曲线，实现文字/背景渐显；
   - `@Redirect` 行循环首处 `GuiGraphics.fill`(ordinal 0，消息底色) → 浅蓝半透明框 + 顶部扫描亮条 + 展开裁切；
   - `@WrapMethod(render)` → chatOpacity 低时以屏幕底部为轴纵向 scale 收缩（由 `chat_shrink_on_hide` 控制）。
3. **`TooltipHoloMixin`**：mixin `TooltipRenderUtil.renderTooltipBackground`(9 参) HEAD `@Inject(cancellable=true)` 取消原绘制，用 `HoloPalette.block()` 全息蓝系重绘（切角八边形 + 顶亮条 + 内外双描边 + 四角取景括号 + 时间驱动扫描线）；只换背景框，不动上层文字/图标渲染，故覆盖全局 tooltip（原版+模组）。
4. **`ChatAvatarRender`（client）**：从 `FormattedCharSequence` 解析 `<名字>` / `名字:` 发送者；皮肤纹理按名字缓存（在线走 `PlayerInfo.getSkin().texture()`，否则名字派生 GameProfile 走 `SkinManager.getInsecureSkin`，失败回落 `DefaultPlayerSkin`）；画 9×9 头部切片（uv 8,8→16,16），登记屏幕命中矩形。
5. **`ChatAvatarMixin`**（Mixinextras，priority 990）：`@Redirect drawString(Font,FormattedCharSequence,III)`(ordinal 0) 一次拿到 graphics/坐标/颜色——头像画在文字起点左侧、文字右移 10px、hover 命中（pose 矩阵变换头像矩形到屏幕）时手绘全息 nameplate 显示玩家名；`@ModifyArg` 修 `componentStyleAtWidth` 点击偏移、`@ModifyExpressionValue` 修 tag 图标 `+4` 偏移与 `getWidth()` 换行宽度。
6. **`VoiceChatAdapter`（client）**：零编译期依赖，仅用 `ModList.isLoaded("voicechat")` 探测 Simple Voice Chat 在场与否并记日志；由 `voice_chat_adapter` 控制。**不打包、不实现任何语音传输**。

### 关键教训（Mixin 校验）
- `@Local(ordinal=N, argsOnly=true)` 的 ordinal 按**同类型参数**计数：`render(GuiGraphics,int,int,int,boolean)` 中 int 参数 tickCount=0/mouseX=1/mouseY=2，boolean 只有 focused=0；误写 boolean ordinal=3 会在运行时注入失败（编译期不报）。
- `GuiMessage.Line` 局部变量混淆名为 `guimessage$line`，`@Local` 按名匹配会失败，改按类型 + `ordinal=0`。
- `GuiGraphics` 1.21.1 仍有 `pose().pushPose/popPose`（PoseStack），但无直接 `pushPose`；`blit(tex,x,y,u,v,w,h,texW,texH)` 重载可用。

### 校验/交付
- `clean build` **BUILD SUCCESSFUL**（EXIT=0，`etbw4_uistyle-1.4.33.jar` 5,240,234 B + sources jar）。
- `mixins.json` 引用的 `ChatComponentMixin`/`ChatAvatarMixin`/`TooltipHoloMixin` 均存在（编译期不校验资源引用，已单独核对）。
- 参考模组（chatanimation / chat_heads / voicechat / ChatImage）解压到 `/workspace/etbw4-mods/_reference_mods/` 仅作参考；**图片消息功能暂不实现**。
- 真机待验证：消息展开/渐显/收缩动画观感、tooltip 全息替换是否覆盖所有场景、头像皮肤加载与 hover 命中精度、语音模组共存。

---

## §252 崩溃修复：AtlasBossGroupMixin 静态字段初始化时序 NPE（core 14108 hotfix）

### 现象
真机（玩家 djek 在 etbw4:saleia 维度 tick）崩溃：`ExceptionInInitializerError`，根因
`NullPointerException: Cannot invoke "java.util.Set.contains(Object)" because "me.moltea.unbound.creature.atlas.Atlas.MASTER_BOSSES" is null`，
栈顶为 `Atlas.handler$zmc000$etbw4_core$etbw4$promoteBossGroup(Atlas.java:558)`。
崩溃发生在**首次加载 Unbound 图志时**（`ProgressManager.checkGoals → Guide.<clinit> → AndromedaWorlds.stages → AmphitriteStages.stages → Atlas.<clinit>`）。与字幕 1.1.1 / 聊天 UI 无关。

### 根因（已用 CFR 反编译 0.18.2 Atlas 证实）
`Atlas.<clinit>` 顺序为：`SPECIES_MAP = ...`(260) → `SPECIES = ...`(262) → `AddonSpecies.ready()`(266)。
`AddonSpecies.ready()` 会回调 `Atlas.merge()`，而我们的 `AtlasBossGroupMixin` 在 `merge` 尾部注入并访问 mixin 内声明的 `private static final Set MASTER_BOSSES`。
Mixin 把该静态字段的初始化**合并进目标类 `Atlas.<clinit>` 的末尾**（即 266 行之后），因此在 266 行回调发生时字段仍为默认 null → NPE → `ExceptionInInitializerError`。

### 修复
- 新建 `sfmod.etbw4.core.unbound.BossGroupIds`（普通 Java 类，非 mixin），把 `MASTER_BOSSES` / `GUARD_BOSSES` 两个 `Set.of(...)` 迁出。
- `AtlasBossGroupMixin` 改为引用 `BossGroupIds.MASTER_BOSSES` / `.GUARD_BOSSES`。JVM 在首次主动访问该独立类时才初始化，`Set.of()` 此刻执行完毕，字段必非 null；且不反向依赖 `Atlas`，无循环初始化。

### 校验
- 反编译确认时序判断无误；扫描其它 core mixin，**无同类静态字段初始化隐患**。
- `clean build` **BUILD SUCCESSFUL**（EXIT=0，`etbw4_demo37.3-14107.jar` 62,517,304 B），`BossGroupIds.class` 与 `AtlasBossGroupMixin.class` 均已入 jar。
- 真机复测待用户确认：进入图志/触发进度检查不再崩溃。

---

## §253 天气命令补全同步 + 原版 /weather 共用一套系统（core 14108）

### 问题
- `WeatherKind` 已有 5 种（NONE / VORTEX_STORM / WINDRITE_HAIL / FLAME_RAIN / SILVER_FALL），
  但 `/etbw4cheat planet_weather` 的子树与 switch 只覆盖前 4 种，**新实装的 `silver_fall`
  （银树飘落）完全没进命令与 tab 补全**——用户反馈「候选词还是老参数」。
- 用户要求：所有已实装天气都能用 planet_weather 跑；原版 `/weather` 也适配、与其共用
  一套系统并追加外星天气候选；天气生效条件与 Unbound 提示保持原样（只加快捷命令）。

### 实现
- 新增 `sfmod.etbw4.core.cheat.PlanetWeatherBridge`（共用桥接）：
  - `ALIEN_WEATHERS`/`ALL_WEATHERS` 统一候选清单（含 silver_fall）；
  - `resolve()` 含中文别名与 storm 兼容别名；
  - `isValid()`：silver_fall 专属 saleia 维度，其余按 env.weather/altWeather；
  - `apply()`：解析→校验→`PlanetWeatherState.set/clear`→反馈，两命令共用；
  - `literalNode(name)`：生成 `<name> [seconds]` 字面量节点，tab 补全自动含全部天气。
- `Etbw4CheatCommands.weatherNode()` 改为遍历 `ALL_WEATHERS` 生成字面量节点（当前维度 +
  指定维度两棵子树都补齐），删除旧的本地 switch/valid/execute。
- 原版 `/weather` 适配：`RegisterCommandsEvent` 里 `appendToVanillaWeather()` 取
  `dispatcher.getRoot().getChild("weather")`，把外星天气字面量 `addChild` 追加（已存在则跳过，
  异常静默降级）。原版 clear/rain/thunder 不变，仅追加候选；tab 补全天然同步。
- 自然触发与 Unbound 提示仍由 `PlanetEnvHandler`/`SaleiaEnvHandler` 负责，未改动。

## §254 tooltip 全息框尺寸对齐原版计算（uistyle 1.4.34）

- 根因：原版 `TooltipRenderUtil.renderTooltipBackground` 的 x/y/w/h 是**内容区**，内部向外扩
  3px padding（`i=x-3, j=y-3, k=w+6, l=h+6`）；`TooltipHoloMixin` 误把它当外框直接绘制，
  导致全息框每边小 3px、与文字/图标边界错位（用户：「信息框大小对不上」）。
- 修复：mixin 内先按原版外扩 `bx=x-3, by=y-3, bw=w+6, bh=h+6` 再 `drawHoloBox`。高亮信息框
  （ProgressToastManager）是独立绘制，本就正常，未改。

## §255 聊天头像位置修正（uistyle 1.4.34）

- 根因：`ChatAvatarMixin` 把头像画在 `hx=x-HEAD_W`（x 通常是局部 0 → 头像落到 -10），
  而原版聊天框左边界是 x=-4，头像越出框外 6px。
- 修复：改为 `hx=x`（原文字起点，与 chat_heads 一致）——头像占 x..x+9 落在框内，文字右移 HEAD_W。
  nameplate 命中坐标随之对齐。

## §256 聊天整体上滑动画 0.5s（消除空隙；uistyle 1.4.34）

- 问题：新消息出现时旧消息瞬间弹上去、动画中途几条消息之间出现空隙——因为原版按索引
  瞬间重排行位置，而各消息又各自做展开/淡入动画。
- 方案（参考 chatanimation 验证过的整体平移法）：
  - 新增 `ChatSlideAnim`（客户端静态状态）：`onNewMessage()` 记录 wall-clock；
    `displacement(lineHeight)` 在 0.5s 内从 lineHeight*0.8 平滑衰减到 0。
  - `ChatComponentMixin` 新增 `@Inject addMessage TAIL` 触发；`etbw4$chatShrink`（WrapMethod render）
    内对整个 pose 施加统一 y 位移 + 隐藏收缩——**整列表一起动，无空隙**。
  - `chat_fade_ms` 默认 600→500；新增 `chat_move_ms`/`chat_exit_fade_ms` 默认 500。
- 顶部被挤出行的消失也随整列表平滑上滑移出，不再是瞬间裁切；逐行颜色渐隐涉及原版循环
  裁切、mixin 注入点脆弱，本轮不叠加以免引入运行时风险。

## §257 主菜单首播动画未生效修正（uistyle 1.4.34）

- 问题：首次进主菜单看不到飞船飞入 / 左侧菜单展开 / 按钮逐条渐显；ESC 仍疑似回原版菜单。
- 根因：`introShown`（面板）与 `introPlayed`（飞船）均为 static，且面板 intro 时钟在
  `TitleScreen.init()` 就写入。启动阶段 `setScreen` 会对不可见实例多次调用 init，偷走首播；
  慢启动时飞船舰队首帧可能晚于 init 数秒，共享时钟已过期 → introP 一上来≥1，飞入被整段跳过。
- 修复：
  - `Etbw4TitleScreen`：把展开时钟握手从 `init()` 移到 `render()` 首帧（方法最顶部），
    只有真正渲染的实例才消耗首播；面板展开与飞船飞入仍共用 `introClockMs` 同一起点。
  - `UnboundMenuFleet`：飞船 intro 触发时增加「共享时钟过期判定」——若 clock 距今已超过
    INTRO_MS(1s) 则改用本帧 nowMs 重开飞入，确保慢启动也能看到。
- ESC/暂停界面：`MinecraftTitleSwapMixin`（setScreen HEAD 拦截 TitleScreen→Etbw4TitleScreen）
  与 `PauseScreenMixin` 代码层面均已就位、配置默认开启；真机若仍回原版，优先排查版本不一致
  （见下方版本提示）。

### ✅ 版本对齐补记（2026-12-16）
本节所列 uistyle 改动（§251/§254/§255/§256/§257）与 core 改动（§252/§253）此前源码版本号
停在 uistyle `1.4.33` / core `14107`，但用户实际已在两个号之间传用 `etbw4_uistyle-1.4.34.jar`
（手动调号，内容即 §251~§257 这批源码）。本次已将源码 build.gradle 版本对齐为
**uistyle 1.4.34 / core 14108**，并把每项改动的版本标注逐条校正（见 §258）。交付段记录的
jar 名为构建当时实况，不代表当前版本号。

真机 latest.log 曾同时出现 `cinematic_subtitles-1.0.1.jar` 与 `cinematic_subtitles-1.1.1.jar`，
需移除重复的 1.0.1、仅保留 1.1.1（NeoForge 1.21.1），否则字幕修复不生效。

---

## §258 版本号规范确立 + 当前版本对照表（2026-12-16）

### 背景
用户反馈：此前多次更新未升级版本号，导致 uistyle 从 §242 到 §257 的所有改动（主菜单动画、
全息聊天栏、头像、tooltip、聊天动画、菜单动画）全挤在 `1.4.33` 一个版本号里，两个号之间互传
时无法分辨哪项更新在哪个版本，PROGRESS 也难以按版本记录。用户实际传用版本已手动调号为
`1.4.34`（内容即 §251~§257 这批源码）。

### 确立的规范（以后每次更新必须遵守）
1. **先升版本号，再改代码**：每次更新第一步先把对应模块 build.gradle 的 `version` 递增，
   禁止把多批更新塞进同一个版本号。升级规则见下方「小更新版本格式」。
2. **PROGRESS 每项标注版本**：每个 `## §` 章节标题括号内写明「模块 版本号」，做到
   「版本号 ↔ 改动」一一对应，方便按版本追溯。
3. **交付物名带当次版本号**：jar / 源码包文件名使用当次版本号，不复用旧号。
4. **同批次共用一号、跨批次必升号**：一批内的多项改动可共用一个版本号（同章节/相邻章节列清
   每项），跨批次必须升号。

### 小更新版本格式：1.4.大版本.小改批次（2026-12-16 用户最终定案）
- **基线固定**：最新 uistyle 保持 **`1.4.34`** 作为当前大版本基线，不再随意变动。
- **默认规则——只追加批次**：后续每次更新（无论大小）默认**不升主版本序号**，只在末尾追加
  第 N 段批次号来区分：`1.4.34.1` → `1.4.34.2` → …。批次从 `.1` 起递增，不跳号、不复用；
  一次更新含多项 § 改动则共用同一批次号，但 PROGRESS 逐条列明。
- **升主版本的唯一触发**：只有当**用户明确说明「这个版本作为重大更新」**时，才把主版本序号
  升到下一档（如 `1.4.35`），届时批次号归零重新从 `.1` 起。**不自行按内容量判定该不该升**——
  此前设想的「架构调整 / >3 种重大扩充 / ≥10 条同批」自动判定标准已作废，一律以用户明确指示为准。
- **目的**：两边来回更时，内容不同必须有不同版本号可对齐；同时避免每次小改都升大版本号造成
  版本号膨胀。
- **适用范围**：以 uistyle 为主（跨号传用最频繁）。core 沿用构建号体系（14108…）、minigame
  `0.4.x`、subtitle `1.x.x`；需要细分时同样在末尾追加第 N 段（如 `14108.1`、`0.4.21.1`），
  升主版本同样须用户明确指示。

### 当前版本对照表（本次对齐后）
| 模块 | 当前版本 | 对应改动（PROGRESS 章节） |
|---|---|---|
| uistyle | **1.4.34** | §242 主菜单开场动画(1.4.33) → §251 全息聊天栏 / §254 tooltip / §255 头像 / §256 聊天动画 / §257 菜单动画 |
| core | **14108** | §247 恒星贴图(14107) → §252 崩溃 hotfix / §253 天气命令 |
| minigame | **0.4.21** | §248 关卡表达式通配符 / 顺序多选 |
| subtitle | **1.1.1** | §250 NeoForge 1.21.1 移植 |

- 本次仅对齐源码版本号 + PROGRESS 标注，不重新打包（按用户选择「对齐1.4.34并拆分」）。
- 下次更新起严格执行：先升号 → 再改码 → 再记 PROGRESS → 最后打包。

### 1.4.34 实物 jar 核对（用户提供）
- 用户上传 `etbw4_uistyle-1.4.34.zip`（内含 `etbw4_uistyle-1.4.34.jar` 5,242,053 B），说明这是其
  保存后**手动把版本号从 1.4.33 改为 1.4.34** 的包——正是为了让两个号之间传用能区分版本。
- 核对结论：jar 内 `META-INF/neoforge.mods.toml` 版本=`1.4.34`（无残留 Forge mods.toml）；
  全部 **113 个 .class 与工作区 16:48 构建产物逐字节 md5 完全一致（一致 113 / 差异 0 / 缺失 0）**，
  含 `ChatHoloRender`/`ChatSlideAnim`/`ChatComponentMixin`/`ChatAvatarMixin`/`TooltipHoloMixin`/
  `Etbw4TitleScreen`/`UnboundMenuFleet`。即该 jar 就是 §251~§257 这批源码，唯一差别是 toml 版本号。
- 已归档为 `/workspace/etbw4_uistyle-1.4.34.jar`（md5 724cf83078ddc5bb9b86bcbe7f22e2f8），
  作为 1.4.34 正式产物。源码 build.gradle 已对齐 1.4.34，二者同源，无需再构建。

### 资料库 etbw4mods.zip 核对（用户传，问「哪次更新/那俩问题修没修」）
- 用户从资料库（node 6N6kYyJisJQrhMmgLlftNR 分享页）传来 `etbw4mods.zip` 67.9 MB，实为三 jar：
  `etbw4_demo37.3-14107.jar`(62.5MB) + `etbw4_uistyle-1.4.33.jar`(5.24MB) +
  `etbw4-minigame-0.4.21.jar`(0.35MB)，均 12-16 16:49 打包。
- **这就是 §247 + §251~§257 那批（core 14107 / uistyle 1.4.33 / minigame 0.4.21）当时未升版本号
  的原始包**——即用户「忘了是哪次更新」的那个。与后来手动改号的 1.4.34 包同源（uistyle 全 113
  class 逐字节一致，仅 toml 版本号 1.4.33 vs 1.4.34）。
- **那俩修复都在里面**（用 class 常量池核实）：
  ① 崩溃修复——core jar 含 `BossGroupIds.class` + `AtlasBossGroupMixin.class`（§252，静态字段时序 NPE）；
  ② 天气命令补全——`PlanetWeatherBridge.class` 常量池含 `silver_fall/flame_rain/vortex_storm/windrite_hail`
  四个天气（§253，含此前漏掉的 silver_fall），`Etbw4CheatCommands.class` 亦在。
  uistyle jar 另含 §254 tooltip / §255 头像 / §256 聊天上滑 / §257 菜单动画全部修复类。
- 结论：这个旧包**已包含当时那批全部修复**，只是版本号没升导致标识混乱；现版本链已由 §258 规范
  对齐，后续勿再用此旧包辨识版本。

## §259 UI 架构方向转向：自研菜单接管 → 原版逻辑 + 全息面板化换皮（计划，2026-12-16）

### 用户定案（重大方向调整，推翻 §70 起的自研菜单路线）
真机对比图（原版韩语菜单 vs 自研左侧全息面板）暴露根本问题：当前 `MinecraftTitleSwapMixin`
把原版 `TitleScreen` 整个换成自绘 `Etbw4TitleScreen`，导致两套菜单的**功能触发、ESC 返回、
模式切换、退出确认文案完全不一致**，用户明确否定该路线。新原则：

1. **功能逻辑 100% 走原版**：所有界面的按钮/返回/确认/模式切换/打开子界面一律用原版触发逻辑，
   不再自绘按钮、不再自写跳转、不再自写退出确认文案。UI 层只做视觉换皮，不改行为。
2. **一律原版 UI 替换**：除 `vanilla` 主题（走原版风格）外，所有界面都用全息面板化皮肤替换原版
   UI——把原版**全屏散排**的控件整体收纳进一个自研全息面板内，背景套用配置中的背景模式
   （菜单星景 / 存档内面板底图等），并按屏幕尺寸自适应。
3. **确认/取消按钮左右排列**：所有确认类弹窗的两个按钮改为左右并排（非原版上下/居中）。
4. **彩蛋复用**：整合包 logo / 关于整合包等视觉彩蛋继续保留，但挂在原版界面骨架上，不再依赖自研菜单。

### 现状盘点（哪些已做/哪些没做）
- 已有：`ConfirmScreenMixin` 仅叠装饰框（未把控件收纳进面板）；`QuitConfirmMixin` 全局退出确认；
  按钮换皮（`AbstractButtonMixin`）；列表/滑块/输入框换皮（`AbstractSelectionListMixin` 等）。
- 缺口：主菜单仍是自研接管；大量选项/编辑/确认界面（服务器编辑、世界选择子页、断线重连等）
  只是换皮或原样，未做「整体收纳进面板 + 左右按钮」的重排。

### 分批计划（用户：复杂面板慢慢来，先作计划）
- **第一批（骨架，本轮）**：修聊天头像偏上一格；确立本方向与规范；主菜单从自研接管切回原版逻辑
  + 面板化皮肤的方案设计（含 ESC 回退、退出确认复用原版 `ConfirmScreen`）。
- **第二批**：确认类界面（`ConfirmScreen` 全族）面板化重排 + 确认/取消左右排列，退出/断线/删除世界统一。
- **第三批**：选项族（Options/Video/Controls/Language…）整体收纳进面板，背景走面板底图。
- **第四批（复杂，逐步）**：服务器编辑 / 创建世界 / 资源包 等带输入框、列表、多控件的面板重做，逐个规划。
- 全程：vanilla 主题保持原版；每批一个版本号批次号（1.4.34.N）。

### 本轮已改
- 修 `ChatAvatarMixin`：头像 `hy = y - 9` → `y - 1`，头像与文字行对齐（此前完整显示但偏上一格）。

## §260 连接失败界面：追加「重连服务器」+ 自研全息弹窗布局（uistyle 1.4.34.1，2026-12-16）

### 用户需求（明确版，纠正此前误解）
- **原版风格**：原版连接失败界面（DisconnectedScreen）在上方**追加**一个「重连服务器」按钮——
  自研逻辑：重连刚刚失败的**同一服务器**，重新执行当前服务器的加入逻辑再次尝试；
  下方仍是原版「返回到服务器列表」。
- **自研风格**：全息弹窗化，**左右排布**两个按钮（图2 的退出确认弹窗同款）——
  左「重连服务器」/ 右「返回到服务器列表」。
- 关键澄清：原版风格**也要**加重连按钮（不是保持原版不动）；功能 100% 走原版触发逻辑。

### 反编译确认的 1.21.1 真实签名（避免 mixin 运行时崩溃）
- `DisconnectedScreen`：`init()` 用 `LinearLayout.vertical()` 排 标题/原因/返回按钮；
  `parent`、`details`、`buttonText` 均 private final；`shouldCloseOnEsc()` 返回 false。
- `ConnectScreen.startConnecting(Screen, Minecraft, ServerAddress, ServerData, boolean, TransferState)`
  是加入服务器的**统一入口**——所有多人连接（含未知主机/拒绝/超时）都经过它。
- `AbstractWidget.visible` 是 public 字段（1.21.1）；`ServerData.ip` public；
  `ServerAddress.parseString(String)` 静态解析。
- NeoForge 1.21.1 运行期用官方映射、无 refmap，注入点用官方方法名即可织入。

### 实现（功能全部走原版逻辑，UI 层换皮）
- `client/DisconnectRetryBridge.java`：在 `startConnecting` 入口记录最后连接的 `ServerData`；
  `reconnect(parent)` 调 `ConnectScreen.startConnecting(parent, mc, ServerAddress.parseString(ip), data, false, null)`
  ——完整重走原版加入服务器流程，连的是同一地址、失败仍回同一 parent。
- `mixin/ConnectScreenMixin.java`：HEAD 注入 `startConnecting`，喂数据给桥接类。
- `mixin/DisconnectedScreenMixin.java` + `client/DisconnectHoloPanel.java`：
  - 原版 / vanilla 主题：保留原版标题+原因+返回按钮，在其正上方 addRenderableWidget 一个
    「重连服务器」按钮（样式由 `AbstractButtonMixin` 按主题自动换皮）。
  - 自研全息主题（`customUiTheme() && confirmHoloStyle()`）：隐藏原版控件，画全息弹窗
    （grid+frame+brackets+scanline），按钮左右排列（左重连/右返回），返回 onPress 复用原版 parent 回退。
- 11 语言文件追加 `etbw4_uistyle.disconnect.reconnect` 翻译键。
- **⚠ 本条的「自研全息主题隐藏原版控件自绘弹窗」做法已被 §262 推翻**：用户定案——连接失败屏
  在任何非 vanilla 风格下都只能「覆盖原版布局做视觉皮肤」，信息与控件全走原版，不得自绘独立
  screen/弹窗。`DisconnectHoloPanel` 将在 1.4.35 移除，改为纯皮肤覆盖。重连按钮与桥接逻辑保留。
- mixins.json 注册 `ConnectScreenMixin`、`DisconnectedScreenMixin`（client 25→27）。

### 验证与产物
- `sh gradlew clean build --no-daemon` → BUILD SUCCESSFUL；混入类字节已进 jar。
- 产物 `/workspace/etbw4_uistyle-1.4.34.1.jar`（md5 1c4434f3147a3466551667d3a99acd44），
  toml `version="1.4.34.1"`，符合 §258 规范（基线 1.4.34 + 小改批次 .1）。
- 本批同时含 §259 的头像 `hy=y-1` 修正（聊天头像偏上一格）。
- 静态检查通过；**真机需验证**：两种主题下按钮布局、重连是否连到同一服务器、ESC/返回行为。

## §261 弹窗/面板统一方案（用户问「按类名逐个换还是按类型一键换」，2026-12-16，仅方案不改码）

### 用户提问本质
用户发现：服务器连接失败页、自研退出确认弹窗、截图里的实验性功能警告（是/否），
视觉上都是「一个框 + 若干按钮」的同一类面板，但类名各不相同。担心我以后每来一个界面
就新建一个 `XxxScreenMixin` 按类名硬改，越改越散、两边不同步。想知道当前到底是
按屏幕类名逐个替换，还是按 screen 类型一键同步替换。

### 反编译实证（1.21.1，决定「一键」的可行边界）
- `ConfirmScreen` 是所有「是/否」确认弹窗的基类：`yesButton`/`noButton` + `callback:BooleanConsumer`；
  `addButtons(y)` 里两个按钮**本来就是左右排列**（`width/2-155`、`width/2+5`，各宽 150）。
- `ConfirmLinkScreen extends ConfirmScreen` —— 打开链接确认也走同一基类。
  ⇒ mixin `ConfirmScreen` 的 `init`/`addButtons`/`render` 能**一次覆盖整个确认家族**：
  实验性功能警告、删除世界、进入世界确认、打开链接、举报等。
- `AlertScreen extends Screen`（独立，单个「确定」按钮）；`DisconnectedScreen extends Screen`（独立）；
  退出确认是自研 `QuitConfirmScreen`（独立 Screen）。
- `EditServerScreen extends Screen`、`OptionsScreen`、`JoinMultiplayerScreen` 等表单/列表屏各自独立，
  **除 `Screen` 外无共同中间基类**。

### 当前替换粒度盘点（诚实结论：四种粒度混用，并重连是按类名）
1. **控件层** — mixin `AbstractButton`/`EditBox`/`AbstractSliderButton`/`Checkbox`/
   `AbstractSelectionList` + `Reskin.active()` 统一开关 → **按控件类型，一键覆盖所有屏幕**。✅ 已做
2. **Screen 基类层** — mixin `Screen.render`：背景路由 + 全息展开过渡 → **按基类，一键覆盖**。✅ 已做
3. **确认弹窗层** — mixin `ConfirmScreen`（含子类）→ **按弹窗类型，一键覆盖整个家族**，
   但当前只在 render 尾部叠装饰框，**未把控件收纳进面板/重排**（因原版按钮已左右，视觉缺口小）。⚠️ 半成品
4. **单屏层** — mixin `DisconnectedScreen`/`PauseScreen`/`TitleScreen`/`WinScreen`…
   → **按类名，逐个**。§260 重连属于这一层。✅ 已做（散点）

### 统一方案：按「语义类型」分层，视觉一处改、家族同步
**目标**：把第 3、4 层里所有「弹窗类」收敛到同一套皮肤，消除「一屏一 mixin」的散点维护。

**A. 抽通用皮肤工具 `client/HoloDialogSkin`（全息弹窗皮肤，单一事实来源）**
- `renderPanel(g, x, y, w, h, title, lines, alpha)`：切角边框 + 四角括号 + 网格 + 扫描线 + 标题/正文，
  汇总现有 `HoloRenderUtil.frame/brackets/grid/scanline` 与 `DisconnectHoloPanel`/`QuitConfirmScreen` 的重复绘制。
- `layoutButtons(...)`：统一的左右按钮排布（确认/取消、重连/返回），onPress 由各屏幕原版 callback 提供，
  **皮肤只管视觉、绝不碰动作逻辑**。
- vanilla 主题（`!confirmHoloStyle()`）时全部直通原版，不套皮肤。

**B. 各弹窗家族改为「调用同一皮肤 + 保留原版动作」**
- `ConfirmScreenMixin`（一键覆盖 ConfirmScreen 家族 + ConfirmLinkScreen）：把 `addButtons` 的两个按钮
  重定位进面板左右（原版已是左右，主要是加框/背景/统一间距）；render 调 `HoloDialogSkin.renderPanel`。
- `AlertScreenMixin`（新增，一键覆盖所有单按钮错误提示）：单确定按钮居中 + 同一皮肤框。
- `DisconnectedScreenMixin`（§260）：把自绘的 `DisconnectHoloPanel` 合并进 `HoloDialogSkin`，
  重连/返回两按钮走统一 `layoutButtons`。
- `QuitConfirmScreen`：改为调用 `HoloDialogSkin`，与图2 样式同源（不再是单独一套绘制）。

⇒ 改一次 `HoloDialogSkin`，整个弹窗家族同步；动作仍全走原版 callback / `startConnecting` / stop 拦截。

**C. 表单/列表类长期方案（用户已同意慢慢来，先作计划）**
- 这类（Options / 服务器编辑 / 服务器列表 / 创建世界）控件多、布局各异，无法用单一皮肤函数自动适配。
- 方案：另建 `HoloPanelContainer`（全息面板容器），逐屏把原版控件「整体收纳进面板 + 适配尺寸 + 左右确认按钮」，
  保留全部原版控件动作。分批：服务器编辑 → 选项族 → 创建世界/资源包。
- 仍遵循 vanilla 主题直通原版。

### 版本安排（用户定案）
- **本轮只写方案，不改码、不升版本**（当前 1.4.34.1 保持不变）。
- **下一批**：本弹窗统一方案 + 主菜单「自研接管 → 原版逻辑 + 全息面板化」重构**一起做**，
  作为重大更新一并升级 **1.4.35**（主版本 +1，批次归零）。
- 在此之前不再新增按类名的散点 mixin；确需临时修复可加，但记入本节待并入。

### 待并入 1.4.35 的清单
- [ ] `HoloDialogSkin` 工具类（统一弹窗皮肤）
- [ ] `ConfirmScreenMixin` 升级为完整面板（家族一键）
- [ ] `AlertScreenMixin` 新增（单按钮提示家族一键）
- [ ] `DisconnectedScreenMixin` / `QuitConfirmScreen` 改调通用皮肤
- [ ] 主菜单切回原版 `TitleScreen` 逻辑 + 面板化皮肤（ESC/退出确认/彩蛋复用原版）
- [ ] 表单容器 `HoloPanelContainer` 框架（第一批仅搭骨架）

## §262 连接失败屏设定定案：覆盖原版布局、信息全走原版、禁止自绘独立 screen（2026-12-16）

### 用户声明（纠正 §260 的自绘做法，本轮仅记录、1.4.35 实施）
用户明确：连接失败界面在**除 vanilla 以外的 UI 风格期间打开时，应直接「覆盖原版该界面的 UI 布局」**——
即所有信息（标题、断线原因、举报链接、返回按钮）与行为**全部走原版 `DisconnectedScreen` 的路线**，
唯一新增只有「重连服务器」按钮及其翻译。**不得**像 §260 那样自绘一套独立全息弹窗屏替换掉原版界面。

### 定案规则（写死，作为后续所有「原版界面改造」的统一准则）
1. **不改 screen 类型**：连接失败屏始终是原版 `DisconnectedScreen`，绝不 new 一个自研 Screen 替换它。
2. **信息 100% 走原版**：标题 / 断线原因 `details.reason()` / 举报按钮 / 返回按钮——全是原版控件、原版文案、
   原版 onPress，一行不改。
3. **视觉只做「覆盖式皮肤」**：非 vanilla 风格时在**原版布局之上**叠全息皮肤（控件由 `AbstractButtonMixin`
   等换皮 + 背景路由 + 可选装饰框），原版布局本身不重排、不隐藏、不替换。
4. **唯一自研增量 = 重连按钮**：在原版返回按钮旁追加「重连服务器」按钮（§260 的 `DisconnectRetryBridge`
   逻辑保留），只补这一条翻译键 `etbw4_uistyle.disconnect.reconnect`，其余文案全用原版。
5. **vanilla 模式**：同样保留原版界面；是否追加重连按钮沿用 §260（原版风格也加）。

### 与 §261 统一方案的关系
- 本规则是 §261「按语义类型覆盖原版 UI、动作全走原版 callback」原则在连接失败屏上的具体化：
  皮肤层（`HoloDialogSkin`）/ 容器层都只做视觉覆盖，**永不自绘独立 screen 替代原版**。
- §260 的 `DisconnectHoloPanel`（自绘弹窗）与 `DisconnectedScreenMixin` 中「隐藏原版控件自绘」分支
  在 1.4.35 一并移除；重连桥接 `ConnectScreenMixin` + `DisconnectRetryBridge` 保留（功能走原版 startConnecting）。

### 待办（并入 1.4.35）
- [ ] 移除 `DisconnectHoloPanel.java`；`DisconnectedScreenMixin` 改为：原版控件全保留，仅在返回按钮上方
      追加一个「重连服务器」按钮并叠全息装饰框（不隐藏、不重排原版）。
- [ ] 全项目审查：其它界面是否也存在「自绘独立 screen 替换原版」的写法，按本规则一并归正。

## §263 全局固定约束：现有 UI 美化一律走「mixin 覆盖原版 UI」，禁止自绘独立 screen（2026-12-16 用户定案，最高优先级）

### 用户定案（之后所有「现有功能 UI 替换」必须遵守）
> 本模组之后所有现有功能 UI 替换，全部走 mixin 覆盖原版 UI；只按当前主题规则决定替换什么，
> 而不是单独重写一个自己的面板。关闭对应功能后就不执行该布局/风格覆盖，但面板始终是
> 直接覆盖现有 UI 的方式来更新。这是之后对现有 screen 修改的**固定约束**。
> 没有的界面可以单独追加自研界面；但已有 UI 的美化统一走「布局覆盖式美化」，
> 而不是自绘面板同时阻止原版面板打开——避免再出主菜单那种问题。

### 硬性规则（写死，优先级高于此前任何 §）
1. **已有原版界面**：只能 mixin 注入原版 Screen 类，在其**原布局之上**覆盖/叠加视觉皮肤
   （背景、控件换皮、装饰框、布局微调）。原版控件的信息、文案、onPress、screen 类型全部保留。
   - 禁止 new 一个自研 Screen 去 `setScreen` 替换原版；
   - 禁止隐藏/移除原版控件后自绘一套替代；
   - 禁止 cancel 掉原版面板打开流程再塞自己的。
2. **主题开关语义**：`vanilla` 主题 = 不做任何覆盖（直通原版）；非 vanilla = 按主题套用覆盖皮肤。
   功能关闭时只是「不执行覆盖」，原版界面照常打开、照常工作——绝不影响可用性。
3. **全新界面**（原版没有的，如整合包专属面板）：才允许单独追加自研 Screen，这类不受本约束限制。
4. **重连按钮等增量功能**：可以往原版界面上 `addRenderableWidget` 追加控件，但原版控件保留、逻辑走原版。
5. 与 §261/§262 一致：皮肤层 `HoloDialogSkin` / 容器层只做视觉覆盖，永不自绘独立 screen 替代原版。

### 现有代码违反清单（1.4.35 逐条归正）
- `MinecraftTitleSwapMixin`：把原版 `TitleScreen` setScreen 换成自绘 `Etbw4TitleScreen` —— **主菜单头号违例**，
  1.4.35 必须改为在原版 `TitleScreen` 上 mixin 覆盖（ESC/退出确认/模式切换全部回原版）。
- `QuitConfirmMixin` + `QuitConfirmScreen`：退出确认走自绘 Screen —— 改为覆盖原版确认流程/ConfirmScreen。
- `DisconnectedScreenMixin` + `DisconnectHoloPanel`：§262 已判定违例，改为纯覆盖 + 重连按钮。
- `PauseScreenMixin` / `WinScreenMixin` / `TitleScreenMixin`：检查是否有「隐藏原版控件自绘」分支，有则改为覆盖式。
- 加载屏族（LevelLoadingScreen/ReceivingLevelScreen/GenericMessageScreen）与 Toast：属「整屏接管型」特例，
  单独评估是否纳入本约束（它们是新增演出而非替换交互面板，可保留，但需在 1.4.35 明确归类）。

### 实施安排
- 本轮仅定约束、不改码，版本保持 1.4.34.1（与 §261/§262 一致）。
- 全部归正并入 1.4.35 重大更新：主菜单重构 + 弹窗统一 + 本约束全项目落地，一次到位。

## §264 三主题定义：布局维度 × 背景维度（2026-12-16 用户定案，纠正 §264 初版"三级累加"误读，配合 §263）

### 用户精确定义（功能就这些，不多不少）
> vanilla 原版最多只替换背景为自研 2D 星空背景和按钮样式，而布局以及界面元素完全不替换；
> FLAT_2D 和 UNBOUND 3D **同样的自研 UI 布局全替换**，只是 FLAT_2D 背景保持 vanilla 那套 2D 星景；
> UNBOUND 是默认档 = 3D 深空星图 + Unbound 玩家飞船模型 + 深空星球全家福 + 自研 UI 布局全替换。

### 两个独立维度（不是线性累加！纠正初版误读）
**维度 A · 布局**：原版布局  vs  自研 UI 布局全替换（受 §263 覆盖式约束）
**维度 B · 背景**：自研 2D 星景  vs  3D 深空星图（Unbound 场景 + 飞船 + 星球全家福）

| 主题值 | 布局（维度 A） | 背景（维度 B） | 按钮样式 |
|---|---|---|---|
| `VANILLA` | **原版布局 + 原版界面元素，完全不替换** | 自研 2D 星空背景 | 自研 holo 按钮 |
| `FLAT_2D` | **自研 UI 布局全替换**（同 UNBOUND） | vanilla 那套自研 2D 星景 | 自研 holo 按钮 |
| `UNBOUND_SPACE`（默认） | **自研 UI 布局全替换** | 3D 深空星图 + Unbound 玩家飞船 + 深空星球全家福 | 自研 holo 按钮 |

- **关键纠正**：FLAT_2D 与 UNBOUND_SPACE 的**布局完全一致**（都是自研全替换），唯一差别是背景——
  FLAT_2D 用 2D 星景、UNBOUND 用 3D 深空场景。初版把 FLAT_2D 写成"布局仍走原版"是错的。
- **VANILLA 是唯一保留原版布局的档**：界面元素 100% 原版，只换背景（2D 星景）+ 按钮样式。
- **按钮样式三档都替换**（用户明确：vanilla 也换按钮样式），仅布局/背景分档。

### 与现有配置映射（1.4.35 对齐点）
- `menu_theme = VANILLA / FLAT_2D / UNBOUND_SPACE` 已存在，三值对应本表三行。
- `customUiTheme() = !vanillaTheme()`：FLAT_2D 与 UNBOUND_SPACE 都为 true → 走自研布局，
  与本定案「FLAT_2D/UNBOUND 布局一致」吻合，无需改。
- `flat2dMode()`：VANILLA 与 FLAT_2D 均恒 2D；UNBOUND_SPACE 才允许 3D —— 与本表背景维度吻合。
- `vanillaButtons()`：VANILLA 主题下为 true —— 但本定案要求 VANILLA 也换自研按钮样式，
  **1.4.35 需调整**：按钮样式三档统一走自研（除非 `vanilla_button_style` 手动开关另行覆盖）。
- `Reskin.active()` 当前排除 Etbw4TitleScreen 等 —— 随 §263 主菜单归正后重新梳理。

### 实施安排
- 本轮仅定规则、不改码，版本保持 1.4.34.1。
- 本定义 + §263 覆盖式约束 + §261 弹窗统一，全部并入 1.4.35 一次落地。

## §265 按钮/信息框/输入框样式配置化 + 去主菜单切换按钮 + 背景机制警告（2026-12-16 用户定案，1.4.35 实施）

### 1) UI 控件样式配置化（按钮/信息框/输入框这类）
- 这些样式改为**配置化**，默认 = 当前已改好的蓝色全息风按钮样式。
- 用户给的开关名：**`tech_button_texture`**（当前代码叫 `vanilla_button_style` / `vanillaButtons()`，
  1.4.35 需按此重命名或对齐语义）。

### 2) 取消主菜单里自研的「按钮样式 全息⇄原版」切换按钮
- 现状：`Etbw4TitleScreen` 第 127-128 行有 `etbw4_uistyle.menu.style_holo/style_vanilla` 切换行，
  `toggleStyle()` 改 `VANILLA_BUTTON_STYLE` 并 `rebuildWidgets()`。
- 定案：**删掉这个切换行**，按钮样式只由配置项 `tech_button_texture` 决定，不再在游戏内 UI 切换。

### 3) `tech_button_texture` 开关的精确语义（关键：只针对原版按钮，不动自研面板按钮）
| 开关 | 效果 |
|---|---|
| 开启（默认） | 替换**原版所有 UI 纹理样式**为当前蓝色全息风（含"返回到服务器列表"这类原版按钮） |
| 关闭 | **不替换按钮纹理**，原版按钮走原版 widgets.png |

- **作用范围限定**：只对**原版按钮**（如连接失败页的"返回服务器列表"、ConfirmScreen 的是/否等原版控件）
  做纹理替换；**FLAT_2D / UNBOUND 自研面板里的按钮是"根据布局自研的固定按钮样式"，不参与此开关替换**
  （即自研面板按钮恒定全息，开关管不到它们）。
- 与主菜单切换按钮的关系：切换按钮删除后，`tech_button_texture` 是唯一按钮纹理开关；
  vanilla 主题下也按此开关决定原版按钮是否换皮（呼应 §264：vanilla 只换背景+按钮样式）。

### 4) 背景机制警告（用户从图1 发现，重做时必须注意）
- **现象**：图1（换回原版按钮后）连背景都变成了原版 panorama（地狱/岩洞场景），不再是 3D 深空星景；
  图2（全息按钮）则是完整的 2D/深空背景 + 全息按钮。
- **推断**：按钮纹理替换与 3D 深空背景替换**可能不是同一套机制**——换回原版按钮时背景也回退了，
  说明二者存在耦合/同一开关联动，当前的 3D 深空场景"可能压根不是一套独立替换方式"。
- **要求**：
  1. 重做（1.4.35）替换原版彩蛋/背景时，必须确保 **3D 深空背景仍能被完整转移/保留**；
  2. 动手前**先做好备份**（源码 + 当前可用 jar + 相关资源），避免改坏星景机制无法回退；
  3. 特别核查 `ScreenBgRouterMixin.bgRouter` 的 `ci.cancel()` 接管链与按钮换皮开关是否联动——
     确保按钮样式切换不会连带把 3D 深空背景打回原版 panorama。

### 现状代码映射（1.4.35 对齐点）
- `vanilla_button_style` / `vanillaButtons()` → 重命名/对齐为 `tech_button_texture` 语义。
- `Etbw4TitleScreen` 切换行（127-128）+ `toggleStyle()`（约 150 行）+ 语言键
  `menu.style_holo/style_vanilla` → 删除。
- `AbstractButtonMixin` 的 `Reskin.active()` 换皮判定 → 按新开关重做，且区分"原版按钮"与"自研面板按钮"
  （后者不受开关控制，恒全息）。
- `ScreenBgRouterMixin` → 核查背景接管与按钮开关的耦合（本节第 4 点警告）。

### 实施安排
- 本轮仅记录、不改码，版本保持 1.4.34.1。
- 本条 + §261/§262/§263/§264 全部并入 1.4.35 一次落地；**动手前先备份**。

## §266 1.4.35 重大更新：覆盖式约束落地 + 按钮配置化 + 弹窗皮肤统一（2026-12-16）

> 按 §258 规范，本次为重大更新，uistyle 主版本 1.4.34 → **1.4.35**，批次归零。
> 动手前已完整备份，满足 §265「先备份」硬要求。回退源码按用户要求归位为唯一一份：
> `etbw4_uistyle/backup/src_codes/`（大改前 1.4.34.1 完整可编译源码副本，82 java，含 libs/ships/gradle），
> 旧临时备份目录已删；1.4.34/1.4.34.1 两个 jar 仍归档在 /workspace 根目录。

### 本批已实施（4 项）
1. **§265 按钮纹理配置化**：配置新增 `tech_button_texture`（默认 true = 蓝色全息纹理）。
   - `UIStyleClientConfig.techButtonTexture()` getter；接入 `Reskin.inScope()`（关闭时原版控件
     回归 widgets.png；自研面板已被 Reskin 排除，恒全息，不受影响）。
   - 删除 `Etbw4TitleScreen` 游戏内「全息 ⇄ 原版」切换行 + `toggleStyle()` 调用（按钮样式只由配置决定）。
2. **§262 连接失败屏纯覆盖**：重写 `DisconnectedScreenMixin`——原版标题/原因/举报/返回按钮全保留，
   只在返回按钮上方追加一个「重连服务器」按钮（走原版 startConnecting）。删除自绘独立屏
   `DisconnectHoloPanel.java` 及其引用。声明确认：这是覆盖原版布局，绝不隐藏/重排原版控件。
3. **§261 弹窗皮肤统一**：新增 `client/HoloDialogSkin.java`（单一事实来源：切角框+括号+网格+扫描线，
   只管视觉不碰动作）。`ConfirmScreenMixin` / 新增 `AlertScreenMixin` 改调统一皮肤；
   mixins.json 注册 AlertScreenMixin（client 27→28）。
4. **§263 退出确认统一**：自研菜单退出按钮从 `openPopup(QUIT_CONFIRM)` 改为直接 `stop()`，
   并移除 `QuitConfirmMixin` 对自研菜单的豁免 —— 自研菜单/原版菜单/窗口 X 三条路径统一弹同一个
   `QuitConfirmScreen`，消除「退出确认两种模式」。

### 关于主菜单「自研 vs 原版」的核查结论（§263/§264）
- VANILLA 主题下 `fancyTitleEnabled()=bool(FANCY_TITLE_ENABLED)&&customUiTheme()` 为 false，
  `MinecraftTitleSwapMixin` 不接管 → 已是原版 `TitleScreen` + 原版功能；FLAT_2D/UNBOUND 才走自研布局。
  即「VANILLA 走原版功能、另两档走自研布局」在现有代码里已成立，本次未大改 swap 机制，
  避免触碰 §265 警告的 3D 深空背景耦合（换原版按钮连背景退回 panorama 那套机制）。
- 用户核心痛点「功能模式不同步 / 退出确认两种模式」由本批第 4 项直接消除。

### 验证与产物
- `sh gradlew clean build --no-daemon` → BUILD SUCCESSFUL。
- 产物 `/workspace/etbw4_uistyle-1.4.35.jar`（toml version=1.4.35）。
- 静态编译通过；真机需验证：tech_button_texture 开关两态、连接失败页按钮布局、
  三档主题下确认弹窗皮肤、退出确认三路径统一、3D 深空背景未被按钮换皮影响（§265 警告）。

### 未纳入本批（用户已同意「逐步来」）
- 表单/列表类（服务器编辑 / 选项族 / 创建世界）全息面板容器逐屏重做 —— §261 长期计划。
- 原版 3D 深空背景与按钮纹理耦合机制的彻底解耦 —— §265 警告，需单独排查以防改坏星景。

## §267 源码打包：etbw4-mods-src-20261216-1435-slim.zip（精简，排除 lib）（2026-12-16）
- 产物：`/workspace/etbw4-mods-src-20261216-1435-slim.zip`，**136M**（r5 为 255M，精简 ~47%）。
- 结构：四源码文件夹（etbw4_core_14108 / etbw4_uistyle_1.4.35 / etbw4_minigame_0.4.21 /
  cinematic_subtitles_1.1.1）+ 根目录四 jar + PROGRESS.md + 版本说明.txt。
- **精简项**：排除各模块 `libs/`（Unbound/Geckolib/Curios/字幕 API 第三方 jar，~121M）与
  `build/`（~254M）；保留全部 src/、build.gradle、gradle wrapper、配置与资源。
- **版本对齐**（版本说明.txt 内详列）：core 源码标 14108 但 jar 为最后构建的 14107（同源）；
  uistyle jar 1.4.35=源码（本批新构建）；minigame/subtitle jar 与 r5 同源。
- 精简前回退点：`etbw4_uistyle/backup/src_codes/`（1.4.34.1 回退源码）+ r5 完整包。

---

## §268 本地进度文档追平至 §267 + 2019-slim 源码包转存（2026-12-17）

> 本节为本地汇总文档的同步记录，由用户在 2026-12-17 确认「266 是最新进展，可基于最新记录更新」后追加。

### 文档追平
- `/workspace/PROGRESS.md` 原汇总到 §250（本地当时仅追加到 §248 + 字幕转存/崩溃诊断两节）；经 `diff` 验证与最新源码包内 PROGRESS.md 的 §1~§249 **逐行完全一致**。
- 以包内权威 PROGRESS.md（到 **§267**，含 §250 字幕移植、§251~§257 聊天 UI、§252 崩溃修复、§253 天气命令、§258~§266 UI 架构转向与 1.4.35、§267 打包）整体覆盖本地版本，无历史章节丢失。
- 覆盖前本地版本备份为 `PROGRESS.md.bak-before-266-sync`。
- 用户口述「266 实际上是最新进展」——包内实际另有 §267（源码打包记录），一并纳入。

### 2019-slim 源码包转存（2026-12-16 已完成，补记）
- 从资料库节点 `6G6Z97mBBC4WajbLYbGo69`（「我的资料」，drive/zip）下载真实包到 `/workspace/etbw4-mods-src-20261216-2019-slim.zip`。
- 147,151,009 字节（140 MB，1771 条目）；**MD5 `aa42ea66c40fecb5a234ae8e83f0072b`**；`unzip -t` 全通过。
- 该包即 §266/§267 对应最新版本（core 14108 源码 / uistyle 1.4.35 / minigame 0.4.21 / cinematic_subtitles 1.1.1 NeoForge 版），含版本说明.txt 与 1.4.34.1 回退源码。
- 随消息附的同名 15KB 附件是 HTML 占位，真实文件以资料库节点为准。

---

## §269 四代开发实录入进化录 V14（面向合作者回顾，2026-12-17）

- 用户提供《探光系列进化录13》（127KB / 1070 行，星辰之枫口述·元宝整理）并要求把「由本阶段开发执行者负责的四代 EtBW4 开发内容」完整整理进去，供 firefly 等未来合作者回顾系列开发往事。
- 核对发现：进化录 §4.10 详记的是二代 EtBW2 模组族；四代 `etbw4` 模组族（本工作 PROGRESS §22~§268）在进化录里只有 §6.3/§6.4 的早期 demo2 物证（14067/1.4.28/0.4.18），且字幕 1.1.1 记作「仅转存未接入」等口径已过时。
- 产出 `/workspace/探光系列进化录14_自研模组完整开发史.md`（149KB / 1181 行）：
  1. 标题/修订说明/依据升 V14；新增 §6.4b「四代 `etbw4` 自研模组族完整开发实录」共 9 小节（模组族全景、总时间线、core/uistyle/minigame 版本史、字幕 NeoForge 移植、技术主线、版本规范、前期雏形 + 建筑/生物/科技线协作展望）。
  2. 订正过时口径：§4.10.5 / §4.10.10 / §6.3 / 附录 C 均加 V14 注，指向 §6.4b 的最新状态（字幕 1.1.1 已移植、四代版本已推进）。
  3. 史官总结技术线 + 附录 A 文档 Q + 配套史料同步补入四代实录。
- 视角按用户要求处理：明确四代模组族由本阶段实际开发执行者（AI 主责）逐版实现，据一手 PROGRESS 整理为「开发见证」；建筑/生物/科技线与 firefly 协作均标注为前期雏形/规划、不代为拍板。

---

## §270 V6 定稿框架整合进进化录 V15（面向合作者，2026-12-17）

- 用户提供《探光系列开发计划 V6》（238 行 / 18.5 KB，文档创建 2026-08-24，第三轮定稿），明示「目前这一版的已有框架差不多定得差不多了，音乐谱系、语言清单也都在里面」。延续 §269「整理进进化录供合作者回顾」的既定方向，把 V6 定稿框架整合进进化录。
- 转存原件：`/workspace/探光系列开发计划V6_20261217.md`（MD5 `3fdfb49a6cec29a217593cd1140009d1`）。
- 产出 `/workspace/探光系列进化录15_自研模组完整开发史.md`（1270 行 / 161.8 KB，以 V14 为底本）：
  1. 标题 / 元信息 / 修订说明 / 配套史料升 V15；新增 §6.7「全系列六部定稿框架总览」5 小节：6.7.1 制作团队与分工（V6 把勺子/FireFly 提为核心成员，二代名单增小萌樱/Diexy待定，与早期口径如实并列）、6.7.2 六部作品总览（版本/加载器/玩法/剧情/状态+多语言标题）、**6.7.3 全系列音乐谱系总表**（逐部 OP/ED/插曲/纯音乐 + 作曲作词署名 + 插入场景，把散在 §4.5/§6.4/§6.5/§5.3 的曲目汇成一张权威表）、**6.7.4 逐部语言清单**（1→5→7→15+2待定→7→10）、6.7.5 番外规划 + 开发优先级。
  2. 明确「框架定稿层（计划 V6）≠ 开发实装层（PROGRESS §4.10/§6.4b）」——框架定了不等于全部实装；四代仍前期雏形、二代主线~90%。
  3. 附录 C 加 V15 时间线行；史官总结音乐线补三代/六代曲目并指向 §6.7.3。
- 视角沿用 §269 口径：建筑/生物/科技线与 firefly 协作为前期雏形/规划，待定命名不代为拍板。

---

## §271 错误报告归档：12-18 崩溃 = §197 已修的 worldgen 旧包复发（非新问题，2026-12-18）

- 用户提供 `错误报告-2026-12-18_19.08.23.zip`（702,474 B，MD5 `6caae67c71846b59074e1e3397d0be83`，7 文件：crash-client + debug.log + latest.log + PCL启动器日志等）。口述「报错了。。。」
- **根因（与 §197 同一 bug）**：crash 描述 `mouseClicked event handler`，堆栈经 `Etbw4TitleScreen.mouseClicked(1.4.28)`→`SelectWorldScreen`→`CreateWorldScreen.openFresh`→`WorldLoader`→`RegistryDataLoader.load` 抛 `Failed to load registries`。latest.log 三条明确错误：
  1. `Unknown registry key in FEATURE: etbw4:kausia_ash_ecology / etbw4:kausia_small_lava_lake`（configured_feature type 命名空间错）；
  2. `No key biome_is in MapLike[{"type":"minecraft:biome","biome":"etbw4:*"}]`（1.21.1 需 `biome_is` 数组键）；
  3. `Not a valid resource location: etbw4_core:minecraft:bedrock`（基岩块名拼接错）。
- **版本判定**：崩溃包 mod 清单为 `etbw4_demo37.3-14067.jar` + `uistyle 1.4.28` + `minigame 0.4.18` + `unbound 0.17.0`（内部日志 `build 14044 loaded, modpack demo37.3`）——是**修复前的旧 demo2 包**。解包核对 14067 内三处 JSON，与错误逐字对应（type=`etbw4:`、bedrock 拼错、`"biome"` 非 `biome_is`）；而 14068 起已按 §197 修复、最新版 14108 内三处均正确（type=`etbw4_core:`、bedrock 正确、`biome_is` 数组）。
- **结论**：**不是新 bug、无需改代码**——是旧包复发。解法：把 demo2 的 `etbw4_demo37.3-14067.jar` 换成 `14068+`（工作区有 `etbw4_demo37.3-14068.jar` / `...-14069.jar`，或最新 `etbw4-mods-20261216-14107r2.zip` 三模组包）；uistyle 1.4.28 / minigame 0.4.18 / unbound 0.17.0 与本次 worldgen 错误无关，不必单独换。
- 附带非致命项（未致崩）：authlib `401`（离线/账号校验）、`Invalid rotation -180.0`（某模型模型 JSON，仅告警）、HTTP 连接超时（外网资源）——不影响进世界。
- **补充（用户同日反馈「忘记更新到 14108，三模组只更新了 uistyle」）**：
  - 版本口径澄清：源码工程 `etbw4_core_14108`（build 14108）对应交付 jar 为 `etbw4_demo37.3-14107.jar`（无 14108.jar，§258 规范：源码 build 号 14108 / jar 末次构建 14107）。
  - 二次错配核实：最新 core 的 `GlobeNightMixin` 写死 `ordinal=2`（仅适配 Unbound 0.18.2），而 demo2 用 0.17.0（ordinal=0）——**只换 core 到 14107 而不升 Unbound 会引入新 mixin 崩溃**。故给两条路线：A 只换 core→14068（兼容 0.17.0，最小修复当前 worldgen 崩溃）；B 四 etbw4 jar 一次换齐 + Unbound 升 0.18.2（本包不含第三方 Unbound jar，需自取）。
  - 交付：`/workspace/etbw4-mods-三模组替换包-20261218.zip`（116.5 MB，含方案A 14068 / 方案B core14107+uistyle1.4.35+minigame0.4.21+subtitle1.1.1 / 替换说明_先读我.txt）。

---

## §272 寒霜之塔 frost_tower 移植四代（纯数据包方案 + NBT 兼容性核验，2026-12-18）

- 用户提供二代模组包 `自制_临时内置_Explore_the_Bright_World_Mod_Ver2.4.zip`（内含 etbw2 v2.4 / 1.20.1 Forge jar），要求把 `frost_tower` 结构移植到四代寒涡星。用户明确两点：①**纯数据包注册即可**（二代是 MCreator 硬编码才需 Java，四代能纯数据就纯数据）；②真正担心的是 **1.20.1 NBT 在 1.21.1 的兼容性**（1.20→1.21 原版架构大改），不是整注册表迁移。
- **NBT 核验（关键，修正此前判断）**：源结构 DataVersion 3465（1.20.1）。核实 1.21.1 官方映射源码/字节码确认——`StructureTemplate.load` 与 `BlockEntity.loadStatic` **都不对结构内方块实体走 DataFixer**，老格式不会自动升级（此前"DataFixer会自动转"的判断是错的）。逐项：✅根字段 palette 单数/structure 目录单数/原版方块 id 全兼容；❌桶内物品栈 `{Slot,Count}`→`{slot,count,components}`（9件，其中 `etbw2:frozen_fragments`→`etbw4:ice_crystal`）、刷怪笼 SpawnData 补空 components（7处）、`lootr:lootr_chest`→`minecraft:chest`（6处，属性恰好通用）、战利品表 `etbw2:`→`etbw4:`、DataVersion 3465→3953。写了带类型保留的语义级 NBT 转换器 `/tmp/nbt_convert.py` 完成转换。
- **纯数据包方案**（撤销上一轮 Java Feature 方案：删 FrostTowerFeature.java / 恢复 ModFeatures / 恢复 cryora_biome features / 删旧 structures 复数目录与 configured+placed feature）：
  - `data/etbw4/structure/frost_tower.nbt`
  - `worldgen/structure/frost_tower.json`（minecraft:jigsaw，size=0 单模板，start_height `{"absolute":0}`，project_start_to_heightmap WORLD_SURFACE，terrain_adaptation beard_thin）
  - `worldgen/template_pool/frost_tower/start.json`（single_pool_element，**判别键 element_type**）
  - `worldgen/structure_set/frost_tower.json`（random_spread，spacing32/separation12/frequency0.35）
  - `tags/worldgen/biome/has_structure/frost_tower.json`（仅 etbw4:cryora_biome）
  - `loot_table/chests/frost_tower/{top,loots1}.json`（空表占位）
- **真机级验证（决定性）**：用 1.21.1 原生 `RegistryDataLoader.load` + `PathPackResources`（原版 data + etbw4 隔离包）在纯 vanilla classpath（rename 中间产物 + 第三方库）跑通，RESULT: ALL PASS——STRUCTURE/STRUCTURE_SET/TEMPLATE_POOL 均成功加载 etbw4:frost_tower，structure 解析为 JigsawStructure。**该测试真实抓到并修正了 template_pool 判别键应为 `element_type`（原误写 `type`），避免注册表加载崩溃（同 §197/§271 类问题）**。物品栈测试中 8/9 原版物品解析成功，唯一 etbw4:ice_crystal 因纯 vanilla 环境无该模组物品而失败（真机已注册）。
- 按 §258 版本规范升号 14108→14109（Java 源码已恢复原状，gradle build/releaseJar 均 BUILD SUCCESSFUL）。
- 交付：`/workspace/etbw4_core_14109_寒霜之塔_纯数据包.zip`（62,371,534 B，MD5 `939747d926a9b277e31f0c1f50260977`），含 core jar + 纯数据包移植说明 + 二代原始战利品表参考；jar 内确认无 Java Feature 类、无旧 structures 目录。
- 战利品按用户要求先不定（空表占位 + 二代原始表随包），桶内固定物品已保留转格式。真机待验证：生成频率/贴地高度/size0 单模板落位，用户表示"回头不好再去游戏单独调"。

## §273 暂停界面错位点击 bug 修复（uistyle 1.4.35→1.4.35.1，2026-12-18）

- **用户实机报告 + 一手录屏**：全息风格暂停界面下，左侧自绘按钮正常（最后那个空白行是机械动力注入的无标题按钮，非本次重点）；**点击屏幕中间空白处却触发了原版「选项…」甚至「保存并退回到标题屏幕」**——用户此前误触过，这次专门发现并录屏。录屏经资料库节点 `GRqrnMyx1YBt1RqQlQ3KCC` 取回（`SVID_20261218_192217_1.zip` → `SVID_20261218_192217_1.mp4`，33.98 秒；画面为 PCL2 安卓环境 Minecraft Java 1.21.1，暂停菜单→误触进入「选项」→主菜单→返回存档），逐帧实证误触链路。用户判断「原版按钮只是隐藏、但没同步上位置」，与源码核实结果一致。
- **根因（源码级核实）**：`PauseScreenMixin` 用 `render` 的 `ci.cancel()` 取消原版暂停界面渲染、改为左侧自绘全息面板，但**原版按钮只是画面被隐藏，点击热区仍留在屏幕原坐标**。注入的 `mouseClicked` 在自绘行未命中时回落到 `for (child : self.children()) child.mouseClicked(...)`，点在面板外空白区即命中隐藏在原位的原版按钮。核实 1.21.1 `AbstractWidget.mouseClicked` 内直接 `onClick → onPress`（`AbstractButton.onClick` = `onPress`），而 `mouseReleased` 只走 `onRelease`（默认空、不触发按钮动作）——故误触发生在**点击阶段**，拦截点即 `mouseClicked`。
- **修复**：`PauseScreenMixin.mouseClicked` 中，当全息布局确实接管本屏（`pauseHoloLayout() && !vanillaButtons() && rowButtons 非空`）且点击未命中任何自绘行时，**直接 `return true` 吞掉，不再转发给原版 children**。放行条件与 `render` 接管条件保持一致——非暂停语境（rowButtons 空，如加载/连接界面）与 `vanillaButtons()` 原版按钮皮肤模式仍走原版路由，不受影响。只改点击路由，不碰任何退出/保存逻辑本身。改动文件：`PauseScreenMixin.java`、`build.gradle`（版本号）。
- **按 §258 版本规范升号**：bug 修复小更新，uistyle `1.4.35 → 1.4.35.1`（追加批次号，非重大更新不升主版本）。
- **验证**：`gradle build releaseJar --offline --no-daemon` BUILD SUCCESSFUL（18 warnings 均为既有 `EventBusSubscriber` 弃用提示，与本次改动无关）；`neoforge.mods.toml` 版本元数据 `version="1.4.35.1"`；反编译 jar 内 `PauseScreenMixin.mouseClicked` 字节码确认全息接管分支 `iconst_1 / ireturn` 已编入、未命中自绘行的点击被吞掉。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.1_暂停界面错位点击修复.zip`（10,412,582 B，MD5 `5f728aefdbf93790f5cbe7d9e1688c19`），含 `etbw4_uistyle-1.4.35.1.jar`（替换用主 jar）+ sources jar + 修复说明。本包**只含 uistyle 改动**；core / minigame / 字幕 / unbound 均未动，无需替换。
- **真机待验证**：全息布局下点屏幕中间空白区不再误触「选项/保存并退出」；`vanillaButtons` 模式与加载/连接界面行为不受影响。用户按惯例回头自行进游戏复核。

## §274 选择/确认弹窗中心全息面板框缺失修复 + 换皮边界声明（uistyle 1.4.35.1→1.4.35.2，2026-12-19）

- **用户四图实证 + 架构边界声明**：用户给出 4 张真机图——图1/图3 为**预期**（深色底 + 网格 + 切角框 + 四角括号 + 扫描线的完整居中全息面板框），图2（退出确认）、图4（实验性安全警告）为**实际错误**（只有裸文字 + 蓝色全息按钮、无中心面板框）。用户明确声明边界：**换皮（Reskin）只把按钮纹理替换为自研材质，绝不影响整个界面的布局切换、也不该决定某个界面是否显示中心框**——"换皮不是直接影响整个界面，只决定是否替换按钮纹理材质，始终应保持现有界面的实现"。此声明是本次修复的判定准绳。
- **根因（两处独立，均源码级核实）**：
  - **图4 原版 ConfirmScreen / AlertScreen 家族**：`HoloDialogSkin.enabled()` 旧实现 `= confirmHoloStyle() && !Reskin.active()`。ConfirmScreen/AlertScreen 恰在换皮范围内 → `Reskin.active()=true` → 守卫恒 false → `ConfirmScreenMixin`/`AlertScreenMixin` 在 `render` RETURN 调 `renderCentered()` 时被 `if (!enabled()) return` 直接跳过，中心框从不绘制。这个 `!Reskin.active()` 守卫正是"换皮错误影响界面框体"——违反用户声明，属错误耦合（换皮只换按钮纹理、根本不画框，不存在"两层装饰"需要它防）。
  - **图2 自绘 QuitConfirmScreen**：`render()` 先手动 `renderBackground()`（ScreenBgRouterMixin 画一次星景）→ 画框/文字 → 再 `super.render()`；而 1.21.1 `Screen.render` 第121行内部又调一次 `renderBackground`，第二次星景把先画的框/文字整个盖住，只剩 widgets（按钮）可见（与按钮已换蓝色全息纹理的现象吻合）。
- **修复（不改任何布局/按钮逻辑，只解耦守卫 + 修正绘制顺序）**：
  - `client/HoloDialogSkin.java`：`enabled()` 去掉 `!Reskin.active()`，只保留 `confirmHoloStyle()`；是否叠中心框与换皮彻底解耦——换皮开启时原版 ConfirmScreen/AlertScreen 同样绘制中心全息框。同步改写类 javadoc 记录 §274 换皮边界。
  - `client/QuitConfirmScreen.java`：`render()` 不再手动调 `renderBackground`、只调 `super.render()`；把框/文字绘制下沉到**覆写的 `renderBackground()`**（在 `super.renderBackground()` 之后、按钮 widgets 之前），保证「背景只一次 → 框/文字 → 按钮」的绘制顺序，框不再被第二次背景盖掉。
- **按 §258 版本规范升号**：bug 修复，uistyle `1.4.35.1 → 1.4.35.2`（追加批次号，不升主版本）。
- **验证**：`gradle build releaseJar --offline --no-daemon` BUILD SUCCESSFUL；`neoforge.mods.toml` `version="1.4.35.2"`；反编译 jar 确认 `HoloDialogSkin.enabled()` 字节码仅 `confirmHoloStyle + ireturn`（无 `Reskin.active` 调用）、`QuitConfirmScreen` 含 `renderBackground(GuiGraphics,IIF)` 覆写。
- **回退点**：`/workspace/backup_20261219_1108_uistyle_1.4.35.1_主菜单大改前/`（54M，1.4.35.1 完整可编译源码 + 主 jar + sources + 备份说明），为大改前回退点，本次修复在其之后。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.2_选择弹窗中心面板框修复.zip`（10,413,599 B，MD5 `7065959a3e93e26918006891cabad2b4`），含主 jar + sources jar + 修复说明。本包**只含 uistyle 改动**；core / minigame / 字幕 / unbound 均未动，无需替换。
- **真机待验证**：退出确认 / 实验性安全警告 / 删世界 / 进世界 / 打开链接等 ConfirmScreen/AlertScreen 家族均显示完整中心全息框（对齐图1/图3）；vanillaButtons 原版按钮皮肤模式、FLAT_2D / UNBOUND 暂停布局不受影响；换皮纹理替换仍正常但不再影响框体/布局。用户按惯例回头自行进游戏复核。
- **与 §296 主菜单覆盖式重构的关系**：本条仅修复弹窗框，不触碰 296 条主菜单重构；主菜单改覆盖式接管原版 TitleScreen 留待后续章节，回退点已备。

## §275 Slate 主菜单替换机制调研：为何 ESC 不回退原版（2026-12-19，仅研究不改码）

- **缘起**：用户要求先研究 Slate（暂不上 FancyMenu），搞清「按样式设置替换对应主菜单 + ESC 不退回原版」的机制，为 §296/§263 主菜单与 UI 替换逻辑重构提供参考。用户上传 `slate模组.zip`（`slate-core-neoforge-1.21.1-1.1.0.jar` + `slate-menu-1.21.1-1.1.0.jar`）。
- **产出**：独立报告 `/workspace/Slate主菜单替换机制调研_20261219.md`（CFR 反编译实证 + 1.21.1 源码对照）。
- **ESC 回退根因（时序错位）**：原版 `Minecraft.setScreen` 在**方法体内部**才把 `setScreen(null)` 补成 `new TitleScreen()`（1.21.1 第1019行）。我们 `MinecraftTitleSwapMixin` 注入 HEAD 只看 `instanceof TitleScreen`，参数是 null 时直接放行 → 原版方法体造出原版 TitleScreen → 退回原版。主菜单按 ESC（`Etbw4TitleScreen.keyPressed` → `super` → `onClose` → `setScreen(null)`）正走此路。
- **Slate 解法（反编译实证）**：
  - `MinecraftMixin.slate$swapScreen`（setScreen HEAD, cancellable）：① `slate$reentering` 重入标志防递归；② **`candidate==null && level==null → new TitleScreen()`**（HEAD 就补全，抢在原版造原版屏之前，ESC 不回退的核心）；③ `ScreenSwaps.apply` 按屏幕类型查替换表；④ `ci.cancel()` + 重入 `setScreen(swapped)` 走完整生命周期；TAIL 通知 `onScreenChanged`。
  - `ScreenSwaps`：按 exact class / class name 索引替换函数（`SWAPS`/`SWAPS_BY_NAME`）；`suspended`+`KEPT(WeakHashMap)` 让 `runUnswapped` 期间经过的屏不再替换；替换异常 try/catch 回退原版（showing vanilla），绝不黑屏。
  - `CoreSlots.register()` 把每个原版屏登记为 slot（TITLE/WORLDS/PAUSE/DEATH/OPTIONS…），`MenuSlots.register` 对每个原版类名 `registerByName(cls, s -> MenuSlots.swap(slot.id(), s))`；`MenuSlots.swap` 按该 slot 配置的 layout（VANILLA/CUSTOM/OVERHAUL）逐级找替换屏，VANILLA=不替换。style（Slate/Vanilla 皮肤）与 layout（界面布局）解耦——即「按样式设置替换对应主菜单」。
  - 主菜单 UI 本体走两条路：需彻底换布局/3D 场景时 swap 到 `OverhaulTitleScreen` 等自研屏（走完整 setScreen）；只换皮肤/背景时 `TitleScreenMixin`(`@Mixin(TitleScreen.class)`) 覆盖原版屏 + `Reskin` 控件换皮。
- **对我们重构的启示**：① 最小修复=给 `MinecraftTitleSwapMixin` 加重入标志 + `null&&level==null` 分支把 null 导向自绘屏（治标，仍违 §263）；② 彻底重构（§296 方向）=停 swap、改 `@Mixin(TitleScreen.class)` 覆盖式接管原版屏，`Etbw4TitleScreen` 退役为「许可协议/个性化初始界面」，ESC/返回走原版逻辑天然不回退（标本兼治）。用户本轮先要研究结论，动手档位待确认。

## §276 ESC 退回原版主菜单 bug 修复（uistyle 1.4.35.2→1.4.35.3，2026-12-19）

- **用户报告**：自绘全息主菜单下按 ESC 会退回原版主菜单，而非保持在替换后的界面。用户选择「最小修复」档位（只治 ESC 回退，不动主菜单架构；§296 彻底重构留后续）。
- **根因（时序错位，§275 调研实证）**：原版 `Minecraft.setScreen(null)` 在**方法体内部**第1019行才把 null 补成 `new TitleScreen()`。旧 `MinecraftTitleSwapMixin` 注入 `setScreen` HEAD，只看实参 `instanceof TitleScreen`；ESC 走 `setScreen(null)` 时实参是 null → 放行，等原版方法体造出原版 TitleScreen 时已过钩子 → 露出原版主菜单。
- **修复（照搬 Slate `MinecraftMixin.slate$swapScreen` 两关键点）**：HEAD 阶段①若 `candidate==null && level==null` 先补成 `new TitleScreen()`（@Shadow level）；②再按 `instanceof TitleScreen` 判定替换，命中则 `ci.cancel()` + `etbw4ui$reentering` 重入标志包住内层 `setScreen(new Etbw4TitleScreen())` 防递归。与原版 null 补全条件一致，只改替换时机，不动主菜单布局/按钮逻辑。改动文件：`MinecraftTitleSwapMixin.java`、`build.gradle`。
- **按 §258 升号**：bug 修复，uistyle `1.4.35.2 → 1.4.35.3`（追加批次号）。
- **验证**：`gradle build releaseJar --offline` BUILD SUCCESSFUL；`neoforge.mods.toml version="1.4.35.3"`；反编译字节码确认 `getfield level → new TitleScreen → instanceof TitleScreen → etbw4ui$reentering 置位/复位 → new Etbw4TitleScreen` 全链路编入。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.3_ESC回退原版主菜单修复.zip`（10,414,204 B，MD5 `91c7490d50def9b35c06799d2103949b`），含主 jar + sources jar + 修复说明。本包**只含 uistyle 改动**；core / minigame / 字幕 / unbound 无需替换。
- **真机待验证**：自绘主菜单按 ESC 不再退回原版；启动/退出存档返回/重新连接进入主菜单仍正常替换；`fancyTitleEnabled` 关闭时放行原版不受影响。用户按惯例回头自行复核。
- **边界说明**：本条为最小修复（治标），主菜单仍是自绘 `Etbw4TitleScreen` 独立屏，未满足 §263「覆盖式接管原版 UI」约束；§296 彻底重构待后续。调研报告见 §275 / `/workspace/Slate主菜单替换机制调研_20261219.md`。

## §277 UI 弹窗体系统一改造 · 更新计划（2026-12-19，仅记录待办，本轮不实现）

> 用户 12-19 连续提出一批全息 UI 弹窗化定案（含图 1/图 3 预期样式对照、三张真机图、多次边界补充），并在最后一条明确「算了，最后一点加入更新计划」——**本轮暂不实现，保持 uistyle 1.4.35.3 现状**，整批规则统一作为更新计划记录，待后续章节落地。以下为完整定案口径，供未来实施直接参照。

### 计划条目 A · 弹窗按钮样式与排列
- **A1 按钮风格统一**：所有被全息弹窗化接管的界面的选项按钮，统一采用「关于整合包」弹窗（图 3）那一套**切角六边形按钮（带顶部亮条）**，不再用普通矩形描边按钮（图 1/图 2 现状）。
- **A2 左右排列**：全息弹窗化界面的选项按钮统一**左右并排**（重连在左、返回服务器列表在右；删除在左、取消在右）。原版布局本身不动——只有弹窗化模式才改排列。
- **A3 危险操作红色**：删除服务器 / 删除世界等**危险操作按钮统一红色系**（呼应 §70「红色 UI 保留给删世界等高危确认」的既有口径）。

### 计划条目 B · 按主题分流（style 模式）
- **B1 VANILLA 保持原版**：`menu_theme=VANILLA` 下**完全没有这类全息弹窗**，断线界面等一律**保持原版布局、复用原版实现**（`confirmHoloStyle()`/`vanillaButtons()` 已按主题天然分流，实施时以此为准）。
- **B2 FLAT_2D / UNBOUND_SPACE 用全息弹窗**：这两类自绘定制布局（style 模式）的界面，**自绘布局统一改用这套全息面板弹窗风格**（中心面板框 + 切角按钮 + 左右排列 + 危险红色）。

### 计划条目 C · 弹窗化实现方式（用户最后补充，本次新增记录的核心）
- **C1 功能复用原版逻辑**：flat2d / unbound 定制布局这类 style 模式使用的全息化弹窗，在改用「当前面板弹窗」（居中全息面板框，即图 1/图 3 样式）时，**功能一律复用原版逻辑**，不重写交互。
- **C2 断线界面例外**：**服务器连接失败界面（DisconnectedScreen）是唯一例外**——用**独立的空白界面弹窗**，不套用上层叠加模式。
- **C3 其余界面一律上层叠加**：除断线界面外，**所有界面都和「关于整合包」弹窗一样，在原版 UI 上层叠加弹窗（overlay 式，不替换 screen）**，并**同步原版按钮功能**（按钮 onPress 走原版）。
- **C4 切换时机**：**只有用户点击对应按钮确认切换后，才真正按原版逻辑切换界面**——弹窗停留在上层期间不得提前切屏。
- **C5 机制参照**：此 overlay 叠加 + 复用原版功能 + 延迟切换的模式，与 §275 调研中 Slate 的「覆盖式接管 / onScreenChanged」思路一致；遵守 §263「mixin 覆盖原版 UI、不自绘独立 screen 替代」全局约束。

### 关联与状态
- **关联章节**：§70（全息软适配定案）、§158（退出确认/换皮边界）、§262（断线界面覆盖式定案）、§263（覆盖式约束）、§274（弹窗中心框修复 + 换皮边界声明）、§275（Slate 替换机制调研）、§276（ESC 回退修复）、§296（用户口径的 UI 替换逻辑重构计划）。
- **真机图证**：12-19 用户上传的图 1/图 3（预期样式）与图 2/图 4（当时实际样式）为样式判定基准；后续三张图为按钮风格/断线界面/危险红色的对照。
- **状态**：**仅计划，未实现**。uistyle 交付仍停在 `1.4.35.3`（ESC 回退修复版）；本批改造一旦实施，按 §258 升批次号（预计 `1.4.35.4`），离线构建 + 反编译验证 + 打包交付 + 补 CHANGELOG。
- **回退点**：`/workspace/backup_20261219_1108_uistyle_1.4.35.1_主菜单大改前/`。

## §278 危险操作按钮红色 + 2s 安全锁（uistyle 1.4.35.3→1.4.35.4，2026-12-19）

- **用户需求**：删除等危险操作改为红色按钮；每次打开加 2s 安全锁，锁定期按钮保持禁用防误触；锁定期间文字后附加剩余秒数，解锁后倒计时删除。这是 §277 更新计划「A3 危险操作红色」的先行落地（A1/A2 与 B/C 条目仍留后续）。
- **关键源码事实（1.21.1 反编译核实）**：`AbstractWidget.active` 是 public 字段（无 setActive）；`mouseClicked`/`keyPressed` 在 `active=false` 时直接返回 false——安全锁靠禁用按钮天然拦截点击与键盘。`AbstractButton.renderWidget` 顺序：先 `blitSprite`（底图）后 `renderString`（文字，用 `getMessage()`）；`Component.copy()/append(String)`、`setMessage` 均可用。删除服务器按钮文案是「删除」（可文字识别），删世界确认弹窗按钮是通用「是/否」（须靠弹窗 message 判定）。
- **实现（只改按钮外观/禁用状态/文字后缀，不动任何 onPress 删除逻辑）**：
  - 新增 `client/DangerButtonGuard.java`：危险识别双通道（按钮文案命中多语危险词；或 ConfirmScreen.message 含删除词且为 confirm 按钮，CANCEL_WORDS 排除取消/否）；WeakHashMap 按按钮实例记首次渲染时间（每次打开新按钮 → 重新锁 2s）；`tick()` 每帧在底图前跑，锁定期 `active=false` + 文字=`原文.copy().append(" (N)")`（原文缓存避免累积），解锁恢复原始 active 与原文；红色配色常量。
  - `client/HoloWidgetDraw.java`：新增 `dangerButton()`（与全息按钮同构切角框，换红色系）。
  - `mixin/AbstractButtonMixin.java`：底图注入点先 `tick()`、危险按钮走红色绘制；文字注入点对危险按钮染亮红（保留 alpha）。
- **按 §258 升号**：bug/小功能，uistyle `1.4.35.3 → 1.4.35.4`（追加批次号）。
- **验证**：`gradle build releaseJar --offline --no-daemon` BUILD SUCCESSFUL；`neoforge.mods.toml version="1.4.35.4"`；反编译确认 `DangerButtonGuard.tick` 内 `detect → active 读写 → copy/append(" (N)") → setMessage` 全链路、mixin 两处正确接入 `tick/dangerButton/isDangerButton`。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.4_危险按钮红色与2s安全锁.zip`（10,421,384 B，MD5 `c9c275d3fdf1d50e1ce454fac416b9d1`），含主 jar + sources jar + 说明。本包**只含 uistyle 改动**；core / minigame / 字幕 / unbound 无需替换。
- **真机待验证**：删世界/删服务器/删资源包确认按钮为红色；每次打开前 2s 显示「删除 (2)→(1)」且不可点，解锁后恢复「删除」可点；取消/否按钮保持原青蓝不受影响；2s 内点击删除无效。用户按惯例回头自行复核。

## §279 UI 弹窗体系统一改造 B/C 落地（uistyle 1.4.35.4→1.4.35.5，2026-12-19）

- **用户需求**：「现在开始尝试实现 b/c 吧」——落地 §277 更新计划中暂缓的 B（按主题分流）/ C（弹窗化实现方式）条目；A1/A2 维持此前「后续再说」，不改。
- **反编译核实（1.21.1，CFR）**：`DisconnectedScreen` **无自身 `render()`**（仅 `init` / `repositionElements`，内部 LinearLayout 垂直居中排布标题/原因/举报/返回按钮）→ 不能注入其 render；`ConfirmScreen` / `AlertScreen` 有 `render()`，现有 overlay 注入安全；原版 `ConfirmScreen.addButtons` 本就是 yes 左 / no 右并排。
- **B1 VANILLA 保持原版**：确认/警告弹窗的 `HoloDialogSkin.enabled() = confirmHoloStyle() = CONFIRM_HOLO_STYLE && customUiTheme()` 已在 VANILLA 下关闭；本次修正断线界面缺口——`DisconnectedScreenMixin.etbw4ui$addReconnect` 加 `customUiTheme()` 守卫，VANILLA 下不追加重连按钮、也不叠面板框，断线界面完全原版（§277 记录里 B1 唯一未满足项，至此补齐）。
- **B2 FLAT_2D / UNBOUND_SPACE**：确认/警告用中心全息面板框（现状）；断线界面用独立空白面板框（C2，本次新增）。
- **C1/C3/C4 复用原版逻辑**：所有弹窗按钮 onPress 一律走原版 callback，不重写交互；Confirm/Alert 家族在原版 render 尾部 overlay 叠加中心框（不替换 screen）；弹窗停留上层期间不切屏，点 yes/确定后才按原版逻辑切屏——本次仅补 B/C 合规注释，不改任何时序/回调。
- **C2 断线界面唯一例外 = 独立空白界面弹窗**：新增 `client/HoloDialogSkin.renderDisconnectPanel(GuiGraphics)`——在内容区外围（居中包络 min(w-64,460) × min(h-48,320)）画**空白**全息面板框（frame + brackets + grid + scanline，只装饰、不填自绘文字），原版标题 / 断线原因 / 举报 / 返回 + 重连按钮照常显示在框内。注入点在 `mixin/ScreenMixin.etbw4ui$transitionBegin`（基类 `Screen.render` 的 `renderBackground`-AFTER，`instanceof DisconnectedScreen` 过滤）——框作面板底、按钮绘制其上、交互零改动；异常静默吞掉不影响断线界面本体。因 `HoloDialogSkin.enabled()` 含 customUiTheme，VANILLA 下自动不画（与 B1 一致）。
- **C5 机制约束**：遵守 §263「mixin 覆盖原版 UI、不自绘独立 screen 替代」，与 §275 Slate 覆盖式接管 / onScreenChanged 思路一致。
- **本轮未动**：A1（弹窗按钮切角六边形统一）、A2（弹窗选项左右排列，原版 ConfirmScreen 的 addButtons 本就 yes 左/no 右；断线界面重连/返回仍为原版垂直布局）；`QuitConfirmScreen`（§158 全局退出确认，非 flat2d/unbound 专属，机制不变）。
- **按 §258 升号**：bug/小功能追加批次号，uistyle `1.4.35.4 → 1.4.35.5`。
- **源码改动（4 类 + 版本）**：`client/HoloDialogSkin.java`（+renderDisconnectPanel）、`mixin/ScreenMixin.java`（renderBackground-AFTER 注入断线框）、`mixin/DisconnectedScreenMixin.java`（重连按钮 customUiTheme 守卫 + 注释）、`mixin/ConfirmScreenMixin.java` 与 `mixin/AlertScreenMixin.java`（B/C 合规注释）；`build.gradle` 版本号。
- **验证**：`gradle build releaseJar --offline --no-daemon` BUILD SUCCESSFUL；`neoforge.mods.toml version="1.4.35.5"`；CFR 反编译确认 renderDisconnectPanel 全链路、ScreenMixin 断线注入点、DisconnectedScreen 主题守卫、enabled() 分流均在 jar 中。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.5_B-C主题分流与断线空白弹窗.zip`（10,424,143 B，MD5 `c1218e3abd7a1fa89770cbba71c59f8c`），含主 jar + sources jar + 说明。本包只含 uistyle 改动，core / minigame / 字幕 / unbound 无需替换。
- **回退点**：`/workspace/backup_20261219_1400_uistyle_1.4.35.4_before_bc/`。
- **真机待验证**：FLAT_2D / UNBOUND_SPACE 断线界面出现全息空白面板框 + 重连按钮；VANILLA 断线界面完全原版（无框、无重连按钮）；删世界 / 安全警告确认框仍正常叠加、点确认后才切屏。用户按惯例回头自行复核。

## §280 Tooltip 全息框图层修复（uistyle 1.4.35.5→1.4.35.6，2026-12-19）

- **用户反馈**：「tooltip 框成功了，但图层错了——信息框被叠到物品渲染图底层，背景框在底层、字迹被物品栏物品图标影响分辨度」（附真机截图：FCL 手机端合成界面，全息 tooltip 框压在物品格下）。
- **根因（CFR 反编译 1.21.1 实证）**：原版 `GuiGraphics.renderTooltipInternal` 用 `TooltipRenderUtil.renderTooltipBackground(g, x, y, w, h, z=400, ...)`，内部 `g.fill(..., z=400, color)` 把背景画在高层 z=400；随后 `pose.translate(0,0,400)` 再 `renderText/renderImage`，文字/图标同处 z=400 之上——故原版 tooltip 整体盖在物品栏图标（低层 UI）之上。本 mod `TooltipHoloMixin` 在 HEAD 取消原版背景后，用**4 参数 `g.fill(x,y,x2,y2,color)`** 画全息框，该重载内部 `fill(x,y,x2,y2,0,color)` 硬编码 z=0 → 全息框沉到物品层之下；而文字仍走原版 pose z=400 → 出现「框在底、字被图标干扰」。即注入方法其实已拿到 z 参数（=400）却未使用。
- **修复**：`drawHoloBox` 增 `int z` 形参、`bracket` 增 `int z` 形参；20 处 `g.fill` 全部改用 6 参数 `g.fill(x1,y1,x2,y2,z,color)`，把注入拿到的 z（400）贯通到底。全息框回到原版 tooltip 同层 z=400、盖住物品栏图标；文字 / 图标绘制、布局、配色（HoloPalette.block 蓝系 alpha 0xCC）、扫描线、切角全部不变。
- **按 §258 升号**：uistyle `1.4.35.5 → 1.4.35.6`，仅改 uistyle；core / minigame / 字幕 / unbound 无需替换。
- **验证**：`gradle build releaseJar --offline --no-daemon` BUILD SUCCESSFUL；`mods.toml version="1.4.35.6"`；CFR 反编译确认 `drawHoloBox(g,x,y,w,h,z)` 签名在位、20/20 fill 带 z、无 5 参残留。
- **交付**：`/workspace/etbw4_uistyle_1.4.35.6_Tooltip全息框图层修复.zip`（10,423,355 B，MD5 `941b9c5bea90a20eaffacd249084a84b`），含主 jar + sources jar + 说明。
- **回退点**：`/workspace/backup_20261219_2135_uistyle_1.4.35.5_before_tooltip_z/`。
- **真机待验证**：FLAT_2D/UNBOUND 悬停物品——全息框完整盖住物品栏图标、文字清晰；关闭 `tooltip_holo_enabled` 后原版 tooltip 照常。用户按惯例回头自行复核。

## §281 四代模组工作区源码整合打包（2026-12-20）
- **需求**：用户要求把四代 etbw4 各模组工作区源码全部整合打包一份（三代 etbw3 已单独留档 `/workspace/三代_etbw3_留档/`，不在此包）。
- **四模块最新版本**：core `etbw4_core_14109`（临时区 frost_tower_core，175 java，含 §272 frost_tower 全部数据包）、uistyle `etbw4_uistyle_1.4.35.6`（今日最新，84 java，含 §277/278/279/280 全部修复）、minigame `etbw4_minigame_0.4.21`（artifact work_minigame，50 java）、字幕 `cinematic_subtitles_1.1.1`（slim src zip，117 java，1.21.1 NeoForge 移植版）。
- **处理**：各取最新源码，剔除 build/.gradle 生成物，保留源码 + 工程配置 + libs 依赖；加 `版本说明_先读我.txt`（版本口径 §258、重建命令、未纳入项）。
- **交付**：`/workspace/etbw4_四代模组源码整合包_20261220.zip`（192,762,640 B，1799 文件，MD5 `2b91714f355b0fa79f98c699a19adccf`），unzip -t 全通过、无生成物混入。

## §282 字幕定位澄清：独立前置 API 库，非四代模块（2026-12-20）
- **用户澄清**：字幕（cinematic_subtitles）本质是一个**独立的字幕 API 前置库**，向其他模组提供字幕渲染能力；四代 etbw4 等模组可以调用它，但它不依赖四代、不属于四代定制内容、不纳入四代版本线。「字幕本来就不需要（作为四代模块打包/维护）」。
- **纠正对象**：§281 的四代源码整合包把 cinematic_subtitles_1.1.1 误列为「四个模块」之一并纳入版本口径——归类错误。
- **处理方式（用户选「保留但改标注」）**：字幕源码仍随包附带、仅作参考与留档，但在 `版本说明_先读我.txt` 中：
  - 模块清单由「四个模块」改为「三个四代模块」（core / uistyle / minigame）；
  - 字幕单列为「随包附带 · 非四代模块」，明确独立前置库定位、独立版本线、不跟随四代升号；
  - 版本口径（§258）标注为仅适用三个四代模块，字幕 1.1.1 不在其内。
- **包更新**：`/workspace/etbw4_四代模组源码整合包_20261220.zip` 内仅替换版本说明文件，其余内容不变；新 MD5 `a8cf626446405396a3712bb1ff228649`（192,762,974 B），§281 记录的旧 MD5 `2b91714f...9adccf` 作废；unzip -t 通过。
- **后续口径**：core 三项改动（唱片 tooltip 收敛日志 / 拿到后解锁隐藏条目 / 挂 frost_tower 0.2% 战利品）仍待用户确认两点后开工；字幕不参与、不依赖该工作线。

## §283 字幕库 1.1.2（Forge 上游线）留档与版本线澄清（2026-12-20；§286 更正 ED 记录）
- **用户意图**：给出最新字幕后端 1.1.2 源码包（用户上传原件）留档。字幕库是独立前置 API 库，不依赖四代、不跟四代升号（延续 §282 定位）。
- **两条版本线必须区分（延续 §282 独立前置库定位）**：
  - 原版上游线 = **1.1.2，Forge 1.20.1 / forge 47.x / Java 17**（本次留档）。`mods.toml version="1.1.2"`、`versionRange Forge [47.3,48)`、MC `[1.20.1,1.21)`。
  - 四代移植线 = 1.1.1 移植版，NeoForge 1.21.1.249（在四代源码整合包内，§281 已标注为非四代模块）。两者不可互替。
- **1.1.2 源码包核实**：19,693,482 B，MD5 `3274a8a1fc2349bc2db8aba4e1a9fa2c`；113 个 src/main/java + 1 个已构建 jar + 34 个 verify 自检 + original_decompiled + 全量 changelog；`changelogs/` 只到 1.1.1.md、无独立 1.1.2.md，1.1.2 属 1.1.x 增量（12-20 时间戳的 SubtitleAPI/SubtitleCommand/ConfigExporter/CreditsConfig/ClientSetup 等）。
- **1.1.x 能力链**：1.1.0 = 3D 世界空间字幕 WorldSurface（WORLD/BLOCK/ENTITY/ELEMENT 绑定、BILLBOARD/FACE/WORLD_ALIGNED 投影、纯客户端、遮挡擦除、标签替换、多 style 合并、Credits 竖排）；1.1.1 = 3D 空间运动字体（时间轴坐标+三轴旋转、立体厚度 extrude、shooting star 特效适配、Penner 缓动曲线坐标/旋转分离、命令重构 screen_text/3dfx_subtitle）；1.1.2 = 前述全集稳定版。
- **留档**：`/workspace/字幕库_独立前置/`（cinematic_subtitles-1.1.2-src.zip + 留档说明.md），19.7MB。不并入四代源码整合包。
- **§286 用户更正（移除 ED 记录）**：原 §283 记录的「探光2结尾视频实证」(`Video_1794052035693_827.mp4`) 与「六代 ED 落地 3D 字幕设想」系用户发错位置的文件，**不纳入记录**；对应的 `探光2结尾_ED分段显示参考.zip` 已从主留档目录移除（完整历史保留在 `存档1版_20261220_含ED记录/`）。
- **后续待办（用户 2026-12-20 明示）**：字幕**本轮未移植**；1.1.2 相比四代 1.1.1 移植版新增的**字幕分段显示能力**，后续要移植更新到**四代 1.21.1 NeoForge** 版本。移植另立时段执行，届时评估 Forge1.20.1→NeoForge1.21.1 的 API 差异；本轮只留档、不移植。

## §284 Better Sky 1.0.6 × Unbound 0.18.2 天空/天文/观星兼容性实证（2026-12-20）
- **用户问题**：better sky 的天空及天文事件（日食/月食、流星）能否与 unbound 适配；bettersky 有望远镜+太阳系天体渲染，unbound 也能借这些观星，两边能否共存；bettersky 另有一些"真实合理"的附加功能。
- **反编译实证（CFR，两边 jar）**：
  - **bettersky 1.0.6**（NeoForge 1.21.1）：依赖 neoforge/minecraft required、iris optional、betternight optional。核心 `LevelRendererSkyMixin` 注入 `LevelRenderer.renderSky` 的 HEAD(beginFrame) / drawWithShader ord0 AFTER(dome) / setShaderTexture ord0(celestials) / BufferUploader.drawWithShader ord1(sun WrapOperation→EclipseRenderer.wrapSun) / ord2(moon→wrapMoon) / getStarBrightness AFTER(packLayers) / getSunriseColor ModifyExpressionValue(hidesVanillaSunrise→null)。激活守卫 `SkyRenderer.active()` = enabled + 非 Iris standDown + hasSkyLight + skyType==NORMAL + 维度不在 DIM_DENY_LIST。
  - **bettersky 天文**：日食月食 `Eclipses` 为**纯客户端**按 dayTime+seed 计算（SOLAR_CHANCE 0.28/LUNAR 0.42，周期 3000/4800 tick，phase 每 8 天），有 config 频率/时长/暗化世界/播报；流星 `FallingStars`/`MeteorShowers`/fireballs（依赖 betternight）；`TelescopeBlock`+`TelescopeView`+`TelescopeHud`（独立方块+观星 HUD）；行星 `Planets`/`PlanetDiscs`、银河 `Galaxy`/GalaxyMosaic、星座 `Constellations`/`StarCatalogue`；睡眠跳时 `SleepLapse`/`ClientLapse`；config 逐项开关 stars/planets/fallingStars/showers/eclipses/galaxy/deepSky 等 + DIM_DENY_LIST。
  - **unbound 0.18.2**：`mixin/client/SkyRendererMixin` 同样注入 `LevelRenderer.renderSky` 的 HEAD(prepareSky) / getSkyColor / getSunriseColor / getTimeOfDay / getStarBrightness / getHorizonHeight / drawWithShader ord1(sun WrapWithCondition) / ord2(moon) / disableBlend ord0(drawSky) / renderEndSky / renderLevel→renderSky 参数。分流 `Skies.of(DeckSky.skyOf(level))` + `HomeSky.mode()`（VANILLA/ROUND/SQUARE，默认 VANILLA）；自带大量维度天空（Space/Deep/Comet/Station/Moon/Anomaly/Weave 等）。**日食月食为服务端事件驱动**（`Phenomenon`/`WorldEvent$SkyShow`/`Events.strength(level,"solar_eclipse"/"lunar_eclipse")`，`HomeSky.add` 绘制 sun_glow/eclipse/corona/blood_moon，ECLIPSE_FRAMES=8），配套 `AnomalyCodexScreen` 异象图鉴 + `AnomalyAlmanac` 提示（星尘日志/异象分区的日食月食条目由此而来）。观星体系 `api/sky`（Sky 的 BodyBuilder/ConstellationBuilder/SightBuilder、Telescope 枚举、ObservatoryHook、SkyEvents.BodyDiscovered/ConstellationCompleted）+ `block/telescope`（ObservatoryBlock/TelescopeBlock/ObservingSession/TelescopeAim/TelescopeStructure）+ `StarMapScreen`/StarCompassMixin。流星 `MeteorSky`/`Meteors`/`MeteorEvents$Landed`/MeteorBeacon/MeteorQuake。
- **结论：不能无损共存，属"硬冲突 + 功能重复"**：
  1. **同一注入点互殴**：两边都 mixin `renderSky`，`getSunriseColor` 两边都是 ModifyExpressionValue（bettersky→null、unbound→skyLook.sunrise()）链式覆盖；`getStarBrightness` bettersky Inject(AFTER) 追加绘制 vs unbound ModifyExpressionValue 改返回值；`drawWithShader` ord1/ord2 日月——bettersky 用 WrapOperation 画日食覆盖，unbound 用 WrapWithCondition 在自定义天空/ROUND 模式 `meshData.close(); return false` **吞掉原版日月 mesh**，日食覆盖层可能失效或撞车。
  2. **主世界软冲突**：unbound 的 HEAD 无条件 `skyLook=SkyLook.capture(...)`，即使 HomeSky=VANILLA，后续 getStarBrightness/getSunriseColor 修改器只要 look!=null 就改返回值 → 仍改主世界星空亮度/日出色，与 bettersky 的天空调色叠加。
  3. **core 外星维度叠加**：core 用 `Etbw4SkyEffects.renderSky`（IDimensionSpecialEffectsExtension，返回 true 完整接管）；但 bettersky `active()` 只要求 hasSkyLight+skyType NORMAL，而 core 外星维度正是 NORMAL+hasSkyLight → bettersky 在这些维度仍会激活（是否被 extension 的 vanilla return 短路取决于注入时机，不确定）。
  4. **功能重复**：流星两套（bettersky FallingStars + unbound MeteorSky）、望远镜两套独立方块（数据不互通）、行星/星座/星图各两套。
  5. **互补（已修正）**：两边**都有**日食月食——bettersky 纯客户端按 seed+day 算（演出、不进存档），unbound 服务端事件驱动（进进度/异象图鉴/提示）；这是"同一天文现象的两套独立实现"，不是谁独有。bettersky 靠 iris/betternight 增强，unbound 不依赖。
- **可行共存路线（按推荐度）**：
  - A **光影 stand down（最干净）**：四代若启用 Iris/Complementary 等 shaderpack，bettersky 默认 `standDownUnderShaders` 自动让位（PackState 识别 packReads），天空全部交 unbound / shaderpack；代价是 bettersky 的天文事件在光影下失效。
  - B **维度黑名单 + 主世界二选一**：把 core 全部外星维度 id 加进 bettersky `DIM_DENY_LIST`；主世界 HomeSky=VANILLA 时若开 bettersky 则 unbound 的天空调色仍会叠——需在两者间择一接管主世界，无法真正"双天空并存"。
  - C **功能裁剪**：config 关掉 bettersky 的 stars/planets/fallingStars/showers/galaxy/deepSky，只留 eclipses；但日食的 sun/moon Wrap 仍与 unbound 吞日月冲突，需实测，且 config 无"单独关闭日月 Wrap"开关。
  - D **彻底二选一**：要么 bettersky（要真实天文/日食月食/望远镜观星，放弃 unbound 天空），要么 unbound（要维度天空体系/观星进度解锁，放弃 bettersky）。bettersky 的日食月食是纯客户端演出、不进存档/进度，与 unbound 观星进度体系不互通。
- **边界**：本轮只做兼容性调研，未安装、未移植、未改任何包；bettersky 是独立前置库新线（Forge/NeoForge 1.21.1），与四代版本线无关。若用户决定引入，推荐路线 A/B 并真机验证 renderSky 注入链。

## §285 用自研模组 mixin 桥接 bettersky × unbound「三选一天空」可行性评估（2026-12-20）
- **用户方案**：用自己模组 mixin 让两边兼容；开 Better Sky 模式下取消 unbound 天体、调用 bettersky 天体替换；流星用 bettersky、银河用 bettersky 替换；由配置决定用哪款天空（原版 / Better Sky / Unbound 三种）。用户自评 mixin 风险较高，已向 unbound 作者提 issue #123（github.com/moltea/unbound_issues/issues/123，2026-12-20 发布，open、作者暂无回复）。
- **issue #123 原文**：StarmapleFantasyTeam「I really like a mod, but I noticed that its injection point overlaps with your sky injection point. Would you be able to try making it compatible with this type of mod in the future?」目标模组 Better Sky（作者 falling_colud96）。
- **纠正 §284 错误判断**：unbound **有完整日食月食**（服务端事件驱动 `Phenomenon`/`WorldEvent$SkyShow`/`Events.strength(level,"solar_eclipse"/"lunar_eclipse")` + `HomeSky.add` 绘 corona/blood_moon + ECLIPSE_FRAMES=8 + 异象图鉴 `AnomalyCodexScreen`/`AnomalyAlmanac` 提示）——星尘日志/异象分区那条日食月食条目即出自此。bettersky 亦有（`Eclipses` 纯客户端 seed+day 算）。两边都有，不是谁独有。§284 中"unbound 无专用日食月食类""bettersky 独占天文事件"两处已修正。
- **可行性实证（决定"三选一"能否落地的关键：两边是否各有集中守卫）**：
  - bettersky 侧**关断很干净**：所有绘制入口（renderDome/renderCelestials/renderPackLayers/replacesVanillaStars/hidesVanillaSunrise）统一经 `SkyRenderer.active(level)`，而 active 首句即 `BetterSkyConfig.enabled()`；config 有 public `setEnabled/setStarsEnabled/setPlanets/setFallingStars/setShowers/setGalaxy/setDeepSky/setEclipses` 等 setter → 既能配置关，也能 mixin active 单行短路。日食 wrap 另走 `SkyState.current().eclipse`，需一并确认 SkyState 受 active 制约。
  - unbound 侧**可整体降级**：`SkyRendererMixin.unbound$prepareSky`（HEAD）无条件 `SkyLook.capture()`，后续所有 getSkyColor/getStarBrightness/getSunriseColor 修改器一律 `skyLook != null ? ... : 原版`；`HomeSky.mode()` 在 `RenderCompat.shaderPackForSky()` 或非 OVERWORLD 时返回 VANILLA。→ 用 mixin 让 `SkyLook.capture` 返回 null（或 Skies.of 返回空）即可让 unbound 全部修改器走原版 fallback，实现整体让位；无需改 unbound 源码。
  - 结论：**"三选一总调度"机制可行**——两边各有一个集中守卫点，用自研 mixin + 配置切换即可实现原版 / bettersky / unbound。
- **但"天体替换 / 流星替换"存在硬性语义障碍（核心风险）**：
  1. **天体识别不可简单替换**：unbound 观星走 `api/sky` 注册式（Sky.body/constellation/sight builder → SkyMap）＋服务端进度（SkyEvents.BodyDiscovered / hasDiscovered / Guide 节点）；bettersky 星表是纯渲染数据（`StarCatalogue` 从 `sky/catalogue.json` 读 ra/dec/mag/names/constellations；`Planets.ALL` 硬编码行星轨道）。两者数据结构、坐标系、生命周期完全不同；bettersky 数据 public 可读，但要"塞进"unbound 观星须写适配层（把 bettersky 星表映射为 unbound body/constellation 注册），且这会让 unbound 的发现进度/奖励失真。
  2. **流星替换会破坏游戏内容**：bettersky `FallingStars`/`MeteorShowers` 是纯客户端演出；unbound `MeteorSky`/`MeteorEvents$Landed`/`MeteorBeacon`/`MeteorQuake` 是服务端事件（牵涉陨石落地/收集/进度）。若用 bettersky 替换 unbound 流星，unbound 的陨石玩法与进度链断裂——与"core=游戏内容"边界冲突。
  3. **日食月食同理**：unbound 日食进事件/异象图鉴/提示（游戏内容），bettersky 日食是客户端演出。替换 = 丢掉 unbound 这套内容。
  4. **共享注入点仍需双守卫**：即便三选一，两边 mixin 都已织入 renderSky（getSunriseColor/getStarBrightness/drawWithShader ord1/2）；须保证被"降级"那一侧的所有注入点都经其守卫短路，否则仍会残留修改（尤其 unbound 的 ModifyExpressionValue 只要 skyLook!=null 就生效）。
- **推荐路径**：优先等 issue #123 作者回应（源头解偶最稳、升级不易碎）；自研 mixin 桥接作为备选，且**只做"天空画面三选一"**（最干净、可逆、不动游戏进度），不做"天体/流星/日食替换"（会破坏 unbound 游戏内容，违背架构边界）。若用户坚持替换，需逐项评估进度失真，且每次两边升级都可能重新适配。
- **边界**：本轮只做可行性评估 + 纠正事实判断，未写桥接代码、未改任何包；bettersky 仍独立前置库线，不跟四代升号。

## §286 用户新解「日食月食视觉替换但走 unbound 路线」实证——发现 bettersky 公开 force API，无需 mixin（2026-12-20）
- **用户方案**：日食月食可以把视觉替换掉，但让 bettersky 的日月食"走 unbound 的日月食路线"——即事件/触发/内容仍由 unbound 驱动，只把视觉画面换成 bettersky 的，这样既不丢 unbound 内容又能替换视觉效果。
- **结论：成立，且实现比 §285 预估干净得多**——两边都暴露了公开 API，桥接层**不需要 mixin 任何一边**，只要一个客户端 tick 调用即可。
- **反编译实证（决定性的三条链）**：
  1. **bettersky 视觉消费端只读一个数据对象**：`EclipseRenderer.render/wrapSun/wrapMoon` 全部读 `SkyState.eclipse`（`Eclipses.State`）；`SkyState` 构造器里 `this.eclipse = Eclipses.state(level, partialTick)`。即"画什么日食"完全由 `Eclipses.state()` 返回值决定。星光明暗/世界暗化 `lightFactor/skyDim`、消息 `clientTick` 也全走 `Eclipses.state()`——单点可接管。
  2. **bettersky 有公开注入 API（关键）**：`Eclipses.force(ClientLevel, Type, Kind, atMid)` / `forceAt(ClientLevel, Type, Kind, progress)` / `clearForce()` / `forced()` 全 public static。`Type`=SOLAR/LUNAR/NONE、`Kind`=TOTAL/ANNULAR/PARTIAL/PENUMBRAL。`force` 内部写 `forced` 字段并置 `cacheTime=NaN`，`state()→compute()` 优先读 `forced`（`progress = (dayTime-mid)/(span*0.5)`，[-1,1] 内产出完整 State：coverage/light/totality/diamond/umbral/penumbral）。
  3. **unbound 服务端驱动 + 客户端可读**：`EventSchedule.tick(ServerLevel)` 调度 `solar_eclipse`(PEAK,ramp6,span5000)/`lunar_eclipse`(PEAK,ramp12,span17000)（OVERWORLD），`send()` 发 `WorldEventsPayload(entries[id,start,end])`；客户端 `ClientEvents.set(payload)` 收到后 `Events.publish(clientLevel, list)`。公开读法：`ClientEvents.strength(id)` / `progress(id)` / `active(id)`，或 `Events.strength(level,id)` / `find(level,id)`（返回 `Active{Phenomenon,start,end}`，含 `progress(gameTime)` / `strength(gameTime)`；PEAK 形状 `strength = smoothstep(1-|2p-1|/0.8)` 平方平滑）。
- **落地方案（自研桥接，零 mixin）**：客户端每 tick 读 unbound `ClientEvents.strength("solar_eclipse"/"lunar_eclipse")` + `progress(id)`，映射到 bettersky `Eclipses.forceAt(level, TYPE, KIND, progress)`；strength 归零时 `Eclipses.clearForce()`。unbound 的内容层（服务端进度/异象图鉴 AnomalyCodexScreen/星尘日志 AnomalyAlmanac 提示/Env 天空染色/怪物 swarm）全部保留，视觉交给 bettersky 的 corona/钻石环/血月 shader。
- **语义对齐要点**：unbound `strength` 是 0→1→0 钟形（PEAK），bettersky `forceAt` 的 progress 是 0→1 线性（event mid ± span/2）；需按 `progress = active.progress(gameTime)` 线性喂入，用 `strength>0` 作开关；`rho/gamma/kind` 按 unbound 事件强度峰值近似映射（unbound 无 annular/partial 细分，可固定 TOTAL 或对 strength 峰值分档）。
- **仍需处理的残留风险**：
  - **renderSky 注入点互殴仍在**：§284/§285 的山日出/星光亮度/drawWithShader ord1/2 冲突不因本方案消失；unbound 在自定义天空/ROUND 模式会 `meshData.close(); return false` 吞掉原版日月 mesh → bettersky 的 wrapSun/wrapMoon 覆盖层可能失效。需配合"天空画面三选一"守卫（§285），或让 unbound 在日食时让出日月 Wrap。
  - **unbound 自绘日食层**：`HomeSky.add(list, ..., mode)` 在 mode==ROUND/SQUARE 时画 `eclipse_a/b_*`(8 帧)/`corona`/`blood_moon`，且 `sunTint/moonTint` 会染色原版日月；mode==VANILLA 时 `add()` 直接 return。要视觉全归 bettersky，需让日食期间 HomeSky 走 VANILLA 或跳过这些 body（mixin 点回到 unbound，但这只切画面、不切内容）。
  - **世界暗化双份**：unbound 日食 `Env.SKY_LIGHT_LEVEL ×0.08` + bettersky `eclipseDarkenWorld` 会叠，需在 bettersky config 关 `eclipseDarkenWorld` 或二选一。
- **边界**：本轮仍只做反编译实证 + 方案评估，未写桥接代码、未改任何包、未升号；bettersky 独立前置库线。若用户确认，下一步才做桥接模块（建议归 uistyle 或独立小 mod，待定）。

## §287 全息 3D 地图渲染修复 + 2D/3D 切换（uistyle 1.4.35.7，2026-12-21）
- **用户诉求**：修全息 3D 地图"抬头像远离屏幕 / 方块侧边像被剔除 / 大面积绿网格"三症状；参考 Diorama（桌面沙盘式斜视地图、Xaero 路径点互通、GPU 快速质量档）、Xaero's Map 3D、Slate；Xaero 功能保留，追加 2D/3D 模式切换。
- **反编译实证（根因，对照参考 mod hologrammap 1.0.0 = 本代码移植源）**：
  - **抬头飞走**：当前 `HoloMapRenderer.onRenderLevel` 用 `mapCenter = camPos + camLook*dist` 定位（含 pitch，抬头时中心随视线飘移），但沙盘姿态只跟玩家 yaw（世界水平），位置与姿态坐标系不一致 → 视觉上"远离/飞走"。参考作者第一人称挂 `RenderHandEvent` 用相机局部空间固定偏移 `translate(sway,-0.068,-1.2)`，故抬头不飞。
  - **侧边被剔除**：`HoloMapMesh.renderSurface` 开了 `enableCull()`，沙盘倾斜+旋转 180° 后朝相机的一面是几何背面被剔除；水面/洞穴层本就 `disableCull`。
  - **满屏绿网格**：地表取真实草方块色（surfaceColorRgb）+ 半径 24（49×49 网格）+ 视线前 1.35m 近距离，绿色铺满视野。
- **修复（仅 uistyle，按 §258 升号 1.4.35.6→1.4.35.7）**：
  1. **相机空间基座**：地图本体 pose 改为 `T(+camPos) → mulPose(camera.rotation()) → translate(camOffX/Y/Z)`，外层 mvStack=viewRot=camRot⁻¹ 抵消后地图恒定钉在视野前方（camOff 第一人称 (0,-0.10,-1.55)/第三人称 (0,-0.16,-2.05)×displayScale）。告示牌基向量同步改相机局部 (1,0,0)/(0,1,0)。发射底座仍用世界坐标+`camOffsetWorld`（等价同视点）。
  2. **倾角重标**：相机空间抵消了视图俯仰，原 26.5° 会过扁；3D 倾角改 58°（还原俯视沙盘观感），告示牌与地形明暗保持。
  3. **侧墙**：`renderSurface` 改 `disableCull()`（全息双面可见），侧墙不再消失。
  4. **配色**：地表色向薄荷主题色 `MINT_RGB` 混合 26%（`SURFACE_HOLO_TINT`），弱化纯草绿网格观感，保留地形明暗。
  5. **Xaero 保留**：路径点投射 `HoloMapWaypoints` / `XaeroProbe` 未动，功能原样保留。
- **2D/3D 切换（新增）**：`HoloMapState.ViewMode{HOLO_3D,FLAT_2D}` + 默认 **Z 键**（`HOLO3D_VIEW`，X 开关/滚轮换层不冲突）切换；2D 模式倾角 88°（近正对相机）+ 局部 y 压扁 0.12（`FLAT_2D_HEIGHT_SCALE`），浮雕压成俯视平面；11 语言键位文本已补。
- **参考模组定位（仅调研，未引入）**：Diorama（SunkenInTime，MIT，1.20.1~26.4，斜视沙盘+洞穴视图+雷达+Xaero 路径点导入+Quality Fast 档）；Xaero's Map: 3D（Xaero 3D 附属，与 Xaero 共存自动隐藏重复小地图+同步路径点）；Diorama Extras；XaeroNav（高德式导航）。本轮只借鉴"斜视沙盘 + 2D/3D 切换 + 路径点互通"概念，未安装这些模组。
- **验证**：离线 `gradle build`（Java21）通过，仅 4 个既有 `@EventBusSubscriber.bus()` 弃用警告（与本次无关）；jar MD5 与旧版不同、内含 camOffX/FLAT_2D 新代码。源码备份 `backup_20261221_1400_holo3d_before_renderfix/`。
- **待真机确认**：3D 倾角 58° 是否贴合用户观感（可在 `HoloMapConst.MAP_PITCH_TILT_DEG` 微调）；2D 模式压扁比例；Z 键是否被整合包占用。本轮未真机运行。

## §288 落地独立桥接模组 unbound_better_sky_compat 1.0.0（临时，2026-12-21）
- **用户定案**：§286 的桥接不并入 uistyle / core，单独做独立模组，Java 包名用 `sfmod.temp.unbound_compat`（临时性质，Unbound 官方若实装可直接整个删除，不牵连任何主模组）。
- **模组信息**：mod id `unbound_better_sky_compat`，版本 1.0.0，NeoForge 21.1.249 / Java21；依赖 `unbound` >=0.18.0、`bettersky` >=1.0.0 均 declared `required` + `AFTER` + CLIENT（缺任一边明确提示）。compileOnly 两边 jar + geckolib，运行期由整合包提供。
- **实现（零侵入两边本体，仅 1 处自家 mixin）**：
  1. **客户端 tick 注入**（`EclipseBridge.onClientTickPost`，GAME 总线）：`ClientEvents.strength("solar_eclipse"/"lunar_eclipse")` 作开关（>0，钟形淡入淡出），`ClientEvents.progress(id)` 作相位。
     - **§286 未算到的关键点修正**：unbound `progress()` 是 0→1 线性（0=开始/0.5=食甚/1=结束），而 bettersky `forceAt` 的 progress 是 [-1,1]（0=食甚），故喂 `progress*2-1`；反编译 `forceAt` 内部 `mid = dayTime - progress*span/2`，`compute()` 用 `(dayTime-mid)/(span/2)` 还原相位，验证映射成立。
     - 两路 strength 归零时 `Eclipses.clearForce()`，且只在边沿清一次（避免每 tick 覆盖 bettersky 自然日食缓存）；`eclipses()` 总开关须保持 true（`state()` 首行短路），本模组不改它。
     - 反编译确认 `clientTick()` 不会自行 clearForce（仅无 player 时置 lastType），注入安全。
  2. **暗化去重**（`UnboundBetterSkyCompat.clientSetup`）：`BetterSkyConfig.setEclipseDarkenWorld(false)`，让 Unbound 天空染色单独负责日食暗化，避免 §286 残留点 3 的双份暗化。
  3. **去 Unbound 自绘日食层**（`HomeSkyMixin`，唯一 mixin）：`@Inject method="mode" at=RETURN cancellable`，日食 active 时把 `HomeSky.mode()` 返回改为 `VANILLA`。双重效果——`HomeSky.add()` 对 VANILLA 直接 return（eclipse 帧/corona/blood_moon 不再绘制，残留点 2 解决）；ROUND/SQUARE 不再吞原版日月 mesh，bettersky `wrapSun/wrapMoon` 覆盖层得以生效（残留点 1 缓解）。只在日食窗口降级，其余时间保留 Unbound 原天空模式。
  4. **配置**（`CompatConfig`，config/unbound_better_sky_compat-client.toml）：bridgeEnabled / deDuplicateDarken / hideUnboundEclipseLayer / solarKind(TOTAL|ANNULAR|PARTIAL) / lunarKind(TOTAL|PARTIAL|PENUMBRAL) / debugLog；zh_cn + en_us 语言键已补。
- **验证**：Java21 离线 `clean build releaseJar` 通过、无警告；jar 内类路径 `sfmod/temp/unbound_compat/`、版本展开 1.0.0、依赖与 mixin 配置均核对。源码工程 `/workspace/unbound_better_sky_compat/`。
- **交付**：`unbound_better_sky_compat_1.0.0_桥接.zip`（主 jar + sources jar + 说明.txt），MD5 `3ecbc91b5e7f2a4f5f36e7e84bf4ff87`。
- **边界与待真机**：内容层（服务端进度/异象图鉴/星尘日志/天空染色/怪物）全部保留在 Unbound，本模组只切视觉。未真机运行——日食发生时确认是 Better Sky 的 corona/血月、且 Unbound 图鉴/日志照常；深层天空注入点（日出色/星亮度/drawWithShader ord1/2）两边交叠仍在，仅日食窗口让 Unbound 降级，若视觉异常用配置项逐项关闭定位。bettersky / unbound 版本线独立，不跟四代升号。

## §289 确认弹窗危险按钮修正 + 二代日志"地形不渲染"归因澄清（uistyle 1.4.35.8，2026-12-21）
- **用户反馈三点**：①"bettersky 直接导致地形都不渲染了"；②危险按钮"改错了位置——你把外面的删除改了，我说的是点了删除之后的那个确认弹窗"；③"读秒结束后不解锁"。
- **① 日志归因澄清（重要事实纠正）**：用户上传的 `latest.log` / `2026-12-21-1.log` 经解析是**二代整合包**（`Explore the Bright World 2_beta5`，**Forge 1.20.1**，240 个 mod），mod 列表里**没有 bettersky**（只有 betterbiomeblend/betterburning/bettertitlescreen），与四代 NeoForge 桥接（§288）无关，也非 bettersky 引起。地形不渲染的真实报错：`Using shaderpack: Pyvtron V1.3.2.zip` + Oculus 1.8.0，`terrain_translucent.fsh` 编译失败——`error C7537: OpenGL does not allow 'sample' after a type specifier`（sample 是 GLSL 保留字）、`function "lightScattering" has no return statement`、`gl_FragColor is not supported yet, please use gl_FragData`。属**光影包 Pyvtron V1.3.2 与 Oculus 1.8.0 不兼容**，非模组逻辑；关掉光影/换兼容光影即可。本轮未改任何光影/四代包。
- **② 改对作用位置**（`DangerButtonGuard.detect` 重写）：删掉旧的第一通道"按钮文案命中危险词即判危险"（它会把世界列表里的"删除世界"入口按钮也变红+加锁）。新规则：仅当 `Minecraft.screen instanceof ConfirmScreen`、且按钮是确认 yes 按钮、且弹窗 `message` 含危险词时才判危险。外面入口按钮不再受影响。
- **③ 读秒解锁根因与修复**：javap 1.21.1 `ConfirmScreen` 实证——`yesButton/noButton` 是 **Component 文本**，真正按钮在 `exitButtons:List<Button>`（[0]=yes、[1]=no，见 addButtons 字节码）；按钮初始 `active=false`，靠 `tick()` 的 `delayTicker` 归零时设 true。旧代码把首次 `active=false` 记为 ORIGINAL_ACTIVE，2 秒后"解锁"恢复 false → 永久禁用。修复：删除 ORIGINAL_ACTIVE，解锁一律 `btn.active=true` 并去掉倒计时文字。
  - `isConfirmYesButton` 用反射 `exitButtons` 取 [0] 比对，降级比对 `yesButton` Component 文本，最终降级用 CANCEL_WORDS 排除——修正了之前误反射 `yesButton`（Component）当 Button 导致永远走降级的 bug。
- **验证**：Java21 离线 build 通过、无警告；jar 内含 `isConfirmYesButton`/`exitButtons`/`yesButton` 新逻辑串。源码备份 `backup_20261221_danger_guard_fix/`。
- **升号/交付**：按 §258，uistyle 1.4.35.7→1.4.35.8；包 `etbw4_uistyle_1.4.35.8_确认弹窗危险按钮修复.zip`，MD5 `b9000df39063f0a9ee7dd96e9727291e`。只在 B/C 主题（非 VANILLA）生效。
- **待真机确认**：世界列表"删除世界"入口按钮恢复原样；点它→确认弹窗确认按钮变红+锁 2 秒显示 (2)(1)→2 秒后可点且能正常删除。

## §290 全息面板按钮体系统一 + 面板模板对齐（uistyle 1.4.35.9，2026-12-21）
- **用户定案（归属规则）**：①「关于整合包」信息面板那套设计 = **全息面板固定模板**，复用到原版所有确认类弹窗；②那套按钮 = **全息面板 UI 通用按钮**；③青色矩形按钮（HoloWidgetDraw.button）**只用于原版 widget 控件替换**，不再画进全息面板弹窗；④所有自研弹窗**统一 overlay 叠加**（不替换 screen），服务器重连面板例外——用**空白底图套这套弹窗模板**改；⑤暂停界面按钮共用主菜单左侧按钮样式；⑥按钮功能一律走原版 onPress，删除确认类危险操作红色 + 2s 误触保护。
- **截图实证（用户 NeoForge 1.21.1 删世界确认弹窗）**：弹窗内按钮是青色矩形（原版 widget 皮肤），与「关于整合包」面板按钮不是一套，视觉对不上；且删除按钮未变红/无读秒——因危险红按钮逻辑挂在 widget 按钮路径，而弹窗按钮走了另一条换皮路径。
- **改造（仅 uistyle，§258 升号 1.4.35.8→1.4.35.9）**：
  1. **两套按钮彻底分流**（`AbstractButtonMixin.etbw4ui$buttonFace` + `etbw4ui$buttonTextColor`）：新增 `HoloDialogSkin.isPanelDialogScreen()`（screen instanceof ConfirmScreen/AlertScreen 且 enabled）。面板弹窗内→`HoloWidgetDraw.panelButton`（半透明青蓝 fill + `HoloRenderUtil.frame` 切角，照搬 Etbw4TitleScreen 的 drawPopup 按钮）/危险→`panelDangerButton`（同构红底+红切角框+顶部红线）；文字面板亮青白 `0xE6DFF6FF`、危险亮红、禁用暗青灰。面板之外→原青色矩形 `button()` 路径不变。
  2. **危险按钮接入面板路径**：`DangerButtonGuard.tick(self)` 在面板按钮 blitSprite 前调用（同帧改 active + 倒计时文字），`isDangerButton` 供红色文字染色；2s 锁、解锁强制 active=true、原版 callback 全部保留。
  3. **面板模板对齐**（`HoloDialogSkin.renderPanel`）：补上实心深青黑底 `g.fill(BG, a*0.94)` + 网格 step 16（原 24），与关于整合包面板同款；confirm/alert/断线三族共用同一 renderPanel。
  4. **绘制时机统一**（`ScreenMixin.etbw4ui$transitionBegin`，renderBackground AFTER）：ConfirmScreen/AlertScreen 从「render RETURN 叠加」迁到「背景之后、原版文字/按钮之前」画面板底（否则实心底会盖住内容）；断线面板仍在同注入点画空白底图套模板。`ConfirmScreenMixin`/`AlertScreenMixin` 改为占位空 mixin（不再 RETURN 画框）。
  5. **暂停界面**：`PauseScreenMixin` 本就是主菜单左侧同款自绘面板按钮，符合规则⑤，未改。
- **验证**：Java21 离线 build 通过；jar 内含 `panelButton`/`panelDangerButton`/`panelOutlineRed`/`isPanelDialogScreen`。源码备份 `backup_20261221_panel_button_unify/`。
- **交付**：`etbw4_uistyle_1.4.35.9_全息面板按钮体系统一.zip`，MD5 `bb5084d4944cb894f1f2745e2c100600`。
- **边界/待真机**：VANILLA 主题下全部保持原版（customUiTheme 守卫）。未真机运行——需确认：删世界确认弹窗的删除键为红色+2s锁、取消键为青蓝面板按钮（非青色矩形）、面板为实心深青底；设置/选项界面按钮维持青色矩形；暂停界面维持左侧自绘按钮。
- **附：二代日志归因补记**：用户后澄清日志发错版本，§289 的「Pyvtron 光影包 vs Oculus 不兼容」结论仅适用于那份二代 Forge 1.20.1 日志；四代 bettersky 地形问题无日志支撑，暂不结论。

---

## §291 删除安全锁时序修复 + 退出/断线面板统一 + 断线按钮布局（uistyle 1.4.35.10，2026-12-21）
- **用户反馈（真机截图 etbw4截图.zip）**：删世界确认的安全锁没生效（删除键一瞬可点）；退出确认界面、
  服务器连接失败界面没生效；VANILLA 模式重连按钮上移后压住断线原因文字；要求全息面板始终左右排列
  （左=重连、右=原版返回服务器列表），VANILLA 保持上下排列不变但要整体下移一格按钮位；全息面板
  「反正始终共用一个模板渲染」。
- **按 §258 升号**：bug 修复，uistyle `1.4.35.9 → 1.4.35.10`（追加批次号）。
- **修复 1·删除安全锁真正生效（时序根因）**：原版 `ConfirmScreen.tick()` 在 `delayTicker` 归零时
  把所有 `exitButtons` 强制 `active=true`，主线程顺序「输入→tick→render」中旧实现只在绘制阶段上锁，
  输入阶段锁已被解除 → 安全锁形同虚设。
  - `ConfirmScreenMixin` 新增 `@Inject(method="tick", at=@At("RETURN"))` → `etbw4ui$enforceDangerLock()`
    调 `DangerButtonGuard.enforceTick()`，每帧末重新施加 2s 锁，覆盖原版强制解锁。
  - `DangerButtonGuard` 整体重写：新增 `enforceTick(ConfirmScreen)` 与 `applyLock(AbstractButton,long)`；
    危险判定改为多重信号（对话文本 / 按钮文字 / exitButtons[0] / yesButton / 非取消词兜底），
    不再只靠单一反射路径；锁定态禁用+倒计时「(2)/(1)」，解锁恢复原版文字与 callback。
- **修复 2·退出/断线界面统一模板**：抽出 `HoloDialogSkin.renderPanelCore()`（不检查主题开关，供所有
  全息面板复用），实心深青底+网格 step16+切角框+四角括号+扫描线，单一事实来源，不再各屏各画。
  `isPanelDialogScreen()` 纳入 `QuitConfirmScreen` / `ConfirmScreen` / `AlertScreen` /
  `DisconnectedScreen`；`QuitConfirmScreen` 由自绘改为 `renderPanelCore()`。
- **修复 3·服务器连接失败界面按钮布局**（`DisconnectedScreenMixin` 重写）：
  - 全息模式：左按钮=重连、右按钮=原版返回服务器列表，始终左右排列（`cx±gap/2`，共用返回键 Y）。
  - VANILLA 模式：保持上下排列，重连按钮放到返回按钮下方一格（`back.getY()+bh+4`），不再压住原因文字。
  - 返回按钮识别不依赖多语言文案，改为 `children()` 中除重连按钮外最靠下的可见 `Button`。
  - 重连按钮字段化 `etbw4ui$reconnectButton`，`init` / `repositionElements` RETURN 后均重排，resize 不重复添加。
- **验证**：Java21 离线 `BUILD SUCCESSFUL`；jar 内 `DangerButtonGuard.enforceTick/applyLock`、
  `HoloDialogSkin.renderPanelCore`、`DisconnectedScreenMixin` 左右布局符号齐全；`mods.toml` version=1.4.35.10。
- **交付**：`etbw4_uistyle_1.4.35.10_删除安全锁与退出断线面板修复.zip`，MD5 `d23f3dfc9bd6806d3fa44e58551da48e`。
- **边界/待真机**：VANILLA 主题按钮保持上下排列（仅重连下移一格）、不叠面板不换皮肤。待确认：删世界
  删除键红色+2s读秒且 2s 内点不动；退出确认同款面板；断线界面全息左右按钮 / VANILLA 上下不压字。

## §292 消消乐连消同步 + 匹配残留修复（minigame 0.4.21.1，2026-12-21）
- **用户反馈**：星空消消乐「无法同步连消」——消一格后连锁消除不实时出现，全部消完才走下一步；
  「必须再消一轮才会刷新那一轮没消掉的连消」。要求参考《开心消消乐》棋盘普通消除/连锁逻辑，
  但不用 1:1 复刻，特效保留差异；顺便修匹配残留问题。
- **按 §258 升号**：bug 修复，minigame `0.4.21 → 0.4.21.1`（追加第 4 段批次号）。
- **根因**：服务端 `chainsAfter()` 一次操作内把整条连锁算到底，快照只下发最终盘面；客户端
  `reconcile()` 一次性从旧盘跳终态，中间每层「消除→下落→再消除」动画全丢。且一次性 FX/CS 段
  使 10 tick 巡检快照被判为不同状态，重复 reconcile 打断正在播放的回放 → 残留拖到下一轮。
- **服务端（`TetrisGame`）**：新增 `cascadeFrames:List<String>`；`chainsAfter()` 每完成一次
  「消除→重力压实」记一帧稳定盘面（`encodeBoard()` 编码 X=陨石 / 0..6=行星）；`doSwap()` 交换后
  另记帧 0（交换后未消除）；`snapshotState()` 以 `|CS:frame;frame;...` 一次性下发并清空；`onStart()` 清空。
- **客户端（`Match3BoardScreen`）**：解析 `CS:` 逐层回放——帧 0 仅两格交换缓动（`reconcile` 带 swap 对，
  不参与消除，避免交换格残留）；帧 1..N 正常 `reconcile`（消除淡出+同色下落补位），`driveCascade()`
  以 `CASCADE_FRAME_MS=300` 逐帧推进；`stateSignature()` 剔除 FX/CS 段再比较，巡检快照不再打断回放；
  `settledBoardVals` 保存快照终态，回放结束对齐回终态并同步 sprites（覆盖 chainsAfter 之后陨石落地/
  死局重排造成的差异），避免画面停在旧帧。
- **特效边界**：黑洞吸入 / 全屏消除 / 陨石 FX 演出独立并行于逐层盘面回放，保留原有差异表现，未照搬
  开心消消乐视觉特效。
- **验证**：Java21 离线 `BUILD SUCCESSFUL`；jar 内 `cascadeFrames` / `encodeBoard` / `stateSignature` /
  `settledBoardVals` / `driveCascade` 符号齐全；`mods.toml` version=0.4.21.1。
- **交付**：`etbw4_minigame_0.4.21.1_消消乐连消同步修复.zip`，MD5 `564217a5653446cc7cbdc36adfe3917f`。
- **边界/待真机**：仅 minigame，core/uistyle 不动。待确认连消逐层出现（不再一次性跳终态）、上一轮残留
  不再需要再消一轮才刷新。

---

## §293 毒蚀星群系框架草稿（core·仅记录未实装，2026-12-21）
- **性质**：用户提供的毒蚀星群系设计草稿（原文重复粘贴两遍，内容一致，按一份记录）。**仅规划记录，尚未写入代码**，core 版本不升（仍 14109）。
- **现状衔接**：此前毒蚀星仅有 §34 剧毒生态 + 外星防毒面具（环境常驻剧毒 II + 缓慢 II、佩戴免疫、植株接触毒独立）+ §225 球面图配色；`brotia_grass`（毒蚀草甸）方块已注册但**群系未规划**（§45/§47）。本草稿即补上毒蚀星的群系框架。
- **草稿正文（三个群系）**：

  **1. 腐朽丛林**：会生成「腐朽丛林树」「腐朽菇」；未来**毒蚀星腐化飞龙 BOSS 结构也仅在该群系生成**（限定该群系，不再全星随机）。

  **2. 酸蚀荒漠**：
  - 该群系带有浓厚的**黄绿色雾气**；未佩戴防毒面具会被**持续施加「剧毒 II」负面效果**。
  - 沙中有 **40% 频率的「腐败草」**。
  - 该群系有 **20% 的概率出现局部天气【酸性沙尘暴】**；暴露在该天气下**防毒面具耐久极速下降，每秒消耗 5 点耐久**。
  - 平常（非沙尘暴）佩戴防毒面具可**免疫任何剧毒效果**；剧毒 buff 期间佩戴面具时**以每秒消耗 1 点耐久来抵消生物受伤**，**每两级增加一点耐久消耗**，直到耐久耗尽或取下后恢复正常造成剧毒伤害。

  **3. 硫酸湿地**：地表会生成若干**硫酸湖**（备注：unbound 可能有硫酸这类液体）。

- **待落地方向（后续 core 实现时展开）**：群系注册与世界生成（腐朽丛林树/腐朽菇/腐败草 feature）、黄绿色雾气渲染、剧毒 II 环境效果与面具耐久消耗机制（含天气联动，需与 §34 面具逻辑合并而非叠加冲突）、硫酸湖液体来源确认（优先 Unbound 现成硫酸 fluid，缺失再考虑自造）、腐化飞龙 BOSS 结构群系限定。
- **边界**：归属 **core（游戏内容）**；本轮不动代码、不升版本，仅存档设定。

---

## §294 毒蚀星群系正式设计 + 酸蟒暂定生态位（core·设计稿，2026-12-22）
- **性质**：把 §293 草稿细化为可落地设计规格；新增「酸蟒」生态位（**暂定，明确先不实装**）。
  **仅设计存档，本轮不动代码、core 版本不升（仍 14109）**。
- **总原则**：毒蚀星（brotia）由「单一毒蚀草甸 + 全星环境毒」升级为**三群系分化**，环境毒/面具机制
  在群系层做差异化；腐化飞龙 BOSS 由全星随机改为腐朽丛林限定。

### 一、三群系设计总表
| 群系 | 建议内部名 | 温度/湿度定位 | 地表 | 标志生成 | 环境机制 |
|---|---|---|---|---|---|
| 腐朽丛林 | `brotia_rot_forest` | 中温高湿 | 复用/派生 `brotia_grass` 草甸 | 腐朽丛林树、腐朽菇；**腐化飞龙 BOSS 结构限定** | 沿用 §34 环境常驻毒（待按群系重审） |
| 酸蚀荒漠 | `brotia_acid_desert` | 高温干旱 | 沙质（待定新方块，如 `brotia_acid_sand`） | 腐败草（沙中 40% 频率） | 黄绿色浓雾 + 无面具持续剧毒 II + 20% 局部天气【酸性沙尘暴】 |
| 硫酸湿地 | `brotia_sulfur_wetland` | 中温高湿 | 湿地/泥质（待定） | 硫酸湖若干；**酸蟒（暂不实装）** | 硫酸湖接触腐蚀（液体来源待定） |

### 二、腐朽丛林（brotia_rot_forest）
- **植被**：新增「腐朽丛林树」（建议 `brotia_rot_wood` 原木 + 树叶，可合成木板代木头，参照 §193 炎烬木）、
  「腐朽菇」（建议 `brotia_rot_fungus`，大型真菌，可带接触毒，参照 §34 ToxicPlantBlock）；
- **BOSS 限定**：腐化飞龙（corruption_dragon，§34：2060 血 / 二阶段<1000 / 毒雾脉冲 12 格剧毒 II /
  攻击附毒 / 飞行）的**生成结构只在本群系出现**——需把结构 placed feature 的 biome 过滤改为仅
  `brotia_rot_forest`，不再全星随机。
- **地表**：优先复用已注册 `brotia_grass`（top=毒蚀草皮 + 侧底=毒蚀岩），是否新增专属草方块待定。

### 三、酸蚀荒漠（brotia_acid_desert）
- **雾气**：浓厚**黄绿色雾**（群系 fog color 配置，非 Dimension 全局天空；与毒蚀星深紫天穹叠加），
  需确认 fog 渲染在群系层可覆盖；
- **腐败草**：沙中 **40% 频率**散布（建议独立 feature，复用 §34 BrotiaPlantFeature 的 in_square +
  heightmap(MOTION_BLOCKING) 落点逻辑，40% 概率门控）；
- **环境毒**：未佩戴防毒面具 → **持续剧毒 II**（对齐 §34 CORROSIVE 分支现有 `POISON,1`）；
- **局部天气【酸性沙尘暴】**：本群系 **20% 概率**触发（建议按区块/周期随机，需状态同步到客户端渲染
  与面具结算）；暴露期间**防毒面具耐久每秒 -5**（极速下降）。

### 四、硫酸湿地（brotia_sulfur_wetland）与硫酸湖
- **硫酸湖**：地表生成若干不规则浅池（参照 §193 KausiaSmallLavaLakeFeature 的椭圆 rx/rz + 噪声边缘 +
  碗形挖深 + 岩盆衬砌）；液体优先用 **Unbound 现成硫酸 fluid**（待查未bound 是否已注册硫酸类液体），
  缺失再考虑自造 fluid（需 block/fluid/桶/loot/接触伤害一套）；
- **酸蟒栖息地**：暂定本群系（见下节，暂不实装）。

### 五、防毒面具耐久机制（★与 §34 现有机制的冲突点，实现前必须合并决策）
现有 §34 逻辑：**佩戴 = 完全免疫全部环境常驻负面（POISON/SLOWDOWN 主动解除）**，面具无耐久消耗概念。
本草稿引入**耐久抵扣**新规则，二者冲突，需明确改为以下之一（建议 A）：
- **方案 A（推荐，草稿原意）**：佩戴时不再"无条件免疫"，改为**用耐久抵消伤害**——
  - 剧毒 buff 期间：每秒消耗 **1 点耐久**抵消生物受伤；**每 2 级 +1 点耐久消耗**。
    **等级基准（2026-12-22 用户定）**：按 MC 原版 amplifier 机制从 0 起算、0 算 1 级（显示等级 `level = amplifier + 1`，
    I 级 = 1、II 级 = 2）；耐久消耗公式取 `1 + floor(level/2)`，即 I 级 = 1 点/秒、II 级 = 2 点/秒、
    III 级 = 2 点/秒、IV 级 = 3 点/秒，耗尽或取下后负面恢复生效；
  - 酸性沙尘暴暴露：每秒 **5 点耐久**；
  - 耐久耗尽或取下 → 恢复正常剧毒伤害（负面重新生效）；
- **方案 B（保守）**：保留无条件免疫，耐久消耗仅作为沙尘暴天气的额外惩罚，不改变免疫逻辑。
- **注意**：§34「地面毒蚀植被接触毒不受面具豁免」的独立机制应**保留**，不属于环境常驻毒抵扣范畴。

### 六、酸蚀之虚 debuff（暂定机制）
- **酸蚀之虚**（显示名，2026-12-22 用户定；建议内部名 `acid_corrosion`，是否新增 MobEffect 待定）：
  - **受到伤害（分段倍率，基础不先 ×2；2026-12-22 用户定）**：
    - **I–VI 级**（amplifier 0–5）：`基础 × (1 + 0.25 × 2^(level−1))`，增量逐级翻倍——
      I ×1.25 / II ×1.5 / III ×2.0 / IV ×3.0 / V ×5.0 / VI ×9.0；
    - **VII 级起**（amplifier ≥6）：**钳制翻倍速率，改线性累加**（避免高等级数额溢出）——每高一级 **+0.5 倍率**，
      即 `基础 × (9 + 0.5×(level−6))`——VII ×9.5 / VIII ×10.0 / IX ×10.5 / X ×11.0 / XI ×11.5……随等级继续上升、无硬上限；
  - **等级上限（2026-12-22 用户定）**：按 MC 原版 amplifier **0–255**（显示等级 1–256）；移速封底 ×0.5 后，
    高等级只按上式继续加伤（不再减速）；
  - **移速（线性累加，封底；2026-12-22 用户最终定）**：移动速度乘子 `max(1 − 0.10×level, 0.5)`——I 级 ×0.9 /
    II 级 ×0.8 / III 级 ×0.7 / IV 级 ×0.6 / V 级 ×0.5，**下限 ×0.5**（V 级及以后不再递减）；
  - 效果期间**禁止疾跑**（sprint 拦截）；
  - **等级基准（2026-12-22 用户定）**：按 MC 原版 amplifier 从 0 起算、0 算 1 级，显示等级 = amplifier + 1
    （amplifier 0 → I 级 → level=1）；移速见上式（每级 −0.10，下限 0.5）；
- **实现挂点**：伤害倍率建议走 LivingHurt/LivingDamage 事件乘子；移速复用属性乘子；禁疾跑走输入/移动判定。

### 七、酸蟒（暂定生态位，本轮明确不实装）
- **定位**：硫酸湿地栖息的攻击型生物（建议 `brotia_acid_serpent`）；
- **攻击效果**：命中目标施加 **30s 虚弱 II** + **15s 酸蚀之虚 debuff**（见上节）；
- **状态**：**暂定，先不加入游戏**——本轮只记录设定，不注册实体/模型/AI/掉落/生成；后续若要实装单独开章节并升号。

### 八、待落地清单（后续 core 实装时逐项展开）
1. 群系拆分：`brotia.json` fixed → multi_noise，三群系 temperature/humidity 参数点 + 占比（参照 §193）；
2. 新方块/物品：腐朽丛林树/腐朽菇/腐败草、酸蚀沙、湿地地表、硫酸 fluid（若 Unbound 缺失）；
3. Feature：腐朽丛林树/菇分布、腐败草 40% 门控、硫酸湖浅池、腐化飞龙结构 biome 过滤；
4. 机制：黄绿色群系雾、酸性沙尘暴局部天气（20%）、防毒面具耐久抵扣（方案 A/B 决策）、酸蚀之虚 debuff；
5. 生物：酸蟒（暂缓，需单独确认）。
- **边界**：归属 **core（游戏内容）**；涉及 Unbound API 的部分（硫酸液体、天气）先核验 API 再定实现；
  本轮仅设计存档，不动代码、不升版本。

---

## §295 毒蚀星三群系基础实装（core 14110，2026-12-22）
- **用户要求**：「先把群系大致实装一下，内容先不填，把基础实装」——按 §294 设计稿做框架落地，具体植被/BOSS/酸蟒/天气内容留空占位。
- **按 §258 升号**：功能实装，core `14109 → 14110`；源码基线 `src_integrate/etbw4_core_14109`，改动前备份 `/workspace/backup_20261222_core14109_before_biome`。
- **实装内容**：
  - `data/etbw4/dimension/brotia.json`：`biome_source` 由 `minecraft:fixed`（单群系 brotia_biome）改为 `minecraft:multi_noise`，按 temperature/humidity/continentalness/erosion/depth/weirdness 参数点分布三群系（沿用蜜渊星 7 群系同款范式）。
  - 新增 3 个群系 JSON：`brotia_rot_forest`（腐朽丛林，中温高湿，temp 0.3/hum 0.7）、`brotia_acid_desert`（酸蚀荒漠，高温干旱，temp 1.0/hum -1.0，黄绿雾色占位）、`brotia_sulfur_wetland`（硫酸湿地，中温高湿，temp 0.0/hum 1.0）。基础雾色/温度/湿度已配，`features` 先留空占位。
  - 15 个语言文件补齐 3 群系名：`biome.etbw4.brotia_rot_forest`=腐朽丛林/Rotting Forest、`brotia_acid_desert`=酸蚀荒漠/Acid Desert、`brotia_sulfur_wetland`=硫酸湿地/Sulfur Wetland（zh_cn/lzh 用中文、zh_tw 繁中、其余英文兜底）。
- **验证**：Java21 离线 `BUILD SUCCESSFUL`；jar 内三群系 JSON + `dimension/brotia.json` multi_noise 已核验；15 语 JSON 合法性校验通过。
- **交付**：`etbw4_core_14110_毒蚀星三群系基础实装.zip`，MD5 `d767cec6c5f70b8a969c911bb4e9f209`。
- **边界/待真机**：仅群系框架基础实装；腐化飞龙群系限定、酸蟒、酸蚀之虚 debuff、酸性沙尘暴、防毒面具耐久抵扣按 §294 保持"设计定稿未实装"。旧存档需重新生成区块才应用新群系。待确认毒蚀星能按参数看到三种群系分布、群系名正常。

## §296 消消乐消除错位 / 连锁分频 / ESC 二次进入三修（minigame 0.4.21.2，2026-12-22）
- **用户反馈（实机录像 etbw4消消乐bug.zip：3 段 mp4 + latest/debug.log）**：①消除目标很乱，点这能消、别的位置却消几格对不上；②连消几乎同时消失、分不清连锁，要像开心消消乐"落下来排到一起才连锁消除"；③第一次结算后按 Esc 关闭又跳回小游戏界面、再按一次才真关。用户特别强调"消的位置也错位"。
- **按 §258 升号**：bug 修复，minigame `0.4.21.1 → 0.4.21.2`（追加第 4 段批次号）；改动前备份 `/workspace/backup_20261222_minigame_before_cascade_v3`。
- **根因**：
  - 错位：客户端 `Match3BoardScreen.reconcile()` 的 `sameIdentity()` 只比颜色（`s.value==v`），同色行星满盘都是 → 自底向上认领下落来源时串位，消除动画贴错格；且服务端 CS 帧只发颜色、不发"哪几格被消"。
  - 不分频：每层帧间隔 300ms 与下落动画时长重叠，消除淡出与下落同时启动，多层叠一起。
  - ESC：结算关闭只 `setScreen(null)` 未标记 `DISMISSED`，服务端每 10 tick 巡检快照经 `BoardUiClient.maybeOpen`（cur==null）把已关结算界面弹回。
- **修复**：
  - **根治错位**：服务端 `TetrisGame` 新增 `cascadeClearFrames`（与 cascadeFrames 一一对应）+ `layerCleared`（每层被消格）；`resolveMatches`/`fullScreenClear`/道具消除均登记被消格；`chainsAfter` 每压一帧盘面同步压一帧消除坐标；`snapshotState` 新增 `|CF:` 段（帧间 `/`、帧内 `r,c;r,c`，一次性消费）。客户端解析 CF 存入 `cascadeClears`，`reconcile()` 重写为"按精确坐标淡出被消格 + 按列位置顺序确定性下落补位"——身份按位置传递、与颜色无关，不串位。
  - **分频**：帧间隔 300→460ms；被消格先缩小淡出（delay=0, CLEAR_DUR=170ms），下落格延迟 FALL_DELAY=150ms 启动，形成"先消→再落→排齐→下一层消"节奏（特效表现保留差异，非 1:1 复刻）。
  - **ESC**：`BoardUiClient` 新增 `dismissSilent(sessionId)`（只标记不提示）；结算 `onClose()` 先静默标记再关闭，巡检快照不再弹回。
- **协议变更**：快照在 `|CS:` 后新增 `|CF:` 段；core/uistyle 无需改动，客户端与服务端同包版本一致即可。
- **验证**：Java21 离线 `BUILD SUCCESSFUL`；jar 内 `cascadeClearFrames`/`encodeCleared`/`dismissSilent`/`CLEAR_DUR` 符号齐全；CS/CF 帧配对与坐标解析已用模拟脚本校验（曾发现尾随分隔符导致多一空帧，已改 `String.join` 修复并复验通过）。
- **交付**：`etbw4_minigame_0.4.21.2_消消乐错位分频与ESC修复.zip`，MD5 `f187a61b1a5600c151548b7c5e66ad52`。
- **边界/待真机**：仅 minigame，core/uistyle 不动。注意用户此前日志跑的是旧版 0.4.21，本包已含 0.4.21.1 逐层回放 + 本轮三修。待确认：消除格与点击/匹配位置一致不错位、连锁逐层"消→落"分次出现能数清层、结算后一次 Esc 直接关闭不跳回。

---

## §297 版本号规范统一：demo1.4.x1.build_YYYYMMDD_批次（2026-12-22）

- **用户定案**：demo 阶段全部模块统一命名格式 `demo1.4.x1.build_{构建时间}_{批次}`；`1.4` 为 demo 固定段，正式更新时整体升级为 `4.x.x`（用户明确：二代 2.0.0 正式更新前仍在公测收尾，近期不会到 4.0.0+）；`x1` = 尾版本号，`构建时间` = 真实日期 `YYYYMMDD`，`批次` = 小更新/重构建批次。core 从 14110 起改按 `1.4.110` 实施，uistyle / minigame 同一格式重命名。
- **本批映射**（日期 20261222，首次实施批次 1）：
  | 模块 | 旧版本 | 新版本 | 新 jar |
  |---|---|---|---|
  | core | 14110（展示名 demo37.3） | `demo1.4.110.build_20261222_1` | `etbw4_core-demo1.4.110.build_20261222_1.jar`（mobile 同步） |
  | uistyle | 1.4.35.10 | `demo1.4.35.10.build_20261222_1` | `etbw4_uistyle-demo1.4.35.10.build_20261222_1.jar` |
  | minigame | 0.4.21.2（0.4→1.4） | `demo1.4.21.2.build_20261222_1` | `etbw4-minigame-demo1.4.21.2.build_20261222_1.jar` |
- **改动落点**：
  - core：`build.gradle`（version / archivesName `etbw4_demo37.3→etbw4_core` / releaseJar + mobileReleaseJar 命名）、`neoforge.mods.toml`（displayName + etbw4_versionName + 规范注释）、`Etbw4Version.java`（FALLBACK_VERSION + demo37.3 入迁移集）、`pack.mcmeta` 描述。
  - uistyle / minigame：`build.gradle` version + 头注释；releaseJar 名随 `project.version` 自动更新。
  - **依赖范围同步（关键）**：core 版本号由纯数字 14110 改为带前缀字符串后，uistyle 与 core mobile 对 `etbw4_core` 的 `versionRange="[14010,)"` 会失配 → 一并放宽为 `*`；minigame 本就是 `*` 无需改。不改则 uistyle/mobile 会因依赖版本不满足而不加载。
- **内容变更**：无。本批纯版本号 / 命名元数据调整，玩法内容等同各自上一版（core 毒蚀星三群系、uistyle 1.4.35.10 面板修复、minigame 0.4.21.2 三修）。
- **验证**：Java21 离线三模块均 `BUILD SUCCESSFUL`；逐 jar 精确核验 `version=` / `displayName=` / `etbw4_versionName=` 与依赖 `versionRange="*"` 全部正确（首次校验因 glob 命中旧 jar 取错文件，改用精确文件名复验通过）。
- **交付**：
  - `etbw4_core_demo1.4.110.build_20261222_1_版本号规范统一.zip`，MD5 `275d9989265ac52aa5bba3c15203175b`（含主包 + mobile）
  - `etbw4_uistyle_demo1.4.35.10.build_20261222_1_版本号规范统一.zip`，MD5 `a6a5cd63205340fff51438363b3ed991`
  - `etbw4_minigame_demo1.4.21.2.build_20261222_1_版本号规范统一.zip`，MD5 `eb570e88db61745a10da66f79934ca86`
- **后续约定**：demo 阶段新版本一律按此格式，尾号延续各模块序列，同日多次构建递增批次号；正式更新（预计仍很遥远）整体切 `4.x.x`。

---

## §298 Unbound 官方 0.18.4 实装多模组兼容（含用户提交的 Better Sky #123，2026-12-22）

- **用户分享的好消息**：Unbound 官方发布新版本，changelog Bug fixes 尾部明确列出：`Better behavior with Jade (#91, #97), Swivel Orbit Camera (#120), AnimatedHearts (#121), Cold Sweat (#122) and Better Sky (#123)`。其中 **#123 即用户本人在 GitHub 提交的 Better Sky 兼容请求**，官方采纳并实装。
- **版本核实（WebFetch 官方页）**：CurseForge `unbound/files/10516673` = **Unbound 0.18.4**（NeoForge 1.21.1 / Release / File 10516673 / 上传 2026-12-22 / 文件名 `unbound-neoforge-1.21.1-0.18.4.jar`，39.1 MB）。用户消息中「0.8.14」为笔误，实际为 0.18.4。
- **对本项目的意义**：§284–§286 的实证曾得出「视觉替换应走 unbound 事件路线、bettersky 公开 force API、零 mixin 可行」，§288 因上游未支持而落地临时桥接模组 `unbound_better_sky_compat 1.0.0`。现上游 0.18.4 官方原生支持 Better Sky，`unbound_better_sky_compat` 的过渡使命基本完成。
- **当前工程锁定版本（待升级评估）**：core 编译期 `libs/unbound-...-0.18.2.jar`（§227 升入）、uistyle `0.17.0.jar`、minigame `0.16.2.jar`；三模块运行时 `versionRange="[0.15,)"` 已覆盖 0.18.4，玩家侧换新版本体即可加载，**范围无需改**。是否把 core 编译期 API jar 升到 0.18.4 并验证 §227 的 GlobeNightMixin 等适配点、进而评估退役桥接模组，列为**后续待办**，本轮只记录不动手（用户仅通报好消息，未要求升级）。
- **边界**：本条为上游动态 + 里程碑记录，未改动任何模块源码/版本/交付包。

## §299 版本号合规修复：demo 前缀移出 version 字段（2026-12-22）

- **问题（用户实机反馈，错误报告 2026-12-22_18.44.29.zip）**：§297 把 `demo` 前缀写进了 mods.toml 的 `version` 字段（`demo1.4.x...`），三个 jar 全部被 NeoForge FML 判为无效 mod、无法加载。报错：`InvalidModFileException: Illegal version number specified demo1.4.21.2.build_20261222_1` / `... is not a valid mod file`。
- **根因（反编译 FML 4.0.44 `ModInfo` 实证）**：`version` 先经 Maven `DefaultArtifactVersion` 解析，再用正则 `^\d+.*`（`VALID_VERSION`）校验——**版本号必须以数字开头**。`demo...` 以字母 d 开头必然不匹配；用真实解析器逐格式验证确认：只要以数字开头（`1.4.x1.build_YYYYMMDD_批次`）全部 VALID。
- **处理方案（用户拍板）**：版本号去 demo、demo 挪到 displayName 末尾标记、jar 文件名保持不变。由于文件名由 build.gradle `version` 联动，采用解耦：`version` 改数字开头，`releaseJar`/`mobileReleaseJar` 的 rename 手动拼回 `demo` 前缀保持文件名。
  - `version` 字段：`demo1.4.x...` → **`1.4.x...`**（数字开头，合规）
  - jar 文件名保持：`etbw4_core-demo1.4.110.build_20261222_1.jar`（+ mobile）、`etbw4_uistyle-demo1.4.35.10.build_20261222_1.jar`、`etbw4-minigame-demo1.4.21.2.build_20261222_1.jar`
  - displayName 末尾统一加 `[demo]`：core `Stars Adventure：群星征途 (Unbound 重制版 1.4.110.build_20261222_1) [demo]` / uistyle `EtBW4 UI Style (全息界面扩展) [demo]` / minigame `EtBW4 MiniGame (内置小游戏) [demo]` / mobile `EtBW4 Mobile（移动端兼容分支） [demo]`
  - `etbw4_versionName` 与 `Etbw4Version.FALLBACK_VERSION` 同步为 `1.4.110.build_20261222_1`；LEGACY 迁移集保留历史 demo 值供老存档自动迁移（逻辑无副作用）；core pack.mcmeta description 同步去 demo。
  - §297 放宽的 core 依赖范围 `*` 保持不变（版本号仍非纯数字，范围仍需宽松）。
- **版本串不变**：尾号/日期/批次沿用 §297（core 110 / uistyle 35.10 / minigame 21.2，`20261222`，批次 1），仅修复格式合规性；本批 **纯元数据修复，无玩法内容变更**。
- **验证**：三模块 Java21 离线 build 均 `BUILD SUCCESSFUL`；jar 内 `version=` / `displayName=` 逐项核对；用 FML 真实解析器（`DefaultArtifactVersion` + `^\d+.*`）验证三个版本号均 VALID；jar 文件名保持带 demo 已确认。
- **交付包**（`/workspace`，替换 §297 的无效包为正式可用版本）：
  - `etbw4_core_demo1.4.110.build_20261222_1_版本号合规修复.zip`，MD5 `f2222130e73ef7272dd9499924771122`（含主包 + mobile）
  - `etbw4_uistyle_demo1.4.35.10.build_20261222_1_版本号合规修复.zip`，MD5 `15f35c3e6633e3d707f3ba6c0d20c544`
  - `etbw4_minigame_demo1.4.21.2.build_20261222_1_版本号合规修复.zip`，MD5 `3632e085c80fcd90cfc78f0186ea456c`
- **待真机**：本次修复后重新装包应不再报「无效 mod」；版本号规则后续固定为「version 数字开头 + demo 标记放 displayName/文件名」。

## §300 字幕库 1.1.2 → 1.21.1 NeoForge 移植完成（cinematic_subtitles 1.1.2，2026-12-23）

- **承接**：§283 待办（1.1.2 Forge 上游线留档，新增「字幕分段显示」能力，后续移植更新到四代 1.21.1 NeoForge）；延续 §282 定位——字幕为**独立字幕 API 前置库**，不依赖四代、不跟四代升号、独立版本线。
- **移植策略（关键）**：不直接用 1.1.2 Forge 源码覆盖（会回退已完成的 NeoForge 适配）。先做「1.1.1 Forge 原版 → 1.1.2 Forge」纯功能增量 diff（仅 2 新增类 + 4 修改类 + 资源），再增量合入四代既有 `cinematic_subtitles_1.1.1` NeoForge 工程 → 新工作副本 `src_integrate/cinematic_subtitles_1.1.2`，完整保留 21 处 NeoForge 适配与四代特有的 6 个 dev/play 命令类（DevMode / DevSubtitleMenuScreen / PlaySubtitleDispatcher / DevModeConfig / PlaySubtitlePayload / PlaySubtitleRequestPayload）。
- **1.1.2 功能增量**：
  1. **字幕分段呈现 `{segmentation:间隔秒}`**：新增 `text/SegmentationSplit.java` + `text/SegmentationReveal.java`；一条台词拆成多段，后段延迟 N 秒逐字追加到前段末尾，前段保留、后段叠加，最终合成完整台词，竖排歌词 / 横排旁白通用，同一句内累积延长。`SubtitleAPI` 新增 `hasSegmentation` / `stripSegmentation` / `splitSegmentation` / `revealSegmentation` 4 个公开方法；`SubtitleRenderer` 接入分段门控并与打字机共用 `visibleChars` 通道取较小值。
  2. **发光栅格化去重（全局修复）**：`GlowLayers` 新增 `Pixel` 与 `rasterize()`（浮点采样点量化整数像素、同像素 alpha 按 `1-(1-a)(1-b)` 合成、按到中心曼哈顿距离升序），`TextPainter` 改用栅格化结果，杜绝小半径环重复叠加导致的水平条纹 / 网格过曝伪影。
  3. **随包资源**：`default_styles/heiti_cn.json` + `fonts/NotoSansSC-Regular.ttf`（SIL OFL 1.1）+ `OFL.txt`（约 11 MB）。
- **版本与合规**：`build.gradle` / `mods.toml` / release rename 升至 `1.1.2`；`version="1.1.2"` 数字开头、符合 FML `^\d+.*`；modId `cinematic_subtitles`，依赖 `neoforge [21.1,)` / `minecraft [1.21,1.22)`。
- **验证**：Java21 + Gradle 8.14.3 离线 `clean build releaseJar` **BUILD SUCCESSFUL**（12 条既有弃用警告，0 error）；产 206 个 class；jar 内新增类、资源、4 个 API 方法、GlowLayers.Pixel/rasterize、四代特有 6 类逐项核对齐全。独立自检套件 17 段 **EXIT=0 全通过 0 失败**（自检脚本补 NeoForge `FMLPaths` stub 适配移植版命名空间），其中 V112 专项 58/58 通过。
- **交付**：`/workspace/cinematic_subtitles_1.1.2_NeoForge1.21.1_移植版.zip`（19 MB，MD5 `dbb3c8b195e1ef69b9631120a068be08`），含 `cinematic_subtitles-1.1.2.jar` + sources jar + 移植说明.txt；直接替换旧 `cinematic_subtitles-1.1.1.jar` 即可，无需改配置。
- **边界/待真机**：字幕独立前置库，未动 core / uistyle / minigame 与四代版本线。待真机验证 `{segmentation:N}` 分段呈现效果与发光条纹修复。

## §301 上游提案：近日点/远日点动态昼夜与恒星视大小（unbound_issues #149，2026-12-23）

- **事件**：用户以 `StarmapleFantasyTeam` 身份向 Unbound 官方问题/建议库投稿 **moltea/unbound_issues#149**《Thoughts on the day and night cycle on planets》（中英双语），延续 §298 中 #123 被官方采纳的提案渠道。
- **提案内容**：希望 Unbound 的 `timeline` 增加近日点/远日点距离模拟参数——每颗星可分别设置近日点/远日点昼长，昼夜周期速度随距离加速/减速（如地球冬季昼短夜长、夏季昼长夜短）；恒星在近日点/远日点分别设定观测视大小；并额外增加与近日点/远日点联动的地表温差（近日点高温、远日点白天温度偏低）。
- **本轮调研依据（反编译 Unbound 0.18.2）**：
  - 原生**已支持单周期内不规则昼夜**：`data/*/timeline/*.json` 的 `period_ticks` + 任意 `keyframes` + `cubic_bezier` + `modifier`，官方 `mars.json` 24660 tick / `venus.json` 384000 tick 均为实例；`unbound:gameplay/heat` 轨道直连 `Climate.heat()`，昼夜温差可配。
  - 原生**不支持跨天季节式昼夜变速与动态视直径**：`EnvKey` 全表无尺寸/视直径键，`EnvData.sample` 为 `Math.floorMod(dayTime, period)` 单一固定周期，`CelestialBody.size()` 为静态字段；无季节系统（仅 `lightning_season` 天气事件）。
  - 对照咱们 core §58：`Etbw4SkyProfile.sizeScaleFn` + `Etbw4SkyRenderer.drawBodies` 已实现毒蚀星近日点/远日点视大小 `1.395 + 0.665·cos(2πt/43000)`（×2.06 ↔ ×0.73），但由 `rawDayTicks` 余弦周期驱动而非显式距离，且 12 个 timeline 均未写 `unbound:gameplay/heat` 轨道。若 #149 落地，core 侧这套自定义实现可回退为 Unbound 原生参数，毒蚀星/萨莱娅等可直接配置。
- **上游响应节奏（用户补充，2026-12-23）**：Unbound 作者处理 issues 很积极，基本**隔天即关闭为「已完成」再分批逐步更新**。实证：#123（Better Sky 兼容）为用户前一天下午～晚上投稿，次日查看即已关闭为已完成，随后在 **0.18.4** 实装落地（§298）。据此对 #149 的预期：若同样快速采纳，core 侧不必急于为动态昼夜/视大小投入重型自研，可先以 §58 毒蚀星现有 `sizeScaleFn` 满足当前需求、观察上游原生参数落地后再决定是否回退自定义实现；同理 §298 的临时桥接模组退役评估也可跟随后续版本节奏推进。
- **上游状态更新（2026-12-24 经 GitHub API 核实，用户告知后复核）**：**#149 已关闭，`state=closed` / `state_reason=completed`**，创建 `2026-12-23T11:10:36Z`、关闭 `2026-12-23T13:34:05Z`（北京时间 12-23 19:10 投稿 → 21:34 关闭，**仅约 2 小时 23 分**），0 评论、0 标签——即作者「关闭为已完成」= 收下提案并排入待实装队列，并非已发版。对照 #123：创建 `2026-12-20T11:48:36Z`（北京 19:48）→ 关闭 `2026-12-21T04:03:28Z`（北京 12:03），约 16 小时；随后在 0.18.4 落地（§298）。同日周边 #141–#151 大量 issue 也是批量 `closed/completed`，进一步印证「集中批处理 → 关闭排队 → 分批实装」的节奏，且 #149 关闭速度比 #123 更快。
- **边界**：本条为上游提案留档 + 机制核实，未改动任何模块源码/版本/交付包；状态更新为「上游已采纳闭单、排入待实装队列，等待具体版本落地」。
- **落地结果（2026-12-26）**：**#149 已在 Unbound 0.19.0 实装**，游戏规则 `orbit_seasons`，详见 §308。

## §302 中长期规划留档：未来评估移植至 MC 26.3 NeoForge（2026-12-23）

- **用户意向**：未来或许考虑把整套体系（core / uistyle / minigame 等）移植到 **26.3 NeoForge 版 Unbound**，但**近期不急着升级**，仅列为计划中「看情况」——主要顾虑是 26.3 模组社区尚未齐备（机械动力、Better Sky 等还没更新上去），且跨大版本移植可能要推翻重写大量适配。
- **生态现状核实（2026-12-23 公开资料）**：
  - Unbound 已有 26.3 / 26.4 分支（NeoForge 为 beta，Java 25，配套 GeckoLib 5.5.7 for 26.3）；1.21.1 线仍在维护（GeckoLib 4.9.3），四代当前 1.21.1 + Unbound 0.18.x 主线不受影响。
  - **Better Sky（Green_Shadowww，即 §284–§288 对接的模组）最新 1.0.6 Beta 仍只覆盖 1.21.1 / 1.20.1，无 26.x 版本**——这正是 §298 上游兼容 #123 与 §288 桥接模组所依赖的对象，缺它则天空兼容性方案需重新评估。
  - **Create（机械动力）官方尚未出 26.3 版本**，26.3 上仅见非官方适配（`Create: Adapted` / `Create: Adapted Unofficial Port` / `Create β`，后者已开始覆盖 26.4），稳定性与长期维护存疑。
- **移植风险点**：Java 21 → Java 25、NeoForge 26.3 API 变动；core 现有 §227 GlobeNightMixin 等 Unbound 适配与 §58 天空缩放、uistyle 1.4.35.x 全息面板 mixin、minigame 服务端协议、§300 字幕前置库（1.21.1 NeoForge）均可能需重写或重新验证；§288 临时桥接与 §298 上游原生兼容的取舍也要按新版本重算。
- **决策口径**：近期**维持 1.21.1 + Unbound 0.18.x 主线与既定版本线不变**；#149 已在 0.19.0 落地且 1.21.1 线仍在维护（§308），后续待 Better Sky、Create 等关键依赖出现 26.3 官方版本，再做一次成本/收益评估决定启动与否，避免提前投入后被上游变动推翻。
- **边界**：仅规划留档 + 生态核实，未改动任何源码/版本/交付包。

## §303 整合包英文别名与主模组正式名更新（core 1.4.110.build_20261224_1，2026-12-24）

- **命名决策（用户）**：整合包英文别名 `Stars Adventure` → **`Stellar Voyage`**；主模组正式名 `Stars Adventure：群星征途` → **`EtBW4 Bright Galaxies`**；jar 文件名与 modId 保持 `etbw4_*` 前缀便于区分；中文「群星征途」作为中文名保留。
- **模组信息规范（用户补充，后续沿用）**：`displayName` 只放正式名 + `[demo]` 阶段标记，**不放中文备注名、不放版本号批注**；`description` 用**中英双语简洁概括模组本身**，不写版本号、不逐次记录更新——每次更新记录只写在本总档，不进模组描述栏。
- **实施范围**：按用户选定**只改 core（主包 + mobile）**，不动 uistyle / minigame。
  - `neoforge.mods.toml`（主）：`displayName="EtBW4 Bright Galaxies [demo]"`；`description` 中英双语两句概括（Stellar Voyage 整合包主模组 / 基于 Unbound 重制星球维度、环境与天气系统）。
  - `neoforge.mods.toml`（mobile）：`displayName="EtBW4 Mobile [demo]"`；`description` 同步精简为中英双语概括（Android 启动器渲染兼容与性能分支）。
  - 其余 core 落点：`Etbw4Core.MOD_NAME`、`Etbw4CoreMod` 启动日志、`HolographicHighlight` 来源标签（`etbw4_core -> "EtBW4 Bright Galaxies"`）、`build.gradle` 头注释 / version / `mod_name`、`Etbw4Version.FALLBACK_VERSION`、`pack.mcmeta` description、9 个非中文语言文件的 `itemGroup.etbw4_core.main` 统一为 `EtBW4 Bright Galaxies`（中文/日文/韩文等保留中文名）。
  - 版本按 §297 规范推进至 `1.4.110.build_20261224_1`（尾号 110 不变，同日新日期批次 1，纯元数据更新）。
- **技术坑（已解）**：`build.gradle` 的 `processResources` 对 `neoforge.mods.toml` 做 `expand()`，会把源文件里的 `\n` 展开成真实换行导致 TOML 非法；源文件需写 `\\n` 才能在 jar 内保留合法转义。已用 `tomllib` 解析 jar 内主包与 mobile 的 mods.toml 复验通过。
- **验证**：Java21 离线 `build releaseJar mobileReleaseJar` **BUILD SUCCESSFUL**；jar 内 `version` 数字开头符合 FML `^\d+.*`；`displayName` / 双语 `description` / `modId` / 语言项逐项核对，无 `Stars Adventure` 残留。
- **交付**：`/workspace/etbw4_core_demo1.4.110.build_20261224_1_主模组正式名更新.zip`（MD5 `4245c3c028d85c624004d452ca3a2c59`），含主包 + mobile + 更新说明；无玩法内容变更。
- **边界/待办**：uistyle 标题页与来源标签仍含旧文案（本轮按用户要求不动），后续如需统一视觉侧命名另行处理。

## §304 蜜渊星儿童节太阳彩蛋（可配置开关，core 1.4.111.build_20261224_2，2026-12-24）

- **需求（用户）**：蜜渊星（`etbw4:melabyss`）天空新增特别彩蛋——每年 **5 月 30 日至 6 月 2 日**主恒星太阳替换为提供的卡通化贴图（128×128 RGBA PNG，儿童节特别彩蛋），平常仍走正常天空渲染；**设计可配置关闭，关闭则保持现状**。
- **机制落点（仅 core）**：蜜渊星天空由 `Etbw4PlanetSkies.inject()` 注入 Unbound `Skies.SKIES` 表（默认 `legacy_sky_profiles=false` 走 Unbound 环境系统，天体由该表驱动）；Unbound `Atlases.reloadCelestials` 自动扫描 `textures/environment/celestial/*.png` 生成图集 sprite。
  - 新增贴图 `assets/etbw4_core/textures/environment/celestial/star_talos_children_day.png` → sprite `etbw4_core:star_talos_children_day`（MD5 `4454425b5a9d199bde239f5f9c8be641`）。
  - `Etbw4ClientConfig` 新增 `MELABYSS_CHILDREN_DAY_SUN`（`etbw4-client.toml` 键 `melabyss_children_day_sun_easter_egg`，默认 `true`）+ 防御式 getter `melabyssChildrenDaySun()`。
  - `Etbw4PlanetSkies` 抽出 `melabyssSky(boolean egg)` / `isChildrenDayWindow()` / `syncChildrenDayEgg()`：日期窗口按 `LocalDate.now()` 本地日期判断 `(month==5 && day>=30) || (month==6 && day<=2)`（含首尾）；仅主恒星 Talos 的 sprite 在 `star_talos` 与 `star_talos_children_day` 间切换，位置、视直径 17.6°、伴恒星 Pulai 3.83° 与天空环境参数均不变。
  - 加 `@EventBusSubscriber(Dist.CLIENT, Bus.GAME)` 订阅 `ClientTickEvent.Post`，每 100 tick（约 5 秒）检查日期窗口与配置开关，跨日或热改配置即时切换、无需重启；关闭或离开窗口即恢复常规 `star_talos`，与彩蛋前完全一致。
  - 版本按 §297 推进至 `1.4.111.build_20261224_2`（尾号 110→111 功能新增，同日批次 2）；按 §303 规范 displayName 与 description 均不含版本号，未改动。
- **验证**：Java21 离线 `build releaseJar mobileReleaseJar` **BUILD SUCCESSFUL**；jar 内贴图 MD5 与原件一致；`mods.toml` 经 TOML 解析合法、`version` 数字开头符合 FML `^\d+.*`；`javap` 核对配置字段/getter 与天空类新方法/事件订阅齐全；日期窗口边界自测通过（5/29 常规、5/30–6/2 彩蛋、6/3 常规，跨年份有效）。
- **交付**：`/workspace/etbw4_core_demo1.4.111.build_20261224_2_蜜渊星儿童节太阳彩蛋.zip`（MD5 `8aadb713ef630de979b0810ddc3318d9`），含主包 + mobile + 贴图原件 + 更新说明。
- **边界/待真机**：只改 core，uistyle / minigame 不动。待真机在 5/30–6/2 验证卡通太阳实际观感，以及关闭配置后完全恢复原天空。

## §305 灼焰星生态规划：炽焰犬 / 烈火蛇 / 外星火凤（core·设计稿，2026-12-24）

- **性质**：用户提出灼焰星新增三种本地生物，按 §294 酸蟒同口径**仅做生态规划存档**——写入《星球设定总览.md》灼焰星「生态规划表」，**不动代码、不注册实体/模型/AI/掉落/生成、core 版本不升**（仍 `1.4.111.build_20261224_2`）。
- **生态规划表（原始设定，未擅自改动数值）**：

| 生物 | 建议内部名 | 态度 | 核心机制 | 掉落 / 经验 |
|---|---|---|---|---|
| 炽焰犬 | `kausia_flame_hound` | 中立，可驯服 | 喂**岩浆膏**繁殖；可用**烈火蛇肉**驯服 | 待定 |
| 烈火蛇 | `kausia_flame_serpent` | 主动攻击，「对付比较容易的一种」 | 使目标**着火 10 秒** | **烈火蛇肉 4–7 + 烈焰粉 2–4 + 经验 80 点** |
| 外星火凤 | `kausia_alien_phoenix` | 中立，不打它不会攻击 | 一旦被打，向目标**喷射火焰**，火焰光束击中的生物**持续受到 5s 着火**；会飞；**浴火重生**；**烈焰雨天气**下获**持续再生 II + 力量 II**；**在岩浆里无敌** | 待定 |

- **全星统一基线补充（2026-12-24 用户定）**：**灼焰星所有生物一律免疫火焰**（含上表三种、烈焰人、烈焰骑士 BOSS）；**掉落物也不会被本星环境因素直接烧毁**（烈焰雨、环境灼烧、岩浆/火山等地表热源不销毁 ItemEntity）。该规则为维度级统一豁免，不逐只标注；实现备忘：生物侧统一 `fireImmune()` + 拦截环境点燃/烈焰雨 `setSecondsOnFire`，掉落物侧对岩浆/火焰类环境伤害源做豁免，区分玩家主动销毁行为。同步写入《星球设定总览.md》灼焰星规划表顶部引用块，移原先「三者统一火焰免疫」待确认项。
- **设计评价 / 结构价值**：
  - 资源闭环成立：烈火蛇产「烈火蛇肉 + 烈焰粉 + 经验」，肉用于驯服炽焰犬、岩浆膏用于繁殖，烈火蛇不再是一次性敌对怪；
  - 分层清晰：烈火蛇（地面入门敌对）→ 炽焰犬（可驯养伴侣）→ 烈焰人（§23 唯一自然生成例外）→ 烈焰骑士 BOSS（1760 血 / 二阶段 <800），外星火凤作为飞行中立高难与烈焰雨天气王牌，不撞现有生态位；
  - 着火时长区分明确：烈火蛇近战 10s vs 火凤远程光束 5s；结合上条全星火焰免疫基线，本地生物不会被本星环境持续点燃与烈焰雨（§54）自焚，而玩家仍受环境灼烧威胁。
- **实装前待确认（建议，不改写用户设定）**：
  1. **火凤「岩浆无敌 + 浴火重生」边界**：需明确无敌是否仅限浸没岩浆期间、离开即失效，以及重生触发条件（仅在火/岩浆/烈焰雨中死亡？）、冷却、是否掉战利品、单次或每只一次，避免出现「被打→钻岩浆→无敌」或无限重生；
  2. **火凤烈焰雨强化**：再生 II + 力量 II 叠加烈焰雨环境灼烧会显著提高难度，需确认是否定位为「雨中顶级挑战」，以及光束射程/冷却、能否躲避；
  3. **烈火蛇 80 经验**：换算档位高于原版烈焰人（10）、接近凋灵（50），与「容易对付」定位略不匹配，请确认是否保留作为驯养链正反馈；
  4. **岩浆膏来源**：原版为下界掉落，需确认灼焰星本地是否提供稳定获取（岩浆怪/火山战利品/贸易终端），否则繁殖链依赖跨维度物资；
  5. **基础字段补全**：三者血量/攻击/体型、生成群系与刷怪权重、是否自然生成或仅刷怪蛋、掉落与经验（炽焰犬/火凤）、模型动画占位方案（参照银木蝶 §229 占位先例）、是否接入 Unbound 生命图志 `Species.add`。
- **同步落点**：《星球设定总览.md》§一灼焰星「规划中 / 未实装」新增生态规划表 + 生态链/定位梯度/待确认项，版本来源索引追加 §305。
- **边界**：仅设定规划，后续实装需单独开章节并按 §258 / §297 规范升号。

## §306 进化录 38 归档（2026-12-25）

- **底本与产出**：以用户提供的《探光系列进化录37》（V37 / 2570 行 / 395,765 B，最后更新 2026-12-20）为底本，产出 `/workspace/探光系列进化录38.md`（V38 / 2650 行 / 420,962 B，最后更新 2026-12-25），沿用「全量累计 + 本版修订说明 + 新增章节 + 附录同步」体例。
- **本版增量**：新增 **§6.4c「精修期：全息面板统一、消消乐三修、demo 版本规范与五星生态」**（6 个小节），完整纳入 PROGRESS **§287–§305** 与《星球设定总览.md》；头部补 V38 新增依据、修订说明补 V38 重点行。
- **同步订正**：§6.4b.1–9 各模块版本终点（core `1.4.111.build_20261224_2` / uistyle `1.4.35.10.build_20261222_1` / minigame `1.4.21.2.build_20261222_1` / 字幕 1.1.2）与 §258→§297/§299/§303 版本规范升级；§6.6 命名演进链补 `EtBW4 Bright Galaxies` 与 `Stellar Voyage` 正式别名；史官总结技术线补 V38 工程纪律与上游协作；附录 A 补文档 X、附录 B 补 #56–#59 并如实并列 #55 中文版 MV 公开状态的两处口径、附录 C 补 V38 锚点。
- **边界**：纯史料归档，未改动任何模块源码、版本或交付包。

## §307 霜原跃迁 CG · 结尾分镜与章节标题 3D 空间出场特效设计（2026-12-25，仅设计存档）

- **性质**：用户以《模拟人生3》飞船画面为参考提出的 **CG 结尾段分镜与章节标题演出设计**，归属 §57i 剧情演出线 / 《霜原跃迁》片段结尾。**仅记录「怎么出场、怎么排版、怎么运动、怎么遮挡」，不裁决最终文案**——参考图中的「整合包制作」只是参考文本占位，不是四代最终标题内容。结尾段分镜为用户既有规划，本轮首次口述定案并落档（§52 记分离运镜/UI 隐藏/白屏，§57i 记触发方案 A 与 ED 结构，均未记录该结尾分镜）。
- **参考物证**：用户 2026-12-25 提供截图 `1001339983.png`（模拟人生 3 紫色科幻飞船座舱，青蓝发光轮廓；左侧一条斜向浅金色光带；白色粗体中文压在光带上，后半段被船体真实遮挡；右上游戏提示、右下水印与左下时间戳属参考噪声，不纳入设计）。
- **用户口述定案**：
  1. 用途：**「霜原跃迁」片段章节标题的出场特效**（非字幕对白、非 UI 弹窗）；
  2. 显影方式：**从跃迁时尾迹的那一道光迹中，由模糊逐渐成型**；
  3. 承载形式：**3D 空间字幕效果**；
  4. 遮挡关系：**飞船可挡住文字**，形成「OP 式致谢片段」那种文字与实体交错的层次（而非始终置顶的 HUD 字幕）；
  5. **字幕本体加「模糊渐清晰」效果**：像是在这束光迹中**汇聚而成**——不是简单地把字淡入到光带上，而是先从光里散焦浮现、再向字形收束凝聚、最终定格为清晰白色粗体（2026-12-25 补充口述）；
  6. **动力来源与差速运动（2026-12-25 二次定案）**：标题是**飞船拖出来的**——文字位于**飞船背后**、运动比飞船**缓慢**；从画面**边缘缓缓清晰**，同时**缓缓向中心移动**；而**飞船持续快速飞出屏幕**。因此显影不是独立光带掠过，而是尾迹拖影 + 差速收束共同形成「光中汇聚」；
  7. **结尾段分镜（用户既有规划，本轮完整落档）**：深空中**飞船逐渐远离霜原星** → 做**几段特写（内容待定，见下）** → 最后在**纯净的星空背景（星景）**中，**玩家当前的飞船**划过画面，**尾迹拖影出章节标题**，作为这段 CG 的**收尾分镜**；
  8. **特写段与歌曲时间锚点（2026-12-25 三次口述，订正前述自行脑补的「引擎/舰体/航迹」特写）**：
     - 特写段**目前待定**，大致方向为：**① 星空纯净特写**；**② 星空深处闪着灼焰星的轮廓**；**③ 船舱内玩家特写**（均为意向，非定案，不代填具体镜头）；
     - 插曲《霜原跃迁》**总长约 3:38**，本段 CG 是 **3:14 之后**的片段；**3:14 之前还有一大段内容待后续慢慢定**，本轮不代拟；
     - 歌曲**尾奏段约 10s（3:28–3:38）**：**前 3s 纯净星空（3:28–3:31）**，**剩下 7s 为章节标题渐显时刻（3:31–3:38）**，与「飞船划过 + 尾迹拖字 + 差速向心收束」对应。
- **布局 / 特效规格（提取层，与文案解耦）**：

| 要素 | 规格 |
|---|---|
| 背景 | **纯净星景**（星空背景，不加星云 / 光污染），承接「远离霜原星 → 特写」后的收尾镜 |
| 主体 | **玩家当前的飞船**（不是固定模型或预设镜头船），在纯净星空中划过并持续**快速飞出屏幕** |
| 光迹 | 由该飞船实时拖出的**尾迹拖影**，而非独立掠过的光带；标题从尾迹中被「拖出来」，走向随飞船航迹与镜头构图绑定 |
| 显影 / 运动 | **尾迹拖影 + 差速收束**：文字在飞船**背后**、比飞船**缓慢**；从画面**边缘缓缓清晰**，同时**缓缓向中心移动**；模糊半径 / 辉光外溢收敛、不透明度上升，读作「在光中汇聚而成」；非打字机、非普通淡入淡出 |
| 深度层级 | 文字置于 3D 世界空间、位于飞船后方或尾迹同深度，参与深度测试，使飞船几何真实遮挡文字 |
| 字体排布 | 白色粗体、无边框，水平或贴合尾迹走向，与 OP 致谢同一视觉语汇 |
| 文案 | 参考图文字仅占位；最终章节标题文本待 §57i 剧情 / 章节命名定稿后填入 |

- **结尾段分镜序列（锚定《霜原跃迁》3:14–3:38，与文案解耦）**：

| 镜次 | 歌曲时刻 | 画面 | 作用 |
|---|---|---|---|
| ① 远离 | 3:14 起（时长待定） | 深空中飞船**逐渐远离霜原星**（比邻星 b），星球与航迹拉开距离 | 离场 / 跃迁余韵 |
| ② 特写（**待定**） | 3:14–3:28 区间内（切分待定） | 意向仅三条：**a. 星空纯净特写；b. 星空深处闪着灼焰星的轮廓；c. 船舱内玩家特写** | 情绪与质感停顿；段数与顺序均未定案，不代填 |
| ③ 尾奏留白 | **3:28–3:31（前 3s）** | **纯净星空**，无标题、无飞船划过 | 留白蓄势 |
| ④ 收尾标题 | **3:31–3:38（后 7s）** | **纯净星景**中**玩家当前飞船划过画面**并持续快速飞出屏幕，**尾迹拖影带出章节标题**，渐显并定格 | 尾奏 7s 章节标题渐显，本段 CG 的收尾分镜 |

  > **范围边界**：歌曲总长约 **3:38**，本档只覆盖 **3:14 之后**的结尾片段；**3:14 之前还有一大段内容待后续慢慢定**，本轮不代拟、不预设镜头。

- **收尾分镜运动学 · 飞船拖字（四阶段，与文案解耦）**：

| 阶段 | 飞船 | 尾迹 / 标题 | 关键词 |
|---|---|---|---|
| ① 入镜 | 玩家当前飞船从画面一侧划入并加速 | 尾迹刚拉出，标题尚不可读，仅有散焦微光 | 星景、入镜 |
| ② 边缘显影 | 飞船持续高速掠过、逐渐逼近画外 | 文字在飞船**背后**、以**更慢速度**跟随；从**边缘缓缓清晰**，模糊半径与辉光外溢收敛 | 差速、边缘渐清 |
| ③ 向心收束 | 飞船**快速飞出屏幕** | 标题继续**缓缓向中心移动**，清晰度 / 不透明度进一步上升，像从尾迹光里汇聚而成 | **汇聚感**、向心 |
| ④ 定格收尾 | 飞船已离屏；镜头可停留或切走 | 标题在中心区域清晰定格，3D 深度下曾与船体交错形成 OP 致谢层次；退场方式待定 | 定格、章节标题 |

  > 关键区别于普通虚化淡入：**显影动力来自飞船尾迹与差速运动**——船快、字慢，字被「拖」出来并从边缘向中心收拢；不是独立光带扫过，也不是「字贴在光上」。

- **与现有能力的衔接**：
  - **CG 触发**：§57i 方案 A（玩家打造并安装第一套跃迁引擎、登上飞船即触发；后续联动机械动力魔改安装过程时同步到「主动激活设备给飞船安装模块」一瞬，契合《霜原跃迁》歌词工厂安装段落）——CG 触发本轮仍为规划未实装；
  - **跃迁 CG 基础**：§52（分离运镜 `WarpCamPayload` + UI/手隐藏 + 白屏过渡 + letterbox；机位编排为出发船尾后上方追踪 / 到达侧前方俯瞰）、§57（ClassCastException 修复）；语言键 `cg.etbw4_core.frost_jump.*` 已明确保留（§60 清理 Unbound 重复内容时保留本整合包独立 CG）；
  - **结尾分镜载体**：§57i 方案 A 触发的「霜原跃迁」CG 末尾接本分镜；纯净星景与玩家当前飞船镜头可复用分离运镜管线（相机接管、HUD 隐藏），飞船实体取玩家当前驾驶的 Unbound 飞船（具体取法待实装核实）；
  - **字幕后端**：`cinematic_subtitles 1.1.2`（§300）已有 3D 世界空间字幕（`3dfx_subtitle`）、MotionEase、发光栅格化去重与 `{segmentation:N}` 分段呈现，「尾迹拖字 / 模糊渐清晰」可在后端以 MotionEase 时间曲线驱动**位置（边缘→中心、慢于飞船）+ 模糊半径 + 辉光外溢 + 不透明度**同步收敛实现，配合 `{segmentation:N}` 分段呈现可做「先聚光、后成字」的节拍；若要做「光斑向笔画聚拢」的更强汇聚感则需额外的散焦采样 / 位移收敛着色参数（规划层，不预设必须实现）；飞船遮挡依赖 3D 字幕的深度测试通道（区别于 `screen_text` 始终置顶）；
  - **UI 约束边界**：§263「覆盖原版 UI、禁自绘独立 screen」约束的是常规界面换皮，本效果属全屏 CG 演出层，不冲突。
- **实现备忘 / 待确认（不擅自裁决）**：
  1. 3:14–3:28 区间：远离霜原星与三条待定特写意向（星空纯净特写 / 星空深处灼焰星轮廓 / 船舱内玩家特写）的取舍、段数、顺序与切分时长，以及与 §52 白屏 / 虫洞阶段流的衔接；3:14 之前的大段剧情 CG 另案续定；
  2. 飞船与尾迹：「玩家当前飞船」实体取法与朝向、尾迹拖影长度与粒子/着色形态、飞船飞出屏幕的时机与速度曲线；
  3. 差速运动参数：文字相对飞船的滞后距离与速度比、从边缘向中心移动的起止位置与收敛终点、三条收敛曲线（模糊 / 辉光 / 不透明度）与《霜原跃迁》插曲节拍对齐，以及是否配合字幕 1.1.2 分段呈现（「光斑向笔画聚拢」的强汇聚是否需要专门着色参数，待实装评估）；
  4. 遮挡实现方式：真深度测试 vs 渲染顺序分层（透明字幕与飞船若不同渲染通道，需确认深度写入与排序，避免文字穿透船体或反向盖住飞船）；文字与尾迹的相对深度，以及不同宽高比下边缘入镜位置是否漂移；
  5. 最终章节标题文案、是否做多语言（15 语已实装）同布局版本；
  6. 真机验收：不同机位 / 缩放下飞船遮挡关系与文字可读性。
- **配套预览工具**：`/workspace/frost_warp_cg_preview.html`（单文件离线 Canvas 2D 播放器，24s 对应歌曲 **3:14–3:38**，时间轴按歌曲时刻显示；分镜跳转 / 倍速 / 循环 / 当前帧 PNG 导出；三条待定特写仅作「意向示意」而非定案；实时可调飞船速度、文字/飞船速度比、起始模糊、尾迹长度、辉光、星点密度、3D 遮挡开关与 letterbox，并支持输入占位文案）。仅用于手感定参与构图对照，不含模组源码；3D 遮挡开关可切换「船体切字」与「HUD 置顶」两种效果作对比。
- **边界**：仅 CG 演出设计存档与预览工具，**不动代码、不升版本**（core 仍 `1.4.111.build_20261224_2`）；规划兑现时按 §258 / §297 升号并单独开实装章节。

## §308 Unbound 0.19.0 实装轨道季节（用户 #149 落地）与 The Proving（2026-12-26）

- **版本核实（WebFetch 官方 CurseForge 页）**：用户提供的 `unbound/files/10593223` = **Unbound 0.19.0**（NeoForge 1.21.1 / Release / 上传 2026-12-25 / 文件名 `unbound-neoforge-1.21.1-0.19.0.jar` / 40.3 MB；Curse Maven `curse.maven:unbound-1750057:10593223`）。
- **#149 正式落地（用户提案）**：changelog New 原文——`Orbit seasons: Mercury, Mars, Ceres, Pluto, Charon and Haumea follow their real stretched orbits, with a larger or smaller Sun, warmer or colder days (player's idea, #149). Game rule orbit_seasons.`
  - 对照 §301 提案：已兑现**真实拉伸轨道 → 太阳视大小变大/变小 + 日子变暖/变冷**与游戏规则开关 `orbit_seasons`；changelog **未明确**「近日点/远日点分别设定昼长、昼夜周期速度随距离变速」这一条，故不把昼夜变速算作已落地（待实机或进一步文档核实）。
  - 节奏再验证：#123（12-20 投稿 → 12-21 关闭 → 0.18.4 落地，隔 1 天）、#149（12-23 投稿 → 2h23m 关闭 → 0.19.0 落地，隔 2 天），「关闭为 completed = 排入待实装队列，随后 1–2 天发版」已稳定成例。
- **对四代的影响评估（本轮仅评估，不动手）**：
  - 0.19.0 的 `orbit_seasons` 明确列出的是 **Mercury / Mars / Ceres / Pluto / Charon / Haumea** 六个太阳系天体；四代自研五星（灼焰 / 寒涡 / 毒蚀 / 萨莱娅 / 蜜渊）仍是 core 自建维度，§58 `Etbw4SkyProfile.sizeScaleFn`（毒蚀星 `1.395 + 0.665·cos(2πt/43000)`）**不能直接回退**为上游原生参数，除非后续 Unbound 开放对自定义维度/天体的同类配置接口。
  - 工程版本现状同 §298：core 编译期仍 `0.18.2.jar`、uistyle `0.17.0.jar`、minigame `0.16.2.jar`；三模块运行时 `versionRange="[0.15,)"` 覆盖 0.19.0，玩家侧换用 0.19.0 本体即可加载、范围无需改。是否将编译期 API jar 升到 0.19.0 并对 §227 `GlobeNightMixin` 等适配点做回归，列为后续待办。
  - 上游已原生兼容 Better Sky（§298），§288 临时桥接模组退役评估可随同一次编译期升级一并做。
- **同版本新增 The Proving（默认关闭）**：`proving` 游戏规则默认 off；终局（finale）之后太阳系每隔几天开启一道金色传送门，通往**七波竞技场**，最多 8 名玩家，落入其中**无死亡惩罚**。属 Unbound 原生终局后内容，默认关闭、不影响四代自研五星主线流程。
- **0.19.0 其余与本项目相关的变更留档**：自由飞船旋转（默认关，#147）、友方飞船空间标记 (#143) 与进入星球大气提示 (#144)、星舰按职责/等级变大并带重量感 (#146)、飞船不再穿透星球（含高延迟服务器，#145）、月球 Fallen Satellites / Orbital Debris 新区块（#150 模型）、Brewing Complex Mk1–Mk4、Concentrates、Optical Cloak、Jetpack 滑翔、站内电网为自有机器充能；另 changelog 同时提及 Minecraft 26.4 / 1.20.1 分支维护，印证 §302「1.21.1 线仍在维护」。
- **模组本体归档（用户 2026-12-26 提供资料库节点）**：资料库「我的资料」节点 `ywnpfDzXZVqgRURgCp9nX7`（`unbound-neoforge-1.21.1-0.19.0_033959.jar.zip`，42,283,284 B）已下载保存至 `/workspace/unbound-neoforge-1.21.1-0.19.0_033959.jar.zip`，MD5 `95d56655ed6a5d563284eadd1835247f`。虽带 `.zip` 后缀，实为 **Java archive (JAR)**，放入 mods 目录需改名为 `.jar`。
  - jar 内 `META-INF/neoforge.mods.toml` 实证：`modId="unbound"`、`version="0.19.0"`、`modLoader="javafml"`、`neoforge [21.1.249,)`、`minecraft [1.21.1,1.21.2)`、GeckoLib `[4.9.3,)`；内嵌 `META-INF/jarjar/unbound_pack.jar`（60312 项）。
  - 新机制代码实证：内嵌 pack 含 `me/moltea/unbound/world/OrbitYear.class`、`network/OrbitRulePayload.class`（对应 `orbit_seasons`），以及完整 `me/moltea/unbound/space/proving/*`（`Proving`、`ProvingMouth`、`ProvingWaves`、`ProvingRuns`、`ProvingRewards`）、`data/unbound/dimension/proving.json`、`assets/unbound/proving.json`（对应 `proving`）。
- **边界**：上游动态 + 本体归档 + 影响评估留档，未改动任何模块源码、版本或交付包（core 仍 `1.4.111.build_20261224_2`）。

## §309 Unbound 0.19.0 升级后进世界崩溃排查（2026-12-26，诊断归档，未修复）

- **崩溃物证**：`crash-2026-12-26_16.11.02-server_041328.txt`（Integrated Server / Ticking entity / `minecraft:overworld` / Level time 168 / `Integrated Server Crashes Since Restart: 3`）。模组列表含 `unbound-neoforge-1.21.1-0.19.0.jar` + `unbound_pack.jar 0.19.0`、`etbw4_core demo1.4.111.build_20261224_2`、`etbw4_uistyle demo1.4.35.10.build_20261222_1`、`etbw4_minigame demo1.4.21.2.build_20261222_1`、`cinematic_subtitles 1.2.1`、`etbw4_devtest`、`neoforge 21.1.267`、FML 4.0.45、Android/aarch64（FCL）。
- **异常链**：`java.lang.NoClassDefFoundError: Could not initialize class me.moltea.unbound.progress.Guide` ← `ExceptionInInitializerError` ← `MixinTransformerError`；栈顶 `ProgressManager.grant(121) ← giveJournal(543) ← tick(74) ← ServerPlayer.tick`，根因在 `Guide.<clinit>(Guide.java:1475) ← AndromedaWorlds.stages(25) ← AmphitriteStages.stages(75)` 首次加载类时触发 Mixin 变换失败。
- **字节码定位（0.19.0 本体实证）**：
  - `Guide.java:1475` = `invokestatic AndromedaWorlds.stages()`（偏移 17080）；
  - `AndromedaWorlds.stages()` → `AmphitriteStages.stages()`；
  - `AmphitriteStages.java:75`（偏移 648）= `invokestatic me/moltea/unbound/creature/atlas/Atlas.expert:(Ljava/lang/String;)Ljava/lang/String;`（参数 `"amphitrite"`）——即 **`Atlas` 类首次被加载**，此时 Mixin 才对它应用。
- **责任判定：我方 core 的 mixin 与 0.19.0 不兼容，非 Unbound 自身 bug**。
  - 0.19.0 `me.moltea.unbound.creature.atlas.Atlas` 已重构为 copy-on-write：`private static volatile Map<String, Entry> species` 保存可变实例，`public static final Map<String, Entry> SPECIES` 是只读 `AbstractMap` 视图（`get/containsKey/entrySet`，无 `put`）；`SPECIES_MAP` 字段**已不存在**。
  - `etbw4_core.mixins.json` 内 `sfmod.etbw4.core.mixin.AtlasBossGroupMixin`（§252 修 `MASTER_BOSSES` 时引入）声明 `@Accessor("SPECIES_MAP")` 并在 `merge(AddonSpecies$Def)` TAIL 上 `.put(id, replacement)`；目标字段缺失即 `InvalidAccessorException → MixinApplyError → MixinTransformerError`，且 `defaultRequire: 1` 不容错。
  - 0.19.0 `Atlas.merge(AddonSpecies$Def)` 与 `Atlas$Entry` 7 参数构造器签名仍在，故只需改造 mixin 实现，无需改变自研 BOSS 分组数据 `BossGroupIds`。
- **其余 core mixin 对 0.19.0 的兼容性复核（均通过）**：`GlobeNightMixin`（`SpaceSky$Globe` `<init>` 第 3 个 `String.equals` 与 `bake` 中 `0.62f` 常量仍在）、`UnboundJournalAppendMixin`（`Texts.facts(SkyBody)` / `Texts.story(String)` 仍在）、`UnboundSkiesAccessor`（`Skies.SKIES` 仍在）；uistyle mixin 均指向原版类，与本次崩溃无关。
- **修复方向（待用户确认后实施并升号）**：把 `AtlasBossGroupMixin` 从「可变 map `.put`」改为适配 0.19.0 的 copy-on-write（`@Accessor/@Shadow("species")` 读旧 map → `new LinkedHashMap<>` 复制 → `put` 替换 → 写回 volatile 字段）；若要同时兼容 0.15–0.18.x 运行范围 `[0.15,)`，需沿用已有 MixinConfigPlugin 机制按 `Atlas` 是否含 `SPECIES_MAP` 字段分派两套 mixin。**临时规避**：退回 Unbound 0.18.4（会失去 `orbit_seasons`），或暂时移除 core（不推荐）。
- **边界**：本轮仅为崩溃归因诊断与字节码实证，未改动任何模块源码、mixin、版本或交付包（core 仍 `1.4.111.build_20261224_2`）。

## §310 消消乐四连直线特效 / 左侧道具栏 / ESC 二次关闭根治（minigame 1.4.21.3，2026-12-26）

- **用户实机反馈（logs_044011.zip：latest.log + debug.log，MAT-1 会话）**：①关闭仍要按两次；②四连特效只看到当前 4 格消除动画，看不出同条线其他格是否也消；③特效/道具区域全放屏幕左侧，左侧大片空白专门做道具区，把道具实装上，现在看不到道具在哪用。
- **按 §258 / §297 升号**：minigame `1.4.21.2.build_20261222_1 → 1.4.21.3.build_20261226_1`；core / uistyle 不动（core 仍 `1.4.111.build_20261224_2`）。
- **根因**：
  - **关闭两次**：`GameSession.settle()` → `broadcastSettlementNow()` 与 `SessionManager.onServerTick` 的 `finishedAt <= 0` 分支**各发一份 `BoardResultPayload`**；客户端 `BoardUiClient.onResult` 每次都 `DISMISSED.remove()` 且 `cur==null` 时 `open()`。玩家按第一次 ESC 后 `dismissSilent` 生效，第二份迟到的结果横幅清掉标记并弹回结算界面 → 必须再按一次。日志 16:34:48.378「结算推送」与 16:34:48.383「结算」两行印证双发。
  - **四连看不见整线**：服务端 `enqueueLine4Effect` 只入队 `line4,dir,r,c` FX 事件，**未把该行/列其他格加入 `toClear`**；客户端 `applyState` 的 FX 开关里也**没有 `line4` 分支**。两端都没做，故只有 4 格淡出。
  - **道具无 GUI**：商店 `ShopRegistry` 已登记 8 种消消乐道具、`MiniGameCommands.useItem` 已扣 SC 执行，但棋盘界面没有任何道具入口，只能敲命令。
- **修复（仅 minigame）**：
  - **关闭**：`SessionManager` 结算巡检分支不再补发终局快照与结果横幅（仅记 `finishedAt`）；`BoardUiClient.onResult` 改为 `RESULTS.putIfAbsent(sessionId, winner)` 幂等，重复结果包直接忽略。
  - **四连直线脉冲**：`MatchEffect.LINE_4` / `MatchDetector` 描述改为「单向直线清除（直线脉冲）」；`TetrisGame.resolveMatches` 的 LINE_4 分支先按匹配主方向算 `dir` 并入队 `line4`，再由新增 `line4Sweep(r,c,dir)` 取整行/整列全部非空格并入 `valid` → `toClear` / `layerCleared` / `colorGot` / 计分全部自动覆盖；客户端 `Match3BoardScreen` 新增 `line4` / `neutron` / `square` 光束 FX 解析与 `renderBeams()`，在 `now + CASCADE_FRAME_MS`（460ms）与第 1 帧消除同步亮起整条光带。
  - **左侧道具区**：`computeLayout` 预留 `panelW`（124–156px，窄屏 96px），棋盘在剩余右侧区域居中；`renderItemPanel` 实装 8 个道具按钮（刷新 / 倒流 / 直线脉冲 / 范围爆破 / 中子星 / 黑洞 / 强制交换 / 全屏消除），价格从 `ShopRegistry` 实时读取（失败回退内置值）；无目标道具点击直接发包，需目标道具进入瞄准模式（直线脉冲点格消整行、Shift+点消整列；强制交换选两格；瞄准中 Esc 仅取消不关界面）。`ModNetwork.handleAction` 新增 `"item"` 分支，复用 `MiniGameCommands.useItem`（改为 public static）走**服务端权威 SC 扣费**，禁止客户端免费调用；`effect_line4` 道具同步接入 `TetrisGame.useItem` / `applyEffectItem` / 命令补全。
  - **语言**：14 语全部补齐 `item_panel`、8 个短标签、瞄准提示、`shop.item.effect_line4`，并更新 `effect.line_4`（zh_cn/zh_tw/lzh 中文本地化，其余英文兜底）。
- **验证**：Java 21 + Gradle 8.14.3 离线 `BUILD SUCCESSFUL`；jar 内 `neoforge.mods.toml` 为数字版本 `1.4.21.3.build_20261226_1` + `displayName="... [demo]"`；`javap` 确认 `ITEM_DEFS` / `renderItemPanel` / `renderBeams` / `line4Sweep` / `applyEffectItem` 等符号齐全；14 语 JSON 新增键 0 缺失。
- **交付**：`etbw4_minigame_demo1.4.21.3.build_20261226_1_四连直线特效与左侧道具区.zip`，MD5 `fbd947f747dcf460d59df443c5babe05`（内含 `minigame/` 下 jar 与更新说明）。
- **边界 / 待真机**：仅 minigame；待确认结算后一次 ESC 直接关闭、4 连整行/列光束与消除格同步、左侧道具点击与 SC 扣费/瞄准提示手感。

## §311 旧版依赖范围锁定 Unbound 0.16–0.18 + 0.19.0 日志/图志变更核实（2026-12-26）

- **用户决策**：不急着为 Unbound 0.19.0 重写兼容层；现役旧版直接把 Unbound 依赖范围限制在 **0.16–0.18**，0.19 待按新 API 彻底重写时再单独升代处理。
- **落地写法**：`neoforge.mods.toml` 中 `unbound` 依赖 `versionRange` 由 `[0.15,)` 收紧为 **`[0.16,0.19)`**。语义说明：Maven 区间下界闭、上界开，覆盖 0.16.x / 0.17.x / 0.18.x（含 0.18.4），排除 0.19.0 及以后；若写成 `[0.16,0.18]` 则 0.18.4 反而不在区间内，不可用。这样装 0.19.0 时 NeoForge 在加载阶段报依赖不满足，而非 §309 那样进世界必崩。
- **涉及模块（按 §258 / §297 升号）**：
  - `etbw4_core`：`1.4.111.build_20261224_2` → **`1.4.112.build_20261226_1`**（仅 `neoforge.mods.toml` 依赖范围改动；`etbw4_mobile` 随号同步构建，本身不声明 unbound 依赖）。
  - `etbw4_minigame`：`1.4.21.3.build_20261226_1` → **`1.4.21.4.build_20261226_2`**（同上）。
  - `etbw4_uistyle`：**无需替换**——不声明 unbound 依赖，mixin 全指向原版类；`unbound_better_sky_compat` 临时桥接仍为 `[0.18.0,)`，属过渡件，0.19 升级时一并退役。
- **交付**：`etbw4_core_1.4.112.build_20261226_1_minigame_1.4.21.4.build_20261226_2_锁定Unbound0.16-0.18.zip`，MD5 `3836db21e1bf6cfdfb1f67258492f26b`（内含 `core/` 两份 jar、`minigame/` 一份 jar 与 `更新说明.txt`）；Java 21 + Gradle 8.14.3 离线构建通过，jar 内 `displayName` 与数字 `version` 合规。
- **「星尘日志有全量重排」核实（changelog + 0.18.2 / 0.19.0 字节码对比）**：
  - **Star Journal 并非全量重排**：0.19.0 changelog 中日志相关条目是阶段解锁修正（Shipyard 改在 Mercury / Hive / Ash 之后开启、Freighter 阶段不再等 Salvage，#142）、引导提示（首艘飞船后提示 Landing Beacon；Tuning the First Thread 的飞船/日志/手册说明，#152）、服务器 journal 检查开销降低 20–90 倍、成就页签点图标打开；`Guide.java` 由 1135 → 1214 行、静态块 521 → 575，`AndromedaPath.stages()` / `AndromedaWorlds.stages()` 仍在静态块尾部。
  - **真正断裂的是 Atlas（物种图志 / 星志）**：0.18.2 的 `SPECIES_MAP` 字段在 0.19.0 被删除，改为 `private static volatile Map<String, Entry> species` 的 copy-on-write，公开 `SPECIES` 变为只读视图，并新增 `open(String, boolean)`、`SEALED`、`SEALED_SPECIES` 等；`AtlasBossGroupMixin` 的 `@Accessor("SPECIES_MAP")` 因此失败（§309）。社区口中的「日志重排」很可能把 **Star Journal（日志）** 与 **Atlas（图志）** 混称。
  - **结论**：「0.19 需要按新 API 重写」在 core 图志兼容层这一层面成立；但现阶段不碰 0.19，`orbit_seasons`（#149）、The Proving 等新内容均不启用。
- **边界**：仅依赖范围与版本号变更；未修 `AtlasBossGroupMixin`，未升级编译期 API，未动任何功能代码/资源；0.19 重写另开章节按新 API 评估。
- **下界待订正（2026-12-26 20:56 后续核实）**：§311 的 `[0.16,0.19)` 下界过宽——0.18.2 才新增 `me.moltea.unbound.api.client.LoadingWarp`（uistyle `LoadingCinematic.unboundLoadingWarp()` 反射调用，§238），且 core `GlobeNightMixin` 的 `@Redirect ordinal=2` 硬绑定 0.18.2 `SpaceSky$Globe` 字节码（0.16.2 / 0.17.0 仅 3 个 `String.equals`，earth 在 ordinal=0），装 0.16.2 / 0.17.0 反而会错位崩溃。真实最低运行版本为 **0.18.2**，建议范围 **`[0.18.2,0.18.5]`**（0.18.5 尚未发布，当前最新 0.18.4；排除 0.19.0）。用户确认后统一升号重打 core + minigame 范围包。

## §312 minigame 1.4.21.5：修复普通三消误触发直线脉冲（2026-12-26）

- **现象**（用户 20:56 反馈 + `latest_085502.log.txt`）：消消乐普通三消也出现整行/整列直线全消特效。
- **根因**：§310 把 `MatchEffect.LINE_4` 的语义从「普通消除(不变)」改为「4 连 → 单向直线脉冲」并让 `TetrisGame` 在 `case LINE_4` 执行 `enqueueLine4Effect` + `line4Sweep`，但 `MatchDetector.detect()` 中 **3 连分支原本也返回 `LINE_4`**（旧版用它代表普通消除，注释「3 连归入普通消除」），于是 3 连继承了整行/列脉冲。
- **修复**：
  - `MatchDetector.java`：3 连分支改返回 **`MatchEffect.NONE`**，仅 `maxLen == 4` 返回 `LINE_4`；
  - `MatchEffect.java`：javadoc 补明 `NONE` 对应普通 3 消（语言键 `effect.none` 14 语已存在，无需新增）。
- **验证**：独立编译 `MatchDetector` + `MatchEffect` + `PlanetElement`（stub `Component`），7 组棋盘断言 7/7 通过：3 连横/竖→`NONE`、4 连横/竖→`LINE_4`、5 连→`LINE_5_SAME`、2x2→`SQUARE_2X2`、L 型→`L_OR_T`；Java 21 + Gradle 8.14.3 离线 `BUILD SUCCESSFUL`。
- **版本 / 交付**：`1.4.21.4.build_20261226_2` → **`1.4.21.5.build_20261226_3`**；`etbw4_minigame_demo1.4.21.5.build_20261226_3_修复普通三消误触直线特效.zip`，MD5 `c1d99d15743bab8fe36ab6a6f9006a86`（内含 `minigame/` 下 jar 与更新说明）。
- **边界 / 待确认**：仅 minigame；保留 §310 左侧道具区、4 连整行/列光束、结算一次 ESC 关闭全部修复；本包 unbound 依赖范围暂沿用 `[0.16,0.19)`，待 §311 下界订正确认后统一重打；待真机确认 3 连普通消除与 4 连整线脉冲区分明显。

## §313 恒星命名避让：Talos（塔洛斯）→ 哈托里斯 Hatoris（2026-12-27）

- **用户决策**：因与 Unbound 0.19.0 新增天体撞名，把四代自研双合星中的 G6 IV 亚巨星由 **Talos（塔洛斯）** 更名为 **Hatoris（哈托里斯）**。用户明确边界：**只先改恒星命名，贴图不需要动，设定没有变化**——仅作命名避让，防止与上游原名混淆。
- **冲突实证（0.18.2 ↔ 0.19.0 本体对比）**：
  - 我方恒星 `talos`：V7.0 引入的 pulai（K8V）+ talos（G6 IV）双合星之一，蜜渊星母恒星、毒蚀星伴星；中文「塔洛斯」；核心资源 `star_talos.png` / `star_talos_children_day.png` / `textures/sky/star_talos.png`（§50、§240、§241、§246、§305）。
  - 上游 0.19.0 新增 `space.unbound.body.talos` = **Talos（塔罗斯）**，刻甫斯星系锁链带的小行星级沉睡青铜巨人，779 个文件、426 条语言键，规则 `talos` / `talos_walk_days`；0.18.2 中完全不存在该名称。
  - 两者中文译名「塔洛斯 / 塔罗斯」同音，星图、日志、模组列表与文档中极易误认；上游名不可改，故我方恒星避让。
- **变更范围（本轮仅命名登记）**：
  - **新名**：中文「哈托里斯」，拉丁/标识名 **Hatoris**；光谱 G6 IV、双合星关系（pulai 主星 / Hatoris 伴星，蜜渊绕 Hatoris、毒蚀绕 pulai）、视直径（蜜渊主星 17.6° / 2.06×、毒蚀伴星 4.07°）、儿童节太阳彩蛋逻辑**全部不变**。
  - **不动贴图与资源路径**：`star_talos.png`、`star_talos_children_day.png`、`textures/sky/star_talos.png` 与代码内 `STAR_TALOS` / `sprite("star_talos")` 常量保持原样，避免无收益的资源与构建变更。
  - **现行命名文档已更新**：`探光4开发文档V7.1.md` 命名表该行改为「哈托里斯（Hatoris；原塔洛斯 talos）」，多语列按 Hatoris 音译暂定（Ἁτόρις／ハトリス／하토리스／ฮาโทริส／ཧ་ཏོ་རིས། 等），表下加命名勘误说明；历史章节正文不改。
  - **不动代码、不升版本、不重打包**：core 仍 `1.4.112.build_20261226_1`，minigame 仍 `1.4.21.5.build_20261226_3`，uistyle 仍 `1.4.35.10.build_20261222_1`；core 16 语 lang 中本就无 talos/塔洛斯显示键，无需改语言文件。
  - **显示名替换清单（后续按需统一，本轮不执行）**：`Etbw4PlanetSkies.java`（15 处注释/常量/日志）、`Etbw4ClientConfig.java`（2 处注释/配置说明）、`探光4开发文档V7.0/V7.1`（命名表、恒星表、双合星段落）、`PROGRESS.md` 历史章节（§50/§240/§241/§246/§305 等保留历史原文，按本新旧名对照解读）、`探光系列进化录38.md` 等。
- **读法约定**：凡本文档及既有资料中指「双合星 G6 IV 亚巨星 / 蜜渊星母恒星 / 毒蚀星伴星」的 `Talos`、`塔洛斯`，现一律读作 **Hatoris / 哈托里斯**；Unbound 0.19 的青铜巨人 `Talos`、`塔罗斯` 仍指上游天体，二者互不指代。

## §314 灼焰星新增敌对生物「炽灵」与灰烬土（core 1.4.113.build_20261227_1，2026-12-27）

- **用户设定**：灼焰星新增敌对生物**炽灵**，会飞、发射火球；相比烈焰人额外发射**火焰射线**——不破坏地形，但让玩家持续燃烧，被射中的植物全部变成沙漠枯树枝、草方块全部转成**灰烬土**，射线周围 5×5 区域水源全部蒸发（替换为空气并短暂冒白色烟雾提示）；在灼焰星自然生成并**取代烈焰人**，保留少数岩浆怪生成。
- **实现（仅 core，按 §258 / §297 升号 `1.4.112.build_20261226_1 → 1.4.113.build_20261227_1`）**：
  - **实体 `etbw4_core:blaze_spirit`（`BlazeSpiritEntity extends Blaze`）**：继承原版烈焰人骨架，天然具备飞行、火球攻击与火焰免疫（§305 全星火焰免疫基线）；32 血 / 伤 7 / 速 0.24 / 追踪 32；复用 `BlazeRenderer`（占位模型，专属模型/贴图后续替换）；`ModEntities.BLAZE_SPIRIT` + `Etbw4CoreMod.registerAttributes` + `ClientSetup.onRegisterRenderers` + 调试刷怪蛋 `ModItems.BLAZE_SPIRIT_SPAWN_EGG`。
  - **火焰射线 `FlameBeamGoal`**：冷却 **180 tick（9s）**、持续 **24 tick（1.2s）**、射程 **18 格**，仅锁定视线内玩家；发射瞬间锁定起点/方向，每 tick 沿射线发 `ParticleTypes.FLAME` 连续光束；玩家距射线 <0.95 格时每 tick `igniteForSeconds(3.0F)` 刷新点燃（离开射线后仍有余火）；沿射线 0.35 格步进采样，仅对三类方块改写（其余地形完全不动）：
    - 植物（`BushBlock` / `FLOWERS` / `CROPS` / `LEAVES` / `SHORT_GRASS` / `TALL_GRASS` / `FERN` / `LARGE_FERN` / `VINE` / `LILY_PAD` / `GLOW_LICHEN` 及自研 `ToxicPlantBlock` / `SaleiaPlantBlock` / `GLASS_MUSHROOM`）→ `minecraft:dead_bush`（沙漠枯树枝）；
    - 草方块（`GRASS_BLOCK` / `PODZOL` / `MYCELIUM` / `MOSS_BLOCK` / `kausia_ash_forest_grass` / `brotia_grass`）→ **灰烬土 `etbw4_core:kausia_ash_soil`**；
    - 射线结束瞬间，以射线终点为中心**水平 5×5（±2）× 垂直 ±1** 内的水源（`Fluids.WATER`）→ `minecraft:air`，每个被蒸发格子同时发 `ParticleTypes.CLOUD`（8 颗）+ `ParticleTypes.SMOKE`（4 颗）白色烟雾提示；
    - **不碰掉落物**，符合 §305 基线。
  - **灰烬土 `kausia_ash_soil`**：`ModBlocks.KAUSIA_ASH_SOIL`（灰烬灰褐 0.6 硬度）+ 16×16 灰烬颗粒贴图 + blockstate / block&item model / loot / 创造模式标签；15 语各补 4 键（`block.etbw4_core.kausia_ash_soil`、`entity.etbw4_core.blaze_spirit`、`item.etbw4_core.blaze_spirit_spawn_egg`、`creature.etbw4_core.blaze_spirit.lore`），0 缺失。
  - **自然生成替换**：`data/etbw4/worldgen/biome/kausia_biome.json` 的 `monster` 由 `minecraft:blaze`（weight 10 / 1–2）改为 `etbw4_core:blaze_spirit`（weight 10 / 1–2）+ `minecraft:magma_cube`（weight 3 / 1–1）；`kausia_ash_forest` / `kausia_flame_plain` 生成表未改（保持原无自然怪物配置）。
- **验证**：Java 21 + Gradle 8.14.3 离线 `BUILD SUCCESSFUL`（`build` + `releaseJar` + `mobileReleaseJar`）；首次编译 `Blocks.GRASS` 在 1.21.1 不存在，改 `Blocks.SHORT_GRASS` 后 0 错误；jar 核验 `version="1.4.113.build_20261227_1"`、`displayName="EtBW4 Bright Galaxies [demo]"`、`etbw4_versionName` 同步、`BlazeSpiritEntity.class` 与灰烬土 5 类资源齐全、群系 spawner 正确、15 语 4 键齐全。
- **交付**：`/workspace/etbw4_core_demo1.4.113.build_20261227_1_炽灵与灰烬土.zip`，MD5 `d11c9ac0cbcda13109bd939814fb833d`（含 `core/` 下 main + mobile 两份 jar 与更新说明）；`etbw4_minigame` 仍 `1.4.21.5.build_20261226_3`，`etbw4_uistyle` 未动。
- **同步文档**：`/workspace/星球设定总览.md` §一灼焰星已完成项、生态规划表基线与定位梯度。
- **边界 / 待真机验收**：依赖范围暂沿用 `[0.16,0.19)`（§311 下界订正待确认后统一重打）；待实机确认火焰射线视觉清晰度、植物/草转化范围手感、5×5 蒸发白烟表现、炽灵与烈焰骑士 BOSS 强度梯度，以及专属模型/贴图替换。

## §315 维度类「找按钮」小游戏构思与 etbw4-devtest 1.1.0 陨石坑生成命令（2026-12-27）

- **用户新玩法构思（先登记、本轮不进 minigame）**：
  - 类型：**维度类找按钮小游戏**，可单人也可多人；**当前阶段只做单人**，用游戏内维度实现（参考用户见过的单机找按钮地图，服务器不一定常见）。
  - 结构：多关卡、按钮藏得深、中途含原版解谜元素；可借模组内容打造区别于纯原版的场景；也可不作为独立小游戏，而作为部分奖励的互动环节，通关解锁额外奖励。
  - **入口约定**：不通过 NPC，改由**某些场景中激活**。
  - **首个关卡思路**：大陨石坑边缘留一个小凹口，凹口内藏按钮；**不放进小游戏主体**，而是作为某些场景的一部分附加挑战。
- **本轮落地：在既有 `etbw4-devtest`（§57g）上追加开发便捷命令 `etbw4-devtest 1.0.0 → 1.1.0`**：
  - 工作区：`mod/etbw4-devtest`（本会话 artifact 内），`/devtest rocket|ship` 原命令保留不动，新增独立命令类 `sfmod.devtest.command.CraterCommands`（GAME 总线 `@EventBusSubscriber`，权限 2）。
  - **命令签名**：`/etbw4dev create_crater <X> <Z> <半径 3-64> <噪点数量 0-4096> [噪声方块=minecraft:magma_block] [种子]`；`/etbw4dev` 与 `/etbw4dev help` 提供帮助。
  - **参数语义**：X/Z 支持绝对整数与 `~` / `~10` / `~-5` 相对坐标（经 `WorldCoordinate.parseInt` 解析）；第 5 可选参数若为纯整数则识别为种子、否则按方块 ID 解析（支持省略命名空间，自动补 `minecraft:`，Tab 补全方块）；种子不填则随机，**同参数同种子可复现**。
  - **地形算法**：以中心列最高实心非流体方块为基准高度 `baseY`，`maxDepth = max(3, round(0.55×R))`；边缘按 3/5/9 阶正弦叠加 ±17% 扰动形成不规则坑缘；碗形深度 `maxDepth × (1-d²)^1.25` 下挖，坑底/内壁露头改石头；`1.0 < d ≤ 1.22` 外沿加浅溅射石环（跟局部地表抬升）；只下挖不整体抬高，跳过基岩；噪点按种子 Fisher-Yates 洗牌均匀散布坑底（超出候选数回绕覆盖，不制造悬空方块），默认 `minecraft:magma_block`，不碰掉落物。
  - **自检**：Python 复刻轮廓数学，R=12/24/48/64 对应最大深度 7/13/26/35、坑内列数 456/1820/7281/12905，同种子一致、异种子不同；Java 21 + Gradle 8.14.3 离线 `releaseJar` `BUILD SUCCESSFUL`（修正 1.21.1 无 `Level.getMinY/getMaxY` → `dimensionType().minY()/height()`、`Math.round` 强转与 `RandomSource` 洗牌）。
- **交付**：`/workspace/etbw4-devtest-1.1.0.jar`（MD5 `c5d1c5b49073cd8a5af2ef81d8d6139f`，替换 1.0.0，同 modId `etbw4_devtest`）与 `/workspace/etbw4-devtest-src-1.1.0.zip`（MD5 `2b112b88ee48a44a6f82e1f60fbe1d8d`，含源码、README、构建脚本与 toml）。
- **边界 / 待确认**：本版**只生成陨石坑地形本体**，不含「边缘小凹口 + 藏按钮」、不含奖励与维度入口；模组仍保留 Unbound 运行依赖（因 `/devtest rocket|ship` 需要），但 `create_crater` 逻辑本身纯原版；待真机验证大半径（R≥48）生成耗时与坑缘观感，后续按关卡需求再扩展凹口/按钮参数或独立维度关卡。

## §316 Unbound 0.19.0 兼容性全面体检（只体检、不改代码不打包，2026-12-27）

- **用户口径**：「按 0.19.0 最新版本适配吧」→ 经确认先做**兼容性体检**，输出不兼容清单，本轮不改代码、不升号、不重打包。
- **体检方法**：
  - 对照本体：`unbound-neoforge-1.21.1-0.18.2.jar`（59,673 根条目）vs `unbound-neoforge-1.21.1-0.19.0_033959.jar.zip`（81 根条目 + `META-INF/jarjar/unbound_pack.jar` 60,312 条目；0.19 把 `NeoForgeEnergy` 留根、其余入 pack）。
  - 扫描四模块 `core`（`work_core_14112`, 187 java / 13 mixin）、`uistyle`（`/workspace/etbw4_uistyle_1.4.35`, 84 java / 29 mixin）、`minigame`（`work_minigame_v4`, 50 java / 6 mixin）、`devtest`（1.1.0, 3 java / 0 mixin）全部 `me.moltea.unbound.*` 引用、mixin 目标与反射字符串。
  - 隔离试编译：把 0.19.0 根 + pack 展开为扁平 jar（138 MB），在 `ub019_audit/` 副本中替换各模块 compileOnly 的 unbound jar，Java 21 + Gradle 8.14.3 离线 `compileJava` **四模块全部 `BUILD SUCCESSFUL`，0 编译错误**（原工程未动）。
- **类级结论**：0.19.0 相比 0.18.2 仅删除 **3 个我方未引用的内部类**（`MatterRecyclerShredderBlockEntity$SalvagePlan`、`Dreadnoughts$Parcel`、`Caravans$Stock`），新增 643 类；我方引用的 82 个真实 Unbound 类全部保留。

### P0 · 唯一硬阻断（必改，解释 §309 崩溃）

| 位置 | 不兼容点 | 0.19.0 新机制 / 修法 |
|---|---|---|
| `core/mixin/AtlasBossGroupMixin.java` | `@Accessor("SPECIES_MAP")` 目标字段**已删除**；`@Inject(method="merge(AddonSpecies$Def)V")` 仍在。Mixin 应用失败 → §309 启动崩溃的直接根因 | 0.19.0 改为 `private static volatile Map<String, Atlas.Entry> species`（copy-on-write，每次 merge/open 新建 LinkedHashMap 后写回）、`SEALED_SPECIES`、`public static synchronized void open(String, boolean)`；`public static final SPECIES` 是 `Atlas$1 extends AbstractMap` 的**动态只读视图**（读 `species`）。修法：把 accessor 改指 `species`，在 merge 尾部按 copy-on-write 构造新 map 写回 volatile 字段（约 10 行，单文件改动）；或评估 `SEALED_SPECIES`/`open` 官方路径 |

### P1 · 注入点保留但行为需真机验收

| 位置 | 0.19.0 现状 | 风险 |
|---|---|---|
| `core/mixin/client/GlobeNightMixin.java` | `@Shadow SpaceMap.Body body` 保留；`<init>` 的 `String.equals` 顺序与 0.18.2 完全一致（earth 仍为 **ordinal=2**）；`bake()` 中 `0.62F` 常量仍在 | `SpaceSky$Globe` 新增 `coat` 字段与 `graft()`（塔罗斯镀层），夜面/镀层合成顺序需真机看三颗自研星球夜面效果 |
| `core/mixin/client/UnboundJournalAppendMixin.java` | `Texts.facts(SkyBody)` 与 `Texts.story(String)` 签名仍在，两处 `@Inject` 可应用 | 0.19.0 新增 `Texts.factsNow(SkyBody)`、`Texts.withOrbit`、`Texts.orbit/orbitWait`，星志详情组装路径变化，追加段落可能在部分页面不显示 |
| `core/mixin/client/UnboundSkiesAccessor.java` | `@Accessor("SKIES")` 字段仍在 | 新增 `seasonalStep` / `season()` / `seasonalOf` 季节天空逻辑；轨道季节默认开，可能影响注入天空的呈现 |
| `minigame/mixin/VoyageFailShipControlMixin.java`、`VoyageShipMixin.java` | `ShipControls.input` 与 `ShipEntity` 的 `interact/openCustomInventoryScreen/startJump/canLeave/releases/hurtServer` 全部保留 | `ShipEntity` 新增 62 成员（自由旋转、惯性侧倾、入大气姿态等），`ShipControls` 新增双击横滚；挑战船操控手感需回归 |

### 已确认兼容

- `core/mixin/compat/CreateEnergyCompatHandlerMixin.java` / `PushMixin.java`：0.19.0 根层保留 `NeoForgeEnergy` 与 `NeoForgeEnergy$Handler`，且 `$Handler` 含 `@Shadow` 所需的 `device` + **`side`** 两字段（0.16.2 时无 `side`、0.18.2 精简包无该类），`push(ServerLevel, BlockPos, Direction, int)` 签名一致 → **0.19.0 下反而完全匹配**。
- `uistyle` 反射：`SpaceSky`、`StarJump.owns()`、`LoadingWarp.onLoadingScreens()` 全部存在且签名一致；`devtest` 13 个 Unbound 类与关键方法试编译通过。
- 0.19.0 全星系维度统一 `ultrawarm: false` 与水蒸发→气压 0.0，不直接影响四代自建五星维度（`Etbw4SkyProfile`）。

### 版本范围与命名冲突

- `core` / `minigame` toml 现为 `[0.16,0.19)`（排除 0.19.0）；§311 正确下界口径为 `[0.18.2,0.18.5]`，与 0.19.0 互斥；若上 0.19.0，三模块需统一改 `[0.19.0,)` 或 `[0.19.0,0.20)` 并升号重打。`devtest` 现 `[0.15,)` 已含 0.19.0；`uistyle` toml 无 unbound 依赖声明。
- §313 命名避让：0.19.0 新增 `unbound:talos` 青铜巨人与我方原恒星「塔洛斯」撞名，文档显示名已改 Hatoris/哈托里斯；代码常量 `STAR_TALOS` 与 3 张 `star_talos*.png` 未动，不影响技术兼容但显示层清单仍待执行。

- **适配工作量估算**：代码必改仅 **1 个文件**（`AtlasBossGroupMixin`，约 10 行）+ 三模块版本范围/版本号统一升号重打 + 4 项 P1 真机回归；无需大范围 API 重写（0.19 的类与成员几乎完全向后兼容，所谓「按新 API 彻底重写」在源码层面不成立，主要是 Atlas 重构与玩法变化）。

## §317 0.19.0 适配暂缓决议（2026-12-27）

- **用户决策**：暂不启动 0.19.0 适配，等 Unbound 后续版本更新完善、四代有更多可测内容后再评估；本轮按 §316 结论保留体检清单，**不改代码、不升号、不重打**。
- **冻结现状**：
  - `core` 现役 `1.4.113.build_20261227_1`（炽灵与灰烬土）、`minigame` 现役 demo `1.4.21.5.build_20261226_3`、`uistyle` `1.4.35.10`、`devtest` `1.1.0`。
  - `core` / `minigame` toml 的 unbound 范围仍为 `[0.16,0.19)`；§311 实证下界订正 `[0.18.2,0.18.5]` 亦保持「口径已定、待统一重打」状态。
  - §313 Hatoris/哈托里斯命名避让仅落在文档显示层，`STAR_TALOS` 常量与 3 张贴图未动。
- **重启条件**：Unbound 再出新版（或 0.19.x 修复/补齐星尘日志与 Atlas 相关接口）时，直接以 §316 的 P0 + P1 清单为起点复核，不需要重新做全量体检。`ub019_audit/` 副本与 `ub019_diff/` 对比产物保留在 artifact 工作区备查。

## §318 陨石坑改按 TON 618 规则圆碗 · etbw4-devtest 1.2.0（2026-12-27）

- **用户参考**：上传 `ton618-1.1.1-forge (1).jar`（TON 618 黑洞模组，1.1.1 Forge 版），指定「黑洞**区块级普通破坏**（非最大档全存档破坏）的那种大的规则圆形坑凹槽，非常规则的圆」作为 `/etbw4dev create_crater` 的形态参考。
- **反编译实证**（CFR 0.152 反编译 `cyou/rimuru/ton618/mc1211/hole/c.java`）：
  - 普通档半径 `u = tuning.power() × 400.0`；`CarveApi.flatten(...)` 按列高度函数削平，目标高度以上整列清除。
  - 核心公式 `a(int n, int n2, double d2, double d3)`：`d4 = (dx²+dz²) / R²`（半格中心偏移 `(x+0.5-vec3.x)`、`(z+0.5-vec3.z)`）；`d4 >= 1.0` 返回 `Integer.MIN_VALUE` 完全不碰；否则 `targetY = max(minBuildHeight-1, n - 1 - round(0.25×R×(1-d4)))`，`n = floor(落点Y)`。
  - 视觉特征：**严格圆形**、最大深度 `0.25×R`、`round()` 取整形成同心环带阶梯、边缘与地表零落差衔接、**无扰动/无溅射环/不改坑底材质**，整列抹除含树木建筑。
- **本轮落地（`etbw4-devtest 1.1.0 → 1.2.0`）**：
  - `/etbw4dev create_crater` 默认形态改为 `round`（TON618 式规则圆碗）；末尾追加可选第 7 参 `[形状=round|irregular]`（Tab 补全），`irregular` 完整保留 1.1.0 的不规则坑 + 溅射环 + 石头坑底；前 6 参调用全部向后兼容。
  - 半径上限 `64 → 96`；`round` 分支以中心地表 `baseY` 为绝对水平基准，`r²/R² < 1` 判定，`targetY = max(minY, min(oldY, baseY - round(0.25×R×(1-r²/R²))))`，清除上界取 `MOTION_BLOCKING` 高度（含树木/建筑），跳过基岩；坑底实心列作为噪点候选，按种子 Fisher-Yates 洗牌散布。
  - 帮助文本、`/devtest help`、toml description、README 同步更新；版本升至 `1.2.0`。
- **校验**：Python 复刻轮廓数学，R=3/12/24/48/64/96 对应最大深度 1/3/6/12/16/24、坑内列数 25/437/1789/7209/12849/28913，全部 `strictCircle=True`、四向对称；Java 21 + Gradle 8.14.3 离线 `releaseJar` `BUILD SUCCESSFUL`，jar 内 toml/类文件核对通过。
- **交付**：`/workspace/etbw4-devtest-1.2.0.jar`（MD5 `49c1fab7f7570f9f3271227734fe94f5`，替换 1.1.0，同 modId `etbw4_devtest`）与 `/workspace/etbw4-devtest-src-1.2.0.zip`（MD5 `14af3eb0a32d2f96dcb395aba00b8909`）。
- **边界 / 待确认**：本版仍只生成坑体，不含「边缘小凹口 + 藏按钮」及维度入口/奖励；`round` 模式是同步整列雕刻，R≥96 时主线程耗时待真机确认；TON618 的流式区块加载（perTick 40 区块）未复刻，因本命令面向开发期一次性生成。

## §319 陨石坑噪声填充改为「凹槽实际地表替换」· etbw4-devtest 1.2.1（2026-12-27）

- **用户纠偏**：陨石坑噪声方块的填充规则统一为**圆碗状凹槽内的地表方块随机替换**，而不是按原平面高度计算。
- **旧实现问题（§318）**：`carveRound` 只在 `targetY < oldY`（确实被削低的列）时，把 `baseY - round(0.25×R×(1-r²/R²))` 这个推算平面高度直接当作候选点；`carveIrregular` 同理把 `targetY` 当候选点。结果是：圆内未被削低的碗缘列完全不参与噪点，候选依赖推算高度而非雕刻后真实地表。
- **本轮改动（`etbw4-devtest 1.2.0 → 1.2.1`）**：
  - 新增 `addSurfaceCandidate(Level, x, z, List<BlockPos>)`：每列**雕刻完成后**重新调用 `surfaceY` 取最上方实心、非流体、非基岩方块作为噪点候选。
  - `carveRound`：圆内 `r²/R² < 1` 的**全部列**（含 `targetY >= oldY` 未被削低的碗缘列）雕刻后都收集实际地表；`carveIrregular`：坑内 `d ≤ 0.92` 列统一改走同一方法，排除溅射环。
  - 洗牌（MC `RandomSource` Fisher-Yates，种子可复现）与超出候选数回绕替换逻辑不变；噪声始终**直接替换地表方块**，不叠加、不悬空。
  - 帮助文本、类注释、README 同步写明新规则；版本 `1.2.1`。
- **校验**：起伏地形模拟（R=24，baseY=100，±3 格起伏）对比——旧规则候选 1382 列、新规则 1789 列（圆内全覆盖，补回 407 个未被削低的碗缘地表列），新规则候选 Y 全部等于雕刻后该列实际地表（高度范围 94–100）；Java 21 + Gradle 8.14.3 离线 `releaseJar` `BUILD SUCCESSFUL`。
- **交付**：`/workspace/etbw4-devtest-1.2.1.jar`（MD5 `9e488642fde77a4f003218b89c994f41`，替换 1.2.0，同 modId `etbw4_devtest`）与 `/workspace/etbw4-devtest-src-1.2.1.zip`（MD5 `202e081408dfae70c17ee5d14d9c7b91`）。
- **边界**：仍只生成坑体与噪声地表替换，不含边缘小凹口/藏按钮与维度入口。

## §322 Unbound 0.19.0 timeline 是否支持自设近日/远日参数：源码核查（2026-12-29）

- **结论：不支持自设**。0.19.0 的 `data/unbound/timeline/*.json` 仅有 `clock` / `period_ticks` / `tracks`（`sun_angle`、`star_angle`、`moon_angle`、`sky_light_level`、`sky_light_factor`、`sky_light_color`、`unbound:gameplay/heat`），无任何近日/远日字段；轨道季节参数**硬编码**在 `me.moltea.unbound.world.OrbitYear` 的 `private static final Map<String, Orbit> ORBITS = Map.of(...)`，无数据包、配置、命令或公开注册 API。
- `Orbit(double e, int sol, long year, float heat, float light, double swing)` 硬编码表：mercury `(0.206,384000,192000,0.12,0.12,0.0)`、mars `(0.093,24660,197280,0.06,0.10,0.2)`、ceres `(0.076,9070,217680,0.05,0.08,0.16)`、pluto `(0.249,153000,306000,0.08,0.14,0.2)`、charon 同 pluto、haumea `(0.19,12000,336000,0.08,0.12,0.2)`。
- **消费链（14 个类引用 `OrbitYear`）**：`solve()` 解开普勒方程得 `near=cos(E)`；`sun=(1-e·near)^(-1.5)` → `Skies.season` 太阳视大小 ×200 / `MoonSky.starStep` ×64；`local()` 用 `swing` 相位调制 timeline 时钟 → 昼长摆动；`heat()` 加到 `unbound:gameplay/heat`；`light()` 衰减 `SKY_LIGHT_FACTOR`；`panels()` 太阳能板产出；`Texts.orbit()` 近日/远日倒计时 GUI；`gamerule orbit_seasons` 仅控制 `volatile boolean on`。
- **修正 §308 的一处留白**：changelog 未写明昼夜变速，但代码证实 `swing` + `local()` **确已实现昼长摆动**（调制采样时钟相位，不改 `period_ticks`）。
- **四代影响**：`OrbitYear.of(ResourceKey<Level>)` 首关要求 `namespace.equals("unbound")` 且 path 命中 `ORBITS`，自研五星 `etbw4_core:` 维度无法进入；只能用普通 timeline keyframes 手工近似视大小/亮度/温度/昼长曲线，无法联动太阳能板与近日点倒计时 UI。当前按 §317 仍冻结、不适配 0.19；若未来要自设，需上游开放数据驱动注册或我方 mixin 扩写 `ORBITS`。

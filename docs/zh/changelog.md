[English](../en/changelog.md) | 中文

# 碧空物语 — 变更日志

# v2.1.5 - 2026-11-29

## 更新内容

_面向玩家：_

- 新增：**腐颠茄**，一种新的杂项花——白雏菊的反转版本。它会根据腐化配方缓慢腐化周围的方块。
- 新增：**草籽雪团**、**雪拌草芽** 和 **雪裹嫩枝**——3 种新的雪类食物。
- 新增：**植物魔法辞典**现在有了模组介绍页面，且腐朽百子莲的页面已更新。
- 新增：木制方块变体现在也能触发**植物魔法进度**了。(#22)
- 新增：玩家在 Void 和 Floating Island 世界开局时，将获得一本植物魔法辞典。
- 新增：添加了 `/getlexicon [<targets>]` 命令，如果玩家还没有植物魔法辞典，则给予其一。
- 调整：腐朽百子莲的**配方**现在需要红石根，且所需的神秘花瓣更少。
- 调整：**降低**了饮雪莲的魔力产出速度。
- 调整：饮雪莲的燃料现在是数据驱动的。雪类食物通过物品标签被分为四个等级，每个等级的工作时间均可配置。
- 修复：装有熔岩的木制方块变体不发光的问题。(#18)
- 修复：**木炼药锅**可以使用镐加速挖掘的问题。(#21)

⚠️ **注意：** 饮雪莲的配置项在此版本中已重命名，因此现有配置文件中的相应条目将被重置为默认值。

_面向开发者：_

- 调整：重命名了配置键 `drinkingSnowLotusSnowballWorkTicks` / `...SnowLayerWorkTicks` / `...SnowBlockWorkTicks` → `drinkingSnowLotusTinyTicks` / `...SmallTicks` / `...MediumTicks` / `...LargeTicks` 。
- 调整：将单一的 `verdant_sky:drinking_snow_lotus_fuel` 物品标签替换为 `verdant_sky:snow_food/*` 等级标签（包含一个组合的 `snow_food` 标签）。
- 调整：将所需的 Architectury API 版本降至 9.1.10+。
- 新增：更新日志文件 ( `docs/en/changelog.md`, `docs/zh/changelog.md` )。
- 新增：简体中文文档 ( `docs/zh/README.md` )。

**详情**：[v2.1.4...v2.1.5](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.1.4...v2.1.5)

# v2.1.4 - 2026-11-05

## 更新内容

_面向玩家：_

- 新增：产能花**饮雪莲**及其浮空变体**浮空饮雪莲**。它们会消耗雪、雪块和雪球来产出魔力。
- 新增：腐朽百子莲盆栽 和 饮雪莲盆栽。
- 新增：内置资源包，使模组中的雪砖材质匹配高版本原版的对应方块。
- 调整：模组雪砖现在使用锹而非镐作为合适挖掘工具，以匹配高版本原版的设定。
- 调整：模组雪砖不再能通过切石机由雪块合成，以匹配高版本原版的配方。
- 调整：初始岛现在在生成失败时会提供一个保底的石头平台，防止玩家在开局时直接掉入虚空。
- 移除：特定环境下在初始岛生成的地物。它们是非必要的，且从一开始就未能正常运作。
- 修复：森林初始岛 ID 拼写错误导致在 无中生有空岛 世界预设中生成失败的问题。
- 修复：部分配置项允许设置的最小值与其实际设定的语义不匹配的问题：
  - `decayAgapanthusRadius` 现在要求最小值为 1（以前可以设置为 0）。
  - 将 `decayAgapanthusMaxConversionsPerTick` 设置为 0 现在表示不会进行任何转换（以前至少会转换 1 个）。
  - 将 `decayAgapanthusManaCost` 设置为 0 或负数现在表示不消耗魔力（以前至少会消耗 1 点魔力）。
  - 将 `decayAgapanthusWitherDuration` 设置为 0 现在表示不施加凋零效果（以前至少会施加 1 tick）。
- 修复：腐朽百子莲在魔力不足以支付全部转换时仍会强制转换多个方块，导致魔力透支的问题。
- 修复：浮空花物品在 Fabric 平台上渲染失败的问题。

_面向开发者：_

- 新增：`PlatformBlocks` 类，用于通过跨平台工厂方法注册 `SpecialFlower`。
- 新增：`utils/flower_gen.py`，用于批量生成 `SpecialFlower` 的资源与数据。

**详情**：[v2.1.3...v2.1.4](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.1.3...v2.1.4)

# v2.1.3 - 2026-10-19

## 更新内容

_面向玩家：_

- 新增：**雪砖**系列，包括基础方块、台阶、楼梯和墙变体。
- 修复：活木魔力池在 Fabric 上无法与部分魔力系统方块交互的问题。

_面向开发者：_

- 新增：`utils/decorative_block_gen.py`，用于批量生成装饰方块变体的资源与数据文件。
- 调整：降级了以下依赖项：
  - Architectury API: 9.2.14 → 9.1.10
  - Fabric Loader: 0.19.5 → 0.15.6
  - Forge: 47.4.22 → 47.1.3

**详情**：[v2.1.2...v2.1.3](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.1.2...v2.1.3)

# v2.1.2 - 2026-10-19

## 更新内容

⚠️ **破坏性更改**：旧的 `apothecary_wooden` 方块已被移除，其方块 ID 已删除。它已被新的木制花药台变体取代，但现有的 `apothecary_wooden` 方块不会自动迁移。当世界升级到 v2.1.2 时，已放置的 `apothecary_wooden` 方块将会丢失。

_面向玩家：_

- 新增：更多木制花药台变体。
- 移除：旧的通用 `apothecary_wooden` 方块，由新的木制变体取代。

_面向开发者：_

- 新增：`utils/apothecary_gen.py`，用于批量生成花药台变体的资源与数据文件。
- 移除：`utils/spawn_estimator.py`（用于估算玩家出生群系），已由 `utils/biome_distribution.py` 取代。

**详情**：[v2.1.1...v2.1.2](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.1.1...v2.1.2)

# v2.1.1 - 2026-10-14

## 更新内容

_面向玩家：_

- 新增：炼药锅修改配置项。允许碗从木炼药锅和原版炼药锅中舀水。
- 调整：腐朽百子莲的帕秋莉手册页面。
- 修复：木炼药锅无法通过滴水石锥填充流体的问题。
- 修复：装有流体的木炼药锅无法正确映射到物品的问题。

_面向开发者：_

- 重构木炼药锅：
  - CauldronBlock（原） → WaterCauldronBlock（现）
  - EmptyCauldronBlock（原） → CauldronBlock（现）
  - WoodenVariantRegistry（已移除）
  - VerdantCauldronFamily（调整成员）：isSpecial() → fireResistant()

**详情**：[v2.1.0...v2.1.1](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.1.0...v2.1.1)

# v2.1.0 - 2026-10-12

## 更新内容

- 新增：腐化 配方现在支持位置谓词，可在花朵所在位置检查条件。
- 新增：**JEI** 支持查看“腐化”配方。
- 新增：**EMI** 支持查看“腐化”配方。
- 新增：腐朽百子莲的 **帕秋莉手册** 页面。
- 新增：将白雏菊产物转化为白雏菊原料或其他方块的“腐化”配方。
- 新增：与下界乐事（Nether's Delight）的联动配方。
- 调整：腐朽百子莲的行为：
  - 腐朽百子莲现在只会在成功腐化方块时对周围生物施加凋零效果。这意味着它不再是凋灵玫瑰的廉价上位替代品。
  - 腐朽百子莲现在仅在配置的凋零持续时间为正数时施加凋零效果。
- 调整：减少了腐朽百子莲施加的凋零效果持续时长。
- 调整：降低了腐朽百子莲的最大魔力缓存。
- 调整：降低了每次腐化方块消耗的魔力。
- 移除：将泥土腐化为缠根泥土的配方。

**详情**：[v2.0.11...v2.1.0](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.11...v2.1.0)

# v2.0.11 - 2026-10-08

## 更新内容

_与 v2.0.10 相比：_

- 修复：藤蔓和高海草的掉落表错误。
- 修复：**浮空岛** 世界类型错误生成海洋的问题。

**详情**：[v2.0.10...v2.0.11](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.10...v2.0.11)

## 这个模组有什么？

v2.0.11 是 Verdant Sky 在 GitHub 上的首个发布版本。请注意，更早的版本已可用。以下是给尚未听说过它的玩家准备的概览。

_自 v1.0.0 以来的全部新增内容：_

- 新增：两种世界预设。
- 新增：木炼药锅。
- 新增：木制花药台。
- 新增：腐朽百子莲 和 浮空腐朽百子莲。
- 新增：一些修改项（默认禁用）。

**详情**：[v2.0.11](https://github.com/sunny-verdant-leaves/verdant-sky/tree/v2.0.11)

# v2.0.10 - 2026-09-30

## 更新内容

- 修复：注册方块实体时的初始化错误。
- 修复：缺失的浮空花模型。
- 修复：Fabric 上的“腐化”配方错误。

**详情**：[v2.0.9...v2.0.10](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.9...v2.0.10)

# v2.0.9 - 2026-09-28

## 更新内容

- 新增：植物掉落修改现在支持藤蔓。
- 新增：**下界初始岛**。
- 新增：在特定生物群系的初始岛上生成地物。
- 调整：重写了世界预设的生物群系。现在的世界生成分布更加均匀。

**详情**：[v2.0.8...v2.0.9](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.8...v2.0.9)

# v2.0.8 - 2026-09-25

## 更新内容

_面向玩家：_

- 新增：下界虚空噪声设置。现在无中生有空岛世界类型中，下界地形也会是虚空。
- 调整：生物群系设置。

_面向开发者：_

- 新增：`utils/biome_distribution.py`，用于估算整个世界的生物群系分布，而不仅限于出生点区域。

**详情**：[v2.0.7...v2.0.8](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.7...v2.0.8)

# v2.0.7 - 2026-09-24

## 更新内容

- 新增：植物掉落修改。通常需要精准采集或剪刀的植物，现在空手破坏也有概率掉落，不包括树叶。默认禁用。

**详情**：[v2.0.6...v2.0.7](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.6...v2.0.7)

# v2.0.6 - 2026-09-23

## 更新内容

_面向玩家：_

- 新增：世界预设 **浮空岛** 和 **无中生有空岛**。现在可以在游戏内正式看到结构“初始岛”生成了。
- 新增：初始岛的变体。

_面向开发者：_

- 新增：`utils/spawn_estimator.py`，用于估算玩家出生的生物群系。

**详情**：[v2.0.5...v2.0.6](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.5...v2.0.6)

# v2.0.5 - 2026-09-22

## 更新内容

- 新增：结构 **初始岛**。它会生成在噪声类型为无中生有空岛的主世界中。

**详情**：[v2.0.4...v2.0.5](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.4...v2.0.5)

# v2.0.4 - 2026-09-22

## 更新内容

- 修复：配置系统未正常工作，导致设置被忽略。配置现在能在启动时正确加载并应用。
- 修复：当旧配置文件缺少较新的选项时，它们会变成意外值而不是默认值。缺失的选项现在会使用预期的默认值。
- 调整：回退了腐朽百子莲的默认凋零效果持续时长。
- 调整：提高了腐朽百子莲每次转换方块的默认魔力消耗。

**详情**：[v2.0.3...v2.0.4](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.3...v2.0.4)

# v2.0.3 - 2026-09-22

## 更新内容

_与 v2.0.1 相比（v2.0.2 被跳过）：_

_面向玩家：_

- 调整：**腐朽百子莲**现在无论是否有魔力都会对附近生物施加凋零效果，且仅在实际转换方块时才消耗魔力。
- 调整：提高了腐朽百子莲的默认凋零效果持续时长。
- 调整：回退了腐朽百子莲的材质。

_面向开发者：_

- 调整：清理了冗余的代码和导入。
- 调整：浮空花不再冗余地实现 `EntityBlock`。

**详情**：[v2.0.1...v2.0.3](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.1...v2.0.3)

# v2.0.1 - 2026-09-21

## 更新内容

_面向玩家：_

- 调整：更新了腐朽百子莲的材质为高清（High Definition）。

_面向开发者：_

- 调整：将 `BotaniaIntegration` 从 `block` 包移动到了 `integration` 包。
- 移除：留存在腐朽百子莲转换逻辑中的调试控制台输出。

**详情**：[v2.0.0...v2.0.1](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v2.0.0...v2.0.1)

# v2.0.0 - 2026-09-21

## 更新内容

⚠️ **破坏性更改**：腐朽花已被重命名，且其方块 ID 发生了改变。从 v1.x 升级的世界将丢失现有的腐朽花。

- 重命名：**Decay Flower**（腐朽花）现在变为 **Decay Agapanthus**（腐朽百子莲）。现有的方块/物品在旧世界中将会消失。
- 新增：木炼药锅现在被包含在 `minecraft:cauldrons` 方块标签中。
- 新增：装有岩浆的木炼药锅现在可作为**农夫乐事**的热源。
- 新增：**木制花药台**的 JEI 配方催化剂。
- 调整：腐朽百子莲的碰撞箱。
- 调整：腐朽百子莲的花药台配方已被更改。
- 调整：提高了腐朽百子莲每次转换方块的默认魔力消耗。

**详情**：[v1.1.1...v2.0.0](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v1.1.1...v2.0.0)

# v1.1.1 - 2026-09-21

## 更新内容

- 新增：**浮空腐朽花**。
- 新增：腐朽花现在支持与森林法杖绑定，并显示魔力 HUD。
- 新增：完善的植物魔法功能花集成（功能花标签、法杖 HUD）。
- 新增：腐朽花的配置项。
- 新增：活木魔力池的 JEI 配方催化剂。
- 新增：活木魔力池、木制花药台和木炼药锅的挖掘工具支持。
- 新增：配方，以及缺失的资源/数据。

**详情**：[v1.1.0...v1.1.1](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v1.1.0...v1.1.1)

# v1.1.0 - 2026-09-20

## 更新内容

_面向玩家：_

- 新增：**腐朽花**，本模组的第一个功能花。它会根据数据驱动的 Decay（腐化）配方定期转换附近的方块（例如：泥土 → 砂土，石头 → 圆石）。
- 新增：`verdant_sky:decay` 配方类型，支持通过 JSON 定义方块或标签输入，以及方块状态输出。

_面向开发者：_

- 调整：将 Architectury Loom 版本固定为 1.17.491。

**详情**：[v1.0.0...v1.1.0](https://github.com/sunny-verdant-leaves/verdant-sky/compare/v1.0.0...v1.1.0)

# v1.0.0 - 2026-09-19

## 这个模组有什么？

v1.0.0 是 Verdant Sky 的首个版本。

- 新增：**活木魔力池**。
- 新增：**木制花药台**。
- 新增：**木炼药锅**（多种木材变体）。
- 本模组不会修改或替换任何植物魔法（Botania）原版的方块或物品。

**详情**：[v1.0.0](https://github.com/sunny-verdant-leaves/verdant-sky/tree/v1.0.0)

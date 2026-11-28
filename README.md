![Logo](logo-banner.png)

___

# 龙骑士 / Draconic Knight

> *Dragon Mounts: Legacy* 的 **NeoForge 1.21.1** 移植与延续版本：孵化龙蛋、养大幼龙、培育血统、骑上去飞。

本仓库原名 `Dragon-Mounts-Legacy-NeoForge`，现以「龙骑士 / Draconic Knight」名义继续维护。

## 状态

| 项 | 值 |
|---|---|
| Mod ID（注册命名空间） | `dragonmounts`（保持不变，见下方说明） |
| 显示名 | 龙骑士 / Draconic Knight |
| 版本 | `1.2.5-beta-neoforge` |
| 目标 | **Minecraft 1.21.1 + NeoForge 21.1.265 及以上** |
| Java | 21 / Gradle 8.11.1（wrapper 自带） |
| 许可 | **GPL-3.0-or-later**（见 `LICENSE.md`） |
| 实测 | NeoForge 21.1.265 专用服务器：模组加载、龙种注册、召唤龙、龙蛋方块、配置生成、Mixin 全部通过 |

### 为什么 `mod_id` 仍是 `dragonmounts`

注册命名空间 `dragonmounts` 已经写进已生成的数据包（`data/dragonmounts/dragonmounts/dragon_breeds/*.json`）、战利品修饰符路径、混入配置名与玩家存档里的实体 ID。改名会让既有存档、数据包和附属模组失效，所以只改**显示名**与仓库、构建产物名，技术命名空间保持稳定。

## 功能

- **龙蛋孵化**：8 个内置龙种（aether / end / fire / forest / ghost / ice / nether / water），需满足栖息地条件（群系、方块、光照、高度、流体、龙息）
- **驯服与骑乘**：鞍、剪鞍、飞行控制、第三人称骑乘相机、坐骑 HUD 提示
- **繁殖与杂交**：`CrossBreedingManager` 数据驱动杂交表
- **龙种能力**：霜行者、青苔足迹、雪地行走、灼热足印、凋灵足迹、水上行走（数据驱动 registry）
- **末地龙蛋补充**：击杀末影龙后按配置重新生成龙蛋（Mixin）
- **战利品**：各龙种蛋按概率注入原版结构箱子（数据驱动 loot modifier）

## 构建

```bash
export JAVA_HOME=/path/to/jdk21
./gradlew build          # -> build/libs/draconic-knight-1.21.1-1.2.5-beta-neoforge.jar
./gradlew runServer      # 开发用专用服务器
./gradlew runClient      # 开发用客户端
```

## 版权与出处

- **Kay9Unit** — *Dragon Mounts: Legacy*（本项目代码基底，GPL-3.0）
- **BarracudaATA / ata4** — 最初的 *Dragon Mounts*（[原始仓库](https://github.com/ata4/dragon-mounts)）
- **Mojang** — 基础游戏与音效资源

按 GPL-3.0-or-later 分发，原始版权声明保留在 `LICENSE.md` 与各文件头中。

## 目录

```
src/main/java/com/github/kay9/dragonmounts/   核心代码（包名保持不变以兼容数据包与附属）
src/main/resources/                          资源、mixin 配置、访问转换器
src/generated/resources/                     数据生成产物（龙种、战利品、标签）
.github/workflows/                           构建与发布流水线
```

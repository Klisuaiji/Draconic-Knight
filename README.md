![Draconic Knight](logo-banner.png)

<div align="center">

# Draconic Knight · 龙骑士

**Raise dragons. Discover their traits. Take to the skies.**

A NeoForge port and continuation of *Dragon Mounts: Legacy* for Minecraft 1.21.1.

[简体中文](#简体中文) · [Features](#features) · [Installation](#installation) · [Building](#building-from-source)

</div>

---

## Overview

**Draconic Knight** brings dragon hatching, taming, breeding, and riding to Minecraft. Discover different dragon breeds, raise them from eggs, and explore the world with your own flying companion.

This project is a NeoForge 1.21.1 port and continuation based on **Dragon Mounts: Legacy**. The repository was previously named `Dragon-Mounts-Legacy-NeoForge`.

> **Development status:** Beta. Features and compatibility may change between builds.

## Project Information

| | |
|---|---|
| Minecraft | **1.21.1** |
| Mod loader | **NeoForge 21.1.265 or later** |
| Java | **21** |
| Mod ID | `draconic_knight` |
| Current project version | `1.2.5-beta-neoforge` |
| License | [GNU General Public License v3.0](LICENSE.md) |

### Mod ID migration

The registry namespace is now `draconic_knight` — items, blocks, entities, breeds, abilities, loot modifiers, tags, mixin config and the config file name all moved with it.

That means data from an older `dragonmounts` build does not carry over automatically:

- worlds created with the old build contain entities and block entities under the `dragonmounts:` namespace;
- datapacks that reference `dragonmounts:` ids need a find-and-replace;
- the config file is now `config/draconic_knight-common.toml` (rename the old `dragonmounts-common.toml` and its keys follow the file, values can be copied over).

Start a fresh world, or migrate with a datapack/id table if you need to keep an existing save.

## Features

### 🥚 Dragon Hatching

Hatch dragon eggs by meeting the environmental requirements of each breed. Hatching conditions can involve biome, blocks, light level, altitude, fluids, and dragon breath.

Sixteen built-in breeds are included. Eight are carried over from *Dragon Mounts: Legacy* (marked ★), eight were rebuilt from **Dragon Mounts 3** artwork and gameplay data:

- ★ Aether — lays at high altitude
- ★ End — needs dragon breath around the egg
- ★ Fire — lava + burnable blocks, sets fire where it walks
- ★ Forest — leaves and saplings, grows plants in its footsteps
- ★ Ghost — undead, withers plants it walks over
- ★ Ice — ice and snow, frost-walks and snow-steps
- ★ Nether — nether biomes + soul blocks, fire immune
- ★ Water — water blocks, walks on water
- Storm — thin air (Y ≥ 120) or mountains; the fastest flyer, tamed with copper
- Skeleton — bone blocks and darkness, tamed with bones
- Wither — soul fire / soul blocks in the nether, withers plants, tamed with wither roses
- Enchantment — enchanting tables, bookshelves and amethyst, tamed with amethyst shards
- Sunlight — full daylight, burns the ground it walks on, tamed with sunflowers
- Zombie — darkness and moss/sculk, rotten-flesh taming
- Terra — stone, dirt and deepslate, grows plants, the heaviest armour and biggest body
- Moonlight — night light only, frost-walks, tamed with phantom membranes

Taming food is per breed (default is the fish tag), so each new dragon asks for a different treat.

### 🐉 Taming & Riding

Raise your dragon and make it your companion.

- Tame and ride dragons.
- Equip saddles and manage saddle equipment.
- Control dragon flight.
- Use a dedicated third-person riding camera.
- Receive riding-related HUD hints.

### 🧬 Breeding & Crossbreeding

Feed two tamed adult dragons and they lay an egg. When the parents form a known pair, the egg comes out as the crossbreed; otherwise it randomly inherits one parent's breed.

Recipes are data-driven (`data/<namespace>/dragonmounts/cross_breeding/*.json`), and eight ship by default — the eight Dragon Mounts 3 breeds are all reachable this way:

- Water + Fire → **Storm**
- Nether + Ghost → **Skeleton**
- Skeleton + Nether → **Wither**
- End + Aether → **Enchantment**
- Fire + Forest → **Sunlight**
- Terra + Ghost → **Zombie**
- Forest + Water → **Terra**
- Ice + Ghost → **Moonlight**

Each breed allows two breeding cycles by default; every breed now has its own `reproduction_limits` entry in `config/draconic_knight-common.toml`, so a server can raise, cap or disable breeding per breed.

### ✨ Breed Abilities

Different breeds can have distinct environmental abilities, including:

- Frost walking
- Moss footprints
- Snow walking
- Scorching footprints
- Wither footprints
- Walking on water

These abilities are registered through a data-driven registry.

### 🔥 Breath Weapon

Press the **Dragon Breath** key (`R` by default, rebindable) while riding. The dragon opens a cone-shaped breath attack in front of it:

- **Fire** — fire, nether, sunlight, wither breeds: ignites and burns
- **Ice** — ice, moonlight, ghost breeds: freezing damage, stacks frost
- **Water** — water breed: scald damage, puts out fires
- **Air** — storm, aether, enchantment, end breeds: kinetic damage and knockback

One breath lasts about two seconds, followed by an eight second cooldown. Breeds without a breath (forest, skeleton, zombie, terra) answer with an action-bar hint instead.

### 🌌 World Integration

- Dragon eggs can appear in vanilla structure loot through configurable loot modifiers.
- The Ender Dragon egg can be replenished after the Ender Dragon is defeated, subject to configuration.
- Dragon breed definitions and related world data are data-driven.

## Installation

1. Install **Minecraft 1.21.1**.
2. Install **NeoForge 21.1.265 or later** for Minecraft 1.21.1.
3. Download a Draconic Knight build from the [GitHub Releases](https://github.com/Klisuaiji/Draconic-Knight/releases) page, when a release is available.
4. Place the mod JAR in your Minecraft instance's `mods` folder.
5. Launch the game with the NeoForge profile.

**Important:** This project is currently in beta development. There are no published GitHub releases yet; use the source-build instructions below if you want to try the current development version.

Back up existing worlds before testing beta builds, especially when updating between development versions.

## Building from Source

### Requirements

- JDK 21
- Git
- The Gradle Wrapper included in this repository

### Build

Clone the repository and build the mod:

```bash
git clone https://github.com/Klisuaiji/Draconic-Knight.git
cd Draconic-Knight

./gradlew build
```

On Windows, use:

```bat
gradlew.bat build
```

The built JAR will be generated in:

```
build/libs/
```

### Development Runs

The Gradle project also provides development run configurations:

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
```

## Compatibility Notes

- Built for **Minecraft 1.21.1** on **NeoForge**.
- Requires **Java 21**.
- The registry namespace is `draconic_knight`; the Java package is still `com.github.kay9.dragonmounts`.
- This project has been tested on a NeoForge 21.1.265 dedicated server for mod loading and core dragon-related registration and initialization. This should not be interpreted as a guarantee of compatibility with every modpack or server configuration.

If you encounter a bug, please include your Minecraft version, NeoForge version, Draconic Knight build, and the relevant log or crash report when opening an issue.

## Credits & Attribution

Draconic Knight is based on and continues work from the following projects:

- **Kay9Unit** — [Dragon Mounts: Legacy](https://github.com/Kay9Unit/Dragon-Mounts-Legacy), the codebase this project is based on.
- **BarracudaATA / ata4** — [Dragon Mounts](https://github.com/ata4/dragon-mounts), the original project.
- **Lintha / TheRPGAdventurer** — *Dragon Mounts 2 / 3*; source of the eight additional breeds' artwork and gameplay data.
- **Shannieanne** (zombie & terra textures), **GundunUkan** (fire & sunlight textures).
- **Mojang Studios** — Minecraft and its associated assets.

> ⚠️ The new breeds' textures come from `DragonMounts3-1.12.2-1.6.4.jar`, whose `mcmod.info` declares **no license**. Before distributing these assets publicly, permission from the original artists (Lintha / TheRPGAdventurer et al.) should be confirmed — or the textures replaced with versions drawn for this repository. The code is unaffected.

Original copyright notices are retained in the source files and license documentation. See [LICENSE.md](LICENSE.md) for the full license text and applicable terms.

## Contributing

Bug reports, suggestions, and code contributions are welcome.

- [Report a bug](https://github.com/Klisuaiji/Draconic-Knight/issues)
- [Request a feature](https://github.com/Klisuaiji/Draconic-Knight/issues)

When reporting a problem, provide reproducible steps and attach the relevant logs whenever possible.

---

## 简体中文

### 项目简介

**龙骑士（Draconic Knight）** 是基于 *Dragon Mounts: Legacy* 移植并持续开发的 Minecraft 模组，目标平台为 **Minecraft 1.21.1 + NeoForge**。

你可以孵化不同种类的龙蛋，驯服并骑乘巨龙，通过繁殖与杂交探索不同龙种，并在冒险过程中利用它们各自的特殊能力。

> **开发状态：** Beta 测试阶段。功能与兼容性可能随开发版本发生变化。

### 基本信息

| 项目 | 信息 |
|---|---|
| Minecraft 版本 | **1.21.1** |
| 模组加载器 | **NeoForge 21.1.265 或更高版本** |
| Java | **21** |
| Mod ID | `draconic_knight` |
| 当前项目版本 | `1.2.5-beta-neoforge` |
| 开源协议 | [GNU GPL v3.0](LICENSE.md) |

### 主要功能

- **龙蛋孵化：** 共 16 种龙：天境、末地、火焰、森林、幽灵、冰霜、下界、水栖八种经典龙，加上从 Dragon Mounts 3 移植的风暴、骷髅、凋灵、附魔、阳光、僵尸、大地、月光。不同龙蛋拥有各自的孵化环境条件，包括群系、方块、光照、高度、流体以及龙息等要求；专属驯服食物也各不相同。
- **驯服与骑乘：** 驯服幼龙、装备鞍具、控制飞行，并使用专用的第三人称骑乘视角与 HUD 提示。
- **繁殖与杂交：** 喂食两条已驯服的成年龙即可产蛋；父母属于已知配对时直接产出杂交龙，否则随机继承父母之一的品种。配方数据驱动（`data/<命名空间>/dragonmounts/cross_breeding/*.json`），默认内置八条，恰好覆盖从 Dragon Mounts 3 移植的八种龙：水流+火焰→风暴、下界+幽灵→骷髅、骷髅+下界→凋灵、末地+天境→附魔、火焰+森林→阳光、大地+幽灵→僵尸、森林+水流→大地、冰霜+幽灵→月光。每个品种默认可繁殖两次，`config/draconic_knight-common.toml` 的 `reproduction_limits` 已覆盖全部 16 个品种，可按品种调整或禁用。
- **龙种能力：** 提供霜行者、青苔足迹、雪地行走、灼热足印、凋灵足迹和水上行走等特殊能力。

- **吐息武器：** 骑乘时按「龙息」键（默认 `R`，可改键），龙会在前方张开锥形吐息——火焰、冰霜、水流、气流四种，按龙种决定；单次约 2 秒，冷却 8 秒。森林、骷髅、僵尸、大地四种暂无吐息，会在动作栏提示。
- **世界生成与战利品：** 通过战利品修饰符将龙蛋加入原版结构战利品；末影龙被击败后，也可以根据配置重新生成末影龙蛋。

### 安装

1. 安装 Minecraft **1.21.1**。
2. 安装对应版本的 **NeoForge 21.1.265 或更高版本**。
3. 从 [GitHub Releases](https://github.com/Klisuaiji/Draconic-Knight/releases) 下载模组文件（正式发布后提供）。
4. 将 JAR 文件放入游戏实例的 `mods` 文件夹。
5. 使用 NeoForge 配置启动游戏。

**注意：** 目前项目仍处于 Beta 开发阶段，GitHub Releases 暂无正式发布版本。想体验最新开发内容的用户可以按照上方源码构建说明自行编译。测试前请备份存档。

### 从源码构建

环境要求：**JDK 21**。

```bash
git clone https://github.com/Klisuaiji/Draconic-Knight.git
cd Draconic-Knight
./gradlew build
```

Windows 用户可以使用：

```bat
gradlew.bat build
```

构建产物位于 `build/libs/`。开发运行任务：

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
```

### 兼容性说明

- 仅面向 Minecraft **1.21.1 + NeoForge**。
- 需要 Java 21。
- 为避免破坏既有存档、数据包和附属内容，内部 Mod ID 仍为 `dragonmounts`。
- 已在 NeoForge 21.1.265 专用服务器上测试模组加载及核心龙相关注册、初始化流程；这不代表已验证所有整合包与服务器环境。

反馈问题时，请附上 Minecraft、NeoForge 和模组版本，以及相关日志或崩溃报告。

### 致谢与版权

本项目基于并延续以下项目的工作：

- **Kay9Unit** — [Dragon Mounts: Legacy](https://github.com/Kay9Unit/Dragon-Mounts-Legacy)，本项目的代码基础。
- **BarracudaATA / ata4** — [Dragon Mounts](https://github.com/ata4/dragon-mounts)，最初的原版项目。
- **Lintha / TheRPGAdventurer** — *Dragon Mounts 2 / 3*：新增八个龙种的美术与玩法数据来源。
- **Shannieanne**（僵尸龙、大地龙贴图）、**GundunUkan**（火焰龙、阳光龙贴图）。
- **Mojang Studios** — Minecraft 及其相关资源。

> ⚠️ 新增龙种贴图取自 `DragonMounts3-1.12.2-1.6.4.jar`，该 jar 的 `mcmod.info` **未声明许可证**。对外分发这些美术资源前需向原作者（Lintha / TheRPGAdventurer 等）确认授权，或改用本仓库自行绘制的替代贴图；代码部分不受影响。

原始版权声明保留在源代码文件及许可文件中。请阅读 [LICENSE.md](LICENSE.md) 了解完整许可条款。

### 反馈与贡献

欢迎提交问题报告、功能建议与代码贡献：

- [反馈 Bug](https://github.com/Klisuaiji/Draconic-Knight/issues)
- [提出功能建议](https://github.com/Klisuaiji/Draconic-Knight/issues)

提交问题时，请尽可能提供可复现步骤及相关日志。

---

<div align="center">

**Draconic Knight — Raise your dragon. Rule the skies.**

</div>

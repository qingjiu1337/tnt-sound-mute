# TNT Sound Mute · 客户端声音屏蔽模组

Minecraft Java Edition · Fabric · 纯客户端 / Client-side mod

[中文](#中文) | [English](#english)

## 中文

一开始只是为了屏蔽 TNT 爆炸声，现在已经是一个通用的客户端声音屏蔽模组：爆炸声按来源拆开，机器和方块声音也能单独开关。只拦截本地播放的声音，不改服务端数据，也不影响其他玩家；服务器不用装。

### 能屏蔽什么

- **爆炸声（按来源拆分）**：TNT / TNT 矿车、苦力怕、床、重生锚、末影水晶、凋灵（生成与凋灵头颅）、其他爆炸（恶魂火球、命令或模组自定义爆炸），外加“屏蔽所有爆炸声”总开关
- **TNT 引信声**（点燃时的“嘶嘶”声）
- **音符盒**（含生物头颅模仿声）
- **活塞**（伸出 / 收回）
- **投掷器 / 发射器 / 合成器**（三个独立开关；投掷器和发射器共用音效，按声音所在方块区分）
- **矿车**（行驶 / 乘坐声；TNT 矿车爆炸归“屏蔽 TNT 爆炸声”管）

默认只开启“屏蔽 TNT 爆炸声”和“显示开关提示”，其他都默认关闭，按需打开。

### 界面与快捷键

- 游戏里按 **X + N** 直接打开本模组配置页（可在界面里改键）
- 也可以按 MaLiLib 默认的 **A + C** 打开共用配置界面，再在右上角下拉列表里选 **TNT Sound Mute**
- 每个选项都能单独绑定快捷键；开启“显示开关提示”时，用快捷键切换会在物品栏上方提示
- 界面和提示跟随游戏语言（中文 / 英文）

### 支持版本

> 只列出有对应 MaLiLib 版本的 Minecraft 版本；1.21.1–1.21.11 与 26.1–26.4.1 每个正式版都有 MaLiLib，所以全部支持。

| Minecraft 版本 | 使用哪个 jar | MaLiLib 要求 | Java |
| --- | --- | --- | --- |
| 1.21.1 – 1.21.5 | `tnt-sound-mute-1.7.1-mc1.21.1-1.21.5.jar` | 0.21.0+ | 21 |
| 1.21.6 – 1.21.8 | `tnt-sound-mute-1.7.1-mc1.21.6-1.21.8.jar` | 0.25.0+ | 21 |
| 1.21.9 – 1.21.10 | `tnt-sound-mute-1.7.1-mc1.21.9-1.21.10.jar` | 0.26.0+ | 21 |
| 1.21.11 | `tnt-sound-mute-1.7.1-mc1.21.11.jar` | 0.27.0+ | 21 |
| 26.1 – 26.4.1 | `tnt-sound-mute-1.7.1-mc26.1-26.4.1.jar` | 0.28.0+ | 25 |

- 1.21.x 需要 Fabric Loader 0.16.0+；26.x 需要 Fabric Loader 0.20.1+
- 不需要单独安装 Fabric API（MaLiLib 已内置所需模块）
- 1.21.x 与 26.x 的 jar 不能混用；请按上面的版本区间下载
- 每个 Minecraft 正式版都用对应版本的 MaLiLib 实测过（1.21.1–1.21.11、26.1–26.4.1）

### 安装

1. 安装对应版本的 Fabric Loader 和 Java（见上表）
2. 安装对应版本的 **MaLiLib**（和 Tweakeroo / Litematica 用的是同一个库）
3. 把对应区间的 `tnt-sound-mute-1.7.1-*.jar` 放进 `.minecraft/mods/`

### 配置

- 配置文件：`.minecraft/config/tntsoundmute.json`（MaLiLib 格式）
- 1.2.x 的旧布尔开关、1.5.0 的旧“屏蔽红石机器声音”开关会自动迁移

### 从源码构建

仓库用多版本 Gradle 子项目（`versions/1.21.1`、`1.21.6`、`1.21.9`、`1.21.11`、`26.4.1`），共享代码在 `shared/`，版本差异在 `overlays/`。

- 需要 JDK 25 运行 Gradle（Loom 1.20.2 要求）；1.21.x 编译目标为 Java 21
- 运行 `./gradlew build`（Windows 用 `gradlew.bat build`）
- 产物在 `versions/<版本>/build/libs/`

### 版权

© 2026 qingjiu1337 · MIT License

## English

Started as a TNT explosion mute, now a general client-side sound control mod: explosion sounds are split by source, and machine / block sounds have their own toggles. It only filters sounds played on your client; nothing is changed on the server and other players are unaffected. No server install needed.

### What it can mute

- **Explosions (split by source)**: TNT / TNT minecart, creeper, bed, respawn anchor, end crystal, wither (spawn and wither skulls), other explosions (ghast fireballs, command / modded explosions), plus a master "Mute All Explosion Sounds" switch
- **TNT fuse hiss**
- **Note blocks** (including mob head imitate sounds)
- **Pistons** (extend / retract)
- **Droppers / dispensers / crafters** (three separate toggles; droppers and dispensers share sound IDs, so the block at the sound position is checked)
- **Minecarts** (rolling / riding; TNT minecart explosions are covered by Mute TNT Explosion Sound)

By default only **Mute TNT Explosion Sound** and **Show Toggle Hints** are on; everything else is off until you enable it.

### UI and hotkeys

- Press **X + N** in game to open this mod's config page directly (rebindable in the screen)
- Or press MaLiLib's default **A + C** to open the shared config screen, then pick **TNT Sound Mute** from the dropdown
- Every option can have its own hotkey; with "Show Toggle Hints" on, toggling shows a message above the hotbar
- UI follows your game language (English / Chinese)

### Supported versions

> Only Minecraft versions with a matching MaLiLib build are listed. Every release from 1.21.1 to 1.21.11 and from 26.1 to 26.4.1 has MaLiLib, so all of them are supported.

| Minecraft | Jar to use | MaLiLib | Java |
| --- | --- | --- | --- |
| 1.21.1 – 1.21.5 | `tnt-sound-mute-1.7.1-mc1.21.1-1.21.5.jar` | 0.21.0+ | 21 |
| 1.21.6 – 1.21.8 | `tnt-sound-mute-1.7.1-mc1.21.6-1.21.8.jar` | 0.25.0+ | 21 |
| 1.21.9 – 1.21.10 | `tnt-sound-mute-1.7.1-mc1.21.9-1.21.10.jar` | 0.26.0+ | 21 |
| 1.21.11 | `tnt-sound-mute-1.7.1-mc1.21.11.jar` | 0.27.0+ | 21 |
| 26.1 – 26.4.1 | `tnt-sound-mute-1.7.1-mc26.1-26.4.1.jar` | 0.28.0+ | 25 |

- Fabric Loader 0.16.0+ for 1.21.x, 0.20.1+ for 26.x
- Fabric API is not required separately (MaLiLib bundles the modules it needs)
- Do not mix 1.21.x and 26.x jars; pick the jar matching your version range
- Every release listed above was tested with its matching MaLiLib build (1.21.1–1.21.11, 26.1–26.4.1)

### Install

1. Install Fabric Loader and Java for your Minecraft version (see the table)
2. Install **MaLiLib** for your Minecraft version (same library Tweakeroo / Litematica use)
3. Drop the matching `tnt-sound-mute-1.7.1-*.jar` into `.minecraft/mods/`

### Config

- Config file: `.minecraft/config/tntsoundmute.json` (MaLiLib format)
- Old boolean toggles from 1.2.x and the old single "redstone machine" toggle from 1.5.0 are migrated automatically

### Build from source

The repo uses multi-version Gradle subprojects (`versions/1.21.1`, `1.21.6`, `1.21.9`, `1.21.11`, `26.4.1`), with shared code in `shared/` and version-specific files in `overlays/`.

- JDK 25 is required to run Gradle (Loom 1.20.2); 1.21.x targets Java 21
- Run `./gradlew build` (or `gradlew.bat build` on Windows)
- Output jars are in `versions/<version>/build/libs/`

### License

© 2026 qingjiu1337 · MIT License

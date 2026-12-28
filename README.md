# TNT Sound Mute · TNT 爆炸静音

Minecraft Java 26.2 · Fabric · 客户端模组 / Client-side mod

[中文](#中文) | [English](#english)

## 中文

装了这个模组，TNT 爆炸就没声音了，其他一切照旧。

- 默认只静音 **TNT / TNT 矿车** 的爆炸声，苦力怕、床、末影水晶等不受影响
- 也可以一键静音所有爆炸声，或者把 TNT 点燃时的“嘶嘶”声也静音
- 配置项直接并入 **MaLiLib 的配置界面**：和 Tweakeroo、Litematica、MiniHUD 等模组在同一个界面、同一个模组下拉列表里，每行都有 `是/否`、`快捷键`、`重置`
- 打开方式：游戏里按 **A + C**（MaLiLib 默认快捷键，可在 MaLiLib 设置里改）打开配置界面，右上角下拉列表选 **TNT Sound Mute**；用 Tweakeroo 等模组打开配置界面的快捷键也一样
- 每个选项都能绑快捷键；“显示开关提示”默认打开，用快捷键切换时物品栏上方会显示 `已切换 xxx 为 开启/关闭`
- 界面文字跟着游戏语言走（中文 / 英文）
- 只改本地声音，不改爆炸本身；纯客户端，服务器不用装

### 安装

1. Minecraft Java 26.2 + Fabric Loader 0.20.1 或更新 + Java 25
2. 需要 **MaLiLib 0.29.0 或更新**（和 Tweakeroo 用的是同一个库，装过 Tweakeroo 的话通常已经有了）
3. 把 `tnt-sound-mute-1.3.0.jar` 放进 `.minecraft/mods/`

### 配置

- 配置文件：`.minecraft/config/tntsoundmute.json`（MaLiLib 格式，1.2.x 旧配置里的布尔开关会自动迁移）
- 选项：`屏蔽 TNT 爆炸声`（默认开）、`屏蔽所有爆炸声`（默认关）、`屏蔽 TNT 引信声`（默认关）、`显示开关提示`（默认开）

### 从源码构建

需要 JDK 25，运行 `gradlew build`（Windows）或 `./gradlew build`，产物在 `build/libs/`。

### 版权

© 2026 qingjiu1337 · MIT License

## English

Mutes TNT explosion sounds, nothing else changes.

- By default only **TNT / TNT minecart** explosions are muted; creepers, beds, end crystals etc. keep their sound
- Optionally mute all explosion sounds, or the TNT fuse hiss
- Options are registered into **MaLiLib's config screen**: the same screen and mod dropdown as Tweakeroo, Litematica, MiniHUD, etc., with a `Yes / No` toggle, a hotkey button and `Reset` on every row
- To open: press **A + C** in game (MaLiLib's default hotkey, changeable in MaLiLib's settings), then pick **TNT Sound Mute** from the dropdown at the top right; any hotkey that opens the MaLiLib config screen works too
- Every option can be bound to a hotkey; "Show Toggle Hints" is on by default and shows a `toggled ... to ON / OFF` message above the hotbar when a hotkey is used
- UI follows your game language (English / Chinese)
- Client-side only: no server install needed

### Install

1. Minecraft Java 26.2 + Fabric Loader 0.20.1+ + Java 25
2. Requires **MaLiLib 0.29.0+** (same library Tweakeroo uses)
3. Drop `tnt-sound-mute-1.3.0.jar` into `.minecraft/mods/`

### Config

- Config file: `.minecraft/config/tntsoundmute.json` (MaLiLib format; boolean toggles from the 1.2.x file are migrated automatically)
- Options: `Mute TNT Explosion Sound` (on), `Mute All Explosion Sounds` (off), `Mute TNT Fuse Sound` (off), `Show Toggle Hints` (on)

### Build

JDK 25 required. Run `gradlew build` (Windows) or `./gradlew build`, output in `build/libs/`.

### License

© 2026 qingjiu1337 · MIT License

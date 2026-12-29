# TNT Sound Mute · TNT 爆炸静音

Minecraft Java 26.2 · Fabric · 客户端模组 / Client-side mod

[中文](#中文) | [English](#english)

## 中文

装了这个模组，TNT 爆炸就没声音了，其他一切照旧。

- 默认只静音 **TNT / TNT 矿车** 的爆炸声，苦力怕、床、重生锚、末影水晶、凋灵等不受影响
- 爆炸声按来源拆成单独开关：TNT、苦力怕、床、重生锚、末影水晶、凋灵、其他，可以各自单独开关；另有“屏蔽所有爆炸声”总开关
- 还可以单独屏蔽：TNT 引信声、音符盒、活塞、红石机器（投掷器 / 发射器 / 合成器）、矿车行驶 / 乘坐声
- 配置项直接并入 **MaLiLib 的配置界面**：和 Tweakeroo、Litematica、MiniHUD 等模组在同一个界面、同一个模组下拉列表里，每行都有 `是/否`、`快捷键`、`重置`
- 打开方式：游戏里按 **X + C** 直接打开本模组配置页（可在界面里改键）；按 MaLiLib 默认的 **A + C** 打开共用配置界面后，右上角下拉列表选 **TNT Sound Mute** 也可以
- 每个选项都能绑快捷键；“显示开关提示”默认打开，用快捷键切换时物品栏上方会显示 `已切换 xxx 为 开启/关闭`
- 界面文字跟着游戏语言走（中文 / 英文）
- 只改本地声音，不改爆炸本身；纯客户端，服务器不用装

### 安装

1. Minecraft Java 26.2 + Fabric Loader 0.20.1 或更新 + Java 25
2. 需要 **MaLiLib 0.29.0 或更新**（和 Tweakeroo 用的是同一个库，装过 Tweakeroo 的话通常已经有了）
3. 把 `tnt-sound-mute-1.5.0.jar` 放进 `.minecraft/mods/`

### 配置

- 配置文件：`.minecraft/config/tntsoundmute.json`（MaLiLib 格式，1.2.x 旧配置里的布尔开关会自动迁移）
- 默认只开启 `屏蔽 TNT 爆炸声` 和 `显示开关提示`，其他分类默认关闭，按需在界面里打开

### 从源码构建

需要 JDK 25，运行 `gradlew build`（Windows）或 `./gradlew build`，产物在 `build/libs/`。

### 版权

© 2026 qingjiu1337 · MIT License

## English

Mutes TNT explosion sounds, nothing else changes.

- By default only **TNT / TNT minecart** explosions are muted; creepers, beds, respawn anchors, end crystals and withers keep their sound
- Explosion sounds are split into separate toggles: TNT, creeper, bed, respawn anchor, end crystal, wither and other, plus a master "Mute All Explosion Sounds" switch
- Extra toggles: TNT fuse hiss, note blocks, pistons, redstone machines (dropper / dispenser / crafter), minecart rolling / riding sounds
- Options are registered into **MaLiLib's config screen**: the same screen and mod dropdown as Tweakeroo, Litematica, MiniHUD, etc., with a `Yes / No` toggle, a hotkey button and `Reset` on every row
- To open: press **X + C** in game to jump straight to the TNT Sound Mute page (rebindable in the screen); MaLiLib's default **A + C** opens the shared screen too, then pick **TNT Sound Mute** from the dropdown at the top right
- Every option can be bound to a hotkey; "Show Toggle Hints" is on by default and shows a `toggled ... to ON / OFF` message above the hotbar when a hotkey is used
- UI follows your game language (English / Chinese)
- Client-side only: no server install needed

### Install

1. Minecraft Java 26.2 + Fabric Loader 0.20.1+ + Java 25
2. Requires **MaLiLib 0.29.0+** (same library Tweakeroo uses)
3. Drop `tnt-sound-mute-1.5.0.jar` into `.minecraft/mods/`

### Config

- Config file: `.minecraft/config/tntsoundmute.json` (MaLiLib format; boolean toggles from the 1.2.x file are migrated automatically)
- By default only `Mute TNT Explosion Sound` and `Show Toggle Hints` are on; the other categories are off until you enable them

### Build

JDK 25 required. Run `gradlew build` (Windows) or `./gradlew build`, output in `build/libs/`.

### License

© 2026 qingjiu1337 · MIT License

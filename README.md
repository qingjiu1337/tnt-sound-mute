# TNT Sound Mute · TNT 爆炸静音

Minecraft Java 26.2 · Fabric · 客户端模组 / Client-side mod

[中文](#中文) | [English](#english)

## 中文

装了这个模组，TNT 爆炸就没声音了，其他一切照旧。

- 默认只静音 **TNT / TNT 矿车** 的爆炸声，苦力怕、床、末影水晶等不受影响
- 也可以一键静音所有爆炸声，或者把 TNT 点燃时的“嘶嘶”声也静音
- 游戏里按 **X + N** 打开设置界面（Tweakeroo 风格），每个选项都能绑一个快捷键
- 界面文字跟着游戏语言走，支持中文 / 英文
- 只改本地声音，不改爆炸本身；纯客户端，服务器不用装，也不用 Fabric API

### 安装

1. Minecraft Java 26.2 + Fabric Loader 0.20.1 或更新 + Java 25
2. 把 `tnt-sound-mute-1.2.0.jar` 放进 `.minecraft/mods/`

### 用法

- **X + N**（按住 X 再按 N，或者先点一下 X 再按 N）：打开 / 关闭设置界面，ESC 也能关
- 每行三个按钮：`是 / 否` 开关、`无` 快捷键（点一下再按要绑的键，ESC 取消；X、N 留给组合键）、`重置`
- “显示开关提示”默认打开：用快捷键切换时，物品栏上方会显示 `开启 / 关闭`
- 配置保存在 `.minecraft/config/tntsoundmute.json`

### 从源码构建

需要 JDK 25，运行 `gradlew build`（Windows）或 `./gradlew build`，产物在 `build/libs/`。

### 版权

© 2026 qingjiu1337 · MIT License

## English

Mutes TNT explosion sounds, nothing else changes.

- By default only **TNT / TNT minecart** explosions are muted; creepers, beds, end crystals etc. keep their sound
- Optionally mute all explosion sounds, or the TNT fuse hiss
- Press **X + N** in game to open the Tweakeroo-style config screen; every option can be bound to a hotkey
- UI follows your game language (English / Chinese)
- Client-side only: no server install, no Fabric API needed

### Install

1. Minecraft Java 26.2 + Fabric Loader 0.20.1+ + Java 25
2. Drop `tnt-sound-mute-1.2.0.jar` into `.minecraft/mods/`

### Usage

- **X + N** (hold X and press N, or tap X then press N): open / close the config screen; ESC also closes it
- Each row has: `Yes / No` toggle, `None` hotkey (click, then press a key; ESC clears; X and N are reserved for the combo), `Reset`
- "Show Toggle Hints" is on by default: toggling via hotkey shows an `ON / OFF` hint above the hotbar
- Config file: `.minecraft/config/tntsoundmute.json`

### Build

JDK 25 required. Run `gradlew build` (Windows) or `./gradlew build`, output in `build/libs/`.

### License

© 2026 qingjiu1337 · MIT License

// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 配置文件：.minecraft/config/tntsoundmute.json
 * 在配置界面（X + N）中修改会立即保存。
 */
public final class TntSoundMuteConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("tntsoundmute.json");
	private static volatile TntSoundMuteConfig instance;

	/** 屏蔽 TNT / TNT 矿车爆炸时的爆炸声（不影响苦力怕、床、末影水晶等其他爆炸） */
	public boolean muteTntExplosionSound = true;
	/** 屏蔽所有爆炸声（苦力怕、床、重生锚、末影水晶、凋灵等） */
	public boolean muteAllExplosionSounds = false;
	/** 同时屏蔽 TNT 被点燃时的“嘶嘶”引信声 */
	public boolean muteTntPrimeSound = false;
	/** 切换选项时在物品栏上方显示“开启 / 关闭”文字提示 */
	public boolean showToggleHints = true;
	/** 各选项绑定的快捷键：选项配置键 -> 按键名（如 key.keyboard.k），未绑定时不出现 */
	public Map<String, String> keybinds = new LinkedHashMap<>();

	public static TntSoundMuteConfig get() {
		TntSoundMuteConfig cfg = instance;
		if (cfg == null) {
			synchronized (TntSoundMuteConfig.class) {
				cfg = instance;
				if (cfg == null) {
					cfg = load();
					instance = cfg;
				}
			}
		}
		return cfg;
	}

	public static void save() {
		TntSoundMuteConfig cfg = get();
		try {
			if (PATH.getParent() != null) {
				Files.createDirectories(PATH.getParent());
			}
			Files.writeString(PATH, GSON.toJson(cfg), StandardCharsets.UTF_8);
		} catch (IOException e) {
			TntSoundMuteClient.LOGGER.warn("写入配置 {} 失败", PATH, e);
		}
	}

	public String getKeybind(String optionKey) {
		if (keybinds == null) {
			return "";
		}
		String name = keybinds.get(optionKey);
		return name == null ? "" : name;
	}

	public void setKeybind(String optionKey, String keyName) {
		if (keybinds == null) {
			keybinds = new LinkedHashMap<>();
		}
		if (keyName == null || keyName.isEmpty()) {
			keybinds.remove(optionKey);
		} else {
			keybinds.put(optionKey, keyName);
		}
	}

	private static TntSoundMuteConfig load() {
		TntSoundMuteConfig cfg = new TntSoundMuteConfig();
		try {
			if (Files.exists(PATH)) {
				String json = Files.readString(PATH, StandardCharsets.UTF_8);
				TntSoundMuteConfig parsed = GSON.fromJson(json, TntSoundMuteConfig.class);
				if (parsed != null) {
					cfg = parsed;
				}
			}
		} catch (Exception e) {
			TntSoundMuteClient.LOGGER.warn("读取配置 {} 失败，使用默认配置", PATH, e);
			cfg = new TntSoundMuteConfig();
		}
		if (cfg.keybinds == null) {
			cfg.keybinds = new LinkedHashMap<>();
		}
		try {
			if (PATH.getParent() != null) {
				Files.createDirectories(PATH.getParent());
			}
			Files.writeString(PATH, GSON.toJson(cfg), StandardCharsets.UTF_8);
		} catch (IOException e) {
			TntSoundMuteClient.LOGGER.warn("写入配置 {} 失败", PATH, e);
		}
		return cfg;
	}

	private TntSoundMuteConfig() {
	}
}

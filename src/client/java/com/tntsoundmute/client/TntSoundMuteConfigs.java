// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.IConfigHandler;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.util.FileUtils;
import fi.dy.masa.malilib.util.data.json.JsonUtils;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 模组配置：全部使用 MaLiLib 的 ConfigBooleanHotkeyed，
 * 因此会出现在 MaLiLib 共用的配置界面里（就是 Tweakeroo / Litematica 等模组那个带模组下拉列表的界面），
 * 每行自动带有 [是/否] [快捷键] [重置] 三列。
 * 配置文件：.minecraft/config/tntsoundmute.json
 */
public class TntSoundMuteConfigs implements IConfigHandler {
	private static final String CONFIG_FILE_NAME = "tntsoundmute.json";
	private static final String OPTIONS_KEY = "Options";
	private static final String TRANSLATION_PREFIX = "tntsoundmute.config";

	public static final ConfigBooleanHotkeyed MUTE_TNT_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteTntExplosionSound", true, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_ALL_EXPLOSION_SOUNDS =
			new ConfigBooleanHotkeyed("muteAllExplosionSounds", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_TNT_PRIME_SOUND =
			new ConfigBooleanHotkeyed("muteTntPrimeSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed SHOW_TOGGLE_HINTS =
			new ConfigBooleanHotkeyed("showToggleHints", true, "").apply(TRANSLATION_PREFIX);

	public static final ImmutableList<ConfigBooleanHotkeyed> OPTIONS = ImmutableList.of(
			MUTE_TNT_EXPLOSION_SOUND,
			MUTE_ALL_EXPLOSION_SOUNDS,
			MUTE_TNT_PRIME_SOUND,
			SHOW_TOGGLE_HINTS
	);

	public static void loadFromFile() {
		Path path = FileUtils.getConfigDirectory().resolve(CONFIG_FILE_NAME);
		if (!Files.exists(path) || !Files.isReadable(path)) {
			return;
		}
		JsonElement root = JsonUtils.parseJsonFile(path);
		if (root == null || !root.isJsonObject()) {
			return;
		}
		JsonObject obj = root.getAsJsonObject();
		if (obj.has(OPTIONS_KEY) && obj.get(OPTIONS_KEY).isJsonObject()) {
			ConfigUtils.readConfigBase(obj, OPTIONS_KEY, OPTIONS);
		} else {
			// 兼容 1.2.x 旧版配置格式（顶层直接是布尔值）
			migrateOldFormat(obj);
		}
	}

	private static void migrateOldFormat(JsonObject obj) {
		readOldBoolean(obj, "muteTntExplosionSound", MUTE_TNT_EXPLOSION_SOUND);
		readOldBoolean(obj, "muteAllExplosionSounds", MUTE_ALL_EXPLOSION_SOUNDS);
		readOldBoolean(obj, "muteTntPrimeSound", MUTE_TNT_PRIME_SOUND);
		readOldBoolean(obj, "showToggleHints", SHOW_TOGGLE_HINTS);
	}

	private static void readOldBoolean(JsonObject obj, String key, ConfigBooleanHotkeyed option) {
		JsonElement element = obj.get(key);
		if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
			option.setBooleanValue(element.getAsBoolean());
		}
	}

	public static void saveToFile() {
		Path dir = FileUtils.getConfigDirectory();
		if ((Files.exists(dir) && Files.isDirectory(dir)) || FileUtils.createDirectoriesIfMissing(dir)) {
			JsonObject obj = new JsonObject();
			ConfigUtils.writeConfigBase(obj, OPTIONS_KEY, OPTIONS);
			JsonUtils.writeJsonToFile(obj, dir.resolve(CONFIG_FILE_NAME));
		}
	}

	@Override
	public void load() {
		loadFromFile();
	}

	@Override
	public void save() {
		saveToFile();
	}
}

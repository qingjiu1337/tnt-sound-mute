// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.google.common.collect.ImmutableList;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import fi.dy.masa.malilib.config.ConfigUtils;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.config.IConfigHandler;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.hotkeys.IHotkey;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 模组配置：全部使用 MaLiLib 的配置项，因此会出现在 MaLiLib 共用的配置界面里
 * （就是 Tweakeroo / Litematica 等模组那个带模组下拉列表的界面），
 * 每个开关行自动带有 [是/否] [快捷键] [重置] 三列。
 * 配置文件：.minecraft/config/tntsoundmute.json
 */
public class TntSoundMuteConfigs implements IConfigHandler {
	private static final String CONFIG_FILE_NAME = "tntsoundmute.json";
	private static final String OPTIONS_KEY = "Options";
	private static final String TRANSLATION_PREFIX = "tntsoundmute.config";

	// 爆炸声分类
	public static final ConfigBooleanHotkeyed MUTE_TNT_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteTntExplosionSound", true, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_CREEPER_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteCreeperExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_BED_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteBedExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_RESPAWN_ANCHOR_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteRespawnAnchorExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_END_CRYSTAL_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteEndCrystalExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_WITHER_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteWitherExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_OTHER_EXPLOSION_SOUND =
			new ConfigBooleanHotkeyed("muteOtherExplosionSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_ALL_EXPLOSION_SOUNDS =
			new ConfigBooleanHotkeyed("muteAllExplosionSounds", false, "").apply(TRANSLATION_PREFIX);

	// 其他声音
	public static final ConfigBooleanHotkeyed MUTE_TNT_PRIME_SOUND =
			new ConfigBooleanHotkeyed("muteTntPrimeSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_NOTE_BLOCK_SOUND =
			new ConfigBooleanHotkeyed("muteNoteBlockSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_PISTON_SOUND =
			new ConfigBooleanHotkeyed("mutePistonSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_DROPPER_SOUND =
			new ConfigBooleanHotkeyed("muteDropperSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_DISPENSER_SOUND =
			new ConfigBooleanHotkeyed("muteDispenserSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_CRAFTER_SOUND =
			new ConfigBooleanHotkeyed("muteCrafterSound", false, "").apply(TRANSLATION_PREFIX);
	public static final ConfigBooleanHotkeyed MUTE_MINECART_SOUND =
			new ConfigBooleanHotkeyed("muteMinecartSound", false, "").apply(TRANSLATION_PREFIX);

	// 通用
	public static final ConfigBooleanHotkeyed SHOW_TOGGLE_HINTS =
			new ConfigBooleanHotkeyed("showToggleHints", true, "").apply(TRANSLATION_PREFIX);
	/** 打开配置界面的默认快捷键：X + N（1.4.0 – 1.7.0 曾误设为 X + C，读取旧配置时会自动改回）。 */
	private static final String OPEN_CONFIG_GUI_DEFAULT = "X,N";
	/** 旧版本误用的默认值，只用于识别并迁移旧配置。 */
	private static final String OLD_OPEN_CONFIG_GUI_DEFAULT = "X,C";

	public static final ConfigHotkey OPEN_CONFIG_GUI =
			new ConfigHotkey("openConfigGui", OPEN_CONFIG_GUI_DEFAULT).apply(TRANSLATION_PREFIX);

	public static final ImmutableList<ConfigBooleanHotkeyed> OPTIONS = ImmutableList.of(
			MUTE_TNT_EXPLOSION_SOUND,
			MUTE_CREEPER_EXPLOSION_SOUND,
			MUTE_BED_EXPLOSION_SOUND,
			MUTE_RESPAWN_ANCHOR_EXPLOSION_SOUND,
			MUTE_END_CRYSTAL_EXPLOSION_SOUND,
			MUTE_WITHER_EXPLOSION_SOUND,
			MUTE_OTHER_EXPLOSION_SOUND,
			MUTE_ALL_EXPLOSION_SOUNDS,
			MUTE_TNT_PRIME_SOUND,
			MUTE_NOTE_BLOCK_SOUND,
			MUTE_PISTON_SOUND,
			MUTE_DROPPER_SOUND,
			MUTE_DISPENSER_SOUND,
			MUTE_CRAFTER_SOUND,
			MUTE_MINECART_SOUND,
			SHOW_TOGGLE_HINTS
	);

	/** 参与配置文件读写的全部选项（包括“打开配置界面”快捷键）。 */
	public static final ImmutableList<IConfigBase> CONFIG_OPTIONS = ImmutableList.<IConfigBase>builder()
			.addAll(OPTIONS)
			.add(OPEN_CONFIG_GUI)
			.build();

	/** 交给 MaLiLib 快捷键管理器统一处理的全部快捷键。 */
	public static final ImmutableList<IHotkey> ALL_HOTKEYS = ImmutableList.<IHotkey>builder()
			.addAll(OPTIONS)
			.add(OPEN_CONFIG_GUI)
			.build();

	public static void loadFromFile() {
		Path path = FabricLoader.getInstance().getConfigDir().resolve(CONFIG_FILE_NAME);
		if (!Files.exists(path) || !Files.isReadable(path)) {
			return;
		}
		JsonElement root;
		try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
			root = JsonParser.parseReader(reader);
		} catch (Exception e) {
			TntSoundMuteClient.LOGGER.warn("Failed to read config file {}", path, e);
			return;
		}
		if (root == null || !root.isJsonObject()) {
			return;
		}
		JsonObject obj = root.getAsJsonObject();
		if (obj.has(OPTIONS_KEY) && obj.get(OPTIONS_KEY).isJsonObject()) {
			ConfigUtils.readConfigBase(obj, OPTIONS_KEY, CONFIG_OPTIONS);
			migrateLegacyRedstoneMachine(obj.getAsJsonObject(OPTIONS_KEY));
		} else {
			// 兼容 1.2.x 旧版配置格式（顶层直接是布尔值）
			migrateOldFormat(obj);
		}
		if (migrateOpenConfigHotkey()) {
			saveToFile();
		}
	}

	/**
	 * 1.4.0 – 1.7.0 把“打开配置界面”的默认快捷键写成了 X + C，但本意一直是 X + N。
	 * 旧配置里存的如果正好是这组旧默认键，就自动改成 X + N 并立刻写回文件；
	 * 玩家自己改过的其他按键不受影响。
	 */
	private static boolean migrateOpenConfigHotkey() {
		String current = OPEN_CONFIG_GUI.getStringValue();
		if (current == null) {
			return false;
		}
		String normalized = current.replace(" ", "").toUpperCase(java.util.Locale.ROOT);
		if (OLD_OPEN_CONFIG_GUI_DEFAULT.equals(normalized)) {
			OPEN_CONFIG_GUI.setValueFromString(OPEN_CONFIG_GUI_DEFAULT);
			return true;
		}
		return false;
	}

	/** 1.5.0 只有一个“屏蔽红石机器声音”开关，1.6.0 拆成投掷器 / 发射器 / 合成器三个；旧开关开启时迁移为三个都开启。 */
	private static void migrateLegacyRedstoneMachine(JsonObject options) {
		JsonElement legacy = options.get("muteRedstoneMachineSound");
		if (legacy == null || !legacy.isJsonObject()) {
			return;
		}
		if (options.has("muteDropperSound") || options.has("muteDispenserSound") || options.has("muteCrafterSound")) {
			return;
		}
		JsonElement enabled = legacy.getAsJsonObject().get("enabled");
		if (enabled != null && enabled.isJsonPrimitive() && enabled.getAsJsonPrimitive().isBoolean() && enabled.getAsBoolean()) {
			MUTE_DROPPER_SOUND.setBooleanValue(true);
			MUTE_DISPENSER_SOUND.setBooleanValue(true);
			MUTE_CRAFTER_SOUND.setBooleanValue(true);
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
		Path dir = FabricLoader.getInstance().getConfigDir();
		try {
			Files.createDirectories(dir);
			JsonObject obj = new JsonObject();
			ConfigUtils.writeConfigBase(obj, OPTIONS_KEY, CONFIG_OPTIONS);
			String json = new GsonBuilder().setPrettyPrinting().create().toJson(obj);
			Files.writeString(dir.resolve(CONFIG_FILE_NAME), json, StandardCharsets.UTF_8);
		} catch (Exception e) {
			TntSoundMuteClient.LOGGER.warn("Failed to save config file", e);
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

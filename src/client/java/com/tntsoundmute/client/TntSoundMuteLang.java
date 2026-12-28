// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 轻量本地化：直接读取模组内置的语言文件（assets/tntsoundmute/lang/en_us.json、zh_cn.json），
 * 根据游戏当前语言返回对应文本（zh_* → 中文，其余 → 英文）。
 * 不依赖 Fabric API 的资源包加载，也不需要把语言文件注册进原版资源管理器。
 */
public final class TntSoundMuteLang {
	private static final Gson GSON = new Gson();
	private static final Type MAP_TYPE = new TypeToken<Map<String, String>>() {
	}.getType();
	private static final Map<String, String> EN_US = load("en_us");
	private static final Map<String, String> ZH_CN = load("zh_cn");

	private static String lastCode = "";
	private static Map<String, String> current = EN_US;

	private TntSoundMuteLang() {
	}

	private static Map<String, String> load(String code) {
		String path = "/assets/tntsoundmute/lang/" + code + ".json";
		try (InputStream in = TntSoundMuteLang.class.getResourceAsStream(path)) {
			if (in == null) {
				return Map.of();
			}
			Map<String, String> map = GSON.fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), MAP_TYPE);
			return map == null ? Map.of() : map;
		} catch (Exception e) {
			TntSoundMuteClient.LOGGER.warn("读取语言文件 {} 失败", path, e);
			return Map.of();
		}
	}

	private static Map<String, String> currentMap() {
		String code = "";
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft != null && minecraft.getLanguageManager() != null) {
			code = minecraft.getLanguageManager().getSelected();
		}
		if (code == null) {
			code = "";
		}
		if (!code.equals(lastCode)) {
			lastCode = code;
			current = code.startsWith("zh") ? ZH_CN : EN_US;
		}
		return current;
	}

	public static String raw(String key) {
		String value = currentMap().get(key);
		if (value == null) {
			value = EN_US.get(key);
		}
		return value == null ? key : value;
	}

	/** 按当前游戏语言取文本；支持 %s 占位符（参数可以是 String 或带样式的 Component）。 */
	public static MutableComponent tr(String key, Object... args) {
		String pattern = raw(key);
		if (args.length == 0 || !pattern.contains("%s")) {
			return Component.literal(pattern);
		}
		MutableComponent result = Component.empty();
		String[] parts = pattern.split("%s", -1);
		for (int i = 0; i < parts.length; i++) {
			if (!parts[i].isEmpty()) {
				result.append(Component.literal(parts[i]));
			}
			if (i < args.length) {
				Object arg = args[i];
				result.append(arg instanceof Component component ? component : Component.literal(String.valueOf(arg)));
			}
		}
		return result;
	}
}

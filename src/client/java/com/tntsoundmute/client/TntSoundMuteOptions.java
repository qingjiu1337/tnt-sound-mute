// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/**
 * 模组全部可配置选项的定义，界面与快捷键共用同一份列表。
 * 所有显示文字都通过语言文件（assets/tntsoundmute/lang）随游戏语言切换。
 */
public final class TntSoundMuteOptions {
	public static final int TAB_ALL = 0;
	public static final int TAB_EXPLOSION = 1;
	public static final int TAB_PRIME = 2;
	public static final int TAB_GENERAL = 3;
	public static final int TAB_INFO = 4;
	private static final String[] TAB_KEYS = {
			"tntsoundmute.tab.all",
			"tntsoundmute.tab.explosion",
			"tntsoundmute.tab.prime",
			"tntsoundmute.tab.general",
			"tntsoundmute.tab.info"
	};

	public static final List<Option> ALL = List.of(
			new Option("muteTntExplosionSound", TAB_EXPLOSION, true,
					() -> TntSoundMuteConfig.get().muteTntExplosionSound,
					value -> TntSoundMuteConfig.get().muteTntExplosionSound = value),
			new Option("muteAllExplosionSounds", TAB_EXPLOSION, false,
					() -> TntSoundMuteConfig.get().muteAllExplosionSounds,
					value -> TntSoundMuteConfig.get().muteAllExplosionSounds = value),
			new Option("muteTntPrimeSound", TAB_PRIME, false,
					() -> TntSoundMuteConfig.get().muteTntPrimeSound,
					value -> TntSoundMuteConfig.get().muteTntPrimeSound = value),
			new Option("showToggleHints", TAB_GENERAL, true,
					() -> TntSoundMuteConfig.get().showToggleHints,
					value -> TntSoundMuteConfig.get().showToggleHints = value)
	);

	private TntSoundMuteOptions() {
	}

	public static int tabCount() {
		return TAB_KEYS.length;
	}

	public static Component tabName(int index) {
		return TntSoundMuteLang.tr(TAB_KEYS[index]);
	}

	public static Component onOffValue(boolean value) {
		return TntSoundMuteLang.tr(value ? "tntsoundmute.value.on" : "tntsoundmute.value.off");
	}

	/** 切换选项并保存，同时在物品栏上方显示开关提示。 */
	public static void toggle(Option option) {
		option.set(!option.get());
		TntSoundMuteConfig.save();
		showHint(option);
	}

	/** 在物品栏上方显示“选项名：开启 / 关闭”的提示文字（可在配置中关闭）。 */
	public static void showHint(Option option) {
		if (!TntSoundMuteConfig.get().showToggleHints) {
			return;
		}
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft == null || minecraft.player == null) {
			return;
		}
		boolean on = option.get();
		Component state = TntSoundMuteLang.tr(on ? "tntsoundmute.state.on" : "tntsoundmute.state.off")
				.withStyle(on ? ChatFormatting.GREEN : ChatFormatting.RED);
		MutableComponent text = Component.literal("TNT Sound Mute  ")
				.withStyle(ChatFormatting.GOLD)
				.append(TntSoundMuteLang.tr("tntsoundmute.hint.toggled",
						option.nameComponent().copy().withStyle(ChatFormatting.WHITE), state));
		minecraft.player.sendOverlayMessage(text);
	}

	/** 查找绑定了指定 GLFW 按键的选项，没有则返回 null。 */
	public static Option findByHotkey(int glfwKey) {
		if (glfwKey <= 0) {
			return null;
		}
		TntSoundMuteConfig cfg = TntSoundMuteConfig.get();
		for (Option option : ALL) {
			String name = cfg.getKeybind(option.key());
			if (name.isEmpty()) {
				continue;
			}
			if (keyCode(name) == glfwKey) {
				return option;
			}
		}
		return null;
	}

	/** GLFW 按键码 -> 原版按键名（如 key.keyboard.k）。 */
	public static String keyName(int glfwKey) {
		return InputConstants.Type.KEYSYM.getOrCreate(glfwKey).getName();
	}

	/** 原版按键名 -> GLFW 按键码，解析失败返回 -1。 */
	public static int keyCode(String keyName) {
		if (keyName == null || keyName.isEmpty()) {
			return -1;
		}
		try {
			return InputConstants.getKey(keyName).getValue();
		} catch (Exception e) {
			return -1;
		}
	}

	/** 用于按钮显示：未绑定时显示灰色“无 / None”，已绑定时显示本地化按键名。 */
	public static Component keyDisplay(String keyName) {
		if (keyName == null || keyName.isEmpty()) {
			return TntSoundMuteLang.tr("tntsoundmute.keybind.none").withStyle(ChatFormatting.GRAY);
		}
		try {
			return InputConstants.getKey(keyName).getDisplayName().copy().withStyle(ChatFormatting.WHITE);
		} catch (Exception e) {
			return Component.literal(keyName);
		}
	}

	public record Option(String key, int category, boolean defaultValue,
			BooleanSupplier getter, Consumer<Boolean> setter) {
		public boolean get() {
			return getter.getAsBoolean();
		}

		public void set(boolean value) {
			setter.accept(value);
		}

		public String nameKey() {
			return "tntsoundmute.option." + key + ".name";
		}

		public String descKey() {
			return "tntsoundmute.option." + key + ".desc";
		}

		public Component nameComponent() {
			return TntSoundMuteLang.tr(nameKey());
		}

		public Component descComponent() {
			return TntSoundMuteLang.tr(descKey());
		}
	}
}

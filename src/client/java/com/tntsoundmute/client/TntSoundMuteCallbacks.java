// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import fi.dy.masa.malilib.config.IConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.hotkeys.IKeybind;
import fi.dy.masa.malilib.hotkeys.KeyAction;
import fi.dy.masa.malilib.hotkeys.KeyCallbackToggleBoolean;
import fi.dy.masa.malilib.util.InfoUtils;

/**
 * 快捷键回调：
 * 1. 开关类选项：按下绑定的快捷键时切换选项；若开启了“显示开关提示”，
 *    则在物品栏上方显示 MaLiLib 自带的“已切换 xxx 为 开启/关闭”提示；
 * 2. 打开配置界面快捷键（默认 X + C）：直接打开 TNT Sound Mute 的配置页。
 */
public class TntSoundMuteCallbacks {
	public static void init() {
		for (ConfigBooleanHotkeyed option : TntSoundMuteConfigs.OPTIONS) {
			option.getKeybind().setCallback(new ToggleCallback(option));
		}

		TntSoundMuteConfigs.OPEN_CONFIG_GUI.getKeybind().setCallback((action, keybind) -> {
			if (action == KeyAction.PRESS) {
				GuiBase.openGui(new TntSoundMuteGuiConfigs());
				return true;
			}
			return false;
		});
	}

	public static class ToggleCallback extends KeyCallbackToggleBoolean {
		public ToggleCallback(IConfigBoolean config) {
			super(config);
		}

		@Override
		public boolean onKeyAction(KeyAction action, IKeybind keybind) {
			boolean result = super.onKeyAction(action, keybind);
			if (TntSoundMuteConfigs.SHOW_TOGGLE_HINTS.getBooleanValue()) {
				InfoUtils.printBooleanConfigToggleMessage(this.config.getPrettyName(), this.config.getBooleanValue());
			}
			return result;
		}
	}
}

// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.hotkeys.IKeybindManager;
import fi.dy.masa.malilib.hotkeys.IKeybindProvider;

/**
 * 把本模组所有选项的快捷键（以及打开配置界面的快捷键）交给 MaLiLib 的快捷键管理器统一处理。
 */
public class TntSoundMuteInputHandler implements IKeybindProvider {
	private static final TntSoundMuteInputHandler INSTANCE = new TntSoundMuteInputHandler();

	public static TntSoundMuteInputHandler getInstance() {
		return INSTANCE;
	}

	@Override
	public void addKeysToMap(IKeybindManager manager) {
		for (ConfigBooleanHotkeyed option : TntSoundMuteConfigs.OPTIONS) {
			manager.addKeybindToMap(option.getKeybind());
		}
		manager.addKeybindToMap(TntSoundMuteConfigs.OPEN_CONFIG_GUI.getKeybind());
	}

	@Override
	public void addHotkeys(IKeybindManager manager) {
		manager.addHotkeysForCategory("TNT Sound Mute", "tntsoundmute.hotkeys.category", TntSoundMuteConfigs.ALL_HOTKEYS);
	}
}

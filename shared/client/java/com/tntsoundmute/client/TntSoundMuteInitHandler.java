// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import fi.dy.masa.malilib.config.ConfigManager;
import fi.dy.masa.malilib.event.InitializationHandler;
import fi.dy.masa.malilib.event.InputEventHandler;
import fi.dy.masa.malilib.gui.config.registry.ConfigScreenRegistry;
import fi.dy.masa.malilib.interfaces.IInitializationHandler;
import fi.dy.masa.malilib.registry.Registry;
import fi.dy.masa.malilib.util.data.ModInfo;

/**
 * 向 MaLiLib 注册：
 * 1. 配置读写处理器（Configs）；
 * 2. 配置界面工厂（出现在 MaLiLib 共用的模组下拉列表里）；
 * 3. 快捷键（每个选项自带的 ConfigBooleanHotkeyed 快捷键）。
 */
public class TntSoundMuteInitHandler implements IInitializationHandler {
	@Override
	public void registerModHandlers() {
		ConfigManager.getInstance().registerConfigHandler(TntSoundMuteClient.MOD_ID, new TntSoundMuteConfigs());

		Registry.CONFIG_SCREEN.registerConfigScreenFactory(
				new ModInfo(TntSoundMuteClient.MOD_ID, "TNT Sound Mute", TntSoundMuteGuiConfigs::new));

		InputEventHandler.getKeybindManager().registerKeybindProvider(TntSoundMuteInputHandler.getInstance());
		TntSoundMuteCallbacks.init();
	}
}

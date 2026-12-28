// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import fi.dy.masa.malilib.gui.GuiConfigsBase;

import java.util.List;

/**
 * 注册到 MaLiLib 配置界面注册表里的配置页；
 * 在 Tweakeroo / Litematica 等模组共用的配置界面中，通过右上角的模组下拉列表选择 "TNT Sound Mute" 进入。
 */
public class TntSoundMuteGuiConfigs extends GuiConfigsBase {
	public TntSoundMuteGuiConfigs() {
		super(10, 50, TntSoundMuteClient.MOD_ID, null, "tntsoundmute.gui.title.configs");
	}

	@Override
	public List<ConfigOptionWrapper> getConfigs() {
		return ConfigOptionWrapper.createFor(TntSoundMuteConfigs.OPTIONS);
	}
}

// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.gui.GuiConfigsBase;
import fi.dy.masa.malilib.util.StringUtils;

import java.util.List;

/**
 * 注册到 MaLiLib 配置界面注册表里的配置页；
 * 在 Tweakeroo / Litematica 等模组共用的配置界面中，通过右上角的模组下拉列表选择 "TNT Sound Mute" 进入，
 * 也可以按本模组自己的快捷键（默认 X + N）直接打开这一页。
 */
public class TntSoundMuteGuiConfigs extends GuiConfigsBase {
	public TntSoundMuteGuiConfigs() {
		super(10, 50, TntSoundMuteClient.MOD_ID, null, "tntsoundmute.gui.title.configs");
	}

	@Override
	public List<ConfigOptionWrapper> getConfigs() {
		return ImmutableList.<ConfigOptionWrapper>builder()
				.add(new ConfigOptionWrapper(StringUtils.translate("tntsoundmute.category.explosions")))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_TNT_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_CREEPER_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_BED_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_RESPAWN_ANCHOR_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_END_CRYSTAL_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_WITHER_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_OTHER_EXPLOSION_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_ALL_EXPLOSION_SOUNDS))
				.add(new ConfigOptionWrapper(StringUtils.translate("tntsoundmute.category.other_sounds")))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_TNT_PRIME_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_NOTE_BLOCK_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_PISTON_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_DROPPER_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_DISPENSER_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_CRAFTER_SOUND))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.MUTE_MINECART_SOUND))
				.add(new ConfigOptionWrapper(StringUtils.translate("tntsoundmute.category.general")))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.SHOW_TOGGLE_HINTS))
				.add(new ConfigOptionWrapper(TntSoundMuteConfigs.OPEN_CONFIG_GUI))
				.build();
	}
}

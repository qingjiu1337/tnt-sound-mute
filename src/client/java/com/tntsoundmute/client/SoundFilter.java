// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;

/**
 * 判断一个即将播放的声音是否应该被拦截。
 */
public final class SoundFilter {
	private static final String EXPLOSION_SOUND_PATH = "entity.generic.explode";
	private static final String TNT_PRIME_SOUND_PATH = "entity.tnt.primed";
	private static final String NOTE_BLOCK_PREFIX = "block.note_block.";
	private static final String PISTON_EXTEND_PATH = "block.piston.extend";
	private static final String PISTON_CONTRACT_PATH = "block.piston.contract";
	private static final String DISPENSER_PREFIX = "block.dispenser.";
	private static final String CRAFTER_PREFIX = "block.crafter.";
	private static final String MINECART_PREFIX = "entity.minecart.";

	private SoundFilter() {
	}

	public static boolean shouldMute(SoundInstance sound) {
		Identifier id = sound.getIdentifier();
		if (id == null || !"minecraft".equals(id.getNamespace())) {
			return false;
		}
		String path = id.getPath();

		if (path.startsWith(NOTE_BLOCK_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_NOTE_BLOCK_SOUND.getBooleanValue();
		}
		if (PISTON_EXTEND_PATH.equals(path) || PISTON_CONTRACT_PATH.equals(path)) {
			return TntSoundMuteConfigs.MUTE_PISTON_SOUND.getBooleanValue();
		}
		if (path.startsWith(DISPENSER_PREFIX) || path.startsWith(CRAFTER_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_REDSTONE_MACHINE_SOUND.getBooleanValue();
		}
		if (path.startsWith(MINECART_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_MINECART_SOUND.getBooleanValue();
		}
		if (TNT_PRIME_SOUND_PATH.equals(path)) {
			return TntSoundMuteConfigs.MUTE_TNT_PRIME_SOUND.getBooleanValue();
		}
		if (EXPLOSION_SOUND_PATH.equals(path)) {
			if (TntSoundMuteConfigs.MUTE_ALL_EXPLOSION_SOUNDS.getBooleanValue()) {
				return true;
			}
			return isExplosionSourceMuted(ExplosionDetector.detect(sound.getX(), sound.getY(), sound.getZ()));
		}

		return false;
	}

	private static boolean isExplosionSourceMuted(ExplosionSource source) {
		return switch (source) {
			case TNT -> TntSoundMuteConfigs.MUTE_TNT_EXPLOSION_SOUND.getBooleanValue();
			case CREEPER -> TntSoundMuteConfigs.MUTE_CREEPER_EXPLOSION_SOUND.getBooleanValue();
			case BED -> TntSoundMuteConfigs.MUTE_BED_EXPLOSION_SOUND.getBooleanValue();
			case RESPAWN_ANCHOR -> TntSoundMuteConfigs.MUTE_RESPAWN_ANCHOR_EXPLOSION_SOUND.getBooleanValue();
			case END_CRYSTAL -> TntSoundMuteConfigs.MUTE_END_CRYSTAL_EXPLOSION_SOUND.getBooleanValue();
			case WITHER -> TntSoundMuteConfigs.MUTE_WITHER_EXPLOSION_SOUND.getBooleanValue();
			case OTHER -> TntSoundMuteConfigs.MUTE_OTHER_EXPLOSION_SOUND.getBooleanValue();
		};
	}
}

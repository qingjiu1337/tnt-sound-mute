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

	private SoundFilter() {
	}

	public static boolean shouldMute(SoundInstance sound) {
		Identifier id = sound.getIdentifier();
		if (id == null || !"minecraft".equals(id.getNamespace())) {
			return false;
		}
		String path = id.getPath();
		TntSoundMuteConfig cfg = TntSoundMuteConfig.get();

		if (TNT_PRIME_SOUND_PATH.equals(path)) {
			return cfg.muteTntPrimeSound;
		}

		if (EXPLOSION_SOUND_PATH.equals(path)) {
			if (cfg.muteAllExplosionSounds) {
				return true;
			}
			if (!cfg.muteTntExplosionSound) {
				return false;
			}
			return TntDetector.isTntExplosion(sound.getX(), sound.getY(), sound.getZ());
		}

		return false;
	}
}

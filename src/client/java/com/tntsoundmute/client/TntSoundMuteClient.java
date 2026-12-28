// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TntSoundMuteClient implements ClientModInitializer {
	public static final String MOD_ID = "tntsoundmute";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		TntSoundMuteConfig cfg = TntSoundMuteConfig.get();
		LOGGER.info("TNT Sound Mute loaded (press X + N to open config screen; muteTntExplosionSound={}, muteAllExplosionSounds={}, muteTntPrimeSound={})",
				cfg.muteTntExplosionSound, cfg.muteAllExplosionSounds, cfg.muteTntPrimeSound);
	}
}

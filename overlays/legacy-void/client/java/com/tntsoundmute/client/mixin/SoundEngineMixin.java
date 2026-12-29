// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.SoundFilter;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 1.21.1 - 1.21.5 的 SoundEngine.play(SoundInstance) 返回 void，
 * 在入口处取消注入即可阻止声音开始播放。
 */
@Mixin(SoundEngine.class)
public class SoundEngineMixin {
	@Inject(
			method = "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void tntsoundmute$muteSounds(SoundInstance sound, CallbackInfo ci) {
		if (SoundFilter.shouldMute(sound)) {
			ci.cancel();
		}
	}
}

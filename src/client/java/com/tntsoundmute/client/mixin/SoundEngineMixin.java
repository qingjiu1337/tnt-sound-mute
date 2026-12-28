// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.SoundFilter;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 所有声音（包括爆炸包触发的本地爆炸声、TNT 点燃声）最终都会经过 SoundEngine.play，
 * 在这里统一拦截，直接返回 NOT_STARTED（与原版“未开始播放”的返回值一致）。
 */
@Mixin(SoundEngine.class)
public class SoundEngineMixin {
	@Inject(
			method = "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;",
			at = @At("HEAD"),
			cancellable = true
	)
	private void tntsoundmute$muteTntSounds(SoundInstance sound, CallbackInfoReturnable<SoundEngine.PlayResult> cir) {
		if (SoundFilter.shouldMute(sound)) {
			cir.setReturnValue(SoundEngine.PlayResult.NOT_STARTED);
		}
	}
}

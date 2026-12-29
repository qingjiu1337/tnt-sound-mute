// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.ExplosionSource;
import com.tntsoundmute.client.ExplosionTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.item.PrimedTnt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 客户端会在本地把 TNT 的引信倒数到 0 并自行 discard 实体（往往比服务端的爆炸包早到一两 tick），
 * 此时实体已不在客户端世界里。这里在本地引信耗尽的那一 tick 记下 TNT 的位置，供爆炸声判断使用。
 */
@Mixin(PrimedTnt.class)
public abstract class PrimedTntMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	private void tntsoundmute$rememberBeforeLocalDiscard(CallbackInfo ci) {
		PrimedTnt self = (PrimedTnt) (Object) this;
		if (self.getFuse() <= 1 && self.level() instanceof ClientLevel level) {
			ExplosionTracker.rememberEntity(level, self.position(), ExplosionSource.TNT);
		}
	}
}

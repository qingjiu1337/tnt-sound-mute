// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.TntTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 在 TNT / TNT 矿车实体从客户端世界移除前记下它的位置，供爆炸声判断兜底。
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
	@Inject(method = "removeEntity", at = @At("HEAD"))
	private void tntsoundmute$rememberRemovedTnt(int entityId, Entity.RemovalReason reason, CallbackInfo ci) {
		ClientLevel level = (ClientLevel) (Object) this;
		Entity entity = level.getEntity(entityId);
		if (entity instanceof PrimedTnt || entity instanceof MinecartTNT) {
			TntTracker.remember(level, new Vec3(entity.getX(), entity.getY(), entity.getZ()));
		}
	}
}

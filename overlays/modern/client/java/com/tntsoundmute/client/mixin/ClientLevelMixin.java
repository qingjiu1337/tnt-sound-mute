// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.ExplosionSource;
import com.tntsoundmute.client.ExplosionTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 1. 在爆炸来源实体从客户端世界移除前记下它的位置和类型，供爆炸声分类兜底；
 * 2. 在床 / 重生锚方块被移除时记下位置，因为方块更新包可能比爆炸包先到。
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
	@Inject(method = "removeEntity", at = @At("HEAD"))
	private void tntsoundmute$rememberRemovedEntity(int entityId, Entity.RemovalReason reason, CallbackInfo ci) {
		ClientLevel level = (ClientLevel) (Object) this;
		Entity entity = level.getEntity(entityId);
		if (entity == null) {
			return;
		}

		ExplosionSource source = null;
		if (entity instanceof PrimedTnt || entity instanceof MinecartTNT) {
			source = ExplosionSource.TNT;
		} else if (entity instanceof Creeper creeper) {
			if (creeper.getSwellDir() > 0 || creeper.isIgnited()) {
				source = ExplosionSource.CREEPER;
			}
		} else if (entity instanceof EndCrystal) {
			source = ExplosionSource.END_CRYSTAL;
		} else if (entity instanceof WitherBoss || entity instanceof WitherSkull) {
			source = ExplosionSource.WITHER;
		}

		if (source != null) {
			ExplosionTracker.rememberEntity(level, entity.position(), source);
		}
	}

	@Inject(method = "setServerVerifiedBlockState", at = @At("HEAD"))
	private void tntsoundmute$rememberRemovedBlock(BlockPos pos, BlockState newState, int flags, CallbackInfo ci) {
		ClientLevel level = (ClientLevel) (Object) this;
		BlockState oldState = level.getBlockState(pos);
		if (oldState.getBlock() instanceof BedBlock && !(newState.getBlock() instanceof BedBlock)) {
			ExplosionTracker.rememberBlock(level, pos, ExplosionSource.BED);
		} else if (oldState.getBlock() instanceof RespawnAnchorBlock && !(newState.getBlock() instanceof RespawnAnchorBlock)) {
			ExplosionTracker.rememberBlock(level, pos, ExplosionSource.RESPAWN_ANCHOR);
		}
	}
}

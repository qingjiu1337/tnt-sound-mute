// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * 推断一次爆炸（minecraft:entity.generic.explode）的来源。
 *
 * <p>原版 26.2 所有爆炸共用同一个音效，爆炸包也不带来源信息。这里按以下顺序判断：</p>
 * <ol>
 *     <li>爆炸点附近仍存在的爆炸实体：TNT / TNT 矿车、末影水晶、凋灵 / 凋灵头颅、正在膨胀的苦力怕；</li>
 *     <li>刚刚被移除的爆炸实体（{@link ExplosionTracker} 记录的位置）；</li>
 *     <li>刚刚被移除的床 / 重生锚方块（方块更新可能先于爆炸包到达）；</li>
 *     <li>爆炸点附近仍然存在的床 / 重生锚方块（方块更新可能晚于爆炸包到达）；</li>
 *     <li>其他情况归为 {@link ExplosionSource#OTHER}。</li>
 * </ol>
 */
public final class ExplosionDetector {
	private static final double SEARCH_RANGE = 2.5;
	private static final double WITHER_SEARCH_RANGE = 4.0;
	private static final double BLOCK_SEARCH_RANGE = 1.8;

	private ExplosionDetector() {
	}

	public static ExplosionSource detect(double x, double y, double z) {
		ClientLevel level = Minecraft.getInstance().level;
		if (level == null) {
			return ExplosionSource.OTHER;
		}

		AABB box = box(x, y, z, SEARCH_RANGE);

		if (!level.getEntitiesOfClass(PrimedTnt.class, box).isEmpty()
				|| !level.getEntitiesOfClass(MinecartTNT.class, box).isEmpty()) {
			return ExplosionSource.TNT;
		}
		if (!level.getEntitiesOfClass(EndCrystal.class, box).isEmpty()) {
			return ExplosionSource.END_CRYSTAL;
		}
		if (!level.getEntitiesOfClass(WitherBoss.class, box(x, y, z, WITHER_SEARCH_RANGE)).isEmpty()
				|| !level.getEntitiesOfClass(WitherSkull.class, box).isEmpty()) {
			return ExplosionSource.WITHER;
		}
		for (Creeper creeper : level.getEntitiesOfClass(Creeper.class, box)) {
			if (creeper.getSwellDir() > 0 || creeper.isIgnited()) {
				return ExplosionSource.CREEPER;
			}
		}
		// 恶魂火球等其他爆炸实体优先归为“其他”，避免被附近被炸掉的床 / 重生锚带偏
		if (!level.getEntitiesOfClass(LargeFireball.class, box).isEmpty()) {
			return ExplosionSource.OTHER;
		}

		ExplosionSource remembered = ExplosionTracker.findEntity(level, x, y, z, SEARCH_RANGE);
		if (remembered != null) {
			return remembered;
		}

		remembered = ExplosionTracker.findBlock(level, x, y, z, BLOCK_SEARCH_RANGE);
		if (remembered != null) {
			return remembered;
		}

		ExplosionSource nearbyBlock = findBlockAt(level, x, y, z);
		if (nearbyBlock != null) {
			return nearbyBlock;
		}

		return ExplosionSource.OTHER;
	}

	private static AABB box(double x, double y, double z, double range) {
		return new AABB(x - range, y - range, z - range, x + range, y + range, z + range);
	}

	private static ExplosionSource findBlockAt(ClientLevel level, double x, double y, double z) {
		BlockPos center = BlockPos.containing(x, y, z);
		ExplosionSource best = null;
		double bestDistSqr = BLOCK_SEARCH_RANGE * BLOCK_SEARCH_RANGE;
		for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
			BlockState state = level.getBlockState(pos);
			ExplosionSource source = null;
			if (state.getBlock() instanceof BedBlock) {
				source = ExplosionSource.BED;
			} else if (state.getBlock() instanceof RespawnAnchorBlock) {
				source = ExplosionSource.RESPAWN_ANCHOR;
			}
			if (source != null) {
				double distSqr = Vec3.atCenterOf(pos).distanceToSqr(x, y, z);
				if (distSqr <= bestDistSqr) {
					bestDistSqr = distSqr;
					best = source;
				}
			}
		}
		return best;
	}
}

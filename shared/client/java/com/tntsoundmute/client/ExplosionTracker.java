// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 记录最近从客户端世界消失的爆炸来源（实体或方块），作为爆炸声分类判断的兜底依据。
 * 例如服务端的移除包比爆炸包先到、或方块更新先于爆炸包到达时，实体 / 方块已经不在客户端世界里。
 */
public final class ExplosionTracker {
	private static final long REMEMBER_NANOS = 3_000_000_000L;
	private static final List<EntityEntry> RECENT_ENTITIES = new ArrayList<>();
	private static final List<BlockEntry> RECENT_BLOCKS = new ArrayList<>();

	private record EntityEntry(ClientLevel level, Vec3 pos, ExplosionSource source, long time) {
	}

	private record BlockEntry(ClientLevel level, BlockPos pos, ExplosionSource source, long time) {
	}

	private ExplosionTracker() {
	}

	public static synchronized void rememberEntity(ClientLevel level, Vec3 pos, ExplosionSource source) {
		prune();
		RECENT_ENTITIES.add(new EntityEntry(level, pos, source, System.nanoTime()));
	}

	public static synchronized void rememberBlock(ClientLevel level, BlockPos pos, ExplosionSource source) {
		prune();
		RECENT_BLOCKS.add(new BlockEntry(level, pos.immutable(), source, System.nanoTime()));
	}

	public static synchronized ExplosionSource findEntity(ClientLevel level, double x, double y, double z, double range) {
		prune();
		double rangeSqr = range * range;
		ExplosionSource best = null;
		double bestDistSqr = rangeSqr;
		for (EntityEntry entry : RECENT_ENTITIES) {
			if (entry.level() != level) {
				continue;
			}
			double distSqr = entry.pos().distanceToSqr(x, y, z);
			if (distSqr <= bestDistSqr) {
				bestDistSqr = distSqr;
				best = entry.source();
			}
		}
		return best;
	}

	public static synchronized ExplosionSource findBlock(ClientLevel level, double x, double y, double z, double range) {
		prune();
		double rangeSqr = range * range;
		ExplosionSource best = null;
		double bestDistSqr = rangeSqr;
		for (BlockEntry entry : RECENT_BLOCKS) {
			if (entry.level() != level) {
				continue;
			}
			double distSqr = Vec3.atCenterOf(entry.pos()).distanceToSqr(x, y, z);
			if (distSqr <= bestDistSqr) {
				bestDistSqr = distSqr;
				best = entry.source();
			}
		}
		return best;
	}

	private static void prune() {
		long now = System.nanoTime();
		Iterator<EntityEntry> entityIt = RECENT_ENTITIES.iterator();
		while (entityIt.hasNext()) {
			if (now - entityIt.next().time() > REMEMBER_NANOS) {
				entityIt.remove();
			}
		}
		Iterator<BlockEntry> blockIt = RECENT_BLOCKS.iterator();
		while (blockIt.hasNext()) {
			if (now - blockIt.next().time() > REMEMBER_NANOS) {
				blockIt.remove();
			}
		}
	}
}

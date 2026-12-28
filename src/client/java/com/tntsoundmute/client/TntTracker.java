// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 记录最近从客户端世界消失（或即将消失）的 TNT 实体的位置，作为爆炸源判断的依据。
 */
public final class TntTracker {
	private static final long REMEMBER_NANOS = 3_000_000_000L;
	private static final List<Entry> RECENT = new ArrayList<>();

	private record Entry(ClientLevel level, Vec3 pos, long time) {
	}

	private TntTracker() {
	}

	public static synchronized void remember(ClientLevel level, Vec3 pos) {
		prune();
		RECENT.add(new Entry(level, pos, System.nanoTime()));
	}

	public static synchronized boolean wasNear(ClientLevel level, double x, double y, double z, double range) {
		prune();
		double rangeSqr = range * range;
		for (Entry entry : RECENT) {
			if (entry.level() == level && entry.pos().distanceToSqr(x, y, z) <= rangeSqr) {
				return true;
			}
		}
		return false;
	}

	private static void prune() {
		long now = System.nanoTime();
		Iterator<Entry> it = RECENT.iterator();
		while (it.hasNext()) {
			if (now - it.next().time() > REMEMBER_NANOS) {
				it.remove();
			}
		}
	}
}

// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.phys.AABB;

/**
 * 判断一次爆炸是否由 TNT / TNT 矿车引起。
 *
 * <p>原版 26.2 的爆炸包（ClientboundExplodePacket）不携带爆炸源信息，且所有爆炸共用同一个音效
 * minecraft:entity.generic.explode。这里按爆炸中心坐标做三重判断：</p>
 * <ol>
 *     <li>客户端世界里爆炸点附近仍有 PrimedTnt / MinecartTNT 实体（爆炸包比实体移除包先到）；</li>
 *     <li>该实体刚在本地引信倒数到 0 而被客户端自行 discard（由 {@code PrimedTntMixin} 记录位置）；</li>
 *     <li>该实体刚被服务端的移除包移除（由 {@code ClientLevelMixin} 记录位置）。</li>
 * </ol>
 */
public final class TntDetector {
	private static final double SEARCH_RANGE = 2.5;

	private TntDetector() {
	}

	public static boolean isTntExplosion(double x, double y, double z) {
		ClientLevel level = Minecraft.getInstance().level;
		if (level == null) {
			return false;
		}

		AABB box = new AABB(
				x - SEARCH_RANGE, y - SEARCH_RANGE, z - SEARCH_RANGE,
				x + SEARCH_RANGE, y + SEARCH_RANGE, z + SEARCH_RANGE
		);

		if (!level.getEntitiesOfClass(PrimedTnt.class, box).isEmpty()) {
			return true;
		}
		if (!level.getEntitiesOfClass(MinecartTNT.class, box).isEmpty()) {
			return true;
		}
		return TntTracker.wasNear(level, x, y, z, SEARCH_RANGE);
	}
}

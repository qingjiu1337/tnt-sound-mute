// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

/**
 * 爆炸声的来源分类。原版 26.2 的爆炸包不携带来源信息，客户端只能根据爆炸点附近的实体 / 方块推断。
 */
public enum ExplosionSource {
	TNT,
	CREEPER,
	BED,
	RESPAWN_ANCHOR,
	END_CRYSTAL,
	WITHER,
	OTHER
}

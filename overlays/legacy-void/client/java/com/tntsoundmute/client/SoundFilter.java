// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DropperBlock;

/**
 * 判断一个即将播放的声音是否应该被拦截。
 */
public final class SoundFilter {
	private static final String EXPLOSION_SOUND_PATH = "entity.generic.explode";
	private static final String TNT_PRIME_SOUND_PATH = "entity.tnt.primed";
	private static final String NOTE_BLOCK_PREFIX = "block.note_block.";
	private static final String PISTON_EXTEND_PATH = "block.piston.extend";
	private static final String PISTON_CONTRACT_PATH = "block.piston.contract";
	private static final String DISPENSER_PREFIX = "block.dispenser.";
	private static final String CRAFTER_PREFIX = "block.crafter.";
	private static final String DISPENSER_LAUNCH_PATH = "block.dispenser.launch";
	private static final String MINECART_PREFIX = "entity.minecart.";

	private SoundFilter() {
	}

	public static boolean shouldMute(SoundInstance sound) {
		ResourceLocation id = sound.getLocation();
		if (id == null || !"minecraft".equals(id.getNamespace())) {
			return false;
		}
		String path = id.getPath();

		if (path.startsWith(NOTE_BLOCK_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_NOTE_BLOCK_SOUND.getBooleanValue();
		}
		if (PISTON_EXTEND_PATH.equals(path) || PISTON_CONTRACT_PATH.equals(path)) {
			return TntSoundMuteConfigs.MUTE_PISTON_SOUND.getBooleanValue();
		}
		if (path.startsWith(CRAFTER_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_CRAFTER_SOUND.getBooleanValue();
		}
		if (path.startsWith(DISPENSER_PREFIX)) {
			return isDispenserLikeSoundMuted(sound, path);
		}
		if (path.startsWith(MINECART_PREFIX)) {
			return TntSoundMuteConfigs.MUTE_MINECART_SOUND.getBooleanValue();
		}
		if (TNT_PRIME_SOUND_PATH.equals(path)) {
			return TntSoundMuteConfigs.MUTE_TNT_PRIME_SOUND.getBooleanValue();
		}
		if (EXPLOSION_SOUND_PATH.equals(path)) {
			if (TntSoundMuteConfigs.MUTE_ALL_EXPLOSION_SOUNDS.getBooleanValue()) {
				return true;
			}
			return isExplosionSourceMuted(ExplosionDetector.detect(sound.getX(), sound.getY(), sound.getZ()));
		}

		return false;
	}

	/**
	 * 投掷器和发射器共用 block.dispenser.* 音效（投掷器成功投掷也是 dispense，空投是 fail），
	 * 光靠音效 ID 分不开，所以按声音所在坐标检查方块：DropperBlock 归投掷器，DispenserBlock 归发射器。
	 * launch（发射投掷物）只有发射器会用到；方块不在时（例如 /playsound 在空地上播放）退回按开关判断。
	 */
	private static boolean isDispenserLikeSoundMuted(SoundInstance sound, String path) {
		if (DISPENSER_LAUNCH_PATH.equals(path)) {
			return TntSoundMuteConfigs.MUTE_DISPENSER_SOUND.getBooleanValue();
		}

		ClientLevel level = Minecraft.getInstance().level;
		if (level != null) {
			BlockPos pos = BlockPos.containing(sound.getX(), sound.getY(), sound.getZ());
			Block block = level.getBlockState(pos).getBlock();
			if (block instanceof DropperBlock) {
				return TntSoundMuteConfigs.MUTE_DROPPER_SOUND.getBooleanValue();
			}
			if (block instanceof DispenserBlock) {
				return TntSoundMuteConfigs.MUTE_DISPENSER_SOUND.getBooleanValue();
			}
		}

		return TntSoundMuteConfigs.MUTE_DROPPER_SOUND.getBooleanValue()
				|| TntSoundMuteConfigs.MUTE_DISPENSER_SOUND.getBooleanValue();
	}

	private static boolean isExplosionSourceMuted(ExplosionSource source) {
		return switch (source) {
			case TNT -> TntSoundMuteConfigs.MUTE_TNT_EXPLOSION_SOUND.getBooleanValue();
			case CREEPER -> TntSoundMuteConfigs.MUTE_CREEPER_EXPLOSION_SOUND.getBooleanValue();
			case BED -> TntSoundMuteConfigs.MUTE_BED_EXPLOSION_SOUND.getBooleanValue();
			case RESPAWN_ANCHOR -> TntSoundMuteConfigs.MUTE_RESPAWN_ANCHOR_EXPLOSION_SOUND.getBooleanValue();
			case END_CRYSTAL -> TntSoundMuteConfigs.MUTE_END_CRYSTAL_EXPLOSION_SOUND.getBooleanValue();
			case WITHER -> TntSoundMuteConfigs.MUTE_WITHER_EXPLOSION_SOUND.getBooleanValue();
			case OTHER -> TntSoundMuteConfigs.MUTE_OTHER_EXPLOSION_SOUND.getBooleanValue();
		};
	}
}

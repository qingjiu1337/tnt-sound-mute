// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.glfw.GLFW;

/**
 * 全局按键处理：
 * <ul>
 *     <li>X + N：打开 / 关闭配置界面（支持按住 X 再按 N，或点一下 X 后 600ms 内按 N）；</li>
 *     <li>单键快捷键：没有任何界面打开时，按下选项绑定的按键即可切换该选项。</li>
 * </ul>
 */
public final class TntSoundMuteKeyHandler {
	private static final long TAP_WINDOW_MS = 600L;
	private static long lastXPressedAt;

	private TntSoundMuteKeyHandler() {
	}

	public static void onKey(long window, int action, int key) {
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft == null || minecraft.getWindow() == null || window != minecraft.getWindow().handle()) {
			return;
		}

		long now = System.currentTimeMillis();
		if (key == GLFW.GLFW_KEY_X) {
			if (action == GLFW.GLFW_PRESS) {
				lastXPressedAt = now;
			}
			return;
		}
		if (action != GLFW.GLFW_PRESS) {
			return;
		}

		Screen current = minecraft.gui.screen();

		if (key == GLFW.GLFW_KEY_N) {
			boolean holdingX = InputConstants.isKeyDown(minecraft.getWindow(), GLFW.GLFW_KEY_X);
			boolean tappedX = lastXPressedAt != 0L && now - lastXPressedAt <= TAP_WINDOW_MS;
			if (holdingX || tappedX) {
				lastXPressedAt = 0L;
				if (current == null) {
					minecraft.gui.setScreen(new TntSoundMuteScreen());
				} else if (current instanceof TntSoundMuteScreen) {
					current.onClose();
				}
				return;
			}
		}

		// 单键快捷键：只在没有任何界面打开时响应，避免干扰聊天栏、背包等
		if (current == null) {
			TntSoundMuteOptions.Option option = TntSoundMuteOptions.findByHotkey(key);
			if (option != null) {
				TntSoundMuteOptions.toggle(option);
			}
		}
	}
}

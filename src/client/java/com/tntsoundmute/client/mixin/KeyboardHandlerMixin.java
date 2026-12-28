// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client.mixin;

import com.tntsoundmute.client.TntSoundMuteKeyHandler;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 监听原始按键事件，实现 X + N 组合键打开 / 关闭配置界面。
 */
@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin {
	@Inject(method = "keyPress(JILnet/minecraft/client/input/KeyEvent;)V", at = @At("HEAD"))
	private void tntsoundmute$onKeyPress(long window, int action, KeyEvent event, CallbackInfo ci) {
		TntSoundMuteKeyHandler.onKey(window, action, event.key());
	}
}

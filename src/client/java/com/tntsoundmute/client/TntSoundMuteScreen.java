// Copyright (c) 2026 qingjiu1337. MIT License.
package com.tntsoundmute.client;

import com.tntsoundmute.client.TntSoundMuteOptions.Option;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Tweakeroo 风格的配置界面：顶部标签页 + 每行 [选项名 / 配置键] [是/否] [快捷键] [重置]。
 * 按 X + N 打开 / 关闭，ESC 也可关闭。文字全部来自语言文件，随游戏语言自动切换中英文。
 */
public final class TntSoundMuteScreen extends Screen {
	private static final int PAD = 6;
	private static final int TAB_Y = 20;
	private static final int TAB_H = 18;
	private static final int TAB_GAP = 2;
	private static final int ROW_H = 30;
	private static final int WIDGET_H = 18;

	private static final int COLOR_TEXT = 0xFFFFFFFF;
	private static final int COLOR_TEXT_KEY = 0xFF8A8A8A;
	private static final int COLOR_TEXT_HINT = 0xFFB8B8B8;
	private static final int COLOR_ACCENT = 0xFFFFAA00;
	private static final int COLOR_PANEL = 0x70000000;
	private static final int COLOR_PANEL_BORDER = 0xFF5A5A5A;
	private static final int COLOR_ROW_A = 0x44000000;
	private static final int COLOR_ROW_B = 0x2A000000;

	private static final String VERSION = FabricLoader.getInstance().getModContainer(TntSoundMuteClient.MOD_ID)
			.map(container -> container.getMetadata().getVersion().getFriendlyString())
			.orElse("1.2.0");

	private final List<TabButton> tabButtons = new ArrayList<>();
	private final List<Row> allRows = new ArrayList<>();
	private final List<Row> visibleRows = new ArrayList<>();
	private final List<InfoLine> infoLines = new ArrayList<>();

	private int currentTab = TntSoundMuteOptions.TAB_ALL;
	private int listTop;
	private int listBottom;
	private Row listeningRow;
	private Component notice;
	private int noticeColor = 0xFFFFFF55;

	public TntSoundMuteScreen() {
		super(TntSoundMuteLang.tr("tntsoundmute.screen.title"));
	}

	@Override
	protected void init() {
		tabButtons.clear();
		allRows.clear();
		listeningRow = null;
		notice = null;

		// 顶部标签页
		int tabCount = TntSoundMuteOptions.tabCount();
		int tabW = Math.min(84, (this.width - PAD * 2 - TAB_GAP * (tabCount - 1)) / tabCount);
		for (int i = 0; i < tabCount; i++) {
			int index = i;
			int x = PAD + i * (tabW + TAB_GAP);
			Button button = Button.builder(TntSoundMuteOptions.tabName(i), b -> selectTab(index))
					.bounds(x, TAB_Y, tabW, TAB_H)
					.build();
			this.addRenderableWidget(button);
			this.tabButtons.add(new TabButton(button, x, tabW));
		}

		this.listTop = TAB_Y + TAB_H + 6;
		this.listBottom = this.height - 26;

		// 每行三个控件：[是/否] [快捷键] [重置]，全部创建，按标签页切换显隐
		boolean narrow = this.width < 360;
		int toggleW = narrow ? 44 : 54;
		int keyW = narrow ? 50 : 68;
		int resetW = narrow ? 34 : 40;
		int nameColW = Math.max(84, (int) ((this.width - PAD * 2) * 0.40));
		int toggleX = PAD + nameColW + 2;
		int keyX = toggleX + toggleW + 3;
		int resetX = keyX + keyW + 3;

		for (Option option : TntSoundMuteOptions.ALL) {
			Row row = new Row(option);
			row.toggle = Button.builder(toggleLabel(option.get()), b -> toggle(row))
					.bounds(toggleX, 0, toggleW, WIDGET_H)
					.tooltip(Tooltip.create(option.descComponent()))
					.build();
			row.keybind = Button.builder(TntSoundMuteOptions.keyDisplay(""), b -> startListening(row))
					.bounds(keyX, 0, keyW, WIDGET_H)
					.tooltip(Tooltip.create(TntSoundMuteLang.tr("tntsoundmute.tooltip.keybind")))
					.build();
			row.reset = Button.builder(TntSoundMuteLang.tr("tntsoundmute.button.reset"), b -> reset(row))
					.bounds(resetX, 0, resetW, WIDGET_H)
					.tooltip(Tooltip.create(TntSoundMuteLang.tr("tntsoundmute.tooltip.reset",
							TntSoundMuteOptions.onOffValue(option.defaultValue()))))
					.build();
			this.addRenderableWidget(row.toggle);
			this.addRenderableWidget(row.keybind);
			this.addRenderableWidget(row.reset);
			this.allRows.add(row);
		}

		// 底部按钮
		int footerY = this.height - 22;
		this.addRenderableWidget(Button.builder(TntSoundMuteLang.tr("tntsoundmute.button.resetAll"), b -> resetAll())
				.bounds(PAD, footerY, 64, WIDGET_H)
				.tooltip(Tooltip.create(TntSoundMuteLang.tr("tntsoundmute.tooltip.resetAll")))
				.build());
		this.addRenderableWidget(Button.builder(TntSoundMuteLang.tr("tntsoundmute.button.done"), b -> this.onClose())
				.bounds(this.width - PAD - 46, footerY, 46, WIDGET_H)
				.build());

		buildInfoLines();
		refreshTab();
		refreshKeyButtons();
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		// 快捷键绑定监听：下一个按下的键即绑定目标
		if (listeningRow != null) {
			Row row = listeningRow;
			int key = event.key();
			// 单独的修饰键（Shift / Ctrl / Alt / Win）忽略，继续等待
			if (key >= GLFW.GLFW_KEY_LEFT_SHIFT && key <= GLFW.GLFW_KEY_RIGHT_SUPER) {
				return true;
			}
			// X、N 保留给组合键 X + N，不绑定，继续等待其他按键
			if (key == GLFW.GLFW_KEY_X || key == GLFW.GLFW_KEY_N) {
				this.notice = TntSoundMuteLang.tr("tntsoundmute.keybind.reserved");
				this.noticeColor = 0xFFFF5555;
				return true;
			}
			listeningRow = null;
			this.notice = null;
			if (key == GLFW.GLFW_KEY_ESCAPE) {
				setKeybind(row, "");
			} else {
				setKeybind(row, TntSoundMuteOptions.keyName(key));
			}
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
		if (this.minecraft != null && this.minecraft.options.getMenuBackgroundBlurriness() >= 1) {
			graphics.blurBeforeThisStratum();
		}
		graphics.fillGradient(0, 0, this.width, this.height, 0xB8101010, 0xD8101010);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
		// 列表行背景 / 说明面板（先画，位于按钮之下）
		if (currentTab == TntSoundMuteOptions.TAB_INFO) {
			graphics.fill(PAD, listTop, this.width - PAD, listBottom, COLOR_PANEL);
			graphics.outline(PAD, listTop, this.width - PAD, listBottom, COLOR_PANEL_BORDER);
		} else {
			int index = 0;
			for (Row row : visibleRows) {
				if (row.y + ROW_H - 2 > listBottom) {
					break;
				}
				graphics.fill(PAD, row.y, this.width - PAD, row.y + ROW_H - 2, (index % 2 == 0) ? COLOR_ROW_A : COLOR_ROW_B);
				index++;
			}
		}

		// 标签页、开关、快捷键、重置、底部按钮
		super.extractRenderState(graphics, mouseX, mouseY, partialTick);

		// 标题与版本号
		graphics.text(this.font, this.title, PAD, 6, COLOR_TEXT);
		graphics.text(this.font, " - " + VERSION, PAD + this.font.width(this.title), 6, COLOR_TEXT_KEY);

		// 当前标签页高亮下划线
		if (currentTab >= 0 && currentTab < tabButtons.size()) {
			TabButton selected = tabButtons.get(currentTab);
			graphics.fill(selected.x, TAB_Y + TAB_H - 1, selected.x + selected.width, TAB_Y + TAB_H, COLOR_ACCENT);
		}

		// 行文字 / 说明文字
		if (currentTab == TntSoundMuteOptions.TAB_INFO) {
			int y = listTop + 5;
			for (InfoLine line : infoLines) {
				if (y + this.font.lineHeight > listBottom - 2) {
					break;
				}
				if (line.seq() != null) {
					graphics.text(this.font, line.seq(), PAD + 5, y, line.color());
				}
				y += this.font.lineHeight + 2;
			}
		} else {
			for (Row row : visibleRows) {
				if (row.y + ROW_H - 2 > listBottom) {
					break;
				}
				graphics.text(this.font, row.option.nameComponent(), PAD + 4, row.y + 4, COLOR_TEXT);
				graphics.text(this.font, row.option.key(), PAD + 4, row.y + 16, COLOR_TEXT_KEY);
			}
		}

		// 正在等待绑定按键时的底部提示
		if (this.notice != null) {
			graphics.centeredText(this.font, this.notice, this.width / 2, this.height - 15, this.noticeColor);
		}
	}

	private void selectTab(int index) {
		if (index == currentTab) {
			return;
		}
		if (listeningRow != null) {
			listeningRow = null;
			notice = null;
			refreshKeyButtons();
		}
		currentTab = index;
		refreshTab();
	}

	/** 按当前标签页刷新标签颜色、行显隐、行位置与开关状态。 */
	private void refreshTab() {
		for (int i = 0; i < tabButtons.size(); i++) {
			boolean selected = i == currentTab;
			tabButtons.get(i).button.setMessage(TntSoundMuteOptions.tabName(i).copy()
					.withStyle(selected ? ChatFormatting.GOLD : ChatFormatting.WHITE));
		}

		visibleRows.clear();
		int y = listTop;
		for (Row row : allRows) {
			boolean show = currentTab != TntSoundMuteOptions.TAB_INFO
					&& (currentTab == TntSoundMuteOptions.TAB_ALL || row.option.category() == currentTab);
			row.toggle.visible = show;
			row.keybind.visible = show;
			row.reset.visible = show;
			if (!show) {
				continue;
			}
			row.y = y;
			row.toggle.setY(y + 5);
			row.keybind.setY(y + 5);
			row.reset.setY(y + 5);
			row.toggle.setMessage(toggleLabel(row.option.get()));
			row.reset.active = row.option.get() != row.option.defaultValue();
			visibleRows.add(row);
			y += ROW_H;
		}
	}

	private void refreshKeyButtons() {
		TntSoundMuteConfig cfg = TntSoundMuteConfig.get();
		for (Row row : allRows) {
			if (listeningRow == row) {
				row.keybind.setMessage(TntSoundMuteLang.tr("tntsoundmute.keybind.listening").withStyle(ChatFormatting.YELLOW));
			} else {
				row.keybind.setMessage(TntSoundMuteOptions.keyDisplay(cfg.getKeybind(row.option.key())));
			}
		}
	}

	private void startListening(Row row) {
		listeningRow = row;
		notice = TntSoundMuteLang.tr("tntsoundmute.keybind.waiting");
		noticeColor = 0xFFFFFF55;
		refreshKeyButtons();
	}

	private void setKeybind(Row row, String keyName) {
		TntSoundMuteConfig cfg = TntSoundMuteConfig.get();
		if (!keyName.isEmpty()) {
			// 同一个按键只绑定一个选项
			for (Row other : allRows) {
				if (other != row && keyName.equals(cfg.getKeybind(other.option.key()))) {
					cfg.setKeybind(other.option.key(), "");
				}
			}
		}
		cfg.setKeybind(row.option.key(), keyName);
		TntSoundMuteConfig.save();
		refreshKeyButtons();
	}

	private void toggle(Row row) {
		TntSoundMuteOptions.toggle(row.option);
		row.toggle.setMessage(toggleLabel(row.option.get()));
		row.reset.active = row.option.get() != row.option.defaultValue();
	}

	private void reset(Row row) {
		row.option.set(row.option.defaultValue());
		TntSoundMuteConfig.save();
		row.toggle.setMessage(toggleLabel(row.option.get()));
		row.reset.active = false;
		TntSoundMuteOptions.showHint(row.option);
	}

	private void resetAll() {
		for (Row row : allRows) {
			row.option.set(row.option.defaultValue());
			row.toggle.setMessage(toggleLabel(row.option.get()));
			row.reset.active = false;
		}
		TntSoundMuteConfig.save();
		if (TntSoundMuteConfig.get().showToggleHints && this.minecraft != null && this.minecraft.player != null) {
			this.minecraft.player.sendOverlayMessage(
					TntSoundMuteLang.tr("tntsoundmute.hint.resetAll").withStyle(ChatFormatting.GOLD));
		}
	}

	private void buildInfoLines() {
		infoLines.clear();
		int maxWidth = Math.max(80, this.width - PAD * 2 - 10);
		addInfoLine(maxWidth, TntSoundMuteLang.tr("tntsoundmute.info.open"), COLOR_TEXT);
		addInfoLine(maxWidth, TntSoundMuteLang.tr("tntsoundmute.info.keybind"), COLOR_TEXT);
		addInfoLine(maxWidth, TntSoundMuteLang.tr("tntsoundmute.info.config"), COLOR_TEXT);
		addInfoLine(maxWidth, null, COLOR_TEXT);
		for (Option option : TntSoundMuteOptions.ALL) {
			addInfoLine(maxWidth, TntSoundMuteLang.tr("tntsoundmute.info.option",
					option.nameComponent(), option.key(), option.descComponent()), COLOR_TEXT);
		}
		addInfoLine(maxWidth, null, COLOR_TEXT);
		addInfoLine(maxWidth, TntSoundMuteLang.tr("tntsoundmute.info.footer"), COLOR_TEXT_HINT);
	}

	private void addInfoLine(int maxWidth, Component text, int color) {
		if (text == null) {
			infoLines.add(new InfoLine(null, color));
			return;
		}
		for (FormattedCharSequence sequence : this.font.split(text, maxWidth)) {
			infoLines.add(new InfoLine(sequence, color));
		}
	}

	private static MutableComponent toggleLabel(boolean value) {
		return TntSoundMuteOptions.onOffValue(value).copy()
				.withStyle(value ? ChatFormatting.GREEN : ChatFormatting.RED);
	}

	private record TabButton(Button button, int x, int width) {
	}

	private record InfoLine(FormattedCharSequence seq, int color) {
	}

	private static final class Row {
		final Option option;
		Button toggle;
		Button keybind;
		Button reset;
		int y;

		Row(Option option) {
			this.option = option;
		}
	}
}

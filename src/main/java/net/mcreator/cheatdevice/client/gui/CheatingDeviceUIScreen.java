package net.mcreator.cheatdevice.client.gui;

import net.minecraftforge.client.gui.widget.ForgeSlider;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

import net.mcreator.cheatdevice.world.inventory.CheatingDeviceUIMenu;
import net.mcreator.cheatdevice.network.CheatingDeviceUIButtonMessage;
import net.mcreator.cheatdevice.init.CheatDeviceModScreens;
import net.mcreator.cheatdevice.CheatDeviceMod;

import com.mojang.blaze3d.systems.RenderSystem;

public class CheatingDeviceUIScreen extends AbstractContainerScreen<CheatingDeviceUIMenu> implements CheatDeviceModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private EditBox GameruleInput;
	private EditBox IntegerGamerule;
	private EditBox XInput;
	private EditBox YInput;
	private EditBox ZInput;
	private EditBox XPInput;
	private Checkbox CheckGamerule;
	private Button button_yes;
	private Button button_set_gamerule;
	private Button button_day;
	private Button button_noon;
	private Button button_night;
	private Button button_tp;
	private Button button_1_hp_damage;
	private Button button_give_xp;
	private static final ResourceLocation BACKGROUND = new ResourceLocation("cheat_device:textures/screens/cheating_device_ui.png");
	private ForgeSlider Gamemode;

	public CheatingDeviceUIScreen(CheatingDeviceUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 332;
		this.imageHeight = 195;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("GameruleInput"))
				GameruleInput.setValue(stringState);
			else if (name.equals("IntegerGamerule"))
				IntegerGamerule.setValue(stringState);
			else if (name.equals("XInput"))
				XInput.setValue(stringState);
			else if (name.equals("YInput"))
				YInput.setValue(stringState);
			else if (name.equals("ZInput"))
				ZInput.setValue(stringState);
			else if (name.equals("XPInput"))
				XPInput.setValue(stringState);
		}
		if (elementType == 1 && elementState instanceof Boolean logicState) {
			if (name.equals("CheckGamerule")) {
				if (CheckGamerule.selected() != logicState)
					CheckGamerule.onPress();
			}
		}
		if (elementType == 2 && elementState instanceof Number n) {
			if (name.equals("Gamemode"))
				Gamemode.setValue(n.doubleValue());
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		GameruleInput.render(guiGraphics, mouseX, mouseY, partialTicks);
		IntegerGamerule.render(guiGraphics, mouseX, mouseY, partialTicks);
		XInput.render(guiGraphics, mouseX, mouseY, partialTicks);
		YInput.render(guiGraphics, mouseX, mouseY, partialTicks);
		ZInput.render(guiGraphics, mouseX, mouseY, partialTicks);
		XPInput.render(guiGraphics, mouseX, mouseY, partialTicks);
		boolean customTooltipShown = false;
		if (mouseX > leftPos + 54 && mouseX < leftPos + 78 && mouseY > topPos + 44 && mouseY < topPos + 68) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_0_survival_1_creative_2"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 122 && mouseX < leftPos + 146 && mouseY > topPos + 145 && mouseY < topPos + 169) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_insert_a_gamerule_then_set_it_t"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 181 && mouseX < leftPos + 205 && mouseY > topPos + 19 && mouseY < topPos + 43) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_set_the_world_to_a_specific_time"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 303 && mouseX < leftPos + 327 && mouseY > topPos + 108 && mouseY < topPos + 132) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_teleport_to_certain_coordinates"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 151 && mouseX < leftPos + 175 && mouseY > topPos + 76 && mouseY < topPos + 100) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_damages_yourself_by_1"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (mouseX > leftPos + 295 && mouseX < leftPos + 317 && mouseY > topPos + 3 && mouseY < topPos + 20) {
			guiGraphics.renderTooltip(font, Component.translatable("gui.cheat_device.cheating_device_ui.tooltip_gives_yourself_xp"), mouseX, mouseY);
			customTooltipShown = true;
		}
		if (!customTooltipShown)
			this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (GameruleInput.isFocused())
			return GameruleInput.keyPressed(key, b, c);
		if (IntegerGamerule.isFocused())
			return IntegerGamerule.keyPressed(key, b, c);
		if (XInput.isFocused())
			return XInput.keyPressed(key, b, c);
		if (YInput.isFocused())
			return YInput.keyPressed(key, b, c);
		if (ZInput.isFocused())
			return ZInput.keyPressed(key, b, c);
		if (XPInput.isFocused())
			return XPInput.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
		return (this.getFocused() != null && this.isDragging() && button == 0) ? this.getFocused().mouseDragged(mouseX, mouseY, button, dragX, dragY) : super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String GameruleInputValue = GameruleInput.getValue();
		String IntegerGameruleValue = IntegerGamerule.getValue();
		String XInputValue = XInput.getValue();
		String YInputValue = YInput.getValue();
		String ZInputValue = ZInput.getValue();
		String XPInputValue = XPInput.getValue();
		super.resize(minecraft, width, height);
		GameruleInput.setValue(GameruleInputValue);
		IntegerGamerule.setValue(IntegerGameruleValue);
		XInput.setValue(XInputValue);
		YInput.setValue(YInputValue);
		ZInput.setValue(ZInputValue);
		XPInput.setValue(XPInputValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_cheating_device"), 6, 7, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_ganenide"), 12, 28, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty"), 62, 51, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_gamerule"), 5, 105, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty1"), 131, 151, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_set_time_to"), 119, 30, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_tp_to"), 226, 77, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty2"), 190, 25, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty3"), 312, 115, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty4"), 161, 84, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_give_xp"), 251, 7, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.cheat_device.cheating_device_ui.label_empty5"), 302, 6, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		GameruleInput = new EditBox(this.font, this.leftPos + 5, this.topPos + 121, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.GameruleInput"));
		GameruleInput.setMaxLength(8192);
		GameruleInput.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "GameruleInput", content, false);
		});
		this.addWidget(this.GameruleInput);
		IntegerGamerule = new EditBox(this.font, this.leftPos + 25, this.topPos + 171, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.IntegerGamerule"));
		IntegerGamerule.setMaxLength(8192);
		IntegerGamerule.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "IntegerGamerule", content, false);
		});
		IntegerGamerule.setHint(Component.translatable("gui.cheat_device.cheating_device_ui.IntegerGamerule"));
		this.addWidget(this.IntegerGamerule);
		XInput = new EditBox(this.font, this.leftPos + 181, this.topPos + 90, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.XInput"));
		XInput.setMaxLength(8192);
		XInput.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "XInput", content, false);
		});
		XInput.setHint(Component.translatable("gui.cheat_device.cheating_device_ui.XInput"));
		this.addWidget(this.XInput);
		YInput = new EditBox(this.font, this.leftPos + 181, this.topPos + 112, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.YInput"));
		YInput.setMaxLength(8192);
		YInput.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "YInput", content, false);
		});
		YInput.setHint(Component.translatable("gui.cheat_device.cheating_device_ui.YInput"));
		this.addWidget(this.YInput);
		ZInput = new EditBox(this.font, this.leftPos + 181, this.topPos + 134, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.ZInput"));
		ZInput.setMaxLength(8192);
		ZInput.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "ZInput", content, false);
		});
		ZInput.setHint(Component.translatable("gui.cheat_device.cheating_device_ui.ZInput"));
		this.addWidget(this.ZInput);
		XPInput = new EditBox(this.font, this.leftPos + 207, this.topPos + 22, 120, 20, Component.translatable("gui.cheat_device.cheating_device_ui.XPInput"));
		XPInput.setMaxLength(8192);
		XPInput.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "XPInput", content, false);
		});
		XPInput.setHint(Component.translatable("gui.cheat_device.cheating_device_ui.XPInput"));
		this.addWidget(this.XPInput);
		button_yes = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_yes"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(0, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 11, this.topPos + 70, 40, 20).build();
		this.addRenderableWidget(button_yes);
		button_set_gamerule = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_set_gamerule"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(1, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 34, this.topPos + 145, 85, 20).build();
		this.addRenderableWidget(button_set_gamerule);
		button_day = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_day"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(2, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 90, this.topPos + 46, 40, 20).build();
		this.addRenderableWidget(button_day);
		button_noon = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_noon"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(3, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 132, this.topPos + 46, 45, 20).build();
		this.addRenderableWidget(button_noon);
		button_night = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_night"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(4, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 179, this.topPos + 46, 50, 20).build();
		this.addRenderableWidget(button_night);
		button_tp = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_tp"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(5, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 222, this.topPos + 157, 35, 20).build();
		this.addRenderableWidget(button_tp);
		button_1_hp_damage = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_1_hp_damage"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(6, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 68, this.topPos + 78, 80, 20).build();
		this.addRenderableWidget(button_1_hp_damage);
		button_give_xp = Button.builder(Component.translatable("gui.cheat_device.cheating_device_ui.button_give_xp"), e -> {
			int x = CheatingDeviceUIScreen.this.x;
			int y = CheatingDeviceUIScreen.this.y;
			if (true) {
				CheatDeviceMod.PACKET_HANDLER.sendToServer(new CheatingDeviceUIButtonMessage(7, x, y, z));
				CheatingDeviceUIButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 242, this.topPos + 44, 60, 20).build();
		this.addRenderableWidget(button_give_xp);
		CheckGamerule = new Checkbox(this.leftPos + 128, this.topPos + 121, 20, 20, Component.translatable("gui.cheat_device.cheating_device_ui.CheckGamerule"), false) {
			@Override
			public void onPress() {
				super.onPress();
				if (!menuStateUpdateActive)
					menu.sendMenuStateUpdate(entity, 1, "CheckGamerule", this.selected(), false);
			}
		};
		this.addRenderableWidget(CheckGamerule);
		Gamemode = new ForgeSlider(this.leftPos + 12, this.topPos + 46, 40, 20, Component.translatable("gui.cheat_device.cheating_device_ui.Gamemode_prefix"), Component.translatable("gui.cheat_device.cheating_device_ui.Gamemode_suffix"), 0, 3, 1, 1,
				0, true) {
			@Override
			protected void applyValue() {
				if (!menuStateUpdateActive)
					menu.sendMenuStateUpdate(entity, 2, "Gamemode", this.getValue(), false);
			}
		};
		this.addRenderableWidget(Gamemode);
		if (!menuStateUpdateActive)
			menu.sendMenuStateUpdate(entity, 2, "Gamemode", Gamemode.getValue(), false);
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		GameruleInput.tick();
		IntegerGamerule.tick();
		XInput.tick();
		YInput.tick();
		ZInput.tick();
		XPInput.tick();
	}
}
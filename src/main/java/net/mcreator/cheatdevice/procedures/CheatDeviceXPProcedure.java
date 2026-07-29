package net.mcreator.cheatdevice.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.cheatdevice.init.CheatDeviceModMenus;

public class CheatDeviceXPProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player)
			_player.giveExperiencePoints((int) new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "XPInput", "") : ""));
	}
}
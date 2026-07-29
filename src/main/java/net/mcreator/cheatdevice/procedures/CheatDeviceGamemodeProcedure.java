package net.mcreator.cheatdevice.procedures;

import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.cheatdevice.init.CheatDeviceModMenus;

public class CheatDeviceGamemodeProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		Entity player = null;
		if (((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "Gamemode", 0.0) : 0.0) == 0) {
			if (entity instanceof ServerPlayer _player)
				_player.setGameMode(GameType.SURVIVAL);
		} else if (((entity instanceof Player _entity2 && _entity2.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(2, "Gamemode", 0.0) : 0.0) == 1) {
			if (entity instanceof ServerPlayer _player)
				_player.setGameMode(GameType.CREATIVE);
		} else if (((entity instanceof Player _entity4 && _entity4.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu4) ? _menu4.getMenuState(2, "Gamemode", 0.0) : 0.0) == 2) {
			if (entity instanceof ServerPlayer _player)
				_player.setGameMode(GameType.ADVENTURE);
		} else if (((entity instanceof Player _entity6 && _entity6.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu6) ? _menu6.getMenuState(2, "Gamemode", 0.0) : 0.0) == 3) {
			if (entity instanceof ServerPlayer _player)
				_player.setGameMode(GameType.SPECTATOR);
		}
	}
}
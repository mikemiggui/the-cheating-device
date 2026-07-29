package net.mcreator.cheatdevice.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.cheatdevice.init.CheatDeviceModMenus;

public class CheatDeviceTPProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			Entity _ent = entity;
			double _tx = new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "XInput", "") : "");
			double _ty = new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity1 && _entity1.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu1) ? _menu1.getMenuState(0, "YInput", "") : "");
			double _tz = new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity2 && _entity2.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "ZInput", "") : "");
			_ent.teleportTo(_tx, _ty, _tz);
			if (_ent instanceof ServerPlayer _serverPlayer)
				_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
		}
	}
}
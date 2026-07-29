package net.mcreator.cheatdevice.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.cheatdevice.init.CheatDeviceModMenus;

public class CheatDeviceGameruleProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "GameruleInput", "") : "").equals("commandModificationBlockLimit")
				|| ((entity instanceof Player _entity1 && _entity1.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu1) ? _menu1.getMenuState(0, "GameruleInput", "") : "").equals("randomTickSpeed")
				|| ((entity instanceof Player _entity2 && _entity2.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "GameruleInput", "") : "").equals("spawnRadius")
				|| ((entity instanceof Player _entity3 && _entity3.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu3) ? _menu3.getMenuState(0, "GameruleInput", "") : "").equals("maxEntityCramming")
				|| ((entity instanceof Player _entity4 && _entity4.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu4) ? _menu4.getMenuState(0, "GameruleInput", "") : "").equals("playersSleepingPercentage")
				|| ((entity instanceof Player _entity5 && _entity5.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu5) ? _menu5.getMenuState(0, "GameruleInput", "") : "").equals("maxCommandChainLength")
				|| ((entity instanceof Player _entity6 && _entity6.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu6) ? _menu6.getMenuState(0, "GameruleInput", "") : "").equals("snowAccumulationHeight"))) {
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
						("gamerule " + ((entity instanceof Player _entity7 && _entity7.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu7) ? _menu7.getMenuState(0, "GameruleInput", "") : "") + " "
								+ ((entity instanceof Player _entity8 && _entity8.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu8) && _menu8.getMenuState(1, "CheckGamerule", false))));
		} else {
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
						("gamerule " + ((entity instanceof Player _entity10 && _entity10.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu10) ? _menu10.getMenuState(0, "GameruleInput", "") : "") + " "
								+ ((entity instanceof Player _entity11 && _entity11.containerMenu instanceof CheatDeviceModMenus.MenuAccessor _menu11) ? _menu11.getMenuState(0, "IntegerGamerule", "") : "")));
		}
	}
}
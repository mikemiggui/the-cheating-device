package net.mcreator.cheatdevice.network;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.cheatdevice.procedures.*;
import net.mcreator.cheatdevice.CheatDeviceMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public record CheatingDeviceUIButtonMessage(int buttonID, int x, int y, int z) {
	public CheatingDeviceUIButtonMessage(FriendlyByteBuf buffer) {
		this(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt());
	}

	public static void buffer(CheatingDeviceUIButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(CheatingDeviceUIButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> handleButtonAction(context.getSender(), message.buttonID, message.x, message.y, message.z));
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 0) {

			CheatDeviceGamemodeProcedure.execute(entity);
		}
		if (buttonID == 1) {

			CheatDeviceGameruleProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			CheatDeviceDayProcedure.execute(world);
		}
		if (buttonID == 3) {

			CheatDeviceNoonProcedure.execute(world);
		}
		if (buttonID == 4) {

			CheatDeviceNightProcedure.execute(world);
		}
		if (buttonID == 5) {

			CheatDeviceTPProcedure.execute(entity);
		}
		if (buttonID == 6) {

			CheatDeviceDamageProcedure.execute(world, entity);
		}
		if (buttonID == 7) {

			CheatDeviceXPProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CheatDeviceMod.addNetworkMessage(CheatingDeviceUIButtonMessage.class, CheatingDeviceUIButtonMessage::buffer, CheatingDeviceUIButtonMessage::new, CheatingDeviceUIButtonMessage::handler);
	}
}
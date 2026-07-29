/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cheatdevice.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.mcreator.cheatdevice.item.CheatingDeviceItem;
import net.mcreator.cheatdevice.CheatDeviceMod;

public class CheatDeviceModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, CheatDeviceMod.MODID);
	public static final RegistryObject<Item> CHEATING_DEVICE;
	static {
		CHEATING_DEVICE = REGISTRY.register("cheating_device", CheatingDeviceItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cheatdevice.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.cheatdevice.CheatDeviceMod;

public class CheatDeviceModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CheatDeviceMod.MODID);
	public static final RegistryObject<CreativeModeTab> CHEATING_DEVICE_TAB = REGISTRY.register("cheating_device_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.cheat_device.cheating_device_tab")).icon(() -> new ItemStack(CheatDeviceModItems.CHEATING_DEVICE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(CheatDeviceModItems.CHEATING_DEVICE.get());
			}).build());
}
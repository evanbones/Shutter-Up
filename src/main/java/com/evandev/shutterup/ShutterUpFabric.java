package com.evandev.shutterup;

//? if fabric {
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
//? if >=26.1 {
//import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//?} else
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class ShutterUpFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ModRegistry.BLOCKS.forEach((name, blockSupplier) -> Registry.register(BuiltInRegistries.BLOCK, Constants.id(name), blockSupplier.get()));

        ModRegistry.ITEMS.forEach((name, itemSupplier) -> Registry.register(BuiltInRegistries.ITEM, Constants.id(name), itemSupplier.get()));

        ModSounds.SOUNDS.forEach((name, sound) -> Registry.register(BuiltInRegistries.SOUND_EVENT, Constants.id(name), sound));
        ModSounds.init();

        UseBlockCallback.EVENT.register(CommonClass::onRightClickBlock);

        //? if >=26.1 {
        //CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> ModRegistry.ITEMS.forEach((name, itemSupplier) -> content.accept(itemSupplier.get())));
        //?} else
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(content -> ModRegistry.ITEMS.forEach((name, itemSupplier) -> content.accept(itemSupplier.get())));

        registerWeathering();

        CommonClass.init();
    }

    public void registerWeathering() {
        registerNextStage(ModRegistry.COPPER_SHUTTER, ModRegistry.EXPOSED_COPPER_SHUTTER);
        registerNextStage(ModRegistry.EXPOSED_COPPER_SHUTTER, ModRegistry.WEATHERED_COPPER_SHUTTER);
        registerNextStage(ModRegistry.WEATHERED_COPPER_SHUTTER, ModRegistry.OXIDIZED_COPPER_SHUTTER);

        registerWaxable(ModRegistry.COPPER_SHUTTER, ModRegistry.WAXED_COPPER_SHUTTER);
        registerWaxable(ModRegistry.EXPOSED_COPPER_SHUTTER, ModRegistry.WAXED_EXPOSED_COPPER_SHUTTER);
        registerWaxable(ModRegistry.WEATHERED_COPPER_SHUTTER, ModRegistry.WAXED_WEATHERED_COPPER_SHUTTER);
        registerWaxable(ModRegistry.OXIDIZED_COPPER_SHUTTER, ModRegistry.WAXED_OXIDIZED_COPPER_SHUTTER);
    }

    private static void registerNextStage(Supplier<Block> from, Supplier<Block> to) {
        //? if >=26.1 {
        //OxidizableBlocksRegistry.registerNextStage(from.get(), to.get());
        //?} else
        OxidizableBlocksRegistry.registerOxidizableBlockPair(from.get(), to.get());
    }

    private static void registerWaxable(Supplier<Block> unwaxed, Supplier<Block> waxed) {
        //? if >=26.1 {
        //OxidizableBlocksRegistry.registerWaxable(unwaxed.get(), waxed.get());
        //?} else
        OxidizableBlocksRegistry.registerWaxableBlockPair(unwaxed.get(), waxed.get());
    }
}
//?}

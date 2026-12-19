package com.evandev.shutterup.datagen;

//? if fabric {
import com.evandev.shutterup.ModRegistry;
import com.evandev.shutterup.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
//? if >=26.1 {
/*import com.evandev.shutterup.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
*///?}
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        //? if >=26.1 {
        /*var axeBuilder = builder(BlockTags.MINEABLE_WITH_AXE);
        var pickaxeBuilder = builder(BlockTags.MINEABLE_WITH_PICKAXE);

        var needsStoneToolBuilder = builder(BlockTags.NEEDS_STONE_TOOL);
        var incorrectGoldBuilder = builder(BlockTags.INCORRECT_FOR_GOLD_TOOL);
        var incorrectWoodenBuilder = builder(BlockTags.INCORRECT_FOR_WOODEN_TOOL);

        var shuttersBuilder = builder(ModTags.Blocks.SHUTTERS).addTag(ModTags.Blocks.WOODEN_SHUTTERS);
        var woodenShuttersBuilder = builder(ModTags.Blocks.WOODEN_SHUTTERS);
        *///?} else {
        FabricTagBuilder axeBuilder = getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE);
        FabricTagBuilder pickaxeBuilder = getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE);

        FabricTagBuilder needsStoneToolBuilder = getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL);
        //? if >=1.21 {
        FabricTagBuilder incorrectGoldBuilder = getOrCreateTagBuilder(BlockTags.INCORRECT_FOR_GOLD_TOOL);
        FabricTagBuilder incorrectWoodenBuilder = getOrCreateTagBuilder(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
        //?}

        FabricTagBuilder shuttersBuilder = getOrCreateTagBuilder(ModTags.Blocks.SHUTTERS).addTag(ModTags.Blocks.WOODEN_SHUTTERS);
        FabricTagBuilder woodenShuttersBuilder = getOrCreateTagBuilder(ModTags.Blocks.WOODEN_SHUTTERS);
        //?}

        ModRegistry.BLOCKS.forEach((name, blockSupplier) -> {
            //? if >=26.1 {
            //ResourceKey<Block> block = ResourceKey.create(Registries.BLOCK, Constants.id(name));
            //?} else
            Block block = blockSupplier.get();
            if (name.contains("iron") || name.contains("copper")) {
                pickaxeBuilder.add(block);

                needsStoneToolBuilder.add(block);
                //? if >=1.21 {
                incorrectGoldBuilder.add(block);
                incorrectWoodenBuilder.add(block);
                //?}

                shuttersBuilder.add(block);
            } else {
                axeBuilder.add(block);

                woodenShuttersBuilder.add(block);
            }
        });

        //? if >=26.1 {
        /*builder(ModTags.Blocks.SABLE_QUARTER_VOLUME).addTag(ModTags.Blocks.SHUTTERS);
        builder(ModTags.Blocks.SABLE_SUPER_LIGHT).addTag(ModTags.Blocks.SHUTTERS);
        *///?} else {
        getOrCreateTagBuilder(ModTags.Blocks.SABLE_QUARTER_VOLUME).addTag(ModTags.Blocks.SHUTTERS);
        getOrCreateTagBuilder(ModTags.Blocks.SABLE_SUPER_LIGHT).addTag(ModTags.Blocks.SHUTTERS);
        //?}
    }
}
//?}

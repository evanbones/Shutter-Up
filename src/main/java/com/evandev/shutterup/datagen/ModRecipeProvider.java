package com.evandev.shutterup.datagen;

//? if fabric {
import com.evandev.shutterup.Constants;
import com.evandev.shutterup.ModRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
//? if >=1.21 {
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
//?} else
//import net.minecraft.data.recipes.FinishedRecipe;
//? if >=26.1 {
//import net.minecraft.data.recipes.RecipeProvider;
//?} else {
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
//?}
//? if >=26.3 {
/*import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
*///?}
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

//? if >=1.21 {
import java.util.concurrent.CompletableFuture;
//?} else
//import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    //? if >=26.1 {
    /*public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    //? if >=26.3 {
    /^protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
    ^///?} else {
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput exporter) {
        return new RecipeProvider(registries, exporter) {
    //?}
            @Override
            public void buildRecipes() {
                ModRegistry.ITEMS.forEach((name, itemSupplier) -> {
                    if (name.contains("waxed_")) {
                        Item unwaxedItem = ModRegistry.ITEMS.get(name.replace("waxed_", "")).get();
                        shapeless(RecipeCategory.DECORATIONS, itemSupplier.get())
                                .requires(unwaxedItem)
                                .requires(Items.HONEYCOMB)
                                .unlockedBy("has_honeycomb", has(Items.HONEYCOMB))
                                .save(output);
                    } else if (name.equals("iron_shutter")) {
                        shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 2)
                                .pattern("P P")
                                .define('P', Items.IRON_INGOT)
                                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                                .save(output);
                    } else if (name.equals("copper_shutter")) {
                        shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 2)
                                .pattern("P P")
                                .define('P', Items.COPPER_INGOT)
                                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                                .save(output);
                    } else {
                        Item plankItem = BuiltInRegistries.ITEM.getValue(Constants.location("minecraft", name.replace("_shutter", "_planks")));

                        if (plankItem != Items.AIR) {
                            shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 4)
                                    .pattern("P P")
                                    .pattern("P P")
                                    .define('P', plankItem)
                                    .unlockedBy("has_planks", has(plankItem))
                                    .save(output);
                        }
                    }
                });
            }
        };
    }

    @Override
    public String getName() {
        return "ShutterUp Recipes";
    }
    *///?} else if >=1.21 {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
    //?} else {
    /*public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {
    *///?}
    //? if <26.1 {
        ModRegistry.ITEMS.forEach((name, itemSupplier) -> {
            if (name.contains("waxed_")) {
                String unwaxedName = name.replace("waxed_", "");
                Item unwaxedItem = ModRegistry.ITEMS.get(unwaxedName).get();
                ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, itemSupplier.get())
                        .requires(unwaxedItem)
                        .requires(Items.HONEYCOMB)
                        .unlockedBy("has_honeycomb", has(Items.HONEYCOMB))
                        .save(exporter);
            } else if (name.equals("iron_shutter")) {
                ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 2)
                        .pattern("P P")
                        .define('P', Items.IRON_INGOT)
                        .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                        .save(exporter);
            } else if (name.equals("copper_shutter")) {
                Item ingot = Items.COPPER_INGOT;

                ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 2)
                        .pattern("P P")
                        .define('P', ingot)
                        .unlockedBy("has_copper_ingot", has(ingot))
                        .save(exporter);
            } else {
                String plankName = name.replace("_shutter", "_planks");
                Item plankItem = BuiltInRegistries.ITEM.get(Constants.location("minecraft", plankName));

                if (plankItem != Items.AIR) {
                    ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, itemSupplier.get(), 4)
                            .pattern("P P")
                            .pattern("P P")
                            .define('P', plankItem)
                            .unlockedBy("has_planks", has(plankItem))
                            .save(exporter);
                }
            }
        });
    }
    //?}
}
//?}

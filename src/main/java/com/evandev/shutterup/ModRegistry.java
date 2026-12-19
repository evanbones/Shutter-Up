package com.evandev.shutterup;

import com.evandev.shutterup.block.ShutterBlock;
import com.evandev.shutterup.block.WeatheringShutterBlock;
//? if >=26.1 {
/*import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
*///?}
//? if <1.21 {
//import net.minecraft.sounds.SoundEvents;
//?}
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
//? if <1.21 {
//import net.minecraft.world.level.block.SoundType;
//?}
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModRegistry {
    public static final Map<String, Supplier<Block>> BLOCKS = new LinkedHashMap<>();
    public static final Map<String, Supplier<Item>> ITEMS = new LinkedHashMap<>();

    //? if >=1.21 {
    public static final BlockSetType COPPER = BlockSetType.COPPER;
    //?} else
    //public static final BlockSetType COPPER = new BlockSetType("shutterup:copper", true, SoundType.COPPER, SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON);

    //? if >=26.4 {
    //private static final BlockSetType ACACIA = BlockSetType.DEFAULT_WOOD, BIRCH = ACACIA, DARK_OAK = ACACIA, JUNGLE = ACACIA, MANGROVE = ACACIA, OAK = ACACIA, SPRUCE = ACACIA;
    //?} else
    private static final BlockSetType ACACIA = BlockSetType.ACACIA, BIRCH = BlockSetType.BIRCH, DARK_OAK = BlockSetType.DARK_OAK, JUNGLE = BlockSetType.JUNGLE, MANGROVE = BlockSetType.MANGROVE, OAK = BlockSetType.OAK, SPRUCE = BlockSetType.SPRUCE;
    //? if >=26.4 {
    //private static final BlockSetType PALE_OAK = ACACIA, POPLAR = ACACIA;
    //?} else if >=26.3 {
    //private static final BlockSetType PALE_OAK = BlockSetType.PALE_OAK, POPLAR = BlockSetType.POPLAR;
    //?} else if >=26.1 {
    //private static final BlockSetType PALE_OAK = BlockSetType.PALE_OAK;
    //?}

    public static final Supplier<Block> ACACIA_SHUTTER = registerBlock("acacia_shutter", ACACIA, Blocks.ACACIA_TRAPDOOR);
    public static final Supplier<Block> BAMBOO_SHUTTER = registerBlock("bamboo_shutter", BlockSetType.BAMBOO, Blocks.BAMBOO_TRAPDOOR);
    public static final Supplier<Block> BIRCH_SHUTTER = registerBlock("birch_shutter", BIRCH, Blocks.BIRCH_TRAPDOOR);
    public static final Supplier<Block> CHERRY_SHUTTER = registerBlock("cherry_shutter", BlockSetType.CHERRY, Blocks.CHERRY_TRAPDOOR);
    public static final Supplier<Block> CRIMSON_SHUTTER = registerBlock("crimson_shutter", BlockSetType.CRIMSON, Blocks.CRIMSON_TRAPDOOR);
    public static final Supplier<Block> DARK_OAK_SHUTTER = registerBlock("dark_oak_shutter", DARK_OAK, Blocks.DARK_OAK_TRAPDOOR);
    public static final Supplier<Block> JUNGLE_SHUTTER = registerBlock("jungle_shutter", JUNGLE, Blocks.JUNGLE_TRAPDOOR);
    public static final Supplier<Block> MANGROVE_SHUTTER = registerBlock("mangrove_shutter", MANGROVE, Blocks.MANGROVE_TRAPDOOR);
    public static final Supplier<Block> OAK_SHUTTER = registerBlock("oak_shutter", OAK, Blocks.OAK_TRAPDOOR);
    //? if >=26.1
    //public static final Supplier<Block> PALE_OAK_SHUTTER = registerBlock("pale_oak_shutter", PALE_OAK, Blocks.PALE_OAK_TRAPDOOR);
    //? if >=26.3
    //public static final Supplier<Block> POPLAR_SHUTTER = registerBlock("poplar_shutter", POPLAR, Blocks.POPLAR_TRAPDOOR);
    public static final Supplier<Block> SPRUCE_SHUTTER = registerBlock("spruce_shutter", SPRUCE, Blocks.SPRUCE_TRAPDOOR);
    public static final Supplier<Block> WARPED_SHUTTER = registerBlock("warped_shutter", BlockSetType.WARPED, Blocks.WARPED_TRAPDOOR);

    public static final Supplier<Block> IRON_SHUTTER = registerBlock("iron_shutter", BlockSetType.IRON, Blocks.IRON_TRAPDOOR);

    public static final Supplier<Block> COPPER_SHUTTER = registerCopperBlock("copper_shutter", WeatheringCopper.WeatherState.UNAFFECTED, false);
    public static final Supplier<Block> EXPOSED_COPPER_SHUTTER = registerCopperBlock("exposed_copper_shutter", WeatheringCopper.WeatherState.EXPOSED, false);
    public static final Supplier<Block> WEATHERED_COPPER_SHUTTER = registerCopperBlock("weathered_copper_shutter", WeatheringCopper.WeatherState.WEATHERED, false);
    public static final Supplier<Block> OXIDIZED_COPPER_SHUTTER = registerCopperBlock("oxidized_copper_shutter", WeatheringCopper.WeatherState.OXIDIZED, false);

    public static final Supplier<Block> WAXED_COPPER_SHUTTER = registerCopperBlock("waxed_copper_shutter", WeatheringCopper.WeatherState.UNAFFECTED, true);
    public static final Supplier<Block> WAXED_EXPOSED_COPPER_SHUTTER = registerCopperBlock("waxed_exposed_copper_shutter", WeatheringCopper.WeatherState.EXPOSED, true);
    public static final Supplier<Block> WAXED_WEATHERED_COPPER_SHUTTER = registerCopperBlock("waxed_weathered_copper_shutter", WeatheringCopper.WeatherState.WEATHERED, true);
    public static final Supplier<Block> WAXED_OXIDIZED_COPPER_SHUTTER = registerCopperBlock("waxed_oxidized_copper_shutter", WeatheringCopper.WeatherState.OXIDIZED, true);

    private static Supplier<Block> registerCopperBlock(String name, WeatheringCopper.WeatherState state, boolean waxed) {
        //? if >=26.2 {
        //Block base = Blocks.COPPER_BLOCK.weathering().unaffected();
        //?} else
        Block base = Blocks.COPPER_BLOCK;
        return register(name, base, props -> waxed ? new ShutterBlock(COPPER, props) : new WeatheringShutterBlock(state, COPPER, props));
    }

    private static Supplier<Block> registerBlock(String name, BlockSetType type, Block baseTrapdoor) {
        return register(name, baseTrapdoor, props -> new ShutterBlock(type, props));
    }

    private static Supplier<Block> register(String name, Block base, Function<BlockBehaviour.Properties, Block> factory) {
        Supplier<Block> blockSupplier = memoize(() -> {
            BlockBehaviour.Properties props = copyProperties(base).noOcclusion();
            //? if >=26.1
            //props.setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)));
            return factory.apply(props);
        });
        Supplier<Item> itemSupplier = memoize(() -> {
            Item.Properties props = new Item.Properties();
            //? if >=26.1
            //props.setId(ResourceKey.create(Registries.ITEM, Constants.id(name))).useBlockDescriptionPrefix();
            return new BlockItem(blockSupplier.get(), props);
        });

        BLOCKS.put(name, blockSupplier);
        ITEMS.put(name, itemSupplier);

        return blockSupplier;
    }

    private static <T> Supplier<T> memoize(Supplier<T> factory) {
        return new Supplier<>() {
            private T instance;

            @Override
            public T get() {
                if (instance == null) instance = factory.get();
                return instance;
            }
        };
    }

    private static BlockBehaviour.Properties copyProperties(Block block) {
        //? if >=1.21 {
        return BlockBehaviour.Properties.ofFullCopy(block);
        //?} else
        //return BlockBehaviour.Properties.copy(block);
    }

    public static void init() {
    }
}
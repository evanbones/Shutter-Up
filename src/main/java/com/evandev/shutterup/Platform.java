package com.evandev.shutterup;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
//?} else if forge {
/*import net.minecraftforge.fml.ModList;
*///?} else {
/*import net.neoforged.fml.ModList;
*///?}

public class Platform {
    public static boolean isModLoaded(String modId) {
        //? if fabric {
        return FabricLoader.getInstance().isModLoaded(modId);
        //?} else
        //return ModList.get().isLoaded(modId);
    }
}

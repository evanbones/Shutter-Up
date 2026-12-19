package com.evandev.shutterup.compat;

//? if everycomp && >=26.1 {
/*import com.evandev.shutterup.Constants;
import net.mehvahdjukaar.every_compat.api.ECPlugin;
import net.mehvahdjukaar.every_compat.api.EveryCompatPlugin;
import net.mehvahdjukaar.every_compat.api.PluginEvent;

@ECPlugin
public class ShutterUpEveryCompatPlugin implements EveryCompatPlugin {
    @Override
    public void register(PluginEvent event) {
        event.addModule(Constants.MOD_ID, () -> ShutterUpEveryCompat.class);
    }
}
*///?}

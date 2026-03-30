package org.vmstudio.swimmingfins.fabric;

import org.vmstudio.visor.api.ModLoader;
import org.vmstudio.visor.api.VisorAPI;
import org.vmstudio.swimmingfins.core.client.SwimmingFinsAddonClient;
import org.vmstudio.swimmingfins.core.server.SwimmingFinsAddonServer;
import net.fabricmc.api.ModInitializer;

public class SwimmingFinsModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        if(ModLoader.get().isDedicatedServer()){
            VisorAPI.registerAddon(
                    new SwimmingFinsAddonServer()
            );
        }else{
            VisorAPI.registerAddon(
                    new SwimmingFinsAddonClient()
            );
        }
    }
}

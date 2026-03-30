package org.vmstudio.swimmingfins.forge;

import org.vmstudio.visor.api.ModLoader;
import org.vmstudio.visor.api.VisorAPI;
import org.vmstudio.swimmingfins.core.client.SwimmingFinsAddonClient;
import org.vmstudio.swimmingfins.core.common.VisorSwimmingFins;
import org.vmstudio.swimmingfins.core.server.SwimmingFinsAddonServer;
import net.minecraftforge.fml.common.Mod;

@Mod(VisorSwimmingFins.MOD_ID)
public class SwimmingFinsModForge {
    public SwimmingFinsModForge(){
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

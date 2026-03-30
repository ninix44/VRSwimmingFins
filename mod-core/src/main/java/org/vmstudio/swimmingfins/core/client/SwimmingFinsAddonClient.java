package org.vmstudio.swimmingfins.core.client;

import org.vmstudio.visor.api.VisorAPI;
import org.vmstudio.visor.api.common.addon.VisorAddon;
import org.vmstudio.swimmingfins.core.client.overlays.VROverlaySwimmingFins;
import org.vmstudio.swimmingfins.core.common.VisorSwimmingFins;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SwimmingFinsAddonClient implements VisorAddon {
    @Override
    public void onAddonLoad() {
        VisorAPI.addonManager().getRegistries()
                .overlays()
                .registerComponents(
                        List.of(
                                new VROverlaySwimmingFins(
                                        this,
                                        VROverlaySwimmingFins.ID
                                )
                        )
                );
    }

    @Override
    public @Nullable String getAddonPackagePath() {
        return "org.vmstudio.swimmingfins.core.client";
    }

    @Override
    public @NotNull String getAddonId() {
        return VisorSwimmingFins.MOD_ID;
    }
    @Override
    public @NotNull Component getAddonName() {
        return Component.literal(VisorSwimmingFins.MOD_NAME);
    }
    @Override
    public String getModId() {
        return VisorSwimmingFins.MOD_ID;
    }
}

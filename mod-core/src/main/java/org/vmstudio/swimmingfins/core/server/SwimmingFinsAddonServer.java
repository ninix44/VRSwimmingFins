package org.vmstudio.swimmingfins.core.server;

import org.vmstudio.visor.api.common.addon.VisorAddon;
import org.vmstudio.swimmingfins.core.common.VisorSwimmingFins;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SwimmingFinsAddonServer implements VisorAddon {
    @Override
    public void onAddonLoad() {

    }

    @Override
    public @Nullable String getAddonPackagePath() {
        return "org.vmstudio.swimmingfins.core.server";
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

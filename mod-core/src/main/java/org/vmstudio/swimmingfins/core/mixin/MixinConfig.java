package org.vmstudio.swimmingfins.core.mixin;

import org.vmstudio.visor.api.ModLoader;
import org.vmstudio.swimmingfins.core.common.VisorSwimmingFins;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

import static com.mojang.text2speech.Narrator.LOGGER;

public class MixinConfig implements IMixinConfigPlugin {

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {

    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }

    @Override
    public void onLoad(String mixinPackage) {
    }


    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!ModLoader.get().isModLoaded(VisorSwimmingFins.MOD_ID)) {
            LOGGER.info("{} failed to load, canceled applying mixin '{}'",
                    VisorSwimmingFins.MOD_NAME, mixinClassName
            );
            return false;
        }


        return true;
    }
}

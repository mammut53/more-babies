package io.github.mammut53.more_babies.platform;

import io.github.mammut53.more_babies.MoreBabiesFabric;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.Mob;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public void syncBaby(final Mob mob, final boolean baby) {
        ((AttachmentTarget) mob).setAttached(MoreBabiesFabric.BABY, baby);
    }

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(final String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
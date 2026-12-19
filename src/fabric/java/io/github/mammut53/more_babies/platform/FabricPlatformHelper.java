package io.github.mammut53.more_babies.platform;

//? if >=26.1 {
import io.github.mammut53.more_babies.MoreBabiesFabric;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
//?} else {
/*import io.github.mammut53.more_babies.legacy.LegacyFabric;*/
//?}
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.Mob;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public void syncBaby(final Mob mob, final boolean baby) {
        //? if >=26.1 {
        ((AttachmentTarget) mob).setAttached(MoreBabiesFabric.BABY, baby);
        //?} else {
        /*LegacyFabric.sync(mob, baby);*/
        //?}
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
package io.github.mammut53.more_babies.platform;

//? if >=26.1 {
import io.github.mammut53.more_babies.MoreBabiesNeoForge;
//?} else {
/*import io.github.mammut53.more_babies.legacy.LegacyNeoForge;*/
//?}
import net.minecraft.world.entity.Mob;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public void syncBaby(final Mob mob, final boolean baby) {
        //? if >=26.1 {
        mob.setData(MoreBabiesNeoForge.BABY, baby);
        //?} else {
        /*LegacyNeoForge.sync(mob, baby);*/
        //?}
    }

    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(final String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        //? if >=1.21.9 {
        return !FMLLoader.getCurrent().isProduction();
        //?} else {
        /*return !FMLLoader.isProduction();*/
        //?}
    }
}
package io.github.mammut53.more_babies.platform;

import io.github.mammut53.more_babies.MoreBabiesNeoForge;
import net.minecraft.world.entity.Mob;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public void syncBaby(final Mob mob, final boolean baby) {
        mob.setData(MoreBabiesNeoForge.BABY, baby);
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
        return !FMLLoader.getCurrent().isProduction();
    }
}
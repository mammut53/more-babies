package io.github.mammut53.more_babies.legacy;

import io.github.mammut53.more_babies.platform.IPlatformHelper;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.network.PacketDistributor;

public final class ForgePlatformHelper implements IPlatformHelper {
    @Override
    public void syncBaby(Mob mob, boolean baby) {
        LegacyForge.CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> mob), new LegacyForge.BabyMessage(mob.getId(), baby));
    }

    @Override public String getPlatformName() { return "Forge"; }
    @Override public boolean isModLoaded(String id) { return ModList.get().isLoaded(id); }
    @Override public boolean isDevelopmentEnvironment() { return !FMLLoader.isProduction(); }
}

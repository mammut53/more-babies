package io.github.mammut53.more_babies.world.entity;

import io.github.mammut53.more_babies.platform.IPlatformHelper;
import net.minecraft.world.entity.Mob;

public interface BabyMob {
    void setBaby(boolean baby);

    // The existing IsBaby tag handles persistence. Attachments only replicate changes to tracking clients.
    static void sync(final Mob mob, final boolean baby) {
        if (!mob.level().isClientSide()) {
            IPlatformHelper.INSTANCE.syncBaby(mob, baby);
        }
    }
}

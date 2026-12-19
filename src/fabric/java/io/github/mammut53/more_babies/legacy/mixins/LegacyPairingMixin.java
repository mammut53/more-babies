package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import io.github.mammut53.more_babies.legacy.LegacyFabric;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerEntity.class)
public abstract class LegacyPairingMixin {
    @Shadow @Final private Entity entity;

    // Older Fabric API versions fire START_TRACKING before the client gets the spawn packet.
    @Inject(method = "addPairing", at = @At("RETURN"))
    private void more_babies$sendInitialAge(ServerPlayer player, CallbackInfo ci) {
        if (LegacyBabies.isBaby(entity)) LegacyFabric.send(player, entity.getId(), true);
    }
}

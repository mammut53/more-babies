package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public abstract class OldRidingMixin {
    //? if >=1.20.2 {
    @Redirect(method = "positionRider(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$MoveFunction;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getMyRidingOffset(Lnet/minecraft/world/entity/Entity;)F"))
    private float more_babies$ridingOffset(Entity rider, Entity vehicle) {
        return rider.getMyRidingOffset(vehicle) * (LegacyBabies.isBaby(rider) ? 0.5F : 1.0F);
    }
    //?} else {
    /*@Redirect(method = "positionRider(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$MoveFunction;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getMyRidingOffset()D"))
    private double more_babies$ridingOffset(Entity rider) {
        return rider.getMyRidingOffset() * (LegacyBabies.isBaby(rider) ? 0.5 : 1.0);
    }*/
    //?}
}

package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class OldEyeHeightMixin {
    @Shadow protected abstract float getStandingEyeHeight(Pose pose, EntityDimensions dimensions);

    @Inject(method = "getEyeHeight(Lnet/minecraft/world/entity/Pose;Lnet/minecraft/world/entity/EntityDimensions;)F",
            at = @At("RETURN"), cancellable = true)
    private void more_babies$eyeHeight(Pose pose, EntityDimensions size, CallbackInfoReturnable<Float> cir) {
        var mob = (LivingEntity) (Object) this;
        if (pose != Pose.SLEEPING && !(mob instanceof AgeableMob) && LegacyBabies.isBaby(mob)) {
            // Some mobs use a constant, others derive it from their dimensions.
            cir.setReturnValue(getStandingEyeHeight(pose, mob.getType().getDimensions()) * 0.5F);
        }
    }
}

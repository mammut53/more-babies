package io.github.mammut53.more_babies.migration;

import io.github.mammut53.more_babies.world.entity.OldBabyTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    // Wait until the mob has read its attributes and age. The next save uses the vanilla ID.
    @Inject(method = "load", at = @At("TAIL"))
    //? if >=1.21.6 {
    private void more_babies$restore(net.minecraft.world.level.storage.ValueInput input, CallbackInfo ci) {
    //?} else {
    /*private void more_babies$restore(net.minecraft.nbt.CompoundTag input, CallbackInfo ci) {*/
    //?}
        if ((Object) this instanceof Mob mob && OldBabyTypes.resolve(input).orElse(null) == mob.getType()) {
            OldBabyTypes.restore(mob);
        }
    }
}

package io.github.mammut53.more_babies.migration;

import io.github.mammut53.more_babies.world.entity.OldBabyTypes;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(EntityType.class)
public abstract class EntityTypeMixin {
    // Resolve the old ID before vanilla rejects the entity, including nested passengers.
    @Inject(method = "by", at = @At("HEAD"), cancellable = true)
    //? if >=1.21.6 {
    private static void more_babies$resolve(net.minecraft.world.level.storage.ValueInput input,
    //?} else {
    /*private static void more_babies$resolve(net.minecraft.nbt.CompoundTag input,*/
    //?}
            CallbackInfoReturnable<Optional<EntityType<?>>> cir) {
        var type = OldBabyTypes.resolve(input);
        if (type.isPresent()) cir.setReturnValue(type);
    }
}

package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(CarvedPumpkinBlock.class)
public abstract class LegacyCarvedPumpkinMixin {
    //? if >=1.19.3 {
    @ModifyArg(method = "spawnGolemInWorld", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private static Entity more_babies$builtGolem(Entity golem) {
    //?} else {
    /*@ModifyArg(method = "trySpawnGolem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"), require = 2)
    private Entity more_babies$builtGolem(Entity golem) {*/
    //?}
        LegacyBabies.rollBaby(golem);
        return golem;
    }
}

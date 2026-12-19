package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Shulker;
//? if >=1.19 {
import net.minecraft.world.level.levelgen.structure.structures.EndCityPieces;
//?} else {
/*import net.minecraft.world.level.levelgen.structure.EndCityPieces;*/
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EndCityPieces.EndCityPiece.class)
public abstract class LegacyEndCityPieceMixin {
    @ModifyArg(method = "handleDataMarker", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/ServerLevelAccessor;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private Entity more_babies$sentry(Entity entity) {
        if (entity instanceof Shulker) LegacyBabies.rollBaby(entity);
        return entity;
    }
}

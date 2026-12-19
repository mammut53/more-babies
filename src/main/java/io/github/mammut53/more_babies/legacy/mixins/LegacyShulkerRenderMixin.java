package io.github.mammut53.more_babies.legacy.mixins;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Shulker.class)
public abstract class LegacyShulkerRenderMixin {
    @Inject(method = "getRenderPosition", at = @At("RETURN"), cancellable = true)
    //? if >=1.21.2 {
    private void more_babies$renderOffset(float tick, CallbackInfoReturnable<Vec3> cir) {
        Vec3 original = cir.getReturnValue() == null ? Vec3.ZERO : cir.getReturnValue();
    //?} else {
    /*private void more_babies$renderOffset(float tick, CallbackInfoReturnable<java.util.Optional<Vec3>> cir) {
        Vec3 original = cir.getReturnValue().orElse(Vec3.ZERO);*/
    //?}
        var shulker = (Shulker) (Object) this;
        if (!shulker.isBaby()) return;
        Direction face = shulker.getAttachFace();
        double offset = (1.0 - shulker.getBbWidth()) * 0.5;
        //? if >=1.20.5 && <1.21.2 {
        /*// These renderers multiply the entire render offset by the entity scale.
        offset /= shulker.getScale();*/
        //?}
        Vec3 result = original.add(face.getStepX() * offset, (1 + face.getStepY()) * offset, face.getStepZ() * offset);
        //? if >=1.21.2 {
        cir.setReturnValue(result);
        //?} else {
        /*cir.setReturnValue(java.util.Optional.of(result));*/
        //?}
    }
}

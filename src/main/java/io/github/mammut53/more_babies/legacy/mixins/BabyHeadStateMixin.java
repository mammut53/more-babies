package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.BabyHeadState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
//? if >=1.21.2 {
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

@Mixin(LivingEntityRenderState.class)
//?} else {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelPart.class)*/
//?}
public abstract class BabyHeadStateMixin implements BabyHeadState {
    @Unique private boolean more_babies$largeHead;

    @Override
    public void more_babies$setLargeHead(boolean large) {
        more_babies$largeHead = large;
    }

    @Override
    public boolean more_babies$hasLargeHead() {
        return more_babies$largeHead;
    }

    //? if <1.21.2 {
    /*// Early ModelPart versions lack scale fields. Scale about the neck after rotation.
    @Inject(method = "translateAndRotate", at = @At("TAIL"))
    private void more_babies$scaleHead(PoseStack stack, CallbackInfo ci) {
        if (more_babies$largeHead) stack.scale(HEAD_SCALE, HEAD_SCALE, HEAD_SCALE);
    }*/
    //?}
}

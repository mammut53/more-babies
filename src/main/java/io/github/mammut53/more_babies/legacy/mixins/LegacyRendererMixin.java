package io.github.mammut53.more_babies.legacy.mixins;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LegacyRendererMixin {
    //? if >=1.21.2 {
    // MobRenderer already uses ageScale for the shadow. Move the scale onto the whole
    // render state so vanilla armor and overlays follow the adult model exactly once.
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void more_babies$scale(LivingEntity entity, net.minecraft.client.renderer.entity.state.LivingEntityRenderState state,
                                   float tick, CallbackInfo ci) {
        if (LegacyBabies.isBaby(entity)) {
            state.isBaby = false;
            state.scale *= state.ageScale;
            state.ageScale = 1.0F;
        }
    }
    //?} else {
    /*// Scale the complete render, including armor, carried items and the charged creeper layer.
    @Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", shift = At.Shift.AFTER, ordinal = 0))
    private void more_babies$scale(LivingEntity entity, float yaw, float tick, PoseStack stack,
                                   MultiBufferSource buffers, int light, CallbackInfo ci) {
        if (LegacyBabies.isBaby(entity)) stack.scale(0.5F, 0.5F, 0.5F);
    }

    // Adult model proportions and animations. Vanilla babies still use the vanilla young flag.
    @Redirect(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isBaby()Z"))
    private boolean more_babies$useYoungModel(LivingEntity entity) {
        return entity.isBaby() && !LegacyBabies.isBaby(entity);
    }*/
    //?}
}

package io.github.mammut53.more_babies.legacy.mixins;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.mammut53.more_babies.legacy.BabyHeadState;
import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LegacyRendererMixin {
    //? if >=1.21.2 {
    // Keep the adult model and move ageScale onto the whole render, including its layers.
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void more_babies$scale(LivingEntity entity, net.minecraft.client.renderer.entity.state.LivingEntityRenderState state,
                                   float tick, CallbackInfo ci) {
        boolean baby = LegacyBabies.isBaby(entity);
        ((BabyHeadState) state).more_babies$setLargeHead(baby && (LegacyBabies.usesBabyHumanoidModel(entity)
                || entity.getType() == EntityType.CREEPER || entity.getType() == EntityType.ENDERMAN));
        if (baby) {
            state.isBaby = false;
            state.scale *= state.ageScale;
            state.ageScale = 1.0F;
        }
    }
    //?} else {
    /*// Vanilla's young humanoid model already scales both head and body.
    @Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", shift = At.Shift.AFTER, ordinal = 0))
    private void more_babies$scale(LivingEntity entity, float yaw, float tick, PoseStack stack,
                                   MultiBufferSource buffers, int light, CallbackInfo ci) {
        if (LegacyBabies.isBaby(entity) && !LegacyBabies.usesBabyHumanoidModel(entity)) {
            stack.scale(0.5F, 0.5F, 0.5F);
        }
    }

    @Redirect(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isBaby()Z"))
    private boolean more_babies$useYoungModel(LivingEntity entity) {
        return entity.isBaby() && (LegacyBabies.settings(entity) == null || LegacyBabies.usesBabyHumanoidModel(entity));
    }*/
    //?}
}

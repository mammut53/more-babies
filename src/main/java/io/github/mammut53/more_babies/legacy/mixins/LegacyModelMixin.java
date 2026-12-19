package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.BabyHeadState;
import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.Model;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=1.21.2 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
//?} else {
/*import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.model.EndermanModel;
import net.minecraft.world.entity.Entity;*/
//?}

//? if >=1.21.9 {
@Mixin(Model.class)
//?} else {
/*@Mixin(EntityModel.class)*/
//?}
public abstract class LegacyModelMixin {
    //? if >=1.21.2 {
    // Vanilla resets each part at the start of setupAnim, including for overlay models.
    @Inject(method = "setupAnim", at = @At("RETURN"))
    //? if >=1.21.9 {
    private void more_babies$scaleHead(Object state, CallbackInfo ci) {
    //?} else {
    /*private void more_babies$scaleHead(EntityRenderState state, CallbackInfo ci) {*/
    //?}
        if (!(state instanceof BabyHeadState baby) || !baby.more_babies$hasLargeHead()) return;
        var root = ((Model) (Object) this).root();
        if (!root.hasChild("head")) return;
        var head = root.getChild("head");
        head.xScale *= BabyHeadState.HEAD_SCALE;
        head.yScale *= BabyHeadState.HEAD_SCALE;
        head.zScale *= BabyHeadState.HEAD_SCALE;
    }
    //?} else {
    /*// Humanoids use vanilla's young flag. The other two models need their own head transform.
    @Inject(method = "prepareMobModel", at = @At("RETURN"))
    private void more_babies$prepareHead(Entity entity, float swing, float amount, float tick, CallbackInfo ci) {
        if ((Object) this instanceof CreeperModel<?> creeper) {
            ((BabyHeadState) (Object) creeper.root().getChild("head")).more_babies$setLargeHead(LegacyBabies.isBaby(entity));
        } else if ((Object) this instanceof EndermanModel<?> enderman) {
            boolean baby = LegacyBabies.isBaby(entity);
            ((BabyHeadState) (Object) enderman.head).more_babies$setLargeHead(baby);
            ((BabyHeadState) (Object) enderman.hat).more_babies$setLargeHead(baby);
        }
    }*/
    //?}
}

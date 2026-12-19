package io.github.mammut53.more_babies.legacy.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Shulker.class)
public abstract class LegacyShulkerMixin {
    // Vanilla builds the shell separately from LivingEntity's age-scaled dimensions.
    // Keep its animated extents, but anchor the smaller box to the supporting face.
    @Unique
    private static AABB more_babies$attachedBox(AABB full, Vec3 bottom, Direction face) {
        double x = full.getXsize() * 0.25;
        double y = full.getYsize() * 0.25;
        double z = full.getZsize() * 0.25;
        Vec3 center = bottom.add(face.getStepX() * (0.5 - x),
                0.5 + face.getStepY() * (0.5 - y), face.getStepZ() * (0.5 - z));
        return new AABB(-x, -y, -z, x, y, z).move(center);
    }

    @Inject(method = "makeBoundingBox", at = @At("RETURN"), cancellable = true)
    //? if >=1.21.4 {
    private void more_babies$bounds(Vec3 bottom, CallbackInfoReturnable<AABB> cir) {
    //?} else {
    /*private void more_babies$bounds(CallbackInfoReturnable<AABB> cir) {
        Vec3 bottom = ((Shulker) (Object) this).position();*/
    //?}
        var shulker = (Shulker) (Object) this;
        if (shulker.isBaby()) {
            cir.setReturnValue(more_babies$attachedBox(cir.getReturnValue(), bottom, shulker.getAttachFace()));
        }
    }

    @Redirect(method = "canStayAt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;deflate(D)Lnet/minecraft/world/phys/AABB;"))
    private AABB more_babies$clearance(AABB full, double margin, BlockPos pos, Direction face) {
        if (((Shulker) (Object) this).isBaby()) {
            full = more_babies$attachedBox(full, Vec3.atBottomCenterOf(pos), face);
        }
        return full.deflate(margin);
    }

    // Vanilla has already refreshed the box. Only push entities in the newly opened slice.
    @ModifyArg(method = "onPeekAmountChange", index = 1, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"))
    private AABB more_babies$lidSweep(AABB sweep) {
        var shulker = (Shulker) (Object) this;
        if (!shulker.isBaby()) return sweep;
        var box = shulker.getBoundingBox();
        var face = shulker.getAttachFace();
        return box.contract(face.getStepX() * (box.getXsize() - sweep.getXsize() * 0.5),
                face.getStepY() * (box.getYsize() - sweep.getYsize() * 0.5),
                face.getStepZ() * (box.getZsize() - sweep.getZsize() * 0.5));
    }

    @ModifyArg(method = "onPeekAmountChange", index = 1, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"))
    private Vec3 more_babies$lidPush(Vec3 movement) {
        return ((Shulker) (Object) this).isBaby() ? movement.scale(0.5) : movement;
    }
}

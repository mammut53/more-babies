package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import io.github.mammut53.more_babies.world.entity.BabyMob;
import io.github.mammut53.more_babies.world.entity.BabySpawnGroupData;
import io.github.mammut53.more_babies.world.item.CursedClockOnAStickItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class LegacyMobMixin extends LivingEntity {
    @Unique private boolean more_babies$baby;

    protected LegacyMobMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean isBaby() {
        return more_babies$baby || super.isBaby();
    }

    @Inject(method = "setBaby", at = @At("HEAD"))
    private void more_babies$setBaby(boolean baby, CallbackInfo ci) {
        var settings = LegacyBabies.settings(this);
        if (settings == null || more_babies$baby == baby) return;
        more_babies$baby = baby;
        refreshDimensions();
        if (level().isClientSide()) return;
        var speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            //? if >=1.21 {
            var id = Identifier.fromNamespaceAndPath("more_babies", "baby");
            //?} else {
            /*var id = java.util.UUID.fromString("209d4bdf-8a58-4143-9328-9dd23ee3215c");*/
            //?}
            speed.removeModifier(id);
            if (baby && settings.speed().getAsDouble() != 0) {
                //? if >=1.21 {
                speed.addTransientModifier(new AttributeModifier(id, settings.speed().getAsDouble(),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
                //?} else {
                //? if >=1.20.5 {
                /*speed.addTransientModifier(new AttributeModifier(id, "More Babies speed", settings.speed().getAsDouble(),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE));*/
                //?} else {
                /*speed.addTransientModifier(new AttributeModifier(id, "More Babies speed", settings.speed().getAsDouble(),
                        AttributeModifier.Operation.MULTIPLY_BASE));*/
                //?}
                //?}
            }
        }
        BabyMob.sync((Mob) (Object) this, baby);
    }

    @Inject(method = "finalizeSpawn", at = @At("RETURN"), cancellable = true)
    private void more_babies$spawn(CallbackInfoReturnable<SpawnGroupData> cir) {
        var settings = LegacyBabies.settings(this);
        if (settings == null || settings == LegacyBabies.SAVED_ONLY) return;
        var group = cir.getReturnValue();
        boolean baby = group instanceof BabySpawnGroupData data ? data.isBaby()
                : getRandom().nextFloat() < settings.chance().getAsDouble();
        // Spiders create their own group data for potion effects after calling super.
        if (group == null && getType() != EntityType.SPIDER && getType() != EntityType.CAVE_SPIDER) {
            cir.setReturnValue(new BabySpawnGroupData(baby));
        }
        if (baby) ((Mob) (Object) this).setBaby(true);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    private void more_babies$save(net.minecraft.world.level.storage.ValueOutput tag, CallbackInfo ci) {
    //?} else {
    /*private void more_babies$save(CompoundTag tag, CallbackInfo ci) {*/
    //?}
        if (LegacyBabies.settings(this) != null) tag.putBoolean("IsBaby", isBaby());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    private void more_babies$load(net.minecraft.world.level.storage.ValueInput tag, CallbackInfo ci) {
    //?} else {
    /*private void more_babies$load(CompoundTag tag, CallbackInfo ci) {*/
    //?}
        if (LegacyBabies.settings(this) != null) {
            //? if >=1.21.5 {
            ((Mob) (Object) this).setBaby(tag.getBooleanOr("IsBaby", false));
            //?} else {
            /*((Mob) (Object) this).setBaby(tag.getBoolean("IsBaby"));*/
            //?}
        }
    }

    @Inject(method = "checkAndHandleImportantInteractions", at = @At("HEAD"), cancellable = true)
    private void more_babies$clock(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        var stack = player.getItemInHand(hand);
        if (stack.getItem() instanceof CursedClockOnAStickItem) {
            cir.setReturnValue(stack.interactLivingEntity(player, this, hand));
        }
    }
}

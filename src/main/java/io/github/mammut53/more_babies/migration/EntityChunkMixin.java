package io.github.mammut53.more_babies.migration;

import com.mojang.datafixers.DataFixer;
import io.github.mammut53.more_babies.world.entity.OldBabyTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.datafix.DataFixTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Vanilla can only upgrade equipment, names and attributes after it recognizes the entity ID.
//? if >=1.19.4 {
@Mixin(DataFixTypes.class)
//?} else {
/*@Mixin(net.minecraft.nbt.NbtUtils.class)*/
//?}
public abstract class EntityChunkMixin {
    //? if >=1.19.4 {
    @Inject(method = "update(Lcom/mojang/datafixers/DataFixer;Lnet/minecraft/nbt/CompoundTag;II)Lnet/minecraft/nbt/CompoundTag;", at = @At("HEAD"))
    private void more_babies$upgrade(DataFixer fixer, CompoundTag chunk, int from, int to, CallbackInfoReturnable<CompoundTag> cir) {
        var type = (DataFixTypes) (Object) this;
    //?} else {
    /*@Inject(method = "update(Lcom/mojang/datafixers/DataFixer;Lnet/minecraft/util/datafix/DataFixTypes;Lnet/minecraft/nbt/CompoundTag;II)Lnet/minecraft/nbt/CompoundTag;", at = @At("HEAD"))
    private static void more_babies$upgrade(DataFixer fixer, DataFixTypes type, CompoundTag chunk, int from, int to, CallbackInfoReturnable<CompoundTag> cir) {*/
    //?}
        if (type == DataFixTypes.ENTITY_CHUNK && from < to) {
            OldBabyTypes.upgrade(chunk.get("Entities"));
        }
    }
}

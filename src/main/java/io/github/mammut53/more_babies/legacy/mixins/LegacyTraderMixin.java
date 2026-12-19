package io.github.mammut53.more_babies.legacy.mixins;

//? if >=1.21.11 {
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
//?} else {
/*import net.minecraft.world.entity.npc.WanderingTrader;*/
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(WanderingTrader.class)
public abstract class LegacyTraderMixin {
    // Vanilla clamps the saved age to zero, turning every baby trader into an adult on reload.
    @ModifyArg(method = "readAdditionalSaveData",
            at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I", remap = false), index = 0)
    private int more_babies$allowNegativeAge(int minimum) {
        return Integer.MIN_VALUE;
    }
}

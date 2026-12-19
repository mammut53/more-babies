package io.github.mammut53.more_babies.legacy.mixins;

import io.github.mammut53.more_babies.legacy.LegacyBabies;
import net.minecraft.world.entity.SpawnGroupData;
//? if >=1.21.11 {
import net.minecraft.world.entity.monster.spider.CaveSpider;
//?} else {
/*import net.minecraft.world.entity.monster.CaveSpider;*/
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CaveSpider.class)
public abstract class LegacyCaveSpiderMixin {
    // CaveSpider returns its input directly, skipping Spider and Mob initialization.
    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    private void more_babies$spawn(CallbackInfoReturnable<SpawnGroupData> cir) {
        LegacyBabies.rollBaby((CaveSpider) (Object) this);
    }
}

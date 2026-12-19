package io.github.mammut53.more_babies.legacy.mixins;

import net.minecraft.world.entity.monster.Slime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

// Slime.setSize was protected in 1.18.2.
@Mixin(Slime.class)
public interface SlimeSizeInvoker {
    @Invoker("setSize")
    void more_babies$setSize(int size, boolean resetHealth);
}

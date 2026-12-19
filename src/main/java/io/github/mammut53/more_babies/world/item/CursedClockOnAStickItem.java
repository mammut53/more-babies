package io.github.mammut53.more_babies.world.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
//? if >=26.2 {
import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import net.minecraft.world.entity.monster.cubemob.MagmaCube;
import net.minecraft.world.entity.monster.cubemob.Slime;
//?} else {
/*import net.minecraft.world.entity.monster.Slime;*/
//?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
//? if >=1.21.5 {
import net.minecraft.world.item.component.TooltipDisplay;
//?} else {
/*import java.util.List;*/
//?}
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class CursedClockOnAStickItem extends Item {

    public CursedClockOnAStickItem(final Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings("deprecation")
    //? if >=1.21.5 {
    public void appendHoverText(final ItemStack stack, final TooltipContext context, final TooltipDisplay displayComponent, final Consumer<Component> textConsumer, final TooltipFlag type) {
        textConsumer.accept(description());
    //?} else {
    //? if >=1.20.5 {
    /*public void appendHoverText(final ItemStack stack, final TooltipContext context, final List<Component> lines, final TooltipFlag flag) {*/
    //?} else {
    /*public void appendHoverText(final ItemStack stack, final Level level, final List<Component> lines, final TooltipFlag flag) {*/
    //?}
    /*lines.add(description());*/
    //?}
    }

    private static Component description() {
        //? if >=1.19 {
        return Component.translatable("item.more_babies.cursed_clock_on_a_stick.desc").withStyle(ChatFormatting.GRAY);
        //?} else {
        /*return new net.minecraft.network.chat.TranslatableComponent("item.more_babies.cursed_clock_on_a_stick.desc").withStyle(ChatFormatting.GRAY);*/
        //?}
    }

    @Override
    public InteractionResult interactLivingEntity(final ItemStack itemStack, final Player player, final LivingEntity target, final InteractionHand type) {
        if (target instanceof Mob mob && mob.isAlive()) {
            if (transform(mob)) {
                playConversionSound(mob);
                //? if >=1.21.9 {
                itemStack.hurtAndBreak(1, player, type.asEquipmentSlot());
                //?} else {
                //? if >=1.20.5 {
                /*itemStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(type));*/
                //?} else {
                /*itemStack.hurtAndBreak(1, player, owner -> owner.broadcastBreakEvent(type));*/
                //?}
                //?}
                return InteractionResult.SUCCESS;
            } else {
                mob.level().playSound(null, mob.getX(), mob.getY(), mob.getZ(), SoundEvents.REDSTONE_TORCH_BURNOUT, mob.getSoundSource(), 0.4F, 0.0F);
                return InteractionResult.PASS;
            }
        } else {
            return InteractionResult.PASS;
        }
    }

    private static boolean transform(Mob mob) {
        //? if >=26.2 {
        if (mob instanceof AbstractCubeMob cube && (cube instanceof Slime || cube instanceof MagmaCube)) {
        //?} else {
        /*if (mob instanceof Slime cube) {*/
        //?}
            // Vanilla synchronizes size and recalculates attributes. Preserve the health fraction.
            if (!cube.level().isClientSide()) {
                int next = switch (cube.getSize()) {
                    case 1 -> 2;
                    case 2 -> 4;
                    default -> 1;
                };
                float fraction = cube.getHealth() / cube.getMaxHealth();
                //? if >=1.19 {
                cube.setSize(next, false);
                //?} else {
                /*((io.github.mammut53.more_babies.legacy.mixins.SlimeSizeInvoker) cube).more_babies$setSize(next, false);*/
                //?}
                cube.setHealth(fraction * cube.getMaxHealth());
            }
            return true;
        }
        boolean baby = mob.isBaby();
        mob.setBaby(!baby);
        return baby != mob.isBaby();
    }

    private static void playConversionSound(final Mob mob) {
        final Level level = mob.level();
        //? if >=26.4 {
        SoundEvents.AMETHYST_BLOCK.stepSound().ifPresent(sound -> {
            level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), sound, mob.getSoundSource(), 1.0F, 0.0F);
            level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), sound, mob.getSoundSource(), 0.5F, 0.2F);
        });
        //?} else {
        /*level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), SoundEvents.AMETHYST_BLOCK_STEP, mob.getSoundSource(), 1.0F, 0.0F);
        level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), SoundEvents.AMETHYST_BLOCK_STEP, mob.getSoundSource(), 0.5F, 0.2F);*/
        //?}
    }

}

package io.github.mammut53.more_babies.world.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;

import java.util.Optional;
import java.util.Set;

/** Before 3.0 the entity ID itself encoded the baby state. */
public final class OldBabyTypes {
    private static final String PREFIX = "more_babies:";
    private static final String ORIGINAL_ID = PREFIX + "original_id";
    private static final Set<String> TYPES = Set.of(
            "bat", "blaze", "bogged", "breeze", "cave_spider", "creeper", "dolphin", "elder_guardian",
            "enderman", "evoker", "ghast", "giant", "glow_squid", "guardian", "illusioner", "iron_golem",
            "parrot", "piglin_brute", "pillager", "ravager", "salmon", "shulker", "skeleton", "snow_golem",
            "spider", "squid", "stray", "vindicator", "wandering_trader", "warden", "witch", "wither",
            "wither_skeleton");

    private OldBabyTypes() {}

    public static boolean contains(String path) {
        return TYPES.contains(path);
    }

    public static void upgrade(Tag entities) {
        if (!(entities instanceof ListTag list)) return;
        for (var entry : list) {
            if (!(entry instanceof CompoundTag entity)) continue;
            //? if >=1.21.5 {
            String id = entity.getStringOr("id", "");
            //?} else {
            /*String id = entity.getString("id");*/
            //?}
            if (id.startsWith(PREFIX) && contains(id.substring(PREFIX.length()))) {
                entity.putString("id", "minecraft:" + id.substring(PREFIX.length()));
                entity.putString(ORIGINAL_ID, id);
            }
            upgrade(entity.get("Passengers"));
        }
    }

    //? if >=1.21.6 {
    public static Optional<EntityType<?>> resolve(net.minecraft.world.level.storage.ValueInput input) {
    //?} else {
    /*public static Optional<EntityType<?>> resolve(net.minecraft.nbt.CompoundTag input) {*/
    //?}
        //? if >=1.21.5 {
        String id = input.getStringOr(ORIGINAL_ID, input.getStringOr("id", ""));
        //?} else {
        /*String id = input.getString(ORIGINAL_ID);
        if (id.isEmpty()) id = input.getString("id");*/
        //?}
        if (!id.startsWith(PREFIX)) return Optional.empty();
        String path = id.substring(PREFIX.length());
        if (!contains(path)) return Optional.empty();
        //? if >=26.2 {
        return net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getOptional(
                net.minecraft.resources.Identifier.withDefaultNamespace(path));
        //?} else {
        /*return EntityType.byString("minecraft:" + path);*/
        //?}
    }

    @SuppressWarnings("unchecked")
    public static void restore(Mob mob) {
        // Old defaults baked a 50% boost into the saved base. Keep custom bases and other modifiers.
        var speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            var type = (EntityType<? extends Mob>) mob.getType();
            double base = DefaultAttributes.getSupplier(type).getBaseValue(Attributes.MOVEMENT_SPEED);
            if (Math.abs(speed.getBaseValue() - base * 1.5) < 1.0E-6) speed.setBaseValue(base);
        }
        mob.setBaby(true);
    }
}

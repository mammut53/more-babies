package io.github.mammut53.more_babies.legacy;

//? if >=1.20.5 {
import eu.midnightdust.lib.config.MidnightConfig;
//?} else {
/*import net.fabricmc.loader.api.FabricLoader;*/
//?}
import io.github.mammut53.more_babies.MoreBabies;
import io.github.mammut53.more_babies.config.MoreBabiesConfig;
import io.github.mammut53.more_babies.world.item.CursedClockOnAStickItem;
import net.fabricmc.api.ModInitializer;
//? if >=1.19.3 {
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
//?} else {
/*import net.minecraft.world.item.CreativeModeTab;*/
//?}
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
//? if >=1.20.5 {
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
//?} else {
/*import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;*/
//?}
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Registry;
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;
//? if >=1.19.3 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.item.Item;

public final class LegacyFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        //? if >=1.20.5 {
        MidnightConfig.register(MoreBabies.MOD_ID, MoreBabiesConfig.class);
        //?} else {
        /*LegacyConfig.load(FabricLoader.getInstance().getConfigDir());*/
        //?}
        //? if >=1.19.3 {
        var clock = Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreBabies.MOD_ID, "cursed_clock"),
                new Item(new Item.Properties()));
        var stick = Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreBabies.MOD_ID, "cursed_clock_on_a_stick"),
                new CursedClockOnAStickItem(new Item.Properties().durability(16)));
        ItemGroupEvents.modifyEntriesEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace("tools_and_utilities"))).register(entries -> {
            entries.accept(clock);
            entries.accept(stick);
        });
        //?} else {
        /*Registry.register(Registry.ITEM, new Identifier(MoreBabies.MOD_ID, "cursed_clock"),
                new Item(new Item.Properties().tab(CreativeModeTab.TAB_TOOLS)));
        Registry.register(Registry.ITEM, new Identifier(MoreBabies.MOD_ID, "cursed_clock_on_a_stick"),
                new CursedClockOnAStickItem(new Item.Properties().durability(16).tab(CreativeModeTab.TAB_TOOLS)));*/
        //?}
        //? if >=1.20.5 {
        PayloadTypeRegistry.playS2C().register(BabyPayload.TYPE, BabyPayload.CODEC);
        //?}
        EntityTrackingEvents.START_TRACKING.register((entity, player) -> {
            //? if >=1.20.5 {
            if (LegacyBabies.isBaby(entity)) ServerPlayNetworking.send(player, new BabyPayload(entity.getId(), true));
            //?} else {
            /*if (LegacyBabies.isBaby(entity)) send(player, entity.getId(), true);*/
            //?}
        });
    }

    public static void sync(Mob mob, boolean baby) {
        //? if >=1.20.5 {
        var payload = new BabyPayload(mob.getId(), baby);
        for (var player : PlayerLookup.tracking(mob)) ServerPlayNetworking.send(player, payload);
        //?} else {
        /*for (var player : PlayerLookup.tracking(mob)) send(player, mob.getId(), baby);*/
        //?}
    }

    //? if <1.20.5 {
    /*private static void send(net.minecraft.server.level.ServerPlayer player, int id, boolean baby) {
        var buffer = PacketByteBufs.create();
        buffer.writeVarInt(id);
        buffer.writeBoolean(baby);
        ServerPlayNetworking.send(player, new Identifier(MoreBabies.MOD_ID, "baby"), buffer);
    }*/
    //?}
}

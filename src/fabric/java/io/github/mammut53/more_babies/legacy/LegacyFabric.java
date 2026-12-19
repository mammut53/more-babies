package io.github.mammut53.more_babies.legacy;

//? if midnight {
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
//? if >=1.20 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.item.Item;

public final class LegacyFabric implements ModInitializer {
    private static Identifier id(String path) {
        //? if >=1.21 {
        return Identifier.fromNamespaceAndPath(MoreBabies.MOD_ID, path);
        //?} else {
        /*return new Identifier(MoreBabies.MOD_ID, path);*/
        //?}
    }

    private static Item.Properties properties(String name) {
        var properties = new Item.Properties();
        //? if >=1.21.2 {
        properties.setId(ResourceKey.create(Registries.ITEM, id(name)));
        //?}
        return properties;
    }

    @Override
    public void onInitialize() {
        //? if midnight {
        MidnightConfig.register(MoreBabies.MOD_ID, MoreBabiesConfig.class);
        //?} else {
        /*LegacyConfig.load(FabricLoader.getInstance().getConfigDir());*/
        //?}
        //? if >=1.19.3 {
        var clock = Registry.register(BuiltInRegistries.ITEM, id("cursed_clock"),
                new Item(properties("cursed_clock")));
        var stick = Registry.register(BuiltInRegistries.ITEM, id("cursed_clock_on_a_stick"),
                new CursedClockOnAStickItem(properties("cursed_clock_on_a_stick").durability(16)));
        //? if >=1.20 {
        //? if >=1.21 {
        var tools = Identifier.withDefaultNamespace("tools_and_utilities");
        //?} else {
        /*var tools = new Identifier("minecraft", "tools_and_utilities");*/
        //?}
        ItemGroupEvents.modifyEntriesEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, tools)).register(entries -> {
        //?} else {
        /*var tools = net.minecraft.world.item.CreativeModeTabs.allTabs().stream()
                .filter(tab -> tab.getDisplayName().equals(net.minecraft.network.chat.Component.translatable("itemGroup.tools")))
                .findFirst().orElseThrow();
        ItemGroupEvents.modifyEntriesEvent(tools).register(entries -> {*/
        //?}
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

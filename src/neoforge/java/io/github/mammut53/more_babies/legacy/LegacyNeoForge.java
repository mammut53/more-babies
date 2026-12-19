package io.github.mammut53.more_babies.legacy;

//? if midnight {
import eu.midnightdust.lib.config.MidnightConfig;
//?}
import io.github.mammut53.more_babies.MoreBabies;
import io.github.mammut53.more_babies.config.MoreBabiesConfig;
import io.github.mammut53.more_babies.world.item.CursedClockOnAStickItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
//? if >=1.20.5 {
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
//?}
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(MoreBabies.MOD_ID)
public final class LegacyNeoForge {
    public LegacyNeoForge(IEventBus bus) {
        //? if midnight {
        MidnightConfig.register(MoreBabies.MOD_ID, MoreBabiesConfig.class);
        //?} else {
        /*LegacyConfig.load(net.neoforged.fml.loading.FMLPaths.CONFIGDIR.get());*/
        //?}
        var items = DeferredRegister.createItems(MoreBabies.MOD_ID);
        var clock = items.registerSimpleItem("cursed_clock");
        var stick = items.registerItem("cursed_clock_on_a_stick", CursedClockOnAStickItem::new, new Item.Properties().durability(16));
        items.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            //? if >=1.21.6 {
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            //?} else {
            /*if (event.getTabKey().location().toString().equals("minecraft:tools_and_utilities")) {*/
            //?}
                event.accept(clock.get());
                event.accept(stick.get());
            }
        });
        //? if >=1.20.5 {
        bus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("1").playToClient(
                BabyPayload.TYPE, BabyPayload.CODEC, (packet, context) -> packet.apply(context.player())));
        //?} else {
        /*EarlyNeoNetwork.register(bus);*/
        //?}
        NeoForge.EVENT_BUS.addListener((PlayerEvent.StartTracking event) -> {
            var entity = event.getTarget();
            if (event.getEntity() instanceof ServerPlayer player && LegacyBabies.isBaby(entity)) {
                //? if >=1.20.5 {
                PacketDistributor.sendToPlayer(player, new BabyPayload(entity.getId(), true));
                //?} else {
                /*EarlyNeoNetwork.track(player, entity.getId());*/
                //?}
            }
        });
    }

    public static void sync(Mob mob, boolean baby) {
        //? if >=1.20.5 {
        PacketDistributor.sendToPlayersTrackingEntity(mob, new BabyPayload(mob.getId(), baby));
        //?} else {
        /*EarlyNeoNetwork.sync(mob, baby);*/
        //?}
    }
}

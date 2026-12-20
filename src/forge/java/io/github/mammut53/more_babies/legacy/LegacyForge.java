package io.github.mammut53.more_babies.legacy;

import io.github.mammut53.more_babies.MoreBabies;
import io.github.mammut53.more_babies.world.entity.OldBabyTypes;
import io.github.mammut53.more_babies.world.item.CursedClockOnAStickItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Optional;

@Mod(MoreBabies.MOD_ID)
public final class LegacyForge {
    static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new Identifier(MoreBabies.MOD_ID, "baby"), () -> "1", "1"::equals, "1"::equals);

    record BabyMessage(int id, boolean baby) {}

    public LegacyForge() {
        LegacyConfig.load(FMLPaths.CONFIGDIR.get());
        var items = DeferredRegister.create(ForgeRegistries.ITEMS, MoreBabies.MOD_ID);
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        //? if >=1.19.3 {
        var clock = items.register("cursed_clock", () -> new Item(new Item.Properties()));
        var stick = items.register("cursed_clock_on_a_stick", () -> new CursedClockOnAStickItem(new Item.Properties().durability(16)));
        //? if >=1.20 {
        bus.addListener((net.minecraftforge.event.BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == net.minecraft.world.item.CreativeModeTabs.TOOLS_AND_UTILITIES) {
        //?} else {
        /*bus.addListener((net.minecraftforge.event.CreativeModeTabEvent.BuildContents event) -> {
            if (event.getTab() == net.minecraft.world.item.CreativeModeTabs.TOOLS_AND_UTILITIES) {*/
        //?}
                event.accept(clock.get());
                event.accept(stick.get());
            }
        });
        //?} else {
        /*items.register("cursed_clock", () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_TOOLS)));
        items.register("cursed_clock_on_a_stick", () -> new CursedClockOnAStickItem(
                new Item.Properties().durability(16).tab(CreativeModeTab.TAB_TOOLS)));*/
        //?}
        items.register(bus);

        // The entity load hooks convert these saves. Retire only the known old registry slots.
        //? if >=1.19 {
        MinecraftForge.EVENT_BUS.addListener((net.minecraftforge.registries.MissingMappingsEvent event) -> {
            for (var mapping : event.getMappings(ForgeRegistries.Keys.ENTITY_TYPES, MoreBabies.MOD_ID)) {
                if (OldBabyTypes.contains(mapping.getKey().getPath())) mapping.ignore();
            }
        });
        //?} else {
        /*MinecraftForge.EVENT_BUS.addGenericListener(net.minecraft.world.entity.EntityType.class,
                (net.minecraftforge.event.RegistryEvent.MissingMappings<net.minecraft.world.entity.EntityType<?>> event) -> {
                    for (var mapping : event.getMappings(MoreBabies.MOD_ID)) {
                        if (OldBabyTypes.contains(mapping.key.getPath())) mapping.ignore();
                    }
                });*/
        //?}

        CHANNEL.registerMessage(0, BabyMessage.class,
                (packet, buf) -> buf.writeVarInt(packet.id()).writeBoolean(packet.baby()),
                buf -> new BabyMessage(buf.readVarInt(), buf.readBoolean()),
                (packet, context) -> {
                    context.get().enqueueWork(() -> Client.apply(packet));
                    context.get().setPacketHandled(true);
                }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        MinecraftForge.EVENT_BUS.addListener((PlayerEvent.StartTracking event) -> {
            var entity = event.getTarget();
            //? if >=1.19 {
            if (event.getEntity() instanceof ServerPlayer player && LegacyBabies.isBaby(entity)) {
            //?} else {
            /*if (event.getPlayer() instanceof ServerPlayer player && LegacyBabies.isBaby(entity)) {*/
            //?}
                CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new BabyMessage(entity.getId(), true));
            }
        });
    }

    private static final class Client {
        static void apply(BabyMessage packet) {
            var level = Minecraft.getInstance().level;
            if (level != null && level.getEntity(packet.id()) instanceof Mob mob && LegacyBabies.settings(mob) != null) {
                mob.setBaby(packet.baby());
            }
        }
    }
}

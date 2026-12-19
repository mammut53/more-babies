package io.github.mammut53.more_babies.legacy;

import io.github.mammut53.more_babies.MoreBabies;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.PacketDistributor;

final class EarlyNeoNetwork {
    private static final Identifier ID = new Identifier(MoreBabies.MOD_ID, "baby");

    private EarlyNeoNetwork() {}

    //? if >=1.20.4 {
    record Update(int entityId, boolean baby) implements net.minecraft.network.protocol.common.custom.CustomPacketPayload {
        @Override public Identifier id() { return ID; }
    //?} else {
    /*record Update(int entityId, boolean baby) {*/
    //?}
        Update(FriendlyByteBuf buf) {
            this(buf.readVarInt(), buf.readBoolean());
        }

        public void write(FriendlyByteBuf buf) {
            buf.writeVarInt(entityId);
            buf.writeBoolean(baby);
        }

        void apply(Player player) {
            if (player != null && player.level().getEntity(entityId) instanceof Mob mob && LegacyBabies.settings(mob) != null) {
                mob.setBaby(baby);
            }
        }
    }

    //? if >=1.20.4 {
    static void register(IEventBus bus) {
        bus.addListener((net.neoforged.neoforge.network.event.RegisterPayloadHandlerEvent event) ->
                event.registrar(MoreBabies.MOD_ID).play(ID, Update::new, handlers -> handlers.client(
                        (packet, context) -> context.workHandler().execute(() -> context.player().ifPresent(packet::apply)))));
    }

    static void track(ServerPlayer player, int id) {
        PacketDistributor.PLAYER.with(player).send(new Update(id, true));
    }

    static void sync(Mob mob, boolean baby) {
        PacketDistributor.TRACKING_ENTITY.with(mob).send(new Update(mob.getId(), baby));
    }
    //?} else {
    /*private static final net.neoforged.neoforge.network.simple.SimpleChannel CHANNEL =
            net.neoforged.neoforge.network.NetworkRegistry.newSimpleChannel(ID, () -> "1", "1"::equals, "1"::equals);

    static void register(IEventBus bus) {
        CHANNEL.registerMessage(0, Update.class, Update::write, Update::new, (packet, context) -> {
            context.enqueueWork(() -> Client.apply(packet));
            context.setPacketHandled(true);
        }, java.util.Optional.of(net.neoforged.neoforge.network.PlayNetworkDirection.PLAY_TO_CLIENT));
    }

    static void track(ServerPlayer player, int id) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new Update(id, true));
    }

    static void sync(Mob mob, boolean baby) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> mob), new Update(mob.getId(), baby));
    }

    private static final class Client {
        static void apply(Update packet) {
            packet.apply(net.minecraft.client.Minecraft.getInstance().player);
        }
    }*/
    //?}
}

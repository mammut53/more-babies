package io.github.mammut53.more_babies.legacy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class LegacyFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //? if >=1.20.5 {
        ClientPlayNetworking.registerGlobalReceiver(BabyPayload.TYPE, (packet, context) -> packet.apply(context.player()));
        //?} else {
        /*ClientPlayNetworking.registerGlobalReceiver(new net.minecraft.resources.Identifier("more_babies", "baby"),
                (client, handler, buffer, sender) -> {
                    int id = buffer.readVarInt();
                    boolean baby = buffer.readBoolean();
                    client.execute(() -> {
                        if (client.level != null && client.level.getEntity(id) instanceof net.minecraft.world.entity.Mob mob
                                && LegacyBabies.settings(mob) != null) mob.setBaby(baby);
                    });
                });*/
        //?}
    }
}

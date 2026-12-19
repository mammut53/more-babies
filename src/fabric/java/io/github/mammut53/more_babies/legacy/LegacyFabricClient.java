package io.github.mammut53.more_babies.legacy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class LegacyFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(BabyPayload.TYPE, (packet, context) -> packet.apply(context.player()));
    }
}

package io.github.mammut53.more_babies.client;

import io.github.mammut53.more_babies.MoreBabiesFabric;
import io.github.mammut53.more_babies.client.registry.MoreBabiesRegistry;
import io.github.mammut53.more_babies.world.entity.BabyMob;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;

public class MoreBabiesFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MoreBabiesRegistry.registerModelLayers();
        ClientEntityEvents.ENTITY_LOAD.register((entity, level) -> {
            if (entity instanceof BabyMob mob) {
                final AttachmentTarget target = (AttachmentTarget) entity;
                target.onAttachedSet(MoreBabiesFabric.BABY).register((previous, baby) -> mob.setBaby(Boolean.TRUE.equals(baby)));
                mob.setBaby(target.getAttachedOrElse(MoreBabiesFabric.BABY, false));
            }
        });
    }

}

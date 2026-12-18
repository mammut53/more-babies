package io.github.mammut53.more_babies;

import eu.midnightdust.lib.config.MidnightConfig;
import io.github.mammut53.more_babies.config.MoreBabiesConfig;
import io.github.mammut53.more_babies.registry.MoreBabiesItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;

public class MoreBabiesFabric implements ModInitializer {

    public static final AttachmentType<Boolean> BABY = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath(MoreBabies.MOD_ID, "baby"),
            builder -> builder.syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    );

    @Override
    public void onInitialize() {
        MidnightConfig.register(MoreBabies.MOD_ID, MoreBabiesConfig.class);

        MoreBabiesItems.init();
    }

}

package io.github.mammut53.more_babies;

import eu.midnightdust.lib.config.MidnightConfig;
import io.github.mammut53.more_babies.config.MoreBabiesConfig;
import io.github.mammut53.more_babies.registry.MoreBabiesItems;
import io.github.mammut53.more_babies.world.entity.BabyMob;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentSyncHandler;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

@Mod(MoreBabies.MOD_ID)
public class MoreBabiesNeoForge {

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(
            NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MoreBabies.MOD_ID
    );
    public static final Supplier<AttachmentType<Boolean>> BABY = ATTACHMENTS.register("baby",
            () -> AttachmentType.builder(() -> false).sync(new BabySyncHandler()).build());

    public MoreBabiesNeoForge(final IEventBus modBus) {
        MidnightConfig.register(MoreBabies.MOD_ID, MoreBabiesConfig.class);

        ATTACHMENTS.register(modBus);
        MoreBabiesItems.register(modBus);
    }

    private static class BabySyncHandler implements AttachmentSyncHandler<Boolean> {
        @Override
        public void write(final RegistryFriendlyByteBuf buffer, final Boolean baby, final boolean initialSync) {
            buffer.writeBoolean(baby);
        }

        @Override
        public Boolean read(final IAttachmentHolder holder, final RegistryFriendlyByteBuf buffer, final @Nullable Boolean previous) {
            final boolean baby = buffer.readBoolean();
            if (holder instanceof BabyMob mob) {
                mob.setBaby(baby);
            }
            return baby;
        }
    }

}


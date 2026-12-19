package io.github.mammut53.more_babies.legacy;

import io.github.mammut53.more_babies.MoreBabies;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

public record BabyPayload(int entityId, boolean baby) implements CustomPacketPayload {
    //? if >=1.21 {
    public static final Type<BabyPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MoreBabies.MOD_ID, "baby"));
    //?} else {
    /*public static final Type<BabyPayload> TYPE = new Type<>(new Identifier(MoreBabies.MOD_ID, "baby"));*/
    //?}
    public static final StreamCodec<RegistryFriendlyByteBuf, BabyPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, BabyPayload::entityId, ByteBufCodecs.BOOL, BabyPayload::baby, BabyPayload::new);

    @Override
    public Type<BabyPayload> type() {
        return TYPE;
    }

    public void apply(Player player) {
        if (player.level().getEntity(entityId) instanceof Mob mob && LegacyBabies.settings(mob) != null) {
            mob.setBaby(baby);
        }
    }
}

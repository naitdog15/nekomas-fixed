package net.greenjab.nekomasfixed.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;

public record UpdateClockPayload(int x, int y, int z, int timer, boolean hasBell, boolean showsTime) {
    public static final StreamCodec<RegistryFriendlyByteBuf, UpdateClockPayload> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            UpdateClockPayload::x,
            ByteBufCodecs.VAR_INT,
            UpdateClockPayload::y,
            ByteBufCodecs.VAR_INT,
            UpdateClockPayload::z,
            ByteBufCodecs.VAR_INT,
            UpdateClockPayload::timer,
            ByteBufCodecs.BOOL,
            UpdateClockPayload::hasBell,
            ByteBufCodecs.BOOL,
            UpdateClockPayload::showsTime,
            UpdateClockPayload::new
    );
}

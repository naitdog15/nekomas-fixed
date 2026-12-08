package net.greenjab.nekomasfixed.network;

import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ConfigSyncPayload(String json) {
    public static final StreamCodec<RegistryFriendlyByteBuf, ConfigSyncPayload> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            ConfigSyncPayload::json,
            ConfigSyncPayload::new
    );

    public static ConfigSyncPayload current() {
        return new ConfigSyncPayload(ModConfigValues.toSyncString());
    }
}

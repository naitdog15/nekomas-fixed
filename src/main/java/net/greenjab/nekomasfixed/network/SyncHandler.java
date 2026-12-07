package net.greenjab.nekomasfixed.network;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;

// from the mod constructor: channels must be built before NetworkRegistry.lock()
public final class SyncHandler {
    private SyncHandler() {
    }

    // bump on any wire change to either payload
    private static final String PROTOCOL = "5";

    public static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
            .named(NekomasFixed.id("main"))
            .networkProtocolVersion(() -> PROTOCOL)
            .clientAcceptedVersions(PROTOCOL::equals)
            .serverAcceptedVersions(PROTOCOL::equals)
            .simpleChannel();

    public static void init() {
        CHANNEL.registerMessage(0, UpdateClockPayload.class,
                UpdateClockPayload::encode, UpdateClockPayload::decode, UpdateClockPayload::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(1, ConfigFlagsPayload.class,
                ConfigFlagsPayload::encode, ConfigFlagsPayload::decode, ConfigFlagsPayload::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }
}

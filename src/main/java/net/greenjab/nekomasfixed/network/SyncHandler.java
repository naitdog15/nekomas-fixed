package net.greenjab.nekomasfixed.network;

import net.greenjab.nekomasfixed.ClientSyncHandler;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

public class SyncHandler {
    public static final SimpleChannel CHANNEL = ChannelBuilder
            .named(NekomasFixed.id("main"))
            .networkProtocolVersion(1)
            .simpleChannel()
            .play()
            .clientbound()
            .add(UpdateClockPayload.class, UpdateClockPayload.PACKET_CODEC, SyncHandler::updateClock)
            .add(ConfigSyncPayload.class, ConfigSyncPayload.PACKET_CODEC, SyncHandler::syncConfig)
            .build();

    public static void init() {
    }

    public static void send(ServerPlayer player, UpdateClockPayload payload) {
        CHANNEL.send(payload, PacketDistributor.PLAYER.with(player));
    }

    public static void send(ServerPlayer player, ConfigSyncPayload payload) {
        CHANNEL.send(payload, PacketDistributor.PLAYER.with(player));
    }

    private static void syncConfig(ConfigSyncPayload payload, CustomPayloadEvent.Context ctx) {
        ctx.enqueueWork(() -> ClientSyncHandler.syncConfig(payload));
        ctx.setPacketHandled(true);
    }

    private static void updateClock(UpdateClockPayload payload, CustomPayloadEvent.Context ctx) {
        ctx.enqueueWork(() -> ClientSyncHandler.updateClockTimer(payload));
        ctx.setPacketHandled(true);
    }
}

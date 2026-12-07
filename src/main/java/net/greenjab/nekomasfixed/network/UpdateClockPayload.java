package net.greenjab.nekomasfixed.network;

import net.greenjab.nekomasfixed.ClientSyncHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

// frozen wire format: bump SyncHandler.PROTOCOL on any change
public final class UpdateClockPayload {
    private final int x;
    private final int y;
    private final int z;
    private final int timer;
    private final boolean hasBell;
    private final boolean showsTime;

    public UpdateClockPayload(int x, int y, int z, int timer, boolean hasBell, boolean showsTime) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.timer = timer;
        this.hasBell = hasBell;
        this.showsTime = showsTime;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public int z() {
        return z;
    }

    public int timer() {
        return timer;
    }

    public boolean hasBell() {
        return hasBell;
    }

    public boolean showsTime() {
        return showsTime;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(x);
        buf.writeVarInt(y);
        buf.writeVarInt(z);
        buf.writeVarInt(timer);
        buf.writeBoolean(hasBell);
        buf.writeBoolean(showsTime);
    }

    public static UpdateClockPayload decode(FriendlyByteBuf buf) {
        return new UpdateClockPayload(buf.readVarInt(), buf.readVarInt(), buf.readVarInt(),
                buf.readVarInt(), buf.readBoolean(), buf.readBoolean());
    }

    // do not simplify to a bare method ref: it drops every packet
    public void handle(Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientSyncHandler.apply(this)));
        ctx.setPacketHandled(true);
    }
}

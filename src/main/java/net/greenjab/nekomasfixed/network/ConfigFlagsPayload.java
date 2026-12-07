package net.greenjab.nekomasfixed.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

// wire format is frozen: changing a field means bumping SyncHandler.PROTOCOL
public final class ConfigFlagsPayload {

    private final boolean turtleArmourAbilities;
    private final boolean offhandAttack;
    private final boolean featherKnockback;
    private final boolean featherFallingSavesCrops;
    private final boolean sickleCombo;
    private final boolean spearInteractions;
    private final boolean wildfireShieldBlocking;
    private final boolean harnesses;

    public ConfigFlagsPayload(boolean turtleArmourAbilities, boolean offhandAttack,
                              boolean featherKnockback, boolean featherFallingSavesCrops,
                              boolean sickleCombo, boolean spearInteractions,
                              boolean wildfireShieldBlocking, boolean harnesses) {
        this.turtleArmourAbilities = turtleArmourAbilities;
        this.offhandAttack = offhandAttack;
        this.featherKnockback = featherKnockback;
        this.featherFallingSavesCrops = featherFallingSavesCrops;
        this.sickleCombo = sickleCombo;
        this.spearInteractions = spearInteractions;
        this.wildfireShieldBlocking = wildfireShieldBlocking;
        this.harnesses = harnesses;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(turtleArmourAbilities);
        buf.writeBoolean(offhandAttack);
        buf.writeBoolean(featherKnockback);
        buf.writeBoolean(featherFallingSavesCrops);
        buf.writeBoolean(sickleCombo);
        buf.writeBoolean(spearInteractions);
        buf.writeBoolean(wildfireShieldBlocking);
        buf.writeBoolean(harnesses);
    }

    public static ConfigFlagsPayload decode(FriendlyByteBuf buf) {
        return new ConfigFlagsPayload(buf.readBoolean(), buf.readBoolean(), buf.readBoolean(),
                buf.readBoolean(), buf.readBoolean(), buf.readBoolean(), buf.readBoolean(),
                buf.readBoolean());
    }

    public void handle(Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> ServerFlags.fromServer(turtleArmourAbilities, offhandAttack,
                featherKnockback, featherFallingSavesCrops, sickleCombo, spearInteractions,
                wildfireShieldBlocking, harnesses));
        ctx.setPacketHandled(true);
    }
}

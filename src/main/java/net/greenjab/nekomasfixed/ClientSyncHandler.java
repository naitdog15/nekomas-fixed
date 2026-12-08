package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.network.ConfigSyncPayload;
import net.greenjab.nekomasfixed.network.UpdateClockPayload;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.registry.block.entity.ClockBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

public class ClientSyncHandler {
    public static void syncConfig(ConfigSyncPayload payload) {
        if (Minecraft.getInstance().hasSingleplayerServer()) return;
        ModConfigValues.applySyncString(payload.json());
    }

    public static void updateClockTimer(UpdateClockPayload payload) {
        if (Minecraft.getInstance().level == null) return;
        if (Minecraft.getInstance().level.getBlockEntity(new BlockPos(payload.x(), payload.y(), payload.z())) instanceof ClockBlockEntity clockBlockEntity){
            clockBlockEntity.setTimer(payload.timer());
            clockBlockEntity.setBell(payload.hasBell());
            clockBlockEntity.setShowsTime(payload.showsTime());
        }
    }

}

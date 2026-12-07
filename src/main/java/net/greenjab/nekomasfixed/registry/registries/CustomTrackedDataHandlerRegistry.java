package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.entity.TermiteEntity;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraftforge.registries.ForgeRegistries;

public class CustomTrackedDataHandlerRegistry {
    public static final EntityDataSerializer<TermiteEntity.State> TERMITE_STATE = EntityDataSerializer.forValueType(TermiteEntity.State.PACKET_CODEC);
    public static void init() {
        ModRegistry.add(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, NekomasFixed.id("termite_state"), TERMITE_STATE);
    }
}

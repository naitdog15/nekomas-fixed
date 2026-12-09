package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class SoundRegistry {
    private SoundRegistry() {
    }

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, NekomasFixed.NAMESPACE);

    public static final RegistryObject<SoundEvent> TERMITE_CHEW = SOUND_EVENTS.register("termite_chew",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("termite_chew")));
    public static final RegistryObject<SoundEvent> TERMITE_CHEW_FINISH = SOUND_EVENTS.register("termite_chew_finish",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("termite_chew_finish")));
    public static final RegistryObject<SoundEvent> TERMITE_DEPOSIT = SOUND_EVENTS.register("termite_deposit",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("termite_deposit")));
    public static final RegistryObject<SoundEvent> ENTITY_CLEAR_ITEM_FRAME_ADD_ITEM = SOUND_EVENTS.register("entity.clear_item_frame.add_item",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("entity.clear_item_frame.add_item")));
    public static final RegistryObject<SoundEvent> ENTITY_CLEAR_ITEM_FRAME_BREAK = SOUND_EVENTS.register("entity.clear_item_frame.break",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("entity.clear_item_frame.break")));
    public static final RegistryObject<SoundEvent> ENTITY_CLEAR_ITEM_FRAME_PLACE = SOUND_EVENTS.register("entity.clear_item_frame.place",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("entity.clear_item_frame.place")));
    public static final RegistryObject<SoundEvent> ENTITY_CLEAR_ITEM_FRAME_REMOVE_ITEM = SOUND_EVENTS.register("entity.clear_item_frame.remove_item",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("entity.clear_item_frame.remove_item")));
    public static final RegistryObject<SoundEvent> ENTITY_CLEAR_ITEM_FRAME_ROTATE_ITEM = SOUND_EVENTS.register("entity.clear_item_frame.rotate_item",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("entity.clear_item_frame.rotate_item")));
    public static final RegistryObject<SoundEvent> PHANTOM_MEMBRANE_USE = SOUND_EVENTS.register("item.phantom_membrane.use",
            () -> SoundEvent.createVariableRangeEvent(NekomasFixed.id("item.phantom_membrane.use")));
}

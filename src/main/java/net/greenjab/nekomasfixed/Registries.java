package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.registry.entity.Termite;
import net.greenjab.nekomasfixed.registry.loottable.LootConditionRegistry;
import net.greenjab.nekomasfixed.registry.entity.WildFire.WildfireRegistrations;
import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.registry.registries.ColoredSlabStairsRegistry;
import net.greenjab.nekomasfixed.registry.registries.EffectRegistry;
import net.greenjab.nekomasfixed.registry.registries.EnchantmentRegistry;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemGroupRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.LootFunctionRegistry;
import net.greenjab.nekomasfixed.registry.registries.OtherRegistry;
import net.greenjab.nekomasfixed.registry.registries.ParticleRegistry;
import net.greenjab.nekomasfixed.registry.registries.RecipeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ScreenHandlerRegistry;
import net.greenjab.nekomasfixed.registry.registries.SoundRegistry;
import net.greenjab.nekomasfixed.registry.registries.VillagerRegistry;
import net.greenjab.nekomasfixed.registry.worldgen.ModWorldGeneration;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class Registries {
    private Registries() {
    }

    // use Keys#ENTITY_DATA_SERIALIZERS, never EntityDataSerializers.registerSerializer
    public static final DeferredRegister<EntityDataSerializer<?>> ENTITY_DATA_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, NekomasFixed.NAMESPACE);

    public static final RegistryObject<EntityDataSerializer<Termite.State>> TERMITE_STATE =
            ENTITY_DATA_SERIALIZERS.register("termite_state",
                    () -> EntityDataSerializer.simpleEnum(Termite.State.class));

    public static void registerAll(IEventBus modBus) {
        ENTITY_DATA_SERIALIZERS.register(modBus);

        ColoredSlabStairsRegistry.init();
        BlockRegistry.BLOCKS.register(modBus);
        BlockRegistry.VANILLA_BLOCKS.register(modBus);
        ItemRegistry.ITEMS.register(modBus);
        ItemRegistry.POTIONS.register(modBus);
        BlockEntityTypeRegistry.BLOCK_ENTITY_TYPES.register(modBus);
        EntityTypeRegistry.ENTITY_TYPES.register(modBus);
        EffectRegistry.EFFECTS.register(modBus);
        EnchantmentRegistry.ENCHANTMENTS.register(modBus);
        ParticleRegistry.PARTICLE_TYPES.register(modBus);
        RecipeRegistry.RECIPE_TYPES.register(modBus);
        RecipeRegistry.RECIPE_SERIALIZERS.register(modBus);
        ScreenHandlerRegistry.MENU_TYPES.register(modBus);
        ItemGroupRegistry.TABS.register(modBus);
        OtherRegistry.SENSOR_TYPES.register(modBus);
        SoundRegistry.SOUND_EVENTS.register(modBus);
        LootConditionRegistry.LOOT_CONDITIONS.register(modBus);
        LootFunctionRegistry.LOOT_FUNCTIONS.register(modBus);
        VillagerRegistry.POI_TYPES.register(modBus);
        VillagerRegistry.PROFESSIONS.register(modBus);

        WildfireRegistrations.MEMORY_MODULE_TYPES.register(modBus);
        WildfireRegistrations.SOUND_EVENTS.register(modBus);
        ModWorldGeneration.FEATURES.register(modBus);
    }
}

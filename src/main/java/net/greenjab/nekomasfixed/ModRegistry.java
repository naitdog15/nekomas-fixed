package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.registry.loottable.ConfigCondition;
import net.greenjab.nekomasfixed.registry.registries.*;
import net.greenjab.nekomasfixed.registry.worldgen.ModWorldGeneration;
import net.greenjab.nekomasfixed.util.ModTreeDecorators;
import net.greenjab.nekomasfixed.util.ModTrunkPlacers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.RegisterEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public class ModRegistry {
	private record Entry(Identifier id, Object value) {}

	private static final Map<ResourceKey<? extends Registry<?>>, List<Entry>> QUEUES = new HashMap<>();
	private static final Map<ResourceKey<? extends Registry<?>>, List<Consumer<RegisterEvent>>> TASKS = new HashMap<>();
	private static final Set<ResourceKey<? extends Registry<?>>> DONE = new HashSet<>();
	private static boolean started;
	private static RegisterEvent current;

	public static void init(BusGroup bus) {
		RegisterEvent.getBus(bus).addListener(ModRegistry::onRegister);
	}

	@SuppressWarnings({"unchecked", "rawtypes"})
	public static <T, V extends T> V add(ResourceKey<? extends Registry<T>> registry, Identifier id, V value) {
		if (current != null && current.getRegistryKey().equals(registry)) {
			current.register((ResourceKey) registry, id, () -> value);
		} else if (!started && id.getNamespace().equals("minecraft")) {
			Registry.register((Registry<T>) (Registry<?>) BuiltInRegistries.REGISTRY.getValue(registry.identifier()), id, value);
		} else if (!started && tryEarly(registry, id, value)) {
			return value;
		} else {
			if (DONE.contains(registry)) {
				throw new IllegalStateException("Registry " + registry.identifier() + " already registered, too late for " + id);
			}
			QUEUES.computeIfAbsent(registry, k -> new ArrayList<>()).add(new Entry(id, value));
		}
		return value;
	}

	@SuppressWarnings("unchecked")
	private static <T> boolean tryEarly(ResourceKey<? extends Registry<?>> registry, Identifier id, Object value) {
		// vanilla clinit mixins pull block classes in before the registries freeze, so those have to bind right away
		Registry<T> target = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(registry.identifier());
		if (target == null) return false;
		try {
			Registry.register(target, id, (T) value);
			return true;
		} catch (IllegalStateException e) {
			return false;
		}
	}

	public static <T, V extends T> V add(ResourceKey<? extends Registry<T>> registry, ResourceKey<T> key, V value) {
		if (!key.registry().equals(registry.identifier())) {
			throw new IllegalArgumentException("Key " + key + " does not belong to " + registry.identifier());
		}
		return add(registry, key.identifier(), value);
	}

	public static void whenRegistering(ResourceKey<? extends Registry<?>> registry, Consumer<RegisterEvent> task) {
		if (DONE.contains(registry)) {
			throw new IllegalStateException("Registry " + registry.identifier() + " already registered");
		}
		TASKS.computeIfAbsent(registry, k -> new ArrayList<>()).add(task);
	}

	@SuppressWarnings({"unchecked", "rawtypes"})
	private static void onRegister(RegisterEvent event) {
		if (!started) {
			started = true;
			ComponentRegistry.registerComponents();
			BlockRegistry.registerBlocks();
			BlockEntityTypeRegistry.registerBlockEntityType();
			EntityTypeRegistry.registerEntityType();
			ItemRegistry.registerItems();
			ItemGroupRegistry.registerItemGroup();
			ParticleRegistry.registerParticles();
			EnchantmentRegistry.registerEnchantments();
			ScreenHandlerRegistry.registerScreenHandlers();
			OtherRegistry.registerOther();
			RecipeRegistry.registerRecipes();
			LootTableRegistry.registerLootTables();
			LootFunctionRegistry.registerLootFunctions();
			VillagerRegistry.registerVillagers();
			ConfigCondition.register();
			CustomTrackedDataHandlerRegistry.init();
			ModTrunkPlacers.register();
			ModTreeDecorators.register();
			ModWorldGeneration.generateModWorldGen();
			EffectRegistry.registerEffects();
			SoundEventRegistry.registerSoundEvents();
		}
		ResourceKey<? extends Registry<?>> key = event.getRegistryKey();
		current = event;
		try {
			List<Entry> queue = QUEUES.get(key);
			if (queue != null) {
				for (Entry entry : queue) {
					event.register((ResourceKey) key, entry.id(), entry::value);
				}
			}
			List<Consumer<RegisterEvent>> tasks = TASKS.get(key);
			if (tasks != null) {
				for (Consumer<RegisterEvent> task : tasks) {
					task.accept(event);
				}
			}
		} finally {
			current = null;
			DONE.add(key);
		}
	}
}

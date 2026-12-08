package net.greenjab.nekomasfixed;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.greenjab.nekomasfixed.network.SyncHandler;
import net.greenjab.nekomasfixed.registry.entity.goal.AvoidTrustingOcelotGoal;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.greenjab.nekomasfixed.network.ConfigSyncPayload;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.greenjab.nekomasfixed.registry.registries.VillagerRegistry;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.greenjab.nekomasfixed.registry.block.cauldron.CauldronBehaviour;
import net.greenjab.nekomasfixed.registry.other.DyedBrushBehaviour;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.LootTableAdditions;
import net.greenjab.nekomasfixed.registry.worldgen.BiomeAdditions;
import net.greenjab.nekomasfixed.util.CakeRegistry;
import net.greenjab.nekomasfixed.util.ItemDyeMap;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(NekomasFixed.NAMESPACE)
public class NekomasFixed {
	public static final String MOD_NAME = "Nekomas' Fixed Minecraft";
	public static final String NAMESPACE = "nekomasfixed";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAMESPACE);

	public NekomasFixed(FMLJavaModLoadingContext context) {
		BusGroup bus = context.getModBusGroup();
		ModRegistry.init(bus);
		SyncHandler.init();

		ServerAboutToStartEvent.BUS.addListener(e -> ModConfigValues.onServerStarting(e.getServer().getWorldPath(LevelResource.ROOT)));
		ServerStoppedEvent.BUS.addListener(e -> ModConfigValues.onServerStopped());
		VillagerTradesEvent.BUS.addListener(e -> VillagerRegistry.onTrades(e));
		ServerAboutToStartEvent.BUS.addListener(e -> VillagerRegistry.addHouses(e));
		PlayerEvent.PlayerLoggedInEvent.BUS.addListener(e -> {
			if (e.getEntity() instanceof ServerPlayer player) SyncHandler.send(player, ConfigSyncPayload.current());
		});

		net.minecraftforge.registries.DataPackRegistryEvent.NewRegistry.BUS.addListener(e -> e.dataPackRegistry(net.greenjab.nekomasfixed.registry.other.GlintColor.REGISTRY_KEY, net.greenjab.nekomasfixed.registry.other.GlintColor.CODEC, net.greenjab.nekomasfixed.registry.other.GlintColor.CODEC));
		net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock.BUS.addListener((java.util.function.Predicate<net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock>) net.greenjab.nekomasfixed.registry.block.PotInteractions::onRightClickBlock);
		net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock.BUS.addListener((java.util.function.Predicate<net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock>) net.greenjab.nekomasfixed.registry.other.EffectInteractions::onRightClickBlock);
		EntityAttributeCreationEvent.BUS.addListener(event -> EntityTypeRegistry.registerAttributes(event));
		BiomeAdditions.addSpawns();
		LootTableAdditions.registerLootTableAdds();
		BlockEvent.BlockToolModificationEvent.BUS.addListener((java.util.function.Predicate<BlockEvent.BlockToolModificationEvent>) BlockRegistry::onToolModification);
		EntityJoinLevelEvent.BUS.addListener((java.util.function.Predicate<EntityJoinLevelEvent>) AvoidTrustingOcelotGoal::onEntityJoin);

		FMLCommonSetupEvent.getBus(bus).addListener(NekomasFixed::commonSetup);
		GatherDataEvent.getBus(bus).addListener(NekomasFixedDataGenerator::gather);

		if (FMLEnvironment.dist == Dist.CLIENT) {
			NekomasFixedClient.init(bus);
			NekomasFixedClient.registerConfigScreen(context);
		}
	}

	private static void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			BlockRegistry.commonSetup();
			CakeRegistry.init();
			CauldronBehaviour.register();
			ItemDyeMap.BRUSH.values().forEach(brush -> DispenserBlock.registerBehavior(brush, new DyedBrushBehaviour()));
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(NAMESPACE, path);
	}

	public static int enchantLevel(ItemStack stack, String name) {
		int level = 0;
		ItemEnchantments itemEnchantmentsComponent = stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
		for (Holder<Enchantment> e : stack.getEnchantments().keySet()) {
			if (e.getRegisteredName().toLowerCase().contains(name.toLowerCase())) {
				level += itemEnchantmentsComponent.getLevel(e);
			}
		}
		return level;
	}
}
package net.greenjab.nekomasfixed;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraft.client.Minecraft;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.render.tab.screens.InGameEditScreen;
import net.greenjab.nekomasfixed.registries.*;
import net.greenjab.nekomasfixed.registry.block.cauldron.SoupCauldronBlock;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.screen.KilnScreen;
import net.greenjab.nekomasfixed.registry.registries.ScreenHandlerRegistry;
import net.greenjab.nekomasfixed.screen.PyrotechnicsTableScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverTooltip;
import net.greenjab.nekomasfixed.render.other.ClientQuiverTooltip;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class NekomasFixedClient {

	public static void init(BusGroup bus) {
		BlockEntityRendererRegistry.registerBlockEntityRenderer();
		ModEntityRendererRegistry.registerEntityRenderer();
		ModEntityLayerRegistry.registerEntityModelLayer();
		TextureRegistry.registerTextureRegistry();
		net.greenjab.nekomasfixed.render.entity.ClearItemFrameModels.init();

		FMLClientSetupEvent.getBus(bus).addListener(NekomasFixedClient::clientSetup);
		RegisterColorHandlersEvent.Block.BUS.addListener(NekomasFixedClient::registerColors);
		RegisterClientTooltipComponentFactoriesEvent.BUS.addListener(NekomasFixedClient::registerTooltips);
		net.minecraftforge.client.event.RegisterClientReloadListenersEvent.BUS.addListener(e -> e.registerReloadListener((net.minecraft.server.packs.resources.ResourceManagerReloadListener) manager -> net.greenjab.nekomasfixed.render.other.TintedGlint.clearCache()));
	}

	public static void registerConfigScreen(FMLJavaModLoadingContext context) {
		context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
				() -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> new InGameEditScreen(parent, mc.level == null)));
		ClientPlayerNetworkEvent.LoggingOut.BUS.addListener(e -> {
			if (!Minecraft.getInstance().hasSingleplayerServer()) ModConfigValues.resetToDefaults();
		});
	}

	private static void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(ScreenHandlerRegistry.KILN_SCREEN_HANDLER, KilnScreen::new);
			MenuScreens.register(ScreenHandlerRegistry.PYROTECHNICS_TABLE_HANDLER, PyrotechnicsTableScreen::new);

			for (Block block : new Block[]{
					BlockRegistry.AMBER_STAINED_GLASS,
					BlockRegistry.AQUA_STAINED_GLASS,
					BlockRegistry.INDIGO_STAINED_GLASS,
					BlockRegistry.MAROON_STAINED_GLASS,
					BlockRegistry.AMBER_STAINED_GLASS_PANE,
					BlockRegistry.AQUA_STAINED_GLASS_PANE,
					BlockRegistry.INDIGO_STAINED_GLASS_PANE,
					BlockRegistry.MAROON_STAINED_GLASS_PANE
			}) {
				ItemBlockRenderTypes.setRenderLayer(block, ChunkSectionLayer.TRANSLUCENT);
				ItemBlockRenderTypes.TYPE_BY_BLOCK.put(block, ChunkSectionLayer.TRANSLUCENT);
			}

			ItemBlockRenderTypes.setRenderLayer(BlockRegistry.GHOST_PEPPER_SHRUB, ChunkSectionLayer.CUTOUT);
			ItemBlockRenderTypes.TYPE_BY_BLOCK.put(BlockRegistry.GHOST_PEPPER_SHRUB, ChunkSectionLayer.CUTOUT);
			ItemBlockRenderTypes.setRenderLayer(BlockRegistry.CORRUPTED_BEACON, ChunkSectionLayer.TRANSLUCENT);
			ItemBlockRenderTypes.TYPE_BY_BLOCK.put(BlockRegistry.CORRUPTED_BEACON, ChunkSectionLayer.TRANSLUCENT);
		});
	}

	private static void registerTooltips(RegisterClientTooltipComponentFactoriesEvent event) {
		event.register(QuiverTooltip.class, tooltip -> new ClientQuiverTooltip(tooltip.contents()));
	}

	private static void registerColors(RegisterColorHandlersEvent.Block event) {
		event.register((state, world, pos, tintIndex) -> {
			if (state != null) {
				return SoupCauldronBlock.getTintIndex(world, pos, tintIndex);
			} else {
				return 0;
			}
		}, BlockRegistry.SOUP_CAULDRON);
	}
}

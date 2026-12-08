package net.greenjab.nekomasfixed.registries;

import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.block.entity.CorruptedBeaconBlockEntity;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.greenjab.nekomasfixed.render.block.entity.*;
import net.minecraftforge.client.event.EntityRenderersEvent;

public class BlockEntityRendererRegistry {

    public static void registerBlockEntityRenderer() {
        System.out.println("register BlockEntityRenderer");
        EntityRenderersEvent.RegisterRenderers.BUS.addListener(BlockEntityRendererRegistry::registerRenderers);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.CLAM_BLOCK_ENTITY, ClamBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.CLOCK_BLOCK_ENTITY, ClockBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.CORRUPTED_BEACON_BLOCK_ENTITY, context -> new BeaconRenderer<CorruptedBeaconBlockEntity>());
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.ENDERMAN_HEAD_BLOCK_ENTITY, EndermanHeadBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.HOLLOW_LOG_BLOCK_ENTITY, HollowLogBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.SOUP_CAULDRON_BLOCK_ENTITY,SoupCauldronBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.TERRACOTTA_DECORATED_POT_BLOCK_ENTITY, TerracottaDecoratedPotBlockEntityRenderer::new);
        e.registerBlockEntityRenderer(BlockEntityTypeRegistry.STACKED_CAKE_BLOCK_ENTITY,StackedCakeBlockEntityRenderer::new);
    }
}

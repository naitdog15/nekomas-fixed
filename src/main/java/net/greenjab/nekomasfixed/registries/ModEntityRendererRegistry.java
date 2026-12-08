package net.greenjab.nekomasfixed.registries;

import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.render.entity.*;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.TippableArrowRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;

public class ModEntityRendererRegistry {

    public static void registerEntityRenderer() {
        System.out.println("register EntityRenderer");
        EntityRenderersEvent.RegisterRenderers.BUS.addListener(ModEntityRendererRegistry::registerRenderers);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(EntityTypeRegistry.FAKE_BOAT, FakeBoatEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.BIG_ACACIA_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_ACACIA_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_BAMBOO_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_BAMBOO_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_BIRCH_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_BIRCH_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_CHERRY_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_CHERRY_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_DARK_OAK_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_DARK_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_JUNGLE_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_JUNGLE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_MANGROVE_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_MANGROVE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_OAK_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_PALE_OAK_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_PALE_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_SPRUCE_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_SPRUCE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BIG_BAOBAB_BOAT, context -> new BigBoatEntityRenderer<>(context, ModEntityLayerRegistry.BIG_BAOBAB_BOAT));

        e.registerEntityRenderer(EntityTypeRegistry.HUGE_ACACIA_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_ACACIA_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_BAMBOO_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_BAMBOO_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_BIRCH_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_BIRCH_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_CHERRY_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_CHERRY_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_DARK_OAK_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_DARK_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_JUNGLE_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_JUNGLE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_MANGROVE_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_MANGROVE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_OAK_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_PALE_OAK_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_PALE_OAK_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_SPRUCE_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_SPRUCE_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.HUGE_BAOBAB_BOAT, context -> new HugeBoatEntityRenderer(context, ModEntityLayerRegistry.HUGE_BAOBAB_BOAT));

        e.registerEntityRenderer(EntityTypeRegistry.BAOBAB_BOAT, context -> new BoatRenderer(context, ModEntityLayerRegistry.BAOBAB_BOAT));
        e.registerEntityRenderer(EntityTypeRegistry.BAOBAB_CHEST_BOAT, context -> new BoatRenderer(context, ModEntityLayerRegistry.BAOBAB_CHEST_BOAT));

        e.registerEntityRenderer(EntityTypeRegistry.TARGET_DUMMY, TargetDummyEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.SPEAR, SpearEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.WILDFIRE_TRIDENT, WildfireTridentEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.FIRE_BOMB, FireBombEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.SLINGSHOT_PROJECTILE, ThrownItemRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.SLOWNESS_SNOWBALL, ThrownItemRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.CUSTOM_ARROW, TippableArrowRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.CLEAR_ITEM_FRAME, ItemFrameRenderer::new);


        e.registerEntityRenderer(EntityTypeRegistry.WILDFIRE, WildfireEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.TERMITE, TermiteRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.MOOBLOOM, MoobloomEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.SUSPICIOUS_SPIDER, SuspiciousSpiderEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.DRENCHED, DrenchedEntityRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.DERELICT, DerelictRenderer::new);
        e.registerEntityRenderer(EntityTypeRegistry.RIME, RimeRenderer::new);

    }
}

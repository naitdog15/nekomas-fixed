package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.registry.block.cauldron.SoupCauldronBlock;
import net.greenjab.nekomasfixed.registry.block.entity.SoupCauldronBlockEntity;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NekomasFixedClient {
    public static final ResourceLocation SLINGSHOT_PULLING = NekomasFixed.id("item/slingshot_pulling");

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(ItemRegistry.WILDFIRE_SHIELD.get(), NekomasFixed.id("blocking"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
            // vanilla registers "throwing" for the trident only
            ItemProperties.register(ItemRegistry.WILDFIRE_TRIDENT.get(), NekomasFixed.id("throwing"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
            // vanilla registers "filled" for the bundle only
            for (Item bundle : new Item[]{ItemRegistry.AMBER_BUNDLE.get(), ItemRegistry.AQUA_BUNDLE.get(),
                    ItemRegistry.INDIGO_BUNDLE.get(), ItemRegistry.MAROON_BUNDLE.get()}) {
                ItemProperties.register(bundle, new ResourceLocation("filled"),
                        (stack, level, entity, seed) -> BundleItem.getFullnessDisplay(stack));
            }
            ItemProperties.register(ItemRegistry.SLINGSHOT.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
            ItemProperties.register(ItemRegistry.SLINGSHOT.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> entity != null && entity.getUseItem() == stack
                            ? (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 10.0F : 0.0F);
            ItemProperties.register(ItemRegistry.QUIVER.get(), new ResourceLocation("filled"),
                    (stack, level, entity, seed) -> net.greenjab.nekomasfixed.registry.item.quiver.QuiverItem.getFullness(stack));
        });
    }

    @SubscribeEvent
    public static void onRegisterAdditional(ModelEvent.RegisterAdditional event) {
        event.register(SLINGSHOT_PULLING);
        net.greenjab.nekomasfixed.render.entity.ClearItemFrameModels.register(event);
    }

    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register(NekomasFixedClient::soup, BlockRegistry.SOUP_CAULDRON.get());
    }

    public static int soup(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
        if (level == null || pos == null) return -1;
        if (level.getBlockEntity(pos) instanceof SoupCauldronBlockEntity soupCauldronBlockEntity) {
            float f = soupCauldronBlockEntity.getOpenNess(0);
            int s = SoupCauldronBlock.blendFoodColors(soupCauldronBlockEntity.getInputs());
            int w = BiomeColors.getAverageWaterColor(level, pos);
            return ((int) (f * (s >> 16 & 255) + (1 - f) * (w >> 16 & 255)) << 16)
                    | ((int) (f * (s >> 8 & 255) + (1 - f) * (w >> 8 & 255)) << 8)
                    | (int) (f * (s & 255) + (1 - f) * (w & 255)) - (int) Math.pow(2, 24);
        } else return BiomeColors.getAverageWaterColor(level, pos);
    }
}

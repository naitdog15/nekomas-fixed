package net.greenjab.nekomasfixed.compat.vanillabackport;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.compat.CompatMods;
import net.greenjab.nekomasfixed.config.NekomasFixedClientConfig;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.RegistryObject;

import java.lang.reflect.Method;

@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class GhastHarnessTextures {

    private static final String HANDLER = "com.blackgear.vanillabackport.client.level.entities.layer.GhastHarnessHandler";
    private static final String TEXTURE_PATH = "textures/entity/ghast/harness/";

    private GhastHarnessTextures() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        if (!CompatMods.vanillaBackportHarnesses()
                || !NekomasFixedClientConfig.HARNESS_RENDERING.get()) {
            return;
        }
        event.enqueueWork(GhastHarnessTextures::register);
    }

    public static void register() {
        try {
            Method handoff = Class.forName(HANDLER).getMethod("register", ItemStack.class, ResourceLocation.class);
            put(handoff, ItemRegistry.AMBER_HARNESS, "amber_harness");
            put(handoff, ItemRegistry.AQUA_HARNESS, "aqua_harness");
            put(handoff, ItemRegistry.INDIGO_HARNESS, "indigo_harness");
            put(handoff, ItemRegistry.MAROON_HARNESS, "maroon_harness");
        } catch (Throwable failure) {
            NekomasFixed.LOGGER.warn("No {} in the installed Vanilla Backport, so the four harnesses "
                    + "will render untextured. A newer build of it supplies one.", HANDLER);
        }
    }

    private static void put(Method handoff, RegistryObject<Item> harness, String name)
            throws ReflectiveOperationException {
        if (!harness.isPresent()) {
            return;
        }
        handoff.invoke(null, new ItemStack(harness.get()), NekomasFixed.id(TEXTURE_PATH + name + ".png"));
    }
}

package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.network.SyncHandler;
import net.greenjab.nekomasfixed.network.ServerFlags;
import net.greenjab.nekomasfixed.config.NekomasFixedConfig;
import net.minecraftforge.server.ServerLifecycleHooks;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraft.server.MinecraftServer;
import net.greenjab.nekomasfixed.registry.block.cauldron.CauldronBehaviour;
import net.greenjab.nekomasfixed.registry.item.CustomArrowItem;
import net.greenjab.nekomasfixed.registry.other.DyedBrushBehaviour;
import net.greenjab.nekomasfixed.registry.registries.ColoredSlabStairsRegistry;
import net.greenjab.nekomasfixed.util.AllDyes;
import net.greenjab.nekomasfixed.util.ItemDyeMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

import java.util.Map;

// no EntityAttributeCreationEvent handler: EntityAttributesAndSpawns owns it
@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModBusEvents {
    private ModBusEvents() {
    }

    @SubscribeEvent
    public static void onConfigLoad(ModConfigEvent.Loading event) {
        refreshFlags(event);
    }

    @SubscribeEvent
    public static void onConfigReload(ModConfigEvent.Reloading event) {
        refreshFlags(event);
    }

    private static void refreshFlags(ModConfigEvent event) {
        if (event.getConfig().getSpec() != NekomasFixedConfig.SPEC) {
            return;
        }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            ServerFlags.fromSpec();
            return;
        }
        server.execute(() -> {
            ServerFlags.fromRunningServer();
            SyncHandler.CHANNEL.send(PacketDistributor.ALL.noArg(), ServerFlags.asPayload());
        });
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            CauldronBehaviour.register();
            registerDyedBrushDispenserBehaviour();
            CustomArrowItem.registerDispenserBehaviour();
            ColoredSlabStairsRegistry.setFlammable();
        });
    }

    // must wait for common setup: ItemDyeMap's static init reads RegistryObjects
    private static void registerDyedBrushDispenserBehaviour() {
        for (Map.Entry<AllDyes, Item> entry : ItemDyeMap.BRUSH.entrySet()) {
            DispenserBlock.registerBehavior(entry.getValue(), new DyedBrushBehaviour());
        }
    }
}

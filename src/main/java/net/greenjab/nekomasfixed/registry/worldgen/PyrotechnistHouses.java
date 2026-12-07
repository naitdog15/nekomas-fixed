package net.greenjab.nekomasfixed.registry.worldgen;

import java.util.List;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PyrotechnistHouses {

    private PyrotechnistHouses() {
    }

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        RegistryAccess access = event.getServer().registryAccess();
        Registry<StructureTemplatePool> pools = access.registryOrThrow(Registries.TEMPLATE_POOL);
        Registry<StructureProcessorList> processors = access.registryOrThrow(Registries.PROCESSOR_LIST);
        for (String biome : List.of("plains", "desert", "savanna", "snowy", "taiga")) {
            StructureTemplatePool pool = pools.get(ResourceLocation.withDefaultNamespace("village/" + biome + "/houses"));
            if (pool == null) continue;
            ResourceKey<StructureProcessorList> key = biome.equals("plains") ? ProcessorLists.MOSSIFY_10_PERCENT
                    : ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.withDefaultNamespace("empty"));
            StructurePoolElement house = StructurePoolElement
                    .legacy(NekomasFixed.id("village/" + biome + "/pyrotechnist_house_" + biome).toString(), processors.getHolderOrThrow(key))
                    .apply(StructureTemplatePool.Projection.RIGID);
            pool.templates.add(house);
            pool.templates.add(house);
        }
    }
}

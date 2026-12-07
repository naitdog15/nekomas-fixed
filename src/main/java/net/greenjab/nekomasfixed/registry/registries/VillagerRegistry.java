package net.greenjab.nekomasfixed.registry.registries;

import com.google.common.collect.ImmutableSet;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class VillagerRegistry {
    private VillagerRegistry() {
    }

    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, NekomasFixed.NAMESPACE);
    public static final DeferredRegister<VillagerProfession> PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, NekomasFixed.NAMESPACE);

    public static final ResourceKey<PoiType> PYROTECHNIST_POI_KEY =
            ResourceKey.create(net.minecraft.core.registries.Registries.POINT_OF_INTEREST_TYPE, NekomasFixed.id("pyrotechnist_poi"));

    public static final RegistryObject<PoiType> PYROTECHNIST_POI = POI_TYPES.register("pyrotechnist_poi",
            () -> new PoiType(ImmutableSet.copyOf(BlockRegistry.PYROTECHNICS_TABLE.get().getStateDefinition().getPossibleStates()), 1, 1));

    public static final RegistryObject<VillagerProfession> PYROTECHNIST = PROFESSIONS.register("pyrotechnist",
            () -> new VillagerProfession("pyrotechnist", holder -> holder.is(PYROTECHNIST_POI_KEY), holder -> holder.is(PYROTECHNIST_POI_KEY),
                    ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_WEAPONSMITH));
}

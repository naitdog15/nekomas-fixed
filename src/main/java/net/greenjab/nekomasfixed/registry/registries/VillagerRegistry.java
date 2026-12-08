package net.greenjab.nekomasfixed.registry.registries;

import com.google.common.collect.ImmutableSet;
import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.mixin.accessor.StructureTemplatePoolAccessor;
import net.greenjab.nekomasfixed.util.LoadedCrossbowModifier;
import net.greenjab.nekomasfixed.util.RandomDyeModifier;
import net.greenjab.nekomasfixed.util.RandomFireworkModifier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.entity.npc.villager.VillagerTrades;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;

import java.util.List;
import java.util.Optional;

public class VillagerRegistry {
    public static final ResourceKey<PoiType> PYROTECHNIST_POI_KEY = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, NekomasFixed.id("pyrotechnist_poi"));
    public static final ResourceKey<VillagerProfession> PYROTECHNIST = ResourceKey.create(Registries.VILLAGER_PROFESSION, NekomasFixed.id("pyrotechnist"));

    static {
        ModRegistry.whenRegistering(Registries.POINT_OF_INTEREST_TYPE, event ->
                ModRegistry.add(Registries.POINT_OF_INTEREST_TYPE, PYROTECHNIST_POI_KEY,
                        new PoiType(ImmutableSet.copyOf(BlockRegistry.PYROTECHNICS_TABLE.getStateDefinition().getPossibleStates()), 1, 1)));
        ModRegistry.whenRegistering(Registries.VILLAGER_PROFESSION, event ->
                ModRegistry.add(Registries.VILLAGER_PROFESSION, PYROTECHNIST,
                        new VillagerProfession(Component.translatable("entity.nekomasfixed.villager.pyrotechnist"),
                                holder -> holder.is(PYROTECHNIST_POI_KEY), holder -> holder.is(PYROTECHNIST_POI_KEY),
                                ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_WEAPONSMITH)));
    }

    public static void registerVillagers() {
        System.out.println("register Villagers");
    }

    public static void onTrades(VillagerTradesEvent event) {
        if (!event.getType().equals(PYROTECHNIST)) return;
        List<VillagerTrades.ItemListing> novice = event.getTrades().get(1);
        novice.add(trade(Items.GUNPOWDER, 4, Items.EMERALD, 1, 10, 2, 0.05F));
        novice.add(trade(Items.EMERALD, 1, Items.FIRE_CHARGE, 4, 10, 2, 0.05F));
        novice.add(trade(Items.GOLD_NUGGET, 27, Items.EMERALD, 1, 10, 4, 0.05F));
        novice.add(trade(Items.FEATHER, 24, Items.EMERALD, 1, 10, 2, 0.05F));

        List<VillagerTrades.ItemListing> apprentice = event.getTrades().get(2);
        apprentice.add(trade(Items.PAPER, 24, Items.EMERALD, 1, 16, 10, 0.05F));
        apprentice.add(trade(Items.EMERALD, 1, Items.GLOWSTONE_DUST, 1, 12, 10, 0.05F));
        apprentice.add(trade(Items.DIAMOND, 1, Items.EMERALD, 1, 12, 10, 0.05F));
        apprentice.add(trade(Items.EMERALD, 1, Items.FLINT_AND_STEEL, 1, 12, 10, 0.2F));
        apprentice.add(trade(Items.EMERALD, 1, ItemRegistry.REDSTONE_STRIKER, 1, 12, 10, 0.2F));

        List<VillagerTrades.ItemListing> journeyman = event.getTrades().get(3);
        journeyman.add((level, trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2),
                RandomFireworkModifier.randomize(new ItemStack(Items.FIREWORK_ROCKET), random), 12, 10, 0.05F));
        journeyman.add((level, trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1),
                RandomFireworkModifier.randomize(new ItemStack(Items.FIREWORK_STAR), random), 12, 10, 0.05F));
        journeyman.add(trade(Items.EMERALD, 8, Items.CREEPER_BANNER_PATTERN, 1, 12, 15, 0.05F));
        journeyman.add((level, trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1),
                RandomDyeModifier.randomize(new ItemStack(Items.WHITE_DYE, 4), random), 12, 10, 0.05F));

        List<VillagerTrades.ItemListing> expert = event.getTrades().get(4);
        expert.add(trade(Items.EMERALD, 1, Items.REDSTONE_TORCH, 8, 12, 15, 0.05F));
        expert.add(trade(Items.COAL_BLOCK, 2, Items.EMERALD, 1, 12, 15, 0.05F));
        expert.add(trade(Items.BLAZE_ROD, 3, Items.EMERALD, 1, 12, 15, 0.05F));
        expert.add(trade(Items.EMERALD, 3, Items.CROSSBOW, 1, 12, 15, 0.2F));

        List<VillagerTrades.ItemListing> master = event.getTrades().get(5);
        master.add(trade(Items.EMERALD, 4, Items.TNT, 1, 12, 20, 0.05F));
        master.add(trade(Items.EMERALD, 7, Items.TNT_MINECART, 1, 8, 20, 0.05F));
        master.add(VillagerRegistry::loadedCrossbow);
        master.add(trade(Items.EMERALD, 2, Items.WIND_CHARGE, 4, 8, 30, 0.05F));
    }

    public static void addHouses(ServerAboutToStartEvent event) {
        RegistryAccess access = event.getServer().registryAccess();
        Registry<StructureTemplatePool> pools = access.lookupOrThrow(Registries.TEMPLATE_POOL);
        Registry<StructureProcessorList> processors = access.lookupOrThrow(Registries.PROCESSOR_LIST);
        for (String biome : List.of("plains", "desert", "savanna", "snowy", "taiga")) {
            StructureTemplatePool pool = pools.getValue(Identifier.withDefaultNamespace("village/" + biome + "/houses"));
            if (pool == null) continue;
            ResourceKey<StructureProcessorList> key = biome.equals("plains") ? ProcessorLists.MOSSIFY_10_PERCENT
                    : ResourceKey.create(Registries.PROCESSOR_LIST, Identifier.withDefaultNamespace("empty"));
            Holder<StructureProcessorList> processor = processors.getOrThrow(key);
            StructurePoolElement house = StructurePoolElement
                    .legacy(NekomasFixed.id("village/" + biome + "/pyrotechnist_house_" + biome).toString(), processor)
                    .apply(StructureTemplatePool.Projection.RIGID);
            ((StructureTemplatePoolAccessor) pool).nekomasfixed$templates().add(house);
            ((StructureTemplatePoolAccessor) pool).nekomasfixed$templates().add(house);
        }
    }

    private static VillagerTrades.ItemListing trade(Item cost, int costCount, Item result, int count, int maxUses, int xp, float priceMultiplier) {
        return (level, trader, random) -> new MerchantOffer(new ItemCost(cost, costCount), new ItemStack(result, count), maxUses, xp, priceMultiplier);
    }

    private static MerchantOffer loadedCrossbow(ServerLevel level, Entity trader, RandomSource random) {
        ItemStack crossbow = LoadedCrossbowModifier.load(new ItemStack(Items.CROSSBOW), level.registryAccess(), random);
        return new MerchantOffer(new ItemCost(Items.EMERALD, 12), Optional.of(new ItemCost(Items.CROSSBOW)), crossbow, 6, 30, 0.2F);
    }
}

package net.greenjab.nekomasfixed.registry.other;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.List;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.loottable.RandomDyeModifier;
import net.greenjab.nekomasfixed.registry.loottable.RandomFireworkModifier;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.VillagerRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.util.RandomSource;
import net.minecraftforge.common.BasicItemListing;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PyrotechnistTrades {

    private PyrotechnistTrades() {
    }

    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() != VillagerRegistry.PYROTECHNIST.get()) return;
        Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

        List<VillagerTrades.ItemListing> novice = trades.get(1);
        novice.add(trade(Items.GUNPOWDER, 4, Items.EMERALD, 1, 10, 2, 0.05F));
        novice.add(trade(Items.EMERALD, 1, Items.FIRE_CHARGE, 4, 10, 2, 0.05F));
        novice.add(trade(Items.GOLD_NUGGET, 27, Items.EMERALD, 1, 10, 4, 0.05F));
        novice.add(trade(Items.FEATHER, 24, Items.EMERALD, 1, 10, 2, 0.05F));

        List<VillagerTrades.ItemListing> apprentice = trades.get(2);
        apprentice.add(trade(Items.PAPER, 24, Items.EMERALD, 1, 16, 10, 0.05F));
        apprentice.add(trade(Items.EMERALD, 1, Items.GLOWSTONE_DUST, 1, 12, 10, 0.05F));
        apprentice.add(trade(Items.DIAMOND, 1, Items.EMERALD, 1, 12, 10, 0.05F));
        apprentice.add(trade(Items.EMERALD, 1, Items.FLINT_AND_STEEL, 1, 12, 10, 0.2F));
        apprentice.add(trade(Items.EMERALD, 1, ItemRegistry.REDSTONE_STRIKER.get(), 1, 12, 10, 0.2F));

        List<VillagerTrades.ItemListing> journeyman = trades.get(3);
        journeyman.add((trader, random) -> new MerchantOffer(new ItemStack(Items.EMERALD, 2),
                RandomFireworkModifier.randomize(new ItemStack(Items.FIREWORK_ROCKET), random), 12, 10, 0.05F));
        journeyman.add((trader, random) -> new MerchantOffer(new ItemStack(Items.EMERALD, 1),
                RandomFireworkModifier.randomize(new ItemStack(Items.FIREWORK_STAR), random), 12, 10, 0.05F));
        journeyman.add(trade(Items.EMERALD, 8, Items.CREEPER_BANNER_PATTERN, 1, 12, 15, 0.05F));
        journeyman.add((trader, random) -> new MerchantOffer(new ItemStack(Items.EMERALD, 1),
                RandomDyeModifier.randomize(new ItemStack(Items.WHITE_DYE, 4), random), 12, 10, 0.05F));

        List<VillagerTrades.ItemListing> expert = trades.get(4);
        expert.add(trade(Items.EMERALD, 1, Items.REDSTONE_TORCH, 8, 12, 15, 0.05F));
        expert.add(trade(Items.COAL_BLOCK, 2, Items.EMERALD, 1, 12, 15, 0.05F));
        expert.add(trade(Items.BLAZE_ROD, 3, Items.EMERALD, 1, 12, 15, 0.05F));
        expert.add(trade(Items.EMERALD, 3, Items.CROSSBOW, 1, 12, 15, 0.2F));

        List<VillagerTrades.ItemListing> master = trades.get(5);
        master.add(trade(Items.EMERALD, 4, Items.TNT, 1, 12, 20, 0.05F));
        master.add(trade(Items.EMERALD, 7, Items.TNT_MINECART, 1, 8, 20, 0.05F));
        master.add(PyrotechnistTrades::loadedCrossbow);
        Item windCharge = ForgeRegistries.ITEMS.getValue(new ResourceLocation("ntrials", "wind_charge"));
        if (windCharge != null && windCharge != Items.AIR) {
            master.add(trade(Items.EMERALD, 2, windCharge, 4, 8, 30, 0.05F));
        }
    }

    private static VillagerTrades.ItemListing trade(Item cost, int costCount, Item result, int count, int maxUses, int xp, float priceMultiplier) {
        return new BasicItemListing(new ItemStack(cost, costCount), new ItemStack(result, count), maxUses, xp, priceMultiplier);
    }

    private static MerchantOffer loadedCrossbow(net.minecraft.world.entity.Entity trader, RandomSource random) {
        FireworkRocketItem.Shape[] shapes = FireworkRocketItem.Shape.values();
        FireworkRocketItem.Shape shape = shapes[random.nextInt(shapes.length)];
        int[] colors = {random.nextInt(0xFFFFFF), random.nextInt(0xFFFFFF)};

        ItemStack rocket = new ItemStack(Items.FIREWORK_ROCKET);
        CompoundTag fireworks = rocket.getOrCreateTagElement(FireworkRocketItem.TAG_FIREWORKS);
        fireworks.putByte(FireworkRocketItem.TAG_FLIGHT, (byte) 3);
        ListTag explosions = new ListTag();
        explosions.add(RandomFireworkModifier.explosion(shape, colors, true, true));
        fireworks.put(FireworkRocketItem.TAG_EXPLOSIONS, explosions);

        ItemStack crossbow = new ItemStack(Items.CROSSBOW);
        CompoundTag tag = crossbow.getOrCreateTag();
        ListTag projectiles = new ListTag();
        projectiles.add(rocket.save(new CompoundTag()));
        tag.put("ChargedProjectiles", projectiles);
        tag.putBoolean("Charged", true);
        if (random.nextBoolean()) {
            crossbow.enchant(Enchantments.QUICK_CHARGE, 2);
        } else {
            crossbow.enchant(Enchantments.MULTISHOT, 1);
        }

        return new MerchantOffer(new ItemStack(Items.EMERALD, 12), new ItemStack(Items.CROSSBOW), crossbow, 6, 30, 0.2F);
    }
}

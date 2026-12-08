package net.greenjab.nekomasfixed.util;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.IntList;
import net.greenjab.nekomasfixed.registry.registries.LootFunctionRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

import java.util.List;

public class LoadedCrossbowModifier implements LootItemFunction {
    public static final MapCodec<LoadedCrossbowModifier> CODEC = MapCodec.unit(LoadedCrossbowModifier::new);

    @Override
    public LootItemFunctionType<LoadedCrossbowModifier> getType() {
        return LootFunctionRegistry.LOADED_CROSSBOW;
    }

    @Override
    public ItemStack apply(ItemStack stack, LootContext context) {
        return load(stack, context.getLevel().registryAccess(), context.getRandom());
    }

    public static ItemStack load(ItemStack crossbow, HolderLookup.Provider registries, RandomSource random) {
        FireworkExplosion.Shape shape = FireworkExplosion.Shape.values()[random.nextInt(FireworkExplosion.Shape.values().length)];
        FireworkExplosion explosion = new FireworkExplosion(shape, IntList.of(random.nextInt(0xFFFFFF), random.nextInt(0xFFFFFF)), IntList.of(), true, true);
        ItemStack rocket = new ItemStack(Items.FIREWORK_ROCKET);
        rocket.set(DataComponents.FIREWORKS, new Fireworks(3, List.of(explosion)));
        crossbow.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.of(rocket));

        boolean quickCharge = random.nextBoolean();
        ResourceKey<Enchantment> key = quickCharge ? Enchantments.QUICK_CHARGE : Enchantments.MULTISHOT;
        crossbow.enchant(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key), quickCharge ? 2 : 1);
        return crossbow;
    }
}

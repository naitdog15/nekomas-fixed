package net.greenjab.nekomasfixed.registry.registries;

import com.mojang.serialization.MapCodec;
import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.util.LoadedCrossbowModifier;
import net.greenjab.nekomasfixed.util.RandomDyeModifier;
import net.greenjab.nekomasfixed.util.RandomFireworkModifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

public class LootFunctionRegistry {
    public static final LootItemFunctionType<RandomFireworkModifier> RANDOM_FIREWORK = register("random_firework", RandomFireworkModifier.CODEC);
    public static final LootItemFunctionType<RandomDyeModifier> RANDOM_DYE = register("random_dye", RandomDyeModifier.CODEC);
    public static final LootItemFunctionType<LoadedCrossbowModifier> LOADED_CROSSBOW = register("loaded_crossbow", LoadedCrossbowModifier.CODEC);

    private static <T extends LootItemFunction> LootItemFunctionType<T> register(String name, MapCodec<T> codec) {
        return ModRegistry.add(Registries.LOOT_FUNCTION_TYPE, NekomasFixed.id(name), new LootItemFunctionType<>(codec));
    }

    public static void registerLootFunctions() {
        System.out.println("register LootFunctions");
    }
}

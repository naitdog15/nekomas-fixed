package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.loottable.RandomDyeModifier;
import net.greenjab.nekomasfixed.registry.loottable.RandomFireworkModifier;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class LootFunctionRegistry {
    private LootFunctionRegistry() {
    }

    public static final DeferredRegister<LootItemFunctionType> LOOT_FUNCTIONS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.LOOT_FUNCTION_TYPE, NekomasFixed.NAMESPACE);

    public static final RegistryObject<LootItemFunctionType> RANDOM_FIREWORK =
            LOOT_FUNCTIONS.register("random_firework", () -> new LootItemFunctionType(new RandomFireworkModifier.Serializer()));

    public static final RegistryObject<LootItemFunctionType> RANDOM_DYE =
            LOOT_FUNCTIONS.register("random_dye", () -> new LootItemFunctionType(new RandomDyeModifier.Serializer()));
}

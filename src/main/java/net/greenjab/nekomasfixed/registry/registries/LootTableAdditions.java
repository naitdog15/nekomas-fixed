package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.loot.AdditionLootModifier;
import net.minecraftforge.registries.ForgeRegistries;

public class LootTableAdditions {

    public static void registerLootTableAdds() {
        System.out.println("register LootTableAdds");

        ModRegistry.add(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, NekomasFixed.id("addition"), AdditionLootModifier.CODEC);
        ModRegistry.add(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, NekomasFixed.id("effects_drop"), net.greenjab.nekomasfixed.registry.loot.EffectsDropLootModifier.CODEC);
    }
}

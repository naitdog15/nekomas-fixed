package net.greenjab.nekomasfixed.registry.loottable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.util.options.Option;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public record ConfigCondition(String option) implements LootItemCondition {
    public static final MapCodec<ConfigCondition> CODEC = RecordCodecBuilder.mapCodec(i ->
            i.group(Codec.STRING.fieldOf("option").forGetter(ConfigCondition::option))
                    .apply(i, ConfigCondition::new));
    public static final LootItemConditionType TYPE = new LootItemConditionType(CODEC);

    public static void register() {
        ModRegistry.add(Registries.LOOT_CONDITION_TYPE, NekomasFixed.id("config"), TYPE);
    }

    @Override
    public boolean test(LootContext context) {
        Option<?> o = ModConfigValues.find(option);
        return o != null && o.get() instanceof Boolean b && b;
    }

    @Override
    public LootItemConditionType getType() {
        return TYPE;
    }
}

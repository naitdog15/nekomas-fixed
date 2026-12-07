package net.greenjab.nekomasfixed.registry.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings.SpawnerData;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo.BiomeInfo;

public record CreatureSpawnsBiomeModifier(HolderSet<Biome> biomes, int weight, SpawnerData spawner) implements BiomeModifier {
    public static final MapCodec<CreatureSpawnsBiomeModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(CreatureSpawnsBiomeModifier::biomes),
            Codec.INT.fieldOf("weight").forGetter(CreatureSpawnsBiomeModifier::weight),
            SpawnerData.CODEC.codec().fieldOf("spawner").forGetter(CreatureSpawnsBiomeModifier::spawner)
    ).apply(instance, CreatureSpawnsBiomeModifier::new));

    @Override
    public void modify(Holder<Biome> biome, Phase phase, BiomeInfo.Builder builder) {
        if (phase == Phase.ADD && biomes.contains(biome)) {
            builder.getMobSpawnSettings().addSpawn(MobCategory.CREATURE, weight, spawner);
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}

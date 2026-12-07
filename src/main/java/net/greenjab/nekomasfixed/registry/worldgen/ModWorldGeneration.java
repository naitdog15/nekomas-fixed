package net.greenjab.nekomasfixed.registry.worldgen;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.worldgen.feature.ClamFeature;
import net.greenjab.nekomasfixed.registry.worldgen.feature.GeyserBlockFeature;
import net.greenjab.nekomasfixed.registry.worldgen.feature.TermiteMoundFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraftforge.registries.ForgeRegistries;

public class ModWorldGeneration {
    public static void generateModWorldGen() {
        ModRegistry.add(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, NekomasFixed.id("creature_spawns"), CreatureSpawnsBiomeModifier.CODEC);
    }

    public static final Feature<CountConfiguration> CLAM_FEATURE = registerFeature("clam", new ClamFeature(CountConfiguration.CODEC));
    public static final TermiteMoundFeature MOUND_FEATURE = registerFeature("mound", new TermiteMoundFeature(SimpleBlockConfiguration.CODEC));
    public static final GeyserBlockFeature GEYSER_FEATURE = registerFeature("geyser_feature", new GeyserBlockFeature(SimpleBlockConfiguration.CODEC));
    private static <C extends FeatureConfiguration, F extends Feature<C>> F registerFeature(String name, F feature) {
        return ModRegistry.add(Registries.FEATURE, NekomasFixed.id(name), feature);
    }
}

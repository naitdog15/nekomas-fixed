package net.greenjab.nekomasfixed.registry.worldgen;

import net.greenjab.nekomasfixed.registry.entity.DrenchedEntity;
import net.greenjab.nekomasfixed.registry.entity.SuspiciousSpiderEntity;
import net.greenjab.nekomasfixed.registry.entity.WildFire.WildfireEntity;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent.Operation;

public class BiomeAdditions {
    public static void addSpawns(){
        SpawnPlacementRegisterEvent.BUS.addListener(BiomeAdditions::registerPlacements);
    }

    private static void registerPlacements(SpawnPlacementRegisterEvent event) {
        event.register(EntityTypeRegistry.WILDFIRE, SpawnPlacementTypes.IN_LAVA, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildfireEntity::canSpawn, Operation.REPLACE);
        event.register(EntityTypeRegistry.SUSPICIOUS_SPIDER, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SuspiciousSpiderEntity::canSpawn, Operation.REPLACE);
        event.register(EntityTypeRegistry.RIME, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkSurfaceMonstersSpawnRules, Operation.REPLACE);
        event.register(EntityTypeRegistry.DERELICT, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkSurfaceMonstersSpawnRules, Operation.REPLACE);
        event.register(EntityTypeRegistry.DRENCHED, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DrenchedEntity::canSpawn, Operation.REPLACE);
    }
}

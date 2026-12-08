package net.greenjab.nekomasfixed.registry.worldgen.feature;

import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import com.mojang.serialization.Codec;
import net.greenjab.nekomasfixed.registry.block.entity.TermitehiveBlockEntity;
import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class TermiteMoundFeature extends Feature<SimpleBlockConfiguration> {
    public TermiteMoundFeature(Codec<SimpleBlockConfiguration> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SimpleBlockConfiguration> context) {
        if (!ModConfigValues.generateMound.get()) return false;
        WorldGenLevel world = context.level();
        RandomSource random = context.random();
        int height = random.nextInt(2)+6;
        BlockPos start = context.origin();

        int x,y,z;
        if (!world.getBlockState(start.below()).isRedstoneConductor(world, start.below())) {
            return false;
        }
        if (!world.getBlockState(start).isAir()) {
            return false;
        }

        float maxRadius = 3.5f - random.nextFloat() * 1.5f;

        for (y = 0; y < height-2; y++) {
            float r = maxRadius * (1 - (y / (float) height) ) - (y/(float)height);
            for (x = -(int)maxRadius; x <= maxRadius; x++) {
                for (z = -(int)maxRadius; z <= maxRadius; z++) {
                    float distSq = x * x + z * z;
                    if (distSq <= r * r) {
                        BlockPos pos = start.offset(x, y, z);

                        boolean isSurface = distSq >= (r - 1) * (r - 1);
                        boolean isSupported = world.getBlockState(pos.below()).isRedstoneConductor(world, pos.below()) && !world.getBlockState(pos.below()).is(BlockTags.REPLACEABLE);

                        if (isSurface && random.nextInt(4) == 0 && isSupported) {
                            world.setBlock(pos, BlockRegistry.TERMITE_HIVE.defaultBlockState(), 3);
                            world.getBlockEntity(pos, BlockEntityTypeRegistry.TERMITE_HIVE_BLOCK_ENTITY).ifPresent(blockEntity -> {
                                for (int t = 1 + random.nextInt(2); t > 0; t--) blockEntity.addTermite(TermitehiveBlockEntity.TermiteData.create(random.nextInt(100)));
                            });
                        } else if(isSupported){
                            world.setBlock(pos, context.config().toPlace().getState(random, pos), 3);
                        }
                    }
                }
            }
        }

        /*if (world instanceof ServerWorld serverWorld) {

            int count = 3 + random.nextInt(3);

            for (int i = 0; i < count; i++) {

                double angle = random.nextDouble() * Math.PI * 2;
                double distance = random.nextDouble() * 4;

                int dx = (int)(Math.cos(angle) * distance);
                int dz = (int)(Math.sin(angle) * distance);

                BlockPos spawnPos = start.add(dx, 0, dz);

                spawnPos = serverWorld.getTopPosition(
                        net.minecraft.world.Heightmap.Type.WORLD_SURFACE,
                        spawnPos
                );

                TermiteEntity termite = EntityTypeRegistry.TERMITE.create(serverWorld, SpawnReason.STRUCTURE);

                if (termite != null) {
                    termite.refreshPositionAndAngles(
                            spawnPos.getX() + 0.5,
                            spawnPos.getY(),
                            spawnPos.getZ() + 0.5,
                            random.nextFloat() * 360F,
                            0
                    );
                    termite.initialize(
                            serverWorld,
                            serverWorld.getLocalDifficulty(spawnPos),
                            SpawnReason.STRUCTURE,
                            null
                    );

                    serverWorld.spawnEntity(termite);
                }
            }
        }*/
        return true;
    }


}

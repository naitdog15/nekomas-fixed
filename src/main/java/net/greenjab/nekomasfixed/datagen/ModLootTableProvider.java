package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider(PackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, Set.of(), List.of(new SubProviderEntry(BlockLoot::new, LootContextParamSets.BLOCK)), registryLookup);
    }

    private static List<Block> dropSelfBlocks() {
        List<Block> blocks = new ArrayList<>();
        blocks.addAll(BlockDyeMap.BRICKS.values());
        blocks.addAll(BlockDyeMap.BRICK_SLAB.values());
        blocks.addAll(BlockDyeMap.BRICK_STAIRS.values());
        blocks.addAll(BlockDyeMap.BRICK_WALL.values());
        blocks.addAll(BlockDyeMap.SPOTTED_WOOL.values());
        blocks.addAll(BlockDyeMap.SPOTTED_CARPET.values());
        return blocks;
    }

    private static class BlockLoot extends BlockLootSubProvider {
        protected BlockLoot(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        public void generate() {
            dropSelfBlocks().forEach(this::dropSelf);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return dropSelfBlocks();
        }
    }
}

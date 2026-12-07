package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, ExistingFileHelper existingFileHelper) {
        super(output, registriesFuture, NekomasFixed.NAMESPACE, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        tag(ModTags.DYED_BRICKS)
                .addAll(BlockDyeMap.BRICKS.values());
        tag(ModTags.DYED_BRICK_SLABS)
                .addAll(BlockDyeMap.BRICK_SLAB.values());
        tag(BlockTags.SLABS)
                .addAll(BlockDyeMap.BRICK_SLAB.values());
        tag(ModTags.DYED_BRICK_STAIRS)
                .addAll(BlockDyeMap.BRICK_STAIRS.values());
        tag(BlockTags.STAIRS)
                .addAll(BlockDyeMap.BRICK_STAIRS.values());
        tag(ModTags.DYED_BRICK_WALLS)
                .addAll(BlockDyeMap.BRICK_WALL.values());
        tag(BlockTags.WALLS)
                .addAll(BlockDyeMap.BRICK_WALL.values());

        tag(ModTags.STAINED_GLASSES)
                .addAll(BlockDyeMap.STAINED_GLASS.values());
        tag(ModTags.STAINED_GLASS_PANES)
                .addAll(BlockDyeMap.STAINED_GLASS_PANE.values());

        tag(ModTags.GLAZED_TERRACOTTAS)
                .addAll(BlockDyeMap.GLAZED_TERRACOTTA.values());

        tag(ModTags.CONCRETES)
                .addAll(BlockDyeMap.CONCRETE.values());
        tag(ModTags.CONCRETE_POWDERS)
                .addAll(BlockDyeMap.CONCRETE_POWDER.values());

        tag(ModTags.SPOTTED_WOOLS)
                .addAll(BlockDyeMap.SPOTTED_WOOL.values());
        tag(ModTags.SPOTTED_CARPETS)
                .addAll(BlockDyeMap.SPOTTED_CARPET.values());

        tag(ModTags.FROGLIGHTS)
                .addAll(BlockDyeMap.FROGLIGHT.values());


        tag(ModTags.CAN_BE_DYED_WITH_BRUSH)
                .addAll(BlockDyeMap.BRICKS.values())
                .addAll(BlockDyeMap.BRICK_SLAB.values())
                .addAll(BlockDyeMap.BRICK_STAIRS.values())
                .addAll(BlockDyeMap.BRICK_WALL.values())
                .addAll(BlockDyeMap.STAINED_GLASS.values())
                .addAll(BlockDyeMap.STAINED_GLASS_PANE.values())
                .addAll(BlockDyeMap.TERRACOTTA.values())
                .addAll(BlockDyeMap.GLAZED_TERRACOTTA.values())
                .addAll(BlockDyeMap.WOOL.values())
                .addAll(BlockDyeMap.SPOTTED_WOOL.values())
                .addAll(BlockDyeMap.CANDLE.values())
                .addAll(BlockDyeMap.CARPET.values())
                .addAll(BlockDyeMap.SPOTTED_CARPET.values())
                .addAll(BlockDyeMap.CONCRETE.values())
                .addAll(BlockDyeMap.CONCRETE_POWDER.values())
                .addAll(BlockDyeMap.FROGLIGHT.values())
                .addAll(BlockDyeMap.SHULKER_BOX.values())
                .addAll(BlockDyeMap.BED.values())
                .add(Blocks.GLASS)
                .add(Blocks.CANDLE)
                .add(Blocks.GLASS_PANE)
                .add(Blocks.BRICKS)
                .add(Blocks.BRICK_SLAB)
                .add(Blocks.BRICK_STAIRS)
                .add(Blocks.BRICK_WALL)
                .add(Blocks.SHULKER_BOX);
    }

}


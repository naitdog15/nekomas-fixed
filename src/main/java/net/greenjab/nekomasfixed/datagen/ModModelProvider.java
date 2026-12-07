package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected Stream<Block> getKnownBlocks() {
        return Stream.empty();
    }

    @Override
    protected Stream<Item> getKnownItems() {
        return Stream.empty();
    }

    @Override
    protected BlockModelGenerators getBlockModelGenerators(BlockStateGeneratorCollector blocks, ItemInfoCollector items, SimpleModelCollector models) {
        return new BlockModels(blocks, items, models);
    }

    @Override
    protected ItemModelGenerators getItemModelGenerators(ItemInfoCollector items, SimpleModelCollector models) {
        return new ItemModels(items, models);
    }

    private static class BlockModels extends BlockModelGenerators {
        BlockModels(Consumer<BlockModelDefinitionGenerator> blockStateOutput, ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
            super(blockStateOutput, itemModelOutput, modelOutput);
        }

        @Override
        public void run() {
            registerCube(BlockRegistry.WHITE_BRICKS);
            registerCube(BlockRegistry.ORANGE_BRICKS);
            registerCube(BlockRegistry.MAGENTA_BRICKS);
            registerCube(BlockRegistry.LIGHT_BLUE_BRICKS);
            registerCube(BlockRegistry.YELLOW_BRICKS);
            registerCube(BlockRegistry.LIME_BRICKS);
            registerCube(BlockRegistry.PINK_BRICKS);
            registerCube(BlockRegistry.GRAY_BRICKS);
            registerCube(BlockRegistry.LIGHT_GRAY_BRICKS);
            registerCube(BlockRegistry.CYAN_BRICKS);
            registerCube(BlockRegistry.PURPLE_BRICKS);
            registerCube(BlockRegistry.BLUE_BRICKS);
            registerCube(BlockRegistry.BROWN_BRICKS);
            registerCube(BlockRegistry.GREEN_BRICKS);
            registerCube(BlockRegistry.RED_BRICKS);
            registerCube(BlockRegistry.BLACK_BRICKS);
            registerCube(BlockRegistry.AMBER_BRICKS);
            registerCube(BlockRegistry.AQUA_BRICKS);
            registerCube(BlockRegistry.INDIGO_BRICKS);
            registerCube(BlockRegistry.MAROON_BRICKS);

            registerSlab(BlockRegistry.WHITE_BRICKS, BlockRegistry.WHITE_BRICK_SLAB);
            registerSlab(BlockRegistry.ORANGE_BRICKS, BlockRegistry.ORANGE_BRICK_SLAB);
            registerSlab(BlockRegistry.MAGENTA_BRICKS, BlockRegistry.MAGENTA_BRICK_SLAB);
            registerSlab(BlockRegistry.LIGHT_BLUE_BRICKS, BlockRegistry.LIGHT_BLUE_BRICK_SLAB);
            registerSlab(BlockRegistry.YELLOW_BRICKS, BlockRegistry.YELLOW_BRICK_SLAB);
            registerSlab(BlockRegistry.LIME_BRICKS, BlockRegistry.LIME_BRICK_SLAB);
            registerSlab(BlockRegistry.PINK_BRICKS, BlockRegistry.PINK_BRICK_SLAB);
            registerSlab(BlockRegistry.GRAY_BRICKS, BlockRegistry.GRAY_BRICK_SLAB);
            registerSlab(BlockRegistry.LIGHT_GRAY_BRICKS, BlockRegistry.LIGHT_GRAY_BRICK_SLAB);
            registerSlab(BlockRegistry.CYAN_BRICKS, BlockRegistry.CYAN_BRICK_SLAB);
            registerSlab(BlockRegistry.PURPLE_BRICKS, BlockRegistry.PURPLE_BRICK_SLAB);
            registerSlab(BlockRegistry.BLUE_BRICKS, BlockRegistry.BLUE_BRICK_SLAB);
            registerSlab(BlockRegistry.BROWN_BRICKS, BlockRegistry.BROWN_BRICK_SLAB);
            registerSlab(BlockRegistry.GREEN_BRICKS, BlockRegistry.GREEN_BRICK_SLAB);
            registerSlab(BlockRegistry.RED_BRICKS, BlockRegistry.RED_BRICK_SLAB);
            registerSlab(BlockRegistry.BLACK_BRICKS, BlockRegistry.BLACK_BRICK_SLAB);
            registerSlab(BlockRegistry.AMBER_BRICKS, BlockRegistry.AMBER_BRICK_SLAB);
            registerSlab(BlockRegistry.AQUA_BRICKS, BlockRegistry.AQUA_BRICK_SLAB);
            registerSlab(BlockRegistry.INDIGO_BRICKS, BlockRegistry.INDIGO_BRICK_SLAB);
            registerSlab(BlockRegistry.MAROON_BRICKS, BlockRegistry.MAROON_BRICK_SLAB);

            registerStairs(BlockRegistry.WHITE_BRICKS, BlockRegistry.WHITE_BRICK_STAIRS);
            registerStairs(BlockRegistry.ORANGE_BRICKS, BlockRegistry.ORANGE_BRICK_STAIRS);
            registerStairs(BlockRegistry.MAGENTA_BRICKS, BlockRegistry.MAGENTA_BRICK_STAIRS);
            registerStairs(BlockRegistry.LIGHT_BLUE_BRICKS, BlockRegistry.LIGHT_BLUE_BRICK_STAIRS);
            registerStairs(BlockRegistry.YELLOW_BRICKS, BlockRegistry.YELLOW_BRICK_STAIRS);
            registerStairs(BlockRegistry.LIME_BRICKS, BlockRegistry.LIME_BRICK_STAIRS);
            registerStairs(BlockRegistry.PINK_BRICKS, BlockRegistry.PINK_BRICK_STAIRS);
            registerStairs(BlockRegistry.GRAY_BRICKS, BlockRegistry.GRAY_BRICK_STAIRS);
            registerStairs(BlockRegistry.LIGHT_GRAY_BRICKS, BlockRegistry.LIGHT_GRAY_BRICK_STAIRS);
            registerStairs(BlockRegistry.CYAN_BRICKS, BlockRegistry.CYAN_BRICK_STAIRS);
            registerStairs(BlockRegistry.PURPLE_BRICKS, BlockRegistry.PURPLE_BRICK_STAIRS);
            registerStairs(BlockRegistry.BLUE_BRICKS, BlockRegistry.BLUE_BRICK_STAIRS);
            registerStairs(BlockRegistry.BROWN_BRICKS, BlockRegistry.BROWN_BRICK_STAIRS);
            registerStairs(BlockRegistry.GREEN_BRICKS, BlockRegistry.GREEN_BRICK_STAIRS);
            registerStairs(BlockRegistry.RED_BRICKS, BlockRegistry.RED_BRICK_STAIRS);
            registerStairs(BlockRegistry.BLACK_BRICKS, BlockRegistry.BLACK_BRICK_STAIRS);
            registerStairs(BlockRegistry.AMBER_BRICKS, BlockRegistry.AMBER_BRICK_STAIRS);
            registerStairs(BlockRegistry.AQUA_BRICKS, BlockRegistry.AQUA_BRICK_STAIRS);
            registerStairs(BlockRegistry.INDIGO_BRICKS, BlockRegistry.INDIGO_BRICK_STAIRS);
            registerStairs(BlockRegistry.MAROON_BRICKS, BlockRegistry.MAROON_BRICK_STAIRS);

            registerWall(BlockRegistry.WHITE_BRICKS, BlockRegistry.WHITE_BRICK_WALL);
            registerWall(BlockRegistry.ORANGE_BRICKS, BlockRegistry.ORANGE_BRICK_WALL);
            registerWall(BlockRegistry.MAGENTA_BRICKS, BlockRegistry.MAGENTA_BRICK_WALL);
            registerWall(BlockRegistry.LIGHT_BLUE_BRICKS, BlockRegistry.LIGHT_BLUE_BRICK_WALL);
            registerWall(BlockRegistry.YELLOW_BRICKS, BlockRegistry.YELLOW_BRICK_WALL);
            registerWall(BlockRegistry.LIME_BRICKS, BlockRegistry.LIME_BRICK_WALL);
            registerWall(BlockRegistry.PINK_BRICKS, BlockRegistry.PINK_BRICK_WALL);
            registerWall(BlockRegistry.GRAY_BRICKS, BlockRegistry.GRAY_BRICK_WALL);
            registerWall(BlockRegistry.LIGHT_GRAY_BRICKS, BlockRegistry.LIGHT_GRAY_BRICK_WALL);
            registerWall(BlockRegistry.CYAN_BRICKS, BlockRegistry.CYAN_BRICK_WALL);
            registerWall(BlockRegistry.PURPLE_BRICKS, BlockRegistry.PURPLE_BRICK_WALL);
            registerWall(BlockRegistry.BLUE_BRICKS, BlockRegistry.BLUE_BRICK_WALL);
            registerWall(BlockRegistry.BROWN_BRICKS, BlockRegistry.BROWN_BRICK_WALL);
            registerWall(BlockRegistry.GREEN_BRICKS, BlockRegistry.GREEN_BRICK_WALL);
            registerWall(BlockRegistry.RED_BRICKS, BlockRegistry.RED_BRICK_WALL);
            registerWall(BlockRegistry.BLACK_BRICKS, BlockRegistry.BLACK_BRICK_WALL);
            registerWall(BlockRegistry.AMBER_BRICKS, BlockRegistry.AMBER_BRICK_WALL);
            registerWall(BlockRegistry.AQUA_BRICKS, BlockRegistry.AQUA_BRICK_WALL);
            registerWall(BlockRegistry.INDIGO_BRICKS, BlockRegistry.INDIGO_BRICK_WALL);
            registerWall(BlockRegistry.MAROON_BRICKS, BlockRegistry.MAROON_BRICK_WALL);
        }

        private void registerCube(Block block) {
            createTrivialCube(block);
            registerSimpleItemModel(block, ModelLocationUtils.getModelLocation(block));
        }

        private void registerSlab(Block block, Block slab) {
            TextureMapping textureMap = TextureMapping.cube(block);
            Identifier bottom = ModelTemplates.SLAB_BOTTOM.create(slab, textureMap, modelOutput);
            MultiVariant weightedVariant = plainVariant(bottom);
            MultiVariant weightedVariant2 = plainVariant(ModelTemplates.SLAB_TOP.create(slab, textureMap, modelOutput));
            MultiVariant weightedVariant3 = plainVariant(
                    ModelTemplates.CUBE_COLUMN.createWithOverride(slab, "_double", textureMap, modelOutput)
            );

            blockStateOutput.accept(createSlab(slab, weightedVariant, weightedVariant2, weightedVariant3));
            registerSimpleItemModel(slab, bottom);
        }

        private void registerStairs(Block block, Block stairs) {
            TextureMapping textureMap = TextureMapping.cube(block);
            Identifier straight = ModelTemplates.STAIRS_STRAIGHT.create(stairs, textureMap, modelOutput);
            MultiVariant weightedVariant = plainVariant(ModelTemplates.STAIRS_INNER.create(stairs, textureMap, modelOutput));
            MultiVariant weightedVariant2 = plainVariant(straight);
            MultiVariant weightedVariant3 = plainVariant(ModelTemplates.STAIRS_OUTER.create(stairs, textureMap, modelOutput));
            blockStateOutput.accept(createStairs(stairs, weightedVariant, weightedVariant2, weightedVariant3));
            registerSimpleItemModel(stairs, straight);
        }

        private void registerWall(Block block, Block wall) {
            TextureMapping textureMap = TextureMapping.cube(block);
            MultiVariant weightedVariant = plainVariant(ModelTemplates.WALL_POST.create(wall, textureMap, modelOutput));
            MultiVariant weightedVariant2 = plainVariant(ModelTemplates.WALL_LOW_SIDE.create(wall, textureMap, modelOutput));
            MultiVariant weightedVariant3 = plainVariant(ModelTemplates.WALL_TALL_SIDE.create(wall, textureMap, modelOutput));
            blockStateOutput.accept(createWall(wall, weightedVariant, weightedVariant2, weightedVariant3));
            Identifier identifier = ModelTemplates.WALL_INVENTORY.create(wall, textureMap, modelOutput);
            registerSimpleItemModel(wall, identifier);
        }
    }

    private static class ItemModels extends ItemModelGenerators {
        ItemModels(ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
            super(itemModelOutput, modelOutput);
        }

        @Override
        public void run() {
            generateFlatItem(ItemRegistry.WHITE_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.ORANGE_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.MAGENTA_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.LIGHT_BLUE_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.YELLOW_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.LIME_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.PINK_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.GRAY_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.LIGHT_GRAY_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.CYAN_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.PURPLE_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.BLUE_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.BROWN_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.GREEN_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.RED_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.BLACK_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.AMBER_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.AQUA_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.INDIGO_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
            generateFlatItem(ItemRegistry.MAROON_DYED_BRUSH, ModelTemplates.FLAT_ITEM);
        }
    }
}

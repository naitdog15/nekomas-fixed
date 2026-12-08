package net.greenjab.nekomasfixed.render.entity;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.event.ModelEvent;

public class ClearItemFrameModels {
    public static final Identifier ID = NekomasFixed.id("clear_item_frame");
    private static StateDefinition<Block, BlockState> definition;

    public static void init() {
        ModelEvent.RegisterModelStateDefinitions.BUS.addListener(e -> e.register(ID, definition()));
    }

    // own definition, the model map is keyed by state identity so vanilla frames can't share one
    private static synchronized StateDefinition<Block, BlockState> definition() {
        if (definition == null) {
            definition = new StateDefinition.Builder<Block, BlockState>(Blocks.AIR)
                    .add(BlockStateProperties.MAP)
                    .create(Block::defaultBlockState, BlockState::new);
        }
        return definition;
    }

    public static BlockState state(boolean map) {
        return definition().any().setValue(BlockStateProperties.MAP, map);
    }
}

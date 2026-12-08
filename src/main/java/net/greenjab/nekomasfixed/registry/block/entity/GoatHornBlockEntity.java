package net.greenjab.nekomasfixed.registry.block.entity;

import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class GoatHornBlockEntity extends BlockEntity {
    private BlockState storedTorchState = Blocks.AIR.defaultBlockState();

    public GoatHornBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypeRegistry.GOAT_HORN_BLOCK_ENTITY, pos, state);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("Torch", BlockState.CODEC, storedTorchState);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.storedTorchState = input.read("Torch", BlockState.CODEC).orElse(Blocks.AIR.defaultBlockState());
    }

    public BlockState getTorch() {
        return this.storedTorchState;
    }

    public void deleteStoredTorch() {
        this.storedTorchState = Blocks.AIR.defaultBlockState();
        this.setChanged();
    }

    public void setTorch(BlockState torch) {
        if (torch.is(ModTags.TORCHES)) {
            this.storedTorchState = torch;
            this.setChanged();
        }
    }

    public void setTorch(ItemStack stack, boolean waterlogged) {
        if (stack.getItem() instanceof BlockItem item) {
            BlockState torch = item.getBlock().defaultBlockState();
            if (torch.hasProperty(BlockStateProperties.WATERLOGGED)) torch = torch.setValue(BlockStateProperties.WATERLOGGED, waterlogged);
            setTorch(torch);
        }
    }

    public void setTorchWaterlogged(boolean waterlogged) {
        if (this.storedTorchState.hasProperty(BlockStateProperties.WATERLOGGED)) {
            this.storedTorchState = this.storedTorchState.setValue(BlockStateProperties.WATERLOGGED, waterlogged);
            this.setChanged();
        }
    }
}

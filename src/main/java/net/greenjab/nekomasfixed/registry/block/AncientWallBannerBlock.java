package net.greenjab.nekomasfixed.registry.block;

import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.WallBannerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class AncientWallBannerBlock extends WallBannerBlock implements AncientBanner {
    private final ModColors ancientColor;

    public AncientWallBannerBlock(ModColors ancientColor, DyeColor dye, BlockBehaviour.Properties properties) {
        super(dye, properties);
        this.ancientColor = ancientColor;
    }

    @Override
    public ModColors getAncientColor() {
        return ancientColor;
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter level, BlockPos pos, BlockState state) {
        return AncientBanner.retarget(this, super.getCloneItemStack(level, pos, state));
    }
}

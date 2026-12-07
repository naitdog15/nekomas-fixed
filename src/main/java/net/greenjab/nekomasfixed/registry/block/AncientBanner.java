package net.greenjab.nekomasfixed.registry.block;

import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public interface AncientBanner {
    ModColors getAncientColor();

    static ItemStack retarget(Block block, ItemStack vanilla) {
        ItemStack own = new ItemStack(block.asItem());
        own.setTag(vanilla.getTag());
        return own;
    }
}

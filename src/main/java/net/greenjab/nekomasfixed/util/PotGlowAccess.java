package net.greenjab.nekomasfixed.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

// sides follow DecoratedPotBlockEntity.Decorations order; stored as a bitmask
public interface PotGlowAccess {
    int BACK = 0;
    int LEFT = 1;
    int RIGHT = 2;
    int FRONT = 3;
    String KEY = "nekomasfixed.sherd_glow";

    int nekomasfixed$getGlowMask();

    void nekomasfixed$setGlowMask(int mask);

    default boolean nekomasfixed$isGlowing(int side) {
        return (nekomasfixed$getGlowMask() & (1 << side)) != 0;
    }

    static int read(@Nullable CompoundTag tag) {
        return tag == null ? 0 : tag.getByte(KEY) & 15;
    }

    static int fromStack(ItemStack stack) {
        return read(BlockItem.getBlockEntityData(stack));
    }

    static void applyTo(ItemStack stack, int mask) {
        CompoundTag tag = BlockItem.getBlockEntityData(stack);
        tag = tag == null ? new CompoundTag() : tag.copy();
        if (mask != 0) tag.putByte(KEY, (byte) mask);
        else tag.remove(KEY);
        BlockItem.setBlockEntityData(stack, BlockEntityType.DECORATED_POT, tag);
    }
}

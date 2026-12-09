package net.greenjab.nekomasfixed.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

public record BannerEffects(boolean glowing, boolean hideBackground) {
    public static final BannerEffects EMPTY = new BannerEffects(false, false);
    public static final String GLOWING_KEY = "nekomasfixed.glowing";
    public static final String HIDE_KEY = "nekomasfixed.hide_background";

    public boolean isEmpty() {
        return !glowing && !hideBackground;
    }

    public BannerEffects withGlowing(boolean value) {
        return new BannerEffects(value, hideBackground);
    }

    public BannerEffects withHideBackground(boolean value) {
        return new BannerEffects(glowing, value);
    }

    public static BannerEffects read(@Nullable CompoundTag tag) {
        if (tag == null) return EMPTY;
        return new BannerEffects(tag.getBoolean(GLOWING_KEY), tag.getBoolean(HIDE_KEY));
    }

    public void write(CompoundTag tag) {
        if (glowing) tag.putBoolean(GLOWING_KEY, true);
        else tag.remove(GLOWING_KEY);
        if (hideBackground) tag.putBoolean(HIDE_KEY, true);
        else tag.remove(HIDE_KEY);
    }

    public static BannerEffects fromStack(ItemStack stack) {
        return read(BlockItem.getBlockEntityData(stack));
    }

    public void applyTo(ItemStack stack) {
        CompoundTag tag = BlockItem.getBlockEntityData(stack);
        tag = tag == null ? new CompoundTag() : tag.copy();
        write(tag);
        BlockItem.setBlockEntityData(stack, BlockEntityType.BANNER, tag);
    }
}

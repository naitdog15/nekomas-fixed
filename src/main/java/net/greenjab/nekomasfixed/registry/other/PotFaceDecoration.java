package net.greenjab.nekomasfixed.registry.other;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/** The block a terracotta pot is made of; empty or air falls back to bricks. */
public record PotFaceDecoration(Block block) {
    public static final PotFaceDecoration FALLBACK_BRICKS = new PotFaceDecoration(Blocks.BRICKS);
    public static final String TAG = "pot_face";

    public Block getSafeBlock() {
        return block == null || block == Blocks.AIR ? Blocks.BRICKS : block;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof PotFaceDecoration face && face.getSafeBlock() == this.getSafeBlock();
    }

    @Override
    public int hashCode() {
        return getSafeBlock().hashCode();
    }

    public void save(CompoundTag tag) {
        if (!this.equals(FALLBACK_BRICKS)) {
            tag.putString(TAG, BuiltInRegistries.BLOCK.getKey(getSafeBlock()).toString());
        }
    }

    public static PotFaceDecoration load(CompoundTag tag) {
        if (!tag.contains(TAG, Tag.TAG_STRING)) return FALLBACK_BRICKS;
        ResourceLocation id = ResourceLocation.tryParse(tag.getString(TAG));
        return id == null ? FALLBACK_BRICKS : new PotFaceDecoration(BuiltInRegistries.BLOCK.getOptional(id).orElse(Blocks.BRICKS));
    }
}

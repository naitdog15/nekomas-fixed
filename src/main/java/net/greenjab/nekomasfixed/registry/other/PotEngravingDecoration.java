package net.greenjab.nekomasfixed.registry.other;

import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/** Items engraved onto each side of a terracotta pot. Items.AIR means nothing engraved. */
public record PotEngravingDecoration(Item left, Item right, Item back, Item front) {
    public static final PotEngravingDecoration EMPTY = new PotEngravingDecoration(Items.AIR, Items.AIR, Items.AIR, Items.AIR);
    public static final String TAG = "engraved";

    public PotEngravingDecoration removeEngraving(SpriteFacing side) {
        return withSide(side, Items.AIR);
    }

    public PotEngravingDecoration engraveSideFacing(Direction hitDir, Direction potFacing, Item item) {
        SpriteFacing side = SpriteFacing.fromHit(hitDir, potFacing);
        return side == null ? this : withSide(side, item);
    }

    private PotEngravingDecoration withSide(SpriteFacing side, Item item) {
        return switch (side) {
            case LEFT -> new PotEngravingDecoration(item, right, back, front);
            case RIGHT -> new PotEngravingDecoration(left, item, back, front);
            case BACK -> new PotEngravingDecoration(left, right, item, front);
            case FRONT -> new PotEngravingDecoration(left, right, back, item);
        };
    }

    public Item getDecoration(SpriteFacing side) {
        return switch (side) {
            case FRONT -> front;
            case BACK -> back;
            case LEFT -> left;
            case RIGHT -> right;
        };
    }

    public void save(CompoundTag tag) {
        if (this.equals(EMPTY)) return;
        ListTag list = new ListTag();
        for (Item item : new Item[]{left, right, back, front}) {
            list.add(StringTag.valueOf(BuiltInRegistries.ITEM.getKey(item).toString()));
        }
        tag.put(TAG, list);
    }

    public static PotEngravingDecoration load(CompoundTag tag) {
        if (!tag.contains(TAG, Tag.TAG_LIST)) return EMPTY;
        ListTag list = tag.getList(TAG, Tag.TAG_STRING);
        return new PotEngravingDecoration(read(list, 0), read(list, 1), read(list, 2), read(list, 3));
    }

    private static Item read(ListTag list, int i) {
        if (i >= list.size()) return Items.AIR;
        ResourceLocation id = ResourceLocation.tryParse(list.getString(i));
        return id == null ? Items.AIR : BuiltInRegistries.ITEM.getOptional(id).orElse(Items.AIR);
    }
}

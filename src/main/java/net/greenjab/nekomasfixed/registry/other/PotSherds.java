package net.greenjab.nekomasfixed.registry.other;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;

import java.util.List;

/** The four sherds of a terracotta pot, in vanilla order. Items.BRICK stands for "no sherd". */
public record PotSherds(Item back, Item left, Item right, Item front) {
    public static final PotSherds EMPTY = new PotSherds(Items.BRICK, Items.BRICK, Items.BRICK, Items.BRICK);
    public static final String TAG = "sherds";

    public List<Item> ordered() {
        return List.of(back, left, right, front);
    }

    public Item get(SpriteFacing side) {
        return switch (side) {
            case BACK -> back;
            case LEFT -> left;
            case RIGHT -> right;
            case FRONT -> front;
        };
    }

    public boolean hasSherd(SpriteFacing side) {
        return get(side) != Items.BRICK;
    }

    public void save(CompoundTag tag) {
        if (this.equals(EMPTY)) return;
        ListTag list = new ListTag();
        for (Item item : ordered()) {
            list.add(StringTag.valueOf(BuiltInRegistries.ITEM.getKey(item).toString()));
        }
        tag.put(TAG, list);
    }

    public static PotSherds load(CompoundTag tag) {
        if (!tag.contains(TAG, Tag.TAG_LIST)) return EMPTY;
        ListTag list = tag.getList(TAG, Tag.TAG_STRING);
        return new PotSherds(read(list, 0), read(list, 1), read(list, 2), read(list, 3));
    }

    private static Item read(ListTag list, int i) {
        if (i >= list.size()) return Items.BRICK;
        ResourceLocation id = ResourceLocation.tryParse(list.getString(i));
        return id == null ? Items.BRICK : BuiltInRegistries.ITEM.getOptional(id).filter(it -> it != Items.AIR).orElse(Items.BRICK);
    }
}

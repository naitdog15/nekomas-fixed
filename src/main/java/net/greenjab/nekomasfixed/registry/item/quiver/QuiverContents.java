package net.greenjab.nekomasfixed.registry.item.quiver;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public record QuiverContents(List<ItemStack> items) {
    public static final int MAX_ARROWS = 9 * 64;
    public static final QuiverContents EMPTY = new QuiverContents(List.of());
    public static final Codec<QuiverContents> CODEC = ItemStack.CODEC.listOf().xmap(QuiverContents::new, QuiverContents::items);
    public static final StreamCodec<RegistryFriendlyByteBuf, QuiverContents> STREAM_CODEC =
            ItemStack.STREAM_CODEC.apply(ByteBufCodecs.list()).map(QuiverContents::new, QuiverContents::items);

    public static boolean canItemBeInQuiver(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof ArrowItem && stack.getItem().canFitInsideContainerItems();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public int count() {
        return items.stream().mapToInt(ItemStack::getCount).sum();
    }

    public Stream<ItemStack> itemsCopy() {
        return items.stream().map(ItemStack::copy);
    }

    public int getNumberOfItemsToShow() {
        int stacks = size();
        int available = stacks > 12 ? 11 : 12;
        int onLastRow = stacks % 4;
        int emptyOnLastRow = onLastRow == 0 ? 0 : 4 - onLastRow;
        return Math.min(stacks, available - emptyOnLastRow);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj instanceof QuiverContents other && ItemStack.listMatches(items, other.items);
    }

    @Override
    public int hashCode() {
        return ItemStack.hashStackList(items);
    }

    public static class Mutable {
        private final List<ItemStack> items;

        public Mutable(QuiverContents contents) {
            this.items = new ArrayList<>(contents.itemsCopy().toList());
        }

        private int space() {
            return MAX_ARROWS - items.stream().mapToInt(ItemStack::getCount).sum();
        }

        public int tryInsert(ItemStack stack) {
            if (!canItemBeInQuiver(stack)) return 0;

            int inserted = Math.min(stack.getCount(), space());
            int left = inserted;
            if (left <= 0) return 0;
            for (ItemStack item : items) {
                if (ItemStack.isSameItemSameComponents(item, stack)) {
                    int moved = Math.min(left, item.getMaxStackSize() - item.getCount());
                    item.grow(moved);
                    stack.shrink(moved);
                    left -= moved;
                    if (left == 0) return inserted;
                }
            }
            while (left > 0) {
                int toPlace = Math.min(left, stack.getMaxStackSize());
                items.addFirst(stack.split(toPlace));
                left -= toPlace;
            }
            return inserted;
        }

        public int tryTransfer(Slot slot, Player player) {
            ItemStack stack = slot.getItem();
            if (!canItemBeInQuiver(stack)) return 0;
            return tryInsert(slot.safeTake(stack.getCount(), space(), player));
        }

        public ItemStack removeOne() {
            return items.isEmpty() ? ItemStack.EMPTY : items.removeFirst();
        }

        public boolean shrink(ItemStack arrow, int count) {
            for (ItemStack item : items) {
                if (ItemStack.isSameItemSameComponents(item, arrow)) {
                    item.shrink(count);
                    items.removeIf(ItemStack::isEmpty);
                    return true;
                }
            }
            return false;
        }

        public QuiverContents toImmutable() {
            return new QuiverContents(items.stream().filter(stack -> !stack.isEmpty()).map(ItemStack::copy).toList());
        }
    }
}

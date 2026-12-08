package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

public record PotEngravingDecoration(Optional<Item> left, Optional<Item> right, Optional<Item> back, Optional<Item> front) implements TooltipProvider {
    public static final PotEngravingDecoration EMPTY = new PotEngravingDecoration(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
    public static final Item FALLBACK_CONSTANT = Items.AIR;
    public static final Codec<PotEngravingDecoration> CODEC = BuiltInRegistries.ITEM.byNameCodec().sizeLimitedListOf(4).xmap(PotEngravingDecoration::new, PotEngravingDecoration::ordered);
    public static final StreamCodec<RegistryFriendlyByteBuf, PotEngravingDecoration> STREAM_CODEC = ByteBufCodecs.registry(Registries.ITEM)
            .apply(ByteBufCodecs.list(4))
            .map(PotEngravingDecoration::new, PotEngravingDecoration::ordered);

    public PotEngravingDecoration(List<Item> items) {
        this(getItem(items, 0), getItem(items, 1), getItem(items, 2), getItem(items, 3));
    }

    public PotEngravingDecoration removeEngraving(SpriteFacing side) {
        return withSide(side, Optional.empty());
    }

    public PotEngravingDecoration engraveSideFacing(Direction hitDir, Direction potFacing, Item item) {
        SpriteFacing side = SpriteFacing.fromHit(hitDir, potFacing);
        return side == null ? this : withSide(side, Optional.of(item));
    }

    private PotEngravingDecoration withSide(SpriteFacing side, Optional<Item> item) {
        return switch (side) {
            case LEFT -> new PotEngravingDecoration(item, this.right, this.back, this.front);
            case RIGHT -> new PotEngravingDecoration(this.left, item, this.back, this.front);
            case BACK -> new PotEngravingDecoration(this.left, this.right, item, this.front);
            case FRONT -> new PotEngravingDecoration(this.left, this.right, this.back, item);
        };
    }

    public Item getRight() {
        return this.right.orElse(FALLBACK_CONSTANT);
    }

    public Item getLeft() {
        return this.left.orElse(FALLBACK_CONSTANT);
    }

    public Item getFront() {
        return this.front.orElse(FALLBACK_CONSTANT);
    }

    public Item getBack() {
        return this.back.orElse(FALLBACK_CONSTANT);
    }

    public Item getDecoration(SpriteFacing facing) {
        return switch (facing) {
            case FRONT -> this.getFront();
            case BACK -> this.getBack();
            case LEFT -> this.getLeft();
            case RIGHT -> this.getRight();
        };
    }

    public Item getItemEngravedAt(Direction hitDir, Direction potFacing) {
        SpriteFacing side = SpriteFacing.fromHit(hitDir, potFacing);
        return side == null ? FALLBACK_CONSTANT : getDecoration(side);
    }

    public List<Item> ordered() {
        return Stream.of(this.left, this.right, this.back, this.front)
                .map(item -> item.orElse(FALLBACK_CONSTANT))
                .toList();
    }

    public static Optional<Item> getItem(final List<Item> items, final int i) {
        if (i >= items.size()) {
            return Optional.empty();
        }
        return Optional.ofNullable(items.get(i)).filter(it -> it != Items.BRICK && it != Items.AIR);
    }

    @Override
    public void addToTooltip(final Item.TooltipContext context, final Consumer<Component> consumer, final TooltipFlag flag, final DataComponentGetter components) {}
}

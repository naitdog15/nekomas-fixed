package net.greenjab.nekomasfixed.registry.block.entity;

import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.PotSherds;
import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import javax.annotation.Nullable;

public class TerracottaDecoratedPotBlockEntity extends BlockEntity implements Container {
    public static final String TAG_ITEM = "item";
    public static final int EVENT_POT_WOBBLES = 1;

    public long wobbleStartedAtTick;
    @Nullable
    public WobbleStyle lastWobbleStyle;
    private PotSherds sherds = PotSherds.EMPTY;
    private PotEngravingDecoration engravingDecorations = PotEngravingDecoration.EMPTY;
    private PotFaceDecoration faceDecoration = PotFaceDecoration.FALLBACK_BRICKS;
    private ItemStack item = ItemStack.EMPTY;

    public TerracottaDecoratedPotBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypeRegistry.TERRACOTTA_DECORATED_POT_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        this.sherds.save(tag);
        this.engravingDecorations.save(tag);
        this.faceDecoration.save(tag);
        if (!this.item.isEmpty()) {
            tag.put(TAG_ITEM, this.item.save(new CompoundTag()));
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.sherds = PotSherds.load(tag);
        this.engravingDecorations = PotEngravingDecoration.load(tag);
        this.faceDecoration = PotFaceDecoration.load(tag);
        this.item = tag.contains(TAG_ITEM, 10) ? ItemStack.of(tag.getCompound(TAG_ITEM)) : ItemStack.EMPTY;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }

    public Direction getDirection() {
        return this.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);
    }

    public PotSherds getSherds() {
        return this.sherds;
    }

    public PotEngravingDecoration getEngravingDecorations() {
        return this.engravingDecorations;
    }

    public void setEngravingDecorations(PotEngravingDecoration decorations) {
        this.engravingDecorations = decorations;
    }

    public PotFaceDecoration getPotFace() {
        return this.faceDecoration;
    }

    public void setPotFace(PotFaceDecoration face) {
        this.faceDecoration = face;
    }

    /** Item form of a pot with this data; placing it restores the data through BlockEntityTag. */
    public static ItemStack createDecoratedPotItem(PotSherds sherds, PotEngravingDecoration engraving, PotFaceDecoration face) {
        ItemStack stack = new ItemStack(ItemRegistry.TERRACOTTA_DECORATED_POT.get());
        CompoundTag data = new CompoundTag();
        sherds.save(data);
        engraving.save(data);
        face.save(data);
        if (!data.isEmpty()) {
            BlockItem.setBlockEntityData(stack, BlockEntityTypeRegistry.TERRACOTTA_DECORATED_POT_BLOCK_ENTITY.get(), data);
        }
        return stack;
    }

    public ItemStack toItemStack() {
        return createDecoratedPotItem(this.sherds, this.engravingDecorations, this.faceDecoration);
    }

    public ItemStack getTheItem() {
        return this.item;
    }

    public void setTheItem(ItemStack stack) {
        this.item = stack;
    }

    public int getRedstoneSignal() {
        if (this.item.isEmpty()) return 0;
        return 1 + (int) Math.floor(14.0F * this.item.getCount() / this.item.getMaxStackSize());
    }

    public void wobble(WobbleStyle style) {
        if (this.level != null && !this.level.isClientSide()) {
            this.level.blockEvent(this.getBlockPos(), this.getBlockState().getBlock(), EVENT_POT_WOBBLES, style.ordinal());
        }
    }

    @Override
    public boolean triggerEvent(int event, int data) {
        if (this.level != null && event == EVENT_POT_WOBBLES && data >= 0 && data < WobbleStyle.values().length) {
            this.wobbleStartedAtTick = this.level.getGameTime();
            this.lastWobbleStyle = WobbleStyle.values()[data];
            return true;
        }
        return super.triggerEvent(event, data);
    }

    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return this.item.isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return slot == 0 ? this.item : ItemStack.EMPTY;
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        if (slot != 0 || this.item.isEmpty()) return ItemStack.EMPTY;
        ItemStack result = this.item.split(amount);
        if (this.item.isEmpty()) this.item = ItemStack.EMPTY;
        this.setChanged();
        return result;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        if (slot != 0) return ItemStack.EMPTY;
        ItemStack result = this.item;
        this.item = ItemStack.EMPTY;
        return result;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (slot == 0) {
            this.item = stack;
            this.setChanged();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return this.item.isEmpty() || (ItemStack.isSameItemSameTags(this.item, stack) && this.item.getCount() < this.item.getMaxStackSize());
    }

    @Override
    public void clearContent() {
        this.item = ItemStack.EMPTY;
    }

    public enum WobbleStyle {
        POSITIVE(7),
        NEGATIVE(10);

        public final int duration;

        WobbleStyle(int duration) {
            this.duration = duration;
        }
    }
}

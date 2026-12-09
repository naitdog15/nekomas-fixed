package net.greenjab.nekomasfixed.registry.entity;

import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.SoundRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ClearItemFrameEntity extends ItemFrame {
    public ClearItemFrameEntity(EntityType<? extends ItemFrame> entityType, Level level) {
        super(entityType, level);
    }

    public ClearItemFrameEntity(Level level, BlockPos pos, Direction direction) {
        super(EntityTypeRegistry.CLEAR_ITEM_FRAME.get(), level, pos, direction);
    }

    @Override
    public void setItem(ItemStack stack, boolean update) {
        this.setInvisible(!stack.isEmpty());
        super.setItem(stack, update);
    }

    @Override
    public SoundEvent getRemoveItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_REMOVE_ITEM.get();
    }

    @Override
    public SoundEvent getBreakSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_BREAK.get();
    }

    @Override
    public SoundEvent getPlaceSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_PLACE.get();
    }

    @Override
    public SoundEvent getAddItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_ADD_ITEM.get();
    }

    @Override
    public SoundEvent getRotateItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_ROTATE_ITEM.get();
    }

    @Override
    protected ItemStack getFrameItemStack() {
        return new ItemStack(ItemRegistry.CLEAR_ITEM_FRAME.get());
    }
}

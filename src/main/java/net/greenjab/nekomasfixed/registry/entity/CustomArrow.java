package net.greenjab.nekomasfixed.registry.entity;

import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CustomArrow extends Arrow {
    public CustomArrow(EntityType<? extends CustomArrow> type, Level level) {
        super(type, level);
    }

    public CustomArrow(Level level, double x, double y, double z, ItemStack pickupItemStack) {
        this(EntityTypeRegistry.CUSTOM_ARROW, level);
        this.setPos(x, y, z);
        this.setPickupItemStack(pickupItemStack.copy());
    }
}

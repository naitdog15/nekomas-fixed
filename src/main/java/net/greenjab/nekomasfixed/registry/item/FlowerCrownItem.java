package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.util.FlowerCrownVariants;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

import java.util.Random;

public class FlowerCrownItem extends Item {

    private static final Random RANDOM = new Random();

    public final FlowerCrownVariants variant;

    public FlowerCrownItem(Properties properties, FlowerCrownVariants variant) {
        super(properties);
        this.variant = variant;
    }

    public FlowerCrownVariants getVariant() {
        return this.variant;
    }

    public static void applyWearerEffect(Entity target) {
        if (!(target instanceof LivingEntity livingTarget)) return;
        if (!(livingTarget.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof FlowerCrownItem crown)) return;
        if (RANDOM.nextFloat() >= 0.5f) return;
        livingTarget.addEffect(new MobEffectInstance(crown.getVariant().effect.effect(), 20 * 5, 0, false, true, true));
    }
}

package net.greenjab.nekomasfixed.registry.registries;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.Map;

public final class ModArmorMaterials {
    private ModArmorMaterials() {
    }

    public static final ArmorMaterial COPPER = new ArmorMaterial() {
        private final Map<ArmorItem.Type, Integer> baseDurability = new EnumMap<>(Map.of(
                ArmorItem.Type.BOOTS, 13,
                ArmorItem.Type.LEGGINGS, 15,
                ArmorItem.Type.CHESTPLATE, 16,
                ArmorItem.Type.HELMET, 11
        ));
        private final int durabilityMultiplier = 11;
        private final Map<ArmorItem.Type, Integer> defense = new EnumMap<>(Map.of(
                ArmorItem.Type.BOOTS, 2,
                ArmorItem.Type.LEGGINGS, 4,
                ArmorItem.Type.CHESTPLATE, 5,
                ArmorItem.Type.HELMET, 2
        ));

        @Override
        public int getDurabilityForType(ArmorItem.Type type) {
            return baseDurability.get(type) * durabilityMultiplier;
        }

        @Override
        public int getDefenseForType(ArmorItem.Type type) {
            return defense.get(type);
        }

        @Override
        public int getEnchantmentValue() {
            return 8;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ARMOR_EQUIP_IRON;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.of(Items.COPPER_INGOT);
        }

        @Override
        public String getName() {
            return "nekomasfixed:copper";
        }

        @Override
        public float getToughness() {
            return 0.0F;
        }

        @Override
        public float getKnockbackResistance() {
            return 0.0F;
        }
    };
}

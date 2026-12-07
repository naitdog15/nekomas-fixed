package net.greenjab.nekomasfixed.registry.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.greenjab.nekomasfixed.registry.registries.EnchantmentRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.LootTableRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.LootModifier;

public class AdditionLootModifier extends LootModifier {
    public static final MapCodec<AdditionLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).and(Kind.CODEC.fieldOf("addition").forGetter(modifier -> modifier.kind)).apply(instance, AdditionLootModifier::new));

    private final Kind kind;

    public AdditionLootModifier(LootItemCondition[] conditions, Kind kind) {
        super(conditions);
        this.kind = kind;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(LootTable table, ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        LootPool pool = null;
        switch (kind) {
            case CHARGED_CREEPER_ENDERMAN -> {
                Entity entity = context.getOptionalParameter(LootContextParams.THIS_ENTITY);
                if (entity != null && entity.getType() == EntityType.ENDERMAN) {
                    pool = LootPool.lootPool().add(NestedLootTable.lootTableReference(LootTableRegistry.SUPER_CHARGED_CREEPER_ENDERMAN_LOOT_TABLE)).build();
                }
            }
            case SHIPWRECK_BOAT_UPGRADE -> pool = LootPool.lootPool().add(LootItem.lootTableItem(ItemRegistry.BOAT_UPGRADE_TEMPLATE)).add(LootItem.lootTableItem(Items.AIR)).build();
            case STRONGHOLD_LEECHING -> {
                var registries = context.getLevel().registryAccess();
                pool = LootPool.lootPool().add(LootItem.lootTableItem(Items.BOOK).apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries)
                        .withEnchantment(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(EnchantmentRegistry.LEECHING)))).add(LootItem.lootTableItem(Items.AIR)).build();
            }
        }
        if (pool != null) {
            pool.addRandomItems(stack -> {
                if (!stack.isEmpty()) generatedLoot.add(stack);
            }, context);
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends LootModifier> codec() {
        return CODEC;
    }

    public enum Kind implements StringRepresentable {
        CHARGED_CREEPER_ENDERMAN("charged_creeper_enderman"),
        SHIPWRECK_BOAT_UPGRADE("shipwreck_boat_upgrade"),
        STRONGHOLD_LEECHING("stronghold_leeching");

        public static final StringRepresentable.EnumCodec<Kind> CODEC = StringRepresentable.fromEnum(Kind::values);
        private final String name;

        Kind(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }
}

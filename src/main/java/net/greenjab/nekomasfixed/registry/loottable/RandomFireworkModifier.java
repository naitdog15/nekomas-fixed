package net.greenjab.nekomasfixed.registry.loottable;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.greenjab.nekomasfixed.registry.registries.LootFunctionRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public class RandomFireworkModifier extends LootItemConditionalFunction {

    protected RandomFireworkModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public LootItemFunctionType getType() {
        return LootFunctionRegistry.RANDOM_FIREWORK.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        return randomize(stack, context.getRandom());
    }

    public static ItemStack randomize(ItemStack stack, RandomSource random) {
        FireworkRocketItem.Shape[] shapes = FireworkRocketItem.Shape.values();
        FireworkRocketItem.Shape shape = shapes[random.nextInt(shapes.length)];
        int color = random.nextInt(0xFFFFFF);
        boolean trail = random.nextBoolean();
        boolean flicker = random.nextBoolean();
        CompoundTag explosion = explosion(shape, new int[]{color}, trail, flicker);
        if (stack.is(Items.FIREWORK_STAR)) {
            stack.getOrCreateTag().put(FireworkRocketItem.TAG_EXPLOSION, explosion);
        } else if (stack.is(Items.FIREWORK_ROCKET)) {
            CompoundTag fireworks = stack.getOrCreateTagElement(FireworkRocketItem.TAG_FIREWORKS);
            fireworks.putByte(FireworkRocketItem.TAG_FLIGHT, (byte) (1 + random.nextInt(3)));
            ListTag list = new ListTag();
            list.add(explosion);
            fireworks.put(FireworkRocketItem.TAG_EXPLOSIONS, list);
        }
        return stack;
    }

    public static CompoundTag explosion(FireworkRocketItem.Shape shape, int[] colors, boolean trail, boolean flicker) {
        CompoundTag explosion = new CompoundTag();
        explosion.putByte(FireworkRocketItem.TAG_EXPLOSION_TYPE, (byte) shape.getId());
        explosion.putIntArray(FireworkRocketItem.TAG_EXPLOSION_COLORS, colors);
        explosion.putBoolean(FireworkRocketItem.TAG_EXPLOSION_TRAIL, trail);
        explosion.putBoolean(FireworkRocketItem.TAG_EXPLOSION_FLICKER, flicker);
        return explosion;
    }

    public static class Serializer extends LootItemConditionalFunction.Serializer<RandomFireworkModifier> {
        @Override
        public RandomFireworkModifier deserialize(JsonObject json, JsonDeserializationContext ctx, LootItemCondition[] conditions) {
            return new RandomFireworkModifier(conditions);
        }
    }
}

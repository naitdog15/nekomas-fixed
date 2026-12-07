package net.greenjab.nekomasfixed.registry.loottable;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.List;
import net.greenjab.nekomasfixed.registry.registries.LootFunctionRegistry;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.registries.ForgeRegistries;

public class RandomDyeModifier extends LootItemConditionalFunction {

    protected RandomDyeModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public LootItemFunctionType getType() {
        return LootFunctionRegistry.RANDOM_DYE.get();
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        return randomize(stack, context.getRandom());
    }

    public static ItemStack randomize(ItemStack stack, RandomSource random) {
        List<Item> dyes = ForgeRegistries.ITEMS.getValues().stream().filter(DyeItem.class::isInstance).toList();
        if (dyes.isEmpty()) return stack;
        return new ItemStack(dyes.get(random.nextInt(dyes.size())), stack.getCount());
    }

    public static class Serializer extends LootItemConditionalFunction.Serializer<RandomDyeModifier> {
        @Override
        public RandomDyeModifier deserialize(JsonObject json, JsonDeserializationContext ctx, LootItemCondition[] conditions) {
            return new RandomDyeModifier(conditions);
        }
    }
}

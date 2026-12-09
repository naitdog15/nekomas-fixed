package net.greenjab.nekomasfixed.registry.recipe;

import com.google.gson.JsonObject;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public abstract class SmithingEchoingRecipe implements SmithingRecipe {
    protected final ResourceLocation id;
    protected final Ingredient template;
    protected final Ingredient base;
    protected final Ingredient addition;

    public SmithingEchoingRecipe(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition) {
        this.id = id;
        this.template = template;
        this.base = base;
        this.addition = addition;
    }

    // null when the layer limit is reached
    @Nullable
    protected List<EchoingLayer> copyEchoingLayers(ItemStack item) {
        List<EchoingLayer> layers = EchoingLayer.read(item);
        if (layers.isEmpty()) return EchoingLayer.emptyList();
        if (layers.size() >= EchoingLayer.LIMIT) return null;
        return new ArrayList<>(layers);
    }

    protected ItemStack withLayers(ItemStack item, List<EchoingLayer> layers) {
        ItemStack stack = item.copyWithCount(1);
        EchoingLayer.write(stack, layers);
        return stack;
    }

    @Override
    public boolean matches(Container container, Level level) {
        return template.test(container.getItem(0)) && base.test(container.getItem(1)) && addition.test(container.getItem(2))
                && ArmorTrim.getTrim(level.registryAccess(), container.getItem(1)).isPresent();
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean isTemplateIngredient(ItemStack stack) {
        return template.test(stack);
    }

    @Override
    public boolean isBaseIngredient(ItemStack stack) {
        return base.test(stack);
    }

    @Override
    public boolean isAdditionIngredient(ItemStack stack) {
        return addition.test(stack);
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    public interface Factory<T extends SmithingEchoingRecipe> {
        T create(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition);
    }

    public static class Serializer<T extends SmithingEchoingRecipe> implements RecipeSerializer<T> {
        private final Factory<T> factory;

        public Serializer(Factory<T> factory) {
            this.factory = factory;
        }

        @Override
        public T fromJson(ResourceLocation id, JsonObject json) {
            return factory.create(id,
                    Ingredient.fromJson(GsonHelper.getNonNull(json, "template")),
                    Ingredient.fromJson(GsonHelper.getNonNull(json, "base")),
                    Ingredient.fromJson(GsonHelper.getNonNull(json, "addition")));
        }

        @Override
        public T fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            return factory.create(id, Ingredient.fromNetwork(buf), Ingredient.fromNetwork(buf), Ingredient.fromNetwork(buf));
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, T recipe) {
            recipe.template.toNetwork(buf);
            recipe.base.toNetwork(buf);
            recipe.addition.toNetwork(buf);
        }
    }
}

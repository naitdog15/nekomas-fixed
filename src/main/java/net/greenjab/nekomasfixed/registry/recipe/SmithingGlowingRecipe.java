package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.List;
import java.util.Optional;

public class SmithingGlowingRecipe extends SmithingEchoingRecipe {
    public static final RecipeSerializer<SmithingGlowingRecipe> SERIALIZER = new Serializer<>(SmithingGlowingRecipe::new);

    public SmithingGlowingRecipe(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition) {
        super(id, template, base, addition);
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registries) {
        return withLayers(container.getItem(1), List.of(new EchoingLayer(Optional.of(true), Optional.empty(), Optional.empty())));
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}

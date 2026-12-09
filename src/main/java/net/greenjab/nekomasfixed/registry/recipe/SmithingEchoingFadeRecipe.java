package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.Optional;

public class SmithingEchoingFadeRecipe extends SmithingToggleEchoingFlagRecipe {
    public static final RecipeSerializer<SmithingEchoingFadeRecipe> SERIALIZER = new Serializer<>(SmithingEchoingFadeRecipe::new);

    public SmithingEchoingFadeRecipe(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition) {
        super(id, template, base, addition);
    }

    @Override
    public EchoingLayer computeEchoingLayer(EchoingKeyframe keyFrame) {
        return new EchoingLayer(Optional.empty(), Optional.of(!keyFrame.hidden()), Optional.empty());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}

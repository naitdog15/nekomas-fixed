package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmithingRecipeInput;

import java.util.List;

public abstract class SmithingToggleEchoingFlagRecipe extends SmithingEchoingRecipe {

    public SmithingToggleEchoingFlagRecipe(Ingredient template, Ingredient base, Ingredient addition) {
        super(template, base, addition);
    }

    public abstract EchoingLayer computeEchoingLayer(EchoingKeyframe keyFrame);

    @Override
    public ItemStack assemble(SmithingRecipeInput input, HolderLookup.Provider registries) {
        ItemStack base = input.base();
        List<EchoingLayer> layers = copyEchoingLayers(base);
        if (layers == null) return ItemStack.EMPTY;
        layers.add(computeEchoingLayer(EchoingKeyframe.buildLast(base)));
        return withLayers(base, layers);
    }
}

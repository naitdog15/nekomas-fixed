package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.registry.registries.RecipeRegistry;
import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;

import java.util.List;
import java.util.Optional;

public class SmithingEchoingPigmentRecipe extends SmithingEchoingRecipe {

    public SmithingEchoingPigmentRecipe(Ingredient template, Ingredient base, Ingredient addition) {
        super(template, base, addition);
    }

    @Override
    public ItemStack assemble(SmithingRecipeInput input, HolderLookup.Provider registries) {
        ItemStack base = input.base();
        Optional<Holder<TrimMaterial>> material = TrimMaterials.getFromIngredient(registries, input.addition());
        if (material.isEmpty()) return ItemStack.EMPTY;
        if (EchoingKeyframe.buildLast(base).material().equals(material.get())) return ItemStack.EMPTY;

        List<EchoingLayer> layers = copyEchoingLayers(base);
        if (layers == null) return ItemStack.EMPTY;
        layers.add(new EchoingLayer(Optional.empty(), Optional.empty(), Optional.of(material.get())));
        return withLayers(base, layers);
    }

    @Override
    public RecipeSerializer<SmithingEchoingPigmentRecipe> getSerializer() {
        return RecipeRegistry.SMITHING_ECHOING_PIGMENT_RECIPE;
    }
}

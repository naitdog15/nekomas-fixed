package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Optional;

public abstract class SmithingToggleEchoingFlagRecipe extends SmithingEchoingRecipe {

    public SmithingToggleEchoingFlagRecipe(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition) {
        super(id, template, base, addition);
    }

    public abstract EchoingLayer computeEchoingLayer(EchoingKeyframe keyFrame);

    @Override
    public ItemStack assemble(Container container, RegistryAccess registries) {
        ItemStack base = container.getItem(1);
        Optional<ArmorTrim> trim = ArmorTrim.getTrim(registries, base);
        if (trim.isEmpty()) return ItemStack.EMPTY;
        List<EchoingLayer> layers = copyEchoingLayers(base);
        if (layers == null) return ItemStack.EMPTY;
        layers.add(computeEchoingLayer(EchoingKeyframe.buildLast(base, trim.get(), registries)));
        return withLayers(base, layers);
    }
}

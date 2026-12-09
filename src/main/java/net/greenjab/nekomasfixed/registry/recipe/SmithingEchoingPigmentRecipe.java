package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.List;
import java.util.Optional;

public class SmithingEchoingPigmentRecipe extends SmithingEchoingRecipe {
    public static final RecipeSerializer<SmithingEchoingPigmentRecipe> SERIALIZER = new Serializer<>(SmithingEchoingPigmentRecipe::new);

    public SmithingEchoingPigmentRecipe(ResourceLocation id, Ingredient template, Ingredient base, Ingredient addition) {
        super(id, template, base, addition);
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registries) {
        ItemStack base = container.getItem(1);
        Optional<ArmorTrim> trim = ArmorTrim.getTrim(registries, base);
        if (trim.isEmpty()) return ItemStack.EMPTY;
        Optional<Holder<TrimMaterial>> material = TrimMaterials.getFromIngredient(registries, container.getItem(2)).map(h -> (Holder<TrimMaterial>) h);
        if (material.isEmpty()) return ItemStack.EMPTY;
        EchoingKeyframe last = EchoingKeyframe.buildLast(base, trim.get(), registries);
        if (last.sameMaterial(last.withMaterial(material.get()))) return ItemStack.EMPTY;

        List<EchoingLayer> layers = copyEchoingLayers(base);
        if (layers == null) return ItemStack.EMPTY;
        layers.add(EchoingLayer.of(Optional.empty(), Optional.empty(), material));
        return withLayers(base, layers);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}

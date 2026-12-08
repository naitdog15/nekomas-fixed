package net.greenjab.nekomasfixed.registry.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.SmithingRecipeDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class SmithingEchoingRecipe implements SmithingRecipe {
    protected final Ingredient template;
    protected final Ingredient base;
    protected final Ingredient addition;
    private @Nullable PlacementInfo placementInfo;

    public SmithingEchoingRecipe(Ingredient template, Ingredient base, Ingredient addition) {
        this.template = template;
        this.base = base;
        this.addition = addition;
    }

    // null when the layer limit is reached
    protected @Nullable List<EchoingLayer> copyEchoingLayers(ItemStack item) {
        List<EchoingLayer> layers = item.get(ComponentRegistry.ECHOING_LAYERS);
        if (layers == null) return EchoingLayer.emptyList();
        if (layers.size() >= EchoingLayer.LIMIT) return null;
        return new ArrayList<>(layers);
    }

    protected ItemStack withLayers(ItemStack item, List<EchoingLayer> layers) {
        ItemStack stack = item.copyWithCount(1);
        stack.set(ComponentRegistry.ECHOING_LAYERS, layers);
        return stack;
    }

    @Override
    public boolean matches(SmithingRecipeInput input, Level level) {
        return input.base().has(DataComponents.TRIM) && SmithingRecipe.super.matches(input, level);
    }

    @Override
    public Optional<Ingredient> templateIngredient() {
        return Optional.of(template);
    }

    @Override
    public Ingredient baseIngredient() {
        return base;
    }

    @Override
    public Optional<Ingredient> additionIngredient() {
        return Optional.of(addition);
    }

    @Override
    public PlacementInfo placementInfo() {
        if (placementInfo == null) {
            placementInfo = PlacementInfo.create(List.of(template, base, addition));
        }
        return placementInfo;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new SmithingRecipeDisplay(
                template.display(),
                base.display(),
                addition.display(),
                base.display(),
                new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)));
    }

    public interface Factory<T extends SmithingEchoingRecipe> {
        T create(Ingredient template, Ingredient base, Ingredient addition);
    }

    public static class Serializer<T extends SmithingEchoingRecipe> implements RecipeSerializer<T> {
        private final MapCodec<T> codec;
        private final StreamCodec<RegistryFriendlyByteBuf, T> streamCodec;

        public Serializer(Factory<T> factory) {
            this.codec = RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Ingredient.CODEC.fieldOf("template").forGetter(recipe -> recipe.template),
                    Ingredient.CODEC.fieldOf("base").forGetter(recipe -> recipe.base),
                    Ingredient.CODEC.fieldOf("addition").forGetter(recipe -> recipe.addition)
            ).apply(instance, factory::create));
            this.streamCodec = StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.template,
                    Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.base,
                    Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.addition,
                    factory::create);
        }

        @Override
        public MapCodec<T> codec() {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
            return streamCodec;
        }
    }
}

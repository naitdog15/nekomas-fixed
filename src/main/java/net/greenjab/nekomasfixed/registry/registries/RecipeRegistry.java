package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.registry.recipe.SmithingGlowingRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingFadeRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingPigmentRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingTwinkleRecipe;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.recipe.ArmorGlintRecipe;
import net.greenjab.nekomasfixed.registry.recipe.CustomTippedArrowRecipe;
import net.greenjab.nekomasfixed.registry.recipe.KilnRecipe;
import net.greenjab.nekomasfixed.registry.recipe.TransmuteRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// id 'kilning' must not change or kiln recipes stop parsing
public class RecipeRegistry {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.RECIPE_TYPES, NekomasFixed.NAMESPACE);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, NekomasFixed.NAMESPACE);

    public static final RegistryObject<RecipeType<KilnRecipe>> KILN = RECIPE_TYPES.register("kiln",
            () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "nekomasfixed:kilning";
                }
            });

    public static final RegistryObject<RecipeSerializer<KilnRecipe>> KILN_SERIALIZER =
            RECIPE_SERIALIZERS.register("kilning", () -> KilnRecipe.SERIALIZER);

    public static final RegistryObject<RecipeSerializer<TransmuteRecipe>> CRAFTING_TRANSMUTE =
            RECIPE_SERIALIZERS.register("crafting_transmute", () -> TransmuteRecipe.SERIALIZER);

    public static final RegistryObject<RecipeSerializer<ArmorGlintRecipe>> ARMOR_GLINT =
            RECIPE_SERIALIZERS.register("armor_glint", () -> ArmorGlintRecipe.SERIALIZER);

    public static final RegistryObject<RecipeSerializer<CustomTippedArrowRecipe>> CUSTOM_TIPPED_ARROW =
            RECIPE_SERIALIZERS.register("tipped_custom_arrow", () -> new SimpleCraftingRecipeSerializer<>(CustomTippedArrowRecipe::new));

    public static final RegistryObject<RecipeSerializer<?>> SMITHING_GLOWING =
            RECIPE_SERIALIZERS.register("smithing_glowing", () -> SmithingGlowingRecipe.SERIALIZER);
    public static final RegistryObject<RecipeSerializer<?>> SMITHING_ECHOING_FADE =
            RECIPE_SERIALIZERS.register("smithing_echoing_fade", () -> SmithingEchoingFadeRecipe.SERIALIZER);
    public static final RegistryObject<RecipeSerializer<?>> SMITHING_ECHOING_PIGMENT =
            RECIPE_SERIALIZERS.register("smithing_echoing_pigment", () -> SmithingEchoingPigmentRecipe.SERIALIZER);
    public static final RegistryObject<RecipeSerializer<?>> SMITHING_ECHOING_TWINKLE =
            RECIPE_SERIALIZERS.register("smithing_echoing_twinkle", () -> SmithingEchoingTwinkleRecipe.SERIALIZER);
}

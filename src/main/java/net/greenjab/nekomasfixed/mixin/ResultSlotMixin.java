package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.recipe.CustomTippedArrowRecipe;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ResultSlot.class)
public abstract class ResultSlotMixin {
    @Shadow
    @Final
    private CraftingContainer craftSlots;

    @Inject(method = "onTake", at = @At("HEAD"))
    private void useWholeArrowStack(Player player, ItemStack stack, CallbackInfo ci) {
        if (!(player.level() instanceof ServerLevel level)) return;
        level.recipeAccess().getRecipeFor(RecipeType.CRAFTING, craftSlots.asCraftInput(), level)
                .filter(recipe -> recipe.value() instanceof CustomTippedArrowRecipe)
                .ifPresent(recipe -> {
                    CustomTippedArrowRecipe arrowRecipe = (CustomTippedArrowRecipe) recipe.value();
                    for (ItemStack item : craftSlots.getItems()) {
                        if (arrowRecipe.arrow().test(item)) {
                            item.setCount(1);
                        }
                    }
                });
    }
}

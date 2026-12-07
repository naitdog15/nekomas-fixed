package net.greenjab.nekomasfixed.util;

import net.minecraft.world.inventory.RecipeBookType;

// not FURNACE: the built-in case would give the furnace screens the kiln tabs
public final class ModRecipeBookType {
    private ModRecipeBookType() {
    }

    public static final RecipeBookType KILN = RecipeBookType.create("KILN");

    public static void init() {
    }
}

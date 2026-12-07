package net.greenjab.nekomasfixed.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.recipe.KilnRecipe;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class KilnRecipeCategory implements IRecipeCategory<KilnRecipe> {
    public static final RecipeType<KilnRecipe> TYPE = RecipeType.create(NekomasFixed.NAMESPACE, "kilning", KilnRecipe.class);
    private static final ResourceLocation FURNACE = new ResourceLocation("textures/gui/container/furnace.png");

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slot;
    private final IDrawableAnimated arrow;
    private final IDrawableAnimated flame;

    public KilnRecipeCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(82, 38);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ItemRegistry.KILN.get()));
        this.slot = helper.getSlotDrawable();
        this.arrow = helper.drawableBuilder(FURNACE, 176, 14, 24, 17).buildAnimated(100, IDrawableAnimated.StartDirection.LEFT, false);
        this.flame = helper.drawableBuilder(FURNACE, 176, 0, 14, 14).buildAnimated(300, IDrawableAnimated.StartDirection.TOP, true);
    }

    @Override
    public RecipeType<KilnRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.nekomasfixed.kilning");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, KilnRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 1, 1).setBackground(slot, -1, -1).addIngredients(recipe.getIngredients().get(0));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 61, 9).setBackground(slot, -1, -1)
                .addItemStack(recipe.getResultItem(Minecraft.getInstance().level.registryAccess()));
    }

    @Override
    public void draw(KilnRecipe recipe, IRecipeSlotsView slots, GuiGraphics graphics, double mouseX, double mouseY) {
        flame.draw(graphics, 2, 20);
        arrow.draw(graphics, 24, 8);
        int ticks = recipe.getCookingTime();
        if (ticks > 0) {
            Component time = Component.translatable("gui.jei.category.smelting.time.seconds", ticks / 20);
            graphics.drawString(Minecraft.getInstance().font, time, 82 - Minecraft.getInstance().font.width(time), 28, 0xFF808080, false);
        }
    }
}

package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.block.entity.TerracottaDecoratedPotBlockEntity;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.PotSherds;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.DecoratedPotRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DecoratedPotRecipe.class)
public class DecoratedPotRecipeMixin {

    @Inject(method = "assemble(Lnet/minecraft/world/inventory/CraftingContainer;Lnet/minecraft/core/RegistryAccess;)Lnet/minecraft/world/item/ItemStack;", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$assembleTerracottaPot(CraftingContainer container, RegistryAccess registries, CallbackInfoReturnable<ItemStack> cir) {
        // grid slots: top, left, right, bottom = back, left, right, front
        PotSherds sherds = new PotSherds(
                container.getItem(1).getItem(), container.getItem(3).getItem(), container.getItem(5).getItem(), container.getItem(7).getItem());
        cir.setReturnValue(TerracottaDecoratedPotBlockEntity.createDecoratedPotItem(sherds, PotEngravingDecoration.EMPTY, PotFaceDecoration.FALLBACK_BRICKS));
    }
}

package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.other.PotGlowContext;
import net.minecraft.client.renderer.special.DecoratedPotSpecialRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(DecoratedPotSpecialRenderer.class)
public class PotGlowSpecialMixin {

    @ModifyReturnValue(method = "extractArgument(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/level/block/entity/PotDecorations;", at = @At("RETURN"))
    private PotDecorations nekomasfixed$carryGlow(PotDecorations original, ItemStack stack) {
        List<Boolean> glows = stack.get(ComponentRegistry.SHERD_GLOW_OVERRIDES);
        return original == null || glows == null ? original : PotGlowContext.registerItem(original, glows);
    }
}

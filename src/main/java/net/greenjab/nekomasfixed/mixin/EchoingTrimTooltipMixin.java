package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ArmorTrim.class)
public class EchoingTrimTooltipMixin {

    @Inject(method = "appendUpgradeHoverText", at = @At("TAIL"))
    private static void nekomasfixed$echoingTooltip(ItemStack stack, RegistryAccess registries, List<Component> tooltip, CallbackInfo ci) {
        if (NFOOCompat.active()) return;
        EchoingLayer.appendTooltip(stack, registries, tooltip);
    }
}

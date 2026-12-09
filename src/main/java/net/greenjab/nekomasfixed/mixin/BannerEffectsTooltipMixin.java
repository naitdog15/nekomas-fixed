package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.BannerEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// shared by banner and shield tooltips
@Mixin(BannerItem.class)
public class BannerEffectsTooltipMixin {

    @Inject(method = "appendHoverTextFromBannerBlockEntityTag", at = @At("TAIL"))
    private static void nekomasfixed$effectsTooltip(ItemStack stack, List<Component> tooltip, CallbackInfo ci) {
        BannerEffects effects = BannerEffects.fromStack(stack);
        if (effects.glowing()) {
            tooltip.add(Component.translatable("block.minecraft.banner.nekomasfixed.glowing").withStyle(ChatFormatting.WHITE));
        }
        if (effects.hideBackground()) {
            tooltip.add(Component.translatable("block.minecraft.banner.nekomasfixed.hide_background").withStyle(ChatFormatting.WHITE));
        }
    }
}

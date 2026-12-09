package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.render.other.BannerEffectsRender;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// shields call BannerRenderer.renderPatterns directly, so the effects come from the stack
@Mixin(BlockEntityWithoutLevelRenderer.class)
public class ShieldEffectsItemRendererMixin {

    @Inject(method = "renderByItem", at = @At("HEAD"))
    private void nekomasfixed$start(ItemStack stack, ItemDisplayContext context, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci) {
        if (stack.getItem() instanceof ShieldItem) {
            BannerEffects effects = BannerEffects.fromStack(stack);
            BannerEffectsRender.set(NFOOCompat.active() ? effects.withGlowing(false) : effects, false);
        }
    }

    @Inject(method = "renderByItem", at = @At("RETURN"))
    private void nekomasfixed$end(ItemStack stack, ItemDisplayContext context, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci) {
        if (stack.getItem() instanceof ShieldItem) {
            BannerEffectsRender.reset();
        }
    }
}

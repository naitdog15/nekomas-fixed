package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.other.BannerEffectsContext;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.EffectsLayerList;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.BannerSpecialRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerSpecialRenderer.class)
public class BannerEffectsSpecialMixin {

    @ModifyReturnValue(method = "extractArgument(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/level/block/entity/BannerPatternLayers;", at = @At("RETURN"))
    private BannerPatternLayers nekomasfixed$carryEffects(BannerPatternLayers original, ItemStack stack) {
        BannerEffects effects = stack.get(ComponentRegistry.BANNER_EFFECTS);
        if (original == null || effects == null || effects.isEmpty()) return original;
        return new BannerPatternLayers(new EffectsLayerList(original.layers(), effects));
    }

    @Inject(method = "submit(Lnet/minecraft/world/level/block/entity/BannerPatternLayers;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V", at = @At("HEAD"))
    private void nekomasfixed$start(BannerPatternLayers layers, ItemDisplayContext context, PoseStack pose, SubmitNodeCollector collector, int light, int overlay, boolean foil, int outline, CallbackInfo ci) {
        if (layers != null && layers.layers() instanceof EffectsLayerList list) {
            BannerEffectsContext.set(list.effects, false);
        }
    }

    @Inject(method = "submit(Lnet/minecraft/world/level/block/entity/BannerPatternLayers;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V", at = @At("RETURN"))
    private void nekomasfixed$end(BannerPatternLayers layers, ItemDisplayContext context, PoseStack pose, SubmitNodeCollector collector, int light, int overlay, boolean foil, int outline, CallbackInfo ci) {
        BannerEffectsContext.reset();
    }
}

package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.render.other.BannerEffectsRender;
import net.greenjab.nekomasfixed.util.SheepGlowAccess;
import net.minecraft.client.renderer.entity.layers.SheepFurLayer;
import net.minecraft.world.entity.animal.Sheep;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SheepFurLayer.class)
public class SheepGlowFurLayerMixin {

    @ModifyVariable(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/Sheep;FFFFFF)V",
            at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private int nekomasfixed$glowWool(int light, @Local(argsOnly = true) Sheep sheep) {
        if (NFOOCompat.active()) return light;
        return sheep instanceof SheepGlowAccess access && access.nekomasfixed$isGlowing() ? BannerEffectsRender.GLOW_STRENGTH : light;
    }
}

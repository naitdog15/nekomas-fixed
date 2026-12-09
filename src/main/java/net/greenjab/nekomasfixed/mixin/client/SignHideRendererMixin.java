package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.util.SignHideAccess;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// wraps the call site so the hanging sign override is skipped too
@Mixin(SignRenderer.class)
public class SignHideRendererMixin {

    @WrapOperation(method = "renderSignWithText",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/SignRenderer;renderSign(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/world/level/block/state/properties/WoodType;Lnet/minecraft/client/model/Model;)V"))
    private void nekomasfixed$skipBoard(SignRenderer renderer, PoseStack pose, MultiBufferSource buffers, int light, int overlay, WoodType woodType, Model model,
                                        Operation<Void> original, @Local(argsOnly = true) SignBlockEntity sign) {
        if (!(sign instanceof SignHideAccess access && access.nekomasfixed$isBackgroundHidden())) {
            original.call(renderer, pose, buffers, light, overlay, woodType, model);
            return;
        }
        // push the text onto the wall
        if (sign.getBlockState().getBlock() instanceof WallSignBlock) {
            pose.translate(0.0F, 0.0F, -0.062F);
            pose.scale(1.0F, 1.0F, 0.0F);
        }
    }
}

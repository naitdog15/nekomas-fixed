package net.greenjab.nekomasfixed.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.render.other.SignHideContext;
import net.greenjab.nekomasfixed.target_access_class.SignAccess;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignRenderer.class)
public class SignHideRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/SignBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
            at = @At("TAIL"))
    private void nekomasfixed$extractHidden(SignBlockEntity sign, SignRenderState state, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay overlay, CallbackInfo ci) {
        ((SignAccess) state).nekomasfixed$setHideBackground(sign instanceof SignAccess access && access.nekomasfixed$isBackgroundHidden());
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("HEAD"))
    private void nekomasfixed$startHidden(SignRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        SignHideContext.hidden = ((SignAccess) state).nekomasfixed$isBackgroundHidden();
        SignHideContext.wall = state.blockState.getBlock() instanceof WallSignBlock;
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("RETURN"))
    private void nekomasfixed$endHidden(SignRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        SignHideContext.reset();
    }

    // skip the board and push the text onto the wall
    @Inject(method = "submitSign", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$skipBoard(PoseStack poseStack, int light, WoodType woodType, Model.Simple model, ModelFeatureRenderer.CrumblingOverlay crumbling, SubmitNodeCollector collector, CallbackInfo ci) {
        if (!SignHideContext.hidden) return;
        if (SignHideContext.wall) {
            poseStack.translate(0.0F, 0.0F, -0.062F);
            poseStack.scale(1.0F, 1.0F, 0.0F);
        }
        ci.cancel();
    }
}

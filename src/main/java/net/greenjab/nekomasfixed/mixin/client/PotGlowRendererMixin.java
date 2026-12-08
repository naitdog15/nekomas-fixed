package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.render.other.PotGlowContext;
import net.greenjab.nekomasfixed.target_access_class.DecoratedPotAccess;
import net.greenjab.nekomasfixed.util.GlobalVariables;
import net.greenjab.nekomasfixed.util.PotGlowHolder;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import net.minecraft.client.renderer.blockentity.state.DecoratedPotRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(DecoratedPotRenderer.class)
public class PotGlowRendererMixin {
    @Shadow
    @Final
    private MaterialSet materials;
    @Shadow
    @Final
    private ModelPart frontSide;
    @Shadow
    @Final
    private ModelPart backSide;
    @Shadow
    @Final
    private ModelPart leftSide;
    @Shadow
    @Final
    private ModelPart rightSide;

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/DecoratedPotBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
            at = @At("TAIL"))
    private void nekomasfixed$extractGlow(DecoratedPotBlockEntity pot, DecoratedPotRenderState state, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay overlay, CallbackInfo ci) {
        boolean[] glows = null;
        if (pot instanceof DecoratedPotAccess access) {
            for (int i = 0; i < 4; i++) {
                if (access.nekomasfixed$getSherdGlow(i)) {
                    if (glows == null) glows = new boolean[4];
                    glows[i] = true;
                }
            }
        }
        ((PotGlowHolder) state).nekomasfixed$setGlows(glows);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("HEAD"))
    private void nekomasfixed$startBlockEntity(DecoratedPotRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        PotGlowContext.blockEntity = ((PotGlowHolder) state).nekomasfixed$getGlows();
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("RETURN"))
    private void nekomasfixed$endBlockEntity(DecoratedPotRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        PotGlowContext.blockEntity = null;
    }

    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILnet/minecraft/world/level/block/entity/PotDecorations;I)V", at = @At("HEAD"))
    private void nekomasfixed$startSides(PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, PotDecorations decorations, int outline, CallbackInfo ci) {
        boolean[] glows = PotGlowContext.blockEntity;
        PotGlowContext.active = glows != null ? glows : PotGlowContext.forItem(decorations);
    }

    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILnet/minecraft/world/level/block/entity/PotDecorations;I)V", at = @At("RETURN"))
    private void nekomasfixed$endSides(PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, PotDecorations decorations, int outline, CallbackInfo ci) {
        PotGlowContext.active = null;
    }

    @WrapOperation(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILnet/minecraft/world/level/block/entity/PotDecorations;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ZZILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;I)V"))
    private void nekomasfixed$glowSide(SubmitNodeCollector collector, ModelPart part, PoseStack pose, RenderType renderType, int light, int overlay, TextureAtlasSprite sprite, boolean sheared, boolean foil, int color, ModelFeatureRenderer.CrumblingOverlay crumbling, int outline, Operation<Void> original, @Local(argsOnly = true) PotDecorations decorations) {
        boolean[] glows = PotGlowContext.active;
        int face = part == frontSide ? DecoratedPotAccess.FRONT : part == backSide ? DecoratedPotAccess.BACK : part == leftSide ? DecoratedPotAccess.LEFT : part == rightSide ? DecoratedPotAccess.RIGHT : -1;
        if (glows != null && face != -1 && glows[face]) {
            Optional<Item> sherd = switch (face) {
                case DecoratedPotAccess.FRONT -> decorations.front();
                case DecoratedPotAccess.BACK -> decorations.back();
                case DecoratedPotAccess.LEFT -> decorations.left();
                default -> decorations.right();
            };
            Material glowMaterial = sherd.isPresent() ? PotGlowContext.glowMaterial(sherd.get()) : null;
            if (glowMaterial != null) sprite = materials.get(glowMaterial);
            light = GlobalVariables.GLOW_STRENGTH;
        }
        original.call(collector, part, pose, renderType, light, overlay, sprite, sheared, foil, color, crumbling, outline);
    }
}

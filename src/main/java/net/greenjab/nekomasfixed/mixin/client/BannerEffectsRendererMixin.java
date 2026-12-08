package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.render.other.BannerEffectsContext;
import net.greenjab.nekomasfixed.target_access_class.BannerAccess;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsHolder;
import net.greenjab.nekomasfixed.util.GlobalVariables;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.blockentity.state.BannerRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerRenderer.class)
public class BannerEffectsRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/BannerBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/BannerRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
            at = @At("TAIL"))
    private void nekomasfixed$extractEffects(BannerBlockEntity banner, BannerRenderState state, float partialTick, Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay overlay, CallbackInfo ci) {
        ((BannerEffectsHolder) state).nekomasfixed$setEffects(banner instanceof BannerAccess access ? access.nekomasfixed$getBannerEffects() : BannerEffects.EMPTY);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/BannerRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("HEAD"))
    private void nekomasfixed$startEffects(BannerRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        BannerEffectsContext.set(((BannerEffectsHolder) state).nekomasfixed$getEffects(), !state.standing);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/BannerRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
            at = @At("RETURN"))
    private void nekomasfixed$endEffects(BannerRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        BannerEffectsContext.reset();
    }

    // pole and bar
    @WrapOperation(method = "submitBanner", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private static void nekomasfixed$skipPole(SubmitNodeCollector collector, Model<Object> model, Object state, PoseStack pose, RenderType renderType, int light, int overlay, int color, TextureAtlasSprite sprite, int outline, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original) {
        if (!BannerEffectsContext.effects.isBackgroundHidden()) {
            original.call(collector, model, state, pose, renderType, light, overlay, color, sprite, outline, crumbling);
        }
    }

    // the cloth itself
    @WrapOperation(method = "submitPatterns", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private static void nekomasfixed$skipCloth(SubmitNodeCollector collector, Model<Object> model, Object state, PoseStack pose, RenderType renderType, int light, int overlay, int color, TextureAtlasSprite sprite, int outline, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original, @Local(argsOnly = true, ordinal = 0) boolean isBanner) {
        if (!(BannerEffectsContext.effects.isBackgroundHidden() && isBanner)) {
            original.call(collector, model, state, pose, renderType, light, overlay, color, sprite, outline, crumbling);
        }
    }

    // a hidden shield background swaps to the plain shield sprite
    @WrapOperation(method = "submitPatterns", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/client/resources/model/MaterialSet;get(Lnet/minecraft/client/resources/model/Material;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;"))
    private static TextureAtlasSprite nekomasfixed$plainShield(MaterialSet materials, Material material, Operation<TextureAtlasSprite> original, @Local(argsOnly = true, ordinal = 0) boolean isBanner) {
        if (BannerEffectsContext.effects.isBackgroundHidden() && !isBanner) {
            return original.call(materials, net.minecraft.client.resources.model.ModelBakery.NO_PATTERN_SHIELD);
        }
        return original.call(materials, material);
    }

    // the dyed base layer
    @WrapOperation(method = "submitPatterns", at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/minecraft/client/renderer/blockentity/BannerRenderer;submitPatternLayer(Lnet/minecraft/client/resources/model/MaterialSet;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/resources/model/Material;Lnet/minecraft/world/item/DyeColor;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private static void nekomasfixed$skipBaseLayer(MaterialSet materials, PoseStack pose, SubmitNodeCollector collector, int light, int overlay, Model<Object> model, Object state, Material material, DyeColor color, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original) {
        if (!BannerEffectsContext.effects.isBackgroundHidden()) {
            original.call(materials, pose, collector, light, overlay, model, state, material, color, crumbling);
        }
    }

    // glowing patterns: full light, brighter colour
    @WrapOperation(method = "submitPatternLayer", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private static void nekomasfixed$glowPattern(SubmitNodeCollector collector, Model<Object> model, Object state, PoseStack pose, RenderType renderType, int light, int overlay, int color, TextureAtlasSprite sprite, int outline, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original, @Local(argsOnly = true) Material material) {
        if (BannerEffectsContext.effects.isGlowing() && material != Sheets.BANNER_BASE && material != Sheets.SHIELD_BASE) {
            original.call(collector, model, state, pose, renderType, GlobalVariables.GLOW_STRENGTH, overlay, GlobalVariables.brighten(color), sprite, outline, crumbling);
        } else {
            original.call(collector, model, state, pose, renderType, light, overlay, color, sprite, outline, crumbling);
        }
    }

    // wall banners without a background sit further out
    @Inject(method = "submitPatterns", at = @At("HEAD"))
    private static void nekomasfixed$wallShift(MaterialSet materials, PoseStack pose, SubmitNodeCollector collector, int light, int overlay, Model<Object> model, Object state, Material material, boolean isBanner, DyeColor color, BannerPatternLayers patterns, boolean glint, ModelFeatureRenderer.CrumblingOverlay crumbling, int outline, CallbackInfo ci) {
        if (isBanner && BannerEffectsContext.wall && BannerEffectsContext.effects.isBackgroundHidden()) {
            pose.translate(0.0F, 0.0F, 0.2F);
        }
    }
}

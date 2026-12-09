package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.datafixers.util.Pair;
import net.greenjab.nekomasfixed.render.other.BannerEffectsRender;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsAccess;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.WallBannerBlock;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(BannerRenderer.class)
public class BannerEffectsRendererMixin {

    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/BannerBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("HEAD"))
    private void nekomasfixed$startEffects(BannerBlockEntity banner, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci) {
        BannerEffects effects = banner instanceof BannerEffectsAccess access ? access.nekomasfixed$getBannerEffects() : BannerEffects.EMPTY;
        if (NFOOCompat.active()) {
            effects = effects.hideBackground() ? new BannerEffects(banner.getPersistentData().getBoolean("Glowing"), true) : BannerEffects.EMPTY;
        }
        BannerEffectsRender.set(effects, banner.getBlockState().getBlock() instanceof WallBannerBlock);
    }

    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/BannerBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("RETURN"))
    private void nekomasfixed$endEffects(BannerBlockEntity banner, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci) {
        BannerEffectsRender.reset();
    }

    // pole and bar
    @WrapOperation(method = "render(Lnet/minecraft/world/level/block/entity/BannerBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
    private void nekomasfixed$skipPole(ModelPart part, PoseStack pose, VertexConsumer consumer, int light, int overlay, Operation<Void> original) {
        if (!BannerEffectsRender.effects.hideBackground()) {
            original.call(part, pose, consumer, light, overlay);
        }
    }

    @Inject(method = "renderPatterns(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/resources/model/Material;ZLjava/util/List;Z)V",
            at = @At("HEAD"), cancellable = true)
    private static void nekomasfixed$effectPatterns(PoseStack pose, MultiBufferSource buffers, int light, int overlay, ModelPart flag, Material base,
                                                    boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, boolean glint, CallbackInfo ci) {
        if (BannerEffectsRender.renderPatterns(pose, buffers, light, overlay, flag, base, banner, patterns, glint, null)) {
            ci.cancel();
        }
    }
}

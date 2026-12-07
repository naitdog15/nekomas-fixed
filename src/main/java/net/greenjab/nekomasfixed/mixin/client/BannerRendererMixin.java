package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import net.greenjab.nekomasfixed.registry.block.AncientBanner;
import net.greenjab.nekomasfixed.render.other.AncientBannerRender;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(BannerRenderer.class)
public class BannerRendererMixin {
    @WrapOperation(
            method = "render(Lnet/minecraft/world/level/block/entity/BannerBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/BannerRenderer;renderPatterns(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/resources/model/Material;ZLjava/util/List;)V"))
    private void nekomasfixed$ancientBase(PoseStack pose, MultiBufferSource buffers, int light, int overlay, ModelPart flag, Material base,
                                          boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, Operation<Void> original,
                                          @Local(argsOnly = true) BannerBlockEntity be) {
        if (be.getBlockState().getBlock() instanceof AncientBanner ancient) {
            AncientBannerRender.renderPatterns(pose, buffers, light, overlay, flag, base, banner, patterns, ancient.getAncientColor());
        } else {
            original.call(pose, buffers, light, overlay, flag, base, banner, patterns);
        }
    }
}

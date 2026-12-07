package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.registry.block.AncientBanner;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashMap;
import java.util.Map;

@Mixin(BlockEntityWithoutLevelRenderer.class)
public class BlockEntityWithoutLevelRendererMixin {
    @Unique
    private static final Map<Block, BannerBlockEntity> NEKOMASFIXED$BANNERS = new HashMap<>();

    @WrapOperation(
            method = "renderByItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;renderItem(Lnet/minecraft/world/level/block/entity/BlockEntity;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)Z"))
    private boolean nekomasfixed$ancientBanner(BlockEntityRenderDispatcher dispatcher, BlockEntity be, PoseStack pose, MultiBufferSource buffers,
                                               int light, int overlay, Operation<Boolean> original, @Local(argsOnly = true) ItemStack stack) {
        if (stack.getItem() instanceof BannerItem item && item.getBlock() instanceof AncientBanner) {
            BannerBlockEntity ancient = NEKOMASFIXED$BANNERS.computeIfAbsent(item.getBlock(),
                    b -> new BannerBlockEntity(BlockPos.ZERO, b.defaultBlockState()));
            ancient.fromItem(stack, item.getColor());
            return original.call(dispatcher, ancient, pose, buffers, light, overlay);
        }
        return original.call(dispatcher, be, pose, buffers, light, overlay);
    }
}

package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.render.other.BannerEffectsRender;
import net.greenjab.nekomasfixed.render.other.PotGlowMaterials;
import net.greenjab.nekomasfixed.util.PotGlowAccess;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DecoratedPotRenderer.class)
public class PotGlowRendererMixin {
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

    @WrapOperation(method = "render(Lnet/minecraft/world/level/block/entity/DecoratedPotBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/DecoratedPotRenderer;renderSide(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/Material;)V"))
    private void nekomasfixed$glowSide(DecoratedPotRenderer renderer, ModelPart part, PoseStack pose, MultiBufferSource buffers, int light, int overlay, Material material,
                                       Operation<Void> original, @Local(argsOnly = true) DecoratedPotBlockEntity pot) {
        if (!NFOOCompat.active() && pot instanceof PotGlowAccess access && access.nekomasfixed$getGlowMask() != 0) {
            int face = part == frontSide ? PotGlowAccess.FRONT : part == backSide ? PotGlowAccess.BACK
                    : part == leftSide ? PotGlowAccess.LEFT : part == rightSide ? PotGlowAccess.RIGHT : -1;
            if (face != -1 && access.nekomasfixed$isGlowing(face)) {
                DecoratedPotBlockEntity.Decorations decorations = pot.getDecorations();
                Item sherd = switch (face) {
                    case PotGlowAccess.FRONT -> decorations.front();
                    case PotGlowAccess.BACK -> decorations.back();
                    case PotGlowAccess.LEFT -> decorations.left();
                    default -> decorations.right();
                };
                Material glow = PotGlowMaterials.get(sherd);
                original.call(renderer, part, pose, buffers, BannerEffectsRender.GLOW_STRENGTH, overlay, glow != null ? glow : material);
                return;
            }
        }
        original.call(renderer, part, pose, buffers, light, overlay, material);
    }
}

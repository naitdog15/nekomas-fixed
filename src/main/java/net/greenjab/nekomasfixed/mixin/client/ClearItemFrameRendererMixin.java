package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.registry.entity.ClearItemFrameEntity;
import net.greenjab.nekomasfixed.render.entity.ClearItemFrameModels;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFrameRenderer.class)
public class ClearItemFrameRendererMixin {

    @ModifyExpressionValue(method = "render(Lnet/minecraft/world/entity/decoration/ItemFrame;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/model/ModelManager;getModel(Lnet/minecraft/client/resources/model/ModelResourceLocation;)Lnet/minecraft/client/resources/model/BakedModel;"))
    private BakedModel nekomasfixed$clearModel(BakedModel original, @Local(argsOnly = true) ItemFrame entity) {
        return entity instanceof ClearItemFrameEntity ? ClearItemFrameModels.get(entity.getItem().is(Items.FILLED_MAP)) : original;
    }

    // soft-fails to the solid sheet if the call site differs
    @ModifyExpressionValue(method = "render(Lnet/minecraft/world/entity/decoration/ItemFrame;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;solidBlockSheet()Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType nekomasfixed$clearSheet(RenderType original, @Local(argsOnly = true) ItemFrame entity) {
        return entity instanceof ClearItemFrameEntity ? Sheets.translucentCullBlockSheet() : original;
    }
}

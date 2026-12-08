package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.registry.other.ArmorGlint;
import net.greenjab.nekomasfixed.registry.other.GlintColor;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.other.TintedGlint;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EquipmentLayerRenderer.class)
public class ArmorGlintRenderMixin {

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorEntityGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType nekomasfixed$tintArmorGlint(Operation<RenderType> original, @Local(argsOnly = true) EquipmentClientInfo.LayerType layerType, @Local(argsOnly = true) ItemStack stack) {
        if (layerType == EquipmentClientInfo.LayerType.WINGS) {
            return original.call();
        }
        ArmorGlint glint = stack.get(ComponentRegistry.ARMOR_GLINT);
        if (glint == null) {
            return original.call();
        }
        GlintColor color = TintedGlint.resolve(glint.color());
        if (color == null) {
            return original.call();
        }
        RenderType tinted = TintedGlint.armorGlint(color.colorAt(Util.getMillis()), color.texture().orElse(null));
        return tinted != null ? tinted : original.call();
    }
}

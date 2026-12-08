package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.greenjab.nekomasfixed.util.GlobalVariables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EquipmentLayerRenderer.class)
public class EchoingTrimLayerMixin {
    @Unique
    private TextureAtlas nekomasfixed$trimAtlas;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void nekomasfixed$captureAtlas(EquipmentAssetManager assets, TextureAtlas atlas, CallbackInfo ci) {
        this.nekomasfixed$trimAtlas = atlas;
    }

    // the trim submit is the third submitModel in renderLayers
    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
            at = @At(value = "INVOKE", ordinal = 2,
                    target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private void nekomasfixed$echoingTrim(OrderedSubmitNodeCollector collector, Model<Object> model, Object state, PoseStack pose, RenderType renderType, int light, int overlay, int color, TextureAtlasSprite sprite, int outline, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original,
                                          @Local(argsOnly = true) ItemStack stack, @Local(argsOnly = true) EquipmentClientInfo.LayerType layerType, @Local(argsOnly = true) ResourceKey<EquipmentAsset> assetKey, @Local ArmorTrim trim) {
        Minecraft minecraft = Minecraft.getInstance();
        EchoingKeyframe.KeyframePair pair = minecraft.level == null || nekomasfixed$trimAtlas == null ? null
                : EchoingKeyframe.buildKeyFrames(stack, Math.floorDiv(minecraft.level.getGameTime(), 10L));
        if (pair == null) {
            original.call(collector, model, state, pose, renderType, light, overlay, color, sprite, outline, crumbling);
            return;
        }

        float t = Math.floorMod(minecraft.level.getGameTime(), 10L) * 0.1F;
        float fadeIn = (1.0F - Mth.cos(Mth.PI * t)) * 0.5F;
        EchoingKeyframe first = pair.first();
        EchoingKeyframe second = pair.second();
        if (second.hidden()) {
            nekomasfixed$draw(collector, model, state, pose, renderType, light, overlay, outline, crumbling, original, first, 1.0F - fadeIn, trim, layerType, assetKey);
        } else if (first.hidden()) {
            nekomasfixed$draw(collector, model, state, pose, renderType, light, overlay, outline, crumbling, original, second, fadeIn, trim, layerType, assetKey);
        } else {
            nekomasfixed$draw(collector, model, state, pose, renderType, light, overlay, outline, crumbling, original, first, 1.0F, trim, layerType, assetKey);
            if (!first.material().equals(second.material()) || first.glowing() != second.glowing()) {
                nekomasfixed$draw(collector, model, state, pose, renderType, light, overlay, outline, crumbling, original, second, fadeIn, trim, layerType, assetKey);
            }
        }
    }

    @Unique
    private void nekomasfixed$draw(OrderedSubmitNodeCollector collector, Model<Object> model, Object state, PoseStack pose, RenderType renderType, int light, int overlay, int outline, ModelFeatureRenderer.CrumblingOverlay crumbling, Operation<Void> original,
                                   EchoingKeyframe keyframe, float alpha, ArmorTrim base, EquipmentClientInfo.LayerType layerType, ResourceKey<EquipmentAsset> assetKey) {
        if (keyframe.hidden() || alpha <= 0.0F) return;
        ArmorTrim trim = keyframe.toTrim(base);
        TextureAtlasSprite sprite = nekomasfixed$trimAtlas.getSprite(trim.layerAssetId(layerType.trimAssetPrefix(), assetKey));
        RenderType type = alpha < 1.0F ? RenderTypes.armorTranslucent(Sheets.ARMOR_TRIMS_SHEET) : renderType;
        original.call(collector, model, state, pose, type, keyframe.glowing() ? GlobalVariables.GLOW_STRENGTH : light, overlay, ARGB.white(alpha), sprite, outline, crumbling);
    }
}

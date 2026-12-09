package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidArmorLayer.class)
public class EchoingTrimLayerMixin {
    @Shadow @Final private TextureAtlas armorTrimAtlas;

    @Unique
    private ItemStack nekomasfixed$echoStack = ItemStack.EMPTY;

    @Inject(method = "renderArmorPiece", at = @At("HEAD"))
    private void nekomasfixed$echoEnter(PoseStack poseStack, MultiBufferSource buffer, LivingEntity entity, EquipmentSlot slot,
                                        int light, HumanoidModel<?> model, CallbackInfo ci) {
        this.nekomasfixed$echoStack = entity.getItemBySlot(slot);
    }

    @Inject(method = "renderArmorPiece", at = @At("RETURN"))
    private void nekomasfixed$echoExit(PoseStack poseStack, MultiBufferSource buffer, LivingEntity entity, EquipmentSlot slot,
                                       int light, HumanoidModel<?> model, CallbackInfo ci) {
        this.nekomasfixed$echoStack = ItemStack.EMPTY;
    }

    @Inject(method = "renderTrim", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$echoingTrim(ArmorMaterial material, PoseStack pose, MultiBufferSource buffer, int light, ArmorTrim trim,
                                          HumanoidModel<?> model, boolean inner, CallbackInfo ci) {
        if (NFOOCompat.active()) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || nekomasfixed$echoStack.isEmpty()) return;
        if (net.minecraftforge.fml.ModList.get().isLoaded("overdueoverhauls") && nekomasfixed$echoStack.hasTag()
                && (nekomasfixed$echoStack.getTag().getBoolean("GlowingTrim") || nekomasfixed$echoStack.getTag().getBoolean("Echoing"))) return;
        long time = minecraft.level.getGameTime();
        EchoingKeyframe.KeyframePair pair = EchoingKeyframe.buildKeyFrames(nekomasfixed$echoStack, trim, Math.floorDiv(time, 10L), minecraft.level.registryAccess());
        if (pair == null) return;
        ci.cancel();

        float t = Math.floorMod(time, 10L) * 0.1F;
        float fadeIn = (1.0F - Mth.cos(Mth.PI * t)) * 0.5F;
        EchoingKeyframe first = pair.first();
        EchoingKeyframe second = pair.second();
        if (second.hidden()) {
            nekomasfixed$draw(material, pose, buffer, light, trim, model, inner, first, 1.0F - fadeIn);
        } else if (first.hidden()) {
            nekomasfixed$draw(material, pose, buffer, light, trim, model, inner, second, fadeIn);
        } else {
            nekomasfixed$draw(material, pose, buffer, light, trim, model, inner, first, 1.0F);
            if (!first.sameMaterial(second) || first.glowing() != second.glowing()) {
                nekomasfixed$draw(material, pose, buffer, light, trim, model, inner, second, fadeIn);
            }
        }
    }

    @Unique
    private void nekomasfixed$draw(ArmorMaterial material, PoseStack pose, MultiBufferSource buffer, int light, ArmorTrim base,
                                   HumanoidModel<?> model, boolean inner, EchoingKeyframe keyframe, float alpha) {
        if (keyframe.hidden() || alpha <= 0.0F) return;
        ArmorTrim trim = keyframe.toTrim(base);
        TextureAtlasSprite sprite = armorTrimAtlas.getSprite(inner ? trim.innerTexture(material) : trim.outerTexture(material));
        RenderType type = alpha < 1.0F ? RenderType.entityTranslucent(Sheets.ARMOR_TRIMS_SHEET) : Sheets.armorTrimsSheet();
        VertexConsumer consumer = sprite.wrap(buffer.getBuffer(type));
        model.renderToBuffer(pose, consumer, keyframe.glowing() ? LightTexture.FULL_BRIGHT : light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, alpha);
    }
}

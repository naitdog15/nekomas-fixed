package net.greenjab.nekomasfixed.render.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.registries.ModEntityLayerRegistry;
import net.greenjab.nekomasfixed.registry.item.GoatHornHelmetItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

public class GoatHornHelmetLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>> extends RenderLayer<S, M> {

    private final ModelPart helmetPart;
    private final ModelPart helmetPartTrim;
    private final TextureAtlas trimAtlas;

    public GoatHornHelmetLayer(RenderLayerParent<S, M> context, EntityModelSet entityModels, TextureAtlas trimAtlas) {
        super(context);
        this.helmetPart = entityModels.bakeLayer(ModEntityLayerRegistry.GOAT_HORN_HELMET).getChild("head").getChild("Helmet");
        this.helmetPartTrim = entityModels.bakeLayer(ModEntityLayerRegistry.GOAT_HORN_HELMET_TRIM).getChild("head").getChild("Helmet");
        this.trimAtlas = trimAtlas;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light, S state, float yRot, float xRot) {
        if (state.isInvisible) return;
        ItemStack headStack = state.headEquipment;
        if (!(headStack.getItem() instanceof GoatHornHelmetItem helmet)) return;

        M parentModel = this.getParentModel();

        poseStack.pushPose();
        parentModel.root().translateAndRotate(poseStack);
        parentModel.head.translateAndRotate(poseStack);

        int overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0F);

        Identifier texture = helmet.getTier().getTexture().withSuffix(".png");
        RenderType renderType = RenderTypes.entityCutout(texture);
        collector.order(0).submitModelPart(this.helmetPart, poseStack, renderType, light, overlay, null, false, false, -1, null, state.outlineColor);

        ArmorTrim trim = headStack.get(DataComponents.TRIM);
        if (trim != null) {
            Identifier spriteId = trim.layerAssetId(EquipmentClientInfo.LayerType.HUMANOID.trimAssetPrefix(), helmet.getTier().getMaterial().assetId());
            TextureAtlasSprite sprite = this.trimAtlas.getSprite(spriteId);
            RenderType trimRenderType = Sheets.armorTrimsSheet(trim.pattern().value().decal());

            poseStack.pushPose();
            poseStack.scale(1.001F, 1.001F, 1.001F);
            collector.order(1).submitModelPart(this.helmetPartTrim, poseStack, trimRenderType, light, overlay, sprite, false, false, -1, null, state.outlineColor);
            poseStack.popPose();
        }

        poseStack.popPose();
    }
}

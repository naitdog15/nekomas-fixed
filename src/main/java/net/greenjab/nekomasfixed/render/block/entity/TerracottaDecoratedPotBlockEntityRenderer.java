package net.greenjab.nekomasfixed.render.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.entity.PotMaps;
import net.greenjab.nekomasfixed.registry.block.entity.TerracottaDecoratedPotBlockEntity;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.PotSherds;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import org.joml.Quaternionf;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public class TerracottaDecoratedPotBlockEntityRenderer implements BlockEntityRenderer<TerracottaDecoratedPotBlockEntity> {
    public static final ModelLayerLocation CUSTOM_POT_SIDES = new ModelLayerLocation(NekomasFixed.id("custom_pot_sides"), "main");
    private static final Map<String, Material> MATERIALS = new HashMap<>();
    private static final Material VANILLA_SIDE = new Material(Sheets.DECORATED_POT_SHEET, new ResourceLocation("entity/decorated_pot/decorated_pot_side"));

    private final ModelPart neck, top, bottom;
    private final ModelPart frontSide, backSide, leftSide, rightSide;
    private final ModelPart frontPane, backPane, leftPane, rightPane;

    public TerracottaDecoratedPotBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this(context.getModelSet());
    }

    public TerracottaDecoratedPotBlockEntityRenderer(EntityModelSet modelSet) {
        ModelPart baseRoot = modelSet.bakeLayer(ModelLayers.DECORATED_POT_BASE);
        this.neck = baseRoot.getChild("neck");
        this.top = baseRoot.getChild("top");
        this.bottom = baseRoot.getChild("bottom");
        ModelPart sidesRoot = modelSet.bakeLayer(CUSTOM_POT_SIDES);
        this.frontSide = sidesRoot.getChild("front");
        this.backSide = sidesRoot.getChild("back");
        this.leftSide = sidesRoot.getChild("left");
        this.rightSide = sidesRoot.getChild("right");
        this.frontPane = sidesRoot.getChild("front_pane");
        this.backPane = sidesRoot.getChild("back_pane");
        this.leftPane = sidesRoot.getChild("left_pane");
        this.rightPane = sidesRoot.getChild("right_pane");
    }

    public static LayerDefinition createSidesLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeListBuilder sidePlane = CubeListBuilder.create().texOffs(1, 0).addBox(0.0F, 0.0F, 0.0F, 14.0F, 16.0F, 0.0F, EnumSet.of(Direction.NORTH));
        PartPose back = PartPose.offsetAndRotation(15.0F, 16.0F, 1.0F, 0.0F, 0.0F, (float) Math.PI);
        PartPose left = PartPose.offsetAndRotation(1.0F, 16.0F, 1.0F, 0.0F, (float) (-Math.PI / 2), (float) Math.PI);
        PartPose right = PartPose.offsetAndRotation(15.0F, 16.0F, 15.0F, 0.0F, (float) (Math.PI / 2), (float) Math.PI);
        PartPose front = PartPose.offsetAndRotation(1.0F, 16.0F, 15.0F, (float) Math.PI, 0.0F, 0.0F);
        root.addOrReplaceChild("back", sidePlane, back);
        root.addOrReplaceChild("left", sidePlane, left);
        root.addOrReplaceChild("right", sidePlane, right);
        root.addOrReplaceChild("front", sidePlane, front);
        root.addOrReplaceChild("back_pane", sidePlane, back);
        root.addOrReplaceChild("left_pane", sidePlane, left);
        root.addOrReplaceChild("right_pane", sidePlane, right);
        root.addOrReplaceChild("front_pane", sidePlane, front);
        return LayerDefinition.create(mesh, 16, 16);
    }

    @Override
    public void render(TerracottaDecoratedPotBlockEntity pot, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - pot.getDirection().toYRot()));
        poseStack.translate(-0.5, 0.0, -0.5);

        TerracottaDecoratedPotBlockEntity.WobbleStyle wobble = pot.lastWobbleStyle;
        if (wobble != null && pot.getLevel() != null) {
            float progress = ((float) (pot.getLevel().getGameTime() - pot.wobbleStartedAtTick) + partialTick) / wobble.duration;
            if (progress >= 0.0F && progress <= 1.0F) {
                if (wobble == TerracottaDecoratedPotBlockEntity.WobbleStyle.POSITIVE) {
                    float time = progress * (float) (Math.PI * 2);
                    float tiltX = -1.5F * (Mth.cos(time) + 0.5F) * Mth.sin(time / 2.0F);
                    rotateAround(poseStack, Axis.XP.rotation(tiltX * 0.015625F), 0.5F, 0.0F, 0.5F);
                    rotateAround(poseStack, Axis.ZP.rotation(Mth.sin(time) * 0.015625F), 0.5F, 0.0F, 0.5F);
                } else {
                    float turn = Mth.sin(-progress * 3.0F * (float) Math.PI) * 0.125F;
                    rotateAround(poseStack, Axis.YP.rotation(turn * (1.0F - progress)), 0.5F, 0.0F, 0.5F);
                }
            }
        }

        renderPot(pot.getSherds(), pot.getEngravingDecorations(), pot.getPotFace(), poseStack, buffer, light, overlay);
        poseStack.popPose();
    }

    private static void rotateAround(PoseStack poseStack, Quaternionf rotation, float x, float y, float z) {
        poseStack.translate(x, y, z);
        poseStack.mulPose(rotation);
        poseStack.translate(-x, -y, -z);
    }

    public void renderPot(PotSherds sherds, PotEngravingDecoration engraved, PotFaceDecoration potFace, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        String face = PotMaps.faceName(potFace.getSafeBlock());

        VertexConsumer baseBuffer = potMaterial("terracotta_decorated_pot_" + face + PotMaps.SpritePart.BASE).buffer(buffer, RenderType::entitySolid);
        this.neck.render(poseStack, baseBuffer, light, overlay);
        this.top.render(poseStack, baseBuffer, light, overlay);
        this.bottom.render(poseStack, baseBuffer, light, overlay);

        VertexConsumer paneBuffer = potMaterial("terracotta_decorated_pot_" + face + PotMaps.SpritePart.SIDE).buffer(buffer, RenderType::entityCutout);
        this.leftPane.render(poseStack, paneBuffer, light, overlay);
        this.rightPane.render(poseStack, paneBuffer, light, overlay);
        this.backPane.render(poseStack, paneBuffer, light, overlay);
        this.frontPane.render(poseStack, paneBuffer, light, overlay);

        renderSide(this.frontSide, SpriteFacing.FRONT, sherds, engraved, potFace, poseStack, buffer, light, overlay);
        renderSide(this.backSide, SpriteFacing.BACK, sherds, engraved, potFace, poseStack, buffer, light, overlay);
        renderSide(this.leftSide, SpriteFacing.LEFT, sherds, engraved, potFace, poseStack, buffer, light, overlay);
        renderSide(this.rightSide, SpriteFacing.RIGHT, sherds, engraved, potFace, poseStack, buffer, light, overlay);
    }

    private void renderSide(ModelPart part, SpriteFacing facing, PotSherds sherds, PotEngravingDecoration engraved, PotFaceDecoration potFace,
                            PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        Material material = getSideMaterial(facing, sherds, engraved, potFace);
        if (material == null) return;
        if (material.sprite().contents().name().equals(MissingTextureAtlasSprite.getLocation())) return;
        part.render(poseStack, material.buffer(buffer, RenderType::entityTranslucent), light, overlay);
    }

    @Nullable
    private static Material getSideMaterial(SpriteFacing facing, PotSherds sherds, PotEngravingDecoration engraved, PotFaceDecoration potFace) {
        Item sherd = sherds.get(facing);
        String sherdName = PotMaps.SHERD_TO_STRING_MAPPING.getOrDefault(sherd, "blank");
        String engravedName = PotMaps.ITEM_TO_STRING_MAPPING.get(engraved.getDecoration(facing));

        if (engravedName != null) {
            return trimMaterial(sherdName + "_" + engravedName);
        }
        if (potFace.getSafeBlock() == Blocks.BRICKS) {
            if (sherd != Items.BRICK) {
                Material vanilla = Sheets.getDecoratedPotMaterial(DecoratedPotPatterns.getResourceKey(sherd));
                if (vanilla != null) return vanilla;
            }
            return VANILLA_SIDE;
        }
        return potMaterial("terracotta_decorated_pot_blank_" + sherdName + "_pottery_pattern");
    }

    private static Material trimMaterial(String name) {
        return MATERIALS.computeIfAbsent("trim:" + name, key -> new Material(Sheets.DECORATED_POT_SHEET, NekomasFixed.id("trims/entity/pot/" + name)));
    }

    private static Material potMaterial(String name) {
        return MATERIALS.computeIfAbsent(name, key -> new Material(Sheets.DECORATED_POT_SHEET, NekomasFixed.id("entity/terracotta_decorated_pot/" + key)));
    }
}

package net.greenjab.nekomasfixed.render.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.TerracottaDecoratedPotBlock;
import net.greenjab.nekomasfixed.registry.block.entity.PotMaps;
import net.greenjab.nekomasfixed.registry.block.entity.TerracottaDecoratedPotBlockEntity;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.render.block.entity.state.TerracottaDecoratePotRenderState;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

public class TerracottaDecoratedPotBlockEntityRenderer implements BlockEntityRenderer<TerracottaDecoratedPotBlockEntity, TerracottaDecoratePotRenderState> {
    public static final ModelLayerLocation CUSTOM_POT_SIDES = new ModelLayerLocation(NekomasFixed.id("custom_pot_sides"), "main");
    private static final Map<String, Material> MATERIALS = new HashMap<>();

    private final MaterialSet materials;
    private final ModelPart neck, top, bottom;
    private final ModelPart frontSide, backSide, leftSide, rightSide;
    private final ModelPart frontPane, backPane, leftPane, rightPane;

    public TerracottaDecoratedPotBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this(context.entityModelSet(), context.materials());
    }

    public TerracottaDecoratedPotBlockEntityRenderer(SpecialModelRenderer.BakingContext context) {
        this(context.entityModelSet(), context.materials());
    }

    public TerracottaDecoratedPotBlockEntityRenderer(EntityModelSet entityModelSet, MaterialSet materials) {
        this.materials = materials;
        ModelPart baseRoot = entityModelSet.bakeLayer(ModelLayers.DECORATED_POT_BASE);
        this.neck = baseRoot.getChild("neck");
        this.top = baseRoot.getChild("top");
        this.bottom = baseRoot.getChild("bottom");
        ModelPart sidesRoot = entityModelSet.bakeLayer(CUSTOM_POT_SIDES);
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
    public TerracottaDecoratePotRenderState createRenderState() {
        return new TerracottaDecoratePotRenderState();
    }

    @Override
    public void extractRenderState(TerracottaDecoratedPotBlockEntity blockEntity, TerracottaDecoratePotRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.decorations = blockEntity.getDecorations();
        state.engravedDecorations = blockEntity.getEngravingDecorations();
        state.potFace = blockEntity.getPotFace();
        state.direction = blockEntity.getDirection();
        TerracottaDecoratedPotBlockEntity.WobbleStyle wobbleStyle = blockEntity.lastWobbleStyle;
        if (wobbleStyle != null && blockEntity.getLevel() != null) {
            state.wobbleStyle = DecoratedPotBlockEntity.WobbleStyle.values()[wobbleStyle.ordinal()];
            state.wobbleProgress = ((float) (blockEntity.getLevel().getGameTime() - blockEntity.wobbleStartedAtTick) + partialTicks) / wobbleStyle.duration;
        } else {
            state.wobbleProgress = 0.0F;
        }
    }

    @Override
    public void submit(TerracottaDecoratePotRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - state.direction.toYRot()));
        poseStack.translate(-0.5, 0.0, -0.5);
        if (state.wobbleProgress >= 0.0F && state.wobbleProgress <= 1.0F) {
            if (state.wobbleStyle == DecoratedPotBlockEntity.WobbleStyle.POSITIVE) {
                float time = state.wobbleProgress * (float) (Math.PI * 2);
                float tiltX = -1.5F * (Mth.cos(time) + 0.5F) * Mth.sin(time / 2.0F);
                poseStack.rotateAround(Axis.XP.rotation(tiltX * 0.015625F), 0.5F, 0.0F, 0.5F);
                float tiltZ = Mth.sin(time);
                poseStack.rotateAround(Axis.ZP.rotation(tiltZ * 0.015625F), 0.5F, 0.0F, 0.5F);
            } else {
                float turn = Mth.sin(-state.wobbleProgress * 3.0F * (float) Math.PI) * 0.125F;
                float decay = 1.0F - state.wobbleProgress;
                poseStack.rotateAround(Axis.YP.rotation(turn * decay), 0.5F, 0.0F, 0.5F);
            }
        }
        this.submit(state, poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }

    public void submit(TerracottaDecoratePotRenderState state, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, int outline) {
        String face = PotMaps.faceName(state.potFace.getSafeBlock());

        Material baseMaterial = potMaterial("terracotta_decorated_pot_" + face + "_base");
        TextureAtlasSprite baseSprite = this.materials.get(baseMaterial);
        RenderType baseType = baseMaterial.renderType(RenderTypes::entitySolid);
        collector.submitModelPart(this.neck, poseStack, baseType, light, overlay, baseSprite, false, false, -1, null, outline);
        collector.submitModelPart(this.top, poseStack, baseType, light, overlay, baseSprite, false, false, -1, null, outline);
        collector.submitModelPart(this.bottom, poseStack, baseType, light, overlay, baseSprite, false, false, -1, null, outline);

        Material paneMaterial = potMaterial("terracotta_decorated_pot_" + face + PotMaps.SpritePart.SIDE);
        TextureAtlasSprite paneSprite = this.materials.get(paneMaterial);
        RenderType paneType = paneMaterial.renderType(RenderTypes::entityCutout);
        collector.submitModelPart(this.leftPane, poseStack, paneType, light, overlay, paneSprite, false, false, -1, null, outline);
        collector.submitModelPart(this.rightPane, poseStack, paneType, light, overlay, paneSprite, false, false, -1, null, outline);
        collector.submitModelPart(this.backPane, poseStack, paneType, light, overlay, paneSprite, false, false, -1, null, outline);
        collector.submitModelPart(this.frontPane, poseStack, paneType, light, overlay, paneSprite, false, false, -1, null, outline);

        submitSide(this.frontSide, SpriteFacing.FRONT, state, poseStack, collector, light, overlay, outline);
        submitSide(this.backSide, SpriteFacing.BACK, state, poseStack, collector, light, overlay, outline);
        submitSide(this.leftSide, SpriteFacing.LEFT, state, poseStack, collector, light, overlay, outline);
        submitSide(this.rightSide, SpriteFacing.RIGHT, state, poseStack, collector, light, overlay, outline);
    }

    private void submitSide(ModelPart part, SpriteFacing facing, TerracottaDecoratePotRenderState state, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, int outline) {
        Material material = getSideMaterial(state, facing);
        if (material == null) return;
        TextureAtlasSprite sprite = this.materials.get(material);
        if (sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())) return;
        collector.submitModelPart(part, poseStack, RenderTypes.entityTranslucent(material.atlasLocation()), light, overlay, sprite, false, false, -1, null, outline);
    }

    private static @Nullable Material getSideMaterial(TerracottaDecoratePotRenderState state, SpriteFacing facing) {
        Optional<Item> sherd = TerracottaDecoratedPotBlock.sherdAt(state.decorations, facing);
        String sherdName = PotMaps.SHERD_TO_STRING_MAPPING.getOrDefault(sherd.orElse(Items.BRICK), "blank");
        Item engraved = state.engravedDecorations.getDecoration(facing);
        String engravedName = PotMaps.ITEM_TO_STRING_MAPPING.get(engraved);

        if (engravedName != null) {
            return trimMaterial(sherdName + "_" + engravedName);
        }
        if (state.potFace.getSafeBlock() == Blocks.BRICKS) {
            if (sherd.isPresent()) {
                Material vanilla = Sheets.getDecoratedPotMaterial(DecoratedPotPatterns.getPatternFromItem(sherd.get()));
                if (vanilla != null) return vanilla;
            }
            return Sheets.DECORATED_POT_SIDE;
        }
        return potMaterial("terracotta_decorated_pot_blank_" + sherdName + "_pottery_pattern");
    }

    private static Material trimMaterial(String name) {
        return MATERIALS.computeIfAbsent("trim:" + name, key -> new Material(Sheets.DECORATED_POT_SHEET, NekomasFixed.id("trims/entity/pot/" + name)));
    }

    private static Material potMaterial(String name) {
        return MATERIALS.computeIfAbsent(name, key -> new Material(Sheets.DECORATED_POT_SHEET, NekomasFixed.id("entity/terracotta_decorated_pot/" + key)));
    }

    public void getExtents(Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        this.neck.getExtentsForGui(poseStack, output);
        this.top.getExtentsForGui(poseStack, output);
        this.bottom.getExtentsForGui(poseStack, output);
    }
}

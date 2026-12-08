package net.greenjab.nekomasfixed.render.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registries.ModEntityLayerRegistry;
import net.greenjab.nekomasfixed.render.entity.model.DerelictModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class DerelictOuterLayer extends RenderLayer<ZombieRenderState, DerelictModel> {
    private static final Identifier OUTER_LAYER_LOCATION = NekomasFixed.id("textures/entity/zombie/derelict_outer_layer.png");
    private final DerelictModel model;
    private final DerelictModel babyModel;

    public DerelictOuterLayer(RenderLayerParent<ZombieRenderState, DerelictModel> renderer, EntityModelSet modelSet) {
        super(renderer);
        this.model = new DerelictModel(modelSet.bakeLayer(ModEntityLayerRegistry.DERELICT_OUTER_LAYER));
        this.babyModel = new DerelictModel(modelSet.bakeLayer(ModEntityLayerRegistry.DERELICT_BABY_OUTER_LAYER));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, ZombieRenderState state, float yRot, float xRot) {
        coloredCutoutModelCopyLayerRender(state.isBaby ? this.babyModel : this.model, OUTER_LAYER_LOCATION, poseStack, collector, lightCoords, state, -1, 1);
    }
}

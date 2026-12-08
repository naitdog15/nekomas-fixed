package net.greenjab.nekomasfixed.render.entity.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registries.ModEntityLayerRegistry;
import net.greenjab.nekomasfixed.render.entity.model.RimeModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class RimeOuterLayer extends RenderLayer<ZombieRenderState, RimeModel> {
    private static final Identifier OUTER_LAYER_LOCATION = NekomasFixed.id("textures/entity/zombie/rime_outer_layer.png");
    private final RimeModel model;
    private final RimeModel babyModel;

    public RimeOuterLayer(RenderLayerParent<ZombieRenderState, RimeModel> renderer, EntityModelSet modelSet) {
        super(renderer);
        this.model = new RimeModel(modelSet.bakeLayer(ModEntityLayerRegistry.RIME_OUTER_LAYER));
        this.babyModel = new RimeModel(modelSet.bakeLayer(ModEntityLayerRegistry.RIME_BABY_OUTER_LAYER));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, ZombieRenderState state, float yRot, float xRot) {
        coloredCutoutModelCopyLayerRender(state.isBaby ? this.babyModel : this.model, OUTER_LAYER_LOCATION, poseStack, collector, lightCoords, state, -1, 1);
    }
}

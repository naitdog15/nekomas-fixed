package net.greenjab.nekomasfixed.render.entity;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registries.ModEntityLayerRegistry;
import net.greenjab.nekomasfixed.registry.entity.RimeEntity;
import net.greenjab.nekomasfixed.render.entity.feature.RimeOuterLayer;
import net.greenjab.nekomasfixed.render.entity.model.RimeModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class RimeRenderer extends AbstractZombieRenderer<RimeEntity, ZombieRenderState, RimeModel> {
    private static final Identifier TEXTURE = NekomasFixed.id("textures/entity/zombie/rime.png");

    public RimeRenderer(EntityRendererProvider.Context context) {
        super(context,
                new RimeModel(context.bakeLayer(ModEntityLayerRegistry.RIME)),
                new RimeModel(context.bakeLayer(ModEntityLayerRegistry.RIME_BABY)),
                ArmorModelSet.bake(ModelLayers.DROWNED_ARMOR, context.getModelSet(), RimeModel::new),
                ArmorModelSet.bake(ModelLayers.DROWNED_BABY_ARMOR, context.getModelSet(), RimeModel::new));
        this.addLayer(new RimeOuterLayer(this, context.getModelSet()));
    }

    @Override
    public ZombieRenderState createRenderState() {
        return new ZombieRenderState();
    }

    @Override
    public Identifier getTextureLocation(ZombieRenderState state) {
        return TEXTURE;
    }
}

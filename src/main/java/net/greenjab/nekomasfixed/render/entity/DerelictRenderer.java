package net.greenjab.nekomasfixed.render.entity;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registries.ModEntityLayerRegistry;
import net.greenjab.nekomasfixed.registry.entity.DerelictEntity;
import net.greenjab.nekomasfixed.render.entity.feature.DerelictOuterLayer;
import net.greenjab.nekomasfixed.render.entity.model.DerelictModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class DerelictRenderer extends AbstractZombieRenderer<DerelictEntity, ZombieRenderState, DerelictModel> {
    private static final Identifier TEXTURE = NekomasFixed.id("textures/entity/zombie/derelict.png");

    public DerelictRenderer(EntityRendererProvider.Context context) {
        super(context,
                new DerelictModel(context.bakeLayer(ModEntityLayerRegistry.DERELICT)),
                new DerelictModel(context.bakeLayer(ModEntityLayerRegistry.DERELICT_BABY)),
                ArmorModelSet.bake(ModelLayers.DROWNED_ARMOR, context.getModelSet(), DerelictModel::new),
                ArmorModelSet.bake(ModelLayers.DROWNED_BABY_ARMOR, context.getModelSet(), DerelictModel::new));
        this.addLayer(new DerelictOuterLayer(this, context.getModelSet()));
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

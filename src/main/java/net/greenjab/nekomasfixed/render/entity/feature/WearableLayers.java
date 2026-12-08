package net.greenjab.nekomasfixed.render.entity.feature;

import net.minecraft.client.entity.ClientMannequin;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.AtlasIds;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraftforge.client.event.EntityRenderersEvent;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public class WearableLayers {

    @SuppressWarnings("unchecked")
    public static void addLayers(EntityRenderersEvent.AddLayers e) {
        EntityModelSet models = e.getEntityModels();
        TextureAtlas trimAtlas = e.getContext().getAtlas(AtlasIds.ARMOR_TRIMS);
        Set<EntityRenderer<?, ?>> done = Collections.newSetFromMap(new IdentityHashMap<>());

        for (PlayerModelType type : e.getModelTypes()) {
            EntityRenderer<? extends Player, ?> player = e.getPlayerRenderer(type);
            EntityRenderer<? extends ClientMannequin, ?> mannequin = e.getMannequinRenderer(type);
            tryAdd(player, models, trimAtlas, done);
            tryAdd(mannequin, models, trimAtlas, done);
        }
        for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
            EntityRenderer<LivingEntity, EntityRenderState> renderer =
                    e.<LivingEntity, EntityRenderState, EntityRenderer<LivingEntity, EntityRenderState>>getEntityRenderer((EntityType<? extends LivingEntity>) type);
            tryAdd(renderer, models, trimAtlas, done);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void tryAdd(EntityRenderer<?, ?> renderer, EntityModelSet models, TextureAtlas trimAtlas, Set<EntityRenderer<?, ?>> done) {
        if (!(renderer instanceof LivingEntityRenderer living)) return;
        if (!(living.getModel() instanceof HumanoidModel)) return;
        if (!done.add(renderer)) return;
        living.addLayer(new FlowerCrownLayer(living, models));
        living.addLayer(new GoatHornHelmetLayer(living, models, trimAtlas));
    }
}

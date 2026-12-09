package net.greenjab.nekomasfixed.render.entity;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.ModelEvent;

public class ClearItemFrameModels {
    public static final ResourceLocation FRAME = NekomasFixed.id("block/clear_item_frame");
    public static final ResourceLocation MAP_FRAME = NekomasFixed.id("block/clear_item_frame_map");

    public static void register(ModelEvent.RegisterAdditional event) {
        event.register(FRAME);
        event.register(MAP_FRAME);
    }

    public static BakedModel get(boolean map) {
        return Minecraft.getInstance().getModelManager().getModel(map ? MAP_FRAME : FRAME);
    }
}

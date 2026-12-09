package net.greenjab.nekomasfixed.render.block.item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.greenjab.nekomasfixed.registry.item.TerracottaDecoratedPotItem;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.PotSherds;
import net.greenjab.nekomasfixed.render.block.entity.TerracottaDecoratedPotBlockEntityRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class TerracottaDecoratedPotBEWLR extends BlockEntityWithoutLevelRenderer {
    private static TerracottaDecoratedPotBEWLR INSTANCE;

    private TerracottaDecoratedPotBlockEntityRenderer renderer;

    private TerracottaDecoratedPotBEWLR() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public static TerracottaDecoratedPotBEWLR instance() {
        if (INSTANCE == null) {
            INSTANCE = new TerracottaDecoratedPotBEWLR();
        }
        return INSTANCE;
    }

    /** Baked layers go stale on resource reload; the renderer is rebuilt on next use. */
    public static void invalidate() {
        if (INSTANCE != null) {
            INSTANCE.renderer = null;
        }
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        if (this.renderer == null) {
            this.renderer = new TerracottaDecoratedPotBlockEntityRenderer(Minecraft.getInstance().getEntityModels());
        }
        CompoundTag tag = TerracottaDecoratedPotItem.data(stack);
        this.renderer.renderPot(PotSherds.load(tag), PotEngravingDecoration.load(tag), PotFaceDecoration.load(tag), poseStack, buffer, light, overlay);
    }
}

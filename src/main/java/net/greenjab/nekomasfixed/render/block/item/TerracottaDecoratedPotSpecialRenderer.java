package net.greenjab.nekomasfixed.render.block.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.block.entity.TerracottaDecoratedPotBlockEntityRenderer;
import net.greenjab.nekomasfixed.render.block.entity.state.TerracottaDecoratePotRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

public class TerracottaDecoratedPotSpecialRenderer implements SpecialModelRenderer<CombinedPotData> {

    private final TerracottaDecoratedPotBlockEntityRenderer decoratedPotRenderer;

    public TerracottaDecoratedPotSpecialRenderer(TerracottaDecoratedPotBlockEntityRenderer decoratedPotRenderer) {
        this.decoratedPotRenderer = decoratedPotRenderer;
    }

    @Override
    public void submit(@Nullable CombinedPotData data, ItemDisplayContext displayContext, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, boolean hasFoil, int outline) {
        TerracottaDecoratePotRenderState state = new TerracottaDecoratePotRenderState();
        if (data != null) {
            state.engravedDecorations = data.engraving().orElse(PotEngravingDecoration.EMPTY);
            state.potFace = data.face().orElse(PotFaceDecoration.FALLBACK_BRICKS);
            state.decorations = data.vanillaDecorations().orElse(PotDecorations.EMPTY);
        } else {
            state.potFace = PotFaceDecoration.FALLBACK_BRICKS;
        }

        this.decoratedPotRenderer.submit(state, poseStack, collector, light, overlay, outline);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        this.decoratedPotRenderer.getExtents(output);
    }

    @Override
    public @Nullable CombinedPotData extractArgument(ItemStack stack) {
        PotDecorations vanilla = stack.get(DataComponents.POT_DECORATIONS);
        PotFaceDecoration face = stack.get(ComponentRegistry.POT_FACE_BLOCK);
        PotEngravingDecoration engraving = stack.get(ComponentRegistry.POT_ENGRAVED_DECORATIONS);

        if (vanilla == null && face == null && engraving == null) {
            return null;
        }

        return new CombinedPotData(Optional.ofNullable(vanilla), Optional.ofNullable(engraving), Optional.ofNullable(face));
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> CODEC = MapCodec.unit(new Unbaked());

        @Override
        public MapCodec<Unbaked> type() {
            return CODEC;
        }

        @Override
        public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
            return new TerracottaDecoratedPotSpecialRenderer(new TerracottaDecoratedPotBlockEntityRenderer(context));
        }
    }
}

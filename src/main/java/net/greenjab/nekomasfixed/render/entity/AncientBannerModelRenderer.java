package net.greenjab.nekomasfixed.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.util.BannerTint;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Consumer;

public class AncientBannerModelRenderer implements SpecialModelRenderer<BannerPatternLayers> {
	private final BannerRenderer bannerRenderer;
	private final int tint;

	public AncientBannerModelRenderer(BannerRenderer bannerRenderer, int tint) {
		this.bannerRenderer = bannerRenderer;
		this.tint = tint;
	}

	@Nullable
	public BannerPatternLayers extractArgument(ItemStack itemStack) {
		return itemStack.get(DataComponents.BANNER_PATTERNS);
	}

	public void submit(
			@Nullable BannerPatternLayers patterns, ItemDisplayContext itemDisplayContext, PoseStack matrixStack, SubmitNodeCollector collector,
			int light, int overlay, boolean glint, int outline) {
		BannerTint.override = tint;
		try {
			bannerRenderer.submitSpecial(matrixStack, collector, light, overlay, DyeColor.WHITE, Objects.requireNonNullElse(patterns, BannerPatternLayers.EMPTY), outline);
		} finally {
			BannerTint.override = 0;
		}
	}

	@Override
	public void getExtents(Consumer<Vector3fc> consumer) {
		bannerRenderer.getExtents(consumer);
	}

	public record Unbaked(String color) implements SpecialModelRenderer.Unbaked {
		public static final MapCodec<Unbaked> CODEC = RecordCodecBuilder.mapCodec(instance ->
				instance.group(Codec.STRING.fieldOf("color").forGetter(Unbaked::color)).apply(instance, Unbaked::new));

		@Override
		public MapCodec<Unbaked> type() {
			return CODEC;
		}

		@Override
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
			return new AncientBannerModelRenderer(new BannerRenderer(context), BannerTint.byName(color));
		}
	}
}

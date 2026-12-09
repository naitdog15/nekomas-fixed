package net.greenjab.nekomasfixed.render.other;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.jetbrains.annotations.Nullable;

import java.util.List;

// banner/shield effects; the context is set around a banner block entity or shield item render
public final class BannerEffectsRender {
    public static final int GLOW_STRENGTH = 15728880;
    private static final float COLOR_VALUE_MULTIPLIER = 1.2F;

    public static BannerEffects effects = BannerEffects.EMPTY;
    public static boolean wall;

    private BannerEffectsRender() {
    }

    public static void set(BannerEffects value, boolean isWall) {
        effects = value;
        wall = isWall;
    }

    public static void reset() {
        effects = BannerEffects.EMPTY;
        wall = false;
    }

    // returns false when vanilla (or the caller) should render as usual
    public static boolean renderPatterns(PoseStack pose, MultiBufferSource buffers, int light, int overlay, ModelPart flag, Material base,
                                         boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, boolean glint,
                                         @Nullable float[] baseRgb) {
        BannerEffects current = effects;
        if (current.isEmpty()) return false;
        boolean hidden = current.hideBackground();
        pose.pushPose();
        if (banner && hidden && wall) pose.translate(0.0F, 0.0F, 0.2F);
        if (!hidden) {
            flag.render(pose, base.sprite().wrap(net.minecraft.client.renderer.entity.ItemRenderer.getFoilBufferDirect(buffers, base.renderType(RenderType::entitySolid), true, glint)), light, overlay);
        } else if (!banner) {
            flag.render(pose, ModelBakery.NO_PATTERN_SHIELD.sprite().wrap(net.minecraft.client.renderer.entity.ItemRenderer.getFoilBufferDirect(buffers, ModelBakery.NO_PATTERN_SHIELD.renderType(RenderType::entitySolid), true, glint)), light, overlay);
        }
        for (int i = hidden ? 1 : 0; i < 17 && i < patterns.size(); ++i) {
            Pair<Holder<BannerPattern>, DyeColor> pair = patterns.get(i);
            float[] rgb = i == 0 && baseRgb != null ? baseRgb : pair.getSecond().getTextureDiffuseColors();
            boolean glow = current.glowing() && i > 0;
            int patternLight = glow ? GLOW_STRENGTH : light;
            float r = glow ? Math.min(1.0F, rgb[0] * COLOR_VALUE_MULTIPLIER) : rgb[0];
            float g = glow ? Math.min(1.0F, rgb[1] * COLOR_VALUE_MULTIPLIER) : rgb[1];
            float b = glow ? Math.min(1.0F, rgb[2] * COLOR_VALUE_MULTIPLIER) : rgb[2];
            pair.getFirst().unwrapKey()
                    .map(key -> banner ? Sheets.getBannerMaterial(key) : Sheets.getShieldMaterial(key))
                    .ifPresent(m -> flag.render(pose, m.buffer(buffers, RenderType::entityNoOutline), patternLight, overlay, r, g, b, 1.0F));
        }
        pose.popPose();
        return true;
    }
}

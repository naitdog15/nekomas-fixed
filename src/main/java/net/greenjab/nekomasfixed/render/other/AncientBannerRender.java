package net.greenjab.nekomasfixed.render.other;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPattern;

import java.util.List;

public final class AncientBannerRender {
    private AncientBannerRender() {}

    public static void renderPatterns(PoseStack pose, MultiBufferSource buffers, int light, int overlay, ModelPart flag,
                                      Material base, boolean banner, List<Pair<Holder<BannerPattern>, DyeColor>> patterns, ModColors tint) {
        int c = tint.getColor();
        float[] baseRgb = {(c >> 16 & 255) / 255.0F, (c >> 8 & 255) / 255.0F, (c & 255) / 255.0F};
        if (BannerEffectsRender.renderPatterns(pose, buffers, light, overlay, flag, base, banner, patterns, false, baseRgb)) return;
        flag.render(pose, base.buffer(buffers, RenderType::entitySolid), light, overlay);
        for (int i = 0; i < 17 && i < patterns.size(); ++i) {
            Pair<Holder<BannerPattern>, DyeColor> pair = patterns.get(i);
            float[] rgb = i == 0 ? baseRgb : pair.getSecond().getTextureDiffuseColors();
            pair.getFirst().unwrapKey()
                    .map(key -> banner ? Sheets.getBannerMaterial(key) : Sheets.getShieldMaterial(key))
                    .ifPresent(m -> flag.render(pose, m.buffer(buffers, RenderType::entityNoOutline), light, overlay, rgb[0], rgb[1], rgb[2], 1.0F));
        }
    }
}

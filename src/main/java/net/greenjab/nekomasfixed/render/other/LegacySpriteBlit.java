package net.greenjab.nekomasfixed.render.other;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public final class LegacySpriteBlit {
    private LegacySpriteBlit() {
    }

    public static void blitSprite(GuiGraphics gfx, ResourceLocation sprite, int x, int y, int width, int height) {
        gfx.blit(spritePath(sprite), x, y, 0, 0, width, height, width, height);
    }

    public static void blitSprite(GuiGraphics gfx, ResourceLocation sprite, int spriteWidth, int spriteHeight, int u, int v, int x, int y, int width, int height) {
        gfx.blit(spritePath(sprite), x, y, u, v, width, height, spriteWidth, spriteHeight);
    }

    public static void blitSpriteScaled(GuiGraphics gfx, ResourceLocation sprite, int x, int y, int width, int height,
                                        int u, int v, int sourceWidth, int sourceHeight, int textureWidth, int textureHeight) {
        gfx.blit(spritePath(sprite), x, y, width, height, u, v, sourceWidth, sourceHeight, textureWidth, textureHeight);
    }

    private static ResourceLocation spritePath(ResourceLocation sprite) {
        return new ResourceLocation(sprite.getNamespace(), "textures/gui/sprites/" + sprite.getPath() + ".png");
    }
}

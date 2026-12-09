package net.greenjab.nekomasfixed.render.tab.entries;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class ImageEntry extends ConfigList.Row {
    private final ResourceLocation texture;
    private final int imgW, imgH, texW, texH;

    public ImageEntry(ResourceLocation texture, int imgW, int imgH, int texW, int texH) {
        this.texture = texture;
        this.imgW = imgW;
        this.imgH = imgH;
        this.texW = texW;
        this.texH = texH;
    }

    public int height() {
        return imgH + 8;
    }

    @Override
    protected void renderContent(GuiGraphics graphics, int x, int y, int width, int height,
                                 int mouseX, int mouseY, boolean hovered, float partialTick) {
        graphics.blit(texture, x + (width - imgW) / 2, y + 4, 0.0F, 0.0F, imgW, imgH, texW, texH);
    }
}

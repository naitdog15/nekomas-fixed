package net.greenjab.nekomasfixed.render.tab.entries;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class ImageEntry extends ConfigList.Row {
    private final Identifier texture;
    private final int imgW, imgH, texW, texH;

    public ImageEntry(Identifier texture, int imgW, int imgH, int texW, int texH) {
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
    public void renderContent(GuiGraphics graphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
        int drawX = this.getContentX() + (this.getContentWidth() - imgW) / 2;
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, drawX, this.getContentY() + 4, 0.0F, 0.0F, imgW, imgH, texW, texH);
    }
}

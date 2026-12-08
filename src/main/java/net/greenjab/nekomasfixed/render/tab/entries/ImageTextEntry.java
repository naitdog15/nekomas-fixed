package net.greenjab.nekomasfixed.render.tab.entries;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

public class ImageTextEntry extends ConfigList.Row {
    private static final int PADDING = 4;
    private static final int GAP = 8;

    private final Identifier texture;
    private final int imgW, imgH, texW, texH;
    private final Component text;

    private List<FormattedCharSequence> lines = List.of();
    private int lastTextWidth = -1;

    public ImageTextEntry(Identifier texture, int imgW, int imgH, int texW, int texH, Component text) {
        this.texture = texture;
        this.imgW = imgW;
        this.imgH = imgH;
        this.texW = texW;
        this.texH = texH;
        this.text = text;
    }

    public ImageTextEntry(Identifier texture, int width, int height, Component text) {
        this(texture, width, height, width, height, text);
    }

    public int height(int rowWidth) {
        Font font = Minecraft.getInstance().font;
        int textLines = font.split(text, Math.max(20, rowWidth - imgW - GAP)).size();
        return Math.max(imgH, textLines * font.lineHeight) + PADDING * 2;
    }

    @Override
    public void renderContent(GuiGraphics graphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
        Font font = Minecraft.getInstance().font;
        int x = this.getContentX();
        int y = this.getContentY();

        int textWidth = Math.max(20, this.getContentWidth() - imgW - GAP);
        if (textWidth != lastTextWidth) {
            lines = font.split(text, textWidth);
            lastTextWidth = textWidth;
        }

        int contentH = this.getContentHeight();
        int imgY = y + Math.max(0, (contentH - imgH) / 2);
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, imgY, 0.0F, 0.0F, imgW, imgH, texW, texH);

        int textH = lines.size() * font.lineHeight;
        int textY = y + Math.max(0, (contentH - textH) / 2);
        for (FormattedCharSequence line : lines) {
            graphics.drawString(font, line, x + imgW + GAP, textY, 0xFFFFFFFF);
            textY += font.lineHeight;
        }
    }
}

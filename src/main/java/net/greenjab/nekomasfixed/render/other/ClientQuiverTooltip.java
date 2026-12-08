package net.greenjab.nekomasfixed.render.other;

import net.greenjab.nekomasfixed.registry.item.quiver.QuiverContents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.math.Fraction;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class ClientQuiverTooltip implements ClientTooltipComponent {
    private static final Identifier PROGRESSBAR_BORDER_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_border");
    private static final Identifier PROGRESSBAR_FILL_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_fill");
    private static final Identifier PROGRESSBAR_FULL_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_full");
    private static final Identifier SLOT_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("container/bundle/slot_background");
    private static final Component QUIVER_FULL_TEXT = Component.translatable("item.minecraft.bundle.full");
    private static final Component QUIVER_EMPTY_TEXT = Component.translatable("item.minecraft.bundle.empty");
    private static final Component QUIVER_EMPTY_DESCRIPTION = Component.translatable("item.minecraft.bundle.empty.description");
    private final QuiverContents contents;
    private final Fraction weight;

    public ClientQuiverTooltip(QuiverContents contents) {
        this.contents = contents;
        this.weight = Fraction.getFraction(contents.count(), QuiverContents.MAX_ARROWS);
    }

    @Override
    public int getHeight(Font font) {
        return this.contents.isEmpty() ? getEmptyHeight(font) : this.itemGridHeight() + 13 + 8;
    }

    @Override
    public int getWidth(Font font) {
        return 96;
    }

    @Override
    public boolean showTooltipWithItemInHand() {
        return true;
    }

    private static int getEmptyHeight(Font font) {
        return font.split(QUIVER_EMPTY_DESCRIPTION, 96).size() * 9 + 13 + 8;
    }

    private int itemGridHeight() {
        return this.gridSizeY() * 24;
    }

    private int gridSizeY() {
        return Mth.positiveCeilDiv(Math.min(12, this.contents.size()), 4);
    }

    @Override
    public void renderImage(Font font, int x, int y, int width, int height, GuiGraphics graphics) {
        int left = x + (width - 96) / 2;
        if (this.contents.isEmpty()) {
            graphics.drawWordWrap(font, QUIVER_EMPTY_DESCRIPTION, left, y, 96, -5592406);
            drawProgressbar(left, y + font.split(QUIVER_EMPTY_DESCRIPTION, 96).size() * 9 + 4, font, graphics);
            return;
        }

        boolean overflowing = this.contents.size() > 12;
        List<ItemStack> shown = this.contents.items().subList(0, Math.min(this.contents.size(), this.contents.getNumberOfItemsToShow()));
        int startX = left + 96;
        int startY = y + this.gridSizeY() * 24;
        int slotNumber = 1;

        for (int row = 1; row <= this.gridSizeY(); row++) {
            for (int column = 1; column <= 4; column++) {
                int drawX = startX - column * 24;
                int drawY = startY - row * 24;
                if (overflowing && column * row == 1) {
                    int hidden = this.contents.items().stream().skip(shown.size()).mapToInt(ItemStack::getCount).sum();
                    graphics.drawCenteredString(font, "+" + hidden, drawX + 12, drawY + 10, -1);
                } else if (shown.size() >= slotNumber) {
                    ItemStack item = shown.get(shown.size() - slotNumber);
                    graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_BACKGROUND_SPRITE, drawX, drawY, 24, 24);
                    graphics.renderItem(item, drawX + 4, drawY + 4, slotNumber);
                    graphics.renderItemDecorations(font, item, drawX + 4, drawY + 4);
                    slotNumber++;
                }
            }
        }

        drawProgressbar(left, y + this.itemGridHeight() + 4, font, graphics);
    }

    private void drawProgressbar(int x, int y, Font font, GuiGraphics graphics) {
        Identifier fillSprite = this.weight.compareTo(Fraction.ONE) >= 0 ? PROGRESSBAR_FULL_SPRITE : PROGRESSBAR_FILL_SPRITE;
        int fill = Mth.clamp(Mth.mulAndTruncate(this.weight, 94), 0, 94);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, fillSprite, x + 1, y, fill, 13);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, PROGRESSBAR_BORDER_SPRITE, x, y, 96, 13);
        Component text = this.getFillText();
        if (text != null) {
            graphics.drawCenteredString(font, text, x + 48, y + 3, -1);
        }
    }

    private @Nullable Component getFillText() {
        if (this.contents.isEmpty()) return QUIVER_EMPTY_TEXT;
        return this.weight.compareTo(Fraction.ONE) >= 0 ? QUIVER_FULL_TEXT : null;
    }
}

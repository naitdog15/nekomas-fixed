package net.greenjab.nekomasfixed.render.tab;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ConfigList extends ContainerObjectSelectionList<ConfigList.Row> {
    public ConfigList(Minecraft minecraft, int width, int height, int top, int bottom, int itemHeight) {
        super(minecraft, width, height, top, bottom, itemHeight);
        this.setRenderBackground(true);
    }

    @Override
    public int getRowWidth() {
        return 310;
    }

    @Override
    protected int getScrollbarPosition() {
        return this.width / 2 + 165;
    }

    public void addHeader(Component text) {
        this.addEntry(new HeaderRow(text));
    }

    public void addWidget(AbstractWidget widget) {
        this.addEntry(new WidgetRow(widget));
    }

    public void addRow(Row row) {
        this.addEntry(row);
    }

    public abstract static class Row extends ContainerObjectSelectionList.Entry<Row> {
        @Override
        public List<? extends GuiEventListener> children() {
            return List.of();
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return List.of();
        }

        @Override
        public final void render(GuiGraphics graphics, int index, int top, int left, int width, int height,
                                 int mouseX, int mouseY, boolean hovered, float partialTick) {
            renderContent(graphics, left, top, width, height, mouseX, mouseY, hovered, partialTick);
        }

        protected abstract void renderContent(GuiGraphics graphics, int x, int y, int width, int height,
                                              int mouseX, int mouseY, boolean hovered, float partialTick);
    }

    private static class HeaderRow extends Row {
        private final Component text;

        private HeaderRow(Component text) {
            this.text = text;
        }

        @Override
        protected void renderContent(GuiGraphics graphics, int x, int y, int width, int height,
                                     int mouseX, int mouseY, boolean hovered, float partialTick) {
            Minecraft mc = Minecraft.getInstance();
            graphics.drawCenteredString(mc.font, text, x + width / 2, y + (height - mc.font.lineHeight) / 2 + 4, 0xFFFFFFFF);
        }
    }

    private static class WidgetRow extends Row {
        private final AbstractWidget widget;

        private WidgetRow(AbstractWidget widget) {
            this.widget = widget;
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return List.of(widget);
        }

        @Override
        public List<? extends NarratableEntry> narratables() {
            return List.of(widget);
        }

        @Override
        protected void renderContent(GuiGraphics graphics, int x, int y, int width, int height,
                                     int mouseX, int mouseY, boolean hovered, float partialTick) {
            widget.setX(x);
            widget.setY(y);
            widget.setWidth(width);
            widget.render(graphics, mouseX, mouseY, partialTick);
        }
    }
}

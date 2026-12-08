package net.greenjab.nekomasfixed.render.tab;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ConfigList extends ContainerObjectSelectionList<ConfigList.Row> {
    public ConfigList(Minecraft minecraft, int width, HeaderAndFooterLayout layout) {
        super(minecraft, width, layout.getContentHeight(), layout.getHeaderHeight(), 25);
    }

    @Override
    public int getRowWidth() {
        return 310;
    }

    public void addHeader(Component text) {
        this.addEntry(new HeaderRow(text), 20);
    }

    public void addWidget(AbstractWidget widget) {
        this.addEntry(new WidgetRow(widget));
    }

    public void addRow(Row row, int height) {
        this.addEntry(row, height);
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
    }

    private static class HeaderRow extends Row {
        private final Component text;

        private HeaderRow(Component text) {
            this.text = text;
        }

        @Override
        public void renderContent(GuiGraphics graphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
            Minecraft mc = Minecraft.getInstance();
            graphics.drawCenteredString(mc.font, text, this.getContentXMiddle(), this.getContentYMiddle() - mc.font.lineHeight / 2, 0xFFFFFFFF);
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
        public void renderContent(GuiGraphics graphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
            widget.setX(this.getContentX());
            widget.setY(this.getContentY());
            widget.setWidth(this.getContentWidth());
            widget.render(graphics, mouseX, mouseY, partialTick);
        }
    }
}

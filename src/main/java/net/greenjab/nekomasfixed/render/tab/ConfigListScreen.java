package net.greenjab.nekomasfixed.render.tab;

import net.greenjab.nekomasfixed.screen.config.ConfigOption;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public abstract class ConfigListScreen extends Screen {
    protected static final int ITEM_HEIGHT = 25;

    private final Screen parent;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);
    private final List<ConfigOption<?>> shown = new ArrayList<>();
    private ConfigList list;

    protected ConfigListScreen(Component title, Screen parent) {
        super(title);
        this.parent = parent;
    }

    protected abstract void addRows(ConfigList list);

    protected int itemHeight() {
        return ITEM_HEIGHT;
    }

    protected boolean canEdit(ConfigOption<?> option) {
        shown.add(option);
        if (!option.isAvailable()) return false;
        if (option.isClientSide()) return true;
        if (this.minecraft.level == null) return true;
        return this.minecraft.hasSingleplayerServer() && !option.isLockedInWorld();
    }

    @Override
    protected void init() {
        this.layout.addToHeader(new StringWidget(this.title, this.font));
        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, b -> this.onClose()).width(200).build());
        this.layout.arrangeElements();
        shown.clear();
        int top = this.layout.getHeaderHeight();
        int bottom = this.height - this.layout.getFooterHeight();
        this.list = new ConfigList(this.minecraft, this.width, this.height, top, bottom, itemHeight());
        this.addRows(this.list);
        this.addRenderableWidget(this.list);
        this.layout.visitWidgets(this::addRenderableWidget);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        for (ConfigOption<?> option : shown) option.save();
        this.minecraft.setScreen(this.parent);
    }
}

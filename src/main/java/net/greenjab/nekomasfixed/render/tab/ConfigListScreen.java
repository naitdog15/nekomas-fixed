package net.greenjab.nekomasfixed.render.tab;

import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.util.options.Option;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public abstract class ConfigListScreen extends Screen {
    private final Screen parent;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);
    private ConfigList list;

    protected ConfigListScreen(Component title, Screen parent) {
        super(title);
        this.parent = parent;
    }

    protected abstract void addRows(ConfigList list);

    protected boolean canEdit(Option<?> option) {
        if (this.minecraft.level != null && !this.minecraft.hasSingleplayerServer()) return false;
        return !(option.lockedInWorld && ModConfigValues.isWorldLoaded());
    }

    @Override
    protected void init() {
        this.layout.addTitleHeader(this.title, this.font);
        this.list = this.layout.addToContents(new ConfigList(this.minecraft, this.width, this.layout));
        this.addRows(this.list);
        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, b -> this.onClose()).width(200).build());
        this.layout.visitWidgets(this::addRenderableWidget);
        this.repositionElements();
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
        if (this.list != null) this.list.updateSize(this.width, this.layout);
    }

    @Override
    public void onClose() {
        ModConfigValues.saveCurrentWorld();
        this.minecraft.setScreen(this.parent);
    }
}

package net.greenjab.nekomasfixed.render.tab;

import net.greenjab.nekomasfixed.render.tab.screens.*;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Function;

public class ModWorldGenOptionTab extends GridLayoutTab {
    private final Screen parent;
    private final GridLayout.RowHelper helper;

    public ModWorldGenOptionTab(Screen parent) {
        super(TabLiterals.WORLD_MENU_TITLE);
        this.parent = parent;
        this.helper = this.layout.rowSpacing(8).createRowHelper(1);
        this.addEntry(TabLiterals.GO_TO_WORLDGEN, WorldGenConfigScreen::create);
        this.addEntry(TabLiterals.GO_TO_NETHER, NetherConfigScreen::create);
        this.addEntry(TabLiterals.GO_TO_ENTITY, EntityConfigScreen::create);
        this.addEntry(TabLiterals.GO_TO_ITEM, ItemConfigScreen::create);
        this.addEntry(TabLiterals.GO_TO_BLOCKS, BlockConfigScreen::create);
        this.addEntry(TabLiterals.GO_TO_OTHER, OtherConfigScreen::create);
    }

    private void addEntry(Component text, Function<Screen, Screen> factory) {
        this.helper.addChild(Button.builder(text, b -> Minecraft.getInstance().setScreen(factory.apply(this.parent))).width(210).build());
    }
}

package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class ItemConfigScreen extends ConfigListScreen {
    private ItemConfigScreen(Screen parent) {
        super(TabLiterals.ITEM_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new ItemConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.RECIPE);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.dyedBrush, TabLiterals.ENABLE_DYED_BRUSHES,
                TabLiterals.ENABLE_DYED_BRUSHES_DESC, canEdit(ModConfigValues.dyedBrush)));
    }
}

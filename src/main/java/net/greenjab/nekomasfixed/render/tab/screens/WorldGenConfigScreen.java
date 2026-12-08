package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class WorldGenConfigScreen extends ConfigListScreen {
    private WorldGenConfigScreen(Screen parent) {
        super(TabLiterals.WORLD_MENU_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new WorldGenConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.CANNOT_BE_CHANGED);
        list.addHeader(TabLiterals.TERRAIN);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.generateGeysers, TabLiterals.GENERATE_GEYSERS,
                TabLiterals.GENERATE_GEYSERS_DESC, canEdit(ModConfigValues.generateGeysers)));
        list.addWidget(OptionWidgets.toggle(ModConfigValues.generateMound, TabLiterals.GENERATE_TERMITE_MOUND,
                TabLiterals.GENERATE_TERMITE_MOUND_DESC, canEdit(ModConfigValues.generateMound)));
    }
}

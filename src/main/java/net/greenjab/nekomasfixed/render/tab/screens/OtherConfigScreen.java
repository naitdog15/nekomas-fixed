package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class OtherConfigScreen extends ConfigListScreen {
    private OtherConfigScreen(Screen parent) {
        super(TabLiterals.OTHER_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new OtherConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.MISC_BLUE);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.enableCopperBuff, TabLiterals.COPPER_ARMOR_CHANGES,
                TabLiterals.COPPER_ARMOR_CHANGES_DESC, canEdit(ModConfigValues.enableCopperBuff)));
    }
}

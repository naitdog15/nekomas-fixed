package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class NetherConfigScreen extends ConfigListScreen {
    private NetherConfigScreen(Screen parent) {
        super(TabLiterals.NETHER_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new NetherConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.NETHER);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.netherFoodRotting, TabLiterals.DO_FOOD_ROTTING,
                TabLiterals.DO_FOOD_ROTTING_DESC, canEdit(ModConfigValues.netherFoodRotting)));
        list.addWidget(OptionWidgets.toggle(ModConfigValues.magmaBlockNeedsSilkTouch, TabLiterals.MAGMA_BLOCK_CHANGES,
                TabLiterals.MAGMA_BLOCK_CHANGES_DESC, canEdit(ModConfigValues.magmaBlockNeedsSilkTouch)));
    }
}

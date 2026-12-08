package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class BlockConfigScreen extends ConfigListScreen {
    private BlockConfigScreen(Screen parent) {
        super(TabLiterals.BLOCKS_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new BlockConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.VILLAGERS);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.enableMessyBeds, TabLiterals.ENABLE_MESSY_BEDS,
                TabLiterals.ENABLE_MESSY_BEDS_DESC, canEdit(ModConfigValues.enableMessyBeds)));

        list.addHeader(TabLiterals.INTERACTION);
        list.addWidget(OptionWidgets.toggle(ModConfigValues.endermanHeadActivates, TabLiterals.ENDERMAN_HEAD_ACTIVATES,
                TabLiterals.ENDERMAN_HEAD_ACTIVATES_DESC, canEdit(ModConfigValues.endermanHeadActivates)));

        list.addHeader(TabLiterals.CAKE);
        OptionWidgets.IntSlider slider = OptionWidgets.slider(ModConfigValues.cakeSize, TabLiterals.CAKE_SLIDER,
                TabLiterals.CAKE_SLIDER_DESC, 2, 3, canEdit(ModConfigValues.cakeSize));
        boolean sliderEditable = slider.active;
        slider.active = sliderEditable && ModConfigValues.enableStackedCakes.get();
        list.addWidget(OptionWidgets.toggle(ModConfigValues.enableStackedCakes, TabLiterals.ENABLE_STACKED_CAKES,
                TabLiterals.ENABLE_STACKED_CAKES_DESC, canEdit(ModConfigValues.enableStackedCakes),
                value -> slider.active = sliderEditable && value));
        list.addWidget(slider);
    }
}

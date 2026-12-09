package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.compat.CompatMods;
import net.greenjab.nekomasfixed.config.NekomasFixedClientConfig;
import net.greenjab.nekomasfixed.config.NekomasFixedConfig;
import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ConfigOption;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;

public class BlockConfigScreen extends ConfigListScreen {
    private BlockConfigScreen(Screen parent) {
        super(TabLiterals.BLOCKS_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new BlockConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.VILLAGERS);
        toggle(list, common(NekomasFixedConfig.MESSY_BEDS));

        list.addHeader(TabLiterals.INTERACTION);
        toggle(list, common(NekomasFixedConfig.ENDERMAN_HEAD_ACTIVATES));
        toggle(list, common(NekomasFixedConfig.REDSTONE_STRIKER));
        toggle(list, common(NekomasFixedConfig.FEATHER_FALLING_SAVES_CROPS));

        list.addHeader(TabLiterals.CAKE);
        ConfigOption<Integer> cakeSize = ConfigOption.of(NekomasFixedConfig.SPEC, NekomasFixedConfig.CAKE_SIZE);
        OptionWidgets.IntSlider slider = OptionWidgets.slider(cakeSize, 1, 3, canEdit(cakeSize));
        boolean sliderEditable = slider.active;
        slider.active = sliderEditable && NekomasFixedConfig.STACKED_CAKES.get();
        ConfigOption<Boolean> stacked = common(NekomasFixedConfig.STACKED_CAKES);
        list.addWidget(OptionWidgets.toggle(stacked, canEdit(stacked), value -> slider.active = sliderEditable && value));
        list.addWidget(slider);
    }
}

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

public class NetherConfigScreen extends ConfigListScreen {
    private NetherConfigScreen(Screen parent) {
        super(TabLiterals.NETHER_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new NetherConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.NETHER);
        toggle(list, common(NekomasFixedConfig.NETHER_FOOD_ROTTING));
        toggle(list, common(NekomasFixedConfig.MAGMA_BREAKS_TO_LAVA));
    }
}

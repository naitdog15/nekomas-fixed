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

public class OtherConfigScreen extends ConfigListScreen {
    private OtherConfigScreen(Screen parent) {
        super(TabLiterals.OTHER_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new OtherConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private static ConfigOption<Boolean> client(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedClientConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.MISC_BLUE);
        toggle(list, common(NekomasFixedConfig.COPPER_BUFF));

        list.addHeader(TabLiterals.DISPLAY);
        toggle(list, client(NekomasFixedClientConfig.FLOATING_DAMAGE_NUMBERS));
        toggle(list, client(NekomasFixedClientConfig.CONTAINER_GRID_TOOLTIPS));
        toggle(list, client(NekomasFixedClientConfig.COMBO_DAMAGE_TOOLTIP));
        toggle(list, client(NekomasFixedClientConfig.CUSTOM_MINECART_MODEL));
        toggle(list, client(NekomasFixedClientConfig.HARNESS_RENDERING).availableWhen(CompatMods::vanillaBackportLoaded));
    }
}

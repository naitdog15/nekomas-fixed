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

public class WorldGenConfigScreen extends ConfigListScreen {
    private WorldGenConfigScreen(Screen parent) {
        super(TabLiterals.WORLD_MENU_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new WorldGenConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.CANNOT_BE_CHANGED);
        list.addHeader(TabLiterals.TERRAIN);
        toggle(list, common(NekomasFixedConfig.CLAM_GENERATION).lockedInWorld());
        toggle(list, common(NekomasFixedConfig.GEYSER_GENERATION).lockedInWorld());
        toggle(list, common(NekomasFixedConfig.TERMITE_MOUND_GENERATION).lockedInWorld());
        list.addHeader(TabLiterals.NEW_TRIALS);
        toggle(list, common(NekomasFixedConfig.TRIAL_SPAWNERS_IN_FORTRESS_ROOMS).lockedInWorld()
                .availableWhen(CompatMods::newTrialsLoaded));
    }
}

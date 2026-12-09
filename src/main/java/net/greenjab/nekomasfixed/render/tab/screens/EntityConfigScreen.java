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

public class EntityConfigScreen extends ConfigListScreen {
    private EntityConfigScreen(Screen parent) {
        super(TabLiterals.ENTITY_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new EntityConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.SPAWN);
        toggle(list, common(NekomasFixedConfig.NATURAL_MOB_SPAWNS));
        toggle(list, common(NekomasFixedConfig.SPAWN_SUSPICIOUS_SPIDER));
        toggle(list, common(NekomasFixedConfig.SPAWN_MOOBLOOM));
        toggle(list, common(NekomasFixedConfig.SPAWN_TERMITE));
        toggle(list, common(NekomasFixedConfig.SPAWN_DERELICT));
        toggle(list, common(NekomasFixedConfig.SPAWN_RIME));
        toggle(list, common(NekomasFixedConfig.SPAWN_DRENCHED));
        toggle(list, common(NekomasFixedConfig.SPAWN_WILDFIRE));

        list.addHeader(TabLiterals.MOB_BEHAVIOUR);
        toggle(list, common(NekomasFixedConfig.DOLPHINS_SEEK_CORAL_REEFS));
        toggle(list, common(NekomasFixedConfig.DEFER_TO_OVERDUE_OVERHAULS));
        toggle(list, common(NekomasFixedConfig.BEES_POLLINATE_MOOBLOOMS));
        toggle(list, common(NekomasFixedConfig.FOXES_USE_POTIONS));
        toggle(list, common(NekomasFixedConfig.SNIFFER_FINDS_MOD_SEEDS));
        toggle(list, common(NekomasFixedConfig.TERMITES_EAT_LOGS));
        ConfigOption<Integer> chew = ConfigOption.of(NekomasFixedConfig.SPEC, NekomasFixedConfig.TERMITE_CHEW_TICKS);
        list.addWidget(OptionWidgets.slider(chew, 20, 1200, canEdit(chew)));
        toggle(list, common(NekomasFixedConfig.TARGET_DUMMY_RESISTS_EXPLOSIONS));
        toggle(list, common(NekomasFixedConfig.TARGET_DUMMY_COUNTS_AS_UNDEAD));
        toggle(list, common(NekomasFixedConfig.WILDFIRE_BOMB_ARC));

        list.addHeader(TabLiterals.VANILLA_BACKPORT);
        toggle(list, common(NekomasFixedConfig.EYEBLOSSOM_MOOBLOOM).availableWhen(CompatMods::vanillaBackportLoaded));
        list.addHeader(TabLiterals.NEW_TRIALS);
        toggle(list, common(NekomasFixedConfig.BREEZE_SOUNDS).availableWhen(CompatMods::newTrialsLoaded));
    }
}

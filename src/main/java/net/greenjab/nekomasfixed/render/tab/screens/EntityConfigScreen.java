package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.OptionWidgets;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.greenjab.nekomasfixed.util.options.EntitySpawnOption;

public class EntityConfigScreen extends ConfigListScreen {
    private EntityConfigScreen(Screen parent) {
        super(TabLiterals.ENTITY_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new EntityConfigScreen(parent);
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.SPAWN);
        spawn(list, ModConfigValues.spawnSusSpider, TabLiterals.SPAWN_SUS_SPIDERS, TabLiterals.SPAWN_SUS_SPIDERS_DESC);
        spawn(list, ModConfigValues.spawnMoobloom, TabLiterals.SPAWN_MOOBLOOMS, TabLiterals.SPAWN_MOOBLOOMS_DESC);
        spawn(list, ModConfigValues.spawnTermite, TabLiterals.SPAWN_TERMITE, TabLiterals.SPAWN_TERMITE_DESC);
        spawn(list, ModConfigValues.spawnDerelict, TabLiterals.SPAWN_DERELICT, TabLiterals.SPAWN_DERELICT_DESC);
        spawn(list, ModConfigValues.spawnRime, TabLiterals.SPAWN_RIME, TabLiterals.SPAWN_RIME_DESC);
        spawn(list, ModConfigValues.spawnDrenched, TabLiterals.SPAWN_DRENCHED, TabLiterals.SPAWN_DRENCHED_DESC);
        spawn(list, ModConfigValues.spawnWildfire, TabLiterals.SPAWN_WILDFIRE, TabLiterals.SPAWN_WILDFIRE_DESC);
    }

    private void spawn(ConfigList list, EntitySpawnOption option, Component label, Component desc) {
        list.addWidget(OptionWidgets.toggle(option, label, desc, canEdit(option)));
    }
}

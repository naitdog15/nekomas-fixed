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

public class ItemConfigScreen extends ConfigListScreen {
    private ItemConfigScreen(Screen parent) {
        super(TabLiterals.ITEM_TITLE, parent);
    }

    public static Screen create(Screen parent) {
        return new ItemConfigScreen(parent);
    }

    private static ConfigOption<Boolean> common(net.minecraftforge.common.ForgeConfigSpec.BooleanValue value) {
        return ConfigOption.of(NekomasFixedConfig.SPEC, value);
    }

    private void toggle(ConfigList list, ConfigOption<Boolean> option) {
        list.addWidget(OptionWidgets.toggle(option, canEdit(option)));
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.RECIPE);
        toggle(list, common(NekomasFixedConfig.DYED_BRUSH_RECIPES));

        list.addHeader(TabLiterals.COMBAT);
        toggle(list, common(NekomasFixedConfig.SICKLE_COMBO));
        toggle(list, common(NekomasFixedConfig.OFFHAND_ATTACK));
        toggle(list, common(NekomasFixedConfig.FEATHER_KNOCKBACK));
        toggle(list, common(NekomasFixedConfig.TURTLE_ARMOUR_ABILITIES));
        toggle(list, common(NekomasFixedConfig.WILDFIRE_SHIELD_BLOCKING));
        toggle(list, common(NekomasFixedConfig.EXPLOSION_RESISTANT_TEMPLATES));
        toggle(list, common(NekomasFixedConfig.WIDE_ENCHANTMENT_TARGETS));
        toggle(list, common(NekomasFixedConfig.LIGHTNING_IN_A_BOTTLE));

        list.addHeader(TabLiterals.ENCHANTMENTS);
        toggle(list, common(NekomasFixedConfig.DISMOUNT_ENCHANTMENT));
        toggle(list, common(NekomasFixedConfig.LEECHING_ENCHANTMENT));
        toggle(list, common(NekomasFixedConfig.SHATTER_ENCHANTMENT));

        list.addHeader(TabLiterals.VANILLA_BACKPORT);
        toggle(list, common(NekomasFixedConfig.HARNESSES).availableWhen(CompatMods::vanillaBackportHarnesses));
        toggle(list, common(NekomasFixedConfig.COPPER_ARMOUR_SET).availableWhen(CompatMods::vanillaBackportLoaded));
        toggle(list, common(NekomasFixedConfig.SPEAR_INTERACTIONS).availableWhen(CompatMods::vanillaBackportLoaded));
        toggle(list, common(NekomasFixedConfig.BACKPORTED_SLINGSHOT_AMMO).availableWhen(CompatMods::vanillaBackportLoaded));
        list.addHeader(TabLiterals.NEW_TRIALS);
        toggle(list, common(NekomasFixedConfig.MACE_INTERACTIONS).availableWhen(CompatMods::newTrialsLoaded));
    }
}

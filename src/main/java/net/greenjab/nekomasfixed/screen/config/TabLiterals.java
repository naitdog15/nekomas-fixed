package net.greenjab.nekomasfixed.screen.config;

import net.minecraft.network.chat.Component;
import net.minecraft.world.level.material.MapColor;

public class TabLiterals {
    public static final Component MAIN_TITLE = Component.empty()
            .append(Component.translatable("config.nekoma").withStyle(style -> style.withColor(0xFF0054).withBold(true)))
            .append(Component.literal(" "))
            .append(Component.translatable("config.fixed").withStyle(style -> style.withColor(0xFFFFFF).withBold(true)));

    public static final Component IN_GAME = Component.translatable("config.in_game");

    public static final Component NETHER_TITLE = Literal.compMainTitle("nether");
    public static final Component ENTITY_TITLE = Literal.compMainTitle("entity");
    public static final Component ITEM_TITLE = Literal.compMainTitle("item");
    public static final Component BLOCKS_TITLE = Literal.compMainTitle("blocks");
    public static final Component OTHER_TITLE = Literal.compMainTitle("other");
    public static final Component WORLD_MENU_TITLE = Literal.compMainTitle("worldgen");
    public static final Component CREDITS = Literal.compMainTitle("credits");

    public static final Component CANNOT_BE_CHANGED = Literal.compSeps("cannot_be_changed", 0xFFFF55);

    public static final Component TERRAIN = Literal.compSeps("terrain", 0xBA2720);
    public static final Component NETHER = Literal.compSeps("nether", 0xBA2720);
    public static final Component VILLAGERS = Literal.compSeps("villagers", 0xBA2720);
    public static final Component SPAWN = Literal.compSeps("spawn", 0xFFFF55);
    public static final Component RECIPE = Literal.compSeps("recipe", 0x55FFFF);
    public static final Component COMBAT = Literal.compSeps("combat", 0xFF5555);
    public static final Component INTERACTION = Literal.compSeps("interaction", 0x55FF55);
    public static final Component MISC_BLUE = Literal.compSeps("misc_other", MapColor.COLOR_LIGHT_BLUE.col);
    public static final Component MOB_BEHAVIOUR = Literal.compSeps("mob_behaviour", 0x55FF55);
    public static final Component ENCHANTMENTS = Literal.compSeps("enchantments", 0xFF55FF);
    public static final Component DISPLAY = Literal.compSeps("display", 0xFFFF55);
    public static final Component VANILLA_BACKPORT = Literal.compSeps("vanilla_backport", MapColor.COLOR_PURPLE.col);
    public static final Component NEW_TRIALS = Literal.compSeps("new_trials", MapColor.COLOR_CYAN.col);
    public static final Component DEVELOPERS = Literal.compSeps("developers", MapColor.COLOR_RED.col);
    public static final Component ASSET_PROVIDERS = Literal.compSeps("asset_providers", MapColor.COLOR_LIGHT_GRAY.col);
    public static final Component TESTERS_CREDITS = Literal.compSeps("testers", MapColor.COLOR_PURPLE.col);
    public static final Component TRANSLATORS_CREDITS = Literal.compSeps("translators", MapColor.COLOR_PURPLE.col);

    public static final Component CAKE = Component.translatable("config.sub_category.cake");

    public static final Component GO_TO_WORLDGEN = Literal.compGoToText("worldgen");
    public static final Component GO_TO_ENTITY = Literal.compGoToText("entity");
    public static final Component GO_TO_NETHER = Literal.compGoToText("nether");
    public static final Component GO_TO_OTHER = Literal.compGoToText("other");
    public static final Component GO_TO_ITEM = Literal.compGoToText("item");
    public static final Component GO_TO_BLOCKS = Literal.compGoToText("blocks");
    public static final Component GO_TO_CREDITS = Literal.compGoToText("credits");
}

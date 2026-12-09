package net.greenjab.nekomasfixed.render.tab.screens.credits;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.render.tab.ConfigList;
import net.greenjab.nekomasfixed.render.tab.ConfigListScreen;
import net.greenjab.nekomasfixed.render.tab.entries.ImageTextEntry;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.MapColor;

public class ModCreditScreen extends ConfigListScreen {
    private static final Component GREEN_JAB = Component.literal("Green_Jab").withStyle(style -> style.withColor(0x55FF55));
    private static final Component CYBERMODDER = Component.literal("CyberModder").withStyle(style -> style.withColor(MapColor.COLOR_ORANGE.col));
    private static final Component AKSHAJ = Component.literal("Akshaj").withStyle(style -> style.withColor(MapColor.COLOR_PURPLE.col));
    private static final Component TECHNICMAN = Component.literal("Technicman").withStyle(style -> style.withColor(MapColor.COLOR_YELLOW.col));
    private static final Component STRIKEY = Component.literal("Strikey").withStyle(style -> style.withColor(0x00FFFF));
    private static final Component KRISENDO = Component.literal("Krisendo").withStyle(style -> style.withColor(0x771c1f));
    private static final Component TEJTY = Component.literal("Tejty").withStyle(style -> style.withColor(0x40bcbe));

    private static final Component NEKOMA = Component.literal("Nekoma").withStyle(style -> style.withColor(0xFF0054));
    private static final Component VELOCYBLUE = Component.literal("VelocyBlue").withStyle(style -> style.withColor(0x302E76));
    private static final Component LEBENO = Component.literal("Lebeno").withStyle(style -> style.withColor(0x9EAEAF));

    private static final Component TOASTER = Component.literal("Wifi Toaster").withStyle(style -> style.withColor(0xFF55FF));
    private static final Component SPEEDY = Component.literal("Speedy").withStyle(style -> style.withColor(MapColor.COLOR_LIGHT_BLUE.col));
    private static final Component DITTO = Component.literal("Ditto_EXE20").withStyle(style -> style.withColor(MapColor.GOLD.col));

    private static final Component ALVARO_SEBB = Component.literal("AlvaroSebb").withStyle(style -> style.withColor(0x83141E));
    private static final Component LIMO4317 = Component.literal("Limo4317").withStyle(style -> style.withColor(0xFFFF55));
    private static final Component LIMURCHIK14 = Component.literal("Limurchik14").withStyle(style -> style.withColor(0xFFFF55));
    private static final Component PARASITAGAMER_OFC = Component.literal("Parasitagamer_ofc").withStyle(style -> style.withColor(0xFF5555));
    private static final Component NOJMISEK = Component.literal("Nojmisek").withStyle(style -> style.withColor(MapColor.TERRACOTTA_RED.col));
    private static final Component SK4RDY = Component.literal("SK4RDY").withStyle(style -> style.withColor(MapColor.TERRACOTTA_WHITE.col));
    private static final Component TOTO77 = Component.literal("TOTO77").withStyle(style -> style.withColor(0x55FF55));
    private static final Component ZLOY_KOSHAK34 = Component.literal("ZloyKoshak34").withStyle(style -> style.withColor(MapColor.TERRACOTTA_BLACK.col));

    private ModCreditScreen(Screen parent) {
        super(TabLiterals.CREDITS, parent);
    }

    public static Screen create(Screen parent) {
        return new ModCreditScreen(parent);
    }

    @Override
    protected int itemHeight() {
        return 33;
    }

    @Override
    protected void addRows(ConfigList list) {
        list.addHeader(TabLiterals.DEVELOPERS);
        add(list, "green_jab", GREEN_JAB);
        add(list, "cybermodder", CYBERMODDER);
        add(list, "akshaj", AKSHAJ);
        add(list, "technicman", TECHNICMAN);
        add(list, "strikey", STRIKEY);
        add(list, "krisendo", KRISENDO);
        add(list, "tejty", TEJTY);
        list.addHeader(TabLiterals.ASSET_PROVIDERS);
        add(list, "velocyblue", VELOCYBLUE);
        add(list, "lebeno", LEBENO);
        list.addHeader(TabLiterals.TESTERS_CREDITS);
        add(list, "toaster", TOASTER);
        add(list, "speedy", SPEEDY);
        add(list, "ditto", DITTO);
        list.addHeader(TabLiterals.TRANSLATORS_CREDITS);
        add(list, "akshaj", AKSHAJ);
        add(list, "alvarosebb", ALVARO_SEBB);
        add(list, "limo4317", LIMO4317);
        add(list, "limurchik14", LIMURCHIK14);
        add(list, "nojmisek", NOJMISEK);
        add(list, "parasitagamer_ofc", PARASITAGAMER_OFC);
        add(list, "sk4rdy", SK4RDY);
        add(list, "technicman", TECHNICMAN);
        add(list, "toto77", TOTO77);
        add(list, "zloykoshak34", ZLOY_KOSHAK34);
    }

    public static ResourceLocation getId(String id) {
        return NekomasFixed.id("textures/gui/images/" + id + ".png");
    }

    private static void add(ConfigList list, String pfp, Component msg) {
        ImageTextEntry entry = new ImageTextEntry(getId(pfp), 25, 25, msg);
        list.addRow(entry);
    }
}

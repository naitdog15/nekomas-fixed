package net.greenjab.nekomasfixed.screen.config;

import net.minecraft.network.chat.Component;

public class Literal {
    public static Component compSeps(String text, int color) {
        return Component.translatable("config.separator." + text).withStyle(style -> style.withColor(color));
    }

    public static Component compMainTitle(String text) {
        return Component.translatable("config.main_title." + text);
    }

    public static Component compGoToText(String text) {
        return Component.translatable("config.go_to." + text);
    }

    public static Component heading(String shortName, int color) {
        return Component.translatable("config.nekomasfixed.heading." + shortName).withStyle(style -> style.withColor(color));
    }
}

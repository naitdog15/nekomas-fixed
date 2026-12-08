package net.greenjab.nekomasfixed.util;

public class GlobalVariables {
    public static final int GLOW_STRENGTH = 15728880;
    public static final float COLOR_VALUE_MULTIPLIER = 1.2f;

    // brightens an argb colour the way glowing banner patterns want
    public static int brighten(int color) {
        int r = Math.min(255, (int) (((color >> 16) & 0xFF) * COLOR_VALUE_MULTIPLIER));
        int g = Math.min(255, (int) (((color >> 8) & 0xFF) * COLOR_VALUE_MULTIPLIER));
        int b = Math.min(255, (int) ((color & 0xFF) * COLOR_VALUE_MULTIPLIER));
        return 0xFF000000 | r << 16 | g << 8 | b;
    }
}

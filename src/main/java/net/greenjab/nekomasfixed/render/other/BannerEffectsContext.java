package net.greenjab.nekomasfixed.render.other;

import net.greenjab.nekomasfixed.util.BannerEffects;

// set around a banner/shield submit so the static pattern helpers know what to draw
public class BannerEffectsContext {
    public static BannerEffects effects = BannerEffects.EMPTY;
    public static boolean wall;

    public static void set(BannerEffects value, boolean isWall) {
        effects = value;
        wall = isWall;
    }

    public static void reset() {
        effects = BannerEffects.EMPTY;
        wall = false;
    }
}

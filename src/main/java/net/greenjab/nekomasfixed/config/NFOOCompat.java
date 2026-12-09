package net.greenjab.nekomasfixed.config;

import net.minecraftforge.fml.ModList;

public final class NFOOCompat {
    private static Boolean loaded;

    private NFOOCompat() {
    }

    public static boolean active() {
        if (loaded == null) {
            ModList list = ModList.get();
            if (list == null) return false;
            loaded = list.isLoaded("overdueoverhauls");
        }
        return loaded && (!NekomasFixedConfig.SPEC.isLoaded() || NekomasFixedConfig.DEFER_TO_OVERDUE_OVERHAULS.get());
    }
}

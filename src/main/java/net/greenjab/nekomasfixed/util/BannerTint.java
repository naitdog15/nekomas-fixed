package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.minecraft.world.level.block.Block;

public class BannerTint {
    public static int override;

    public static int of(Block block) {
        if (block == BlockRegistry.AMBER_BANNER || block == BlockRegistry.AMBER_WALL_BANNER) return opaque(ModColors.AMBER);
        if (block == BlockRegistry.AQUA_BANNER || block == BlockRegistry.AQUA_WALL_BANNER) return opaque(ModColors.AQUA);
        if (block == BlockRegistry.INDIGO_BANNER || block == BlockRegistry.INDIGO_WALL_BANNER) return opaque(ModColors.INDIGO);
        if (block == BlockRegistry.MAROON_BANNER || block == BlockRegistry.MAROON_WALL_BANNER) return opaque(ModColors.MAROON);
        return 0;
    }

    public static int byName(String name) {
        return switch (name) {
            case "amber" -> opaque(ModColors.AMBER);
            case "aqua" -> opaque(ModColors.AQUA);
            case "indigo" -> opaque(ModColors.INDIGO);
            case "maroon" -> opaque(ModColors.MAROON);
            default -> 0;
        };
    }

    private static int opaque(ModColors color) {
        return 0xFF000000 | color.getColor();
    }
}

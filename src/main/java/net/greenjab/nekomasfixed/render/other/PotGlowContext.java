package net.greenjab.nekomasfixed.render.other;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import net.minecraft.world.level.block.entity.PotDecorations;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class PotGlowContext {
    private static final Set<Item> GLOWING_SHERDS = Set.of(
            Items.ANGLER_POTTERY_SHERD, Items.ARCHER_POTTERY_SHERD, Items.ARMS_UP_POTTERY_SHERD, Items.BLADE_POTTERY_SHERD,
            Items.BREWER_POTTERY_SHERD, Items.BURN_POTTERY_SHERD, Items.DANGER_POTTERY_SHERD, Items.EXPLORER_POTTERY_SHERD,
            Items.FLOW_POTTERY_SHERD, Items.FRIEND_POTTERY_SHERD, Items.GUSTER_POTTERY_SHERD, Items.HEART_POTTERY_SHERD,
            Items.HEARTBREAK_POTTERY_SHERD, Items.HOWL_POTTERY_SHERD, Items.MINER_POTTERY_SHERD, Items.MOURNER_POTTERY_SHERD,
            Items.PLENTY_POTTERY_SHERD, Items.PRIZE_POTTERY_SHERD, Items.SCRAPE_POTTERY_SHERD, Items.SHEAF_POTTERY_SHERD,
            Items.SHELTER_POTTERY_SHERD, Items.SKULL_POTTERY_SHERD, Items.SNORT_POTTERY_SHERD);
    private static final Map<Item, Material> MATERIALS = new ConcurrentHashMap<>();
    // item pots: the special renderer argument is swapped for a fresh instance that maps to the glow flags
    private static final Map<PotDecorations, boolean[]> ITEM_GLOWS = new IdentityHashMap<>();

    // set by the block entity path, read by the shared submit
    public static boolean[] blockEntity;
    public static boolean[] active;

    public static PotDecorations registerItem(PotDecorations decorations, List<Boolean> glows) {
        if (!glows.contains(true)) return decorations;
        if (ITEM_GLOWS.size() > 256) ITEM_GLOWS.clear();
        PotDecorations fresh = new PotDecorations(decorations.back(), decorations.left(), decorations.right(), decorations.front());
        ITEM_GLOWS.put(fresh, new boolean[]{glows.get(0), glows.get(1), glows.get(2), glows.get(3)});
        return fresh;
    }

    public static boolean[] forItem(PotDecorations decorations) {
        return ITEM_GLOWS.get(decorations);
    }

    public static Material glowMaterial(Item sherd) {
        if (!GLOWING_SHERDS.contains(sherd)) return null;
        return MATERIALS.computeIfAbsent(sherd, item -> {
            String name = DecoratedPotPatterns.getPatternFromItem(item).identifier().getPath();
            return new Material(Sheets.DECORATED_POT_SHEET, Identifier.withDefaultNamespace("entity/decorated_pot/" + name + "_pottery_pattern_glowing"));
        });
    }
}

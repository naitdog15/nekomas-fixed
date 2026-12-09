package net.greenjab.nekomasfixed.render.other;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// glowing sherd sprites live beside the vanilla ones in the decorated pot atlas
public final class PotGlowMaterials {
    private static final Set<String> GLOWING = Set.of(
            "angler", "archer", "arms_up", "blade", "brewer", "burn", "danger", "explorer", "flow", "friend", "guster",
            "heart", "heartbreak", "howl", "miner", "mourner", "plenty", "prize", "scrape", "sheaf", "shelter", "skull", "snort");
    private static final Map<Item, Optional<Material>> CACHE = new ConcurrentHashMap<>();

    private PotGlowMaterials() {
    }

    @Nullable
    public static Material get(Item sherd) {
        return CACHE.computeIfAbsent(sherd, item -> {
            ResourceKey<String> key = DecoratedPotPatterns.getResourceKey(item);
            if (key == null) return Optional.empty();
            ResourceLocation id = key.location();
            String path = id.getPath();
            if (!path.endsWith("_pottery_pattern") || !GLOWING.contains(path.substring(0, path.length() - "_pottery_pattern".length()))) {
                return Optional.empty();
            }
            return Optional.of(new Material(Sheets.DECORATED_POT_SHEET, new ResourceLocation(id.getNamespace(), "entity/decorated_pot/" + path + "_glowing")));
        }).orElse(null);
    }
}

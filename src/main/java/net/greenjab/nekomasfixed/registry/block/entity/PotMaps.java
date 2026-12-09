package net.greenjab.nekomasfixed.registry.block.entity;

import net.greenjab.nekomasfixed.util.AllDyes;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.HashMap;
import java.util.Map;

public class PotMaps {
    public static final Map<Item, String> ITEM_TO_STRING_MAPPING = new HashMap<>();
    public static final Map<Item, String> SHERD_TO_STRING_MAPPING = new HashMap<>();
    public static final Map<Block, String> POT_FACE_TO_STRING_MAPPING = new HashMap<>();
    public static final Map<Item, Integer> ITEM_TO_CHAT_FORMATTING_MAPPING = new HashMap<>();
    private static Map<Block, Integer> faceColors;

    static {
        ITEM_TO_STRING_MAPPING.put(Items.IRON_INGOT, "iron");
        ITEM_TO_STRING_MAPPING.put(Items.GOLD_INGOT, "gold");
        ITEM_TO_STRING_MAPPING.put(Items.DIAMOND, "diamond");
        ITEM_TO_STRING_MAPPING.put(Items.REDSTONE, "redstone");
        ITEM_TO_STRING_MAPPING.put(Items.NETHERITE_INGOT, "netherite");
        ITEM_TO_STRING_MAPPING.put(Items.AMETHYST_SHARD, "amethyst");
        ITEM_TO_STRING_MAPPING.put(Items.COPPER_INGOT, "copper");
        ITEM_TO_STRING_MAPPING.put(Items.LAPIS_LAZULI, "lapis");
        ITEM_TO_STRING_MAPPING.put(Items.QUARTZ, "quartz");
        ITEM_TO_STRING_MAPPING.put(Items.EMERALD, "emerald");

        for (String sherd : new String[]{"blade", "mourner", "miner", "prize", "scrape", "plenty", "sheaf", "shelter", "snort", "skull"}) {
            // by id so a missing sherd item is skipped instead of failing to compile or load
            BuiltInRegistries.ITEM.getOptional(new ResourceLocation(sherd + "_pottery_sherd"))
                    .ifPresent(item -> SHERD_TO_STRING_MAPPING.put(item, sherd));
        }
        SHERD_TO_STRING_MAPPING.put(Items.BRICK, "blank");

        POT_FACE_TO_STRING_MAPPING.put(Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA, "light_blue");
        POT_FACE_TO_STRING_MAPPING.put(Blocks.BRICKS, "bricks");

        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.IRON_INGOT, 15527148);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.GOLD_INGOT, 14594349);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.DIAMOND, 7269586);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.REDSTONE, 9901575);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.NETHERITE_INGOT, 6445145);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.AMETHYST_SHARD, 10116294);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.COPPER_INGOT, 11823181);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.LAPIS_LAZULI, 4288151);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.QUARTZ, 14931140);
        ITEM_TO_CHAT_FORMATTING_MAPPING.put(Items.EMERALD, 1155126);
    }

    public static String faceName(Block face) {
        return POT_FACE_TO_STRING_MAPPING.getOrDefault(face, "bricks");
    }

    /** Built on first use because BlockDyeMap reads registry objects. */
    public static int faceColor(Block face) {
        if (faceColors == null) {
            Map<Block, Integer> colors = new HashMap<>();
            colors.put(Blocks.BRICKS, 8735009);
            for (AllDyes dye : AllDyes.values()) {
                DyeColor vanilla = DyeColor.byName(dye.getSerializedName(), null);
                int color = vanilla != null ? vanilla.getTextColor() : switch (dye) {
                    case AMBER -> ModColors.AMBER.getColor();
                    case AQUA -> ModColors.AQUA.getColor();
                    case INDIGO -> ModColors.INDIGO.getColor();
                    default -> ModColors.MAROON.getColor();
                };
                colors.put(BlockDyeMap.GLAZED_TERRACOTTA.get(dye), color);
                colors.put(BlockDyeMap.TERRACOTTA.get(dye), color);
            }
            faceColors = colors;
        }
        return faceColors.getOrDefault(face, 0xFFFFFF);
    }

    public enum SpritePart {
        BASE, SIDE;

        @Override
        public String toString() {
            return this == BASE ? "_base" : "_side";
        }
    }
}

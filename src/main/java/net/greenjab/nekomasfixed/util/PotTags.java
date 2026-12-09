package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class PotTags {
    public static final TagKey<Block> CAN_BECOME_POT_FACE = TagKey.create(Registries.BLOCK, NekomasFixed.id("can_become_pot_face"));
    public static final TagKey<Item> CAN_BE_ENGRAVED = TagKey.create(Registries.ITEM, NekomasFixed.id("can_be_engraved"));

    private PotTags() {
    }
}

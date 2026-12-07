package net.greenjab.nekomasfixed.util;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;

// DyeItemMixin skips the byColor write for these four, keeping vanilla's entries
public class ModDyeItems extends DyeItem {
    public ModDyeItems(DyeColor nearestVanillaColor, Item.Properties settings) {
        super(nearestVanillaColor, settings);
    }
}

package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.registry.other.PrismGlint;
import net.minecraft.world.item.Item;

public class PrismItem extends Item {
    private final PrismGlint glint;

    public PrismItem(PrismGlint glint, Properties properties) {
        super(properties);
        this.glint = glint;
    }

    public PrismGlint getGlint() {
        return glint;
    }
}

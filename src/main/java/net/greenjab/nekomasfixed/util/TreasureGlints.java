package net.greenjab.nekomasfixed.util;

import net.minecraft.util.StringRepresentable;

public enum TreasureGlints implements StringRepresentable {
    WATER("water"),
    FIRE("fire"),
    ENDER("ender"),
    RAINBOW("rainbow"),
    FROSTFIRE("frostfire"),
    JUNGLE("jungle"),
    VOID("void"),
    SKY("sky"),
    ANCIENT("ancient"),
    SCULK("sculk");

    private final String id;

    TreasureGlints(final String id) {
        this.id = id;
    }

    @Override
    public String getSerializedName() {
        return this.id;
    }
}

package net.greenjab.nekomasfixed.registry.block.enums;

import net.minecraft.core.Direction;

import javax.annotation.Nullable;

public enum SpriteFacing {
    BACK, LEFT, RIGHT, FRONT;

    @Nullable
    public static SpriteFacing fromHit(Direction hit, Direction potFacing) {
        if (hit.getAxis().isVertical()) return null;
        if (hit == potFacing) return BACK;
        if (hit == potFacing.getOpposite()) return FRONT;
        if (hit == potFacing.getCounterClockWise()) return LEFT;
        if (hit == potFacing.getClockWise()) return RIGHT;
        return null;
    }

    @Override
    public String toString() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }
}

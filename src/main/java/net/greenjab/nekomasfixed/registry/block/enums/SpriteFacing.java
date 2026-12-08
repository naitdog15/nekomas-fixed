package net.greenjab.nekomasfixed.registry.block.enums;

import net.minecraft.core.Direction;

public enum SpriteFacing {
    BACK(0), LEFT(1), RIGHT(2), FRONT(3);

    public final int ordinal;

    SpriteFacing(int ord) {
        this.ordinal = ord;
    }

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
        return switch (this) {
            case FRONT -> "front";
            case BACK -> "back";
            case LEFT -> "left";
            case RIGHT -> "right";
        };
    }
}

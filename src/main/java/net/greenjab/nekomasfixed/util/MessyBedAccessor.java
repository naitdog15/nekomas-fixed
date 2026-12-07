package net.greenjab.nekomasfixed.util;

import net.minecraft.world.level.block.state.properties.BooleanProperty;

// BedRendererMixin swaps in the messy texture from this property
public interface MessyBedAccessor {
    BooleanProperty MESSY = BooleanProperty.create("messy");
}

package net.greenjab.nekomasfixed.render.block.item;

import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.minecraft.world.level.block.entity.PotDecorations;

import java.util.Optional;

public record CombinedPotData(
        Optional<PotDecorations> vanillaDecorations,
        Optional<PotEngravingDecoration> engraving,
        Optional<PotFaceDecoration> face
) {}

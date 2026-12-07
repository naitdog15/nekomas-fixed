package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.greenjab.nekomasfixed.registry.block.entity.TermitehiveBlockEntity;

import java.util.List;

public record TermitesComponent(List<TermitehiveBlockEntity.TermiteData> termites) {
    public static final Codec<TermitesComponent> CODEC = TermitehiveBlockEntity.TermiteData.LIST_CODEC
            .xmap(TermitesComponent::new, TermitesComponent::termites);
    public static final TermitesComponent DEFAULT = new TermitesComponent(List.of());
}

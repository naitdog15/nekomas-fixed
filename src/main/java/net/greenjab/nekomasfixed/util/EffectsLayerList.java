package net.greenjab.nekomasfixed.util;

import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.util.AbstractList;
import java.util.List;

// rides the banner effects through the special renderer argument, which only carries the pattern layers
public class EffectsLayerList extends AbstractList<BannerPatternLayers.Layer> {
    public final BannerEffects effects;
    private final List<BannerPatternLayers.Layer> delegate;

    public EffectsLayerList(List<BannerPatternLayers.Layer> delegate, BannerEffects effects) {
        this.delegate = delegate;
        this.effects = effects;
    }

    @Override
    public BannerPatternLayers.Layer get(int index) {
        return delegate.get(index);
    }

    @Override
    public int size() {
        return delegate.size();
    }
}

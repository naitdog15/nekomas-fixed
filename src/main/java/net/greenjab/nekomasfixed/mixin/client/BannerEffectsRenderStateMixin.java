package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsHolder;
import net.minecraft.client.renderer.blockentity.state.BannerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BannerRenderState.class)
public class BannerEffectsRenderStateMixin implements BannerEffectsHolder {
    @Unique
    private BannerEffects nekomasfixed$effects = BannerEffects.EMPTY;

    @Override
    public BannerEffects nekomasfixed$getEffects() {
        return nekomasfixed$effects;
    }

    @Override
    public void nekomasfixed$setEffects(BannerEffects effects) {
        this.nekomasfixed$effects = effects;
    }
}

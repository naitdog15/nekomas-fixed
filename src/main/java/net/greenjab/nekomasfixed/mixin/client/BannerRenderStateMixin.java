package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.util.BannerTintHolder;
import net.minecraft.client.renderer.blockentity.state.BannerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BannerRenderState.class)
public class BannerRenderStateMixin implements BannerTintHolder {

    @Unique
    private int nekomasfixed$tint;

    @Override
    public void nekomasfixed$setTint(int tint) {
        this.nekomasfixed$tint = tint;
    }

    @Override
    public int nekomasfixed$getTint() {
        return nekomasfixed$tint;
    }
}

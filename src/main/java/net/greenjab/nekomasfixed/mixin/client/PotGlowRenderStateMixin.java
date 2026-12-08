package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.util.PotGlowHolder;
import net.minecraft.client.renderer.blockentity.state.DecoratedPotRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(DecoratedPotRenderState.class)
public class PotGlowRenderStateMixin implements PotGlowHolder {
    @Unique
    private boolean[] nekomasfixed$glows;

    @Override
    public boolean[] nekomasfixed$getGlows() {
        return nekomasfixed$glows;
    }

    @Override
    public void nekomasfixed$setGlows(boolean[] glows) {
        this.nekomasfixed$glows = glows;
    }
}

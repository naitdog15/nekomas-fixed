package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access_class.SignAccess;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SignRenderState.class)
public class SignHideRenderStateMixin implements SignAccess {
    @Unique
    private boolean nekomasfixed$hidden;

    @Override
    public boolean nekomasfixed$isBackgroundHidden() {
        return nekomasfixed$hidden;
    }

    @Override
    public void nekomasfixed$setHideBackground(boolean hideBackground) {
        this.nekomasfixed$hidden = hideBackground;
    }
}

package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access_class.SheepAccess;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SheepRenderState.class)
public class SheepGlowRenderStateMixin implements SheepAccess {
    @Unique
    private boolean nekomasfixed$glowing;

    @Override
    public boolean nekomasfixed$isGlowing() {
        return nekomasfixed$glowing;
    }

    @Override
    public void nekomasfixed$setGlowing(boolean glowing) {
        this.nekomasfixed$glowing = glowing;
    }
}

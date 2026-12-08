package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.util.ClearFrameStateAccess;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemFrameRenderState.class)
public class ClearItemFrameRenderStateMixin implements ClearFrameStateAccess {
    @Unique
    private boolean nekomasfixed$clear;

    @Override
    public boolean nekomasfixed$isClearFrame() {
        return nekomasfixed$clear;
    }

    @Override
    public void nekomasfixed$setClearFrame(boolean clear) {
        this.nekomasfixed$clear = clear;
    }
}

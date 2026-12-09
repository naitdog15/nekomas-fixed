package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.SignHideAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntity.class)
public abstract class SignHideBlockEntityMixin implements SignHideAccess {
    @Unique
    private static final String NEKOMASFIXED$KEY = "nekomasfixed.hide_background";
    @Unique
    private boolean nekomasfixed$hidden;

    @Shadow
    protected abstract void markUpdated();

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(CompoundTag tag, CallbackInfo ci) {
        if (nekomasfixed$hidden) tag.putBoolean(NEKOMASFIXED$KEY, true);
    }

    @Inject(method = "load", at = @At("TAIL"))
    private void nekomasfixed$load(CompoundTag tag, CallbackInfo ci) {
        nekomasfixed$hidden = tag.getBoolean(NEKOMASFIXED$KEY);
    }

    @Override
    public boolean nekomasfixed$isBackgroundHidden() {
        return nekomasfixed$hidden;
    }

    @Override
    public void nekomasfixed$setHideBackground(boolean hidden) {
        nekomasfixed$hidden = hidden;
        markUpdated();
    }
}

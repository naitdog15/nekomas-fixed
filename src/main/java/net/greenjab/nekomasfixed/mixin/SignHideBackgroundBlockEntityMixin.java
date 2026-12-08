package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.target_access_class.SignAccess;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntity.class)
public abstract class SignHideBackgroundBlockEntityMixin implements SignAccess {
    @Unique
    private boolean nekomasfixed$hideBackground = false;

    @Shadow
    protected abstract void markUpdated();

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(ValueOutput output, CallbackInfo ci) {
        if (nekomasfixed$hideBackground) {
            output.putBoolean("nekomasfixed.hide_background", true);
        }
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void nekomasfixed$load(ValueInput input, CallbackInfo ci) {
        nekomasfixed$hideBackground = input.getBooleanOr("nekomasfixed.hide_background", false);
    }

    @Override
    public boolean nekomasfixed$isBackgroundHidden() {
        return nekomasfixed$hideBackground;
    }

    @Override
    public void nekomasfixed$setHideBackground(boolean hideBackground) {
        nekomasfixed$hideBackground = hideBackground;
        markUpdated();
    }
}

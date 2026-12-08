package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access_class.BannerAccess;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerBlockEntity.class)
public class BannerEffectsBlockEntityMixin implements BannerAccess {
    @Unique
    private BannerEffects nekomasfixed$effects = BannerEffects.EMPTY;

    @Override
    public BannerEffects nekomasfixed$getBannerEffects() {
        return nekomasfixed$effects;
    }

    @Override
    public void nekomasfixed$setBannerEffects(BannerEffects effects) {
        this.nekomasfixed$effects = effects;
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(ValueOutput output, CallbackInfo ci) {
        if (nekomasfixed$effects.isGlowing()) {
            output.putBoolean("nekomasfixed.glowing", true);
        }
        if (nekomasfixed$effects.isBackgroundHidden()) {
            output.putBoolean("nekomasfixed.hide_background", true);
        }
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void nekomasfixed$load(ValueInput input, CallbackInfo ci) {
        nekomasfixed$effects = new BannerEffects(input.getBooleanOr("nekomasfixed.glowing", false), input.getBooleanOr("nekomasfixed.hide_background", false));
    }

    @Inject(method = "applyImplicitComponents", at = @At("TAIL"))
    private void nekomasfixed$applyComponents(DataComponentGetter components, CallbackInfo ci) {
        nekomasfixed$effects = components.getOrDefault(ComponentRegistry.BANNER_EFFECTS, BannerEffects.EMPTY);
    }

    @Inject(method = "collectImplicitComponents", at = @At("TAIL"))
    private void nekomasfixed$collectComponents(DataComponentMap.Builder components, CallbackInfo ci) {
        if (!nekomasfixed$effects.isEmpty()) {
            components.set(ComponentRegistry.BANNER_EFFECTS, nekomasfixed$effects);
        }
    }

    @Inject(method = "removeComponentsFromTag", at = @At("TAIL"))
    private void nekomasfixed$removeFromTag(ValueOutput output, CallbackInfo ci) {
        output.discard("nekomasfixed.glowing");
        output.discard("nekomasfixed.hide_background");
    }
}

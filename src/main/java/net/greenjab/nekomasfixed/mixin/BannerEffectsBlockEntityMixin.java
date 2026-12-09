package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerBlockEntity.class)
public class BannerEffectsBlockEntityMixin implements BannerEffectsAccess {
    @Unique
    private BannerEffects nekomasfixed$effects = BannerEffects.EMPTY;

    @Override
    public BannerEffects nekomasfixed$getBannerEffects() {
        return nekomasfixed$effects;
    }

    @Override
    public void nekomasfixed$setBannerEffects(BannerEffects effects) {
        nekomasfixed$effects = effects;
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(CompoundTag tag, CallbackInfo ci) {
        nekomasfixed$effects.write(tag);
    }

    @Inject(method = "load", at = @At("TAIL"))
    private void nekomasfixed$load(CompoundTag tag, CallbackInfo ci) {
        nekomasfixed$effects = BannerEffects.read(tag);
    }

    // item rendering builds a dummy banner from the stack
    @Inject(method = "fromItem", at = @At("TAIL"))
    private void nekomasfixed$fromItem(ItemStack stack, DyeColor color, CallbackInfo ci) {
        nekomasfixed$effects = BannerEffects.fromStack(stack);
    }
}

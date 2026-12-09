package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.PotGlowAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DecoratedPotBlockEntity.class)
public class PotGlowBlockEntityMixin implements PotGlowAccess {
    @Unique
    private int nekomasfixed$glowMask;

    @Override
    public int nekomasfixed$getGlowMask() {
        return nekomasfixed$glowMask;
    }

    @Override
    public void nekomasfixed$setGlowMask(int mask) {
        nekomasfixed$glowMask = mask & 15;
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(CompoundTag tag, CallbackInfo ci) {
        if (nekomasfixed$glowMask != 0) tag.putByte(KEY, (byte) nekomasfixed$glowMask);
    }

    @Inject(method = "load", at = @At("TAIL"))
    private void nekomasfixed$load(CompoundTag tag, CallbackInfo ci) {
        nekomasfixed$glowMask = PotGlowAccess.read(tag);
    }

    // item rendering builds a dummy pot from the stack
    @Inject(method = "setFromItem", at = @At("TAIL"))
    private void nekomasfixed$fromItem(ItemStack stack, CallbackInfo ci) {
        nekomasfixed$glowMask = PotGlowAccess.fromStack(stack);
    }
}

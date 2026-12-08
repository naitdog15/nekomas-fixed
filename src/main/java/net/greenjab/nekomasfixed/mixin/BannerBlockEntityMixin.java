package net.greenjab.nekomasfixed.mixin;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BannerBlockEntity.class)
public abstract class BannerBlockEntityMixin {

    // the ancient banners reuse vanilla colours, so byColor would hand back the wrong item
    @Redirect(method = "getItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BannerBlock;byColor(Lnet/minecraft/world/item/DyeColor;)Lnet/minecraft/world/level/block/Block;"))
    private Block nekomasfixed$ownBlock(DyeColor color) {
        return ((BannerBlockEntity) (Object) this).getBlockState().getBlock();
    }
}

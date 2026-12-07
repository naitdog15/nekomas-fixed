package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.config.NekomasFixedClientConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ShulkerBoxBlock.class)
public class ItemContainerContentsMixin {

    @Inject(method = "appendHoverText", at = @At("HEAD"), cancellable = true)
    private void replaceContentsListWithGrid(ItemStack stack, BlockGetter level, List<Component> tooltip,
                                             TooltipFlag flag, CallbackInfo ci) {
        CompoundTag blockEntityTag = BlockItem.getBlockEntityData(stack);
        if (blockEntityTag == null || !blockEntityTag.contains("Items", Tag.TAG_LIST)) return;
        if (blockEntityTag.getList("Items", Tag.TAG_COMPOUND).isEmpty()) return;
        if (!NekomasFixedClientConfig.enabled(NekomasFixedClientConfig.CONTAINER_GRID_TOOLTIPS)) return;
        ci.cancel();
    }
}

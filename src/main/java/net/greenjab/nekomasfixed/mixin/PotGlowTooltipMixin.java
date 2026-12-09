package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.PotGlowAccess;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DecoratedPotBlock;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// glowing faces list white instead of gray
@Mixin(DecoratedPotBlock.class)
public class PotGlowTooltipMixin {

    @Inject(method = "appendHoverText", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$glowTooltip(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip, TooltipFlag flag, CallbackInfo ci) {
        int mask = PotGlowAccess.fromStack(stack);
        if (mask == 0) return;
        ci.cancel();
        DecoratedPotBlockEntity.Decorations decorations = DecoratedPotBlockEntity.Decorations.load(BlockItem.getBlockEntityData(stack));
        if (decorations.equals(DecoratedPotBlockEntity.Decorations.EMPTY)) return;
        tooltip.add(CommonComponents.EMPTY);
        nekomasfixed$line(tooltip, decorations.front(), mask, PotGlowAccess.FRONT);
        nekomasfixed$line(tooltip, decorations.left(), mask, PotGlowAccess.LEFT);
        nekomasfixed$line(tooltip, decorations.right(), mask, PotGlowAccess.RIGHT);
        nekomasfixed$line(tooltip, decorations.back(), mask, PotGlowAccess.BACK);
    }

    @Unique
    private static void nekomasfixed$line(List<Component> tooltip, Item side, int mask, int index) {
        boolean glowing = (mask & (1 << index)) != 0;
        tooltip.add(new ItemStack(side, 1).getHoverName().plainCopy().withStyle(glowing ? ChatFormatting.WHITE : ChatFormatting.GRAY));
    }
}

package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access_class.DecoratedPotAccess;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

@Mixin(PotDecorations.class)
public abstract class PotDecorationsGlowTooltipMixin {

    // glowing faces show white instead of gray
    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$glowTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components, CallbackInfo ci) {
        List<Boolean> glows = components.get(ComponentRegistry.SHERD_GLOW_OVERRIDES);
        if (glows == null || !glows.contains(true)) return;
        PotDecorations self = (PotDecorations) (Object) this;
        if (self.equals(PotDecorations.EMPTY)) {
            ci.cancel();
            return;
        }
        consumer.accept(CommonComponents.EMPTY);
        nekomasfixed$line(consumer, self.front(), glows.get(DecoratedPotAccess.FRONT));
        nekomasfixed$line(consumer, self.left(), glows.get(DecoratedPotAccess.LEFT));
        nekomasfixed$line(consumer, self.right(), glows.get(DecoratedPotAccess.RIGHT));
        nekomasfixed$line(consumer, self.back(), glows.get(DecoratedPotAccess.BACK));
        ci.cancel();
    }

    @Unique
    private static void nekomasfixed$line(Consumer<Component> consumer, Optional<Item> side, boolean glowing) {
        consumer.accept(new ItemStack(side.orElse(Items.BRICK), 1).getHoverName().plainCopy().withStyle(glowing ? ChatFormatting.WHITE : ChatFormatting.GRAY));
    }
}

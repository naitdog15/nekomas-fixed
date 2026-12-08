package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.block.entity.PotMaps;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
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

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(PotDecorations.class)
public class PotDecorationsMixin {

    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void addToCustomTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components, CallbackInfo ci) {
        PotDecorations decorations = (PotDecorations) (Object) this;
        PotEngravingDecoration engravings = components.getOrDefault(ComponentRegistry.POT_ENGRAVED_DECORATIONS, PotEngravingDecoration.EMPTY);

        if (!decorations.equals(PotDecorations.EMPTY)) {
            consumer.accept(CommonComponents.EMPTY);
            addCustomSideDetailsToTooltip(consumer, decorations.front(), engravings.getFront(), SpriteFacing.FRONT);
            addCustomSideDetailsToTooltip(consumer, decorations.left(), engravings.getLeft(), SpriteFacing.LEFT);
            addCustomSideDetailsToTooltip(consumer, decorations.right(), engravings.getRight(), SpriteFacing.RIGHT);
            addCustomSideDetailsToTooltip(consumer, decorations.back(), engravings.getBack(), SpriteFacing.BACK);
        }
        ci.cancel();
    }

    @Unique
    private static void addCustomSideDetailsToTooltip(Consumer<Component> consumer, Optional<Item> side, Item engraved, SpriteFacing facing) {
        Integer formatting = PotMaps.ITEM_TO_CHAT_FORMATTING_MAPPING.get(engraved);
        Component hoverName = new ItemStack(side.orElse(Items.BRICK)).getHoverName();

        consumer.accept(Component.translatable("terracotta_decorated_pot." + facing)
                .append(hoverName.plainCopy()
                        .withColor(formatting != null ? formatting : ChatFormatting.GRAY.getColor())
                        .withStyle(formatting != null ? ChatFormatting.BOLD : ChatFormatting.GRAY)));
    }
}

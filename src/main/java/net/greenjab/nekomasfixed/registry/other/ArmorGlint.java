package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record ArmorGlint(ResourceKey<GlintColor> color) implements TooltipProvider {
    public static final Codec<ArmorGlint> CODEC = ResourceKey.codec(GlintColor.REGISTRY_KEY).xmap(ArmorGlint::new, ArmorGlint::color);
    public static final StreamCodec<RegistryFriendlyByteBuf, ArmorGlint> STREAM_CODEC = ResourceKey.streamCodec(GlintColor.REGISTRY_KEY).map(ArmorGlint::new, ArmorGlint::color).cast();

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        GlintColor glint = GlintColor.resolve(context.registries(), color);
        if (glint == null) return;
        consumer.accept(Component.translatable("tooltip_component.nekomasfixed.glint").withStyle(ChatFormatting.GRAY));
        consumer.accept(CommonComponents.space().append(glint.description()));
    }
}

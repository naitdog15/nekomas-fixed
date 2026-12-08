package net.greenjab.nekomasfixed.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record BannerEffects(boolean glowing, boolean hideBackground) implements TooltipProvider {
    public static final BannerEffects EMPTY = new BannerEffects(false, false);

    public static final Codec<BannerEffects> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            Codec.BOOL.optionalFieldOf("glowing", false).forGetter(BannerEffects::glowing),
            Codec.BOOL.optionalFieldOf("hide_background", false).forGetter(BannerEffects::hideBackground)
    ).apply(builder, BannerEffects::new));

    public static final StreamCodec<ByteBuf, BannerEffects> PACKET_CODEC = ByteBufCodecs.BYTE.map(
            flags -> new BannerEffects((flags & 1) != 0, (flags & 2) != 0),
            effects -> (byte) ((effects.glowing ? 1 : 0) | (effects.hideBackground ? 2 : 0)));

    public boolean isGlowing() {
        return glowing;
    }

    public boolean isBackgroundHidden() {
        return hideBackground;
    }

    public boolean isEmpty() {
        return !glowing && !hideBackground;
    }

    public BannerEffects withGlowing(boolean value) {
        return new BannerEffects(value, hideBackground);
    }

    public BannerEffects withHideBackground(boolean value) {
        return new BannerEffects(glowing, value);
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag, DataComponentGetter components) {
        if (glowing) {
            tooltip.accept(Component.translatable("block.minecraft.banner.nekomasfixed.glowing").withStyle(ChatFormatting.WHITE));
        }
        if (hideBackground) {
            tooltip.accept(Component.translatable("block.minecraft.banner.nekomasfixed.hide_background").withStyle(ChatFormatting.WHITE));
        }
    }
}

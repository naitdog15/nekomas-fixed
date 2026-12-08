package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.List;
import java.util.function.Consumer;

public record TippedArrowCustomComponent(List<PotionContents> potionContents) implements TooltipProvider {
    public static final TippedArrowCustomComponent EMPTY = new TippedArrowCustomComponent(List.of());
    public static final Codec<TippedArrowCustomComponent> CODEC = PotionContents.CODEC.listOf()
            .xmap(TippedArrowCustomComponent::new, TippedArrowCustomComponent::potionContents);
    public static final StreamCodec<RegistryFriendlyByteBuf, TippedArrowCustomComponent> STREAM_CODEC = PotionContents.STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(TippedArrowCustomComponent::new, TippedArrowCustomComponent::potionContents);

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        for (PotionContents potion : potionContents) {
            String name = potion.potion().map(holder -> holder.value().name()).or(potion::customName).orElse("empty").replace('_', ' ');
            consumer.accept(Component.literal(Character.toUpperCase(name.charAt(0)) + name.substring(1)).withColor(potion.getColor()));
        }
    }

    public int getColor() {
        if (potionContents.isEmpty()) return -1;
        int r = 0, g = 0, b = 0;
        for (PotionContents potion : potionContents) {
            int color = potion.getColor();
            r += ARGB.red(color);
            g += ARGB.green(color);
            b += ARGB.blue(color);
        }
        int n = potionContents.size();
        return ARGB.color(255, r / n, g / n, b / n);
    }
}

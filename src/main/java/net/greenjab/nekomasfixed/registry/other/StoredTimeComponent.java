package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public record StoredTimeComponent(int time) {
    public static final Codec<StoredTimeComponent> CODEC =
            Codec.INT.xmap(StoredTimeComponent::new, StoredTimeComponent::time);

    public String formatted() {
        int hour = time / 1000;
        int min = ((time % 1000) * 60) / 1000;
        return (hour < 10 ? "0" : "") + hour + ":" + (min < 10 ? "0" : "") + min;
    }

    public Component tooltipLine() {
        return Component.translatable("component.nekomasfixed.storedtime", this.formatted())
                .withStyle(ChatFormatting.GRAY);
    }
}

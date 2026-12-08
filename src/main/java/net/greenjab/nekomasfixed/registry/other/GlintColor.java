package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ARGB;
import net.minecraft.util.ExtraCodecs;

import java.util.List;
import java.util.Optional;

public record GlintColor(List<Integer> colors, int cycleTicks, Component description, Optional<Identifier> texture) {
    public static final ResourceKey<Registry<GlintColor>> REGISTRY_KEY = ResourceKey.createRegistryKey(NekomasFixed.id("glint"));
    public static final Codec<GlintColor> CODEC = RecordCodecBuilder.create(i -> i.group(
            ExtraCodecs.nonEmptyList(ExtraCodecs.STRING_RGB_COLOR.listOf()).fieldOf("colors").forGetter(GlintColor::colors),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("cycle_ticks", 80).forGetter(GlintColor::cycleTicks),
            ComponentSerialization.CODEC.fieldOf("description").forGetter(GlintColor::description),
            Identifier.CODEC.optionalFieldOf("texture").forGetter(GlintColor::texture)
    ).apply(i, GlintColor::new));

    public static GlintColor resolve(HolderLookup.Provider registries, ResourceKey<GlintColor> key) {
        if (registries == null) return null;
        var lookup = registries.lookup(REGISTRY_KEY);
        if (lookup.isEmpty()) return null;
        var holder = lookup.get().get(key);
        return holder.isPresent() ? holder.get().value() : null;
    }

    public int colorAt(long timeMillis) {
        if (colors.size() == 1) {
            return colors.getFirst();
        }
        long cycleMillis = cycleTicks * 50L;
        long position = timeMillis % cycleMillis;
        int n = colors.size();
        int slots = Math.max(64, n * 8);
        int slot = (int) (position * slots / cycleMillis);
        float t = slot / (float) slots * n;
        int index = (int) t;
        float frac = t - index;
        int from = colors.get(index);
        int to = colors.get((index + 1) % n);
        return ARGB.srgbLerp(frac, from, to);
    }
}

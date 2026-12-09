package net.greenjab.nekomasfixed.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

// material null = fall back to the stack's trim material
public record EchoingKeyframe(boolean glowing, boolean hidden, @Nullable Holder<TrimMaterial> material) {
    public static final boolean DEFAULT_GLOWING = false;
    public static final boolean DEFAULT_HIDDEN = false;

    public static EchoingKeyframe build(List<EchoingLayer> echoingLayers, int index, RegistryAccess registries) {
        Boolean glowing = null;
        Boolean hidden = null;
        Holder<TrimMaterial> material = null;
        for (int i = index; i >= 0; i--) {
            EchoingLayer layer = echoingLayers.get(i);
            int nullCount = 0;
            if (glowing == null) {
                if (layer.glowing().isPresent()) glowing = layer.glowing().get();
                else nullCount++;
            }
            if (hidden == null) {
                if (layer.hidden().isPresent()) hidden = layer.hidden().get();
                else nullCount++;
            }
            if (material == null) {
                Optional<Holder<TrimMaterial>> resolved = layer.resolveMaterial(registries);
                if (resolved.isPresent()) material = resolved.get();
                else nullCount++;
            }
            if (nullCount == 0) return new EchoingKeyframe(glowing, hidden, material);
        }
        return new EchoingKeyframe(Boolean.TRUE.equals(glowing), Boolean.TRUE.equals(hidden), material);
    }

    public static EchoingKeyframe buildNext(EchoingKeyframe previous, List<EchoingLayer> echoingLayers, int nextIndex, RegistryAccess registries) {
        if (nextIndex >= echoingLayers.size()) {
            EchoingLayer layer = echoingLayers.get(0);
            return new EchoingKeyframe(layer.glowing().orElse(DEFAULT_GLOWING), layer.hidden().orElse(DEFAULT_HIDDEN),
                    layer.resolveMaterial(registries).orElse(null));
        }
        EchoingLayer nextLayer = echoingLayers.get(nextIndex);
        return new EchoingKeyframe(nextLayer.glowing().orElse(previous.glowing()), nextLayer.hidden().orElse(previous.hidden()),
                nextLayer.resolveMaterial(registries).orElse(previous.material()));
    }

    public static EchoingKeyframe buildLast(ItemStack item, ArmorTrim trim, RegistryAccess registries) {
        List<EchoingLayer> echoingLayers = EchoingLayer.read(item);
        if (!echoingLayers.isEmpty()) {
            EchoingKeyframe keyframe = build(echoingLayers, echoingLayers.size() - 1, registries);
            return keyframe.material == null ? keyframe.withMaterial(trim.material()) : keyframe;
        }
        return new EchoingKeyframe(DEFAULT_GLOWING, DEFAULT_HIDDEN, trim.material());
    }

    @Nullable
    public static KeyframePair buildKeyFrames(ItemStack item, ArmorTrim trim, long time, RegistryAccess registries) {
        CompoundTag root = item.getTagElement("nekomasfixed");
        Tag key = root == null ? null : root.get(EchoingLayer.KEY);
        if (key == null) return null;
        Cached cached = CACHE.getIfPresent(key);
        if (cached == null || cached.registries != registries) {
            List<EchoingLayer> echoingLayers = EchoingLayer.read(item);
            if (echoingLayers.isEmpty()) return null;
            int size = echoingLayers.size();
            KeyframePair[] pairs = new KeyframePair[size];
            for (int index = 0; index < size; index++) {
                EchoingKeyframe first = build(echoingLayers, index, registries);
                pairs[index] = new KeyframePair(first, buildNext(first, echoingLayers, index + 1, registries));
            }
            cached = new Cached(registries, size, pairs);
            CACHE.put(key, cached);
        }
        KeyframePair pair = cached.pairs[(int) (time % cached.size)];
        EchoingKeyframe first = pair.first();
        EchoingKeyframe second = pair.second();
        if (first.material == null) first = first.withMaterial(trim.material());
        if (second.material == null) second = second.withMaterial(trim.material());
        return new KeyframePair(first, second);
    }

    private record Cached(RegistryAccess registries, int size, KeyframePair[] pairs) {
    }

    private static final Cache<Tag, Cached> CACHE = CacheBuilder.newBuilder().weakKeys().maximumSize(512).build();

    public EchoingKeyframe withMaterial(Holder<TrimMaterial> material) {
        return new EchoingKeyframe(glowing, hidden, material);
    }

    public boolean sameMaterial(EchoingKeyframe other) {
        if (material == null || other.material == null) return material == other.material;
        return Objects.equals(material.unwrapKey(), other.material.unwrapKey());
    }

    public ArmorTrim toTrim(ArmorTrim base) {
        return new ArmorTrim(material == null ? base.material() : material, base.pattern());
    }

    public record KeyframePair(EchoingKeyframe first, EchoingKeyframe second) {
    }
}

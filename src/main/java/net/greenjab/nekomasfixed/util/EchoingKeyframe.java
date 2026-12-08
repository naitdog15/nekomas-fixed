package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record EchoingKeyframe(boolean glowing, boolean hidden, Holder<TrimMaterial> material) {
    public static final boolean DEFAULT_GLOWING = false;
    public static final boolean DEFAULT_HIDDEN = false;

    public static EchoingKeyframe build(List<EchoingLayer> echoingLayers, int index) {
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
                if (layer.material().isPresent()) material = layer.material().get();
                else nullCount++;
            }
            if (nullCount == 0) {
                return new EchoingKeyframe(glowing, hidden, material);
            }
        }
        return new EchoingKeyframe(Boolean.TRUE.equals(glowing), Boolean.TRUE.equals(hidden), material);
    }

    public static EchoingKeyframe buildNext(EchoingKeyframe previous, List<EchoingLayer> echoingLayers, int nextIndex) {
        if (nextIndex >= echoingLayers.size()) {
            EchoingLayer layer = echoingLayers.get(0);
            return new EchoingKeyframe(
                    layer.glowing().orElse(DEFAULT_GLOWING),
                    layer.hidden().orElse(DEFAULT_HIDDEN),
                    layer.material().orElse(null)
            );
        }
        EchoingLayer nextLayer = echoingLayers.get(nextIndex);
        return new EchoingKeyframe(
                nextLayer.glowing().orElse(previous.glowing()),
                nextLayer.hidden().orElse(previous.hidden()),
                nextLayer.material().orElse(previous.material())
        );
    }

    public static EchoingKeyframe buildLast(ItemStack item) {
        ArmorTrim trim = item.get(DataComponents.TRIM);
        List<EchoingLayer> echoingLayers = item.get(ComponentRegistry.ECHOING_LAYERS);
        if (echoingLayers != null && !echoingLayers.isEmpty()) {
            EchoingKeyframe keyframe = build(echoingLayers, echoingLayers.size() - 1);
            if (keyframe.material == null) {
                return new EchoingKeyframe(keyframe.glowing, keyframe.hidden, trim.material());
            }
            return keyframe;
        }
        return new EchoingKeyframe(DEFAULT_GLOWING, DEFAULT_HIDDEN, trim.material());
    }

    // the keyframe pair for the current time step, the material falls back to the stack's trim
    public static @Nullable KeyframePair buildKeyFrames(ItemStack item, long time) {
        List<EchoingLayer> echoingLayers = item.get(ComponentRegistry.ECHOING_LAYERS);
        ArmorTrim trim = item.get(DataComponents.TRIM);
        if (echoingLayers == null || echoingLayers.isEmpty() || trim == null) return null;
        int index = (int) (time % echoingLayers.size());

        EchoingKeyframe first = build(echoingLayers, index);
        EchoingKeyframe second = buildNext(first, echoingLayers, index + 1);
        if (first.material == null) first = new EchoingKeyframe(first.glowing, first.hidden, trim.material());
        if (second.material == null) second = new EchoingKeyframe(second.glowing, second.hidden, trim.material());
        return new KeyframePair(first, second);
    }

    public ArmorTrim toTrim(ArmorTrim base) {
        return new ArmorTrim(material, base.pattern());
    }

    public record KeyframePair(EchoingKeyframe first, EchoingKeyframe second) {
    }
}

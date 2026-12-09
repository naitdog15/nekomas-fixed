package net.greenjab.nekomasfixed.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record EchoingLayer(
        Optional<Boolean> glowing,
        Optional<Boolean> hidden,
        Optional<ResourceLocation> material
) {
    public static final int LIMIT = 8;
    public static final String KEY = "echoing_layers";
    public static final Component ECHOING_EFFECT_TEXT = Component.translatable("item.nekomasfixed.smithing_template.echoing_effect");
    private static final Component SMITHING_TEXT_GLOWING = Component.translatable("item.nekomasfixed.smithing_template.glowing");
    private static final Component SMITHING_TEXT_HIDDEN = Component.translatable("item.nekomasfixed.smithing_template.hidden");
    private static final Component GLOWING_TEXT = Component.translatable("echoing_effect.nekomasfixed.glowing");
    private static final Component HIDDEN_TEXT = Component.translatable("echoing_effect.nekomasfixed.hidden");

    public static final Codec<EchoingLayer> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            Codec.BOOL.optionalFieldOf("glowing").forGetter(EchoingLayer::glowing),
            Codec.BOOL.optionalFieldOf("hidden").forGetter(EchoingLayer::hidden),
            ResourceLocation.CODEC.optionalFieldOf("material").forGetter(EchoingLayer::material)
    ).apply(builder, EchoingLayer::new));
    public static final Codec<List<EchoingLayer>> LIST_CODEC = CODEC.listOf();

    public static EchoingLayer of(Optional<Boolean> glowing, Optional<Boolean> hidden, Optional<Holder<TrimMaterial>> material) {
        return new EchoingLayer(glowing, hidden, material.flatMap(Holder::unwrapKey).map(ResourceKey::location));
    }

    public static List<EchoingLayer> read(ItemStack stack) {
        return StackData.read(stack, KEY, LIST_CODEC, List.of());
    }

    public static void write(ItemStack stack, List<EchoingLayer> layers) {
        StackData.write(stack, KEY, LIST_CODEC, layers);
    }

    public static List<EchoingLayer> emptyList() {
        List<EchoingLayer> list = new ArrayList<>();
        list.add(new EchoingLayer(Optional.empty(), Optional.empty(), Optional.empty()));
        return list;
    }

    public Optional<Holder<TrimMaterial>> resolveMaterial(RegistryAccess registries) {
        return material.flatMap(id -> registries.registryOrThrow(Registries.TRIM_MATERIAL)
                .getHolder(ResourceKey.create(Registries.TRIM_MATERIAL, id))).map(h -> (Holder<TrimMaterial>) h);
    }

    private static void addNecessarySeparator(MutableComponent text, boolean lineStart, boolean value) {
        if (lineStart) {
            if (!value) text.append(Component.literal("- "));
        } else {
            text.append(Component.literal(value ? " + " : " - "));
        }
    }

    public static void appendTooltip(ItemStack stack, RegistryAccess registries, List<Component> tooltip) {
        Optional<ArmorTrim> armorTrim = ArmorTrim.getTrim(registries, stack);
        List<EchoingLayer> echoingLayers = read(stack);
        if (armorTrim.isEmpty() || echoingLayers.isEmpty()) return;

        Style color = armorTrim.get().material().value().description().getStyle();
        EchoingLayer first = echoingLayers.get(0);
        if (first.glowing.orElse(false)) {
            tooltip.add(CommonComponents.space().append(SMITHING_TEXT_GLOWING).withStyle(color));
        }
        if (first.hidden.orElse(false)) {
            tooltip.add(CommonComponents.space().append(SMITHING_TEXT_HIDDEN).withStyle(color));
        }

        if (echoingLayers.size() == 2) {
            tooltip.add(CommonComponents.space().append(ECHOING_EFFECT_TEXT).setStyle(color));
            MutableComponent description = echoingLayers.get(1).getDescription(registries);
            if (echoingLayers.get(1).material().isEmpty()) {
                description.setStyle(color);
            }
            tooltip.add(CommonComponents.space().append(CommonComponents.space()).append(description));
        } else if (echoingLayers.size() > 2) {
            tooltip.add(CommonComponents.space().append(ECHOING_EFFECT_TEXT).withStyle(ChatFormatting.GRAY));
            for (EchoingLayer layer : echoingLayers.subList(1, echoingLayers.size())) {
                tooltip.add(CommonComponents.space().append(CommonComponents.space()).append(layer.getDescription(registries)));
            }
        }
    }

    public MutableComponent getDescription(RegistryAccess registries) {
        MutableComponent description = Component.empty().withStyle(ChatFormatting.GRAY);
        boolean lineStart = true;
        Optional<Holder<TrimMaterial>> resolved = resolveMaterial(registries);
        if (resolved.isPresent()) {
            TrimMaterial trimMaterial = resolved.get().value();
            description.setStyle(trimMaterial.description().getStyle());
            description.append(Component.translatable("echoing_effect.nekomasfixed.material", trimMaterial.description()));
            lineStart = false;
        }
        if (glowing.isPresent()) {
            addNecessarySeparator(description, lineStart, glowing.get());
            description.append(GLOWING_TEXT);
            lineStart = false;
        }
        if (hidden.isPresent()) {
            addNecessarySeparator(description, lineStart, hidden.get());
            description.append(HIDDEN_TEXT);
        }
        return description;
    }
}

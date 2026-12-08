package net.greenjab.nekomasfixed.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public record EchoingLayer(
        Optional<Boolean> glowing,
        Optional<Boolean> hidden,
        Optional<Holder<TrimMaterial>> material
) {
    public static final int LIMIT = 8;
    public static final Component ECHOING_EFFECT_TEXT = Component.translatable("item.nekomasfixed.smithing_template.echoing_effect");
    private static final Component SMITHING_TEXT_GLOWING = Component.translatable("item.nekomasfixed.smithing_template.glowing");
    private static final Component SMITHING_TEXT_HIDDEN = Component.translatable("item.nekomasfixed.smithing_template.hidden");
    private static final Component GLOWING_TEXT = Component.translatable("echoing_effect.nekomasfixed.glowing");
    private static final Component HIDDEN_TEXT = Component.translatable("echoing_effect.nekomasfixed.hidden");

    public static final Codec<EchoingLayer> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            Codec.BOOL.optionalFieldOf("glowing").forGetter(EchoingLayer::glowing),
            Codec.BOOL.optionalFieldOf("hidden").forGetter(EchoingLayer::hidden),
            TrimMaterial.CODEC.optionalFieldOf("material").forGetter(EchoingLayer::material)
    ).apply(builder, EchoingLayer::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, EchoingLayer> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.optional(ByteBufCodecs.BOOL), EchoingLayer::glowing,
            ByteBufCodecs.optional(ByteBufCodecs.BOOL), EchoingLayer::hidden,
            ByteBufCodecs.optional(TrimMaterial.STREAM_CODEC), EchoingLayer::material,
            EchoingLayer::new
    );

    public static List<EchoingLayer> emptyList() {
        List<EchoingLayer> list = new ArrayList<>();
        list.add(new EchoingLayer(Optional.empty(), Optional.empty(), Optional.empty()));
        return list;
    }

    public static Component getTextForMaterial(TrimMaterial material) {
        return Component.translatable("echoing_effect.nekomasfixed.material", material.description());
    }

    private static void addNecessarySeparator(MutableComponent text, boolean lineStart, boolean value) {
        if (lineStart) {
            if (!value) text.append(Component.literal("- "));
        } else {
            text.append(Component.literal(value ? " + " : " - "));
        }
    }

    public static void appendTooltip(ItemStack stack, Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag) {
        ArmorTrim armorTrim = stack.get(DataComponents.TRIM);
        List<EchoingLayer> echoingLayers = stack.get(ComponentRegistry.ECHOING_LAYERS);
        if (armorTrim == null || echoingLayers == null || echoingLayers.isEmpty()) return;

        Style color = armorTrim.material().value().description().getStyle();
        EchoingLayer first = echoingLayers.get(0);
        if (first.glowing.orElse(false)) {
            tooltip.accept(CommonComponents.space().append(SMITHING_TEXT_GLOWING).withStyle(color));
        }
        if (first.hidden.orElse(false)) {
            tooltip.accept(CommonComponents.space().append(SMITHING_TEXT_HIDDEN).withStyle(color));
        }

        if (echoingLayers.size() == 2) {
            tooltip.accept(CommonComponents.space().append(ECHOING_EFFECT_TEXT).setStyle(color));
            MutableComponent description = (MutableComponent) echoingLayers.get(1).getDescription();
            if (echoingLayers.get(1).material().isEmpty()) {
                description.setStyle(color);
            }
            tooltip.accept(CommonComponents.space().append(CommonComponents.space()).append(description));
        } else if (echoingLayers.size() > 2) {
            tooltip.accept(CommonComponents.space().append(ECHOING_EFFECT_TEXT).withStyle(ChatFormatting.GRAY));
            for (EchoingLayer layer : echoingLayers.subList(1, echoingLayers.size())) {
                tooltip.accept(CommonComponents.space().append(CommonComponents.space()).append(layer.getDescription()));
            }
        }
    }

    public Component getDescription() {
        MutableComponent description = Component.empty().withStyle(ChatFormatting.GRAY);
        boolean lineStart = true;
        if (material.isPresent()) {
            TrimMaterial trimMaterial = material.get().value();
            description.setStyle(trimMaterial.description().getStyle());
            description.append(getTextForMaterial(trimMaterial));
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

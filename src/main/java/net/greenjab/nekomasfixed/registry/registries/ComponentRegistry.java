package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverContents;
import net.greenjab.nekomasfixed.registry.other.*;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import java.util.List;
import java.util.function.UnaryOperator;

public class ComponentRegistry {
    public static void registerComponents() {
        System.out.println("register Component");
    }

    public static final DataComponentType<AnimalComponent> ANIMAL = registerComponent(
            "animal", builder -> builder.persistent(AnimalComponent.CODEC).networkSynchronized(AnimalComponent.PACKET_CODEC).cacheEncoding());
    public static final DataComponentType<TermitesComponent> TERMITES = registerComponent(
            "termites", builder -> builder.persistent(TermitesComponent.CODEC).networkSynchronized(TermitesComponent.PACKET_CODEC).cacheEncoding());

    public static final DataComponentType<Integer> CLAM_STATE = registerComponent(
            "clam_state", builder -> builder.persistent(ExtraCodecs.intRange(0, 3)).networkSynchronized(ByteBufCodecs.INT));
    public static final DataComponentType<StoredTimeComponent> STORED_TIME = registerComponent("stored_time", builder -> builder.persistent(StoredTimeComponent.CODEC).networkSynchronized(StoredTimeComponent.PACKET_CODEC).cacheEncoding());

    public static final DataComponentType<ComboComponent> COMBO_MULTIPLIER = registerComponent(
            "combo_multiplier", builder -> builder.persistent(ComboComponent.CODEC).networkSynchronized(ComboComponent.PACKET_CODEC).cacheEncoding());
    public static final DataComponentType<QuiverContents> QUIVER_CONTENTS = registerComponent(
            "quiver_contents", builder -> builder.persistent(QuiverContents.CODEC).networkSynchronized(QuiverContents.STREAM_CODEC).cacheEncoding());
    public static final DataComponentType<TippedArrowCustomComponent> TIPPED_POTION_CONTENTS = registerComponent(
            "tipped_potion_contents", builder -> builder.persistent(TippedArrowCustomComponent.CODEC).networkSynchronized(TippedArrowCustomComponent.STREAM_CODEC).cacheEncoding());
    public static final DataComponentType<List<ItemStack>> SOUP_INGREDIENTS = ModRegistry.add(Registries.DATA_COMPONENT_TYPE, NekomasFixed.id("soup_ingredients"), DataComponentType.<List<ItemStack>>builder().persistent(ItemStack.CODEC.listOf()).networkSynchronized(ItemStack.STREAM_CODEC.apply(ByteBufCodecs.list())).build());
    public static final DataComponentType<ResourceKey<GlintColor>> PROVIDES_GLINT = registerComponent(
            "provides_glint", builder -> builder.persistent(ResourceKey.codec(GlintColor.REGISTRY_KEY)).networkSynchronized(ResourceKey.streamCodec(GlintColor.REGISTRY_KEY)).cacheEncoding());
    public static final DataComponentType<ArmorGlint> ARMOR_GLINT = registerComponent(
            "armor_glint", builder -> builder.persistent(ArmorGlint.CODEC).networkSynchronized(ArmorGlint.STREAM_CODEC).cacheEncoding());
    public static final DataComponentType<PotEngravingDecoration> POT_ENGRAVED_DECORATIONS = registerComponent(
            "pot_engraved_decorations", builder -> builder.persistent(PotEngravingDecoration.CODEC).networkSynchronized(PotEngravingDecoration.STREAM_CODEC).cacheEncoding());
    public static final DataComponentType<PotFaceDecoration> POT_FACE_BLOCK = registerComponent(
            "pot_face_block", builder -> builder.persistent(PotFaceDecoration.CODEC).networkSynchronized(PotFaceDecoration.STREAM_CODEC).cacheEncoding());
    public static final DataComponentType<net.greenjab.nekomasfixed.util.BannerEffects> BANNER_EFFECTS = ModRegistry.add(Registries.DATA_COMPONENT_TYPE, NekomasFixed.id("banner_effects"),
            DataComponentType.<net.greenjab.nekomasfixed.util.BannerEffects>builder().persistent(net.greenjab.nekomasfixed.util.BannerEffects.CODEC).networkSynchronized(net.greenjab.nekomasfixed.util.BannerEffects.PACKET_CODEC).cacheEncoding().build());
    public static final List<Boolean> DEFAULT_SHERD_GLOW_OVERRIDES = List.of(false, false, false, false);
    public static final DataComponentType<List<Boolean>> SHERD_GLOW_OVERRIDES = ModRegistry.add(Registries.DATA_COMPONENT_TYPE, NekomasFixed.id("sherd_glow_overrides"),
            DataComponentType.<List<Boolean>>builder().persistent(com.mojang.serialization.Codec.BOOL.listOf()).networkSynchronized(ByteBufCodecs.BOOL.apply(ByteBufCodecs.list())).cacheEncoding().build());
    public static final DataComponentType<List<net.greenjab.nekomasfixed.util.EchoingLayer>> ECHOING_LAYERS = ModRegistry.add(Registries.DATA_COMPONENT_TYPE, NekomasFixed.id("echoing_layers"),
            DataComponentType.<List<net.greenjab.nekomasfixed.util.EchoingLayer>>builder()
                    .persistent(net.greenjab.nekomasfixed.util.EchoingLayer.CODEC.listOf(1, net.greenjab.nekomasfixed.util.EchoingLayer.LIMIT))
                    .networkSynchronized(net.greenjab.nekomasfixed.util.EchoingLayer.PACKET_CODEC.apply(ByteBufCodecs.list())).cacheEncoding().build());
    private static <T> DataComponentType<T> registerComponent(String id, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return ModRegistry.add(Registries.DATA_COMPONENT_TYPE, Identifier.parse(id), builderOperator.apply(DataComponentType.builder()).build());}
}

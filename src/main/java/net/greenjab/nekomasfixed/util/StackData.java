package net.greenjab.nekomasfixed.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.greenjab.nekomasfixed.registry.other.AnimalComponent;
import net.greenjab.nekomasfixed.registry.other.ComboComponent;
import net.greenjab.nekomasfixed.registry.other.StoredTimeComponent;
import net.greenjab.nekomasfixed.registry.other.TermitesComponent;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StackData {
    private StackData() {
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("nekomasfixed");

    private static final String ROOT = "nekomasfixed";

    public static final String KEY_STORED_TIME = "stored_time";
    public static final String KEY_COMBO_MULTIPLIER = "combo_multiplier";
    public static final String KEY_CLAM_STATE = "clam_state";
    public static final String KEY_ANIMAL = "animal";
    public static final String KEY_TERMITES = "termites";
    public static final String KEY_ARMOR_GLINT = "armor_glint";
    public static final String KEY_QUIVER = "quiver";
    public static final String KEY_TIPPED_POTIONS = "tipped_potions";

    private static final Codec<Integer> CLAM_STATE_CODEC = ExtraCodecs.intRange(0, 3);

    private static final Codec<List<ItemStack>> STACK_LIST_CODEC = CompoundTag.CODEC.listOf().xmap(
            tags -> {
                List<ItemStack> out = new ArrayList<>();
                for (CompoundTag tag : tags) {
                    ItemStack stack = ItemStack.of(tag);
                    if (!stack.isEmpty()) out.add(stack);
                }
                return out;
            },
            stacks -> {
                List<CompoundTag> out = new ArrayList<>();
                for (ItemStack stack : stacks) out.add(stack.save(new CompoundTag()));
                return out;
            });

    private static final Codec<List<String>> NAME_LIST_CODEC = Codec.STRING.listOf();


    public static boolean contains(ItemStack stack, String key) {
        CompoundTag root = stack.getTagElement(ROOT);
        return root != null && root.contains(key);
    }

    public static <T> T read(ItemStack stack, String key, Codec<T> codec, T fallback) {
        CompoundTag root = stack.getTagElement(ROOT);
        if (root == null || !root.contains(key)) {
            return fallback;
        }
        return codec.parse(NbtOps.INSTANCE, root.get(key))
                .resultOrPartial(error -> LOGGER.error("nekomasfixed: malformed stack NBT under '{}/{}': {}", ROOT, key, error))
                .orElse(fallback);
    }

    public static <T> boolean write(ItemStack stack, String key, Codec<T> codec, T value) {
        DataResult<Tag> encoded = codec.encodeStart(NbtOps.INSTANCE, value);
        Optional<Tag> tag = encoded.result();
        if (tag.isEmpty()) {
            LOGGER.error("nekomasfixed: failed to encode stack NBT under '{}/{}': {}", ROOT, key,
                    encoded.error().map(DataResult.PartialResult::message).orElse("unknown error"));
            remove(stack, key);
            return false;
        }
        stack.getOrCreateTagElement(ROOT).put(key, tag.get());
        return true;
    }

    public static <T> boolean writeOrRemove(ItemStack stack, String key, Codec<T> codec, T value, T defaultValue) {
        if (Objects.equals(value, defaultValue)) {
            remove(stack, key);
            return true;
        }
        return write(stack, key, codec, value);
    }

    public static void remove(ItemStack stack, String key) {
        CompoundTag root = stack.getTagElement(ROOT);
        if (root == null) {
            return;
        }
        root.remove(key);
        if (root.isEmpty()) {
            stack.removeTagKey(ROOT);
        }
    }


    public static StoredTimeComponent readStoredTime(ItemStack stack) {
        return read(stack, KEY_STORED_TIME, StoredTimeComponent.CODEC, new StoredTimeComponent(0));
    }

    public static boolean writeStoredTime(ItemStack stack, StoredTimeComponent value) {
        return writeOrRemove(stack, KEY_STORED_TIME, StoredTimeComponent.CODEC, value, new StoredTimeComponent(0));
    }

    public static ComboComponent readCombo(ItemStack stack) {
        return read(stack, KEY_COMBO_MULTIPLIER, ComboComponent.CODEC, new ComboComponent(0));
    }

    public static boolean writeCombo(ItemStack stack, ComboComponent value) {
        return writeOrRemove(stack, KEY_COMBO_MULTIPLIER, ComboComponent.CODEC, value, new ComboComponent(0));
    }

    public static int readClamState(ItemStack stack) {
        return read(stack, KEY_CLAM_STATE, CLAM_STATE_CODEC, 0);
    }

    public static boolean writeClamState(ItemStack stack, int value) {
        return writeOrRemove(stack, KEY_CLAM_STATE, CLAM_STATE_CODEC, value, 0);
    }

    public static AnimalComponent readAnimal(ItemStack stack) {
        return read(stack, KEY_ANIMAL, AnimalComponent.CODEC, AnimalComponent.DEFAULT);
    }

    public static boolean writeAnimal(ItemStack stack, AnimalComponent value) {
        return writeOrRemove(stack, KEY_ANIMAL, AnimalComponent.CODEC, value, AnimalComponent.DEFAULT);
    }

    public static TermitesComponent readTermites(ItemStack stack) {
        return read(stack, KEY_TERMITES, TermitesComponent.CODEC, TermitesComponent.DEFAULT);
    }

    public static boolean writeTermites(ItemStack stack, TermitesComponent value) {
        return writeOrRemove(stack, KEY_TERMITES, TermitesComponent.CODEC, value, TermitesComponent.DEFAULT);
    }

    public static List<ItemStack> readQuiver(ItemStack stack) {
        return read(stack, KEY_QUIVER, STACK_LIST_CODEC, List.of());
    }

    public static boolean writeQuiver(ItemStack stack, List<ItemStack> value) {
        return writeOrRemove(stack, KEY_QUIVER, STACK_LIST_CODEC, value, List.of());
    }

    public static List<Potion> readTippedPotions(ItemStack stack) {
        List<Potion> out = new ArrayList<>();
        for (String name : read(stack, KEY_TIPPED_POTIONS, NAME_LIST_CODEC, List.of())) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            if (id != null && BuiltInRegistries.POTION.containsKey(id)) out.add(BuiltInRegistries.POTION.get(id));
        }
        return out;
    }

    public static boolean writeTippedPotions(ItemStack stack, List<Potion> value) {
        List<String> names = new ArrayList<>();
        for (Potion potion : value) names.add(BuiltInRegistries.POTION.getKey(potion).toString());
        return writeOrRemove(stack, KEY_TIPPED_POTIONS, NAME_LIST_CODEC, names, List.of());
    }
}

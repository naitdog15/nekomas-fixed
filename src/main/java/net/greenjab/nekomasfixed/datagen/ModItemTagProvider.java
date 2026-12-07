package net.greenjab.nekomasfixed.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends IntrinsicHolderTagsProvider<Item> {
    @SuppressWarnings("deprecation")
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, Registries.ITEM, completableFuture, item -> item.builtInRegistryHolder().key());
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {

    }
}

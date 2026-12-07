package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.datagen.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public class NekomasFixedDataGenerator {
	public static void gather(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

		generator.addProvider(event.includeClient(), new ModModelProvider(output));
		generator.addProvider(event.includeServer(), new ModItemTagProvider(output, lookup));
		generator.addProvider(event.includeServer(), new ModBlockTagProvider(output, lookup, event.getExistingFileHelper()));
		generator.addProvider(event.includeServer(), new ModRecipeProvider(output, lookup));
		generator.addProvider(event.includeServer(), new ModLootTableProvider(output, lookup));
		generator.addProvider(event.includeServer(), new ModAdvancementProvider(output, lookup));
	}
}

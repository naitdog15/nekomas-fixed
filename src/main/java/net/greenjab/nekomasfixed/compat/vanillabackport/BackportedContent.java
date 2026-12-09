package net.greenjab.nekomasfixed.compat.vanillabackport;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class BackportedContent {

    private static final String NAMESPACE = "minecraft";

    public static final RegistryObject<Item> OPEN_EYEBLOSSOM = item("open_eyeblossom");
    public static final RegistryObject<Item> CLOSED_EYEBLOSSOM = item("closed_eyeblossom");
    public static final RegistryObject<Block> PALE_OAK_LOG = block("pale_oak_log");
    public static final RegistryObject<Block> STRIPPED_PALE_OAK_LOG = block("stripped_pale_oak_log");
    public static final RegistryObject<Item> COPPER_NUGGET = item("copper_nugget");
    public static final RegistryObject<Item> RESIN_CLUMP = item("resin_clump");
    public static final RegistryObject<Item> IRON_SPEAR = item("iron_spear");

    public static final RegistryObject<EntityType<?>> HAPPY_GHAST = entityType("happy_ghast");

    private BackportedContent() {
    }

    private static RegistryObject<Item> item(String path) {
        return RegistryObject.create(ResourceLocation.fromNamespaceAndPath(NAMESPACE, path),
                ForgeRegistries.Keys.ITEMS, NekomasFixed.NAMESPACE);
    }

    private static RegistryObject<Block> block(String path) {
        return RegistryObject.create(ResourceLocation.fromNamespaceAndPath(NAMESPACE, path),
                ForgeRegistries.Keys.BLOCKS, NekomasFixed.NAMESPACE);
    }

    private static RegistryObject<EntityType<?>> entityType(String path) {
        return RegistryObject.create(ResourceLocation.fromNamespaceAndPath(NAMESPACE, path),
                ForgeRegistries.Keys.ENTITY_TYPES, NekomasFixed.NAMESPACE);
    }
}

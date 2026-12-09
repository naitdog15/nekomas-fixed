package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.util.AllDyes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.EnumMap;

/** Slabs and stairs for the extra wool/concrete colours and for every spotted wool colour. */
public class ColoredSlabStairsRegistry {
    private static final AllDyes[] EXTRA = {AllDyes.AMBER, AllDyes.AQUA, AllDyes.INDIGO, AllDyes.MAROON};

    public static final EnumMap<AllDyes, RegistryObject<Block>> WOOL_SLABS = new EnumMap<>(AllDyes.class);
    public static final EnumMap<AllDyes, RegistryObject<Block>> WOOL_STAIRS = new EnumMap<>(AllDyes.class);
    public static final EnumMap<AllDyes, RegistryObject<Block>> CONCRETE_SLABS = new EnumMap<>(AllDyes.class);
    public static final EnumMap<AllDyes, RegistryObject<Block>> CONCRETE_STAIRS = new EnumMap<>(AllDyes.class);
    public static final EnumMap<AllDyes, RegistryObject<Block>> SPOTTED_WOOL_SLABS = new EnumMap<>(AllDyes.class);
    public static final EnumMap<AllDyes, RegistryObject<Block>> SPOTTED_WOOL_STAIRS = new EnumMap<>(AllDyes.class);

    static {
        for (AllDyes dye : EXTRA) {
            register(dye, "wool", WOOL_SLABS, WOOL_STAIRS);
            register(dye, "concrete", CONCRETE_SLABS, CONCRETE_STAIRS);
        }
        for (AllDyes dye : AllDyes.values()) {
            register(dye, "spotted_wool", SPOTTED_WOOL_SLABS, SPOTTED_WOOL_STAIRS);
        }
    }

    /** Call once from the mod constructor before the DeferredRegisters are attached to the bus. */
    public static void init() {}

    private static void register(AllDyes dye, String suffix, EnumMap<AllDyes, RegistryObject<Block>> slabs, EnumMap<AllDyes, RegistryObject<Block>> stairs) {
        String baseId = dye.getSerializedName() + "_" + suffix;
        slabs.put(dye, registerBlock(baseId + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(base(baseId)))));
        stairs.put(dye, registerBlock(baseId + "_stairs", () -> new StairBlock(base(baseId).defaultBlockState(), BlockBehaviour.Properties.copy(base(baseId)))));
    }

    private static Block base(String id) {
        return ForgeRegistries.BLOCKS.getValue(NekomasFixed.id(id));
    }

    private static RegistryObject<Block> registerBlock(String id, java.util.function.Supplier<Block> factory) {
        RegistryObject<Block> block = BlockRegistry.BLOCKS.register(id, factory);
        ItemRegistry.ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static void setFlammable() {
        FireBlock fire = (FireBlock) Blocks.FIRE;
        for (EnumMap<AllDyes, RegistryObject<Block>> map : java.util.List.of(WOOL_SLABS, WOOL_STAIRS, SPOTTED_WOOL_SLABS, SPOTTED_WOOL_STAIRS)) {
            map.values().forEach(b -> fire.setFlammable(b.get(), 30, 60));
        }
    }

    public static void addWoolToTab(CreativeModeTab.Output entries) {
        add(entries, WOOL_SLABS, WOOL_STAIRS);
    }
    public static void addConcreteToTab(CreativeModeTab.Output entries) {
        add(entries, CONCRETE_SLABS, CONCRETE_STAIRS);
    }
    public static void addSpottedWoolToTab(CreativeModeTab.Output entries) {
        add(entries, SPOTTED_WOOL_SLABS, SPOTTED_WOOL_STAIRS);
    }
    private static void add(CreativeModeTab.Output entries, EnumMap<AllDyes, RegistryObject<Block>> slabs, EnumMap<AllDyes, RegistryObject<Block>> stairs) {
        slabs.values().forEach(b -> entries.accept(b.get()));
        stairs.values().forEach(b -> entries.accept(b.get()));
    }

    public static Block woolSlab(AllDyes dye) { return get(WOOL_SLABS, dye); }
    public static Block woolStairs(AllDyes dye) { return get(WOOL_STAIRS, dye); }
    public static Block concreteSlab(AllDyes dye) { return get(CONCRETE_SLABS, dye); }
    public static Block concreteStairs(AllDyes dye) { return get(CONCRETE_STAIRS, dye); }
    public static Block spottedWoolSlab(AllDyes dye) { return get(SPOTTED_WOOL_SLABS, dye); }
    public static Block spottedWoolStairs(AllDyes dye) { return get(SPOTTED_WOOL_STAIRS, dye); }
    private static Block get(EnumMap<AllDyes, RegistryObject<Block>> map, AllDyes dye) {
        RegistryObject<Block> b = map.get(dye);
        return b == null ? null : b.get();
    }
}

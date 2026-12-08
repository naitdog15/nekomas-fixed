package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.entity.*;
import net.greenjab.nekomasfixed.registry.block.entity.TermitehiveBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.registries.Registries;

import java.util.Set;


public class BlockEntityTypeRegistry {

    public static final BlockEntityType<ClamBlockEntity> CLAM_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("clam"),
            create(ClamBlockEntity::new, BlockRegistry.CLAM, BlockRegistry.CLAM_BLUE, BlockRegistry.CLAM_PINK, BlockRegistry.CLAM_PURPLE));

    public static final BlockEntityType<NautilusBlockEntity> NAUTILUS_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("nautilus"),
            create(NautilusBlockEntity::new, BlockRegistry.NAUTILUS_BLOCK, BlockRegistry.ZOMBIE_NAUTILUS_BLOCK, BlockRegistry.CORAL_NAUTILUS_BLOCK));

    public static final BlockEntityType<ClockBlockEntity> CLOCK_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("clock"),
            create(ClockBlockEntity::new, BlockRegistry.CLOCK, BlockRegistry.WALL_CLOCK));

    public static final BlockEntityType<EndermanHeadBlockEntity> ENDERMAN_HEAD_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("enderman_head"),
            create(EndermanHeadBlockEntity::new, BlockRegistry.ENDERMAN_HEAD, BlockRegistry.WALL_ENDERMAN_HEAD));

    public static final BlockEntityType<KilnBlockEntity> KILN_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("kiln"),
            create(KilnBlockEntity::new, BlockRegistry.KILN));

    public static final BlockEntityType<TermitehiveBlockEntity> TERMITE_HIVE_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("termite_hive"),
            create(TermitehiveBlockEntity::new, BlockRegistry.TERMITE_HIVE));

    public static final BlockEntityType<CorruptedBeaconBlockEntity> CORRUPTED_BEACON_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("corrupted_beacon"),
            create(CorruptedBeaconBlockEntity::new, BlockRegistry.CORRUPTED_BEACON));

    public static final BlockEntityType<GoatHornBlockEntity> GOAT_HORN_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("goat_horn"),
            create(GoatHornBlockEntity::new, BlockRegistry.GOAT_HORN));

    public static final BlockEntityType<SoupCauldronBlockEntity> SOUP_CAULDRON_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("soup_cauldron"),
            create(SoupCauldronBlockEntity::new, BlockRegistry.SOUP_CAULDRON));

    public static final BlockEntityType<HollowLogBlockEntity> HOLLOW_LOG_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("hollow_log"),
            create(HollowLogBlockEntity::new,
                    BlockRegistry.HOLLOW_OAK_LOG,
                    BlockRegistry.HOLLOW_SPRUCE_LOG,
                    BlockRegistry.HOLLOW_BIRCH_LOG,
                    BlockRegistry.HOLLOW_JUNGLE_LOG,
                    BlockRegistry.HOLLOW_ACACIA_LOG,
                    BlockRegistry.HOLLOW_DARK_OAK_LOG,
                    BlockRegistry.HOLLOW_MANGROVE_LOG,
                    BlockRegistry.HOLLOW_CHERRY_LOG,
                    BlockRegistry.HOLLOW_PALE_OAK_LOG,
                    BlockRegistry.HOLLOW_BAMBOO_BLOCK,
                    BlockRegistry.HOLLOW_CRIMSON_STEM,
                    BlockRegistry.HOLLOW_WARPED_STEM,
                    BlockRegistry.HOLLOW_BAOBAB_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_OAK_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_SPRUCE_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_BIRCH_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_JUNGLE_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_ACACIA_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_DARK_OAK_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_MANGROVE_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_CHERRY_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_PALE_OAK_LOG,
                    BlockRegistry.STRIPPED_HOLLOW_BAMBOO_BLOCK,
                    BlockRegistry.STRIPPED_HOLLOW_CRIMSON_STEM,
                    BlockRegistry.STRIPPED_HOLLOW_WARPED_STEM,
                    BlockRegistry.STRIPPED_HOLLOW_BAOBAB_LOG
            ));

    public static final BlockEntityType<StackedCakeBlockEntity> STACKED_CAKE_BLOCK_ENTITY =
            ModRegistry.add(
                    Registries.BLOCK_ENTITY_TYPE,
                    NekomasFixed.id("cake"),
                    create(
                            StackedCakeBlockEntity::new,
                            BlockRegistry.SWEETBERRY_CAKE,
                            BlockRegistry.PAN_CAKE,
                            BlockRegistry.GLOWBERRY_CAKE,
                            BlockRegistry.APPLE_CAKE,
                            BlockRegistry.VANILLA_CAKE,
                            BlockRegistry.COOKIE_CAKE,
                            BlockRegistry.CHOCOLATE_CAKE,
                            BlockRegistry.BEETROOT_CAKE
                    )
            );


    public static final BlockEntityType<TerracottaDecoratedPotBlockEntity> TERRACOTTA_DECORATED_POT_BLOCK_ENTITY = ModRegistry.add(Registries.BLOCK_ENTITY_TYPE, NekomasFixed.id("terracotta_decorated_pot"),
            create(TerracottaDecoratedPotBlockEntity::new, BlockRegistry.TERRACOTTA_DECORATED_POT));

    private static <T extends BlockEntity> BlockEntityType<T> create(BlockEntityType.BlockEntitySupplier<? extends T> factory, Block... blocks) {
        return new BlockEntityType<>(factory, Set.of(blocks));
    }

    public static void registerBlockEntityType() {
        System.out.println("register BlockEntityType");
    }


}

package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.entity.*;
import net.greenjab.nekomasfixed.registry.entity.Moobloom.MoobloomEntity;
import net.greenjab.nekomasfixed.registry.entity.WildFire.FireBombEntity;
import net.greenjab.nekomasfixed.registry.entity.WildFire.WildfireEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class EntityTypeRegistry {
    private static final Map<EntityType<?>, Identifier> IDS = new HashMap<>();

    public static final EntityType<FakeBoatEntity> FAKE_BOAT = register(
            "fake_boat", EntityType.Builder.of(FakeBoatEntity::new, MobCategory.MISC)
                    .noLootTable().sized(1.65f, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    public static final EntityType<BigBoatEntity> BIG_ACACIA_BOAT = bigBoatFactory("big_acacia_boat", () -> ItemRegistry.BIG_ACACIA_BOAT);
    public static final EntityType<BigBoatEntity> BIG_BAMBOO_BOAT = bigBoatFactory("big_bamboo_boat", () -> ItemRegistry.BIG_BAMBOO_BOAT);
    public static final EntityType<BigBoatEntity> BIG_BIRCH_BOAT = bigBoatFactory("big_birch_boat", () -> ItemRegistry.BIG_BIRCH_BOAT);
    public static final EntityType<BigBoatEntity> BIG_CHERRY_BOAT = bigBoatFactory("big_cherry_boat", () -> ItemRegistry.BIG_CHERRY_BOAT);
    public static final EntityType<BigBoatEntity> BIG_DARK_OAK_BOAT = bigBoatFactory("big_dark_oak_boat", () -> ItemRegistry.BIG_DARK_OAK_BOAT);
    public static final EntityType<BigBoatEntity> BIG_JUNGLE_BOAT = bigBoatFactory("big_jungle_boat", () -> ItemRegistry.BIG_JUNGLE_BOAT);
    public static final EntityType<BigBoatEntity> BIG_MANGROVE_BOAT = bigBoatFactory("big_mangrove_boat", () -> ItemRegistry.BIG_MANGROVE_BOAT);
    public static final EntityType<BigBoatEntity> BIG_OAK_BOAT = bigBoatFactory("big_oak_boat", () -> ItemRegistry.BIG_OAK_BOAT);
    public static final EntityType<BigBoatEntity> BIG_PALE_OAK_BOAT = bigBoatFactory("big_pale_oak_boat", () -> ItemRegistry.BIG_PALE_OAK_BOAT);
    public static final EntityType<BigBoatEntity> BIG_SPRUCE_BOAT = bigBoatFactory("big_spruce_boat", () -> ItemRegistry.BIG_SPRUCE_BOAT);
    public static final EntityType<BigBoatEntity> BIG_BAOBAB_BOAT = bigBoatFactory("big_baobab_boat", () -> ItemRegistry.BIG_BAOBAB_BOAT);

    public static final EntityType<HugeBoatEntity> HUGE_ACACIA_BOAT = hugeBoatFactory("huge_acacia_boat", () -> ItemRegistry.HUGE_ACACIA_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_BAMBOO_BOAT = hugeBoatFactory("huge_bamboo_boat", () -> ItemRegistry.HUGE_BAMBOO_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_BIRCH_BOAT = hugeBoatFactory("huge_birch_boat", () -> ItemRegistry.HUGE_BIRCH_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_CHERRY_BOAT = hugeBoatFactory("huge_cherry_boat", () -> ItemRegistry.HUGE_CHERRY_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_DARK_OAK_BOAT = hugeBoatFactory("huge_dark_oak_boat", () -> ItemRegistry.HUGE_DARK_OAK_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_JUNGLE_BOAT = hugeBoatFactory("huge_jungle_boat", () -> ItemRegistry.HUGE_JUNGLE_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_MANGROVE_BOAT = hugeBoatFactory("huge_mangrove_boat", () -> ItemRegistry.HUGE_MANGROVE_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_OAK_BOAT = hugeBoatFactory("huge_oak_boat", () -> ItemRegistry.HUGE_OAK_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_PALE_OAK_BOAT = hugeBoatFactory("huge_pale_oak_boat", () -> ItemRegistry.HUGE_PALE_OAK_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_SPRUCE_BOAT = hugeBoatFactory("huge_spruce_boat", () -> ItemRegistry.HUGE_SPRUCE_BOAT);
    public static final EntityType<HugeBoatEntity> HUGE_BAOBAB_BOAT = hugeBoatFactory("huge_baobab_boat", () -> ItemRegistry.HUGE_BAOBAB_BOAT);

    public static final EntityType<Boat> BAOBAB_BOAT = register("baobab_boat",
            EntityType.Builder.of(getBoatFactory(() -> ItemRegistry.BAOBAB_BOAT), MobCategory.MISC)
                    .noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    public static final EntityType<ChestBoat> BAOBAB_CHEST_BOAT = register("baobab_chest_boat",
            EntityType.Builder.of(getChestBoatFactory(() -> ItemRegistry.BAOBAB_CHEST_BOAT), MobCategory.MISC)
                    .noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));

    public static List<EntityType<BigBoatEntity>> bigBoats = List.of(BIG_ACACIA_BOAT, BIG_BAMBOO_BOAT, BIG_BIRCH_BOAT, BIG_CHERRY_BOAT, BIG_DARK_OAK_BOAT, BIG_JUNGLE_BOAT, BIG_MANGROVE_BOAT, BIG_OAK_BOAT, BIG_PALE_OAK_BOAT, BIG_SPRUCE_BOAT, BIG_BAOBAB_BOAT);
    public static List<EntityType<HugeBoatEntity>> hugeBoats = List.of(HUGE_ACACIA_BOAT, HUGE_BAMBOO_BOAT, HUGE_BIRCH_BOAT, HUGE_CHERRY_BOAT, HUGE_DARK_OAK_BOAT, HUGE_JUNGLE_BOAT, HUGE_MANGROVE_BOAT, HUGE_OAK_BOAT, HUGE_PALE_OAK_BOAT, HUGE_SPRUCE_BOAT, HUGE_BAOBAB_BOAT);
    public static List<EntityType<? extends AbstractBoat>> boats = List.of(EntityType.ACACIA_BOAT, EntityType.BAMBOO_RAFT, EntityType.BIRCH_BOAT, EntityType.CHERRY_BOAT, EntityType.DARK_OAK_BOAT, EntityType.JUNGLE_BOAT, EntityType.MANGROVE_BOAT, EntityType.OAK_BOAT, EntityType.PALE_OAK_BOAT, EntityType.SPRUCE_BOAT, BAOBAB_BOAT);


    public static final EntityType<TargetDummyEntity> TARGET_DUMMY = register("target_dummy",
            EntityType.Builder.of(TargetDummyEntity::new, MobCategory.MISC).sized(0.5F, 1.975F).eyeHeight(1.7775F).clientTrackingRange(10));

    public static final EntityType<ClearItemFrameEntity> CLEAR_ITEM_FRAME = register("clear_item_frame",
            EntityType.Builder.<ClearItemFrameEntity>of(ClearItemFrameEntity::new, MobCategory.MISC)
                    .noLootTable().sized(0.5F, 0.5F).eyeHeight(0.0F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE));

    public static final EntityType<SpearEntity> SPEAR = register("spear",
            EntityType.Builder.of(SpearEntity::new, MobCategory.MISC)
                    .noLootTable().sized(0.6f, 0.6F).eyeHeight(0.3F).clientTrackingRange(10));

    public static final EntityType<WildfireTridentEntity> WILDFIRE_TRIDENT = register("wildfire_trident",
            EntityType.Builder.<WildfireTridentEntity>of(WildfireTridentEntity::new, MobCategory.MISC)
                    .noLootTable().sized(0.5F, 0.5F).eyeHeight(0.13F).clientTrackingRange(4).updateInterval(20));

    public static final EntityType<SlingshotProjectileEntity> SLINGSHOT_PROJECTILE = register("slingshot_projectile",
            EntityType.Builder.<SlingshotProjectileEntity>of(SlingshotProjectileEntity::new, MobCategory.MISC)
                    .noLootTable().sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10));

    public static final EntityType<CustomArrow> CUSTOM_ARROW = register("custom_arrow",
            EntityType.Builder.<CustomArrow>of(CustomArrow::new, MobCategory.MISC)
                    .noLootTable().sized(0.5F, 0.5F).eyeHeight(0.13F).clientTrackingRange(4).updateInterval(20));

    public static final EntityType<FireBombEntity> FIRE_BOMB = register("fire_bomb",
            EntityType.Builder.<FireBombEntity>of(FireBombEntity::new, MobCategory.MISC)
                    .noLootTable().sized(0.25F, 0.25F) .clientTrackingRange(4).updateInterval(10));

    public static final EntityType<SlownessSnowballEntity> SLOWNESS_SNOWBALL = register("slowness_snowball",
            EntityType.Builder.<SlownessSnowballEntity>of(SlownessSnowballEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10));

    public static final EntityType<WildfireEntity> WILDFIRE = register("wildfire",
            EntityType.Builder.of(WildfireEntity::new, MobCategory.MONSTER).fireImmune().sized(0.75F, 1.975F).clientTrackingRange(8).notInPeaceful());

    public static final EntityType<TermiteEntity> TERMITE = register("termite",
            EntityType.Builder.of(TermiteEntity::new, MobCategory.CREATURE).sized(0.5f, 0.5f));

    public static final ResourceKey<PoiType> TERMITE_HIVE_POI = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, NekomasFixed.id("termite_hive"));
    @SuppressWarnings("unused")
    public static final PoiType TERMITE_HIVE_POI_TYPE = ModRegistry.add(Registries.POINT_OF_INTEREST_TYPE, TERMITE_HIVE_POI,
            new PoiType(Set.copyOf(BlockRegistry.TERMITE_HIVE.getStateDefinition().getPossibleStates()), 0, 1));

    public static final EntityType<MoobloomEntity> MOOBLOOM = register("moobloom",
            EntityType.Builder.of(MoobloomEntity::new, MobCategory.AMBIENT).sized(0.9F, 1.4F).eyeHeight(1.3F).passengerAttachments(1.36875F).clientTrackingRange(10));

    public static final EntityType<SuspiciousSpiderEntity> SUSPICIOUS_SPIDER = register("suspicious_spider",
            EntityType.Builder.of(SuspiciousSpiderEntity::new, MobCategory.MONSTER).sized(1f, 1f).notInPeaceful());

    public static final EntityType<DerelictEntity> DERELICT = register("derelict",
            EntityType.Builder.of(DerelictEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).notInPeaceful());

    public static final EntityType<RimeEntity> RIME = register("rime",
            EntityType.Builder.of(RimeEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).notInPeaceful());

    public static final EntityType<DrenchedEntity> DRENCHED = register("drenched",
            EntityType.Builder.of(DrenchedEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.99f).notInPeaceful());



    private static <T extends Entity> EntityType<T> register(String id, EntityType.Builder<T> type) {
        return register(keyOf(id), type);
    }
    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> type) {
        EntityType<T> entityType = type.build(key);
        IDS.put(entityType, key.identifier());
        return ModRegistry.add(Registries.ENTITY_TYPE, key, entityType);
    }
    public static Identifier idOf(EntityType<?> type) {
        return IDS.get(type);
    }
    private static ResourceKey<EntityType<?>> keyOf(String id) {
        return ResourceKey.create(Registries.ENTITY_TYPE, NekomasFixed.id(id));
    }

    private static EntityType<BigBoatEntity> bigBoatFactory(String id, Supplier<Item> item) {
        return register(id, EntityType.Builder.of(getBigBoatFactory(item), MobCategory.MISC)
                        .noLootTable().sized(1.9f, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    }
    private static EntityType.EntityFactory<BigBoatEntity> getBigBoatFactory(Supplier<Item> itemSupplier) {
        return (type, world) -> new BigBoatEntity(type, world, itemSupplier);
    }

    private static EntityType<HugeBoatEntity> hugeBoatFactory(String id, Supplier<Item> item) {
        return register(id, EntityType.Builder.of(getHugeBoatFactory(item), MobCategory.MISC)
                        .noLootTable().sized(2.6f, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    }
    private static EntityType.EntityFactory<HugeBoatEntity> getHugeBoatFactory(Supplier<Item> itemSupplier) {
        return (type, world) -> new HugeBoatEntity(type, world, itemSupplier);
    }
    private static EntityType.EntityFactory<Boat> getBoatFactory(Supplier<Item> itemSupplier) {
        return (type, world) -> new Boat(type, world, itemSupplier);
    }
    private static EntityType.EntityFactory<ChestBoat> getChestBoatFactory(Supplier<Item> itemSupplier) {
        return (type, world) -> new ChestBoat(type, world, itemSupplier);
    }

    public static void registerEntityType() {
        System.out.println("register EntityType");
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        {
            event.put(TARGET_DUMMY, TargetDummyEntity.createTargetDummyAttributes().build());
            event.put(WILDFIRE, WildfireEntity.createWildfireAttributes().build());
            event.put(TERMITE, TermiteEntity.createAttributes().build());
            event.put(MOOBLOOM, MoobloomEntity.createAttributes().build());
            event.put(SUSPICIOUS_SPIDER, SuspiciousSpiderEntity.createSuspiciousSpiderAttributes().build());
            event.put(DERELICT, Zombie.createAttributes().build());
            event.put(RIME, Zombie.createAttributes().build());
            event.put(DRENCHED, DrenchedEntity.createDrenchedAttributes().build());
        }
    }

    public static void init() {}
}

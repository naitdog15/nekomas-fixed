package net.greenjab.nekomasfixed.registry.entity.Moobloom;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.greenjab.nekomasfixed.compat.vanillabackport.BackportedContent;
import net.greenjab.nekomasfixed.config.NekomasFixedConfig;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class MoobloomVariants {
    public static final MoobloomVariants ANCIENT = new MoobloomVariants("ancient", 1, Items.TORCHFLOWER.getDefaultInstance(), MobEffects.NIGHT_VISION);
    public static final MoobloomVariants AQUA = new MoobloomVariants("aqua", 1, Items.BLUE_ORCHID.getDefaultInstance(), MobEffects.SATURATION);
    public static final MoobloomVariants BLACK = new MoobloomVariants("black", 1, Items.WITHER_ROSE.getDefaultInstance(), MobEffects.WITHER);
    public static final MoobloomVariants BLUE = new MoobloomVariants("blue", 1, Items.CORNFLOWER.getDefaultInstance(), MobEffects.JUMP);
    public static final MoobloomVariants GRAY = new MoobloomVariants("gray", 1, Items.LILY_OF_THE_VALLEY.getDefaultInstance(), MobEffects.POISON);
    public static final MoobloomVariants ORANGE = new MoobloomVariants("orange", 1, Items.ORANGE_TULIP.getDefaultInstance(), MobEffects.WEAKNESS);
    public static final MoobloomVariants PINK = new MoobloomVariants("pink", 1, Items.PINK_TULIP.getDefaultInstance(), MobEffects.WEAKNESS);
    public static final MoobloomVariants PURPLE = new MoobloomVariants("purple", 1, Items.ALLIUM.getDefaultInstance(), MobEffects.FIRE_RESISTANCE);
    public static final MoobloomVariants RED_1 = new MoobloomVariants("red", 1, Items.RED_TULIP.getDefaultInstance(), MobEffects.WEAKNESS);
    public static final MoobloomVariants RED_2 = new MoobloomVariants("red", 2, Items.POPPY.getDefaultInstance(), MobEffects.DAMAGE_BOOST);
    public static final MoobloomVariants WHITE_1 = new MoobloomVariants("white", 1, Items.AZURE_BLUET.getDefaultInstance(), MobEffects.BLINDNESS);
    public static final MoobloomVariants WHITE_2 = new MoobloomVariants("white", 2, Items.WHITE_TULIP.getDefaultInstance(), MobEffects.WEAKNESS);
    public static final MoobloomVariants WHITE_3 = new MoobloomVariants("white", 3, Items.OXEYE_DAISY.getDefaultInstance(), MobEffects.REGENERATION);
    public static final MoobloomVariants YELLOW = new MoobloomVariants("yellow", 1, Items.DANDELION.getDefaultInstance(), MobEffects.SATURATION);

    private static final String OPEN_EYEBLOSSOM_VARIANT = "gray_cow_2";

    private static MoobloomVariants grayOpenEyeblossom;
    private static boolean grayOpenEyeblossomResolved;
    private static List<MoobloomVariants> values;

    public final String path;
    public final ItemStack flower;
    public final MobEffect effect;
    public final int effectDuration;

    MoobloomVariants(String path, int variant, ItemStack flower, MobEffect effect){
        this.path = path.concat("_cow_").concat(Integer.toString(variant));
        this.flower = flower;
        this.effect = effect;
        this.effectDuration = 20 * 15;
    }

    private static List<MoobloomVariants> values() {
        if (values == null) {
            List<MoobloomVariants> built = new ArrayList<>(List.of(
                    ANCIENT, AQUA, BLACK, BLUE, GRAY, ORANGE, PINK, PURPLE,
                    RED_1, RED_2, WHITE_1, WHITE_2, WHITE_3, YELLOW));
            MoobloomVariants openEyeblossom = resolveGrayOpenEyeblossom();
            if (openEyeblossom != null) {
                built.add(openEyeblossom);
            }
            values = List.copyOf(built);
        }
        return values;
    }

    private static MoobloomVariants resolveGrayOpenEyeblossom() {
        if (!grayOpenEyeblossomResolved) {
            if (BackportedContent.OPEN_EYEBLOSSOM.isPresent() && NekomasFixedConfig.EYEBLOSSOM_MOOBLOOM.get()) {
                grayOpenEyeblossom = new MoobloomVariants("gray", 2,
                        new ItemStack(BackportedContent.OPEN_EYEBLOSSOM.get()), MobEffects.SATURATION);
            }
            grayOpenEyeblossomResolved = true;
        }
        return grayOpenEyeblossom;
    }

    public static String textureFor(String variant) {
        return OPEN_EYEBLOSSOM_VARIANT.equals(variant) ? GRAY.path : variant;
    }

    public static MoobloomVariants getRandomVariant(){
        List<MoobloomVariants> variants = values();
        int randInt = new Random().nextInt(0, variants.size());
        while (variants.get(randInt).flower.is(Items.WITHER_ROSE) ||
                variants.get(randInt).flower.is(Items.TORCHFLOWER) ||
                variants.get(randInt) == grayOpenEyeblossom)
            randInt = new Random().nextInt(0, variants.size());
        return variants.get(randInt);
    }

    public static MoobloomVariants fromPath(String path) {
        for (MoobloomVariants variant : values()) {
            if (variant.path.equals(path)) return variant;
        }
        return ANCIENT;
    }

    public static MoobloomVariants fromFlower(Item flower) {
        for (MoobloomVariants variant : values()) {
            if (variant.flower.is(flower)) return variant;
        }
        return ANCIENT;
    }
}

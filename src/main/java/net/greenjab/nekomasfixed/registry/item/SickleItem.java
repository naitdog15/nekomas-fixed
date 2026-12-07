package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;

public class SickleItem extends Item {

    public static final float SPEED = -2.4F;

    public SickleItem(Item.Properties settings) {
        super(settings);
    }


    public InteractionResult use(Level world, Player user, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!user.getItemInHand(InteractionHand.MAIN_HAND).is(ModTags.SICKLES))  return InteractionResult.PASS;
        if (user.getAttackStrengthScale(0)<0.5) return InteractionResult.PASS;
        user.getCooldowns().addCooldown(user.getItemInHand(hand), 12);
        if (user.attackStrengthTicker>5) user.attackStrengthTicker = 5;
        return InteractionResult.SUCCESS;
    }

    public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity entity, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!user.getItemInHand(InteractionHand.MAIN_HAND).is(ModTags.SICKLES))  return InteractionResult.PASS;
        if (user.getAttackStrengthScale(0)<0.5) return InteractionResult.PASS;
        if (user.getCooldowns().getCooldownPercent(user.getItemInHand(hand), 0)>0) return InteractionResult.PASS;
        user.getCooldowns().addCooldown(stack, 12);
        if (user.attackStrengthTicker>5) user.attackStrengthTicker = 5;
        if (user.level().isClientSide()) return InteractionResult.SUCCESS;

        int tt = user.attackStrengthTicker;

        swapHands(user);
        user.detectEquipmentUpdates();

        user.attackStrengthTicker =1000;
        user.attack(entity);

        swapHands(user);

        user.attackStrengthTicker =tt;
        return InteractionResult.SUCCESS;
    }

    private static void swapHands(Player user) {
        ItemStack itemStack = user.getItemInHand(InteractionHand.OFF_HAND);
        user.setItemInHand(InteractionHand.OFF_HAND, user.getItemInHand(InteractionHand.MAIN_HAND));
        user.setItemInHand(InteractionHand.MAIN_HAND, itemStack);
    }

}

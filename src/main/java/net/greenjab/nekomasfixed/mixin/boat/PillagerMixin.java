package net.greenjab.nekomasfixed.mixin.boat;

import net.greenjab.nekomasfixed.network.ServerFlags;
import net.greenjab.nekomasfixed.compat.vanillabackport.BackportedContent;
import net.greenjab.nekomasfixed.registry.entity.ai.SpearMeleeGoal;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Pillager.class)
public class PillagerMixin {

    // inner class ctor has a hidden outer param, so constant not arg
    @ModifyConstant(method = "registerGoals", constant = @Constant(floatValue = 10.0f))
    private float shootFurther(float distance) {
        return 15;
    }

    @ModifyArg(method = "registerGoals", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/goal/RangedCrossbowAttackGoal;<init>(Lnet/minecraft/world/entity/monster/Monster;DF)V"), index = 2)
    private float shootFurther2(float distance) {
        return 12;
    }

    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void addSpearGoal(CallbackInfo ci) {
        Pillager pillager = (Pillager)(Object)this;
        pillager.goalSelector.addGoal(4, new SpearMeleeGoal(pillager, 1.0));
    }

    @Inject(method = "populateDefaultEquipmentSlots", at = @At("HEAD"), cancellable = true)
    protected void initSpearEquipment(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci) {
        Pillager pillager = (Pillager)(Object)this;
        if (ServerFlags.spearInteractions() && BackportedContent.IRON_SPEAR.isPresent()
                && random.nextInt(20) == 0) {
            pillager.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(BackportedContent.IRON_SPEAR.get()));
        } else {
            pillager.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
        }
        ci.cancel();
    }
}

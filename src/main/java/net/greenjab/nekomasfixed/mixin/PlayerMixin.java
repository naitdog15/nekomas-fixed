package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.network.ServerFlags;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.compat.CompatMods;
import net.greenjab.nekomasfixed.registry.item.FlowerCrownItem;
import net.greenjab.nekomasfixed.registry.item.SickleItem;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverDraw;
import net.greenjab.nekomasfixed.registry.other.ComboComponent;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.config.NekomasFixedConfig;
import net.greenjab.nekomasfixed.util.ModData;
import net.greenjab.nekomasfixed.util.ModTags;
import net.greenjab.nekomasfixed.util.StackData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(Player.class)
public class PlayerMixin {

    @Unique
    private void checkForEdibles(Player PE){
        if (PE.level().getRandom().nextInt(15*20) > 0) return;
        Random random = new Random();
        Container inventory = PE.getInventory();
        int i = random.nextInt(inventory.getContainerSize());
        ItemStack food = inventory.getItem(i);
        if (!food.isEmpty() && food.is(ModTags.FOOD_ITEMS)) {
            food.shrink(1);
            ItemStack rotten = new ItemStack(Items.ROTTEN_FLESH, 1);
            if (!PE.getInventory().add(rotten.copy())) {
                PE.drop(rotten, false);
            }
        }
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;turtleHelmetTick()V"))
    private void customTickLogics(CallbackInfo ci) {
        Player PE = (Player)(Object)this;

        if (!PE.level().isClientSide() && ServerFlags.turtleArmourAbilities() && PE.onGround() && !PE.isInWater()) {
            if (PE.getItemBySlot(EquipmentSlot.FEET).is(ItemRegistry.TURTLE_BOOTS.get())) {
                PE.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DOLPHINS_GRACE, 200, 0, false, false, true));
            }
        }
        if (!PE.level().isClientSide()) {
            if (PE.level().getBiome(PE.blockPosition()).is(BiomeTags.IS_NETHER)) {
                if (!PE.isCreative()&&!PE.isSpectator() && NekomasFixedConfig.NETHER_FOOD_ROTTING.get()){
                    this.checkForEdibles(PE);
                }
            }
            if (!PE.level().isClientSide() && ModData.combos.containsKey(PE.getUUID())){
                int comboTimer = ModData.combos.get(PE.getUUID())-1;
                if (comboTimer<=0) ModData.combos.remove(PE.getUUID());
                else ModData.combos.put(PE.getUUID(), comboTimer);
            }
        }
    }

    // quiver arrows only when nothing is held
    @Inject(method = "getProjectile", at = @At("HEAD"), cancellable = true)
    private void quiverProjectile(ItemStack weapon, CallbackInfoReturnable<ItemStack> cir) {
        Player PE = (Player)(Object)this;
        ItemStack drawn = QuiverDraw.tryDraw(PE, weapon);
        if (!drawn.isEmpty()) {
            cir.setReturnValue(net.minecraftforge.common.ForgeHooks.getProjectile(PE, weapon, drawn));
        }
    }

    @ModifyExpressionValue(method = "getDigSpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;onGround()Z"))
    private boolean turtleLeggingsMining(boolean original) {
        Player PE = (Player)(Object)this;
        if (ServerFlags.turtleArmourAbilities() && PE.isEyeInFluid(FluidTags.WATER)) {
            if (PE.getItemBySlot(EquipmentSlot.LEGS).is(ItemRegistry.TURTLE_LEGGINGS.get())) {
               return true;
            }
        }
        return original;
    }

    @WrapOperation(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private boolean preventFeatherDamage(Entity target, DamageSource source, float damage, Operation<Boolean> original) {
        Player PE = (Player)(Object)this;

        if (ServerFlags.featherKnockback() && PE.getMainHandItem().is(Items.FEATHER)) {
            if (target instanceof LivingEntity livingTarget) {
                livingTarget.knockback(
                        0.4,
                        net.minecraft.util.Mth.sin(PE.getYRot() * ((float)Math.PI / 180F)),
                        (-net.minecraft.util.Mth.cos(PE.getYRot() * ((float)Math.PI / 180F)))
                );
                return true;
            }
        }

        if (target instanceof LivingEntity livingTarget
                && livingTarget.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof FlowerCrownItem crown
                && PE.getRandom().nextFloat() < 0.5F) {
            livingTarget.addEffect(new MobEffectInstance(crown.variant.effect, 100, 0, false, true, true));
        }

        return original.call(target, source, damage);
    }

    @WrapOperation(method = "interactOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;interact(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult allowOffhandAttack(Entity instance, Player player, InteractionHand hand, Operation<InteractionResult> original) {
        if (ServerFlags.offhandAttack() && player.getItemInHand(InteractionHand.MAIN_HAND).is(ModTags.SICKLES) && player.getItemInHand(InteractionHand.OFF_HAND).is(ModTags.SICKLES)) return InteractionResult.PASS;
        return original.call(instance, player, hand);
    }

    @Inject(method = "getAttackStrengthScale", at = @At("HEAD"), cancellable = true)
    private void offHandDamage(float adjustTicks, CallbackInfoReturnable<Float> cir){
        Player player = (Player)(Object)this;
        if (ServerFlags.offhandAttack() && player.getItemInHand(InteractionHand.MAIN_HAND).is(ModTags.SICKLES) && player.getItemInHand(InteractionHand.OFF_HAND).is(ModTags.SICKLES)) cir.setReturnValue(1f);
    }

    // the combo map is shared, so only the server clears it
    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;scalesWithDifficulty()Z"))
    private void cancelCombo(DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
        Player PE = (Player)(Object)this;
        if (PE.level().isClientSide()) return;
        ModData.combos.remove(PE.getUUID());
    }

    // owner is Player here, not LivingEntity
    @ModifyExpressionValue(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getAttributeValue(Lnet/minecraft/world/entity/ai/attributes/Attribute;)D", ordinal = 0))
    private double comboDamage(double original){
        if (!ServerFlags.sickleCombo()) return original;
        Player player = (Player)(Object)this;
        ItemStack attackingItemStack = player.getMainHandItem();
        ComboComponent combo = StackData.read(attackingItemStack, StackData.KEY_COMBO_MULTIPLIER,
                ComboComponent.CODEC,
                attackingItemStack.getItem() instanceof SickleItem sickle
                        ? new ComboComponent(sickle.comboMultiplier())
                        : new ComboComponent(0));
        if (combo.multiplier() != 0) {
            int comboTimer = ModData.combos.getOrDefault(player.getUUID(), 0);
            int comboSec = ceilDiv(comboTimer, 30);
            int multiplier = combo.multiplier();

            if (!player.level().isClientSide()) ModData.combos.put(player.getUUID(), Math.min((comboSec+1)*30, 10*30));

            return original + original * comboSec * multiplier * 0.01;
        }
        return original;
    }

    @Unique
    private static int ceilDiv(int x, int y) {
        final int q = x / y;
        if ((x ^ y) >= 0 && (q * y != x)) {
            return q + 1;
        }
        return q;
    }

    // 0.00123f is LivingEntityMixin's "fully absorbed" sentinel
    @ModifyVariable(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;removeEntitiesOnShoulder()V"), ordinal = 0, argsOnly = true)
    private float turtleHelmetMaceBlock(float damage, @Local(argsOnly = true) DamageSource source) {
        Player PE = (Player)(Object)this;
        if (NekomasFixedConfig.MACE_INTERACTIONS.get()
                && PE.getItemBySlot(EquipmentSlot.HEAD).is(ModTags.TURTLE_HELMETS)
                && isMaceSmash(source)) {
            PE.getItemBySlot(EquipmentSlot.HEAD).hurtAndBreak((int) damage, PE,
                    holder -> holder.broadcastBreakEvent(EquipmentSlot.HEAD));
            return 0.00123f;
        }
        return damage;
    }

    @WrapOperation(method = "turtleHelmetTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private boolean turtleHelmetTags(ItemStack stack, Item item, Operation<Boolean> original) {
        return stack.is(ModTags.TURTLE_HELMETS);
    }

    // no mace damage source, so a smash is a mace in hand plus a drop; false when the mace mod is absent
    @Unique
    private static boolean isMaceSmash(DamageSource source) {
        if (!(source.getDirectEntity() instanceof LivingEntity attacker) || attacker.fallDistance <= 1.5F) {
            return false;
        }
        ResourceLocation weapon = ForgeRegistries.ITEMS.getKey(attacker.getMainHandItem().getItem());
        return weapon != null
                && weapon.getNamespace().equals(CompatMods.NEW_TRIALS)
                && weapon.getPath().equals("mace");
    }
}

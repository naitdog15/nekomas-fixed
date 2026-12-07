package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.network.ServerFlags;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.compat.CompatMods;
import net.greenjab.nekomasfixed.config.NekomasFixedConfig;
import net.greenjab.nekomasfixed.mixin.accessor.ThrownTridentAccessor;
import net.greenjab.nekomasfixed.registry.entity.WildfireTrident;
import net.greenjab.nekomasfixed.registry.item.WildfireShieldItem;
import net.greenjab.nekomasfixed.registry.registries.EffectRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow
    public abstract void stopRiding();

    // anchored on the isSleeping() check near the top of hurt(), before anything acts on the damage
    @ModifyVariable(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isSleeping()Z"), ordinal = 0, argsOnly = true)
    private float turtleChestplateBlock(float damage, @Local(argsOnly = true) DamageSource source) {
        if (damage == 0.00123f || damage == 0.001845f) return damage;
        LivingEntity LE = (LivingEntity)(Object)this;
        if (NekomasFixedConfig.MACE_INTERACTIONS.get()
                && LE.getItemBySlot(EquipmentSlot.HEAD).is(ModTags.TURTLE_HELMETS)
                && isMaceSmash(source)) {
            LE.getItemBySlot(EquipmentSlot.HEAD).hurtAndBreak((int) damage, LE,
                    holder -> holder.broadcastBreakEvent(EquipmentSlot.HEAD));
            return 0.00123f;
        }
        if (ServerFlags.turtleArmourAbilities() && LE.getItemBySlot(EquipmentSlot.CHEST).is(ItemRegistry.TURTLE_CHESTPLATE.get())) {
            Vec3 vec3d = source.getSourcePosition();
            double d;
            if (vec3d != null) {
                // calculateViewVector is protected
                Vec3 vec3d2 = Vec3.directionFromRotation(0.0F, LE.getYHeadRot());
                Vec3 vec3d3 = vec3d.subtract(LE.position());
                vec3d3 = new Vec3(vec3d3.x, 0.0, vec3d3.z).normalize();
                d = Math.acos(vec3d3.dot(vec3d2));
            } else {
                d = 0;
            }

            float f = getReductionAmount(LE, damage, d);
            if (f > 0.0F && source.getDirectEntity() instanceof LivingEntity) {
                LE.getItemBySlot(EquipmentSlot.CHEST).hurtAndBreak((f == damage ? 3 : 1), LE, holder -> holder.broadcastBreakEvent(EquipmentSlot.CHEST));
            }
            if (damage - f <= 0) return 0.00123f;
            return damage - f;
        }

        return damage;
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

    @WrapOperation(method = "travel", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getFluidFallingAdjustedMovement(DZLnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;"
    ))
    private Vec3 noFallInWaterWithTurtleBoots(LivingEntity instance, double baseGravity, boolean isFalling, Vec3 movement,
                                              Operation<Vec3> original) {
        if (ServerFlags.turtleArmourAbilities() && instance.isUnderWater()&&instance.getItemBySlot(EquipmentSlot.FEET).is(ItemRegistry.TURTLE_BOOTS.get())) baseGravity = 0.0;
        return original.call(instance, baseGravity, isFalling, movement);
    }

    @Inject(method = "actuallyHurt", at = @At("HEAD"))
    private void applySpicyFireAspect(DamageSource source, float amount, CallbackInfo ci) {
        if (source.getEntity() instanceof LivingEntity attacker) {
            MobEffectInstance spicy = attacker.getEffect(EffectRegistry.SPICY.get());
            if (spicy != null) {
                ((LivingEntity) (Object) this).setSecondsOnFire(4 * (spicy.getAmplifier() + 1));
            }
        }
    }

    @Inject(method = "blockUsingShield", at = @At("HEAD"))
    private void onShieldHit(LivingEntity attacker, CallbackInfo ci) {
        LivingEntity defender = (LivingEntity)(Object)this;
        ItemStack activeItem = defender.getUseItem();

        if (activeItem.getItem() instanceof WildfireShieldItem) {
            if (defender instanceof Player player) {
                if (player.getHealth() <= 6.0f) {
                    attacker.setSecondsOnFire(3);
                    attacker.knockback(1.0,
                            player.getX() - attacker.getX(),
                            player.getZ() - attacker.getZ());
                } else {
                    attacker.setSecondsOnFire(1);
                }
            }

        }
    }

    // 0.00123f is the "fully absorbed" sentinel, 0.001845f on hard
    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isDamageSourceBlocked(Lnet/minecraft/world/damagesource/DamageSource;)Z"), cancellable = true)
    private void cancel0Damage(DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
        if (damage == 0.00123f || damage == 0.001845f) cir.setReturnValue(true);
    }

    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V", shift = At.Shift.AFTER))
    private void leechingEnchant(DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
        if (!NekomasFixedConfig.LEECHING_ENCHANTMENT.get()) return;
        if (source.getEntity() instanceof Player PE && source.getDirectEntity() == PE) {
            int i = NekomasFixed.enchantLevel(PE.getMainHandItem(), "leeching");
            if (i != 0) PE.heal((i * 0.0125f + 0.0125f) * damage);
        }
    }

    // after isSleeping(), so hits that never land do not dismount
    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isSleeping()Z"))
    private void dismountEnchant(DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
        if (!NekomasFixedConfig.DISMOUNT_ENCHANTMENT.get()) return;
        LivingEntity entity = (LivingEntity)(Object)this;
        if (!(source.getEntity() instanceof Player PE)) return;
        Entity direct = source.getDirectEntity();
        ItemStack weapon;
        if (direct == PE) {
            weapon = PE.getMainHandItem();
        } else if (direct instanceof ThrownTrident thrownTrident) {
            ThrownTridentAccessor accessor = (ThrownTridentAccessor) thrownTrident;
            weapon = accessor.getTridentItem();
        } else if (direct instanceof WildfireTrident wildfireTrident) {
            weapon = wildfireTrident.getWeaponItem();
        } else {
            return;
        }
        int i = NekomasFixed.enchantLevel(weapon, "dismount");
        if(!weapon.isEmpty() && i==1){
            this.stopRiding();
            entity.getPassengers().forEach(Entity::stopRiding);
        }
    }

    @Unique
    public float getReductionAmount(LivingEntity LE, float damage, double angle) {
        if (angle > (float) (Math.PI / 180.0) * 90f) {
            if (LE instanceof Player player && !player.isShiftKeyDown()) return damage/2f;
            return damage;
        } else {
            return 0.0F;
        }
    }
}

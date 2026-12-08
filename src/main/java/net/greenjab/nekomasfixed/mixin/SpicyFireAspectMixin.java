package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.registries.EffectRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class SpicyFireAspectMixin {

    @Inject(method = "actuallyHurt", at = @At("HEAD"))
    private void spicyFireAspect(ServerLevel level, DamageSource source, float amount, CallbackInfo ci) {
        if (source.getEntity() instanceof LivingEntity attacker) {
            MobEffectInstance spicy = attacker.getEffect(EffectRegistry.SPICY);
            if (spicy != null) ((LivingEntity) (Object) this).igniteForSeconds(4 * (spicy.getAmplifier() + 1));
        }
    }
}

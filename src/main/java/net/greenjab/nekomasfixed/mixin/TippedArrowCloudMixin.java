package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.other.TippedArrowCustomComponent;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.alchemy.PotionContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
public abstract class TippedArrowCloudMixin {

    @Inject(method = "doPostHurtEffects", at = @At("HEAD"))
    private void customTippedCloudOnHit(LivingEntity target, CallbackInfo ci) {
        spawnCustomClouds(target.getX(), target.getY(), target.getZ());
    }

    @Inject(method = "setInGround", at = @At("HEAD"))
    private void customTippedCloudInGround(boolean inGround, CallbackInfo ci) {
        if (!inGround) return;
        AbstractArrow self = (AbstractArrow) (Object) this;
        spawnCustomClouds(self.getX(), self.getY(), self.getZ());
    }

    @Unique
    private void spawnCustomClouds(double x, double y, double z) {
        if (!((Object) this instanceof Arrow arrow) || arrow.level().isClientSide() || arrow.getTags().contains("areaEffect")) return;
        TippedArrowCustomComponent custom = arrow.getPickupItemStackOrigin().get(ComponentRegistry.TIPPED_POTION_CONTENTS);
        if (custom == null) return;
        for (PotionContents contents : custom.potionContents()) {
            AreaEffectCloud cloud = new AreaEffectCloud(arrow.level(), x, y, z);
            cloud.setRadius(2.0F);
            cloud.setRadiusOnUse(0.0F);
            cloud.setDuration(100);
            cloud.setWaitTime(5);
            cloud.setPotionContents(contents);
            cloud.setRadiusPerTick(-cloud.getRadius() / (float) cloud.getDuration());
            arrow.level().addFreshEntity(cloud);
            arrow.addTag("areaEffect");
        }
    }
}

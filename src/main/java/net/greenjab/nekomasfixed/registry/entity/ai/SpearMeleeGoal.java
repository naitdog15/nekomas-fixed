package net.greenjab.nekomasfixed.registry.entity.ai;

import net.greenjab.nekomasfixed.network.ServerFlags;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

// melee goal that only runs while a spear is held, so crossbow users keep the ranged goal
public class SpearMeleeGoal extends MeleeAttackGoal {
    private final PathfinderMob holder;

    public SpearMeleeGoal(PathfinderMob mob, double speed) {
        super(mob, speed, false);
        this.holder = mob;
    }

    private boolean holdingSpear() {
        return ServerFlags.spearInteractions() && this.holder.getMainHandItem().is(ModTags.SPEARS);
    }

    @Override
    public boolean canUse() {
        return holdingSpear() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return holdingSpear() && super.canContinueToUse();
    }
}

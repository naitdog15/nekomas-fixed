package net.greenjab.nekomasfixed.registry.entity.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.animal.feline.Ocelot;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;

public class AvoidTrustingOcelotGoal extends AvoidEntityGoal<Ocelot> {
    public AvoidTrustingOcelotGoal(PathfinderMob mob) {
        super(mob, Ocelot.class, target -> target instanceof Ocelot ocelot && ocelot.isTrusting(), 8.0F, 1.0D, 1.3D, livingEntity -> true);
    }

    @Override
    public boolean canUse() {
        return this.mob.getRandom().nextInt(reducedTickDelay(10)) == 0 && super.canUse();
    }

    public static boolean onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return false;
        if (event.getEntity() instanceof Monster monster && !(monster instanceof Creeper)
                && monster.goalSelector.getAvailableGoals().stream().noneMatch(wrapped -> wrapped.getGoal() instanceof AvoidTrustingOcelotGoal)) {
            monster.goalSelector.addGoal(1, new AvoidTrustingOcelotGoal(monster));
        }
        return false;
    }
}

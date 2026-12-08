package net.greenjab.nekomasfixed.registry.entity;

import io.netty.buffer.ByteBuf;
import net.greenjab.nekomasfixed.registry.block.entity.TermitehiveBlockEntity;
import net.greenjab.nekomasfixed.registry.block.enums.HollowLogType;
import net.greenjab.nekomasfixed.registry.registries.CustomTrackedDataHandlerRegistry;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ByIdMap;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.function.IntFunction;

public class TermiteEntity extends PathfinderMob {
    public final AnimationState swipeAnimationState = new AnimationState();
    private static final EntityDataAccessor<TermiteEntity.State> STATE;
    private int swipeTicks;
    private int hollowCooldown;
    private @Nullable BlockPos homePos;

    public TermiteEntity(EntityType<? extends PathfinderMob> entityType, Level world) {
        super(entityType, world);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new AvoidFireGoal());
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.6, false));
        this.goalSelector.addGoal(3, new ReturnToHiveGoal());
        this.goalSelector.addGoal(4, new HollowLogGoal());
        this.goalSelector.addGoal(5, new WanderGoal());
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STATE, State.IDLING);
    }

    public static AttributeSupplier.Builder createAttributes(){
        return Mob.createMobAttributes()
                .add(Attributes.ATTACK_DAMAGE, 2d)
                .add(Attributes.ATTACK_SPEED, 1.6d)
                .add(Attributes.ATTACK_KNOCKBACK, 0.2d)
                .add(Attributes.MOVEMENT_SPEED, 0.4d)
                .add(Attributes.SAFE_FALL_DISTANCE, 2d)
                .add(Attributes.STEP_HEIGHT, 1d);
    }

    @Override
    public boolean doHurtTarget(ServerLevel world, Entity target) {
        this.swipeTicks = 20;
        this.setState(State.SWIPING);
        return super.doHurtTarget(world, target);
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    private void setState(State state) {
        this.entityData.set(STATE, state);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
        if (STATE.equals(data)) {
            if (this.entityData.get(STATE) == State.SWIPING) {
                this.swipeAnimationState.start(this.tickCount);
            } else {
                this.swipeAnimationState.stop();
            }
        }
        super.onSyncedDataUpdated(data);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            if (this.entityData.get(STATE) == State.SWIPING && --this.swipeTicks <= 0) {
                this.setState(State.IDLING);
            }
            if (this.hollowCooldown > 0) {
                this.hollowCooldown--;
            }
            if (this.tickCount % 20 == 0 && !this.isHomeValid()) {
                this.homePos = null;
            }
        }
    }

    @Override
    public void addAdditionalSaveData(ValueOutput view) {
        super.addAdditionalSaveData(view);
        view.storeNullable("hive_pos", BlockPos.CODEC, this.homePos);
    }

    @Override
    public void readAdditionalSaveData(ValueInput view) {
        super.readAdditionalSaveData(view);
        this.setHomePos(view.read("hive_pos", BlockPos.CODEC).orElse(null));
    }

    public void setHomePos(@Nullable BlockPos pos) {
        this.homePos = pos;
    }

    private boolean isHomeValid() {
        return this.homePos != null && this.homePos.closerToCenterThan(this.position(), 32) && this.getHive(this.homePos) != null;
    }

    private boolean wantsToGoHome() {
        return this.getTarget() == null && (!this.level().isBrightOutside() || this.level().isRainingAt(this.blockPosition()));
    }

    private @Nullable TermitehiveBlockEntity getHive(@Nullable BlockPos pos) {
        return pos != null && this.level().getBlockEntity(pos) instanceof TermitehiveBlockEntity hive ? hive : null;
    }

    private boolean hasSpace(@Nullable BlockPos pos) {
        TermitehiveBlockEntity hive = this.getHive(pos);
        return hive != null && !hive.isFullOfTermites() && !hive.isFireNearby();
    }

    private @Nullable BlockPos findNearbyFire() {
        BlockPos pos = this.blockPosition();
        for (BlockPos check : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
            if (this.level().getBlockState(check).is(BlockTags.FIRE)) {
                return check.immutable();
            }
        }
        return null;
    }

    static {
        STATE = SynchedEntityData.defineId(TermiteEntity.class, CustomTrackedDataHandlerRegistry.TERMITE_STATE);
    }

    private class AvoidFireGoal extends Goal {
        private Vec3 escape;

        AvoidFireGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            BlockPos fire = TermiteEntity.this.findNearbyFire();
            if (fire == null && !TermiteEntity.this.isOnFire()) return false;
            this.escape = fire != null
                    ? DefaultRandomPos.getPosAway(TermiteEntity.this, 8, 4, Vec3.atBottomCenterOf(fire))
                    : LandRandomPos.getPos(TermiteEntity.this, 8, 4);
            return this.escape != null;
        }

        @Override
        public void start() {
            TermiteEntity.this.getNavigation().moveTo(this.escape.x, this.escape.y, this.escape.z, 0.6);
        }

        @Override
        public boolean canContinueToUse() {
            return !TermiteEntity.this.getNavigation().isDone();
        }
    }

    private class ReturnToHiveGoal extends Goal {
        private final List<BlockPos> blacklist = new ArrayList<>();
        private @Nullable Path lastPath;
        private int searchCooldown;
        private int ticks;
        private int ticksStuck;

        ReturnToHiveGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!TermiteEntity.this.wantsToGoHome() || --this.searchCooldown > 0) return false;
            this.searchCooldown = 10;
            if (!TermiteEntity.this.hasSpace(TermiteEntity.this.homePos)) {
                BlockPos free = this.findFreeHive();
                if (free != null) {
                    TermiteEntity.this.setHomePos(free);
                }
            }
            return TermiteEntity.this.hasSpace(TermiteEntity.this.homePos);
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.ticksStuck = 0;
            if (!this.moveToHive()) {
                this.dropAndBlacklistHive();
            }
        }

        @Override
        public boolean canContinueToUse() {
            return TermiteEntity.this.wantsToGoHome() && TermiteEntity.this.hasSpace(TermiteEntity.this.homePos);
        }

        @Override
        public void stop() {
            this.ticks = 0;
            this.ticksStuck = 0;
            TermiteEntity.this.getNavigation().stop();
            TermiteEntity.this.getNavigation().resetMaxVisitedNodesMultiplier();
        }

        @Override
        public void tick() {
            BlockPos home = TermiteEntity.this.homePos;
            if (home == null) return;
            if (++this.ticks > 300) {
                this.dropAndBlacklistHive();
            } else if (TermiteEntity.this.distanceToSqr(Vec3.atCenterOf(home)) <= 4.0) {
                TermitehiveBlockEntity hive = TermiteEntity.this.getHive(home);
                if (hive != null) {
                    hive.tryEnterMound(TermiteEntity.this);
                }
            } else if (!TermiteEntity.this.getNavigation().isInProgress()) {
                if (!this.moveToHive()) {
                    this.dropAndBlacklistHive();
                } else {
                    Path path = TermiteEntity.this.getNavigation().getPath();
                    if (path != null && this.lastPath != null && path.sameAs(this.lastPath)) {
                        if (++this.ticksStuck > 60) {
                            this.dropHive();
                            this.ticksStuck = 0;
                        }
                    } else {
                        this.lastPath = path;
                    }
                }
            }
        }

        private boolean moveToHive() {
            BlockPos home = TermiteEntity.this.homePos;
            if (!home.closerToCenterThan(TermiteEntity.this.position(), 16)) {
                Vec3 towards = LandRandomPos.getPosTowards(TermiteEntity.this, 10, 7, Vec3.atBottomCenterOf(home));
                if (towards != null) {
                    TermiteEntity.this.getNavigation().moveTo(towards.x, towards.y, towards.z, 0.5);
                }
                return true;
            }
            TermiteEntity.this.getNavigation().setMaxVisitedNodesMultiplier(10.0F);
            Path path = TermiteEntity.this.getNavigation().createPath(home, 1);
            if (path == null) {
                return true;
            }
            TermiteEntity.this.getNavigation().moveTo(path, 0.5);
            return path.canReach();
        }

        private void dropAndBlacklistHive() {
            this.blacklist.add(TermiteEntity.this.homePos);
            while (this.blacklist.size() > 3) {
                this.blacklist.remove(0);
            }
            this.dropHive();
        }

        private void dropHive() {
            TermiteEntity.this.setHomePos(null);
            this.searchCooldown = 100;
        }

        private @Nullable BlockPos findFreeHive() {
            PoiManager poiManager = ((ServerLevel) TermiteEntity.this.level()).getPoiManager();
            BlockPos pos = TermiteEntity.this.blockPosition();
            List<BlockPos> hives = poiManager.getInRange(holder -> holder.is(EntityTypeRegistry.TERMITE_HIVE_POI), pos, 24, PoiManager.Occupancy.ANY)
                    .map(PoiRecord::getPos)
                    .filter(TermiteEntity.this::hasSpace)
                    .sorted(Comparator.comparingDouble(hive -> hive.distSqr(pos)))
                    .toList();
            if (hives.isEmpty()) return null;
            for (BlockPos hive : hives) {
                if (!this.blacklist.contains(hive)) {
                    return hive;
                }
            }
            this.blacklist.clear();
            return hives.get(0);
        }
    }

    private class WanderGoal extends WaterAvoidingRandomStrollGoal {
        WanderGoal() {
            super(TermiteEntity.this, 0.4);
        }

        @Override
        protected @Nullable Vec3 getPosition() {
            if (TermiteEntity.this.isHomeValid() && !TermiteEntity.this.homePos.closerToCenterThan(TermiteEntity.this.position(), 22)) {
                Vec3 towards = LandRandomPos.getPosTowards(TermiteEntity.this, 10, 7, Vec3.atBottomCenterOf(TermiteEntity.this.homePos));
                if (towards != null) {
                    return towards;
                }
            }
            return super.getPosition();
        }
    }

    private class HollowLogGoal extends Goal {
        private BlockPos log;
        private BlockPos stand;
        private int ticks;

        HollowLogGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!(TermiteEntity.this.level() instanceof ServerLevel level)) return false;
            if (TermiteEntity.this.hollowCooldown > 0
                    || TermiteEntity.this.getTarget() != null
                    || !level.isBrightOutside()
                    || !level.getGameRules().get(GameRules.MOB_GRIEFING)
                    || TermiteEntity.this.getRandom().nextInt(20) != 0) {
                return false;
            }

            BlockPos center = TermiteEntity.this.blockPosition();
            BlockPos home = TermiteEntity.this.isHomeValid() ? TermiteEntity.this.homePos : null;
            List<BlockPos> logs = BlockPos.betweenClosedStream(center.offset(-10, -4, -10), center.offset(10, 4, 10))
                    .filter(pos -> HollowLogType.getHollowBlock(level.getBlockState(pos).getBlock()) != Blocks.AIR)
                    .filter(pos -> home == null || home.closerThan(pos, 22))
                    .map(BlockPos::immutable)
                    .sorted(Comparator.comparingDouble(pos -> pos.distSqr(center)))
                    .limit(6)
                    .toList();
            for (BlockPos candidate : logs) {
                BlockPos spot = this.findStandingSpot(candidate);
                if (spot == null) continue;
                Path path = TermiteEntity.this.getNavigation().createPath(spot, 0);
                if (path != null && path.canReach()) {
                    this.log = candidate;
                    this.stand = spot;
                    return true;
                }
            }
            TermiteEntity.this.hollowCooldown = 200;
            return false;
        }

        private @Nullable BlockPos findStandingSpot(BlockPos log) {
            Level level = TermiteEntity.this.level();
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                for (int dy = 0; dy >= -1; dy--) {
                    BlockPos spot = log.relative(direction).above(dy);
                    if (level.getBlockState(spot).getCollisionShape(level, spot).isEmpty()
                            && level.getBlockState(spot.below()).isFaceSturdy(level, spot.below(), Direction.UP)) {
                        return spot;
                    }
                }
            }
            return null;
        }

        @Override
        public void start() {
            this.ticks = 0;
            TermiteEntity.this.getNavigation().moveTo(this.stand.getX() + 0.5, this.stand.getY(), this.stand.getZ() + 0.5, 0.4);
        }

        @Override
        public boolean canContinueToUse() {
            return this.log != null
                    && this.ticks < 200
                    && TermiteEntity.this.getTarget() == null
                    && TermiteEntity.this.level().isBrightOutside()
                    && HollowLogType.getHollowBlock(TermiteEntity.this.level().getBlockState(this.log).getBlock()) != Blocks.AIR;
        }

        @Override
        public void stop() {
            if (this.log != null) {
                TermiteEntity.this.hollowCooldown = 200;
            }
            this.log = null;
            this.stand = null;
        }

        @Override
        public void tick() {
            this.ticks++;
            if (TermiteEntity.this.distanceToSqr(Vec3.atCenterOf(this.log)) <= 4.0) {
                Level level = TermiteEntity.this.level();
                BlockState state = level.getBlockState(this.log);
                level.setBlockAndUpdate(this.log, HollowLogType.getHollowState(state));
                level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, this.log, Block.getId(state));
                TermiteEntity.this.hollowCooldown = 600 + TermiteEntity.this.getRandom().nextInt(600);
                this.log = null;
            } else if (TermiteEntity.this.getNavigation().isDone()) {
                TermiteEntity.this.hollowCooldown = 200;
                this.log = null;
            }
        }
    }

    public enum State {
        IDLING(0),
        SWIPING(1);

        public static final IntFunction<State> INDEX_TO_VALUE = ByIdMap.continuous(State::getIndex, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        public static final StreamCodec<ByteBuf, State> PACKET_CODEC = ByteBufCodecs.idMapper(INDEX_TO_VALUE, State::getIndex);
        private final int index;

        State(final int index) {
            this.index = index;
        }

        public int getIndex() {
            return this.index;
        }
    }

}

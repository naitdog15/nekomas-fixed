package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import net.greenjab.nekomasfixed.util.SheepGlowAccess;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Sheep.class)
public abstract class SheepGlowMixin extends Animal implements SheepGlowAccess {
    @Unique
    private static final EntityDataAccessor<Boolean> NEKOMASFIXED$GLOWING = SynchedEntityData.defineId(Sheep.class, EntityDataSerializers.BOOLEAN);

    protected SheepGlowMixin(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$glowInk(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack stack = player.getItemInHand(hand);
        if (!stack.is(Items.GLOW_INK_SAC) || NFOOCompat.active()) return;
        if (nekomasfixed$isGlowing()) {
            cir.setReturnValue(InteractionResult.PASS);
            return;
        }
        if (!level().isClientSide()) {
            nekomasfixed$setGlowing(true);
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY.trigger(serverPlayer, stack, this);
            }
            gameEvent(GameEvent.ENTITY_INTERACT, player);
            level().playSound(null, this, SoundEvents.GLOW_INK_SAC_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        cir.setReturnValue(InteractionResult.sidedSuccess(level().isClientSide()));
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void nekomasfixed$defineGlow(CallbackInfo ci) {
        this.entityData.define(NEKOMASFIXED$GLOWING, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void nekomasfixed$saveGlow(CompoundTag tag, CallbackInfo ci) {
        if (nekomasfixed$isGlowing()) tag.putBoolean("nekomasfixed.glowing", true);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void nekomasfixed$readGlow(CompoundTag tag, CallbackInfo ci) {
        nekomasfixed$setGlowing(tag.getBoolean("nekomasfixed.glowing"));
    }

    @Override
    public boolean nekomasfixed$isGlowing() {
        return this.entityData.get(NEKOMASFIXED$GLOWING);
    }

    @Override
    public void nekomasfixed$setGlowing(boolean glowing) {
        this.entityData.set(NEKOMASFIXED$GLOWING, glowing);
    }
}

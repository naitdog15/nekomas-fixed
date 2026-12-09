package net.greenjab.nekomasfixed.registry.other;

import net.greenjab.nekomasfixed.config.NFOOCompat;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.registries.SoundRegistry;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsAccess;
import net.greenjab.nekomasfixed.util.PotGlowAccess;
import net.greenjab.nekomasfixed.util.SignHideAccess;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

// glow ink on banners/pots, phantom membrane on banners/signs
@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class EffectInteractions {
    private EffectInteractions() {
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack held = event.getItemStack();
        boolean glowInk = held.is(Items.GLOW_INK_SAC);
        boolean membrane = held.is(Items.PHANTOM_MEMBRANE);
        if (!glowInk && !membrane) return;
        if (glowInk && NFOOCompat.active()) return;

        Player player = event.getEntity();
        if (!player.mayBuild()) return;
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockEntity blockEntity = level.getBlockEntity(pos);
        boolean server = !level.isClientSide();

        SoundEvent sound;
        if (blockEntity instanceof BannerBlockEntity && blockEntity instanceof BannerEffectsAccess banner) {
            BannerEffects effects = banner.nekomasfixed$getBannerEffects();
            if (membrane && !effects.hideBackground()) {
                sound = SoundRegistry.PHANTOM_MEMBRANE_USE.get();
                if (server) banner.nekomasfixed$setBannerEffects(effects.withHideBackground(true));
            } else if (glowInk && !effects.glowing()) {
                sound = SoundEvents.GLOW_INK_SAC_USE;
                if (server) banner.nekomasfixed$setBannerEffects(effects.withGlowing(true));
            } else {
                return;
            }
        } else if (membrane && blockEntity instanceof SignBlockEntity sign && blockEntity instanceof SignHideAccess signAccess) {
            UUID editor = sign.getPlayerWhoMayEdit();
            if (signAccess.nekomasfixed$isBackgroundHidden() || (editor != null && !editor.equals(player.getUUID()))) return;
            sound = SoundRegistry.PHANTOM_MEMBRANE_USE.get();
            if (server) signAccess.nekomasfixed$setHideBackground(true);
        } else if (glowInk && blockEntity instanceof DecoratedPotBlockEntity pot && blockEntity instanceof PotGlowAccess potAccess) {
            int face = faceIndex(event.getHitVec().getDirection(), pot.getDirection());
            if (face == -1 || potAccess.nekomasfixed$isGlowing(face)) return;
            sound = SoundEvents.GLOW_INK_SAC_USE;
            if (server) potAccess.nekomasfixed$setGlowMask(potAccess.nekomasfixed$getGlowMask() | (1 << face));
        } else {
            return;
        }

        if (server) {
            level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
            blockEntity.setChanged();
            level.sendBlockUpdated(pos, blockEntity.getBlockState(), blockEntity.getBlockState(), 3);
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, held);
            }
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockEntity.getBlockState()));
            player.awardStat(Stats.ITEM_USED.get(held.getItem()));
            if (!player.getAbilities().instabuild) held.shrink(1);
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(!server));
    }

    private static int faceIndex(Direction hit, Direction facing) {
        if (hit.getAxis() == Direction.Axis.Y) {
            return -1;
        } else if (hit == facing) {
            return PotGlowAccess.BACK;
        } else if (hit.getClockWise() == facing) {
            return PotGlowAccess.LEFT;
        } else if (hit.getCounterClockWise() == facing) {
            return PotGlowAccess.RIGHT;
        }
        return PotGlowAccess.FRONT;
    }
}

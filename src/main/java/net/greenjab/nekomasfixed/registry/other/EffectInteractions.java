package net.greenjab.nekomasfixed.registry.other;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.registry.registries.SoundEventRegistry;
import net.greenjab.nekomasfixed.target_access_class.BannerAccess;
import net.greenjab.nekomasfixed.target_access_class.DecoratedPotAccess;
import net.greenjab.nekomasfixed.target_access_class.SignAccess;
import net.greenjab.nekomasfixed.util.BannerEffects;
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

import java.util.UUID;

// glow ink on banners/pots, phantom membrane on banners/signs
public class EffectInteractions {

    public static boolean onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack held = event.getItemStack();
        boolean glowInk = held.is(Items.GLOW_INK_SAC);
        boolean membrane = held.is(Items.PHANTOM_MEMBRANE);
        if (!glowInk && !membrane) return false;

        Player player = event.getEntity();
        if (!player.mayBuild()) return false;
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockEntity blockEntity = level.getBlockEntity(pos);
        boolean server = !level.isClientSide();

        SoundEvent sound;
        if (blockEntity instanceof BannerBlockEntity && blockEntity instanceof BannerAccess banner) {
            BannerEffects effects = banner.nekomasfixed$getBannerEffects();
            if (membrane && !effects.isBackgroundHidden()) {
                sound = SoundEventRegistry.PHANTOM_MEMBRANE_USE;
                if (server) banner.nekomasfixed$setBannerEffects(effects.withHideBackground(true));
            } else if (glowInk && !effects.isGlowing()) {
                sound = SoundEvents.GLOW_INK_SAC_USE;
                if (server) banner.nekomasfixed$setBannerEffects(effects.withGlowing(true));
            } else {
                return false;
            }
        } else if (membrane && blockEntity instanceof SignBlockEntity sign && blockEntity instanceof SignAccess signAccess) {
            UUID editor = sign.getPlayerWhoMayEdit();
            if (signAccess.nekomasfixed$isBackgroundHidden() || (editor != null && !editor.equals(player.getUUID()))) return false;
            sound = SoundEventRegistry.PHANTOM_MEMBRANE_USE;
            if (server) signAccess.nekomasfixed$setHideBackground(true);
        } else if (glowInk && blockEntity instanceof DecoratedPotBlockEntity pot && blockEntity instanceof DecoratedPotAccess potAccess) {
            int face = faceIndex(event.getHitVec().getDirection(), pot.getDirection());
            if (face == -1 || potAccess.nekomasfixed$getSherdGlow(face)) return false;
            sound = SoundEvents.GLOW_INK_SAC_USE;
            if (server) potAccess.nekomasfixed$setSherdGlow(face, true);
        } else {
            return false;
        }

        if (server) {
            level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
            blockEntity.setChanged();
            level.sendBlockUpdated(pos, blockEntity.getBlockState(), blockEntity.getBlockState(), 0);
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, held);
            }
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockEntity.getBlockState()));
            player.awardStat(Stats.ITEM_USED.get(held.getItem()));
            held.consume(1, player);
        }
        event.setCancellationResult(InteractionResult.SUCCESS);
        return true;
    }

    private static int faceIndex(Direction hit, Direction facing) {
        if (hit.getAxis() == Direction.Axis.Y) {
            return -1;
        } else if (hit == facing) {
            return DecoratedPotAccess.BACK;
        } else if (hit.getClockWise() == facing) {
            return DecoratedPotAccess.LEFT;
        } else if (hit.getCounterClockWise() == facing) {
            return DecoratedPotAccess.RIGHT;
        }
        return DecoratedPotAccess.FRONT;
    }
}

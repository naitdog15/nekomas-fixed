package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.registry.entity.ClearItemFrameEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemFrameItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class ClearItemFrameItem extends ItemFrameItem {
    public ClearItemFrameItem(EntityType<? extends HangingEntity> entityType, Properties settings) {
        super(entityType, settings);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        Direction direction = context.getClickedFace();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if (player != null && !this.mayPlace(player, direction, stack, pos)) {
            return InteractionResult.FAIL;
        }
        Level level = context.getLevel();
        ClearItemFrameEntity frame = new ClearItemFrameEntity(level, pos, direction);
        EntityType.<HangingEntity>createDefaultStackConfig(level, stack, player).accept(frame);
        if (!frame.survives()) {
            return InteractionResult.CONSUME;
        }
        if (!level.isClientSide()) {
            frame.playPlacementSound();
            level.gameEvent(player, GameEvent.ENTITY_PLACE, frame.position());
            level.addFreshEntity(frame);
        }
        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }
}

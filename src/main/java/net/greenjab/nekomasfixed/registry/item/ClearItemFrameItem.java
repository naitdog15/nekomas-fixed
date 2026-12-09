package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.registry.entity.ClearItemFrameEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.HangingEntityItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class ClearItemFrameItem extends HangingEntityItem {
    public ClearItemFrameItem(Properties properties) {
        // type is only read by the vanilla useOn, which is fully overridden
        super(EntityType.ITEM_FRAME, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Direction direction = context.getClickedFace();
        BlockPos pos = context.getClickedPos().relative(direction);
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if (player != null && !this.mayPlace(player, direction, stack, pos)) {
            return InteractionResult.FAIL;
        }
        Level level = context.getLevel();
        ClearItemFrameEntity frame = new ClearItemFrameEntity(level, pos, direction);
        if (stack.getTag() != null) {
            EntityType.updateCustomEntityTag(level, player, frame, stack.getTag());
        }
        if (!frame.survives()) {
            return InteractionResult.CONSUME;
        }
        if (!level.isClientSide) {
            frame.playPlacementSound();
            level.gameEvent(player, GameEvent.ENTITY_PLACE, frame.position());
            level.addFreshEntity(frame);
        }
        stack.shrink(1);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}

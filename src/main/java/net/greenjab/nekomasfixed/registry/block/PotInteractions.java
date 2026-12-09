package net.greenjab.nekomasfixed.registry.block;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.entity.TerracottaDecoratedPotBlockEntity;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.util.PotTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PotInteractions {
    private PotInteractions() {
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty() || !event.getEntity().isShiftKeyDown()) return;

        Player player = event.getEntity();
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        Direction hitDir = event.getHitVec().getDirection();
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof TerracottaDecoratedPotBlock)) return;
        if (!(level.getBlockEntity(pos) instanceof TerracottaDecoratedPotBlockEntity pot)) return;

        Direction facing = state.getValue(TerracottaDecoratedPotBlock.HORIZONTAL_FACING);
        SpriteFacing side = SpriteFacing.fromHit(hitDir, facing);
        boolean server = !level.isClientSide();
        boolean sideHasSherd = side != null && !TerracottaDecoratedPotBlock.isEmptySide(hitDir, pot, state);

        if (stack.is(Items.SHEARS) && sideHasSherd) {
            Item engraved = pot.getEngravingDecorations().getDecoration(side);
            if (engraved != Items.AIR) {
                if (server) {
                    pot.setEngravingDecorations(pot.getEngravingDecorations().removeEngraving(side));
                    level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, engraved.getDefaultInstance()));
                    update(level, pos, state, pot);
                }
                success(event);
                return;
            }
        }

        if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock().defaultBlockState().is(PotTags.CAN_BECOME_POT_FACE)) {
            PotFaceDecoration newFace = new PotFaceDecoration(blockItem.getBlock());
            if (!pot.getPotFace().equals(newFace)) {
                if (server) {
                    ItemStack oldFace = pot.getPotFace().getSafeBlock().asItem().getDefaultInstance();
                    level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, oldFace));
                    pot.setPotFace(newFace);
                    update(level, pos, state, pot);
                    consume(stack, player);
                }
                success(event);
                return;
            }
        }

        if (stack.is(PotTags.CAN_BE_ENGRAVED) && sideHasSherd) {
            if (pot.getEngravingDecorations().getDecoration(side) == stack.getItem()) {
                event.setCancellationResult(InteractionResult.FAIL);
                event.setCanceled(true);
                return;
            }
            if (server) {
                pot.setEngravingDecorations(pot.getEngravingDecorations().engraveSideFacing(hitDir, facing, stack.getItem()));
                update(level, pos, state, pot);
                consume(stack, player);
            }
            success(event);
        }
    }

    private static void consume(ItemStack stack, Player player) {
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
    }

    private static void success(PlayerInteractEvent.RightClickBlock event) {
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    private static void update(Level level, BlockPos pos, BlockState state, TerracottaDecoratedPotBlockEntity pot) {
        pot.setChanged();
        level.sendBlockUpdated(pos, state, state, Block.UPDATE_CLIENTS);
    }
}

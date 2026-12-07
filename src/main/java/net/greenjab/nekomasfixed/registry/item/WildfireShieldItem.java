package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.network.ServerFlags;
import net.greenjab.nekomasfixed.render.entity.NekomasFixedBEWLR;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

import java.util.function.Consumer;

public class WildfireShieldItem extends ShieldItem {

    public WildfireShieldItem(Item.Properties settings) {
        super(settings);
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack ingredient) {
        return ingredient.is(Items.NETHERITE_INGOT);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        if (toolAction == ToolActions.SHIELD_BLOCK) {
            return ServerFlags.wildfireShieldBlocking();
        }
        return super.canPerformAction(stack, toolAction);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player user, InteractionHand hand) {
        if (!ServerFlags.wildfireShieldBlocking()) {
            return InteractionResultHolder.pass(user.getItemInHand(hand));
        }
        return super.use(level, user, hand);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return NekomasFixedBEWLR.instance();
            }
        });
    }
}

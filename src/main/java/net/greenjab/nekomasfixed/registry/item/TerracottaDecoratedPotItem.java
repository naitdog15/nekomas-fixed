package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.registry.block.entity.PotMaps;
import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.PotSherds;
import net.greenjab.nekomasfixed.render.block.item.TerracottaDecoratedPotBEWLR;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class TerracottaDecoratedPotItem extends BlockItem {

    public TerracottaDecoratedPotItem(Block block, Item.Properties properties) {
        super(block, properties);
    }

    public static CompoundTag data(ItemStack stack) {
        CompoundTag tag = BlockItem.getBlockEntityData(stack);
        return tag == null ? new CompoundTag() : tag;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        CompoundTag tag = data(stack);
        PotSherds sherds = PotSherds.load(tag);
        PotEngravingDecoration engraved = PotEngravingDecoration.load(tag);
        PotFaceDecoration face = PotFaceDecoration.load(tag);

        if (!sherds.equals(PotSherds.EMPTY)) {
            tooltip.add(CommonComponents.EMPTY);
            for (SpriteFacing side : new SpriteFacing[]{SpriteFacing.FRONT, SpriteFacing.LEFT, SpriteFacing.RIGHT, SpriteFacing.BACK}) {
                Integer color = PotMaps.ITEM_TO_CHAT_FORMATTING_MAPPING.get(engraved.getDecoration(side));
                MutableComponent name = Component.translatable(sherds.get(side).getDescriptionId());
                if (color != null) {
                    name.withStyle(style -> style.withColor(color).withBold(true));
                } else {
                    name.withStyle(ChatFormatting.GRAY);
                }
                tooltip.add(Component.translatable("terracotta_decorated_pot." + side).append(name));
            }
        }

        tooltip.add(CommonComponents.EMPTY);
        Block faceBlock = face.getSafeBlock();
        tooltip.add(Component.translatable("terracotta_decorated_pot.made_of")
                .append(faceBlock.getName())
                .withStyle(style -> style.withColor(PotMaps.faceColor(faceBlock))));
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return TerracottaDecoratedPotBEWLR.instance();
            }
        });
    }
}

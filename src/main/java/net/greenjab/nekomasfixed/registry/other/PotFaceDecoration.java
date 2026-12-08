package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.greenjab.nekomasfixed.registry.block.entity.PotMaps;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;
import java.util.function.Consumer;

public record PotFaceDecoration(Optional<BlockState> potFaceBlock) implements TooltipProvider {
    public static final PotFaceDecoration FALLBACK_BRICKS = new PotFaceDecoration(Blocks.BRICKS.defaultBlockState());
    public static final PotFaceDecoration EMPTY = new PotFaceDecoration(Optional.empty());

    public static final Codec<PotFaceDecoration> CODEC =
            BlockState.CODEC.optionalFieldOf("block").xmap(PotFaceDecoration::new, PotFaceDecoration::potFaceBlock).codec();

    public static final StreamCodec<ByteBuf, PotFaceDecoration> STREAM_CODEC =
            ByteBufCodecs.optional(ByteBufCodecs.idMapper(Block.BLOCK_STATE_REGISTRY)).map(PotFaceDecoration::new, PotFaceDecoration::potFaceBlock);

    public PotFaceDecoration(BlockState state) {
        this(Optional.of(state));
    }

    public Block getSafeBlock() {
        return (potFaceBlock.isEmpty() || potFaceBlock.get().isAir() ? FALLBACK_BRICKS.potFaceBlock().get() : this.potFaceBlock.get()).getBlock();
    }

    @Override
    public boolean equals(Object e) {
        return e instanceof PotFaceDecoration decoration && decoration.getSafeBlock().equals(this.getSafeBlock());
    }

    @Override
    public int hashCode() {
        return getSafeBlock().hashCode();
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        consumer.accept(CommonComponents.EMPTY);
        consumer.accept(Component.translatable("terracotta_decorated_pot.made_of").append(getSafeBlock().getName()).withColor(PotMaps.POT_FACE_TO_COLOR_MAPPING.getOrDefault(getSafeBlock(), 0xFFFFFF)));
    }
}

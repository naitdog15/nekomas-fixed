package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.config.NekomasFixedClientConfig;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverDraw;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverItem;
import net.greenjab.nekomasfixed.registry.other.AnimalTooltipData;
import net.greenjab.nekomasfixed.registry.other.ContainerTooltipData;
import net.greenjab.nekomasfixed.registry.other.StoredTimeComponent;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.ModTags;
import net.greenjab.nekomasfixed.util.StackData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Mixin(ItemStack.class)
public class ItemStackMixin {

	@Inject(method = "getTooltipImage", at = @At("HEAD"), cancellable = true)
	private void modTooltipImage(CallbackInfoReturnable<Optional<TooltipComponent>> cir) {
		ItemStack stack = (ItemStack)(Object)this;
		if (stack.getItem() instanceof QuiverItem) {
			List<ItemStack> arrows = StackData.readQuiver(stack);
			if (!arrows.isEmpty()) {
				cir.setReturnValue(Optional.of(new ContainerTooltipData(arrows.subList(0, Math.min(arrows.size(), 27)))));
				return;
			}
		}
		List<ItemStack> contents = containerContents(stack);
		if (NekomasFixedClientConfig.enabled(NekomasFixedClientConfig.CONTAINER_GRID_TOOLTIPS) && !contents.isEmpty()) {
			cir.setReturnValue(Optional.of(new ContainerTooltipData(contents)));
		} else if (StackData.contains(stack, StackData.KEY_ANIMAL)) {
			cir.setReturnValue(Optional.of(new AnimalTooltipData(StackData.readAnimal(stack))));
		}
	}

	// empty falls through to vanilla on purpose, bundles keep their own tooltip
	@Unique
	private static List<ItemStack> containerContents(ItemStack stack) {
		CompoundTag blockEntityTag = BlockItem.getBlockEntityData(stack);
		if (blockEntityTag == null || !blockEntityTag.contains("Items", Tag.TAG_LIST)) {
			return List.of();
		}
		ListTag items = blockEntityTag.getList("Items", Tag.TAG_COMPOUND);
		List<ItemStack> contents = new ArrayList<>();
		for (int i = 0; i < items.size() && contents.size() < 27; i++) {
			ItemStack content = ItemStack.of(items.getCompound(i));
			if (!content.isEmpty()) {
				contents.add(content);
			}
		}
		return contents;
	}

	@Inject(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Item;use(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResultHolder;"))
	private void useBlockItem(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
		ItemStack stack = (ItemStack)(Object)this;
		if (stack.is(ModTags.CLAMTAG)) {
			int c = StackData.readClamState(stack) > 0 ? 0 : 1;
			CompoundTag blockEntityTag = BlockItem.getBlockEntityData(stack);
			if (c > 0 && blockEntityTag != null && blockEntityTag.contains("Items")
					&& !blockEntityTag.getList("Items", Tag.TAG_COMPOUND).isEmpty()) {
				c++;
			}
			StackData.writeClamState(stack, c);
		}
		if (stack.is(Items.CLOCK)) {
			if (StackData.contains(stack, StackData.KEY_STORED_TIME)) {
				StackData.remove(stack, StackData.KEY_STORED_TIME);
			} else {
				int recorded = (int) ((level.getDayTime() + 6000) % 24000);
				StackData.write(stack, StackData.KEY_STORED_TIME, StoredTimeComponent.CODEC,
						new StoredTimeComponent(recorded));
			}
			player.swing(hand);
		}
	}

	// ItemStack.split() goes through shrink, so a quiver draw by Bow or Crossbow lands here
	@Inject(method = "shrink", at = @At("HEAD"))
	private void quiverShrink(int n, CallbackInfo ci) {
		QuiverDraw.onShrink((ItemStack)(Object)this, n);
	}

	@Inject(method = "hasFoil", at = @At("HEAD"), cancellable = true)
	private void lightningGlint(CallbackInfoReturnable<Boolean> cir){
		ItemStack stack = (ItemStack)(Object)this;
		Potion potion = PotionUtils.getPotion(stack);
		if (potion == ItemRegistry.LIGHTNING.get()) {
			cir.setReturnValue(true);
		}
	}
}

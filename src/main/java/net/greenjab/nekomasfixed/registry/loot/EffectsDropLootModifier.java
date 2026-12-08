package net.greenjab.nekomasfixed.registry.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access_class.BannerAccess;
import net.greenjab.nekomasfixed.target_access_class.DecoratedPotAccess;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.LootModifier;

import java.util.List;

// banners and decorated pots keep their glow when mined with silk touch
public class EffectsDropLootModifier extends LootModifier {
    public static final MapCodec<EffectsDropLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, EffectsDropLootModifier::new));

    public EffectsDropLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(LootTable table, ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockEntity blockEntity = context.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        ItemStack tool = context.getOptionalParameter(LootContextParams.TOOL);
        if (blockEntity == null || tool == null) return generatedLoot;
        Holder<Enchantment> silkTouch = context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
        if (EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) <= 0) return generatedLoot;

        if (blockEntity instanceof BannerAccess banner) {
            BannerEffects effects = banner.nekomasfixed$getBannerEffects();
            if (!effects.isEmpty()) {
                for (ItemStack stack : generatedLoot) {
                    if (stack.getItem() instanceof BannerItem) stack.set(ComponentRegistry.BANNER_EFFECTS, effects);
                }
            }
        } else if (blockEntity instanceof DecoratedPotAccess pot) {
            List<Boolean> glows = pot.nekomasfixed$getSherdGlows();
            if (glows.contains(true)) {
                for (ItemStack stack : generatedLoot) {
                    if (stack.is(Items.DECORATED_POT)) stack.set(ComponentRegistry.SHERD_GLOW_OVERRIDES, glows);
                }
            }
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends LootModifier> codec() {
        return CODEC;
    }
}

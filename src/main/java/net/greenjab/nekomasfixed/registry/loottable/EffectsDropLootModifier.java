package net.greenjab.nekomasfixed.registry.loottable;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.util.BannerEffects;
import net.greenjab.nekomasfixed.util.BannerEffectsAccess;
import net.greenjab.nekomasfixed.util.PotGlowAccess;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

import java.util.function.Supplier;

// banners and decorated pots keep their effects when mined with silk touch
@Mod.EventBusSubscriber(modid = NekomasFixed.NAMESPACE, bus = Mod.EventBusSubscriber.Bus.MOD)
public class EffectsDropLootModifier extends LootModifier {
    public static final Supplier<Codec<EffectsDropLootModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.create(instance -> codecStart(instance).apply(instance, EffectsDropLootModifier::new)));

    public EffectsDropLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
                helper -> helper.register(NekomasFixed.id("effects_drop"), CODEC.get()));
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockEntity blockEntity = context.getParamOrNull(LootContextParams.BLOCK_ENTITY);
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (blockEntity == null || tool == null) return generatedLoot;
        if (EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SILK_TOUCH, tool) <= 0) return generatedLoot;

        if (blockEntity instanceof BannerEffectsAccess banner) {
            BannerEffects effects = banner.nekomasfixed$getBannerEffects();
            if (!effects.isEmpty()) {
                for (ItemStack stack : generatedLoot) {
                    if (stack.getItem() instanceof BannerItem) effects.applyTo(stack);
                }
            }
        } else if (blockEntity instanceof PotGlowAccess pot) {
            int mask = pot.nekomasfixed$getGlowMask();
            if (mask != 0) {
                for (ItemStack stack : generatedLoot) {
                    if (stack.is(Items.DECORATED_POT)) PotGlowAccess.applyTo(stack, mask);
                }
            }
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}

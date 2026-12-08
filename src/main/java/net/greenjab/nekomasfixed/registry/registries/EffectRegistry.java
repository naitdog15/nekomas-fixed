package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.other.LightningEffect;
import net.greenjab.nekomasfixed.registry.other.SpicyEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Holder;

public class EffectRegistry {
    public static void registerEffects() {
        System.out.println("register Effects");
    }

    public static Holder<MobEffect> LIGHTNING;
    public static Holder<MobEffect> SPICY;

    static {
        ModRegistry.whenRegistering(Registries.MOB_EFFECT, event ->
                LIGHTNING = registerStatusEffect("lightning", new LightningEffect(MobEffectCategory.BENEFICIAL,0x98D982)));
        ModRegistry.whenRegistering(Registries.MOB_EFFECT, event ->
                SPICY = registerStatusEffect("spicy", new SpicyEffect(MobEffectCategory.BENEFICIAL, 0xCD1C18)));
    }

    private static Holder<MobEffect> registerStatusEffect(String name, MobEffect statusEffect) {
        ModRegistry.add(Registries.MOB_EFFECT, NekomasFixed.id(name), statusEffect);
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(statusEffect);
    }
}

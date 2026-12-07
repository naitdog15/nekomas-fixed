package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.other.LightningEffect;
import net.greenjab.nekomasfixed.registry.other.SpicyEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EffectRegistry {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, NekomasFixed.NAMESPACE);

    public static final RegistryObject<MobEffect> LIGHTNING =
            EFFECTS.register("lightning", () -> new LightningEffect(MobEffectCategory.BENEFICIAL, 0x98D982));
    public static final RegistryObject<MobEffect> SPICY =
            EFFECTS.register("spicy", () -> new SpicyEffect(MobEffectCategory.BENEFICIAL, 0xCD1C18));
}

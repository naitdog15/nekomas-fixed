package net.greenjab.nekomasfixed.mixin;

import com.mojang.serialization.Codec;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access_class.DecoratedPotAccess;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(DecoratedPotBlockEntity.class)
public class PotGlowBlockEntityMixin implements DecoratedPotAccess {
    @Unique
    private static final String NEKOMASFIXED$KEY = "nekomasfixed.sherd_glow_overrides";

    @Unique
    private final boolean[] nekomasfixed$glows = new boolean[4];

    @Override
    public boolean nekomasfixed$getSherdGlow(int index) {
        return nekomasfixed$glows[index];
    }

    @Override
    public void nekomasfixed$setSherdGlow(int index, boolean glowing) {
        nekomasfixed$glows[index] = glowing;
    }

    @Override
    public List<Boolean> nekomasfixed$getSherdGlows() {
        return List.of(nekomasfixed$glows[0], nekomasfixed$glows[1], nekomasfixed$glows[2], nekomasfixed$glows[3]);
    }

    @Unique
    private boolean nekomasfixed$anyGlow() {
        return nekomasfixed$glows[0] || nekomasfixed$glows[1] || nekomasfixed$glows[2] || nekomasfixed$glows[3];
    }

    @Unique
    private void nekomasfixed$setAll(List<Boolean> values) {
        for (int i = 0; i < 4; i++) {
            nekomasfixed$glows[i] = i < values.size() && values.get(i);
        }
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void nekomasfixed$save(ValueOutput output, CallbackInfo ci) {
        if (nekomasfixed$anyGlow()) {
            output.store(NEKOMASFIXED$KEY, Codec.BOOL.listOf(), nekomasfixed$getSherdGlows());
        }
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void nekomasfixed$load(ValueInput input, CallbackInfo ci) {
        nekomasfixed$setAll(input.read(NEKOMASFIXED$KEY, Codec.BOOL.listOf()).orElse(ComponentRegistry.DEFAULT_SHERD_GLOW_OVERRIDES));
    }

    @Inject(method = "collectImplicitComponents", at = @At("TAIL"))
    private void nekomasfixed$collect(DataComponentMap.Builder components, CallbackInfo ci) {
        if (nekomasfixed$anyGlow()) {
            components.set(ComponentRegistry.SHERD_GLOW_OVERRIDES, nekomasfixed$getSherdGlows());
        }
    }

    @Inject(method = "applyImplicitComponents", at = @At("TAIL"))
    private void nekomasfixed$apply(DataComponentGetter components, CallbackInfo ci) {
        nekomasfixed$setAll(components.getOrDefault(ComponentRegistry.SHERD_GLOW_OVERRIDES, ComponentRegistry.DEFAULT_SHERD_GLOW_OVERRIDES));
    }

    @Inject(method = "removeComponentsFromTag", at = @At("TAIL"))
    private void nekomasfixed$remove(ValueOutput output, CallbackInfo ci) {
        output.discard(NEKOMASFIXED$KEY);
    }
}

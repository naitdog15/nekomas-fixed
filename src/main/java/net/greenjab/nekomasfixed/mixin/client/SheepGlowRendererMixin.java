package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access_class.SheepAccess;
import net.minecraft.client.renderer.entity.SheepRenderer;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.world.entity.animal.sheep.Sheep;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SheepRenderer.class)
public class SheepGlowRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/animal/sheep/Sheep;Lnet/minecraft/client/renderer/entity/state/SheepRenderState;F)V", at = @At("RETURN"))
    private void nekomasfixed$extractGlow(Sheep sheep, SheepRenderState state, float partialTick, CallbackInfo ci) {
        ((SheepAccess) state).nekomasfixed$setGlowing(((SheepAccess) sheep).nekomasfixed$isGlowing());
    }
}

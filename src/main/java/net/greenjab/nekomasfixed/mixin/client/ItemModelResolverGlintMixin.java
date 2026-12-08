package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.registry.other.ArmorGlint;
import net.greenjab.nekomasfixed.registry.other.GlintColor;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.other.TintedGlint;
import net.greenjab.nekomasfixed.util.GlintTinted;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelResolver.class)
public abstract class ItemModelResolverGlintMixin {
    @Inject(method = "updateForTopItem", at = @At(value = "RETURN"))
    private void nekomasfixed$glintModelResolver(ItemStackRenderState output, ItemStack item, ItemDisplayContext displayContext, Level level, ItemOwner owner, int seed, CallbackInfo ci) {
        int color = 0;
        Identifier base = null;
        ArmorGlint glint = item.get(ComponentRegistry.ARMOR_GLINT);
        if (glint != null) {
            output.appendModelIdentityElement(glint.color());
            GlintColor resolved = TintedGlint.resolve(glint.color());
            if (resolved != null) {
                color = resolved.colorAt(Util.getMillis());
                base = resolved.texture().orElse(null);
            }
        }
        ((GlintTinted) output).nekomasfixed$setColor(color);
        ((GlintTinted) output).nekomasfixed$setGlintBase(base);
    }
}

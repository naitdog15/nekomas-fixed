package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.greenjab.nekomasfixed.util.EchoingKeyframe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// trimmed item models follow the current echoing keyframe (no crossfade here)
@Mixin(TrimMaterialProperty.class)
public class EchoingTrimMaterialMixin {

    @ModifyReturnValue(method = "get(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/entity/LivingEntity;ILnet/minecraft/world/item/ItemDisplayContext;)Lnet/minecraft/resources/ResourceKey;", at = @At("RETURN"))
    private ResourceKey<TrimMaterial> nekomasfixed$echoingMaterial(ResourceKey<TrimMaterial> original, ItemStack stack, ClientLevel level, LivingEntity entity, int seed, ItemDisplayContext context) {
        ClientLevel clock = level != null ? level : Minecraft.getInstance().level;
        if (clock == null) return original;
        EchoingKeyframe.KeyframePair pair = EchoingKeyframe.buildKeyFrames(stack, Math.floorDiv(clock.getGameTime(), 10L));
        if (pair == null) return original;
        EchoingKeyframe current = pair.first();
        return current.hidden() ? null : current.material().unwrapKey().orElse(original);
    }
}

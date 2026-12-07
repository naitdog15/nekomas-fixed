package net.greenjab.nekomasfixed.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.greenjab.nekomasfixed.registry.block.AncientBannerBlock;
import net.minecraft.world.level.block.BannerBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;

@Mixin(BannerBlock.class)
public class BannerBlockMixin {
    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object nekomasfixed$keepVanillaByColor(Map<?, ?> map, Object key, Object value, Operation<Object> original) {
        return value instanceof AncientBannerBlock ? null : original.call(map, key, value);
    }
}

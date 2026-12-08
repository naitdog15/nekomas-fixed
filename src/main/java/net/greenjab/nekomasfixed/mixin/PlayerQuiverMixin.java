package net.greenjab.nekomasfixed.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class PlayerQuiverMixin {

    @ModifyReturnValue(method = "getProjectile", at = @At("RETURN"))
    private ItemStack useQuiverArrows(ItemStack original, ItemStack weapon) {
        Player player = (Player) (Object) this;
        if (weapon.getItem() instanceof ProjectileWeaponItem item
                && ProjectileWeaponItem.getHeldProjectile(player, item.getSupportedHeldProjectiles()).isEmpty()) {
            ItemStack arrow = QuiverItem.findArrow(player, item.getAllSupportedProjectiles());
            if (!arrow.isEmpty()) return arrow;
        }
        return original;
    }
}

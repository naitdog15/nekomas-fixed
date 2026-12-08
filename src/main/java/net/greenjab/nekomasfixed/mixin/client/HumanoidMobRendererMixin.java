package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.greenjab.nekomasfixed.registry.item.FlowerCrownItem;
import net.greenjab.nekomasfixed.registry.item.GoatHornHelmetItem;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HumanoidMobRenderer.class)
public class HumanoidMobRendererMixin {

    @WrapOperation(method = "extractHumanoidRenderState",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/HumanoidMobRenderer;getEquipmentIfRenderable(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
    private static ItemStack keepCustomHelmetsInHeadEquipment(LivingEntity entity, EquipmentSlot slot, Operation<ItemStack> original) {
        ItemStack result = original.call(entity, slot);
        if (slot == EquipmentSlot.HEAD && result.isEmpty()) {
            ItemStack headItem = entity.getItemBySlot(EquipmentSlot.HEAD);
            Item itemType = headItem.getItem();
            if (itemType instanceof FlowerCrownItem || itemType instanceof GoatHornHelmetItem) {
                return headItem.copy();
            }
        }
        return result;
    }
}

package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.item.custom.AmuletHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {
    @Inject(method = "has", at = @At("HEAD"), cancellable = true)
    private static void silverandcinder$ignoreBinding(ItemStack stack, DataComponentType<?> component,
                                                      CallbackInfoReturnable<Boolean> cir) {
        if (component != EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE) return;
        Player player = AmuletHelper.CLICKING_PLAYER.get();
        if (player != null && AmuletHelper.hasCurseWard(player)) {
            cir.setReturnValue(false);
        }
    }
}

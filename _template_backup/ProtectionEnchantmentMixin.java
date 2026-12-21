package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.ModAttributes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ProtectionEnchantment.class)
public abstract class ProtectionEnchantmentMixin {
    @Inject(method = "getExplosionKnockbackAfterDampener", at = @At("RETURN"), cancellable = true)
    private static void silverandcinder$blastResistanceKnockback(LivingEntity entity, double velocity,
                                                             CallbackInfoReturnable<Double> cir) {
        AttributeInstance attribute = entity.getAttribute(ModAttributes.BLAST_RESISTANCE.get());
        if (attribute == null) return;
        double reduction = Mth.clamp(attribute.getValue() / 100.0, 0.0, 1.0);
        cir.setReturnValue(cir.getReturnValue() * (1.0 - reduction));
    }
}

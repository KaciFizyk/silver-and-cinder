package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.ModArmorMaterials;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorTrim.class)
public abstract class ArmorTrimMixin {
    @Shadow
    @Final
    private Holder<TrimMaterial> material;

    @Inject(method = "getColorPaletteSuffix", at = @At("HEAD"), cancellable = true)
    private void silverandcinder$darkerPalette(ArmorMaterial armorMaterial, CallbackInfoReturnable<String> cir) {
        if (!(armorMaterial instanceof ModArmorMaterials)) return;
        String trim = material.value().assetName();
        boolean modTrim = material.unwrapKey()
                .map(key -> key.location().getNamespace().equals(SilverAndCinder.MODID))
                .orElse(false);
        if (modTrim && armorMaterial.getName().equals(SilverAndCinder.MODID + ":" + trim)) {
            cir.setReturnValue(trim + "_darker");
        }
    }
}

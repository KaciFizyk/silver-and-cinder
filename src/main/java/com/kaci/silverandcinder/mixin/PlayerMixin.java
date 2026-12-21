package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.item.custom.AmuletHelper;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "destroyVanishingCursedItems", at = @At("HEAD"), cancellable = true)
    private void silverandcinder$keepVanishingItems(CallbackInfo ci) {
        if (AmuletHelper.hasCurseWard((Player) (Object) this)) {
            ci.cancel();
        }
    }
}

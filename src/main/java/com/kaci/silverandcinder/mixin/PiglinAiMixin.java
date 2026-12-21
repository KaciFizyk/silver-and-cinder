package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.loot.RoseGoldBartering;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PiglinAi.class)
public abstract class PiglinAiMixin {
    @Inject(method = "stopHoldingOffHandItem", at = @At("HEAD"))
    private static void silverandcinder$rememberCurrency(Piglin piglin, boolean barter, CallbackInfo ci) {
        ItemStack held = piglin.getItemInHand(InteractionHand.OFF_HAND);
        RoseGoldBartering.PAID_WITH_ROSE_GOLD.set(held.is(ModItems.ROSE_GOLD_INGOT.get()));
    }

    @Inject(method = "stopHoldingOffHandItem", at = @At("RETURN"))
    private static void silverandcinder$forgetCurrency(Piglin piglin, boolean barter, CallbackInfo ci) {
        RoseGoldBartering.PAID_WITH_ROSE_GOLD.remove();
    }

    @Inject(method = "getBarterResponseItems", at = @At("HEAD"), cancellable = true)
    private static void silverandcinder$roseGoldLoot(Piglin piglin, CallbackInfoReturnable<List<ItemStack>> cir) {
        if (!RoseGoldBartering.PAID_WITH_ROSE_GOLD.get()) return;
        ServerLevel level = (ServerLevel) piglin.level();
        LootTable table = level.getServer().reloadableRegistries().getLootTable(RoseGoldBartering.LOOT_TABLE);
        cir.setReturnValue(table.getRandomItems(new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, piglin)
                .create(LootContextParamSets.PIGLIN_BARTER)));
    }
}

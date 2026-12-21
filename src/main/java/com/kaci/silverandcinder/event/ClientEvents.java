package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModItems;
import net.minecraft.world.item.ItemStack;
import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = SilverAndCinder.MODID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        var stack = event.getItemStack();

        if (stack.is(ModTags.BLAZING)) {
            event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.blazing.line1")
                    .withStyle(ChatFormatting.BLUE));
            event.getToolTip().add(2, Component.translatable("tooltip.silverandcinder.blazing.line2")
                    .withStyle(ChatFormatting.BLUE));
        }
        if (stack.is(ModTags.MAGMA_WALKERS)) {
            event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.magma_walker")
                    .withStyle(ChatFormatting.BLUE));
        }


        if (stack.is(net.minecraft.world.item.Items.FIREWORK_ROCKET) && com.kaci.silverandcinder.item.custom.PythraciteRocket.isPythracite(stack)) {
            event.getToolTip().add(Component.translatable("tooltip.silverandcinder.pythracite_rocket")
                    .withStyle(ChatFormatting.GOLD));
        }

        if (stack.is(com.kaci.silverandcinder.ModBlocks.EXPLOSIVE_BARREL.get().asItem())) {
            int charge = 0;
            var stateProps = stack.get(net.minecraft.core.component.DataComponents.BLOCK_STATE);
            if (stateProps != null) {
                Integer value = stateProps.get(com.kaci.silverandcinder.block.ExplosiveBarrelBlock.CHARGE);
                if (value != null) charge = value;
            }
            event.getToolTip().add(Component.translatable("message.silverandcinder.explosive_barrel.charge",
                    charge, com.kaci.silverandcinder.block.ExplosiveBarrelBlock.MAX_CHARGE).withStyle(ChatFormatting.GOLD));
        }

        if (stack.is(ModTags.UNDEAD_THORNS)) {
            event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.undead_thorns")
                    .withStyle(ChatFormatting.BLUE));
        }

        if (stack.is(ModItems.SILVER_AMULET.get())) {
            event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.silver_amulet")
                    .withStyle(ChatFormatting.BLUE));
            return;
        }

        if (!stack.is(ModTags.UNDEAD_BANE) && !stack.is(ModItems.SILVER_ARROW.get())) return;

        int percent = (int) Math.round(com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_UNDEAD_DAMAGE_BONUS) * 100);
        event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.undead_bonus", percent)
                .withStyle(ChatFormatting.BLUE));
    }
}

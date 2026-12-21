package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.item.custom.ArmorBonus;
import com.kaci.silverandcinder.item.custom.ModHorseArmorItem;
import net.minecraft.world.item.ItemStack;
import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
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
        if (stack.is(ModTags.MAGMA_WALKERS) && !(stack.getItem() instanceof ModHorseArmorItem)) {
            event.getToolTip().add(1, Component.translatable("tooltip.silverandcinder.magma_walker")
                    .withStyle(ChatFormatting.BLUE));
        }

        if (stack.getItem() instanceof ModHorseArmorItem horseArmor && !horseArmor.getBonuses().isEmpty()) {
            var lines = event.getToolTip();
            lines.add(Component.empty());
            lines.add(Component.translatable("tooltip.silverandcinder.when_on_horse").withStyle(ChatFormatting.GRAY));
            for (ArmorBonus bonus : horseArmor.getBonuses()) {
                lines.add(Component.translatable("attribute.modifier.plus.0",
                        ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(bonus.amount()),
                        Component.translatable(bonus.attribute().get().getDescriptionId())).withStyle(ChatFormatting.BLUE));
            }
            if (stack.is(ModTags.MAGMA_WALKERS)) {
                lines.add(Component.translatable("tooltip.silverandcinder.magma_walker").withStyle(ChatFormatting.BLUE));
            }
            return;
        }

        if (stack.is(net.minecraft.world.item.Items.FIREWORK_ROCKET) && stack.hasTag()
                && stack.getTag().getBoolean(com.kaci.silverandcinder.item.custom.PythraciteRocket.TAG)) {
            event.getToolTip().add(Component.translatable("tooltip.silverandcinder.pythracite_rocket")
                    .withStyle(ChatFormatting.GOLD));
        }

        if (stack.is(com.kaci.silverandcinder.ModBlocks.EXPLOSIVE_BARREL.get().asItem())) {
            int charge = 0;
            var stateTag = stack.getTagElement("BlockStateTag");
            if (stateTag != null && stateTag.contains("charge")) {
                try { charge = Integer.parseInt(stateTag.getString("charge")); } catch (NumberFormatException ignored) {}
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

package com.kaci.silverandcinder.event;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.Fireworks;
import java.util.List;

import com.kaci.silverandcinder.ModAttributes;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import com.kaci.silverandcinder.item.custom.PythraciteRocket;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = SilverAndCinder.MODID)
public class CommonModEvents {
    @SubscribeEvent
    public static void addAttributes(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> type : event.getTypes()) {
            if (!event.has(type, ModAttributes.BLAST_RESISTANCE)) {
                event.add(type, ModAttributes.BLAST_RESISTANCE);
            }
        }
    }

    @SubscribeEvent
    public static void addToVanillaTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.TOOLS_AND_UTILITIES) return;

        ItemStack rocket = PythraciteRocket.create();
        ItemStack vanillaFlight3 = new ItemStack(Items.FIREWORK_ROCKET);
        vanillaFlight3.set(DataComponents.FIREWORKS, new Fireworks(3, List.of()));

        if (event.getParentEntries().contains(vanillaFlight3)) {
            event.insertAfter(vanillaFlight3, rocket, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        } else {
            event.accept(rocket);
        }
    }
}

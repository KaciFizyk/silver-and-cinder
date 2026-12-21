package com.kaci.silverandcinder.event;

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
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {
    @SubscribeEvent
    public static void addAttributes(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> type : event.getTypes()) {
            if (!event.has(type, ModAttributes.BLAST_RESISTANCE.get())) {
                event.add(type, ModAttributes.BLAST_RESISTANCE.get());
            }
        }
    }

    @SubscribeEvent
    public static void addToVanillaTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.TOOLS_AND_UTILITIES) return;

        ItemStack rocket = PythraciteRocket.create();
        ItemStack vanillaFlight3 = new ItemStack(Items.FIREWORK_ROCKET);
        FireworkRocketItem.setDuration(vanillaFlight3, (byte) 3);

        if (event.getEntries().contains(vanillaFlight3)) {
            event.getEntries().putAfter(vanillaFlight3, rocket, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        } else {
            event.accept(rocket);
        }
    }
}

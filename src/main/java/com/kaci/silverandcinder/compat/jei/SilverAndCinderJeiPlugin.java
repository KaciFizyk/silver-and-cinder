package com.kaci.silverandcinder.compat.jei;

import com.kaci.silverandcinder.ModBlocks;
import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.SilverAndCinder;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.Arrays;
import java.util.List;

@JeiPlugin
public class SilverAndCinderJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "jei_plugin");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        info(registration, "silver_floor", ModBlocks.SILVER_BLOCK.get(), ModBlocks.RAW_SILVER_BLOCK.get(), ModBlocks.CUT_SILVER.get(),
                ModBlocks.CUT_SILVER_STAIRS.get(), ModBlocks.CUT_SILVER_SLAB.get(), ModBlocks.SILVER_GRATE.get(), ModBlocks.CHISELED_SILVER.get());
        info(registration, "silver_armor", ModItems.SILVER_HELMET.get(), ModItems.SILVER_CHESTPLATE.get(),
                ModItems.SILVER_LEGGINGS.get(), ModItems.SILVER_BOOTS.get());
        info(registration, "silver_amulet", ModItems.SILVER_AMULET.get());
        info(registration, "silver_candelabra", ModBlocks.SILVER_CANDELABRA.get(), ModBlocks.ROSE_GOLD_CANDELABRA.get());
        info(registration, "silver_lantern", ModBlocks.SILVER_LANTERN.get(), ModBlocks.SILVER_BULB.get());
        info(registration, "silver_bell", ModBlocks.SILVER_BELL.get());
        info(registration, "silver_pressure_plate", ModBlocks.SILVER_PRESSURE_PLATE.get());
        info(registration, "explosive_barrel", ModBlocks.EXPLOSIVE_BARREL.get());
        info(registration, "piezoelectric_block", ModBlocks.PIEZOELECTRIC_BLOCK.get());
        info(registration, "pythracite_and_steel", ModItems.PYTHRACITE_AND_STEEL.get());
        info(registration, "blazesteel_tools", ModItems.BLAZESTEEL_SWORD.get(), ModItems.BLAZESTEEL_PICKAXE.get(),
                ModItems.BLAZESTEEL_AXE.get(), ModItems.BLAZESTEEL_SHOVEL.get(), ModItems.BLAZESTEEL_HOE.get());
        info(registration, "blazesteel_armor", ModItems.BLAZESTEEL_HELMET.get(), ModItems.BLAZESTEEL_CHESTPLATE.get(),
                ModItems.BLAZESTEEL_LEGGINGS.get(), ModItems.BLAZESTEEL_BOOTS.get(), ModItems.BLAZESTEEL_HORSE_ARMOR.get());
        info(registration, "cindersteel_armor", ModItems.CINDERSTEEL_HELMET.get(), ModItems.CINDERSTEEL_CHESTPLATE.get(),
                ModItems.CINDERSTEEL_LEGGINGS.get(), ModItems.CINDERSTEEL_BOOTS.get(), ModItems.CINDERSTEEL_HORSE_ARMOR.get());
        info(registration, "rose_gold_piglins", ModItems.ROSE_GOLD_INGOT.get(), ModItems.ROSE_GOLD_HELMET.get(),
                ModItems.ROSE_GOLD_CHESTPLATE.get(), ModItems.ROSE_GOLD_LEGGINGS.get(), ModItems.ROSE_GOLD_BOOTS.get());
        if (com.kaci.silverandcinder.compat.ModCompat.FARMERS_DELIGHT) {
            info(registration, "blazesteel_tools", com.kaci.silverandcinder.compat.FarmersDelightCompat.BLAZESTEEL_KNIFE.get());
        }
    }

    private static void info(IRecipeRegistration registration, String key, ItemLike... items) {
        List<ItemStack> stacks = Arrays.stream(items).map(ItemStack::new).toList();
        registration.addIngredientInfo(stacks, VanillaTypes.ITEM_STACK,
                Component.translatable("jei." + SilverAndCinder.MODID + ".info." + key));
    }
}

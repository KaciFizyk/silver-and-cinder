package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RoseGoldIngotItem extends Item {
    public RoseGoldIngotItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isPiglinCurrency(ItemStack stack) {
        return true;
    }
}
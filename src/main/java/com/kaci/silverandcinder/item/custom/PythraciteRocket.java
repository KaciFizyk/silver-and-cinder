package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class PythraciteRocket {
    private PythraciteRocket() {}

    public static final String TAG = "silverandcinder_pythracite";
    public static final byte FLIGHT = 4;

    public static ItemStack create() {
        ItemStack stack = new ItemStack(Items.FIREWORK_ROCKET);
        FireworkRocketItem.setDuration(stack, FLIGHT);
        stack.getOrCreateTag().putBoolean(TAG, true);
        return stack;
    }
}

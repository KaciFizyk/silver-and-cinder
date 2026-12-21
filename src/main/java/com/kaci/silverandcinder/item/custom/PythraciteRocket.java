package com.kaci.silverandcinder.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.Fireworks;

import java.util.List;

public final class PythraciteRocket {
    private PythraciteRocket() {}

    public static final String TAG = "silverandcinder_pythracite";
    public static final int FLIGHT = 4;

    public static ItemStack create() {
        ItemStack stack = new ItemStack(Items.FIREWORK_ROCKET);
        stack.set(DataComponents.FIREWORKS, new Fireworks(FLIGHT, List.of()));
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putBoolean(TAG, true));
        return stack;
    }

    public static boolean isPythracite(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().getBoolean(TAG);
    }
}

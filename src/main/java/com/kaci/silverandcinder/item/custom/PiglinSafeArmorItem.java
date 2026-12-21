package com.kaci.silverandcinder.item.custom;

import com.kaci.silverandcinder.ModArmorMaterials;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class PiglinSafeArmorItem extends ModArmorItem {
    public PiglinSafeArmorItem(ModArmorMaterials material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        return true;
    }
}

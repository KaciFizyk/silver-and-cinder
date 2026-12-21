package com.kaci.silverandcinder.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public record ArmorBonus(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation) {
    public static ArmorBonus add(Holder<Attribute> attribute, double amount) {
        return new ArmorBonus(attribute, amount, AttributeModifier.Operation.ADD_VALUE);
    }
}

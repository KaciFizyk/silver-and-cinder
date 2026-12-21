package com.kaci.silverandcinder.item.custom;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.function.Supplier;

public record ArmorBonus(Supplier<Attribute> attribute, double amount, AttributeModifier.Operation operation) {
    public static ArmorBonus add(Supplier<Attribute> attribute, double amount) {
        return new ArmorBonus(attribute, amount, AttributeModifier.Operation.ADDITION);
    }
}

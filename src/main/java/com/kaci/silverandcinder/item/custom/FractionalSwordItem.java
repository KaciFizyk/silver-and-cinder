package com.kaci.silverandcinder.item.custom;

import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class FractionalSwordItem extends SwordItem {
    private final Multimap<Attribute, AttributeModifier> modifiers;

    public FractionalSwordItem(Tier tier, float damage, float speed, Properties props) {
        super(tier, 0, speed, props);
        this.modifiers = ToolAttributes.create(damage, speed,
                BASE_ATTACK_DAMAGE_UUID, BASE_ATTACK_SPEED_UUID);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == EquipmentSlot.MAINHAND ? modifiers : super.getDefaultAttributeModifiers(slot);
    }
}
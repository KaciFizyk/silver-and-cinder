package com.kaci.silverandcinder.item.custom;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.UUID;
public final class ToolAttributes {
    private ToolAttributes() {}

    public static Multimap<Attribute, AttributeModifier> create(
            float damage, float speed, UUID damageId, UUID speedId) {
        ImmutableMultimap.Builder<Attribute, AttributeModifier> b = ImmutableMultimap.builder();
        b.put(Attributes.ATTACK_DAMAGE,
                new AttributeModifier(damageId, "Tool modifier", damage, AttributeModifier.Operation.ADDITION));
        b.put(Attributes.ATTACK_SPEED,
                new AttributeModifier(speedId, "Tool modifier", speed, AttributeModifier.Operation.ADDITION));
        return b.build();
    }
}
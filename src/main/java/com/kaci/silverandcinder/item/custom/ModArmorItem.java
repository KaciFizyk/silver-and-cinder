package com.kaci.silverandcinder.item.custom;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.kaci.silverandcinder.ModArmorMaterials;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraftforge.registries.ForgeRegistries;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

public class ModArmorItem extends ArmorItem {
    private Multimap<Attribute, AttributeModifier> modifiers;

    public ModArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    @SuppressWarnings("deprecation")
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot != getEquipmentSlot()) return super.getDefaultAttributeModifiers(slot);
        List<ArmorBonus> bonuses = getMaterial() instanceof ModArmorMaterials m ? m.getBonuses() : List.of();
        if (bonuses.isEmpty()) return super.getDefaultAttributeModifiers(slot);

        if (modifiers == null) {
            ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
            builder.putAll(super.getDefaultAttributeModifiers(slot));
            for (ArmorBonus bonus : bonuses) {
                Attribute attribute = bonus.attribute().get();
                builder.put(attribute, new AttributeModifier(uuidFor(attribute),
                        "Armor bonus", bonus.amount(), bonus.operation()));
            }
            modifiers = builder.build();
        }
        return modifiers;
    }

    private UUID uuidFor(Attribute attribute) {
        String key = "silverandcinder:armor/" + ForgeRegistries.ATTRIBUTES.getKey(attribute) + "/" + getType().getName();
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }
}

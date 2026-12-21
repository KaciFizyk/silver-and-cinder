package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModAttributes;
import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import com.kaci.silverandcinder.entity.SilverArrowEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import java.util.Map;

@EventBusSubscriber(modid = SilverAndCinder.MODID)
public class ModEvents {

    private static Map<Holder<Attribute>, TagKey<DamageType>> resistances() {
        return Map.of(
                ModAttributes.BLAST_RESISTANCE, DamageTypeTags.IS_EXPLOSION,
                ModAttributes.FIRE_RESISTANCE, DamageTypeTags.IS_FIRE
        );
    }

    @SubscribeEvent
    public static void onBlazingHit(LivingIncomingDamageEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof LivingEntity attacker) || source.getDirectEntity() != attacker) return;
        if (!attacker.getMainHandItem().is(ModTags.BLAZING)) return;

        LivingEntity target = event.getEntity();
        if (target.fireImmune()) return;

        Holder<Enchantment> fireAspectHolder = attacker.level().registryAccess()
                .registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.FIRE_ASPECT);
        int fireAspect = EnchantmentHelper.getItemEnchantmentLevel(fireAspectHolder, attacker.getMainHandItem());
        int seconds = fireAspect > 0
                ? (int) Math.round(fireAspect * 4 * SilverAndCinderConfig.get(SilverAndCinderConfig.BLAZING_FIRE_ASPECT_MULTIPLIER))
                : SilverAndCinderConfig.get(SilverAndCinderConfig.BLAZING_BASE_SECONDS);
        target.igniteForSeconds(seconds);
    }

    @SubscribeEvent
    public static void onMagmaDamage(LivingIncomingDamageEvent event) {
        if (!event.getSource().is(DamageTypes.HOT_FLOOR)) return;
        LivingEntity entity = event.getEntity();
        EquipmentSlot slot = entity instanceof AbstractHorse ? EquipmentSlot.BODY : EquipmentSlot.FEET;
        if (entity.getItemBySlot(slot).is(ModTags.MAGMA_WALKERS)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onResistedHurt(LivingIncomingDamageEvent event) {
        for (Map.Entry<Holder<Attribute>, TagKey<DamageType>> entry : resistances().entrySet()) {
            if (!event.getSource().is(entry.getValue())) continue;
            AttributeInstance attribute = event.getEntity().getAttribute(entry.getKey());
            if (attribute == null) continue;
            double reduction = Mth.clamp(attribute.getValue() / 100.0, 0.0, 1.0);
            event.setAmount((float) (event.getAmount() * (1.0 - reduction)));
        }
    }

    @SubscribeEvent
    public static void onUndeadHurt(LivingIncomingDamageEvent event) {
        if (!event.getEntity().getType().is(EntityTypeTags.UNDEAD)) return;

        DamageSource source = event.getSource();
        Entity direct = source.getDirectEntity();

        boolean silverArrow = direct instanceof SilverArrowEntity;
        boolean silverMelee = source.getEntity() instanceof LivingEntity attacker
                && direct == attacker
                && attacker.getMainHandItem().is(ModTags.UNDEAD_BANE);

        if (!silverArrow && !silverMelee) return;

        event.setAmount((float) (event.getAmount() * (1.0 + SilverAndCinderConfig.get(SilverAndCinderConfig.SILVER_UNDEAD_DAMAGE_BONUS))));
    }
}

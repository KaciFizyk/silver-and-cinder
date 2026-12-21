package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModAttributes;
import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.entity.SilverArrowEntity;
import net.minecraft.tags.DamageTypeTags;
import com.kaci.silverandcinder.item.custom.ArmorBonus;
import com.kaci.silverandcinder.item.custom.ModHorseArmorItem;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.TieredItem;
import com.kaci.silverandcinder.ModToolTiers;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    private static final Map<Supplier<Attribute>, TagKey<DamageType>> RESISTANCES = Map.of(
            ModAttributes.BLAST_RESISTANCE, DamageTypeTags.IS_EXPLOSION,
            ModAttributes.FIRE_RESISTANCE, DamageTypeTags.IS_FIRE
    );

    @SubscribeEvent
    public static void onBlazingHit(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof LivingEntity attacker) || source.getDirectEntity() != attacker) return;
        if (!attacker.getMainHandItem().is(ModTags.BLAZING)) return;

        LivingEntity target = event.getEntity();
        if (target.fireImmune()) return;

        int fireAspect = EnchantmentHelper.getFireAspect(attacker);
        int seconds = fireAspect > 0
                ? (int) Math.round(fireAspect * 4 * com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.BLAZING_FIRE_ASPECT_MULTIPLIER))
                : com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.BLAZING_BASE_SECONDS);
        target.setSecondsOnFire(seconds);
    }

    @SubscribeEvent
    public static void onMagmaDamage(LivingAttackEvent event) {
        if (!event.getSource().is(DamageTypes.HOT_FLOOR)) return;
        LivingEntity entity = event.getEntity();
        EquipmentSlot slot = entity instanceof AbstractHorse ? EquipmentSlot.CHEST : EquipmentSlot.FEET;
        if (entity.getItemBySlot(slot).is(ModTags.MAGMA_WALKERS)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onHorseArmorChange(LivingEquipmentChangeEvent event) {
        if (!(event.getEntity() instanceof AbstractHorse horse) || event.getSlot() != EquipmentSlot.CHEST) return;

        if (event.getFrom().getItem() instanceof ModHorseArmorItem oldArmor) {
            for (ArmorBonus bonus : oldArmor.getBonuses()) {
                AttributeInstance attribute = horse.getAttribute(bonus.attribute().get());
                if (attribute != null) attribute.removeModifier(horseBonusUuid(bonus));
            }
        }
        if (event.getTo().getItem() instanceof ModHorseArmorItem newArmor) {
            for (ArmorBonus bonus : newArmor.getBonuses()) {
                AttributeInstance attribute = horse.getAttribute(bonus.attribute().get());
                if (attribute != null && attribute.getModifier(horseBonusUuid(bonus)) == null) {
                    attribute.addTransientModifier(new AttributeModifier(horseBonusUuid(bonus),
                            "Horse armor bonus", bonus.amount(), bonus.operation()));
                }
            }
        }
    }

    private static UUID horseBonusUuid(ArmorBonus bonus) {
        String key = "silverandcinder:horse_armor/" + ForgeRegistries.ATTRIBUTES.getKey(bonus.attribute().get());
        return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
    }

    @SubscribeEvent
    public static void onResistedHurt(LivingHurtEvent event) {
        for (Map.Entry<Supplier<Attribute>, TagKey<DamageType>> entry : RESISTANCES.entrySet()) {
            if (!event.getSource().is(entry.getValue())) continue;
            AttributeInstance attribute = event.getEntity().getAttribute(entry.getKey().get());
            if (attribute == null) continue;
            double reduction = Mth.clamp(attribute.getValue() / 100.0, 0.0, 1.0);
            event.setAmount((float) (event.getAmount() * (1.0 - reduction)));
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getEntity().getMobType() != MobType.UNDEAD) return;

        DamageSource source = event.getSource();
        Entity direct = source.getDirectEntity();

        boolean silverArrow = direct instanceof SilverArrowEntity;
        boolean silverMelee = source.getEntity() instanceof LivingEntity attacker
                && direct == attacker
                && attacker.getMainHandItem().is(ModTags.UNDEAD_BANE);

        if (!silverArrow && !silverMelee) return;

        event.setAmount((float) (event.getAmount() * (1.0 + com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_UNDEAD_DAMAGE_BONUS))));
    }
}

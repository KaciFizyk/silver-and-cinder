package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModAttributes;
import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.ExplosionKnockbackEvent;

@EventBusSubscriber(modid = SilverAndCinder.MODID)
public class ExplosionEvents {
    @SubscribeEvent
    public static void onKnockback(ExplosionKnockbackEvent event) {
        if (!(event.getAffectedEntity() instanceof LivingEntity entity)) return;
        AttributeInstance attribute = entity.getAttribute(ModAttributes.BLAST_RESISTANCE);
        if (attribute == null) return;
        double reduction = Mth.clamp(attribute.getValue() / 100.0, 0.0, 1.0);
        event.setKnockbackVelocity(event.getKnockbackVelocity().scale(1.0 - reduction));
    }
}

package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.ai.AvoidSilverLightGoal;
import com.kaci.silverandcinder.ai.SilverPathing;
import com.kaci.silverandcinder.mixin.MobAccessor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class UndeadEvents {

    @SubscribeEvent
    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide || !(event.getEntity() instanceof Mob mob)) return;
        if (mob.getMobType() != MobType.UNDEAD) return;

        if (com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_FLOOR_REPELS_UNDEAD)) {
            mob.setPathfindingMalus(SilverPathing.SILVER, -1f);
        }
        if (com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_LIGHT_REPELS_UNDEAD)
                && mob instanceof PathfinderMob pathfinder && !mob.getType().is(ModTags.IGNORES_SILVER_LIGHT)) {
            ((MobAccessor) mob).silverandcinder$getGoalSelector().addGoal(1, new AvoidSilverLightGoal(pathfinder, 1.0, 1.2));
        }
    }

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof LivingEntity attacker) || source.getDirectEntity() != attacker) return;
        if (attacker.getMobType() != MobType.UNDEAD) return;

        LivingEntity target = event.getEntity();
        float damage = 0f;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (target.getItemBySlot(slot).is(ModTags.UNDEAD_THORNS) && target.getRandom().nextFloat() < com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_THORNS_CHANCE)) {
                damage += (float) com.kaci.silverandcinder.SilverAndCinderConfig.get(com.kaci.silverandcinder.SilverAndCinderConfig.SILVER_THORNS_DAMAGE);
            }
        }
        if (damage > 0) {
            attacker.hurt(target.damageSources().thorns(target), damage);
        }
    }
}

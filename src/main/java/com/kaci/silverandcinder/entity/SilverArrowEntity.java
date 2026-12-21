package com.kaci.silverandcinder.entity;

import com.kaci.silverandcinder.ModEntities;
import com.kaci.silverandcinder.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SilverArrowEntity extends AbstractArrow {
    public SilverArrowEntity(EntityType<? extends SilverArrowEntity> type, Level level) {
        super(type, level);
    }

    public SilverArrowEntity(Level level, LivingEntity shooter) {
        super(ModEntities.SILVER_ARROW.get(), shooter, level);
    }

    public SilverArrowEntity(Level level, double x, double y, double z) {
        super(ModEntities.SILVER_ARROW.get(), x, y, z, level);
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(ModItems.SILVER_ARROW.get());
    }
}
